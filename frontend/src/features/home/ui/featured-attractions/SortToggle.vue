<script setup lang="ts">
import type { SortOption } from '../../types/domain'

defineProps<{
  modelValue: SortOption
}>()

const emit = defineEmits<{
  (e: 'update:modelValue', value: SortOption): void
}>()
</script>

<template>
  <div class="flex w-fit items-center p-1 bg-gray-100/80 rounded-lg gap-1">
    <button
      class="px-3 py-1 text-xs font-medium rounded-md transition-all duration-200"
      :class="modelValue === 'popular'
        ? 'bg-white text-gray-900 shadow-sm'
        : 'text-gray-500 hover:text-gray-900 hover:bg-gray-200/50'"
      @click="emit('update:modelValue', 'popular')"
    >
      인기순
    </button>
    <button
      class="px-3 py-1 text-xs font-medium rounded-md transition-all duration-200"
      :class="modelValue === 'recent'
        ? 'bg-white text-gray-900 shadow-sm'
        : 'text-gray-500 hover:text-gray-900 hover:bg-gray-200/50'"
      @click="emit('update:modelValue', 'recent')"
    >
      최신순
    </button>
  </div>
</template>
