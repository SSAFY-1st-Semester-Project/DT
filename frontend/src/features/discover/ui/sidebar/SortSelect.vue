<script setup lang="ts">
import type { SortBy } from '../../types/common'
import { ChevronDownIcon } from 'lucide-vue-next'
import { SORT_OPTIONS } from '../../types/common'

defineProps<{
  modelValue: SortBy
}>()

const emit = defineEmits<{
  (e: 'update:modelValue', value: SortBy): void
}>()

function handleChange(event: Event) {
  const value = (event.target as HTMLSelectElement).value as SortBy
  emit('update:modelValue', value)
}
</script>

<template>
  <div class="relative group">
    <select
      :value="modelValue"
      class="appearance-none bg-white border border-gray-200 rounded-lg px-3 py-1.5 pr-8 text-sm font-medium text-main cursor-pointer hover:border-gray-300 focus:outline-none focus:ring-2 focus:ring-primary/20 transition-all"
      @change="handleChange"
    >
      <option
        v-for="option in SORT_OPTIONS"
        :key="option.value"
        :value="option.value"
      >
        {{ option.label }}
      </option>
    </select>
    <ChevronDownIcon class="absolute right-2.5 top-1/2 -translate-y-1/2 w-4 h-4 text-muted pointer-events-none" />
  </div>
</template>
