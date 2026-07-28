/*
 * @Author: 程龙飞 2653413667@qq.com
 * @Date: 2024-05-30 10:58:09
 * @LastEditors: 程龙飞 2653413667@qq.com
 * @LastEditTime: 2026-02-24 17:46:57
 * @FilePath: \web\src\main.js
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import './module/farris/farris-all.css'
import './static/common/index.css'
import "./static/common/icon.css";
import "./static/common/iconfonts/iconfont.css";
import Element from 'element-ui';
import Vue from 'vue'
import App from './App.vue'
import router from './router'
import Print from '@/utils/print'
import{ $axiosdata} from './utils/requestPost';
import 'element-ui/lib/theme-chalk/index.css';
import  "./module/vue/tool.js";
import Api from './utils/https';
import './assets/global.css'
import { Loading } from 'element-ui';
import JsonViewer from 'vue-json-viewer'
Vue.use(Element) 
Vue.use(JsonViewer) 
Vue.use(Print)
Vue.config.productionTip = false
Vue.prototype.$http = Api;
Vue.prototype.$axiosdata = $axiosdata;
Vue.prototype.$Loading = Loading;

let flag = localStorage.getItem('gsp_rtf_themesKey')
let root = document.querySelector(":root");
if (flag == 'mimicry-red'||flag == 'green') {
//  console.log('红色', flag)
 root.style.setProperty("--color", "#df2e2f");
 root.style.setProperty("--Qcolor", "#fbe4e4");//浅色
 root.style.setProperty("--actColor", "#333333");
 root.style.setProperty("--bg", "#EFF0F8");
 root.style.setProperty("--itemBg", "#FFF");
 root.style.setProperty("--itemSky", "#CDE6FF");
 root.style.setProperty("--itemSkyColor", "#0079f5");
} else if (flag == 'mimicry-green'||flag == 'green') {
//  console.log('绿色', flag)
 root.style.setProperty("--color", "#0fbdbd");
 root.style.setProperty("--Qcolor", "#DDF5FA");
 root.style.setProperty("--actColor", "#fff");
 root.style.setProperty("--bg", "#000");
 root.style.setProperty("--itemBg", "#071E4C");
 root.style.setProperty("--itemSky", "#06306E");
 root.style.setProperty("--itemSkyColor", "#FFF");
} else {
//  console.log('默认', flag)
 root.style.setProperty("--color", "#007bff");
 root.style.setProperty("--Qcolor", "#DBE9FF");
 root.style.setProperty("--actColor", "#fff");+
 root.style.setProperty("--bg", "#000");
 root.style.setProperty("--itemBg", "#071E4C");
 root.style.setProperty("--itemSky", "#06306E");
 root.style.setProperty("--itemSkyColor", "#FFF"); 
}
Vue.directive('removeAriaHidden', {
  bind(el, binding) {
    let ariaEls = el.querySelectorAll('.el-radio__original');
    ariaEls.forEach((item) => {
      item.removeAttribute('aria-hidden');
    });
  }
});
Vue.use(Element, {size:'mini'});
new Vue({
  router,
  render: h => h(App)
}).$mount('#app')
