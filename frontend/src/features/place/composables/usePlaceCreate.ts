import { useKakaoMap } from '@/shared/composables/useKakaoMap'
import { findGugunId, findSidoIdByCode } from '@/shared/model/place/utils'
import { usePlaceCreateMutation } from '../queries/usePlaceCreateMutation'

export function usePlaceCreate() {
  const {
    mapContainer,
    isLoaded: isMapLoaded,
    initMap,
    searchAddress,
    getAddressFromCoords,
    addMapClickListener,
  } = useKakaoMap()

  const { mutate, isPending } = usePlaceCreateMutation()

  // 1. Form 상태
  const form = reactive({
    sidoId: null as number | null,
    gugunId: null as number | null,
    contentTypeId: null as number | null,
    name: '',
    overview: '',
    address: '',
    latitude: null as number | null,
    longitude: null as number | null,
  })

  // 2. UI 전용 상태
  const baseAddress = ref('')
  const detailAddress = ref('')
  const photoFile = ref<File | null>(null)
  const photoPreview = ref<string | null>(null)
  const fileInputRef = ref<HTMLInputElement | null>(null)
  const overviewError = ref(false)

  // 3. Validation Computed
  const isOverviewValid = computed(() => form.overview.length >= 10)

  // 모든 필드가 채워졌는지 확인 (버튼 활성화용)
  const isFormValid = computed(() => {
    return (
      !!photoFile.value // 사진 필수
      && !!form.name.trim() // 이름 필수
      && form.contentTypeId !== null // 카테고리 필수
      && form.sidoId !== null // 시/도 필수
      && form.gugunId !== null // 구/군 필수
      && form.latitude !== null // 좌표(지도클릭) 필수
      && !!detailAddress.value.trim() // 상세 주소 필수
      && isOverviewValid.value // 상세설명 10자 이상
    )
  })

  // ----------------------------------------------------------------------
  // 로직 함수
  // ----------------------------------------------------------------------

  function syncLocationState(
    sidoCode: string,
    region1: string,
    region2: string,
    lat: number,
    lng: number,
    fullAddress: string,
  ) {
    const foundSidoId = findSidoIdByCode(sidoCode)
    form.sidoId = foundSidoId
    if (foundSidoId) {
      form.gugunId = findGugunId(region2, foundSidoId)
    }

    form.latitude = lat
    form.longitude = lng

    const prefix = `${region1} ${region2}`
    baseAddress.value = prefix

    if (fullAddress.startsWith(prefix)) {
      detailAddress.value = fullAddress.replace(prefix, '').trim()
    }
  }

  async function handleMapClick(lat: number, lng: number) {
    try {
      const { address_name, region_1depth_name, region_2depth_name, code } = await getAddressFromCoords(lat, lng)
      syncLocationState(code, region_1depth_name, region_2depth_name, lat, lng, address_name)
    }
    catch {
      baseAddress.value = '위치 정보 없음'
      form.latitude = lat
      form.longitude = lng
    }
  }

  function openAddressSearch() {
    if (!window.daum.Postcode)
      return

    new window.daum.Postcode({
      oncomplete: async (data: any) => {
        const addr = data.roadAddress || data.jibunAddress
        try {
          const { lat, lng } = await searchAddress(addr)
          syncLocationState(data.bcode, data.sido, data.sigungu, lat, lng, addr)
          if (data.buildingName)
            detailAddress.value = data.buildingName
        }
        catch (e) { console.error(e) }
      },
    }).open()
  }

  function handleFileChange(event: Event) {
    const target = event.target as HTMLInputElement
    if (target.files?.[0]) {
      photoFile.value = target.files[0]
      photoPreview.value = URL.createObjectURL(target.files[0])
    }
  }

  function removePhoto() {
    photoFile.value = null
    photoPreview.value = null
    if (fileInputRef.value)
      fileInputRef.value.value = ''
  }

  async function handleSubmit() {
    // 1. 주소 합치기
    form.address = `${baseAddress.value} ${detailAddress.value}`.trim()

    if (
      !photoFile.value
      || form.sidoId === null
      || form.gugunId === null
      || form.contentTypeId === null
      || form.latitude === null
      || form.longitude === null
    ) {
      // eslint-disable-next-line no-alert
      alert('필수 정보를 확인해주세요.')
      return
    }

    // 3. 요청 데이터 구성 (PlaceCreateRequest 타입)
    const requestData = {
      sidoId: form.sidoId,
      gugunId: form.gugunId,
      contentTypeId: form.contentTypeId,
      name: form.name,
      overview: form.overview,
      address: form.address,
      latitude: form.latitude,
      longitude: form.longitude,
    }

    // 4. Mutation 실행 (보내기!)
    mutate({
      data: requestData,
      file: photoFile.value,
    })
  }

  onMounted(() => {
    initMap(() => addMapClickListener(handleMapClick))
  })

  return {
    form,
    baseAddress,
    detailAddress,
    photoPreview,
    fileInputRef,
    isOverviewValid,
    overviewError,
    isFormValid,
    mapContainer,
    isMapLoaded,
    handleFileChange,
    removePhoto,
    openAddressSearch,
    handleSubmit,
    isPending,
  }
}
