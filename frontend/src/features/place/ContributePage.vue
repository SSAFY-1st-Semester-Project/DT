<script setup lang="ts">
import {
  AlertCircleIcon,
  CameraIcon,
  ChevronDownIcon,
  Loader2Icon,
  MapPinIcon,
  SearchIcon,
  UploadCloudIcon,
  XIcon,
} from 'lucide-vue-next'
import Container from '@/components/ui/Container.vue'
import { usePlaceCreate } from '@/features/place/composables/usePlaceCreate'
import { CATEGORY_OPTIONS } from '@/shared/model/place/constants'

// ✨ 로직 훅 사용 (Destructuring)
const {
  form,
  baseAddress,
  detailAddress, // v-model 연결용
  photoPreview,
  fileInputRef,
  isOverviewValid,
  overviewError,
  mapContainer,
  isMapLoaded,
  handleFileChange,
  removePhoto,
  openAddressSearch,
  handleSubmit,
} = usePlaceCreate()
</script>

<template>
  <div class="py-12 md:py-20 bg-white min-h-screen">
    <Container class="max-w-3xl">
      <div class="mb-12 md:mb-16">
        <h1 class="text-3xl md:text-4xl font-bold text-gray-900 mb-3 font-serif tracking-tight">
          나만의 여행지 등록
        </h1>
        <p class="text-gray-500 text-lg leading-relaxed">
          지도를 클릭하여 숨겨진 장소를 기록하고 공유해보세요.
        </p>
      </div>

      <form @submit.prevent="handleSubmit">
        <section class="mb-16">
          <label class="block text-lg font-bold text-gray-900 mb-4 flex items-center gap-2">
            <CameraIcon class="w-5 h-5 text-gray-400" />
            대표 사진 <span class="text-red-500">*</span>
          </label>

          <div
            v-if="!photoPreview"
            class="w-full aspect-4/3 md:aspect-video rounded-xl border-2 border-dashed border-gray-200 hover:border-indigo-500 hover:bg-indigo-50/30 transition-all flex flex-col items-center justify-center cursor-pointer group"
            @click="fileInputRef?.click()"
          >
            <div class="p-4 bg-gray-50 rounded-full text-gray-400 mb-3 group-hover:bg-indigo-100 group-hover:text-indigo-600 transition-colors">
              <UploadCloudIcon class="w-8 h-8" />
            </div>
            <p class="text-base font-medium text-gray-700 group-hover:text-indigo-700 transition-colors">
              클릭하여 사진 업로드
            </p>
            <p class="text-sm text-gray-400 mt-1">
              JPG, PNG (최대 10MB)
            </p>
          </div>

          <div v-else class="relative w-full aspect-4/3 md:aspect-video rounded-xl overflow-hidden shadow-sm border border-gray-100 group">
            <img :src="photoPreview" class="w-full h-full object-cover" alt="Preview">
            <div class="absolute inset-0 bg-black/0 group-hover:bg-black/10 transition-colors flex items-start justify-end p-4">
              <button
                type="button"
                class="p-2 bg-white/90 hover:bg-white text-gray-700 rounded-full shadow-sm backdrop-blur-sm transition-all transform hover:scale-105"
                @click.stop="removePhoto"
              >
                <XIcon class="w-5 h-5" />
              </button>
            </div>
          </div>
          <input ref="fileInputRef" type="file" accept="image/*" class="hidden" @change="handleFileChange">
        </section>

        <hr class="border-gray-100 mb-12">

        <section class="mb-16 space-y-8">
          <h3 class="text-xl font-bold text-gray-900">
            기본 정보
          </h3>
          <div class="grid grid-cols-1 gap-8">
            <div class="group">
              <label class="block text-sm font-semibold text-gray-700 mb-2">장소 이름 <span class="text-red-500">*</span></label>
              <input
                v-model="form.name"
                type="text"
                placeholder="예: 이름 없는 해변 벤치"
                class="w-full px-0 py-3 bg-transparent border-b-2 border-gray-200 focus:border-indigo-600 outline-none transition-colors text-xl font-medium placeholder:text-gray-300 rounded-none"
                required
              >
            </div>

            <div class="group">
              <label class="block text-sm font-semibold text-gray-700 mb-2">카테고리 <span class="text-red-500">*</span></label>
              <div class="relative">
                <select
                  v-model="form.contentTypeId"
                  class="w-full px-4 py-3 pr-10 rounded-lg bg-gray-50 border border-transparent focus:bg-white focus:border-indigo-500 focus:ring-4 focus:ring-indigo-500/10 outline-none appearance-none text-gray-900 font-medium cursor-pointer"
                  required
                >
                  <option :value="null" disabled>
                    카테고리를 선택해주세요
                  </option>
                  <option v-for="opt in CATEGORY_OPTIONS" :key="opt.id" :value="opt.id">
                    {{ opt.label }}
                  </option>
                </select>
                <ChevronDownIcon class="absolute right-3 top-1/2 -translate-y-1/2 w-5 h-5 text-gray-400 pointer-events-none" />
              </div>
            </div>
          </div>
        </section>

        <hr class="border-gray-100 mb-12">

        <section class="mb-16 space-y-6">
          <div class="flex items-center gap-2">
            <MapPinIcon class="w-6 h-6 text-primary" />
            <h3 class="text-xl font-bold text-gray-900">
              위치 정보
            </h3>
          </div>

          <div class="relative w-full aspect-4/3 md:aspect-video bg-gray-50 rounded-2xl border border-gray-200 overflow-hidden shadow-sm">
            <div ref="mapContainer" class="w-full h-full z-0" />

            <div v-if="!isMapLoaded" class="absolute inset-0 flex flex-col items-center justify-center bg-gray-50 text-gray-400 z-10">
              <Loader2Icon class="w-8 h-8 opacity-40 mb-2 animate-spin" />
              <span class="text-sm font-medium">지도를 로드하고 있습니다...</span>
            </div>

            <div class="absolute top-2 left-2 right-2 md:w-96 md:right-auto z-20">
              <div class="bg-white rounded-xl shadow-2xl overflow-hidden ring-1 ring-black/5">
                <div class="flex items-center border-b border-gray-100 bg-gray-50/50">
                  <div class="pl-3 text-primary">
                    <MapPinIcon class="w-4 h-4" />
                  </div>
                  <input
                    :value="baseAddress || '지도를 클릭해주세요.'"
                    readonly
                    class="w-full px-3 py-3 bg-transparent text-sm font-bold text-gray-900 outline-none"
                    @click="openAddressSearch"
                  >
                  <Button
                    variant="ghost"
                    class="mr-0.5"
                    @click="openAddressSearch"
                  >
                    <SearchIcon class="w-4 h-4" />
                  </Button>
                </div>
                <div class="flex items-center bg-white">
                  <div class="pl-3 text-gray-400">
                    <span class="text-xs font-bold">↳</span>
                  </div>
                  <input
                    v-model="detailAddress"
                    placeholder="상세 주소"
                    class="w-full px-3 py-3 text-sm text-gray-900 outline-none placeholder:text-gray-400"
                  >
                </div>
              </div>
            </div>
          </div>
          <div class="mt-3 flex items-center justify-center gap-1.5 text-sm font-medium text-gray-500">
            <span>지도를 클릭해서 위치를 지정할 수 있어요.</span>
          </div>
        </section>

        <hr class="border-gray-100 mb-12">

        <section class="mb-20">
          <div class="flex justify-between items-end mb-4">
            <label class="block text-lg font-bold text-gray-900">상세 설명 <span class="text-red-500">*</span></label>
            <span class="text-sm font-medium transition-colors" :class="isOverviewValid ? 'text-indigo-600' : 'text-gray-400'">
              {{ form.overview.length }} / 10자 이상
            </span>
          </div>

          <div class="relative">
            <textarea
              v-model="form.overview"
              maxlength="300"
              rows="8"
              placeholder="장소에 대한 소개를 자유롭게 작성해주세요. (최대 300자)"
              class="w-full p-5 rounded-xl border-2 focus:ring-4 outline-none transition-all resize-none text-lg leading-relaxed placeholder:text-gray-300"
              :class="[overviewError && !isOverviewValid ? 'border-red-200 focus:border-red-500 focus:ring-red-100 bg-red-50/10' : 'border-gray-100 bg-white focus:border-indigo-500 focus:ring-indigo-100']"
              @input="overviewError = false"
            />
            <p v-if="overviewError && !isOverviewValid" class="absolute -bottom-7 left-0 text-sm text-red-500 flex items-center gap-1.5 font-medium animate-pulse">
              <AlertCircleIcon class="w-4 h-4" /> 상세 설명은 최소 10자 이상 작성해야 합니다.
            </p>
          </div>
        </section>

        <div class="flex flex-col-reverse md:flex-row justify-end gap-4">
          <Button variant="ghost" size="lg" type="button" @click="$router.back()">
            취소하기
          </Button>
          <Button type="submit" variant="primary" size="lg" :disabled="!isOverviewValid">
            등록 완료
          </Button>
        </div>
      </form>
    </Container>
  </div>
</template>
