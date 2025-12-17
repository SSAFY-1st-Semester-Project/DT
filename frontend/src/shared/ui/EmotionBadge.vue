<script setup lang="ts">
const props = defineProps<{
  emotionId: number | null | undefined
}>()

const emotion = computed(() => {
  const found = EMOTION_OPTIONS.find(e => e.id === props.emotionId)

  return found || {
    label: '기타',
    icon: '👀',
    theme: {
      main: 'text-gray-600',
      subtle: 'bg-gray-50',
      border: 'border-gray-200',
    },
  }
})
</script>

<template>
  <span
    class="inline-flex items-center gap-1 px-3 py-2 rounded-full border text-xs font-bold transition-colors select-none"
    :class="[emotion.theme.subtle, emotion.theme.border, emotion.theme.main]"
  >
    <span>{{ emotion.icon }}</span>
    <span>{{ emotion.label }}</span>
  </span>
</template>
