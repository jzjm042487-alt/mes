import router from "./index";
import { getPermis } from "@/api";
import { useUserStore } from "@/stores/user";

let Permis: string[] = []; // 权限字段组
const mode = import.meta.env.MODE;

router.beforeEach(async (to, from, next) => {
  document.title = (to.meta.title as string) || "MOM系统";

  await useUserStore().loadUserInfo();

  // 开发模式直接放行
  if (["development", "test"].includes(mode)) {
    next();
  } else {
    if (to.name !== "Index" && Permis.length === 0) {
      await getPermis().then((res) => {
        Permis = res.map((item) => item.code);
      });
    }
    // 生产模式检查
    if (to.meta && typeof to.meta.permissions === "string") {
      if (Permis.includes(to.meta.permissions)) {
        next();
      } else {
        next({ name: "404Page" });
      }
    } else {
      next();
    }
  }
});
