import type { AuthResponse, User } from '../model/types'
import { api } from '@/lib/api/client'

export const authApi = {
  loginWithCode: (provider: string, code: string) => {
    return api<AuthResponse>({
      url: `auth/login/${provider}`,
      method: 'post',
      options: {
        json: { code },
      },
    })
  },

  getMe: () => {
    return api<User>({
      url: 'member/me',
      method: 'get',
    })
  },
}
