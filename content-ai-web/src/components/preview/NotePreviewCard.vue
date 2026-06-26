<script setup lang="ts">
defineProps<{
  coverText: string
  title: string
  summary: string
  tags: string[]
  tone?: 'pink' | 'warm' | 'green'
}>()
</script>

<template>
  <article class="note-card">
    <div class="cover" :class="{ alt: tone === 'warm', green: tone === 'green' }">
      {{ coverText }}
    </div>
    <div class="note-body">
      <div class="note-title">{{ title }}</div>
      <div class="note-desc">{{ summary }}</div>
      <div class="note-meta">
        <span class="avatar"><i></i> 本地商家</span>
        <span>{{ tags.slice(0, 2).join(' ') }}</span>
      </div>
    </div>
  </article>
</template>
