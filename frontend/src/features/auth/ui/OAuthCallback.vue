<script setup lang="ts">
const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

onMounted(async () => {
  const { accessToken, error } = route.query

  if (error || !accessToken) {
    router.replace('/login')
    return
  }

  try {
    // Store the token first so the API client interceptor can use it.
    authStore.setAccessToken(accessToken as string)

    const user = await authApi.getMe()
    authStore.setUser(user)

    router.replace('/')
  }
  catch {
    authStore.logout()
    router.replace('/login')
  }
})
</script>

<template>
  <div class="flex flex-col items-center justify-center min-h-screen bg-gray-50">
    <h2 class="text-xl font-semibold text-gray-800">
      Processing Login...
    </h2>
    <p class="mt-2 text-sm text-gray-500">
      Please wait while we retrieve your information.
    </p>
  </div>
</template>
