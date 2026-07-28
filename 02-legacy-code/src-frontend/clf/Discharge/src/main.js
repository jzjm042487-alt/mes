import './module/farris/farris-all.css'
import './static/common/index.css'
import "./static/common/icon.css";
import "./static/common/iconfonts/iconfont.css";
import Element from 'element-ui';
import Vue from 'vue'
import App from './App.vue'
import router from './router'

import 'element-ui/lib/theme-chalk/index.css';
import  "./module/vue/tool.js";
import Api from './utils/https';
import './assets/global.css'
import { Loading } from 'element-ui';
Vue.config.productionTip = false
Vue.prototype.$http = Api;
Vue.prototype.$Loading = Loading;
let flag = localStorage.getItem('gsp_rtf_themesKey')
let root = document.querySelector(":root");
import htmlToPdf from '@/utils/pdf'
Vue.use(htmlToPdf)
if (flag == 'red') {
//  console.log('红色', flag)
 root.style.setProperty("--color", "#df2e2f");
 root.style.setProperty("--Qcolor", "#fbe4e4");//浅色
 root.style.setProperty("--actColor", "#333333");
 root.style.setProperty("--bg", "#EFF0F8");
 root.style.setProperty("--itemBg", "#FFF");
 root.style.setProperty("--itemSky", "#CDE6FF");
 root.style.setProperty("--itemSkyColor", "#0079f5");
} else if (flag == 'green') {
//  console.log('绿色', flag)
 root.style.setProperty("--color", "#0fbdbd");
 root.style.setProperty("--Qcolor", "#d8f3f7");
 root.style.setProperty("--actColor", "#fff");
 root.style.setProperty("--bg", "#000");
 root.style.setProperty("--itemBg", "#071E4C");
 root.style.setProperty("--itemSky", "#06306E");
 root.style.setProperty("--itemSkyColor", "#FFF");
} else {
//  console.log('默认', flag)
 root.style.setProperty("--color", "#007bff");
 root.style.setProperty("--Qcolor", "#dcedff");
 root.style.setProperty("--actColor", "#fff");
 root.style.setProperty("--bg", "#000");
 root.style.setProperty("--itemBg", "#071E4C");
 root.style.setProperty("--itemSky", "#06306E");
 root.style.setProperty("--itemSkyColor", "#FFF"); 
}
Vue.use(Element, {size:'mini'});
new Vue({
  router,
  render: h => h(App)
}).$mount('#app')
