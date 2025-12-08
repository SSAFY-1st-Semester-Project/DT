interface MapDtoToPlaceParams {
  dto: DiscoverPlacesResponse['data'][number]
  getCategoryLabel: (id: number) => string
  getEmotionLabel: (id: number) => string
}

export function mapDtoToPlace({ dto, getCategoryLabel, getEmotionLabel }: MapDtoToPlaceParams): Place {
  return {
    id: dto.attractionId,
    image: dto.photo,
    name: dto.name,
    address: dto.address,
    latitude: dto.latitude,
    longitude: dto.longitude,
    category: getCategoryLabel(dto.contentTypeId),
    emotion: getEmotionLabel(dto.emotionTypeId),
    isBookmarked: dto.isBookmarked,
    bookmarkCount: dto.bookmarkCount,
    diaryCount: dto.diaryCount,
  }
}
