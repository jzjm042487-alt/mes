package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.entity.ShotBlasting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.entity.ShotBlastingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.service.ShotBlastingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.ShotBlastingSql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/1/25$
 * @see
 */
@Service
public class ShotBlastingServiceImpl implements ShotBlastingService {
    JDBCUtils jdbcutils=new JDBCUtils();

    /**
     * 抛丸首页数据
     * @param shotBlasting
     * @return
     */
    @Override
    public JSONObject getShotBlastingAppMainData(ShotBlasting shotBlasting) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ShotBlasting> data=jdbcutils.getForList(conn,ShotBlasting.class, PublicDataSql.pageDataSql(ShotBlastingSql.conditionalQuerySqlNew(ShotBlastingSql.mainSql,shotBlasting), shotBlasting.getPageSize(),shotBlasting.getCurrentPage()));
            if(data!=null&&data.size()>0)
                data=data.stream().map(
                        object-> {
                            ShotBlasting detail = new ShotBlasting();
                            BeanUtils.copyProperties(object, detail);
                            detail.setStatus(shotBlasting.getStatus());
                            return detail;
                        }).sorted(Comparator.comparing(ShotBlasting::getMOMJOBNUMBER).thenComparing(ShotBlasting::getMOMPARTNO)).collect(Collectors.toList());
            BigDecimal totality=jdbcutils.getValue(conn, PublicDataSql.countDataSql(ShotBlastingSql.conditionalQuerySqlNew(ShotBlastingSql.mainSql,shotBlasting)));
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
     * 抛丸明细数据
     * @param shotBlasting
     * @return
     */
    @Override
    public JSONObject getShotBlastingAppDetailData(ShotBlasting shotBlasting) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ShotBlastingDetail> data=jdbcutils.getForList(conn, ShotBlastingDetail.class, ShotBlastingSql.conditionalQuerySqlNew(ShotBlastingSql.detailSql,shotBlasting));
            if(data!=null&&data.size()>0)
                data=data.stream().map(
                        object-> {
                            ShotBlastingDetail detail = new ShotBlastingDetail();
                            BeanUtils.copyProperties(object, detail);
                            if(detail.getMOMCOMPNUMBER()==null)
                                detail.setMOMCOMPNUMBER(new BigDecimal("0"));
                            if(detail.getMOMUNCOMPNUMBER()==null)
                                detail.setMOMUNCOMPNUMBER(new BigDecimal("0"));
                            return detail;
                        }).collect(Collectors.toList());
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
     * 抛丸报工
     * @param shotBlastingDetail
     * @return
     */
    @Override
    public JSONObject reportingForWork(ShotBlastingDetail shotBlastingDetail) {
        JSONObject JS = new JSONObject();
        JS.put("info","报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("抛丸报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //更新原材料导入完成数量
            Integer result=jdbcutils.update(conn,  ShotBlastingSql.updateYCLDRSql,shotBlastingDetail.getQty(),shotBlastingDetail.getYID(),shotBlastingDetail.getQty());
            //新增在制品库存
            long  no=new Date().getTime();
            List<ShotBlasting> xbkIds=jdbcutils.getForList(conn,ShotBlasting.class,ShotBlastingSql.selectXBKDataSql,
                    shotBlastingDetail.getMOMJOBNUMBER(),
                    shotBlastingDetail.getMOMPARTNO(),
                    shotBlastingDetail.getMOMMATERIALQUALITY(),
                    shotBlastingDetail.getMOMSPECIFICATIONS(),
                    shotBlastingDetail.getMOMLENGTH());
            Integer result1=0;
            if(xbkIds==null||xbkIds.size()==0) {
                result1 = jdbcutils.update(conn, ShotBlastingSql.insertXBKSql,
                        UUID.randomUUID().toString(),
                        shotBlastingDetail.getMOMPARTNO(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        shotBlastingDetail.getMOMJOBNUMBER(),
                        shotBlastingDetail.getQty(),
                        Long.toString(no),
                        shotBlastingDetail.getMOMMATERIALQUALITY(),
                        shotBlastingDetail.getMOMSPECIFICATIONS(),
                        shotBlastingDetail.getMOMLENGTH(),
                        shotBlastingDetail.getQty()
                );
            }else {
                result1=jdbcutils.update(conn,ShotBlastingSql.updateNumberXBKSql,shotBlastingDetail.getQty(),shotBlastingDetail.getQty(),xbkIds.get(0).getID());
            }
            //新增报工记录
            Integer result2=jdbcutils.update(conn,ShotBlastingSql.insertBGJLSql,
                    UUID.randomUUID().toString(),
                    Long.toString(no),
                    shotBlastingDetail.getQty(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    shotBlastingDetail.getMOMJOBNUMBER(),
                    shotBlastingDetail.getMOMLENGTH(),
                    "0",
                    shotBlastingDetail.getMOMMATERIALQUALITY(),
                    shotBlastingDetail.getMOMNUMBER(),
                    shotBlastingDetail.getMOMPARTNO(),
                    new UserData().getUserIDData(),
                    new UserData().getNowTime().toString(),
                    shotBlastingDetail.getMOMSPECIFICATIONS(),
                    new UserData().getNowTime().toString(),
                    "103");
            if(result==0||result1==0||result2==0){
                throw new RuntimeException("报工失败!");
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            LogUtil.error("抛丸报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }


}
