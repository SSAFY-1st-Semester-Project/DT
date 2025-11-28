<script setup lang="ts">
const API_URL = import.meta.env.VITE_API_URL
</script>

<template>
  <div class="p-5 font-sans">
    <h1 class="text-xl font-bold mb-5">
      로그인
    </h1>
    <div>
      <a
        :href="`${API_URL}/oauth2/authorization/google`"
        class="inline-block p-2.5 bg-red-600 text-white text-sm border-none cursor-pointer"
      >
        Google로 시작하기
      </a>
    </div>
  </div>
</template>
