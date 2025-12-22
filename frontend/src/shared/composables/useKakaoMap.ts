import { ref, shallowRef } from 'vue'

export function useKakaoMap() {
  const mapContainer = ref<HTMLElement | null>(null)
  const mapInstance = shallowRef<any>(null)
  const markerInstance = shallowRef<any>(null)
  const isLoaded = ref(false)
  let resizeObserver: ResizeObserver | null = null

  onUnmounted(() => {
    if (resizeObserver) {
      resizeObserver.disconnect()
    }
  })

  // 지도 초기화 (재시도 로직 포함)
  function initMap(onLoad?: (map: any) => void) {
    if (!window.kakao || !window.kakao.maps) {
      const interval = setInterval(() => {
        if (window.kakao && window.kakao.maps) {
          clearInterval(interval)
          loadMap(onLoad)
        }
      }, 500)
      return
    }
    loadMap(onLoad)
  }

  // 내부 로드 함수
  function loadMap(onLoad?: (map: any) => void) {
    window.kakao.maps.load(() => {
      if (!mapContainer.value)
        return

      const options = {
        center: new window.kakao.maps.LatLng(36.3504, 127.3845),
        level: 3,
      }
      const map = new window.kakao.maps.Map(mapContainer.value, options)
      mapInstance.value = map
      isLoaded.value = true

      resizeObserver = new ResizeObserver(() => {
        map.relayout()

        const center = map.getCenter()
        map.setCenter(center)
      })

      resizeObserver.observe(mapContainer.value)

      if (onLoad)
        onLoad(map)
    })
  }

  // 주소 검색 (Forward Geocoding)
  function searchAddress(address: string): Promise<{ lat: number, lng: number }> {
    return new Promise((resolve, reject) => {
      if (!window.kakao || !window.kakao.maps) {
        reject(new Error('Kakao Maps API not loaded'))
        return
      }

      const geocoder = new window.kakao.maps.services.Geocoder()
      geocoder.addressSearch(address, (result: any[], status: any) => {
        if (status === window.kakao.maps.services.Status.OK) {
          resolve({
            lat: Number(result[0].y),
            lng: Number(result[0].x),
          })
        }
        else {
          reject(status)
        }
      })
    })
  }

  // 지도 이동 및 마커 표시
  function displayMarker(lat: number, lng: number) {
    if (!mapInstance.value)
      return

    const moveLatLon = new window.kakao.maps.LatLng(lat, lng)

    mapInstance.value.setCenter(moveLatLon)

    if (markerInstance.value) {
      markerInstance.value.setPosition(moveLatLon)
    }
    else {
      markerInstance.value = new window.kakao.maps.Marker({
        position: moveLatLon,
        map: mapInstance.value,
      })
    }
  }

  // 지도 클릭 이벤트
  function addMapClickListener(callback: (lat: number, lng: number) => void) {
    if (!mapInstance.value)
      return

    window.kakao.maps.event.addListener(mapInstance.value, 'click', (mouseEvent: any) => {
      const lat = mouseEvent.latLng.getLat()
      const lng = mouseEvent.latLng.getLng()

      displayMarker(lat, lng)
      callback(lat, lng)
    })
  }

  // 좌표 -> 주소 (Reverse Geocoding)
  function getAddressFromCoords(lat: number, lng: number): Promise<{
    address_name: string
    region_1depth_name: string
    region_2depth_name: string
    code: string
  }> {
    return new Promise((resolve, reject) => {
      if (!window.kakao?.maps)
        return reject(new Error('Kakao Maps API not ready'))

      const geocoder = new window.kakao.maps.services.Geocoder()
      // coord2RegionCode는 '법정동' 기준이므로 행정 구역 찾기에 적합
      geocoder.coord2RegionCode(lng, lat, (result: any[], status: any) => {
        if (status === window.kakao.maps.services.Status.OK) {
          // B(법정동) 타입 사용
          const bData = result.find(r => r.region_type === 'B') || result[0]

          resolve({
            address_name: bData.address_name, // 예: "서울특별시 동작구 사당동"
            region_1depth_name: bData.region_1depth_name, // "서울특별시"
            region_2depth_name: bData.region_2depth_name, // "동작구"
            code: bData.code,
          })
        }
        else {
          reject(status)
        }
      })
    })
  }

  function updateBoundsInfo(callback: (bounds: any, address: string) => void) {
    if (!mapInstance.value)
      return

    const map = mapInstance.value
    const geocoder = new window.kakao.maps.services.Geocoder()
    const center = map.getCenter()
    const bounds = map.getBounds()

    geocoder.coord2RegionCode(center.getLng(), center.getLat(), (result: any[], status: any) => {
      if (status === window.kakao.maps.services.Status.OK) {
        const addr = result.find(r => r.region_type === 'H') || result[0]
        const addressName = `${addr.region_1depth_name} ${addr.region_2depth_name}`
        callback(bounds, addressName)
      }
    })
  }

  return {
    mapContainer,
    isLoaded,
    initMap,
    searchAddress,
    displayMarker,
    getAddressFromCoords,
    addMapClickListener,
    mapInstance,
    updateBoundsInfo,
  }
}
