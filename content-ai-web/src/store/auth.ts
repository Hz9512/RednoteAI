import { defineStore } from 'pinia'
import { computed, ref } from 'vue'
import { fetchCurrentUser, login, logout, register } from '../api/auth'
import type { AuthUser, LoginRequest, RegisterRequest } from '../types/content'

const tokenKey = 'content-ai-token'

export const useAuthStore = defineStore('auth', () => {
  const token = ref(localStorage.getItem(tokenKey) || '')
  const user = ref<AuthUser | null>(null)
  const loading = ref(false)
  const error = ref('')

  const isLoggedIn = computed(() => Boolean(token.value && user.value))

  async function init() {
    if (!token.value || user.value) return
    try {
      user.value = await fetchCurrentUser()
    } catch {
      clearSession()
    }
  }

  async function loginWithPassword(input: LoginRequest) {
    loading.value = true
    error.value = ''
    try {
      const response = await login(input)
      saveSession(response.token, response.user)
      return response.user
    } catch (cause) {
      error.value = cause instanceof Error ? cause.message : '登录失败，请稍后重试'
      throw cause
    } finally {
      loading.value = false
    }
  }

  async function registerAndLogin(input: RegisterRequest) {
    loading.value = true
    error.value = ''
    try {
      const response = await register(input)
      saveSession(response.token, response.user)
      return response.user
    } catch (cause) {
      error.value = cause instanceof Error ? cause.message : '注册失败，请稍后重试'
      throw cause
    } finally {
      loading.value = false
    }
  }

  async function logoutCurrentUser() {
    try {
      await logout()
    } finally {
      clearSession()
    }
  }

  function saveSession(nextToken: string, nextUser: AuthUser) {
    token.value = nextToken
    user.value = nextUser
    localStorage.setItem(tokenKey, nextToken)
  }

  function clearSession() {
    token.value = ''
    user.value = null
    localStorage.removeItem(tokenKey)
  }

  return {
    token,
    user,
    loading,
    error,
    isLoggedIn,
    init,
    loginWithPassword,
    registerAndLogin,
    logoutCurrentUser,
  }
})
