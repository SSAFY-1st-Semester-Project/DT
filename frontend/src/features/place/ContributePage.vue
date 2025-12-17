<script setup lang="ts">
import {
  AlertCircleIcon,
  CameraIcon,
  MapPinIcon,
  SearchIcon,
  UploadCloudIcon,
  XIcon,
} from 'lucide-vue-next'
import Container from '@/components/ui/Container.vue'
import { usePlaceCreate } from '@/features/place/composables/usePlaceCreate'
import { CATEGORY_OPTIONS } from '@/shared/model/place/constants'

const {
  form,
  baseAddress,
  detailAddress,
  photoPreview,
  fileInputRef,
  isOverviewValid,
  overviewError,
  isFormValid,
  mapContainer,
  handleFileChange,
  removePhoto,
  openAddressSearch,
  handleSubmit,
} = usePlaceCreate()
</script>

<template>
  <div class="py-12 md:py-20 bg-white min-h-screen">
    <Container class="max-w-3xl">
      <div class="mb-12">
        <h1 class="text-3xl md:text-4xl font-bold text-gray-900 mb-3 font-serif">
          새 여행지 등록
        </h1>
        <p class="text-gray-500 text-lg">
          지도에서 장소를 찍고 당신의 이야기를 들려주세요.
        </p>
      </div>

      <form @submit.prevent="handleSubmit">
        <section class="mb-16">
          <label class="text-lg font-bold mb-4 flex items-center gap-2">
            <CameraIcon class="w-5 h-5 text-gray-400" /> 대표 사진 <span class="text-red-500">*</span>
          </label>
          <div v-if="!photoPreview" class="w-full aspect-video rounded-xl border-2 border-dashed border-gray-200 hover:border-primary hover:bg-indigo-50/30 transition-all flex flex-col items-center justify-center cursor-pointer group" @click="fileInputRef?.click()">
            <UploadCloudIcon class="w-8 h-8 text-gray-400 mb-2 group-hover:text-primary" />
            <p class="font-medium text-gray-700">
              사진 업로드
            </p>
          </div>
          <div v-else class="relative w-full aspect-video rounded-xl overflow-hidden">
            <img :src="photoPreview" class="w-full h-full object-cover">
            <button type="button" class="absolute top-4 right-4 p-2 bg-black/50 text-white rounded-full" @click="removePhoto">
              <XIcon class="w-5 h-5" />
            </button>
          </div>
          <input ref="fileInputRef" type="file" accept="image/*" class="hidden" @change="handleFileChange">
        </section>

        <section class="mb-16 space-y-8">
          <div class="group">
            <label class="block text-sm font-semibold text-gray-700 mb-2">장소 이름 <span class="text-red-500">*</span></label>
            <input v-model="form.name" type="text" placeholder="어디인가요?" class="w-full py-3 border-b-2 border-gray-200 focus:border-primary outline-none text-xl font-medium transition-colors">
          </div>
          <div class="group">
            <label class="block text-sm font-semibold text-gray-700 mb-2">카테고리 <span class="text-red-500">*</span></label>
            <select v-model="form.contentTypeId" class="w-full px-4 py-3 rounded-lg bg-gray-50 border-none focus:ring-2 focus:ring-primary outline-none appearance-none">
              <option :value="null" disabled>
                카테고리 선택
              </option>
              <option v-for="opt in CATEGORY_OPTIONS" :key="opt.id" :value="opt.id">
                {{ opt.label }}
              </option>
            </select>
          </div>
        </section>

        <section class="mb-16 space-y-4">
          <div class="flex items-center gap-2">
            <MapPinIcon class="w-6 h-6 text-primary" /><h3 class="text-xl font-bold">
              위치 정보 <span class="text-red-500">*</span>
            </h3>
          </div>
          <div class="relative w-full aspect-video bg-gray-50 rounded-2xl overflow-hidden shadow-sm">
            <div ref="mapContainer" class="w-full h-full" />
            <div class="absolute top-4 left-4 right-4 md:w-96 z-20 bg-white rounded-xl shadow-xl ring-1 ring-black/5">
              <div class="flex items-center border-b border-gray-300 bg-gray-50/50">
                <input :value="baseAddress || '지도를 클릭하세요'" readonly class="w-full px-4 py-3 text-sm font-bold outline-none cursor-pointer" @click="openAddressSearch">
                <Button variant="ghost" class="mr-0.5" @click="openAddressSearch">
                  <SearchIcon class="w-4 h-4" />
                </Button>
              </div>
              <input v-model="detailAddress" placeholder="상세 위치 (예: 소나무 아래)" class="w-full px-4 py-3 text-sm outline-none">
            </div>
          </div>
          <div class="flex w-full justify-center text-gray-500 text-sm font-medium">
            지도를 클릭하면 위치가 자동으로 입력됩니다.
          </div>
        </section>

        <section class="mb-20">
          <div class="flex justify-between items-end mb-4">
            <label class="text-lg font-bold">상세 설명 <span class="text-red-500">*</span></label>
            <span class="text-sm font-medium" :class="isOverviewValid ? 'text-primary' : 'text-gray-400'">{{ form.overview.length }} / 10자</span>
          </div>
          <textarea v-model="form.overview" maxlength="300" rows="6" class="w-full p-5 rounded-xl border-2 border-gray-300 focus:border-primary outline-none resize-none transition-all" :class="{ 'border-red-200': overviewError && !isOverviewValid }" placeholder="이 장소를 자유롭게 소개해주세요. (최대 300자)" @input="overviewError = false" />
          <p v-if="overviewError && !isOverviewValid" class="mt-2 text-sm text-red-500 flex items-center gap-1">
            <AlertCircleIcon class="w-4 h-4" /> 10자 이상 작성해주세요.
          </p>
        </section>

        <div class="flex justify-end gap-4">
          <Button variant="ghost" size="lg" type="button" @click="$router.back()">
            취소
          </Button>
          <Button type="submit" variant="primary" size="lg" :disabled="!isFormValid">
            등록 완료
          </Button>
        </div>
      </form>
    </Container>
  </div>
</template>
