package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service.serviceImpl;

import com.alibaba.fastjson.JSONObject;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.Pin;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.PinDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.ReportWorkData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.mapper.PinWeldingDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service.PinWeldingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LogUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 销钉焊报工
 * @author LJ
 * @date 2023/12/14$
 * @see
 */
@Service
public class PinWeldingServiceImpl implements PinWeldingService {
    JDBCUtils jdbcutils = new JDBCUtils();

    /**
     * 销钉焊首页
     * @param pin
     * @return
     */
    @Override
    public JSONObject getPinWeldingPageFirstData(Pin pin) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取销钉焊首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //首页销钉焊数据------------------------------------------------------------------------------
            List<Pin> list = jdbcutils.getForList(conn, Pin.class, PinWeldingDataSql.pinConditionalQuerySql(pin, PinWeldingDataSql.firstPageSql));
            //数据总数-----------------------------------------------------------------------------------
//            BigDecimal totality = jdbcutils.getValue(conn, PinWeldingDataSql.pinCountSql(PinWeldingDataSql.pinConditionalQuerySql(pin, PinWeldingDataSql.firstPageSql)));
            if (list != null)
                list = list.stream().map(object -> {
                    Pin detail = new Pin();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getMomstatus() == null)
                        detail.setMomstatus(pin.getMomstatus());
                    return detail;
                }).sorted(Comparator.comparing(Pin::getJOBNUMBER).thenComparing(Pin::getPARTSDRAWINGNUMBER)).collect(Collectors.toList());
            JS.put("data", list == null ? new ArrayList<Pin>() : list);
            //JS.put("totality", totality == null ? 0 : totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 销钉焊详情获取分页数据
     *
     * @param pin
     * @return
     */
    @Override
    public JSONObject getPinWeldingPageData(Pin pin) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取销钉焊首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //销钉焊数据------------------------------------------------------------------------------
            String sql=PinWeldingDataSql.pinConditionalQuerySql(pin, PinWeldingDataSql.sql);
            sql=sql.split("order by")[0];
            if(pin.getMomstatus().equals("0"))
                sql=sql+" AND per.qty/er.qty>per.FINISHQTY ";
            else
                sql=sql+" AND per.qty/er.qty=per.FINISHQTY ";
            sql=sql+" order by to_number(REPLACE(SUBSTR(COMPONENTDRAWINGNUMBER, INSTR(COMPONENTDRAWINGNUMBER, '-') + 1, 2),'-',''),'99'),batno ";
            List<Pin> list = jdbcutils.getForList(conn, Pin.class,sql );
           //数据总数-----------------------------------------------------------------------------------
//            BigDecimal totality = jdbcutils.getValue(conn, PinWeldingDataSql.pinCountSql(PinWeldingDataSql.pinConditionalQuerySql(pin, PinWeldingDataSql.sql)));
            JS.put("data", list == null ? new ArrayList<Pin>() : list);
//            JS.put("totality", totality == null ? 0 : totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 销钉焊明细获取数据
     *
     * @param bid
     * @return
     */
    @Override
    public JSONObject getPinWeldingDetailData(String bid) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取销钉焊明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //通过零件订单分批id获取零件订单id以及零件名称等数据-------------------------------------------------
            List<PinDetail> list = jdbcutils.getForList(conn, PinDetail.class, PinWeldingDataSql.getDetail(bid));
            JS.put("data", list == null ? new ArrayList<PinDetail>() : list.stream()
                    .map(object -> {
                        PinDetail detail = new PinDetail();
                        BeanUtils.copyProperties(object, detail);
                        //未报工数赋值
                        detail.setUNCOMPLETEQTY(detail.getQTY().subtract(detail.getFINISHQTY()));
                        //完成进度赋值
                        detail.setCompProgress(detail.getFINISHQTY().multiply(new BigDecimal("100")).divide(detail.getQTY(), 2, BigDecimal.ROUND_HALF_UP) + "");
                        //直径、长度赋值
                        if (detail.getCOMPONENTDRAWINGNAME().contains(";")) {
                            detail.setLENGTH(new BigDecimal(detail.getCOMPONENTDRAWINGNAME().split(";")[1].split("=")[1]));
                            detail.setDIAMETER(new BigDecimal(detail.getCOMPONENTDRAWINGNAME().split(";")[0].split("φ")[1]));
                        } else if (detail.getCOMPONENTDRAWINGNAME().contains("×")) {
                            detail.setLENGTH(new BigDecimal(detail.getCOMPONENTDRAWINGNAME().split("×")[1]));
                            detail.setDIAMETER(new BigDecimal(detail.getCOMPONENTDRAWINGNAME().split("×")[0].split("钉")[1]));
                        }
                        return detail;
                    }).filter(t->t.getUNCOMPLETEQTY().compareTo(new BigDecimal("0"))==1).collect(Collectors.toList()));
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 报工
     *
     * @param detail
     * @return
     */
    @Override
    public JSONObject reportingForWork(PinDetail detail) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("销钉焊报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //获取零件id及完成数量-----------------------------------------------------------------------
            PinDetail pinDetail = jdbcutils.getInstance(conn, PinDetail.class, PinWeldingDataSql.getCompData(detail.getCID()));
            String status = "0";
            if (pinDetail != null) {
                if (detail.getQTY().subtract(pinDetail.getFINISHQTY()).compareTo(detail.getMOMTOTALNUMBER()) == -1) {
                    throw new RuntimeException("报工数大于未完成数!");
                } else if (detail.getQTY().subtract(pinDetail.getFINISHQTY()).compareTo(detail.getMOMTOTALNUMBER()) == 0) {
                    status = "1";
                }
                //修改零件订单数据-------------------------------------------------------------------
                Integer result = jdbcutils.update(conn, PinWeldingDataSql.updateCompData(detail.getCID()), detail.getMOMTOTALNUMBER(), status);
                if (result == 0) {
                    throw new RuntimeException("报工失败!");
                }
                //添加报工数据-------------------------------------------------------------------------
                String id = UUID.randomUUID().toString();
                Integer result1 = jdbcutils.update(conn, PinWeldingDataSql.reportingForWorkMainSql(), id, detail.getMOMTOTALNUMBER(), detail.getBID(), detail.getCID());
                for (ReportWorkData re : detail.getReportWorkData()) {
                    Integer result2 = jdbcutils.update(conn, PinWeldingDataSql.reportingForWorkDetailSql(), UUID.randomUUID().toString(), id, re.getMomNumber(), re.getUserId());
                    if (result1 == 0 || result2 == 0) {
                        throw new RuntimeException("报工失败!");
                    }
                }
            }
            JS.put("data", null);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            LogUtil.error("销钉焊报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    private String getStringIds(List<Pin> t) {
        String idsStr = "";
        for (int i = 0; i < t.size(); i++) {
            if (i < t.size() - 1) {
                idsStr += "'" + t.get(i).getID() + "',";
            } else {
                idsStr += "'" + t.get(i).getID() + "'";
            }
        }
        return idsStr;
    }
}
