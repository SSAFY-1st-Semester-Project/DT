import type { ApiResponse } from '@/lib/api'
import type { User } from '@/shared/model/auth/types'

export interface UpdateProfileRequest {
  name: string
  profileImage?: File | null
}

export type UpdateProfileResponse = ApiResponse<User>
