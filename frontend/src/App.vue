<script setup lang="ts">
import { useQuery } from '@tanstack/vue-query'
import { api } from './lib/api'

const query = useQuery({
  queryKey: ['users'],
  queryFn: () => api({url: 'test'})
})

const queryResult = computed(() => {
  const status = query.status.value

  if (status === 'pending')
    return 'Loading…'

  if (status === 'error')
    return query.error.value instanceof Error
      ? query.error.value.message
      : JSON.stringify(query.error.value)

  return query.data.value
})
</script>

<template>
  <div class="flex flex-col items-center justify-center min-h-dvh">
    <h1 class="text-xl mb-2">
      Project <span class="text-pink-500 font-bold">DT</span>
    </h1>
    <pre class="bg-gray-100 p-4 rounded">{{ queryResult }}</pre>
  </div>
</template>
