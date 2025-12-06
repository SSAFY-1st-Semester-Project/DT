<script setup lang="ts">
import Button from '@/components/ui/Button.vue'
import { keepPreviousData, useQuery } from '@tanstack/vue-query'

const WEEKDAYS = ['일', '월', '화', '수', '목', '금', '토']
const today = new Date()
today.setHours(0, 0, 0, 0)

// 날짜 상태
const viewDate = ref(new Date())
const currentYear = computed(() => viewDate.value.getFullYear())
const currentMonth = computed(() => viewDate.value.getMonth() + 1)

// 이번 달 여부 체크
const isCurrentMonth = computed(() => {
  const now = new Date()
  return (
    viewDate.value.getFullYear() === now.getFullYear() &&
    viewDate.value.getMonth() === now.getMonth()
  )
})

// 미래 날짜 확인 헬퍼
function isFuture(dateStr: string) {
  const targetDate = new Date(dateStr)
  targetDate.setHours(0, 0, 0, 0)
  return targetDate > today
}

// 데이터 Fetching
const { data, isPending } = useQuery<ActivityResponse, APIError, DiaryLog[]>({
  queryKey: ['activities', currentYear, currentMonth],
  queryFn: () => getActivities(currentYear.value, currentMonth.value), // 실제 API 호출
  select: (res) => res.data,
  placeholderData: keepPreviousData,
})

// 달력 그리드 생성
const calendarDays = computed(() => {
  const year = currentYear.value;
  const month = currentMonth.value; // 1-based (1~12)

  // Date 객체 생성 (month는 0-based이므로 -1)
  const firstDayOfMonth = new Date(year, month - 1, 1);
  const lastDayOfMonth = new Date(year, month, 0);
  
  const startDayIndex = firstDayOfMonth.getDay();
  const totalDays = lastDayOfMonth.getDate();

  // [헬퍼 함수] Date 객체나 날짜 문자열을 받아 'YYYY-MM-DD' 형태의 키로 변환
  // 로컬 시간 기준 날짜를 정확히 뽑기 위해 getFullYear() 등을 사용
  const toDateKey = (dateSource: string | Date) => {
    const d = new Date(dateSource);
    const y = d.getFullYear();
    const m = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    return `${y}-${m}-${day}`;
  };

  // Map 생성 (Key를 정규화해서 저장)
  const logMap = new Map<string, DiaryLog>();
  if (data.value) {
    data.value.forEach((item) => {
      // API 데이터(2023-11-01T00:00:00)도 깔끔하게 '2023-11-01'로 변환해서 저장
      logMap.set(toDateKey(item.visitDate), item);
    });
  }

  const days = [];

  // 지난달 공백
  for (let i = 0; i < startDayIndex; i++) {
    days.push(null);
  }

  // 이번달 날짜
  for (let i = 1; i <= totalDays; i++) {
    // 반복문에서도 Date 객체를 생성해서 직관적으로 처리
    const currentDayDate = new Date(year, month - 1, i);
    const dateKey = toDateKey(currentDayDate);

    // Map 조회
    const log = logMap.get(dateKey) || { visitDate: dateKey, count: 0 };
    days.push(log);
  }

  return days;
});

function moveMonth(offset: number) {
  if (offset > 0 && isCurrentMonth.value) return
  const newDate = new Date(viewDate.value)
  newDate.setMonth(newDate.getMonth() + offset)
  viewDate.value = newDate
}

// [수정] 스타일 헬퍼: style.css에 정의된 회색조 활용
function getDayClass(item: DiaryLog) {
  // 미래 날짜: 배경 투명, 흐린 텍스트
  if (isFuture(item.visitDate)) return 'bg-transparent text-gray-300 cursor-default'

  // 기록 횟수에 따른 단계별 색상
  if (item.count === 0) return 'bg-gray-100 text-gray-400 hover:bg-gray-200'
  if (item.count === 1) return 'bg-gray-300 text-gray-700 hover:bg-gray-400'
  return 'bg-gray-500 text-white hover:bg-gray-600'
}

const getDayNumber = (dateStr: string) => parseInt(dateStr.split('-')[2] ?? '0', 10)
</script>

<template>
  <div class="w-full max-w-sm mx-auto bg-white border border-gray-200 rounded-xl p-6 shadow-sm">
    <div class="flex justify-between items-center mb-6">
      <h3 class="text-lg font-bold text-gray-900">
        {{ currentYear }}년 {{ currentMonth }}월
      </h3>
      <div class="flex">
        <Button 
          icon
          variant="ghost"
          @click="moveMonth(-1)"
          class="p-2 hover:bg-gray-100 rounded-full transition-colors text-gray-600"
        >
          &lt;
        </Button>
        <Button 
          icon
          variant="ghost"
          @click="moveMonth(1)" 
          :disabled="isCurrentMonth"
          class="p-2 rounded-full transition-colors text-gray-600 disabled:opacity-30 disabled:cursor-not-allowed hover:bg-gray-100"
        >
          &gt;
        </Button>
      </div>
    </div>

    <div class="grid grid-cols-7 mb-2 text-center">
      <div 
        v-for="(day, i) in WEEKDAYS" 
        :key="day" 
        class="text-xs font-medium py-1"
        :class="i === 0 ? 'text-red-500' : 'text-gray-400'"
      >
        {{ day }}
      </div>
    </div>

    <div class="grid grid-cols-7 gap-2">
      <template v-if="isPending && !data">
        <div v-for="i in 35" :key="i" class="aspect-square rounded-md bg-gray-50 animate-pulse" />
      </template>

      <template v-else>
        <div v-for="(item, index) in calendarDays" :key="index">
          <div v-if="item === null" class="aspect-square" />
          
          <div v-else>
            <div 
              v-if="isFuture(item.visitDate)"
              class="aspect-square flex items-center justify-center rounded-md text-xs font-medium transition-all"
              :class="getDayClass(item)"
            >
              {{ getDayNumber(item.visitDate) }}
            </div>

            <CalendarTooltip v-else :item="item">
              <div 
                class="aspect-square flex items-center justify-center rounded-md text-xs font-medium transition-all duration-200 cursor-pointer relative"
                :class="getDayClass(item)"
              >
                {{ getDayNumber(item.visitDate) }}
                
                <span v-if="item.count > 0" class="absolute bottom-1 w-0.5 h-0.5 bg-white/50 rounded-full" />
              </div>
            </CalendarTooltip>

          </div>
        </div>
      </template>
    </div>

    <div class="mt-8">
      <Button size="lg" fullWidth>
        오늘의 기록 남기기
      </Button>
    </div>
  </div>
</template>