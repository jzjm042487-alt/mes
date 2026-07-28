/// <reference types="vite/client" />
declare module "element-plus/dist/locale/zh-cn.mjs";
// 引入vue类型检测
declare module "*.vue" {
  import { DefineComponent } from "vue"
  const component: DefineComponent<{}, {}, any>
  export default component
}
declare module '@/utils/request' {
  export const $post: any;
  export const $get: any;
  export const $put: any;
  export const $del: any;
}
// declare module '@/utils/utils' {
//   export const utils: any;
// }