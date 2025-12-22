export interface MemberInfo {
  id: number
  name: string
  role: 'ADMIN' | 'USER'
  profileImageUrl: string | null
}
