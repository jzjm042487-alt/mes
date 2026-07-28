import cache from "@/utils/cache";
import { $get } from "@/utils/request";

/**
 * 获取用户登录信息
 */
export async function getInfo() {
  let res = await $get("/api/runtime/sys/v1.0/userinfos/data");
  if (res.userInfo) {
    cache.session.set("userId", res.userInfo.id);
    cache.session.set("orgId", res.userInfo.orgId);
    return Promise.resolve(res);
  } 
  return Promise.reject(res);
}
