<script setup lang="ts">
import { onMounted } from 'vue'
import { RouterLink } from 'vue-router'
import AppHeader from '../../components/layout/AppHeader.vue'
import { deleteHistory } from '../../api/content'
import { useContentStore } from '../../store/content'

const store = useContentStore()

async function removeRecord(taskId: number) {
  await deleteHistory(taskId)
  await store.loadHistory()
}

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
          <h2>历史记录</h2>
          <p>每次生成结果都会写入后端数据库，方便后续查看、复用和删除。</p>
        </div>
        <RouterLink to="/generate" class="soft-btn inline-flex items-center">继续生成</RouterLink>
      </div>

      <div class="history-list">
        <article v-for="record in store.history" :key="record.taskId" class="history-card">
          <div class="history-cover">
            {{ record.industry }}<br />
            内容包
          </div>
          <div class="history-info">
            <h3>{{ record.shopName || record.industry }}</h3>
            <p>{{ record.summary }}</p>
            <div class="history-meta">
              <span>{{ record.industry }}</span>
              <span>{{ record.contentGoal }}</span>
              <span>{{ new Date(record.createdAt).toLocaleString() }}</span>
            </div>
            <div class="flex flex-wrap gap-2">
              <RouterLink class="ghost-btn inline-flex items-center" to="/generate">查看详情</RouterLink>
              <button class="ghost-btn" @click="removeRecord(record.taskId)">删除</button>
            </div>
          </div>
        </article>
      </div>

      <div v-if="!store.history.length" class="panel">
        <h3 style="margin: 0 0 10px">还没有历史记录</h3>
        <p class="panel-subtitle" style="margin-bottom: 0">去生成页创建第一套内容包。</p>
      </div>
    </main>
  </div>
</template>
