import { defineStore } from 'pinia'
import { computed, ref } from 'vue'
import { fetchHistory, fetchIndustries, generateContent } from '../api/content'
import { exampleRequest } from '../data/mock'
import type { GenerateRequest, GenerateResponse, HistoryRecord, IndustryTemplate } from '../types/content'

export const useContentStore = defineStore('content', () => {
  const industries = ref<IndustryTemplate[]>([])
  const currentInput = ref<GenerateRequest>({ ...exampleRequest })
  const currentResult = ref<GenerateResponse | null>(null)
  const history = ref<HistoryRecord[]>([])
  const loading = ref(false)
  const error = ref('')

  const selectedIndustry = computed(() => industries.value.find((item) => item.industryName === currentInput.value.industry))

  async function loadIndustries() {
    try {
      industries.value = await fetchIndustries()
      if (!currentInput.value.industry && industries.value.length) {
        currentInput.value = { ...currentInput.value, industry: industries.value[0].industryName }
      }
    } catch (cause) {
      error.value = '行业模板加载失败，请确认后端服务已启动'
      throw cause
    }
  }

  async function loadHistory(filters?: { industry?: string; contentGoal?: string }) {
    try {
      history.value = await fetchHistory(filters)
    } catch (cause) {
      error.value = '历史记录加载失败，请确认后端服务已启动'
      throw cause
    }
  }

  function useExample() {
    currentInput.value = { ...exampleRequest }
    error.value = ''
  }

  function clearForm() {
    currentInput.value = {
      industry: industries.value[0]?.industryName || '',
      shopName: '',
      city: '',
      targetUser: '',
      sellingPoints: '',
      contentGoal: '引流私信',
      contentStyle: '真实分享',
      generateCount: 3,
      needCommentGuide: true,
      needPrivateMessageScript: true,
    }
    error.value = ''
  }

  async function submitGenerate() {
    loading.value = true
    error.value = ''
    try {
      currentResult.value = await generateContent(currentInput.value)
      await loadHistory()
      return currentResult.value
    } catch (cause) {
      error.value = cause instanceof Error ? cause.message : '生成失败，请稍后重试'
      throw cause
    } finally {
      loading.value = false
    }
  }

  return {
    industries,
    currentInput,
    currentResult,
    history,
    loading,
    error,
    selectedIndustry,
    loadIndustries,
    loadHistory,
    useExample,
    clearForm,
    submitGenerate,
  }
})
