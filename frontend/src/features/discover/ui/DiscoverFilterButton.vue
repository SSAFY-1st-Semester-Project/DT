<script setup>
import { ChevronDown } from 'lucide-vue-next'
import { computed } from 'vue'
import { cn } from '@/lib/utils'

const props = defineProps({
  count: { type: Number, default: 0 },
  activeColor: { type: String, default: 'primary' },
})

const colorMap = {
  primary: {
    button: 'border-primary text-primary! bg-primary/5 hover:bg-primary/10',
    badge: 'bg-primary',
  },
  pink: {
    button: 'border-pink-500 text-pink-500! bg-pink-50 hover:bg-pink-100',
    badge: 'bg-pink-500',
  },
}

const activeStyle = computed(() => colorMap[props.activeColor] || colorMap.primary)
</script>

<template>
  <Button
    variant="outline"
    rounded="full"
    class="gap-x-1.5 transition-all duration-200"
    :class="cn(
      count > 0
        ? activeStyle.button
        : 'hover:bg-gray-50 text-muted hover:text-main hover:border-gray-300',
    )"
  >
    <slot name="icon" />
    <span><slot /></span>

    <span
      v-if="count > 0"
      class="flex items-center justify-center w-4 h-4 rounded-full text-white text-[10px] font-bold shadow-sm"
      :class="activeStyle.badge"
    >
      {{ count }}
    </span>
    <ChevronDown v-else class="w-3.5 h-3.5 opacity-50" />
  </Button>
</template>
