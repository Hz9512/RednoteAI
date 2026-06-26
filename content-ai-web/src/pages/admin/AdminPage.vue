<script setup lang="ts">
import { onMounted } from 'vue'
import { Bot, Database, FileText, Settings } from 'lucide-vue-next'
import AppHeader from '../../components/layout/AppHeader.vue'
import { useContentStore } from '../../store/content'

const store = useContentStore()

onMounted(async () => {
  try {
    await store.loadIndustries()
    await store.loadHistory()
  } catch {
    // 页面上会展示 store.error。
  }
})
</script>

<template>
  <div class="app-shell">
    <AppHeader />

    <main class="app-main">
      <div v-if="store.error" class="panel" style="margin-bottom: 18px; border-color: rgba(255, 36, 66, 0.24)">
        <h3 style="margin: 0 0 8px">后端连接异常</h3>
        <p class="panel-subtitle" style="margin-bottom: 0">{{ store.error }}</p>
      </div>

      <div class="section-title">
        <div>
          <h2>后台配置</h2>
          <p>维护行业模板、提示词模板、模型配置和生成记录。</p>
        </div>
      </div>

      <div class="grid gap-[18px] lg:grid-cols-[1fr_1fr]">
        <section class="panel">
          <div class="mb-5 flex items-center gap-3">
            <Database class="text-primary" :size="24" />
            <h2 class="panel-title">行业模板</h2>
          </div>
          <div class="grid gap-3">
            <div v-for="item in store.industries" :key="item.id" class="glass-card">
              <div class="flex items-center justify-between gap-3">
                <h3 class="m-0 text-[17px] font-bold">{{ item.industryName }}</h3>
                <span class="status-pill">启用</span>
              </div>
              <p class="mt-2 text-sm leading-7 text-muted">{{ item.industryDesc }}</p>
            </div>
          </div>
        </section>

        <section class="grid gap-[18px]">
          <div class="panel">
            <div class="mb-4 flex items-center gap-3">
              <FileText class="text-primary" :size="24" />
              <h2 class="panel-title">提示词模板</h2>
            </div>
            <textarea
              class="field-input min-h-60 resize-none"
              value="你是一名资深小红书本地生活运营专家。请根据 {{industry}}、{{shopName}}、{{targetUser}}、{{sellingPoints}} 生成结构化内容包，输出 JSON，不使用绝对化承诺。"
            />
          </div>

          <div class="feature-grid">
            <div class="feature-card">
              <Bot class="mb-4 text-primary" :size="24" />
              <h3>模型配置</h3>
              <p>支持 OpenAI 兼容接口，可配置 API Base URL、模型 ID、温度和最大 token。</p>
            </div>
            <div class="feature-card">
              <Settings class="mb-4 text-primary" :size="24" />
              <h3>生成记录</h3>
              <p>当前已有 {{ store.history.length }} 条生成记录，可在历史页查看详情和删除。</p>
            </div>
          </div>
        </section>
      </div>
    </main>
  </div>
</template>
