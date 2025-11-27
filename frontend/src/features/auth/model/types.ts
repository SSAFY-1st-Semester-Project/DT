export interface User {
  id: string
  name: string
}

export interface AuthResponse {
  user: User
  accessToken?: string
}
