import 'vue-router'

export {}

declare module 'vue-router' {
  interface RouteMeta {
    authorize?: UserRole
    layout?: string
  }
}
