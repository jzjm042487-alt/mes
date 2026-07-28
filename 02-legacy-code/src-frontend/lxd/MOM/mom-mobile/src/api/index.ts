import cache from "@/utils/cache";
import { $get, $put } from "@/utils/request";

interface menuType {
  id: string;
  name: string;
  code: string;
  menuPath: string;
  index?: number;
}
/**
 * 获取用户登录信息
 */
export async function getInfo() {
  let res = await $get("/api/runtime/sys/v1.0/userinfos/data");
  if (res.userInfo) {
    cache.session.set("userName", res.userInfo.name);
    cache.session.set("userId", res.userInfo.id);
    cache.session.set("orgId", res.userInfo.orgId);
    return Promise.resolve(res);
  } else {
    cache.session.remove("userName");
    cache.session.remove("userId");
    cache.session.remove("orgId");
    return Promise.reject(res);
  }
}

/**
 * 获取用户菜单权限字段
 * @returns
 */
export async function getPermis() {
  let res: menuType[] = await $get(
    "/api/runtime/sys/v1.0/functions/funcGroups?funcType=4",
    {}
  );
  let havePermis: menuType[] = [];
  if (Array.isArray(res)) {
    const reg = new RegExp(/移动端执行$/);
    res.forEach((menu) => {
      if (reg.test(menu.menuPath)) {
        havePermis.push(menu); //将获取的code作为权限字段
      }
    });
  }
  return havePermis;
}

/**
 * 获取小组人员列表
 * @returns
 */
export function getTeamList(teamId: string,pageIndex:number,pageSize:number) {
  return $put(
    "/api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm/extension/query",
    { dataChange: [], variableChange: null },
    {
      entityFilter:JSON.stringify({"FilterConditions":[{"filterField":"ParentID","value":teamId,"lbracket":"","rbracket":"","relation":0,"compare":0,"expresstype":0}],"SortConditions":[],"IsUsePagination":true,"Pagination":{"PageIndex":pageIndex,"PageSize":pageSize,"PageCount":0,"TotalCount":0}}),
    }
  );
}

/**
 * 获取当前用户所在班组列表
 * @returns
 */
export function getUserTeam(userId: string) {
  return $get(`/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getTeamGroup/${userId}`, false)
}

/**
 * 获取用户所属车间信息
 * @returns
 */
export function getUserFactory() {
  return $get(`/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo`, false)
}