<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { RouterLink } from 'vue-router'
import { LogOut, PenLine, Sparkles, UserRound } from 'lucide-vue-next'
import LoginModal from '../auth/LoginModal.vue'
import { useAuthStore } from '../../store/auth'

const auth = useAuthStore()
const loginOpen = ref(false)

onMounted(() => {
  auth.init()
})
</script>

<template>
  <header class="topbar">
    <div class="topbar-inner">
      <RouterLink to="/" class="brand">
        <span class="brand-mark"><PenLine :size="18" /></span>
        <span>
          本地内容包 AI
          <small>Local Content Studio</small>
        </span>
      </RouterLink>

      <nav class="nav">
        <RouterLink to="/">首页</RouterLink>
        <RouterLink to="/generate">生成器</RouterLink>
        <RouterLink to="/history">历史记录</RouterLink>
        <RouterLink to="/admin">后台配置</RouterLink>
      </nav>

      <div class="header-actions">
        <button v-if="!auth.isLoggedIn" class="ghost-btn inline-flex items-center gap-2" type="button" @click="loginOpen = true">
          <UserRound :size="16" />
          登录
        </button>
        <div v-else class="user-chip">
          <span>{{ auth.user?.username }}</span>
          <button type="button" aria-label="退出登录" @click="auth.logoutCurrentUser">
            <LogOut :size="15" />
          </button>
        </div>
        <RouterLink to="/generate" class="primary-btn inline-flex items-center gap-2">
          <Sparkles :size="16" />
          免费生成
        </RouterLink>
      </div>
    </div>

    <LoginModal :open="loginOpen" @close="loginOpen = false" />
  </header>
</template>
