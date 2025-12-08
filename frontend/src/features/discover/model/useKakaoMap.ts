import { ref, shallowRef } from 'vue'

export function useKakaoMap() {
  const mapContainer = ref<HTMLElement | null>(null)

  const mapInstance = shallowRef<any>(null)
  const isLoaded = ref(false)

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

  function loadMap(onLoad?: (map: any) => void) {
    window.kakao.maps.load(() => {
      const options = {
        center: new window.kakao.maps.LatLng(36.3504, 127.3845), // 대전 시청
        level: 5,
      }
      const map = new window.kakao.maps.Map(mapContainer.value, options)
      mapInstance.value = map
      isLoaded.value = true

      if (onLoad)
        onLoad(map)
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
    mapInstance,
    isLoaded,
    initMap,
    updateBoundsInfo,
  }
}
