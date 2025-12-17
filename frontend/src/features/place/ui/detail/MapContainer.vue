<script setup lang="ts">
import { onMounted, watch } from 'vue'
import { useKakaoMap } from '@/shared/composables/useKakaoMap'

const props = defineProps<{
  latitude: number
  longitude: number
}>()

// 1. 기존 composable 활용 (스크립트 로딩 로직 재사용)
const { mapContainer, initMap, mapInstance } = useKakaoMap()

// 2. 지도가 로드된 후 실행할 커스텀 설정
function setupDetailMap(map: any) {
  const targetPosition = new window.kakao.maps.LatLng(props.latitude, props.longitude)

  // (1) 위치 이동 및 줌 레벨 조정
  map.setCenter(targetPosition)
  map.setLevel(6) // 3레벨 (상세 보기 적합)

  // (3) 마커 찍기
  const marker = new window.kakao.maps.Marker({
    position: targetPosition,
  })
  marker.setMap(map)

  // (4) 줌 컨트롤 추가 (우측)
  const zoomControl = new window.kakao.maps.ZoomControl()
  map.addControl(zoomControl, window.kakao.maps.ControlPosition.RIGHT)
}

onMounted(() => {
  // initMap에 콜백을 넘기면, 로딩 완료 후 map 인스턴스를 줌!
  initMap(setupDetailMap)
})

// (선택 사항) 혹시 좌표가 바뀌면 지도도 이동
watch(
  () => [props.latitude, props.longitude],
  ([newLat, newLng]) => {
    if (mapInstance.value && window.kakao) {
      const moveLatLon = new window.kakao.maps.LatLng(newLat, newLng)
      mapInstance.value.setCenter(moveLatLon)
    }
  },
)
</script>

<template>
  <div ref="mapContainer" class="w-full h-full" />
</template>
