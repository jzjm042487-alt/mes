package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.service.impl;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.entity.FixedWelding;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.entity.FixedWeldingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.service.FixedWeldingMeritsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.vo.Query;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/7/17$
 * @see
 */
@Slf4j
@Service
public class FixedWeldingMeritsServiceImpl implements FixedWeldingMeritsService {
    JDBCUtils jdbcutils = new JDBCUtils();

    //查询绩效
    @Override
    public JSONObject selectMeritsData(Query query) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询固定焊绩效数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询固定焊绩效数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(queryData);
            if (query != null) {
                if (StringUtils.isNotEmpty(query.getJobNumber())) {
                    sql.insert(sql.indexOf("GROUP BY"), " and a.JOBNUMBER like '%" + query.getJobNumber() + "%' ");
                }
                if (StringUtils.isNotEmpty(query.getPartsDrawingNumber())) {
                    sql.insert(sql.indexOf("GROUP BY"), " and a.PARTSDRAWINGNUMBER  like '%" + query.getPartsDrawingNumber() + "%' ");
                }
                if (StringUtils.isNotEmpty(query.getProcessName())) {
                    sql.insert(sql.indexOf("GROUP BY"), " and   a.PROCESSNAME ='" + query.getProcessName() + "' ");
                }
                if (StringUtils.isNotEmpty(query.getMomProcessName())) {
                    sql.insert(sql.indexOf("GROUP BY"), " and d.MOMPROCESSNAME = '" + query.getMomProcessName() + "' ");
                }
                if (query.getTimes().length > 0) {
                    if(StringUtils.isNotEmpty(query.getTimes()[0])&&StringUtils.isNotEmpty(query.getTimes()[1]))
                    sql.insert(sql.indexOf("GROUP BY"), " and b.MOMENDTIME >= TO_TIMESTAMP('" + query.getTimes()[0]+" 00:00:00" + "','YYYY-MM-DD HH24:MI:SS.FF') and b.MOMENDTIME <=TO_TIMESTAMP('" + query.getTimes()[1]+"23:59:59" + "','YYYY-MM-DD HH24:MI:SS.FF') ");
                }
            }
            sql.insert(sql.indexOf("GROUP BY"), " and b.MOMPEPORTINGWORKER='" + new UserData().getUserData() + "' ");
            List<FixedWeldingDetail> data = jdbcutils.getForList(conn, FixedWeldingDetail.class, sql.toString());
            FixedWelding returnData=new FixedWelding();
            if (data != null && data.size() > 0) {
                data = data.stream().map(object -> {
                    FixedWeldingDetail detail = new FixedWeldingDetail();
                    BeanUtils.copyProperties(object, detail);
                    BigDecimal can = (detail.getMOMPROCESSNAME().equals("打底")) ? new BigDecimal("0.4") : new BigDecimal("0.6");
                    if (detail.getPROCESSNAME().contains("角焊缝"))
                        detail.setMOMCOMPMERITSQTY(detail.getMOMCOMPWELDQTY()
                                .multiply(can)
                                .multiply((Integer.parseInt(detail.getMOMLONG()) < 100 ? new BigDecimal("2") : new BigDecimal("7"))));
                    return detail;
                }).collect(Collectors.toList());
                returnData.setDetails(data);
                returnData.setMeritsWeldTotalQTY(data.stream().map(FixedWeldingDetail::getMOMCOMPMERITSQTY).reduce(BigDecimal.ZERO, BigDecimal::add));
                returnData.setCompWeldToTalQTY(data.stream().map(FixedWeldingDetail::getMOMCOMPWELDQTY).reduce(BigDecimal.ZERO, BigDecimal::add));

            }
            JS.put("data", returnData == null ? new ArrayList<>() : returnData);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询固定焊绩效数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryProcesses(String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询固定焊绩效下拉数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询固定焊绩效下拉数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(queryProcess);
            sql.append(" and b.MOMPEPORTINGWORKER='" + new UserData().getUserData() + "'");
            List<FixedWeldingDetail> data = jdbcutils.getForList(conn, FixedWeldingDetail.class, sql.toString());
            List<String> list = new ArrayList<>();
            //工序
            if ("0".equals(status))
                list = data.stream().map(FixedWeldingDetail::getPROCESSNAME).collect(Collectors.toList()).stream().filter(distinctByKey(t -> t)).collect(Collectors.toList());
                //工步
            else
                list = data.stream().map(FixedWeldingDetail::getMOMPROCESSNAME).collect(Collectors.toList()).stream().filter(distinctByKey(t -> t)).collect(Collectors.toList());
            JS.put("data", list == null ? new ArrayList<>() : list);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询固定焊绩效下拉数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public static <T> Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }

    public static final String queryData = "SELECT" +
            " NVL(b.MOMGDHDIAMETER, '0') MOMDIAMETER, " +
            " nvl(b.MOMGDHWALLTHICK,'0') MOMTHICK, " +
            " d.MOMPROCESSNAME," +
            " nvl(a.MOMLONG ,'0') MOMLONG," +
            " a.PROCESSNAME," +
            "  a.JOBNUMBER," +
            "  a.PARTSDRAWINGNUMBER," +
            " TO_CHAR(b.MOMENDTIME,'yyyy-mm-dd') MOMTIME, " +
            " SUM(b.MOMCOMPLETEDQUANTNO ) MOMCOMPWELDQTY," +
            " sum(b.MOMCOMPLETEDQUANTNO*nvl(pz.COEFFICIENT1,1)*nvl(pz.COEFFICIENT2,1)) MOMCOMPMERITSQTY" +
            " FROM" +
            " DGMOMPTDISPATCHORDER a" +
            " JOIN DGMOMPTDGMOMGLSCZXBZBG b ON b.MOMDISPATCHORDER = a.ID" +
            " JOIN DGMOMPTDGFGMCOMPONENT e ON e.id = b.MOMCOMPONENTORDERID" +
            " JOIN DGMOMPTDGMOMGLLJJCSJGXMX c ON b.MOMDISPATCHORDERDETAIL = c.ID" +
            " JOIN DGMOMPTDGYJYSTANDARDPROCESS d ON c.MOMPROCESSID = d.ID" +
            " left JOIN DGMOMPTDGMOMGLHQYJXPZ pz " +
            "   on pz.WALLTHICKNESS = b.MOMGDHWALLTHICK and pz.EXTERNALDIAMETER = b.MOMGDHDIAMETER and\n" +
            "   pz.PROCESSCORRELATION = c.PARENTID and pz.STANDARDPROCESS=d.id" +
            " WHERE " +
            " DISPATCHTYPE IN (5,6)" +
            " and d.MOMPROCESSNAME in ('打底','盖面')" +
            " GROUP BY" +
            " NVL(b.MOMGDHDIAMETER, '0')," +
            " nvl(b.MOMGDHWALLTHICK,'0') ," +
            " d.MOMPROCESSNAME," +
            " a.MOMLONG," +
            "  a.JOBNUMBER," +
            "  PARTSDRAWINGNUMBER," +
            " TO_CHAR(b.MOMENDTIME,'yyyy-mm-dd')," +
            " a.PROCESSNAME" +
            " order by  MOMTIME  desc";
    public static final String queryProcess = "SELECT" +
            " d.MOMPROCESSNAME," +
            " a.PROCESSNAME " +
            " FROM" +
            " DGMOMPTDISPATCHORDER a" +
            " JOIN DGMOMPTDGMOMGLSCZXBZBG b ON b.MOMDISPATCHORDER = a.ID" +
            " JOIN DGMOMPTDGFGMCOMPONENT e ON e.id = b.MOMCOMPONENTORDERID" +
            " JOIN DGMOMPTDGMOMGLLJJCSJGXMX c ON b.MOMDISPATCHORDERDETAIL = c.ID" +
            " JOIN DGMOMPTDGYJYSTANDARDPROCESS d ON c.MOMPROCESSID = d.ID" +
            " WHERE " +
            " DISPATCHTYPE IN (5,6)" +
            " and d.MOMPROCESSNAME in ('打底','盖面') ";
}
