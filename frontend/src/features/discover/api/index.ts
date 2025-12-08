import type { DiscoverPlacesRequest, DiscoverPlacesResponse } from '../model/types'

export function getDiscoverPlaces(requestBody: DiscoverPlacesRequest) {
  return api<DiscoverPlacesResponse>({
    url: 'attraction/search',
    method: 'post',
    options: {
      json: requestBody,
    },
  })
}
