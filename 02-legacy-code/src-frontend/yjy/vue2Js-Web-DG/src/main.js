import '@/assets/style/farris/farris-all.css'
import '@/assets/style/index.css'
import '@/assets/style/iconfonts/iconfont.css'

import Vue from 'vue'
import App from './App.vue'
import router from './router'
import Element from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import preventReClick from '@/utils/directive';
Vue.config.productionTip = false
//框架
import Print from '@/utils/print'
Vue.use(Print)
import 'element-ui/lib/theme-chalk/index.css';
import './common.css'
import './assets/global.css'
import { Loading } from 'element-ui';
import { $get, $post,$put } from "./utils/request";
import {$Axiosdata} from '@/utils/requestpost'
Vue.use(preventReClick)   //按钮
Vue.use(Element, { size: 'small', zIndex: 3000 });
Vue.prototype.$Loading = Loading;
Vue.prototype.$post = $post;
Vue.prototype.$get = $get;
Vue.prototype.$put = $put;
Vue.prototype.$Axiosdata = $Axiosdata;
import VXETable from 'vxe-table'
import 'vxe-table/lib/style.css'

Vue.use(VXETable)
let flag = localStorage.getItem('gsp_rtf_themesKey')
let root = document.querySelector(":root");
if (flag == 'red') {
  // console.log('红色', flag)
  root.style.setProperty("--color", "#df2e2f");
  root.style.setProperty("--Qcolor", "#fbe4e4");//浅色
  root.style.setProperty("--actColor", "#333333");
  root.style.setProperty("--btnActive", "#49afff");
  root.style.setProperty("--itemBg", "#FFF");
  root.style.setProperty("--itemSky", "#CDE6FF");
  root.style.setProperty("--itemSkyColor", "#0079f5");
} else if (flag == 'green') {
  // console.log('绿色', flag)
  root.style.setProperty("--color", "#0fbdbd");
  root.style.setProperty("--Qcolor", "#d8f3f7");
  root.style.setProperty("--actColor", "#fff");
  root.style.setProperty("--bg", "#000");
  root.style.setProperty("--itemBg", "#071E4C");
  root.style.setProperty("--itemSky", "#06306E");
  root.style.setProperty("--itemSkyColor", "#FFF");
} else {
  // console.log('默认', flag)
  root.style.setProperty("--color", "#007bff");
  root.style.setProperty("--Qcolor", "#dcedff");
  root.style.setProperty("--actColor", "#fff");
  root.style.setProperty("--bg", "#000");
  root.style.setProperty("--itemBg", "#071E4C");
  root.style.setProperty("--itemSky", "#06306E");
  root.style.setProperty("--itemSkyColor", "#FFF"); 
}

new Vue({
  router,
  render: h => h(App)
}).$mount('#app')
