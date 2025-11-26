import type { APIClientParams } from './types'
import ky, { HTTPError } from 'ky'
import { APIError } from './error'

export const instance = ky.create({
  prefixUrl: 'https://dummyjson.com',
})

export async function api<T>({
  method = 'get',
  url,
  options,
  body = 'json',
}: APIClientParams): Promise<T> {
  try {
    const response = await instance<T>(url, {
      method,
      ...options,
    })
    return (response[body] as () => Promise<T>)()
  }
  catch (error) {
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
