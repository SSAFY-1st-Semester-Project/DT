<script setup lang="ts">
import type { VariantProps } from 'class-variance-authority'
import { cva } from 'class-variance-authority'
import { UserIcon } from 'lucide-vue-next'
import { computed, ref, watch } from 'vue'

import { cn } from '@/lib/utils'

const props = withDefaults(defineProps<Props>(), {
  size: 'base',
})

// 2. CVA 정의: 여기서 크기와 기본 모양을 결정
const avatarVariants = cva(
  'relative flex items-center justify-center shrink-0 overflow-hidden rounded-full bg-gray-100 text-gray-500 font-bold uppercase',
  {
    variants: {
      size: {
        sm: 'h-8 w-8 text-xs', // 32px (헤더, 다이어리 작성자)
        base: 'h-10 w-10 text-sm', // 40px (여행지 등록자)
        lg: 'h-28 w-28 text-4xl', // 112px (프로필 페이지)
      },
    },
    defaultVariants: {
      size: 'base',
    },
  },
)

// Props 정의
interface Props {
  src?: string | null
  alt?: string
  name?: string
  size?: VariantProps<typeof avatarVariants>['size']
  class?: string
}

const isError = ref(false)

// src가 바뀌면 에러 상태 초기화
watch(() => props.src, () => {
  isError.value = false
})

function handleError() {
  isError.value = true
}

// 3. 렌더링 로직: 이미지 유효 ? 이미지 : (이름 ? 이니셜 : 기본아이콘)
const shouldShowImage = computed(() => props.src && !isError.value)
</script>

<template>
  <div :class="cn(avatarVariants({ size }), props.class)">
    <img
      v-if="shouldShowImage"
      :src="props.src ?? undefined"
      :alt="alt ?? name ?? 'Avatar'"
      class="h-full w-full object-cover transition-transform duration-500"
      @error="handleError"
    >

    <span v-else-if="name" class="flex h-full w-full items-center justify-center">
      {{ name.charAt(0) }}
    </span>

    <UserIcon v-else class="h-[60%] w-[60%] opacity-50" />
  </div>
</template>
