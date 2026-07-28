import router from "./index";
import { getToken } from "@/utils/request";
import { getInfo } from "@/api";
router.beforeEach((to, from, next) => {
  if(router.hasRoute('MobileHome')){next();return;}
  // web 端的路由守卫
  if (getToken()) {
    next();
  }else{
    getInfo().then(res=>{next()});
  }
});
