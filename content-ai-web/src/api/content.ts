import { http } from './http'
import type { ApiResult, GenerateRequest, GenerateResponse, HistoryRecord, IndustryTemplate } from '../types/content'

export async function fetchIndustries(): Promise<IndustryTemplate[]> {
  const { data } = await http.get<ApiResult<IndustryTemplate[]>>('/industry/list')
  return data.data
}

export async function generateContent(input: GenerateRequest): Promise<GenerateResponse> {
  const { data } = await http.post<ApiResult<GenerateResponse>>('/content/generate', input)
  return data.data
}

export async function fetchHistory(params?: { industry?: string; contentGoal?: string }): Promise<HistoryRecord[]> {
  const { data } = await http.get<ApiResult<{ total: number; records: HistoryRecord[] }>>('/content/history', { params })
  return data.data.records
}

export async function fetchHistoryDetail(taskId: number): Promise<HistoryRecord | undefined> {
  const { data } = await http.get<ApiResult<HistoryRecord>>(`/content/detail/${taskId}`)
  return data.data
}

export async function deleteHistory(taskId: number): Promise<void> {
  await http.delete(`/content/${taskId}`)
}
