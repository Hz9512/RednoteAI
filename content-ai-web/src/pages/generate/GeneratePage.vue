<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import AppHeader from '../../components/layout/AppHeader.vue'
import GenerateForm from '../../components/business/GenerateForm.vue'
import GeneratedContentCard from '../../components/business/GeneratedContentCard.vue'
import { useContentStore } from '../../store/content'
import type { GeneratedTopic } from '../../types/content'

const store = useContentStore()
const previewTopic = ref<GeneratedTopic | null>(null)

onMounted(async () => {
  try {
    await store.loadIndustries()
    await store.loadHistory()
  } catch {
    // 页面上会展示 store.error。
  }
})

const preview = computed(() => {
  const topic = previewTopic.value || store.currentResult?.topics?.[0]
  return {
    coverText: topic?.coverTexts?.[0] || '配眼镜\n别只问多少钱',
    title: topic?.titles?.[0] || '第一次配眼镜，一定要看懂这 5 个细节',
    summary:
      topic?.body?.slice(0, 96) ||
      '很多人第一次配眼镜，最容易犯的错误就是只问价格。但真正影响佩戴体验的，是验光、瞳距和镜框选择。',
    tags: topic?.tags || ['#配眼镜', '#验光', '#配镜避坑'],
  }
})

async function submitGenerate() {
  try {
    const result = await store.submitGenerate()
    previewTopic.value = result.topics[0] || null
  } catch {
    // 页面上会展示 store.error。
  }
}

function handlePreview(topic: GeneratedTopic) {
  previewTopic.value = topic
}
</script>

<template>
  <div class="app-shell">
    <AppHeader />

    <main class="app-main">
      <div v-if="store.error" class="panel" style="margin-bottom: 18px; border-color: rgba(255, 36, 66, 0.24)">
        <h3 style="margin: 0 0 8px">后端连接异常</h3>
        <p class="panel-subtitle" style="margin-bottom: 0">{{ store.error }}</p>
      </div>

      <div class="workspace">
        <aside class="panel sticky">
          <h2 class="panel-title">填写内容需求</h2>
          <p class="panel-subtitle">信息越具体，生成的内容越像真实可发布笔记。</p>

          <GenerateForm
            v-model="store.currentInput"
            :industries="store.industries"
            :loading="store.loading"
            @submit="submitGenerate"
            @clear="store.clearForm"
            @example="store.useExample"
          />
        </aside>

        <section>
          <div class="result-toolbar">
            <div>
              <h2>本次内容包</h2>
              <p class="panel-subtitle" style="margin-bottom: 0">
                {{ store.currentResult ? `${store.currentResult.topics.length} 条小红书笔记，适合${store.currentInput.contentGoal}。` : '生成后会按模块展示选题、标题、封面、正文、标签和话术。' }}
              </p>
            </div>
            <span class="status-pill">{{ store.loading ? '生成中...' : store.currentResult ? '已生成示例' : '等待生成' }}</span>
          </div>

          <div v-if="store.loading" class="panel" style="margin-bottom: 18px">
            <h3 style="margin: 0 0 16px">AI 正在生成内容包...</h3>
            <div class="generator-state">
              <div class="state-item"><span class="state-dot"></span>正在分析行业痛点</div>
              <div class="state-item"><span class="state-dot"></span>正在生成选题角度</div>
              <div class="state-item"><span class="state-dot"></span>正在优化标题和封面文案</div>
              <div class="state-item"><span class="state-dot"></span>正在整理成小红书发布格式</div>
            </div>
          </div>

          <div v-if="store.currentResult && !store.loading">
            <GeneratedContentCard
              v-for="(topic, index) in store.currentResult.topics"
              :key="`${store.currentResult.taskId}-${index}`"
              :topic="topic"
              :index="index"
              @preview="handlePreview"
              @regenerate="submitGenerate"
            />
          </div>

          <div v-if="!store.currentResult && !store.loading" class="panel">
            <h3 style="margin: 0 0 12px">生成结果会显示在这里</h3>
            <p class="panel-subtitle" style="margin-bottom: 0">点击左侧“示例数据”再生成，可以快速看到完整内容包效果。</p>
          </div>
        </section>

        <aside class="panel sticky">
          <h2 class="panel-title">实时预览</h2>
          <p class="panel-subtitle">模拟内容在小红书卡片里的视觉感觉。</p>

          <div class="preview-phone">
            <div class="phone-screen">
              <div class="phone-header">
                <span>发现</span>
                <span>•••</span>
              </div>
              <div class="phone-note">
                <div class="phone-cover">{{ preview.coverText }}</div>
                <div class="phone-title">{{ preview.title }}</div>
                <p class="phone-desc">{{ preview.summary }}...</p>
                <div class="phone-tags">
                  <span v-for="tag in preview.tags.slice(0, 4)" :key="tag">{{ tag }}</span>
                </div>
                <div class="phone-footer">
                  <span>{{ store.currentInput.shopName || '本地商家' }}</span>
                  <span>热度 · 互动 · 收藏</span>
                </div>
              </div>
            </div>
          </div>
        </aside>
      </div>
    </main>
  </div>
</template>
