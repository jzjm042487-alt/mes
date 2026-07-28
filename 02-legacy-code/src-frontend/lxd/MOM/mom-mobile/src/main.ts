import "@/assets/style/index.css";
import "@/assets/style/iconfonts/iconfont.css";
import router from "./router";
import "./router/BeforeEachOfRouter";
// import VConsole from "vconsole";

import { createApp } from "vue";
import App from "./App.vue";

import ElementPlus from "element-plus";
import "element-plus/dist/index.css";
import * as ElementPlusIconsVue from "@element-plus/icons-vue";
//Vant UI 仅用于移动端开发
import Vant from "vant";
import "vant/lib/index.css";
import "amfe-flexible/index.js";
import "./utils/init";
import "./common.css";
import { createPinia } from "pinia";

const app = createApp(App);
const pinia = createPinia();

// new VConsole();

// app.config.errorHandler = function (err, vm) {
//   let msg = "err=>" + err;
//   if (vm !== null) {
//     msg + "=>class:" + vm.$el.classList;
//   }
//   alert(msg);
// };

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component);
}
app.use(pinia);
app.use(ElementPlus, { size: "default" }); //移动端建议使用default
// vant
app.use(Vant);

app.use(router);
app.mount("#VueApp");
