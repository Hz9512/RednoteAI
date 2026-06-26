<script setup lang="ts">
import { BadgeCheck, ChevronRight } from 'lucide-vue-next'
import type { IndustryTemplate } from '../../types/content'

defineProps<{
  industries: IndustryTemplate[]
  modelValue: string
}>()

defineEmits<{
  'update:modelValue': [value: string]
  selected: [industry: IndustryTemplate]
}>()
</script>

<template>
  <div class="grid grid-cols-1 gap-3 sm:grid-cols-2">
    <button
      v-for="item in industries"
      :key="item.id"
      type="button"
      class="rounded-card border bg-white p-4 text-left transition hover:-translate-y-0.5 hover:shadow-card"
      :class="modelValue === item.industryName ? 'border-primary ring-4 ring-primary/10' : 'border-[#eeeeee]'"
      @click="$emit('update:modelValue', item.industryName); $emit('selected', item)"
    >
      <div class="flex items-start justify-between gap-3">
        <div>
          <div class="flex items-center gap-2">
            <h3 class="font-semibold text-ink">{{ item.industryName }}</h3>
            <span v-if="item.recommended" class="inline-flex items-center gap-1 rounded-full bg-primaryLight px-2 py-0.5 text-[11px] font-semibold text-primary">
              <BadgeCheck :size="12" /> 推荐
            </span>
          </div>
          <p class="mt-2 line-clamp-2 text-xs leading-relaxed text-muted">{{ item.industryDesc }}</p>
        </div>
        <ChevronRight :size="17" class="mt-1 text-[#b5b5b5]" />
      </div>
    </button>
  </div>
</template>
