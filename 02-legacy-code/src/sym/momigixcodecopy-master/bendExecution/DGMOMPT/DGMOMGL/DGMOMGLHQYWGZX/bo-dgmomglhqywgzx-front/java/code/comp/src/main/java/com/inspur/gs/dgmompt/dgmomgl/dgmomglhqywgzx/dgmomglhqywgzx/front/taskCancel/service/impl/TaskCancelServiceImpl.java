package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.service.impl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.Sm3Tools;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.entity.TaskCancelEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.entity.TaskCancelQueryEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.service.TaskCancelService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.vo.ProductionLineVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.vo.TaskCancelVo;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @Author sym
 * @Date 2024:01:05 09:46:03
 **/
@Service
public class TaskCancelServiceImpl extends BaseService implements TaskCancelService {
    String res = "";

    /**
     * 根据查询条件获取主列表数据
     *
     * @param queryEntity@return
     */
    @Override
    public JSONObject getMainListData(TaskCancelQueryEntity queryEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId(), EntityIdEnum.DISPATCHERORDERMETAID.getMetaId(),
                EntityIdEnum.LINEMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String mainSql = getListBql(queryEntity);
            List<TaskCancelVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<TaskCancelVo>(){});
            String listCountSql = getListCountBql(queryEntity);
            Object obj = getBqlExecuter().executeScalar(listCountSql, refIds);
            int count = 0;
            if (obj != null) {
                count = Integer.parseInt(String.valueOf(obj));
            }
            resJson.put("data", mainDataList);
            resJson.put("total",count);
        } catch (Exception e) {
            //异常时数据回滚
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据查询条件获取主列表数据
     *
     * @param list@return
     */
    @Override
    public JSONObject taskCancel(List<TaskCancelEntity> list) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "任务取消成功!");
        resJson.put("status", 200);
        if (list.size() == 0) {
            resJson.put("info", "任务不可为空!");
            resJson.put("status", 500);
            return resJson;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //派工单明细表的beId
        IStandardLcp dispatchDetailIdLcp = iLcpFactory.createLcpByBEId("018220d8-3684-4e02-bc85-8b0043938394");
        try {
            for (TaskCancelEntity queryEntity : list) {
                String result = taskCancel(queryEntity);
                if (res.equals("500")) {
                    resJson.put("info", result);
                    resJson.put("status", 500);
                    return resJson;
                }
                if (result == null || result.equals("")) {
                    resJson.put("info", "返回结果为空!");
                    resJson.put("status", 200);
                    return resJson;
                }
                List<String> stringList = new ArrayList<>();
                if (result.contains(",")) {
                    stringList = Arrays.asList(result.split(","));
                } else {
                    stringList.add(result);
                }
                for (String str : stringList) {
                    ModifyChangeDetail detailChange = new ModifyChangeDetail(str);
                    detailChange.getPropertyChanges().put("centralizedLocking", "1");
                    dispatchDetailIdLcp.modify(detailChange);
                }
                dispatchDetailIdLcp.save();
            }
            resJson.put("data", null);
        } catch (Exception e) {
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据查询条件获取主列表数据
     *
     * @return
     */
    @Override
    public JSONObject getProductionLine() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.LINEMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getLineBql();
            List<ProductionLineVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, refIds, new BaseConvertToList<ProductionLineVo>(){});
            resJson.put("data", mainDataList);
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }


    //获取列表数据
    private String getListBql(TaskCancelQueryEntity queryEntity) throws ParseException {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                " JOBNUMBER,  " +
                " PARTSDRAWINGNUMBER,  " +
                " PARTSDRAWINGNAME,  " +
                " PRODUCTIONLINEID,  " +
                " MOMLINENAME  " +
                "FROM  " +
                "(  " +
                "SELECT  " +
                " a.JOBNUMBER,  " +
                " a.PARTSDRAWINGNUMBER,  " +
                " a.PARTSDRAWINGNAME,  " +
                " a.PRODUCTIONLINEID,  " +
                " a.MOMLINENAME,  " +
                " ROWNUM rn  " +
                " FROM  " +
                " (SELECT  " +
                " o.JOBNUMBER,  " +
                " o.PARTSDRAWINGNUMBER,  " +
                " o.PARTSDRAWINGNAME,  " +
                " d.PRODUCTIONLINEID,  " +
                " l.MOMLINENAME,  " +
                " ROW_NUMBER ( ) OVER ( PARTITION BY o.JOBNUMBER, o.PARTSDRAWINGNUMBER, o.PARTSDRAWINGNAME, l.MOMLINENAME ORDER BY o.JOBNUMBER ) AS row_num   " +
                " FROM  " +
                " dispatchOrderDetail.dispatchOrderDetail d  " +
                " LEFT JOIN dispatchOrder.dispatchOrder o ON o.ID = d.DISPATCHORDERID  " +
                " LEFT JOIN DgYjylineManagement.DgYjylineManagement l ON d.PRODUCTIONLINEID = l.ID   " +
                " WHERE  " +
                " d.HASDELETED = 0   " +
                " AND o.HASDELETED = 0 AND d.CENTRALIZEDLOCKING = '2' AND d.PRODUCTIONLINEID IS NOT NULL");
        if (queryEntity.getJobNumber() != null && !queryEntity.getJobNumber().equals("")) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + queryEntity.getJobNumber() + "%'");
        }
        if (queryEntity.getPartsDrawingNumber() != null && !queryEntity.getPartsDrawingNumber().equals("")) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + queryEntity.getPartsDrawingNumber() + "%'");
        }
        if (queryEntity.getMomLineName() != null && !queryEntity.getMomLineName().equals("")) {
            sb.append(" AND d.PRODUCTIONLINEID = '" + queryEntity.getMomLineName() + "'");
        }
        sb.append(" ) a  " +
                "  WHERE row_num = 1  " +
                "  ) b " +
                "  WHERE   " +
                "  rn > (" + queryEntity.getCurrentPage() + "-1) * " + queryEntity.getPageSize() + "  " +
                "  AND rn <= " + queryEntity.getCurrentPage() + " * " + queryEntity.getPageSize() + " ");
        return sb.toString();
    }
    //获取总条数
    private String getListCountBql(TaskCancelQueryEntity queryEntity) throws ParseException {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                " count( 1 ) COUNT " +
                " FROM (" +
                " SELECT " +
                " a.JOBNUMBER, " +
                " a.PARTSDRAWINGNUMBER, " +
                " a.PARTSDRAWINGNAME, " +
                " a.PRODUCTIONLINEID, " +
                " a.MOMLINENAME, " +
                " ROWNUM rn  " +
                "FROM " +
                " (SELECT  " +
                " o.JOBNUMBER,  " +
                " o.PARTSDRAWINGNUMBER,  " +
                " o.PARTSDRAWINGNAME,  " +
                " d.PRODUCTIONLINEID,  " +
                " l.MOMLINENAME,  " +
                " ROW_NUMBER ( ) OVER ( PARTITION BY o.JOBNUMBER, o.PARTSDRAWINGNUMBER, o.PARTSDRAWINGNAME, l.MOMLINENAME ORDER BY o.JOBNUMBER ) AS row_num   " +
                "FROM  " +
                " dispatchOrderDetail.dispatchOrderDetail d  " +
                " LEFT JOIN dispatchOrder.dispatchOrder o ON o.ID = d.DISPATCHORDERID  " +
                " LEFT JOIN DgYjylineManagement.DgYjylineManagement l ON d.PRODUCTIONLINEID = l.ID   " +
                "WHERE  " +
                " d.HASDELETED = 0   " +
                " AND o.HASDELETED = 0 " +
                " AND d.CENTRALIZEDLOCKING = '2'\n" +
                " AND d.PRODUCTIONLINEID IS NOT NULL");
        if (queryEntity.getJobNumber() != null && !queryEntity.getJobNumber().equals("")) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + queryEntity.getJobNumber() + "%'");
        }
        if (queryEntity.getPartsDrawingNumber() != null && !queryEntity.getPartsDrawingNumber().equals("")) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + queryEntity.getPartsDrawingNumber() + "%'");
        }
        if (queryEntity.getMomLineName() != null && !queryEntity.getMomLineName().equals("")) {
            sb.append(" AND d.PRODUCTIONLINEID = '" + queryEntity.getMomLineName() + "'");
        }
        sb.append(" ) a " +
                " WHERE " +
                " row_num = 1  " +
                " ) b  ");
        return sb.toString();
    }
    //获取产线
    private String getLineBql(){
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " ID, " +
                " MOMLINENAME " +
                " FROM DgYjylineManagement.DgYjylineManagement " +
                " WHERE MOMDATASTATE = 0 ");
        return sb.toString();
    }

    /**
     * 任务取消接口
     *
     * @param taskCancelEntity
     * @return
     */
    public String taskCancel(TaskCancelEntity taskCancelEntity) throws UnsupportedEncodingException {
        String appKey = "controlApi";
        String appSecret = "0571c586df89b45571c2a9e";
        long timestamp = new Date().getTime() / 1000L;
        String accessToken = Sm3Tools.Sm3EncryptText(appKey + "mom" + appSecret + String.valueOf(timestamp));
        String url = "http://10.81.201.80:9292/com.dec.mfg.mdc.controlApi.revokeTask";
        //测试环境
//        String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.revokeTask";
        String str = HttpRequest
                .post(url)
                .header("X-App-Key", appKey)
                .header("X-Account", "mom")
                .header("X-Access-Token", accessToken)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.mdc.controlApi.revokeTask")
                .body(JSONObject.toJSONString(taskCancelEntity))
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("200".equals(code)) {
            String dataString = data.getString("data");
            res = "200";
            return dataString;
        } else {
            res = "500";
            return data.getString("content");
        }
    }
}
