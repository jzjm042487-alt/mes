import { Theme } from "@/utils/tool";
// import Mock from "@/utils/mock";

/* 模拟请求 */ 
// console.log('mock引入成功=>',Mock);


/* 主题色 */
let root = document.querySelector(":root") as HTMLElement;
for (const prop in Theme) {
  if (Theme.hasOwnProperty(prop)) {
    const color = Theme[prop];
    root.style.setProperty("--igix-"+prop.substring(2), color );
  }
}
