<script setup lang="ts">
import type { PlaceBasic } from '../types/domain'
import type { Place } from '@/features/discover/types/domain'
import { CheckIcon, MapPinIcon, PencilIcon } from 'lucide-vue-next'
import {
  StepperIndicator,
  StepperItem,
  StepperRoot,
  StepperSeparator,
  StepperTitle,
  StepperTrigger,
} from 'reka-ui'
import { usePlaceDetailQuery } from '@/features/place/queries/usePlaceDetailQuery'
import Step1PlaceSearch from './write/Step1PlaceSearch.vue'
import Step2DiaryForm from './write/Step2DiaryForm.vue'

const route = useRoute()
const currentStep = ref(1)
const selectedPlace = ref<PlaceBasic | null>(null)

// 1. Query String 감지
const attractionIdParam = computed(() => {
  const id = route.query.attractionId
  return id ? Number(id) : 0
})

// 2. 데이터 페칭 (attractionId가 있을 때만 유효한 ID가 전달됨)
const { data: placeData, isLoading: isPlaceLoading } = usePlaceDetailQuery(attractionIdParam)

// 3. 데이터가 로드되면 Step 2로 이동
watch(placeData, (newPlace) => {
  if (newPlace) {
    selectedPlace.value = { id: newPlace.id, name: newPlace.name } // 타입이 호환된다고 가정
    currentStep.value = 2
  }
}, { immediate: true })

const steps = [
  { step: 1, title: '장소 선택', icon: MapPinIcon },
  { step: 2, title: '일기 작성', icon: PencilIcon },
]

function handlePlaceSelect(place: Place) {
  selectedPlace.value = { id: place.id, name: place.name }
  currentStep.value = 2
}
</script>

<template>
  <div class="h-[calc(100vh-4rem-1px)] bg-white flex flex-col overflow-hidden">
    <div v-if="attractionIdParam && isPlaceLoading" class="h-full w-full flex items-center justify-center">
      <div class="text-gray-500 font-medium animate-pulse">
        장소 정보를 불러오는 중...
      </div>
    </div>

    <StepperRoot
      v-else
      v-model="currentStep"
      class="flex flex-col h-full w-full"
    >
      <div class="w-full max-w-3xl mx-auto px-4 pt-6 md:pt-10 pb-6 shrink-0 z-10 bg-white">
        <div class="flex w-full items-start justify-center gap-2">
          <StepperItem
            v-for="item in steps"
            :key="item.step"
            :step="item.step"
            class="group relative flex flex-1 flex-col items-center justify-center gap-3"
          >
            <StepperTrigger
              class="relative flex h-12 w-12 items-center justify-center rounded-full border-2 border-gray-100 bg-white transition-all group-data-[state=active]:border-indigo-600 group-data-[state=active]:bg-indigo-600 group-data-[state=active]:text-white group-data-[state=completed]:border-indigo-600 group-data-[state=completed]:bg-white group-data-[state=completed]:text-indigo-600 outline-none focus:ring-2 focus:ring-indigo-500 focus:ring-offset-2 disabled:cursor-default"
              :disabled="true"
            >
              <StepperIndicator>
                <CheckIcon v-if="currentStep > item.step" class="h-6 w-6" />
                <component :is="item.icon" v-else class="h-6 w-6" />
              </StepperIndicator>
            </StepperTrigger>

            <div class="text-center">
              <StepperTitle class="text-sm font-bold text-gray-900 transition-colors group-data-[state=inactive]:text-gray-400">
                {{ item.title }}
              </StepperTitle>
            </div>

            <StepperSeparator
              v-if="item.step !== steps[steps.length - 1]!.step"
              class="absolute left-[calc(50%+28px)] top-6 h-0.5 w-[calc(100%-56px)] bg-gray-100 group-data-[state=completed]:bg-indigo-600 transition-colors duration-500"
            />
          </StepperItem>
        </div>
      </div>

      <div class="flex-1 w-full relative min-h-0 overflow-hidden">
        <Transition mode="out-in" name="step-fade">
          <div v-if="currentStep === 1" key="step1" class="w-full h-full">
            <Step1PlaceSearch @select="handlePlaceSelect" />
          </div>

          <div v-else-if="currentStep === 2 && selectedPlace" key="step2" class="w-full h-full overflow-y-auto bg-white">
            <div class="max-w-3xl mx-auto px-4 py-8 md:py-12">
              <Step2DiaryForm
                :place="selectedPlace"
                @back="currentStep = 1"
              />
            </div>
          </div>
        </Transition>
      </div>
    </StepperRoot>
  </div>
</template>

<style scoped>
/* 스타일 동일 유지 */
.step-fade-enter-active,
.step-fade-leave-active {
  transition: all 0.4s cubic-bezier(0.4, 0, 0.2, 1);
}

.step-fade-enter-from {
  opacity: 0;
  transform: translateY(10px);
}

.step-fade-leave-to {
  opacity: 0;
  transform: translateY(-10px);
}
</style>
