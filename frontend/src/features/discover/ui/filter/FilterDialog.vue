<script setup lang="ts">
import { XIcon } from 'lucide-vue-next'
import {
  DialogClose,
  DialogContent,
  DialogOverlay,
  DialogPortal,
  DialogRoot,
  DialogTitle,
  DialogTrigger,
} from 'reka-ui'

defineProps({
  title: { type: String, required: true },
})

const emit = defineEmits(['open', 'cancel', 'submit'])

// Dialog 열릴 때 emit
const open = ref(false)
watch(open, (newVal) => {
  if (newVal) {
    emit('open')
  }
})
</script>

<template>
  <DialogRoot v-model:open="open">
    <DialogTrigger as-child>
      <slot name="trigger" />
    </DialogTrigger>
    <DialogPortal>
      <DialogOverlay class="fixed inset-0 bg-black/40 z-50 backdrop-blur-sm data-[state=open]:animate-overlayShow" />
      <DialogContent class="fixed left-1/2 top-1/2 max-h-[85vh] w-[90vw] max-w-[520px] -translate-x-1/2 -translate-y-1/2 rounded-2xl bg-white p-6 shadow-[hsl(206_22%_7%/35%)_0px_10px_38px_-10px,hsl(206_22%_7%/20%)_0px_10px_20px_-15px] focus:outline-none z-[60]">
        <DialogTitle class="text-xl font-bold text-main mb-6 flex items-center gap-2">
          {{ title }}
        </DialogTitle>

        <slot />

        <div class="flex justify-end gap-3 mt-8">
          <DialogClose as-child>
            <Button size="lg" variant="ghost" @click="emit('cancel')">
              취소
            </Button>
          </DialogClose>
          <DialogClose as-child>
            <Button size="lg" variant="primary" @click="emit('submit')">
              적용하기
            </Button>
          </DialogClose>
        </div>

        <DialogClose class="absolute top-4 right-4 text-muted hover:text-main p-2 rounded-full hover:bg-gray-100 transition-colors">
          <XIcon class="w-4 h-4" />
        </DialogClose>
      </DialogContent>
    </DialogPortal>
  </DialogRoot>
</template>
