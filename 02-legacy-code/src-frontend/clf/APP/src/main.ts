import '@/assets/style/farris/farris-all.css'
import '@/assets/style/index.css'
import '@/assets/style/iconfonts/iconfont.css'

import router from "./router";
import "./router/BeforeEachOfRouter";

import { createApp } from 'vue'
import App from './App.vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'


import $post from "./utils/request";
import $get from "./utils/request";
//Vant UI 仅用于移动端开发 
import Vant from 'vant';
import  "vant/lib/index.css";
import './common.css'
// import 'amfe-flexible/index.js';
// import './utils/rem';

const app = createApp(App)
// 全局属性
app.config.globalProperties.$post=$post;
app.config.globalProperties.$get=$get;

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}



app.use(ElementPlus,{size:''})  //移动端建议使用default
app.use(router)
app.use(Vant)
app.mount('#VueApp')
