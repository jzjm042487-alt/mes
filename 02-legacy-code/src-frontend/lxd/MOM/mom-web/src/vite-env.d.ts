/// <reference types="vite/client" />
declare module "element-plus/dist/locale/zh-cn.mjs";
declare module 'vue-json-viewer';
declare module 'exceljs';
declare module 'echarts';
// 引入vue类型检测
declare module "*.vue" {
  import { DefineComponent } from "vue"
  const component: DefineComponent<{}, {}, any>
  export default component
}