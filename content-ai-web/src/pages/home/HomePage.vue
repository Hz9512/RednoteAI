<script setup lang="ts">
import { onMounted } from 'vue'
import { RouterLink } from 'vue-router'
import { Camera, CheckCircle2, Gem, Glasses, MessageSquareText, PenLine, Store, Utensils, WandSparkles } from 'lucide-vue-next'
import AppHeader from '../../components/layout/AppHeader.vue'
import NotePreviewCard from '../../components/preview/NotePreviewCard.vue'
import { useContentStore } from '../../store/content'

const store = useContentStore()

onMounted(async () => {
  try {
    await store.loadIndustries()
  } catch {
    // 首页不阻断静态展示，生成页会展示具体后端错误。
  }
})

const showcaseCards = [
  {
    coverText: '配眼镜别只问多少钱',
    title: '第一次配眼镜，一定要看懂这 5 个细节',
    summary: '验光单、镜片、镜框和售后怎么判断，一篇拆清楚。',
    tags: ['#配眼镜', '#验光'],
    tone: 'pink' as const,
  },
  {
    coverText: '通勤美甲这样选',
    title: '想显白又耐看，可以先避开这几类颜色',
    summary: '适合美甲店用于款式种草和预约引导。',
    tags: ['#美甲', '#显白美甲'],
    tone: 'warm' as const,
  },
  {
    coverText: '周末聚餐不踩雷',
    title: '本地餐饮店招牌菜怎么写得更自然',
    summary: '从真实体验切入，减少广告感，提高收藏和私信。',
    tags: ['#探店', '#同城美食'],
    tone: 'green' as const,
  },
  {
    coverText: '拍写真前先看',
    title: '摄影工作室如何把客片写成咨询入口',
    summary: '把风格、套餐和拍摄准备变成可发布内容。',
    tags: ['#写真拍摄', '#本地摄影'],
    tone: 'pink' as const,
  },
]

const industries = [
  { icon: Glasses, name: '眼镜店', desc: '配镜避坑、验光单解读、镜片科普、学生配镜。' },
  { icon: Gem, name: '美甲店', desc: '显白美甲、通勤款式、节日灵感、美甲避坑。' },
  { icon: Utensils, name: '餐饮店', desc: '同城探店、招牌菜推荐、约会聚餐、性价比内容。' },
  { icon: Camera, name: '摄影工作室', desc: '写真风格、拍摄避坑、客片展示、套餐引导。' },
]
</script>

<template>
  <div class="app-shell">
    <AppHeader />

    <main class="app-main">
      <section class="hero">
        <div>
          <div class="eyebrow">
            <WandSparkles :size="16" />
            面向本地商家的内容工作流
          </div>
          <h1>
            一键生成适合本地商家的
            <span>小红书内容包</span>
          </h1>
          <p>
            输入行业、产品和卖点，自动生成选题、标题、封面文案、正文、标签和私信话术。
            不用研究提示词，也能持续产出可复制、可发布、可复用的内容资产。
          </p>

          <div class="hero-actions">
            <RouterLink to="/generate" class="primary-btn big-btn inline-flex items-center gap-2">
              <WandSparkles :size="18" />
              免费生成一次
            </RouterLink>
            <RouterLink to="/history" class="ghost-btn big-btn inline-flex items-center">查看历史内容</RouterLink>
          </div>

          <div class="trust-row">
            <span class="chip"><CheckCircle2 :size="15" /> 无需提示词</span>
            <span class="chip"><Store :size="15" /> 适合本地商家</span>
            <span class="chip"><PenLine :size="15" /> 内容可直接复制</span>
            <span class="chip"><MessageSquareText :size="15" /> 支持多行业模板</span>
          </div>
        </div>

        <div class="hero-showcase">
          <div class="floating-panel"></div>
          <div class="showcase-grid">
            <NotePreviewCard
              v-for="card in showcaseCards"
              :key="card.title"
              :cover-text="card.coverText"
              :title="card.title"
              :summary="card.summary"
              :tags="card.tags"
              :tone="card.tone"
            />
          </div>
        </div>
      </section>

      <section class="section">
        <div class="section-title">
          <div>
            <h2>先覆盖最常见的本地行业</h2>
            <p>每个行业都有自己的内容方向、用户痛点、默认标签和避坑表达。</p>
          </div>
          <RouterLink to="/generate" class="soft-btn inline-flex items-center">开始生成</RouterLink>
        </div>

        <div class="industry-grid">
          <div v-for="item in industries" :key="item.name" class="industry-card">
            <div class="icon"><component :is="item.icon" :size="23" /></div>
            <h3>{{ item.name }}</h3>
            <p>{{ item.desc }}</p>
          </div>
        </div>
      </section>

      <section class="section">
        <div class="section-title">
          <div>
            <h2>普通 AI 给回答，我们给成品</h2>
            <p>把提问、改写、整理格式、复制发布这些动作封装成固定工作流。</p>
          </div>
        </div>

        <div class="feature-grid">
          <div class="feature-card">
            <div class="feature-num">01</div>
            <h3>表单化输入</h3>
            <p>用户只需要填写行业、卖点、人群和目标，不需要会写提示词。</p>
          </div>
          <div class="feature-card">
            <div class="feature-num">02</div>
            <h3>结构化输出</h3>
            <p>一次生成选题、标题、封面、正文、标签、评论和私信话术。</p>
          </div>
          <div class="feature-card">
            <div class="feature-num">03</div>
            <h3>卡片式预览</h3>
            <p>结果像一篇篇可发布的内容作品，而不是一大段普通文本。</p>
          </div>
        </div>
      </section>

      <section class="footer-cta">
        <div>
          <h2>先生成一个内容包看看</h2>
          <p>用示例数据体验完整流程，后续可以接入真实 AI 接口和数据库持久化。</p>
        </div>
        <RouterLink to="/generate" class="primary-btn big-btn inline-flex items-center">进入生成页</RouterLink>
      </section>
    </main>
  </div>
</template>
