<script setup lang="ts">
import { useAuthStore } from '@/shared/model/auth/useAuthStore'

const authStore = useAuthStore()
</script>

<template>
  <section class="py-24 bg-gray-50 border-t border-gray-100">
    <Container>
      <div class="flex flex-col items-center text-center gap-8 max-w-2xl mx-auto">
        <div class="space-y-4">
          <h2 class="text-2xl md:text-4xl font-bold tracking-tight text-gray-900 leading-tight">
            나의 일상, 여행이 되다.
          </h2>
          <p class="text-muted leading-relaxed break-keep">
            일상의 순간들을 잊기 전 기록해보세요.<br>
            나만의 시선이 담긴 여행기가 쌓여 특별한 컬렉션이 됩니다.
          </p>
        </div>

        <div class="flex flex-col sm:flex-row gap-3 w-full sm:w-auto">
          <RouterLink v-if="!authStore.isAuthenticated" to="/login">
            <Button
              variant="primary"
              size="lg"
              class="shadow-lg shadow-primary/20"
            >
              소셜 로그인으로 시작하기
            </Button>
          </RouterLink>

          <RouterLink v-else to="/discover">
            <Button
              variant="outline"
              size="lg"
            >
              여행지 둘러보기
            </Button>
          </RouterLink>
        </div>

        <p class="text-sm text-muted mt-4">
          오늘도 <span class="font-semibold text-gray-800">32개의 새로운 추억</span>이 기록되었어요.
        </p>
      </div>
    </Container>
  </section>
</template>
