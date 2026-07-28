package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.service.impl;


import cn.hutool.http.HttpException;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.entity.Feeding;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.service.StockFeedingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.stockFeedingsql.StockFeedingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.HttpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/1/29$
 * @see
 */
@Slf4j
@Service
public class StockFeedingServiceImpl implements StockFeedingService {
    JDBCUtils jdbcutils=new JDBCUtils();

    /**
     * 备料上料App首页
     * @param feeding
     * @return
     */
    @Override
    public JSONObject getStockFeedingMainData(Feeding feeding) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取备料上料首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Feeding> data=jdbcutils.getForList(conn,Feeding.class, PublicDataSql.pageDataSql(StockFeedingSql.conditionalQuerySqlNew(StockFeedingSql.mainSql,feeding,0), feeding.getPageSize(),feeding.getCurrentPage()));
            if(data!=null&&data.size()>0)
                data=data.stream().map(
                        object-> {
                            Feeding detail = new Feeding();
                            BeanUtils.copyProperties(object, detail);
                            detail.setStatus(feeding.getStatus());
                            return detail;
                        }).collect(Collectors.toList());
            BigDecimal totality=jdbcutils.getValue(conn, PublicDataSql.countDataSql(StockFeedingSql.conditionalQuerySqlNew(StockFeedingSql.mainSql,feeding,0)));
            JS.put("data",data==null?new ArrayList<>():data);
            JS.put("totality",totality==null?0:totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    /**
     * 备料上料扫捆件码上料
     * @param momBundleNo
     * @return
     */
    @Override
    public JSONObject getStockFeedingDetailData(String momBundleNo) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取备料上料明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Feeding data=jdbcutils.getInstance(conn,Feeding.class,StockFeedingSql.SKJMSql,momBundleNo );
            JS.put("data",data==null?new ArrayList<>():data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    /**
     * 长度下拉框
     * @param feeding
     * @return
     */
    @Override
    public JSONObject getLengthData(Feeding feeding) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取长度下拉数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Feeding> data=jdbcutils.getForList(conn,Feeding.class,StockFeedingSql.conditionalQuerySqlNew(StockFeedingSql.getLengthSql,feeding,1));
            if(data!=null&&data.size()>0)
                data=data.stream().sorted(Comparator.comparing(Feeding::getMOMLENGTH)).collect(Collectors.toList());
            JS.put("data",data==null?new ArrayList<>():data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    /**
     * 材质下拉
     * @param feeding
     * @return
     */
    @Override
    public JSONObject getMaterialQualityData(Feeding feeding) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取材质下拉数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Feeding> data=jdbcutils.getForList(conn,Feeding.class,StockFeedingSql.conditionalQuerySqlNew(StockFeedingSql.getMaterialQualitySql,feeding,1));
            JS.put("data",data==null?new ArrayList<>():data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    /**
     * 规格下拉
     * @param feeding
     * @return
     */
    @Override
    public JSONObject getSpecificationsData(Feeding feeding) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取规格下拉数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Feeding> data=jdbcutils.getForList(conn,Feeding.class,StockFeedingSql.conditionalQuerySqlNew(StockFeedingSql.getSpecificationsSql,feeding,1));
            JS.put("data",data==null?new ArrayList<>():data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    /**
     * 保存上料接口
     * @param feeding
     * @return
     */
    @Override
    public JSONObject saveFeeding(Feeding feeding) {
        JSONObject JS = new JSONObject();
        JS.put("info","保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("保存上料开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Feeding> feedings=jdbcutils.getForList(conn,Feeding.class,StockFeedingSql.orderQuerySql(StockFeedingSql.conditionalQuerySqlNew(StockFeedingSql.getQtySql,feeding,1),"MomBundleNo"));
            if(feedings==null||feedings.size()==0)
                throw new RuntimeException("无可上料数据!");
            BigDecimal qty=feeding.getMOMFEEDINGQTY();
            //修改线边库上料数量
            for (Feeding f: feedings) {
                Integer result=1;
                if(f.getMOMQTY().compareTo(qty)<=0){
                    result= jdbcutils.update(conn,StockFeedingSql.updateXBKQtySql,f.getMOMQTY(),0,f.getID());
                    qty=qty.subtract(f.getMOMQTY());

                }else if(f.getMOMQTY().compareTo(qty)==1){
                    result= jdbcutils.update(conn,StockFeedingSql.updateXBKQtySql,qty,f.getMOMQTY().subtract(qty),f.getID());
                    qty=new BigDecimal("0");
                }else if(qty.compareTo(new BigDecimal("0"))==0)
                    break;
                if(result==0)
                    throw new RuntimeException("上料数量大于可上料数量");
            }
            Integer result=jdbcutils.update(conn,StockFeedingSql.insertSLJLSql,
                    UUID.randomUUID().toString(),
                    feeding.getMOMBUNDLENO(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    feeding.getMOMJOBNUMBER(),
                    feeding.getMOMLENGTH(),
                    "0",
                    feeding.getMOMMATERIALQUALITY(),
                    feeding.getMOMPARTDRAWNO(),
                    feeding.getMOMPRODUCTIONLINE(),
                    feeding.getMOMFEEDINGQTY(),
                    feeding.getMOMSPECIFICATIONS(),
                    new UserData().getNowTime().toString(),
                    "103",
                    new UserData().getUserIDData(),"","","");
            //工作中心id
            Feeding f=jdbcutils.getInstance(conn,Feeding.class,StockFeedingSql.getWorkCenterSql,feeding.getMOMPRODUCTIONLINE());
            //发送备料上料到集控
            Map<String, Object> map = new HashMap<>();
            List mainList=new ArrayList();
            Map<String, Object> mainMap = new HashMap<>();
            mainMap.put("WorkCenterID",UUID.randomUUID().toString());
            mainMap.put("WarehouseID",feeding.getMOMPRODUCTIONLINE());
            mainMap.put("NUM","");
            mainMap.put("RackFreeNum","");
            Map<String, Object> childMap = new HashMap<>();
            List list=new ArrayList();
            childMap.put("RackID","");
            childMap.put("Part_no",feeding.getMOMJOBNUMBER());
            childMap.put("Part_drawing_no",feeding.getMOMPARTDRAWNO());
            childMap.put("DrawingNum","");
            childMap.put("Material_quality",feeding.getMOMMATERIALQUALITY());
            childMap.put("outside_diameter",feeding.getMOMSPECIFICATIONS().split("×")[0].replace("φ",""));
            childMap.put("wall_thickness",feeding.getMOMSPECIFICATIONS().split("×")[1]);
            childMap.put("material_length",feeding.getMOMLENGTH());
            childMap.put("material_number",feeding.getMOMFEEDINGQTY());
            list.add(childMap);
            mainMap.put("Racks",list);
            mainList.add(mainMap);
            map.put("Warehouses",mainList);
            Integer res=getResult(map);
            if(result==0||res==0)
                throw new RuntimeException("保存数量失败");
            conn.commit();
        } catch (HttpException e){
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            JS.put("info", "请求集控接口报错:"+e.getLocalizedMessage());
            JS.put("status",510);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            LogUtil.error("保存上料结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    /**
     * 任务单查询接口
     *
     * @param maps
     * @return
     */
    public Integer getResult(Map<String,Object> maps) throws RuntimeException {
//        String appKey = "controlApi";
//        String appSecret = "0571c586df89b45571c2a9e";
        long timestamp = new Date().getTime() / 1000L;
//        String accessToken = Sm3Tools.Sm3EncryptText(appKey + "mom" + appSecret + String.valueOf(timestamp));
        String url = HttpUtil.ESB_ZS + "/" + HttpUtil.PostWarehouseInfoOrder;
        //esb
        //String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.getProductOrder?line_id=" + LineId;
        String str = HttpRequest
                .post(url)
                //.header("X-App-Key", appKey)
                //.header("X-Account", "mom")
                //.header("X-Access-Token", accessToken)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.PostWarehouseInfoOrder)
                .body(JSON.toJSONString(maps),"application/json")
                .setConnectionTimeout(50000)
                .execute().body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("100".equals(code)) {
            return 1;
        } else {
            Map<String,String> map= (Map)data;
            map.get("mesg");
            throw new RuntimeException(map.get("mesg"));
        }
    }
    /**
     * 产线下拉
     * @return
     */
    @Override
    public JSONObject getProductionLines() {
        JSONObject JS = new JSONObject();
        JS.put("info","获取规格下拉数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Feeding> data=jdbcutils.getForList(conn,Feeding.class,StockFeedingSql.getProductionLinesSql);
            JS.put("data",data==null?new ArrayList<>():data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
//    public String sendFeedingData(Feeding feeding){
//
//    }
}
