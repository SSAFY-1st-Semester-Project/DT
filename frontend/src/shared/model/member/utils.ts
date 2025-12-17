import DEFAULT_PROFILE_IMG from '/assets/default-profile.png'

export function getProfileImageUrl(memberId: number | undefined | null): string {
  if (!memberId) {
    return DEFAULT_PROFILE_IMG
  }

  return `/api/profile-img/${memberId}.jpg`
}
