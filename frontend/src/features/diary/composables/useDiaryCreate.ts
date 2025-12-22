import { computed, reactive, ref } from 'vue'
import { useDiaryCreateMutation } from '../queries/useDiaryCreateMutation'

export function useDiaryCreate(placeId: number) {
  const { mutate, isPending } = useDiaryCreateMutation()

  // 1. Form State
  // visitDate는 초기값으로 오늘 날짜 문자열을 가지므로 string 타입으로 추론됨
  const form = reactive({
    content: '',
    visitDate: new Date().toISOString().split('T')[0],
    isPublic: true,
  })

  // 2. UI State
  const photoFile = ref<File | null>(null)
  const photoPreview = ref<string | null>(null)
  const fileInputRef = ref<HTMLInputElement | null>(null)
  const contentError = ref(false)

  // 3. Validation
  const isContentValid = computed(() => form.content.length >= 10)

  const isFormValid = computed(() => {
    return (
      !!form.content.trim()
      && isContentValid.value
      && !!form.visitDate // 여기서 값 존재 여부 체크됨
    )
  })

  // 4. Handlers
  function handleFileChange(event: Event) {
    const target = event.target as HTMLInputElement
    if (target.files?.[0]) {
      const file = target.files[0]
      photoFile.value = file
      photoPreview.value = URL.createObjectURL(file)
    }
  }

  function removePhoto() {
    photoFile.value = null
    photoPreview.value = null
    if (fileInputRef.value) {
      fileInputRef.value.value = ''
    }
  }

  function handleSubmit() {
    if (!isFormValid.value) {
      contentError.value = true
      return
    }

    if (!form.visitDate) {
      // eslint-disable-next-line no-alert
      alert('방문 날짜를 선택해주세요.')
      return
    }

    const formData = new FormData()
    formData.append('attractionId', String(placeId))
    formData.append('content', form.content)
    formData.append('visitDate', form.visitDate)
    formData.append('isPublic', String(form.isPublic))
    if (photoFile.value) {
      formData.append('photo', photoFile.value)
    }
    mutate(formData)
  }

  return {
    form,
    photoPreview,
    fileInputRef,
    contentError,
    isContentValid,
    isFormValid,
    isPending,
    handleFileChange,
    removePhoto,
    handleSubmit,
  }
}
