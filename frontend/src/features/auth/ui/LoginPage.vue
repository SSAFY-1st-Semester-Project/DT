<script setup lang="ts">
const API_URL = import.meta.env.VITE_API_URL

const handleLogin = (provider: string) => {
  window.location.href = `${API_URL}/oauth2/authorization/${provider}`
}
</script>

<template>
  <div class="login-container">
    <h1>로그인</h1>
    <div class="button-group">
      <button @click="handleLogin('google')">Google로 시작하기</button>
    </div>
  </div>
</template>

<style scoped>
/* 스타일은 취향껏 */
.login-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100vh;
}
.button-group {
  display: flex;
  gap: 10px;
  margin-top: 20px;
}
</style>