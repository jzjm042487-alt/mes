package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.task;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.HttpUtil;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.SqlUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.dto.StandardSystemDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.sql.TaskSql;
import io.iec.edp.caf.boot.context.CAFContext;
import lombok.extern.slf4j.Slf4j;


import java.util.*;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/19$
 * @see
 */
@Slf4j
public class StandardSystem extends BaseService {
    public void standardSystem() {
        SessionUtils.executeMethodWithSW(() -> {
            List<StandardSystemDto> standardSystems = sqlQuery(TaskSql.queryWorkShopData, new BaseConvertToList<StandardSystemDto>() {
            });
            if (standardSystems != null && standardSystems.size() > 0) {
                for (StandardSystemDto standardSystem : standardSystems) {
                    JSONObject result = getTXResult(modifyMessage(standardSystem));
                    String code = result.getString("code");
                    if ("200".equals(code)) {


                        Object dataArray = result.getJSONArray("data");
                        List<Map<String, Object>> details = (List<Map<String, Object>>) dataArray;
                        if (details != null && details.size() > 0) {
                            //删除明细表数据
                            sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.deleteDetailDataSql, standardSystem.getId()));
                            //删除附件表数据
                            sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.deleteFJSql, standardSystem.getId()));
                            for (Map<String, Object> detail : details) {
                                String id = UUID.randomUUID().toString();
                                Integer res = sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.addDetailDataSql,
                                        id,
                                        standardSystem.getBztx(),
                                        detail.get("Gy"),
                                        detail.get("Hgxm"),
                                        detail.get("Hjff"),
                                        standardSystem.getId(),
                                        detail.get("Qzrq"),
                                        detail.get("Sqrq"),
                                        detail.get("Xmdh"),
                                        detail.get("Ygbh"),
                                        detail.get("Zsbh"),
                                        detail.get("Zsyxq"),
                                        CAFContext.current.getCurrentSession().getUserName()
                                ));
                                if (res == 0)
                                    throw new RuntimeException("修改明细数据发生了SQL异常!!!");
                                List<Map<String, Object>> fjs = (List<Map<String, Object>>) detail.get("Zsfj");
                                if (fjs != null && fjs.size() > 0)
                                    for (Map<String, Object> fj : fjs) {
                                        Integer res2 = sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.addFJSql,
                                                standardSystem.getBztx(),
                                                fj.get("fileName"),
                                                fj.get("fileBase64"),
                                                id
                                        ));
                                        if (res2 == 0)
                                            throw new RuntimeException("新增附件数据发生了SQL异常!!!");
                                    }
                            }
                        }
                        sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.updateDataStatusSql, standardSystem.getId()));
                    }

                }
            }
            return Result.OK();
        });

    }

    private Map<String, Object> modifyMessage(StandardSystemDto data) {
        Map<String, Object> map = new HashMap<>();
        map.put("Bztx", data.getBztx());
        map.put("Fcmc", data.getFcmc());
        return map;
    }

    private JSONObject getTXResult(Map<String, Object> postMap) throws RuntimeException {

        long timestamp = new Date().getTime() / 1000L;
        String url = HttpUtil.ESB_CS + "/" + HttpUtil.cgmomxtzyhq;
        log.error("url:" + url + "  param:" + JSONObject.toJSONString(postMap));
        String str = HttpRequest
                .put(url)
                .header("Content-Type", "application/json")
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("X-ECC-Current-Tenant", "921184")
                .header("language", "zh-CHS")
                .header("Authorization", "Bearer f295680f-8484-1b90-f09c-dc2b43d818e8")
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.cgmomxtzyhq)
                .timeout(5000)
                .body(JSONObject.toJSONString(postMap))
                .execute().body();
        log.error("result:" + str);
        JSONObject data = JSON.parseObject(str);
        if (str.contains("error"))
            throw new RuntimeException("请求接口报错," + data.getString("error"));

        JSONObject returnValue = JSONObject.parseObject(data.getString("returnValue"));
        return returnValue;
    }
}
