export type UserRole = 'GUEST' | 'USER' | 'ADMIN'

export interface User {
  id: string
  name: string
  role: UserRole
}

export interface AuthResponse {
  user: User
  accessToken?: string
}
