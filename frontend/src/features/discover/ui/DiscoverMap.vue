<script setup lang="ts">
import { ChevronDown, RotateCw } from 'lucide-vue-next'
import { storeToRefs } from 'pinia'
import { useDiscoverStore } from '../store'

defineProps<{ isLoading: boolean }>()

const store = useDiscoverStore()
const { currentAddress } = storeToRefs(store)

function handleSearchInMap() {
  // [TODO] 실제 구현 시 카카오/네이버 맵 인스턴스에서 bounds 가져오기
  // const bounds = mapInstance.getBounds()
  // const centerAddress = ...

  // 예시 데이터 업데이트
  store.setMapBounds({
    minLat: 37.70,
    maxLat: 37.85,
    minLng: 128.80,
    maxLng: 129.00,
  }, '대전 서구')

  // eslint-disable-next-line no-console
  console.log('지도 기반 스토어 업데이트 완료')
}
</script>

<template>
  <div class="flex-1 relative bg-gray-50">
    <div class="absolute top-6 left-1/2 -translate-x-1/2 z-30 flex flex-col items-center gap-3">
      <button class="bg-white px-5 py-3 rounded-full shadow-lg border border-gray-100 flex items-center gap-2 hover:bg-gray-50 transition-transform active:scale-95">
        <span class="font-bold text-main text-sm">{{ currentAddress }}</span>
        <ChevronDown class="w-4 h-4 text-muted" />
      </button>

      <button
        class="bg-primary text-white px-4 py-2 rounded-full shadow-lg text-xs font-bold flex items-center gap-1.5 hover:bg-primary-hover transition-colors"
        @click="handleSearchInMap"
      >
        <RotateCw class="w-3.5 h-3.5" :class="{ 'animate-spin': isLoading }" />
        현 지도에서 검색
      </button>
    </div>
  </div>
</template>
