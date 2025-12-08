import type { Ref } from 'vue'
import type { Place } from './types'
import { shallowRef, watch } from 'vue'

export function useMapMarkers(mapInstance: Ref<any>, places: Ref<Place[]>) {
  const clusterer = shallowRef<any>(null)
  const markers = shallowRef<any[]>([])

  // 선택된 장소 상태
  const selectedPlace = shallowRef<Place | null>(null)

  // 1. 지도 초기화 감지
  watch(mapInstance, (map) => {
    if (map && window.kakao) {
      clusterer.value = new window.kakao.maps.MarkerClusterer({
        map,
        averageCenter: true,
        minLevel: 6,
      })

      // ✨ [추가된 로직] 지도 조작 시 카드 닫기
      // 1) 지도 빈 곳 클릭 시
      window.kakao.maps.event.addListener(map, 'click', closeCard)

      // 2) 지도 드래그 시작 시 (이동하려고 손을 대는 순간)
      window.kakao.maps.event.addListener(map, 'dragstart', closeCard)

      // 3) 줌 레벨 변경 시작 시 (확대/축소)
      window.kakao.maps.event.addListener(map, 'zoom_start', closeCard)

      renderMarkers()
    }
  })

  // 2. 카드 닫기 헬퍼 함수
  function closeCard() {
    if (selectedPlace.value) {
      selectedPlace.value = null
    }
  }

  // 3. 데이터 변경 감지
  watch(places, () => {
    renderMarkers()
  }, { deep: true })

  function renderMarkers() {
    if (!mapInstance.value || !clusterer.value || !window.kakao)
      return

    clusterer.value.clear()

    const newMarkers = places.value.map((place) => {
      const position = new window.kakao.maps.LatLng(place.latitude, place.longitude)

      const marker = new window.kakao.maps.Marker({
        position,
        title: place.name,
      })

      // 마커 클릭 시에는 카드 열기 (이건 유지)
      window.kakao.maps.event.addListener(marker, 'click', () => {
        selectedPlace.value = place

        // (선택 사항) 클릭 시 마커가 지도 중심으로 오게 하려면 주석 해제
        // mapInstance.value.panTo(position)
      })

      return marker
    })

    clusterer.value.addMarkers(newMarkers)
    markers.value = newMarkers
  }

  return {
    renderMarkers,
    selectedPlace,
  }
}
