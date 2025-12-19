<script setup lang="ts">
import type { PlaceDetail } from '../../types/domain'
import { useBookmarkMutation } from '../../queries/useBookmarkMutation'
import AiReport from './AiReport.vue'
import LatestDiaries from './LatestDiaries.vue'
import MapContainer from './MapContainer.vue'

const props = defineProps<{
  place: PlaceDetail
}>()

function copyAddress(address: string) {
  navigator.clipboard.writeText(address)
  // eslint-disable-next-line no-alert
  alert('주소가 복사되었습니다!')
}

const { mutate: toggleBookmark, isPending } = useBookmarkMutation(computed(() => props.place.id))

function handleBookmark() {
  // 현재 상태(isBookmarked)를 넘겨주면, 훅 내부에서 판단하여 반대 요청을 보냄
  toggleBookmark(props.place.isBookmarked)
}
</script>

<template>
  <div class="grid grid-cols-1 lg:grid-cols-12 gap-12 lg:gap-20 items-start">
    <div class="lg:col-span-5 flex flex-col gap-8 lg:order-2">
      <div class="relative w-full rounded-lg bg-gray-100 overflow-hidden pb-[50%] lg:pb-[75%] h-0">
        <MapContainer
          class="absolute top-0 left-0 w-full h-full"
          :latitude="place.latitude"
          :longitude="place.longitude"
        />
      </div>

      <div class="flex flex-col">
        <div class="flex items-start justify-between py-4 border-b border-gray-100">
          <span class="text-sm font-semibold text-gray-900 min-w-[60px]">주소</span>
          <div class="text-right flex-1 pl-4">
            <p class="text-sm text-gray-600 leading-snug mb-2">
              {{ place.address }}
            </p>
            <button
              class="text-xs text-indigo-600 font-medium hover:underline"
              @click="copyAddress(place.address)"
            >
              주소 복사
            </button>
          </div>
        </div>

        <div class="flex items-center justify-between py-4 border-b border-gray-100">
          <span class="text-sm font-semibold text-gray-900">위치</span>
          <span class="text-sm text-gray-500 font-mono">{{ place.latitude.toFixed(4) }}, {{ place.longitude.toFixed(4) }}</span>
        </div>
      </div>

      <div class="pt-2">
        <button
          :disabled="isPending"
          class="w-full py-4 font-medium text-lg transition-all flex items-center justify-center gap-2 rounded-lg border cursor-pointer"
          :class="[
            place.isBookmarked
              ? 'bg-primary/10 border-primary text-primary hover:bg-primary/20'
              : 'bg-primary border-transparent text-white hover:bg-primary/90 shadow-md',
          ]"
          @click="handleBookmark"
        >
          <span class="text-xl transition-transform active:scale-125">
            {{ place.isBookmarked ? '♥' : '♡' }}
          </span>

          <span>
            {{ place.isBookmarked ? '저장됨' : '북마크 저장' }}
          </span>
        </button>

        <p class="text-center text-xs text-gray-400 mt-3">
          {{ place.isBookmarked ? '나의 관심 목록에 저장되었습니다.' : '관심 있는 장소라면 저장해보세요.' }}
        </p>
      </div>
    </div>

    <div class="lg:col-span-7 lg:order-1">
      <h3 class="text-xl font-bold mb-8 flex items-center gap-2">
        <span class="w-8 h-px bg-black" />
        이 여행지는…
      </h3>

      <div class="text-lg leading-relaxed text-gray-700 whitespace-pre-wrap tracking-wide">
        {{ place.description }}
      </div>

      <AiReport :place-id="place.id" />

      <LatestDiaries :place-id="place.id" />
    </div>
  </div>
</template>
