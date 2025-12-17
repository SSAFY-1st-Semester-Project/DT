/* eslint-disable no-console */
/* eslint-disable no-alert */
import { computed, onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useKakaoMap } from '@/shared/composables/useKakaoMap'
import { findGugunId, findSidoIdByCode } from '@/shared/model/place/utils'

export function usePlaceCreate() {
  const router = useRouter()

  // 1. Kakao Map 훅 가져오기
  const {
    mapContainer,
    isLoaded: isMapLoaded,
    initMap,
    searchAddress,
    getAddressFromCoords,
    addMapClickListener,
  } = useKakaoMap()

  // 2. 상태 관리
  const form = reactive({
    sidoId: null as number | null,
    gugunId: null as number | null,
    contentTypeId: null as number | null,
    name: '',
    overview: '',
    address: '', // 최종 제출용
    latitude: null as number | null,
    longitude: null as number | null,
  })

  // 주소 UI 분리 (View용)
  const baseAddress = ref('')
  const detailAddress = ref('')

  // 파일 관련
  const photoFile = ref<File | null>(null)
  const photoPreview = ref<string | null>(null)
  const fileInputRef = ref<HTMLInputElement | null>(null)

  // 유효성 검사
  const isOverviewValid = computed(() => form.overview.length >= 10)
  const overviewError = ref(false)

  // ----------------------------------------------------------------------
  // 내부 로직 함수들 (Private-like)
  // ----------------------------------------------------------------------

  // 공통: 주소/좌표 정보를 받아 상태 업데이트
  function syncLocationState(
    sidoCode: string,
    region1: string,
    region2: string,
    lat: number,
    lng: number,
    fullAddress: string, // 전체 주소 문자열 받기
    buildingName?: string,
  ) {
    // 1. ID 매핑
    const foundSidoId = findSidoIdByCode(sidoCode)
    form.sidoId = foundSidoId
    if (foundSidoId) {
      form.gugunId = findGugunId(region2, foundSidoId)
    }

    // 2. 좌표 업데이트
    form.latitude = lat
    form.longitude = lng

    // 3. 주소 문자열 분리 로직
    const prefix = `${region1} ${region2}` // 예: "서울특별시 동작구"
    baseAddress.value = prefix

    // 상세 주소 자동 채우기 logic:
    // 전체 주소에서 앞부분(시/도 구/군)을 제거하고 나머지를 detail에 넣음
    // 예: "서울특별시 동작구 사당동" -> "사당동"
    if (fullAddress.startsWith(prefix)) {
      detailAddress.value = fullAddress.replace(prefix, '').trim()
    }
    else {
      // 혹시 형식이 다르면 전체 주소의 뒷부분이나 건물명을 사용
      detailAddress.value = buildingName || ''
    }
  }

  // ----------------------------------------------------------------------
  // 공개 핸들러 (Public Handlers)
  // ----------------------------------------------------------------------

  // [Handler] 지도 클릭 시
  async function handleMapClick(lat: number, lng: number) {
    try {
      const {
        address_name, // "서울특별시 동작구 사당동"
        region_1depth_name,
        region_2depth_name,
        code,
      } = await getAddressFromCoords(lat, lng)

      syncLocationState(
        code,
        region_1depth_name,
        region_2depth_name,
        lat,
        lng,
        address_name, // 전체 주소 전달
      )
    }
    catch {
      baseAddress.value = '위치 정보 없음'
      detailAddress.value = '' // 실패 시 초기화
      form.latitude = lat
      form.longitude = lng
    }
  }

  // [Handler] 주소 검색
  function openAddressSearch() {
    if (!window.daum || !window.daum.Postcode)
      return

    new window.daum.Postcode({
      oncomplete: async (data: any) => {
        const addr = data.roadAddress || data.jibunAddress

        try {
          const { lat, lng } = await searchAddress(addr)

          syncLocationState(
            data.bcode,
            data.sido,
            data.sigungu,
            lat,
            lng,
            addr,
            data.buildingName,
          )
        }
        catch (e) {
          console.error('Coordinate search failed', e)
        }
      },
    }).open()
  }

  // [Handler] 파일 선택
  function handleFileChange(event: Event) {
    const target = event.target as HTMLInputElement
    if (target.files && target.files[0]) {
      const file = target.files[0]
      photoFile.value = file
      photoPreview.value = URL.createObjectURL(file)
    }
  }

  // [Handler] 파일 삭제
  function removePhoto() {
    photoFile.value = null
    photoPreview.value = null
    if (fileInputRef.value)
      fileInputRef.value.value = ''
  }

  // [Handler] 제출
  async function handleSubmit() {
    if (!isOverviewValid.value) {
      overviewError.value = true
      alert('상세 설명은 최소 10자 이상 입력해야 합니다.')
      return
    }

    form.address = `${baseAddress.value} ${detailAddress.value}`.trim()

    // 실제 API 연동은 여기서 수행
    console.log('Final Payload:', { ...form, photo: photoFile.value })

    alert('여행지가 성공적으로 등록되었습니다!')
    router.push('/place')
  }

  // 초기화
  onMounted(() => {
    initMap(() => {
      addMapClickListener(handleMapClick)
    })
  })

  return {
    // State
    form,
    baseAddress,
    detailAddress,
    photoFile,
    photoPreview,
    fileInputRef,
    isOverviewValid,
    overviewError,

    // Map related
    mapContainer,
    isMapLoaded,

    // Actions
    handleFileChange,
    removePhoto,
    openAddressSearch,
    handleSubmit,
  }
}
