<script setup>
import { ChevronDown } from 'lucide-vue-next'
import { cn } from '@/lib/utils'

defineProps({
  count: { type: Number, default: 0 },
  activeColor: { type: String, default: 'primary' },
})
</script>

<template>
  <Button
    variant="outline"
    rounded="full"
    class="gap-x-1.5 transition-all duration-200"
    :class="cn(
      count > 0 && activeColor === 'primary' && 'border-primary text-primary! bg-primary/5 hover:bg-primary/10',
      count > 0 && activeColor === 'accent' && 'border-accent text-accent! bg-accent/5 hover:bg-accent/10',
      count === 0 && 'hover:bg-gray-50 text-muted hover:text-main hover:border-gray-300',
    )"
  >
    <slot name="icon" />
    <span><slot /></span>

    <span
      v-if="count > 0"
      class="flex items-center justify-center w-4 h-4 rounded-full text-white text-[10px] font-bold shadow-sm"
      :class="activeColor === 'primary' ? 'bg-primary' : 'bg-accent'"
    >
      {{ count }}
    </span>
    <ChevronDown v-else class="w-3.5 h-3.5 opacity-50" />
  </Button>
</template>
