<script setup lang="ts">
import { ref } from 'vue'
import type { GeneratedTopic } from '../../types/content'

const props = defineProps<{
  topic: GeneratedTopic
  index: number
}>()

const copied = ref(false)
const emit = defineEmits<{
  preview: [topic: GeneratedTopic]
  regenerate: []
}>()

function fullNote() {
  return `${props.topic.titles[0]}\n\n${props.topic.body}\n\n${props.topic.tags.join(' ')}`
}

async function copyFull() {
  await navigator.clipboard.writeText(fullNote())
  copied.value = true
  window.setTimeout(() => {
    copied.value = false
  }, 1600)
}
</script>

<template>
  <article class="content-card">
    <div class="content-card-head">
      <span class="tag">{{ topic.contentAngle || `内容 ${index + 1}` }}</span>
      <h3>{{ topic.topicTitle }}</h3>
    </div>

    <div class="module">
      <h4>标题方案</h4>
      <div class="title-list">
        <p v-for="title in topic.titles" :key="title">{{ title }}</p>
      </div>
    </div>

    <div class="module">
      <h4>封面文案</h4>
      <div class="cover-strip">
        <span v-for="cover in topic.coverTexts" :key="cover" class="cover-chip">{{ cover }}</span>
      </div>
    </div>

    <div class="module">
      <h4>正文草稿</h4>
      <p class="copy-box whitespace-pre-line">{{ topic.body }}</p>
    </div>

    <div class="module">
      <h4>标签</h4>
      <p class="copy-box">{{ topic.tags.join(' ') }}</p>
    </div>

    <div v-if="topic.commentGuide || topic.privateMessageScript" class="module">
      <h4>评论 / 私信引导</h4>
      <p class="copy-box">
        {{ topic.commentGuide }}
        <br v-if="topic.commentGuide && topic.privateMessageScript" />
        {{ topic.privateMessageScript }}
      </p>
    </div>

    <div class="content-actions">
      <button @click="copyFull">{{ copied ? '已复制' : '复制整篇' }}</button>
      <button @click="emit('preview', topic)">预览这条</button>
      <button @click="emit('regenerate')">重新生成</button>
    </div>
  </article>
</template>
