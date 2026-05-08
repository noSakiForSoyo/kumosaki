import { createApp } from 'vue'
import router from './router/router.js'
import App from './App.vue'
import { initTheme } from './theme.js'

initTheme()

import './style.css'
import 'element-plus/dist/index.css'

import ElementPlus from 'element-plus'

const app = createApp(App)
app.use(ElementPlus)
app.use(router)
app.mount('#app')

