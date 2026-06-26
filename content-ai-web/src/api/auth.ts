import { http } from './http'
import type { ApiResult, AuthResponse, AuthUser, LoginRequest, RegisterRequest } from '../types/content'

export async function login(input: LoginRequest): Promise<AuthResponse> {
  const { data } = await http.post<ApiResult<AuthResponse>>('/auth/login', input)
  return data.data
}

export async function register(input: RegisterRequest): Promise<AuthResponse> {
  const { data } = await http.post<ApiResult<AuthResponse>>('/auth/register', input)
  return data.data
}

export async function fetchCurrentUser(): Promise<AuthUser> {
  const { data } = await http.get<ApiResult<AuthUser>>('/auth/me')
  return data.data
}

export async function logout(): Promise<void> {
  await http.post('/auth/logout')
}
