<script setup lang="ts">
defineProps<{
  currentPage: number
  totalPages: number
  hasNext: boolean
  hasPrev: boolean
}>()

const emit = defineEmits<{
  (e: 'change', page: number): void
}>()
</script>

<template>
  <div class="flex justify-center items-center gap-4 mt-12">
    <Button
      variant="ghost"
      :disabled="!hasPrev"
      @click="emit('change', currentPage - 1)"
    >
      &larr; 이전
    </Button>

    <span class="text-sm font-medium text-gray-600">
      Page <span class="text-gray-900 font-bold">{{ currentPage }}</span> of {{ totalPages }}
    </span>

    <Button
      variant="ghost"
      :disabled="!hasNext"
      @click="emit('change', currentPage + 1)"
    >
      다음 &rarr;
    </button>
  </div>
</template>
