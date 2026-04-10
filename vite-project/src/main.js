import { createApp } from 'vue'
import router from './router/router.js'
import App from './App.vue'

import './style.css'
import 'element-plus/dist/index.css'

import ElementPlus from 'element-plus'
import loginView from './view/loginView.vue'

const app = createApp(App)
app.use(ElementPlus)
app.use(router)
app.mount('#app')

