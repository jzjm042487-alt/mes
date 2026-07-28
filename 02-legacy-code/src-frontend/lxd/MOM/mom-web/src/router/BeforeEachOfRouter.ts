import cache from "@/utils/cache";
import router from "./index";
import { getInfo } from "@/api";
const mode = import.meta.env.MODE;
router.beforeEach((to, from, next) => {
  document.title=to.meta.title as string||'东锅MOM';
  // web 端的路由守卫
  if (['test'].includes(mode)) {
    next();
  }else{
    if (cache.session.get("userId")) {
      next();
    } else {
      getInfo().then(res=>{next()});
    }
  }
});
