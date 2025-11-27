import type { Options } from 'ky'

export interface APIClientParams {
  method?: Options['method']
  url: string
  options?: Options
  body?: 'json' | 'text' | 'formData' | 'arrayBuffer' | 'blob'
  apiVersion?: ApiVersion
}

type ApiVersion = 'v1'

export type TokenProvider = () => string | null | undefined
