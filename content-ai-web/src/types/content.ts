export interface GenerateRequest {
  industry: string
  shopName: string
  city: string
  targetUser: string
  sellingPoints: string
  contentGoal: string
  contentStyle: string
  generateCount: number
  needCommentGuide: boolean
  needPrivateMessageScript: boolean
}

export interface GeneratedTopic {
  topicTitle: string
  contentAngle: string
  targetUser: string
  publishGoal: string
  titles: string[]
  coverTexts: string[]
  body: string
  tags: string[]
  commentGuide?: string
  privateMessageScript?: string
}

export interface GenerateResponse {
  taskId: number
  topics: GeneratedTopic[]
}

export interface IndustryTemplate {
  id: number
  industryName: string
  industryDesc: string
  targetUsers: string[]
  painPoints: string[]
  commonSellingPoints: string[]
  recommendedAngles: string[]
  defaultTags: string[]
  recommended?: boolean
}

export interface HistoryRecord {
  taskId: number
  industry: string
  shopName: string
  city: string
  contentGoal: string
  contentStyle: string
  generateCount: number
  createdAt: string
  summary: string
  input: GenerateRequest
  output: GenerateResponse
}

export interface ApiResult<T> {
  code: number
  message: string
  data: T
}

export interface AuthUser {
  id: number
  username: string
  phone: string
  email?: string
}

export interface AuthResponse {
  token: string
  user: AuthUser
}

export interface LoginRequest {
  account: string
  password: string
}

export interface RegisterRequest {
  username: string
  phone: string
  email?: string
  password: string
}
