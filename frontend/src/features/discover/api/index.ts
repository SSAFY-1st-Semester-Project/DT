import type { DiscoverPlacesRequest, DiscoverPlacesResponse, PageParam, SearchFilters } from '../model/types'

interface GetDiscoverPlacesParams {
  filters: SearchFilters
  pageParam?: Partial<DiscoverPlacesRequest>
}

export function getPlaces({ filters, pageParam }: GetDiscoverPlacesParams) {
  const requestBody: DiscoverPlacesRequest = {
    ...filters,
    size: 3,
    ...(pageParam || {}),
  }

  return api<DiscoverPlacesResponse>({
    url: 'attraction/search',
    method: 'post',
    options: {
      json: requestBody,
    },
  })
}

export function getPlacesAll(filters: SearchFilters) {
  const requestBody: DiscoverPlacesRequest = {
    ...filters,
    size: 1000,
  }

  return api<{ data: DiscoverPlacesResponse['data'] }>({
    url: 'attraction/search/map',
    method: 'post',
    options: {
      json: requestBody,
    },
  })
}
