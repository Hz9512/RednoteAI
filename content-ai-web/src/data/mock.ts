import type { GenerateRequest } from '../types/content'

export const exampleRequest: GenerateRequest = {
  industry: '眼镜店',
  shopName: '明眸眼镜工作室',
  city: '杭州',
  targetUser: '20-35 岁上班族女生、第一次配镜用户',
  sellingPoints: '专业验光、蔡司镜片可选、售后调整方便、价格透明',
  contentGoal: '引流私信',
  contentStyle: '干货科普',
  generateCount: 3,
  needCommentGuide: true,
  needPrivateMessageScript: true,
}
