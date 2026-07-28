import '@/assets/style/farris/farris-all.css'
import '@/assets/style/index.css'
import '@/assets/style/iconfonts/iconfont.css'

import router from "./router";
import "./router/BeforeEachOfRouter";
import directive from './directive' // 指令

import { createApp } from 'vue'
import App from './App.vue'

import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import './common.css'


const app = createApp(App)

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}
app.use(ElementPlus, { size: 'default' })  //移动端建议使用default
app.use(directive)
app.use(router)
app.mount('#VueApp')
