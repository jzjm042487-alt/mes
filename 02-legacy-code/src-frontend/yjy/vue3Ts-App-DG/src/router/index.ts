import { createRouter, createWebHashHistory } from "vue-router";
export const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("@/views/Web/Home.vue"),
  },
  {
    path: "/about",
    name: "About",
    component: () => import("@/views/About/About.vue"),
  },
];
export const routesMobile = [
  {
    path: "/",
    name: "menu",//主页
    component: () => import("@/views/menu.vue"),
    props:{title:'首页'} 
  },
  {
    path: "/MobileHome",
    show:true,
    name: "MobileHome",//主页
    component: () => import("@/views/AssemblyTasks/index.vue"),
    props:{title:'装配任务'} 
  },
  {
    path: "/FixedWelding",
    name: "FixedWelding",//固定焊
    show:true,
    component: () => import("@/views/FixedWelding/index.vue"),
    props:{title:'固定焊报工'} 
  },
  {
    path: "/FixedWeldingindex2",
   
    name: "FixedWeldingindex2",//固定焊
    component: () => import("@/views/FixedWelding/index2.vue"),
    props:{title:'固定焊报工'} 
  },
  {
    path: "/DjhDetails",
    name: "DjhDetails",//对接焊报工记录
    component: () => import("@/views/FixedWelding/DjhBg/DjhDetails.vue"),
    props:{title:'固定焊报工'} 
  },
  {
    path: "/djhbg",
    name: "djhbg",//对接焊报工
    component: () => import("@/views/FixedWelding/DjhBg/djhBg.vue"),
    props:{title:'固定焊报工'} 
  },
  //查看大工序，卡片点入第一层跳转
  {
    path: "/MajorProcesses",
    name: "MajorProcesses",//主页
    component: () => import("@/views/AssemblyTasks/MajorProcesses.vue"),
  },
  //报工任务第二层跳转
  {
    path: "/JobTasks",
    name: "JobTasks",//主页
    component: () => import("@/views/AssemblyTasks/JobTasks.vue"),
  },
  {
    path: "/index2",
    name: "index2",//主页
    component: () => import("@/views/AssemblyTasks/index2.vue"),
  },
  //零件明细查看明细
  {
    path: "/PartsDetails",
    name: "PartsDetails",//主页
    component: () => import("@/views/AssemblyTasks/PartsDetails.vue"),
  },
  {
    path: "/tab",
    name: "Tab",
    component: () => import("@/views/mobile/Tab.vue"),
  },
  {
    path: "/user",
    name: "userSelect",
    component: () => import("@/views/mobile/User.vue"),
  },
  {
    path: "/qrcode",
    name: "QRcode",
    component: () => import("@/views/mobile/QRcode.vue"),
  },
  {
    path: "/readme",
    name: "Readme",
    component: () => import("@/views/mobile/readme.vue"),
  },
];
export const router = createRouter({
  history: createWebHashHistory(),
  // routes: routes,
  routes: routesMobile /* 需要App.vue中的高度设置js */,
});
export default router;
