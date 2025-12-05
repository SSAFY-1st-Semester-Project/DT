import ky, { HTTPError } from 'ky'

let getToken: TokenProvider = () => null

export function setTokenProvider(provider: TokenProvider) {
  getToken = provider
}

export const instance = ky.create({
  prefixUrl: import.meta.env.VITE_API_URL,
  hooks: {
    beforeRequest: [
      (request) => {
        const token = getToken()
        if (token) {
          request.headers.set('Authorization', `Bearer ${token}`)
        }
      },
    ],
  },
})
const BACKUP_API_URL = 'http://localhost:3001'

export async function api<T>({
  method = 'get',
  url,
  options,
  body = 'json',
  apiPrefix = 'api/v1',
  isRetry = false, // 재요청 여부를 확인하기 위한 플래그 추가
}: APIClientParams & { isRetry?: boolean }): Promise<T> {
  const normalizedUrl = url.startsWith('/') ? url.slice(1) : url
  const requestUrl = apiPrefix ? `${apiPrefix}/${normalizedUrl}` : normalizedUrl

  try {
    const response = await instance<T>(requestUrl, {
      method,
      ...options,
      // 재요청인 경우, prefixUrl을 백업 URL로 덮어씌움
      prefixUrl: isRetry ? BACKUP_API_URL : import.meta.env.VITE_API_URL,
    })
    return (response[body] as () => Promise<T>)()
  }
  catch (error) {
    // 백업 URL이 있고, 아직 재요청하지 않았으며, 에러가 발생한 경우
    if (BACKUP_API_URL && !isRetry) {
      // 재귀적으로 api 함수를 다시 호출 (isRetry: true 설정)
      return api<T>({
        method,
        url,
        options,
        body,
        apiPrefix,
        isRetry: true,
      })
    }

    // 재요청도 실패했거나 백업 URL이 없는 경우 기존 에러 처리 로직 수행
    if (error instanceof HTTPError) {
      throw new APIError({
        status: error.response?.status ?? 520,
        message: error.message,
        response: error.response,
      })
    }

    throw new APIError({
      message: (error as Error).message ?? 'Unknown Error',
    })
  }
}
