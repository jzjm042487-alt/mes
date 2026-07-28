/// <reference types="vite/client" />
declare module "element-plus/dist/locale/zh-cn.mjs";
// 引入vue类型检测
declare module "*.vue" {
  import { DefineComponent } from "vue"
  const component: DefineComponent<{}, {}, any>
  export default component
}