import type { Options } from 'ky'

export interface APIClientParams {
  method?: Options['method']
  url: string
  options?: Options
  body?: 'json' | 'text' | 'formData' | 'arrayBuffer' | 'blob'
}
