<script setup lang="ts">
import { computed, reactive, ref, watch } from 'vue'
import { X } from 'lucide-vue-next'
import { useAuthStore } from '../../store/auth'

const props = defineProps<{
  open: boolean
}>()

const emit = defineEmits<{
  close: []
}>()

const auth = useAuthStore()
const mode = ref<'login' | 'register'>('login')
const form = reactive({
  account: '',
  username: '',
  phone: '',
  email: '',
  password: '',
})

const title = computed(() => (mode.value === 'login' ? '登录账号' : '创建账号'))
const submitText = computed(() => (mode.value === 'login' ? '登录' : '注册并登录'))

watch(
  () => props.open,
  (open) => {
    if (open) {
      auth.error = ''
    }
  },
)

async function submit() {
  try {
    if (mode.value === 'login') {
      await auth.loginWithPassword({
        account: form.account,
        password: form.password,
      })
    } else {
      await auth.registerAndLogin({
        username: form.username,
        phone: form.phone,
        email: form.email || undefined,
        password: form.password,
      })
    }
    emit('close')
  } catch {
    // 错误信息展示在弹窗内。
  }
}
</script>

<template>
  <Teleport to="body">
    <div v-if="open" class="modal-backdrop" @click.self="$emit('close')">
      <section class="login-modal">
        <button class="icon-close" type="button" aria-label="关闭" @click="$emit('close')">
          <X :size="18" />
        </button>

        <div class="modal-head">
          <h2>{{ title }}</h2>
          <p>登录后可以保存和查看你的内容生成记录。</p>
        </div>

        <div class="auth-tabs">
          <button type="button" :class="{ active: mode === 'login' }" @click="mode = 'login'">登录</button>
          <button type="button" :class="{ active: mode === 'register' }" @click="mode = 'register'">注册</button>
        </div>

        <form class="auth-form" @submit.prevent="submit">
          <template v-if="mode === 'login'">
            <label>
              账号
              <input v-model.trim="form.account" required placeholder="用户名 / 手机号 / 邮箱" />
            </label>
          </template>

          <template v-else>
            <label>
              用户名
              <input v-model.trim="form.username" required maxlength="40" placeholder="例如：明眸眼镜" />
            </label>
            <label>
              手机号
              <input v-model.trim="form.phone" required maxlength="30" placeholder="用于登录" />
            </label>
            <label>
              邮箱
              <input v-model.trim="form.email" maxlength="100" placeholder="可选" />
            </label>
          </template>

          <label>
            密码
            <input v-model="form.password" required minlength="6" maxlength="40" type="password" placeholder="至少 6 位" />
          </label>

          <p v-if="auth.error" class="auth-error">{{ auth.error }}</p>

          <button class="primary-btn full-btn" type="submit" :disabled="auth.loading">
            {{ auth.loading ? '处理中...' : submitText }}
          </button>
        </form>
      </section>
    </div>
  </Teleport>
</template>
