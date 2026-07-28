import { getToken } from "@/utils/attachurl";
import cache from "@/utils/cache";
import { $get, $post } from "@/utils/request";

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

/**
 * 平台获取图片
 * @param code 图片编号
 * @returns Promise<图片url>
 */
export async function getImage(code: string) {
  // 获取图片
  const query = {
    entityFilter: {
      FilterConditions: [
        {
          FilterField: "DiagramCode",
          Compare: 6,
          Value: code,
          Relation: 1,
          Expresstype: 0,
          relation: 0,
        },
      ],
      SortConditions: [],
      IsUsePagination: true,
      Pagination: { PageIndex: 1, PageSize: 20, PageCount: 0, TotalCount: 0 },
    },
    requestInfo: { dataChange: [], variableChange: null },
  };
  return $post(
    "/api/dgmompt/dgmomgl/v1.0/sketchlibrary_frm/extension/filter",
    query,
    false
  ).then((res: any) => {
    if (res.returnValue && res.returnValue.result.length) {
      const imgObj = {
        url: "/api/runtime/dfs/v1.0/doc/filecontent",
        id: res.returnValue.result[0]["diagramFileUP"]["attachmentId"],
        token: "",
      };
      imgObj.token = getToken(imgObj.id);
      return `${imgObj.url}?metadataid=${imgObj.id}&rootid=default-root&token=${imgObj.token}`;
    } else {
      console.log("未获取到图片=>");
      return "";
    }
  });
}
