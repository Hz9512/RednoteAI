<script setup lang="ts">
import { computed, reactive, watch } from 'vue'
import type { GenerateRequest, IndustryTemplate } from '../../types/content'

const props = defineProps<{
  modelValue: GenerateRequest
  industries: IndustryTemplate[]
  loading: boolean
}>()

const emit = defineEmits<{
  'update:modelValue': [value: GenerateRequest]
  submit: []
  clear: []
  example: []
}>()

const touched = reactive<Record<string, boolean>>({})
const contentGoals = ['引流私信', '到店转化', '涨粉收藏', '专业信任']
const contentStyles = ['干货科普', '避坑指南', '真实分享', '种草推荐']
const requiredFields: Array<keyof GenerateRequest> = ['industry', 'targetUser', 'sellingPoints', 'contentGoal', 'contentStyle']

const local = computed({
  get: () => props.modelValue,
  set: (value) => emit('update:modelValue', value),
})

const isValid = computed(() => requiredFields.every((field) => String(local.value[field] || '').trim().length > 0))

watch(
  () => local.value.industry,
  (industry) => {
    const selected = props.industries.find((item) => item.industryName === industry)
    if (selected && !local.value.sellingPoints) {
      local.value = { ...local.value, sellingPoints: selected.commonSellingPoints.join('、') }
    }
  },
)

function setValue<K extends keyof GenerateRequest>(key: K, value: GenerateRequest[K]) {
  local.value = { ...local.value, [key]: value }
}

function submit() {
  requiredFields.forEach((field) => {
    touched[field] = true
  })
  if (isValid.value) emit('submit')
}
</script>

<template>
  <form @submit.prevent="submit">
    <div class="form-group">
      <label>行业</label>
      <select :value="local.industry" @change="setValue('industry', ($event.target as HTMLSelectElement).value)">
        <option v-for="item in industries" :key="item.id" :value="item.industryName">{{ item.industryName }}</option>
      </select>
      <p v-if="touched.industry && !local.industry" class="mt-2 text-xs text-primary">请选择行业</p>
    </div>

    <div class="form-group">
      <label>店铺 / 产品名称</label>
      <input
        :value="local.shopName"
        maxlength="40"
        placeholder="明眸眼镜工作室"
        @input="setValue('shopName', ($event.target as HTMLInputElement).value)"
      />
    </div>

    <div class="form-group">
      <label>所在城市</label>
      <input :value="local.city" maxlength="20" placeholder="杭州" @input="setValue('city', ($event.target as HTMLInputElement).value)" />
    </div>

    <div class="form-group">
      <label>目标人群</label>
      <input
        :value="local.targetUser"
        maxlength="100"
        placeholder="20-35 岁上班族、学生党、第一次配镜的人"
        @blur="touched.targetUser = true"
        @input="setValue('targetUser', ($event.target as HTMLInputElement).value)"
      />
      <p v-if="touched.targetUser && !local.targetUser" class="mt-2 text-xs text-primary">请填写目标人群</p>
    </div>

    <div class="form-group">
      <label>核心卖点</label>
      <textarea
        :value="local.sellingPoints"
        maxlength="300"
        placeholder="专业验光、价格透明、售后调整方便"
        @blur="touched.sellingPoints = true"
        @input="setValue('sellingPoints', ($event.target as HTMLTextAreaElement).value)"
      />
      <p v-if="touched.sellingPoints && !local.sellingPoints" class="mt-2 text-xs text-primary">请填写核心卖点</p>
    </div>

    <div class="form-group">
      <label>内容目标</label>
      <div class="segmented">
        <button
          v-for="goal in contentGoals"
          :key="goal"
          type="button"
          :class="{ active: local.contentGoal === goal }"
          @click="setValue('contentGoal', goal)"
        >
          {{ goal }}
        </button>
      </div>
    </div>

    <div class="form-group">
      <label>内容风格</label>
      <div class="segmented">
        <button
          v-for="style in contentStyles"
          :key="style"
          type="button"
          :class="{ active: local.contentStyle === style }"
          @click="setValue('contentStyle', style)"
        >
          {{ style }}
        </button>
      </div>
    </div>

    <div class="form-group">
      <label>生成数量</label>
      <select :value="local.generateCount" @change="setValue('generateCount', Number(($event.target as HTMLSelectElement).value))">
        <option :value="3">3 条</option>
        <option :value="5">5 条</option>
        <option :value="10">10 条</option>
      </select>
    </div>

    <button class="primary-btn full-btn" type="submit" :disabled="loading">
      {{ loading ? '正在生成内容包...' : '生成内容包' }}
    </button>

    <div class="mini-row">
      <button class="ghost-btn" type="button" @click="$emit('example')">示例数据</button>
      <button class="ghost-btn" type="button" @click="$emit('clear')">清空</button>
    </div>
  </form>
</template>
