<script setup>
import {
  ChevronDown,
  Crosshair,
  LibraryIcon,
  MapPin,
  Minus,
  Plus,
  RotateCw,
  Search,
  SparklesIcon,
} from 'lucide-vue-next'

const showMyPlaces = ref(false)
const currentAddress = ref('대전 유성구')

const categoryFilters = ref([
  { label: '관광지', active: true },
  { label: '맛집', active: false },
  { label: '카페', active: false },
  { label: '숙소', active: false },
  { label: '문화시설', active: false },
  { label: '액티비티', active: false },
  { label: '캠핑', active: false },
  { label: '쇼핑', active: false },
])

const emotionFilters = ref([
  { label: '✨ 힐링되는', active: true },
  { label: '🔥 활기찬', active: false },
  { label: '💖 로맨틱', active: false },
  { label: '☕ 차분한', active: false },
  { label: '📸 사진맛집', active: false },
  { label: '🌳 자연친화적', active: false },
  { label: '🤫 조용한', active: false },
  { label: '👨‍👩‍👧‍👦 가족과함께', active: false },
])

const places = ref([
  {
    id: 5,
    name: '유성온천공원',
    category: '공원',
    address: '대전 유성구 봉명동',
    isMyPlace: false,
    image: 'https://picsum.photos/400/299',
    emotions: ['따뜻한', '평온한', '산책'],
    diaryCount: 14,
  },
  {
    id: 6,
    name: '엑스포과학공원',
    category: '관광지',
    address: '대전 유성구 대덕대로',
    isMyPlace: true,
    image: 'https://picsum.photos/400/298',
    emotions: ['신기한', '테크', '활기찬'],
    diaryCount: 41,
  },
  {
    id: 7,
    name: '성심당 유성구청점',
    category: '맛집',
    address: '대전 유성구 온천로',
    isMyPlace: false,
    image: 'https://picsum.photos/400/297',
    emotions: ['달콤한', '득템한', '행복'],
    diaryCount: 120,
  },
  {
    id: 8,
    name: '궁동 카페거리',
    category: '카페',
    address: '대전 유성구 궁동',
    isMyPlace: true,
    image: 'https://picsum.photos/400/296',
    emotions: ['여유로운', '감성적인', '산책'],
    diaryCount: 52,
  },
  {
    id: 9,
    name: '충남대학교 백마상',
    category: '관광지',
    address: '대전 유성구 대학로',
    isMyPlace: false,
    image: 'https://picsum.photos/400/295',
    emotions: ['상징적인', '웅장한', '기념'],
    diaryCount: 9,
  },
  {
    id: 10,
    name: '도룡동 한밭수목원 북문',
    category: '공원',
    address: '대전 유성구 도룡동',
    isMyPlace: true,
    image: 'https://picsum.photos/400/294',
    emotions: ['초록초록', '힐링', '맑은공기'],
    diaryCount: 24,
  },
])

// Computed
const activeCategoryCount = computed(() =>
  categoryFilters.value.filter(f => f.active).length,
)
const activeEmotionCount = computed(() =>
  emotionFilters.value.filter(f => f.active).length,
)

// 메서드
function toggleFilter(filters, index) {
  filters[index].active = !filters[index].active
}

function handleCategorySubmit() {
  // eslint-disable-next-line no-console
  console.log('카테고리 필터 적용:', categoryFilters.value.filter(f => f.active))
}

function handleEmotionSubmit() {
  // eslint-disable-next-line no-console
  console.log('감성 필터 적용:', emotionFilters.value.filter(f => f.active))
}
</script>

<template>
  <div class="flex w-full h-screen overflow-hidden bg-white font-sans text-main">
    <!-- Sidebar -->
    <aside class="flex flex-col w-[450px] h-full border-r border-gray-200 bg-white z-20 shadow-xl relative">
      <!-- 헤더 -->
      <div class="p-4 sticky top-0 z-40 bg-white/90 backdrop-blur-md border-b border-gray-100 space-y-4">
        <!-- 검색바 -->
        <div class="relative group">
          <Search class="absolute left-4 top-1/2 -translate-y-1/2 w-5 h-5 text-muted group-focus-within:text-primary transition-colors" />
          <input
            type="text"
            placeholder="지역, 공간, 감성을 검색해보세요"
            class="w-full pl-11 pr-4 py-3.5 bg-gray-100/80 rounded-full text-sm font-medium text-main placeholder-muted focus:outline-none focus:ring-2 focus:ring-primary focus:bg-white border border-transparent transition-all"
          >
        </div>

        <!-- 필터 버튼들 -->
        <div class="flex gap-2">
          <DiscoverFilterDialog title="카테고리 선택" @submit="handleCategorySubmit">
            <template #trigger>
              <DiscoverFilterButton :count="activeCategoryCount">
                <template #icon>
                  <LibraryIcon size="16" />
                </template>
                카테고리
              </DiscoverFilterButton>
            </template>

            <div class="flex flex-wrap gap-2">
              <button
                v-for="(filter, index) in categoryFilters" :key="index"
                class="px-4 py-2 rounded-full text-sm font-medium border transition-all duration-200"
                :class="filter.active
                  ? 'border-primary bg-primary text-white shadow-md shadow-primary/20'
                  : 'border-gray-200 bg-white text-muted hover:bg-gray-50 hover:border-gray-300'"
                @click="toggleFilter(categoryFilters, index)"
              >
                {{ filter.label }}
              </button>
            </div>
          </DiscoverFilterDialog>

          <DiscoverFilterDialog title="어떤 분위기를 원하세요?" @submit="handleEmotionSubmit">
            <template #trigger>
              <DiscoverFilterButton :count="activeEmotionCount" active-color="pink">
                <template #icon>
                  <SparklesIcon size="16" />
                </template>
                감성 태그
              </DiscoverFilterButton>
            </template>

            <div class="flex flex-wrap gap-2">
              <button
                v-for="(filter, index) in emotionFilters" :key="index"
                class="px-4 py-2 rounded-full text-sm font-medium border transition-all duration-200"
                :class="filter.active
                  ? 'border-pink-500 bg-pink-500 text-white shadow-md shadow-pink-500/20'
                  : 'border-gray-200 bg-white text-muted hover:bg-gray-50 hover:border-gray-300'"
                @click="toggleFilter(emotionFilters, index)"
              >
                {{ filter.label }}
              </button>
            </div>
          </DiscoverFilterDialog>
        </div>

        <!-- 토글 -->
        <div class="flex justify-between items-center">
          <label class="flex items-center cursor-pointer select-none group">
            <div class="relative">
              <input v-model="showMyPlaces" type="checkbox" class="sr-only peer">
              <div class="w-9 h-5 bg-gray-200 peer-focus:outline-none rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-4 after:w-4 after:transition-all peer-checked:bg-primary" />
            </div>
            <span class="ml-2 text-sm font-semibold text-muted group-hover:text-primary transition-colors">내가 등록한 곳만</span>
          </label>
        </div>
      </div>

      <!-- 장소 리스트 -->
      <div class="flex-1 overflow-y-auto p-5 space-y-8 custom-scrollbar">
        <div class="flex items-center space-x-2">
          <h2 class="text-lg font-bold text-main">
            검색 결과
          </h2>
          <span class="px-2 py-0.5 rounded-md bg-gray-100 text-xs font-bold text-muted">{{ places.length }}</span>
        </div>

        <DiscoverPlaceCard
          v-for="place in places"
          :key="place.id"
          :place="place"
        />

        <div class="p-6 mt-4 rounded-xl border border-dashed border-gray-300 bg-gray-50 flex flex-col items-center justify-center text-center cursor-pointer hover:bg-primary/5 hover:border-primary hover:text-primary transition-colors group">
          <div class="w-10 h-10 rounded-full bg-white shadow-sm flex items-center justify-center mb-3 group-hover:scale-110 transition-transform">
            <Plus class="w-5 h-5 text-muted group-hover:text-primary" />
          </div>
          <p class="text-sm font-bold">
            원하는 장소가 없나요?
          </p>
          <p class="text-xs text-muted mt-1 group-hover:text-primary">
            직접 등록하러 가기
          </p>
        </div>

        <div class="h-10" />
      </div>
    </aside>

    <!-- 지도 영역 -->
    <main class="flex-1 relative bg-gray-50">
      <div id="map" class="w-full h-full bg-[#EBF0F0] relative flex items-center justify-center select-none">
        <div class="text-muted font-medium">
          Map Area
        </div>
        <div class="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-full mb-0.5 pointer-events-none z-10">
          <MapPin class="w-10 h-10 text-primary drop-shadow-xl fill-primary" :stroke-width="1.5" />
          <div class="w-2 h-1 bg-black/20 rounded-full blur-[2px] absolute bottom-1 left-1/2 -translate-x-1/2" />
        </div>
      </div>

      <div class="absolute top-6 left-1/2 -translate-x-1/2 z-30 flex flex-col items-center gap-3">
        <button class="bg-white px-5 py-3 rounded-full shadow-[0_8px_30px_rgb(0,0,0,0.12)] border border-gray-100 flex items-center gap-2 hover:bg-gray-50 transition-transform active:scale-95">
          <span class="font-bold text-main text-sm">{{ currentAddress }}</span>
          <ChevronDown class="w-4 h-4 text-muted" />
        </button>

        <button class="bg-primary text-white px-4 py-2 rounded-full shadow-lg text-xs font-bold flex items-center gap-1.5 hover:bg-primary-hover transition-colors">
          <RotateCw class="w-3.5 h-3.5" /> 현 지도에서 검색
        </button>
      </div>

      <div class="absolute bottom-8 right-8 flex flex-col gap-2.5">
        <div class="bg-white rounded-lg shadow-lg border border-gray-100 overflow-hidden flex flex-col">
          <button class="p-2.5 hover:bg-gray-50 text-muted border-b border-gray-100 hover:text-primary">
            <Plus class="w-5 h-5" />
          </button>
          <button class="p-2.5 hover:bg-gray-50 text-muted hover:text-primary">
            <Minus class="w-5 h-5" />
          </button>
        </div>
        <button class="p-2.5 bg-white rounded-lg shadow-lg border border-gray-100 hover:bg-gray-50 text-muted hover:text-primary">
          <Crosshair class="w-5 h-5" />
        </button>
      </div>
    </main>
  </div>
</template>

<style>
.custom-scrollbar::-webkit-scrollbar { width: 6px; }
.custom-scrollbar::-webkit-scrollbar-track { background: transparent; }
.custom-scrollbar::-webkit-scrollbar-thumb {
  background-color: #E1E2E4;
  border-radius: 10px;
}
.custom-scrollbar::-webkit-scrollbar-thumb:hover { background-color: #C4C6C9; }

@keyframes overlayShow {
  from { opacity: 0; }
  to { opacity: 1; }
}

.data-\[state\=open\]\:animate-overlayShow {
  animation: overlayShow 150ms cubic-bezier(0.16, 1, 0.3, 1);
}
</style>
