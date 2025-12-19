<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { usePlaceDetailQuery } from './queries/usePlaceDetailQuery'
import PlaceHero from './ui/detail/PlaceHero.vue'
import PlaceInfo from './ui/detail/PlaceInfo.vue'

const route = useRoute()
const placeId = computed(() => Number(route.params.id))

const { data: place, isLoading, isError } = usePlaceDetailQuery(placeId)
</script>

<template>
  <div class="w-full min-h-screen bg-white pb-24">
    <div v-if="isLoading" class="flex flex-col justify-center items-center h-[60vh] gap-4">
      <div class="w-10 h-10 border-4 border-gray-100 border-t-indigo-600 rounded-full animate-spin" />
    </div>

    <div v-else-if="isError" class="flex justify-center items-center h-[60vh] text-gray-400 font-light">
      정보를 불러올 수 없습니다.
    </div>

    <template v-else-if="place">
      <PlaceHero :place="place" />

      <Container class="mt-12 mb-20">
        <PlaceInfo :place="place" />
      </Container>
    </template>
  </div>
</template>
