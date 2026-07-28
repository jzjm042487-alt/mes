package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationapproval.service.impl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationapproval.service.DelegationApprovalService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationapproval.sql.DelegationApprovalSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.WithdrawalData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.WithdrawalDetailData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.HttpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/29$
 * @see
 */
@Slf4j
public class DelegationApprovalServiceImpl implements DelegationApprovalService {
    @Override
    public void ApprovalCallback(String dataId) {
        PuMethod.methodThrowsExceptionException(conn -> {
            JSONObject JS = new JSONObject();
            String type = JDBCUtils.getValue(conn, DelegationApprovalSql.queryTypeSql, dataId);
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询数据类型sql:{},dataId:{}", DelegationApprovalSql.queryTypeSql, dataId);
            if (StringUtils.isNotEmpty(type))
                if ("0".equals(type)) {
                    List<Map<String,Object>> map = new ArrayList<>();

                    //根据dataId查询明细数据
                    List<WithdrawalDetailData> withdrawalDetailData = JDBCUtils.getForList(conn, WithdrawalDetailData.class, DelegationApprovalSql.queryDetailTaskIdSql, dataId);
                    if(StringUtils.isEmpty(withdrawalDetailData))
                        throw new RuntimeException("撤回数据为空!!!");
                    for (WithdrawalDetailData detailData : withdrawalDetailData) {
                        Map<String, Object> paramMap = new HashMap<>();
                        paramMap.put("momId", detailData.getMomTaskId());
                        map.add(paramMap);
                        JDBCUtils.update(conn, DelegationApprovalSql.updateQcTaskStatusSql, detailData.getMomTaskId());
                    }
                    //调用探伤数智系统撤回接口
                    getData(map);
                } else if("1".equals( type)){
                    //调用调用ESB接口(post通用) operationCode=Http.substitute
                    List<Map<String,Object>> map = new ArrayList<>();

                    //根据dataId查询明细数据
                    List<WithdrawalDetailData> withdrawalDetailData = JDBCUtils.getForList(conn, WithdrawalDetailData.class, DelegationApprovalSql.queryDetailTaskIdSql, dataId);
                    if(StringUtils.isEmpty(withdrawalDetailData))
                        throw new RuntimeException("撤回数据为空!!!");
                    for (WithdrawalDetailData detailData : withdrawalDetailData) {
                        Map<String, Object> paramMap = new HashMap<>();
                        paramMap.put("momId", detailData.getMomTaskId());
                        paramMap.put("material", detailData.getBaseMetal());
                        paramMap.put("specification", detailData.getBaseMetalDiameter());
                        paramMap.put("subMaterial", detailData.getSonMetal());
                        paramMap.put("subSpecification", detailData.getSonMetalDiameter());
                        map.add(paramMap);
                    }
                    JSONObject esbResponse = HttpUtil.callEsbByPost(HttpUtil.substitute, map);
                    String code = esbResponse.getString("code");

                    if (!"200".equals(code) && !"100".equals(code)) {
                        String errorMsg = esbResponse.getString("mesg") != null ?
                                esbResponse.getString("mesg") : esbResponse.getString("msg");
                        throw new RuntimeException("调用ESB接口失败: " + errorMsg);
                    }
                    log.info("ESB接口调用成功，返回:{}", esbResponse);
                }
            return JS;
        });
    }

    /**
     * post请求
     * @param map
     * @return
     * @throws Exception
     */
    public static void getData(List<Map<String,Object>> map) throws RuntimeException{
        log.error("请求探伤数智系统撤回接口地址:{},参数:{}",HttpUtil.ESB_ZS +"/"+ HttpUtil.withdrawByMomId,JSON.toJSONString(map));

        String str = HttpRequest
                .post(HttpUtil.ESB_ZS +"/"+ HttpUtil.withdrawByMomId)
                .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.withdrawByMomId)
                .body(JSON.toJSONString(map), "application/json")
                .execute().body();
        log.error("探伤数智系统返回数据:{}",str);
        com.alibaba.fastjson.JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if (!"200".equals(code)) {
            throw new RuntimeException(data.get("msg").toString());
        }
    }
}
