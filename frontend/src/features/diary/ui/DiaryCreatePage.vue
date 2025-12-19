<script setup lang="ts">
import { CheckIcon, MapPinIcon, PencilIcon } from 'lucide-vue-next'
import {
  StepperIndicator,
  StepperItem,
  StepperRoot,
  StepperSeparator,
  StepperTitle,
  StepperTrigger,
} from 'reka-ui'
import Step1PlaceSearch from './write/Step1PlaceSearch.vue'
import Step2DiaryForm from './write/Step2DiaryForm.vue'

const currentStep = ref(1)
const selectedPlace = ref<any>(null)

const steps = [
  { step: 1, title: '장소 선택', icon: MapPinIcon },
  { step: 2, title: '일기 작성', icon: PencilIcon },
]

function handlePlaceSelect(place: any) {
  selectedPlace.value = place
  currentStep.value = 2
}
</script>

<template>
  <div class="h-screen bg-white flex flex-col overflow-hidden">
    <StepperRoot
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
              class="absolute left-[calc(50%+28px)] top-6 h-[2px] w-[calc(100%-56px)] bg-gray-100 group-data-[state=completed]:bg-indigo-600 transition-colors duration-500"
            />
          </StepperItem>
        </div>
      </div>

      <div class="flex-1 w-full relative min-h-0">
        <Transition mode="out-in" name="step-fade">
          <div v-if="currentStep === 1" key="step1" class="w-full h-full">
            <Step1PlaceSearch @select="handlePlaceSelect" />
          </div>

          <div v-else-if="currentStep === 2" key="step2" class="w-full h-full overflow-y-auto bg-white">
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
