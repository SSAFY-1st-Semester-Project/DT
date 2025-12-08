import App from './App.vue'
import { registerPlugins } from './infra/plugins'
import './style.css'

const app = createApp(App)

registerPlugins(app)

app.mount('#app')
