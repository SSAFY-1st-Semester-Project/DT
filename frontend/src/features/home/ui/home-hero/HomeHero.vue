<script setup lang="ts">
import ActivityCalendar from '@/features/diary/ui/calendar/ActivityCalendar.vue'

defineProps<{
  isLoggedIn: boolean
}>()
</script>

<template>
  <section
    class="w-full h-[80vh] min-h-160 flex items-center justify-center bg-white my-12 md:my-0 "
  >
    <Container class="flex flex-col md:flex-row items-center justify-around gap-y-12 gap-x-2">
      <div class="flex-[1.25] text-center md:text-left space-y-6">
        <h1 class="text-5xl md:text-6xl font-extrabold tracking-tight leading-tight text-main">
          <template v-if="isLoggedIn">
            안녕하세요,<br>
            <span class="text-primary">여행가</span>님.
          </template>
          <template v-else>
            당신의 여정을<br>
            기록하세요.&nbsp;🖋️
          </template>
        </h1>

        <p class="text-lg md:text-xl text-muted leading-relaxed max-w-124 mx-auto md:mx-0">
          {{ isLoggedIn
            ? '이번 달은 얼마나 많은 추억을 쌓으셨나요? 당신의 기록들이 여기에 있습니다.'
            : '사소한 일상부터 특별한 여행까지. 나만의 여행 일기를 작성하고 추억을 영원히 간직하세요.'
          }}
        </p>

        <div v-if="!isLoggedIn" class="pt-4">
          <RouterLink to="/login">
            <Button
              variant="primary"
              size="xl"
              rounded="full"
              class="shadow-lg"
            >
              시작하기
            </Button>
          </RouterLink>
        </div>
      </div>

      <div class="flex-1 w-full flex justify-center md:justify-end">
        <div v-if="isLoggedIn" class="w-full max-w-sm">
          <ActivityCalendar />
        </div>

        <div
          v-else
          class="w-full max-w-sm rotate-3 aspect-square rounded-2xl overflow-hidden shadow-xl
                   bg-[url('/assets/home-hero.jpg')] bg-cover bg-center hidden md:block"
          aria-label="여행 이미지를 담은 히어로 섹션 비주얼"
        />
      </div>
    </Container>
  </section>
</template>
