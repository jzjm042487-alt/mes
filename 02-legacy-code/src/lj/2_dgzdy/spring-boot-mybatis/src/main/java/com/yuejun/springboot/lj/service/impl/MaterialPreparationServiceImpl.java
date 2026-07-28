package com.yuejun.springboot.lj.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.*;
import com.yuejun.springboot.lj.entity.*;
import com.yuejun.springboot.lj.machiningReport106.sql.MachiningReportSql;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.CompData;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;
import com.yuejun.springboot.lj.service.MaterialPreparationService;
import com.yuejun.springboot.lj.vo.SaveMaterialPreparationVo;
import com.yuejun.springboot.mapper.TeamPlanSqlData;
import com.yuejun.springboot.mapper.UserData;
import jdk.nashorn.internal.scripts.JS;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static com.yuejun.springboot.lj.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * 备料计划
 *
 * @author LJ
 * @date 2023/10/28$
 * @see
 */
@Slf4j
@Service
public class MaterialPreparationServiceImpl implements MaterialPreparationService {
    JDBCUtils jdbcutils = new JDBCUtils();

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    /**
     * 备料主表数据查询
     *
     * @param materialPreparation
     * @return
     */
    @Override
    public JSONObject getMainListData(MaterialPreparation materialPreparation) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder dataSql = new StringBuilder("SELECT DISTINCT " +
                    " lb.id, " +
                    " regexp_replace(lb.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMJOBNUMBER, " +
                    " regexp_replace(lb.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMCOMPONENTDRAWINGNO, " +
                    " lb.MOMDISCHARGER, " +
                    " TO_CHAR( lb.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS.FF' ) MOMDISCHARGINGTIME, " +
                    " lb.MOMPRODUCTIONORDERID, " +
                    " lb.momby10 status, " +
                    " regexp_replace(LISTAGG ( gl.MOMPROJECTNAME , ',' ) WITHIN GROUP ( ORDER BY lb.id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3')  MOMPROJECTNAME, " +
                    " regexp_replace(LISTAGG ( gl.MOMPROJECTPLAN , ',' ) WITHIN GROUP ( ORDER BY lb.id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3')  MOMPROJECTPLAN," +
                    " regexp_replace(LISTAGG ( gl.MOMPARTSDRAWINGNAME , ',' ) WITHIN GROUP ( ORDER BY lb.id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3')  PARTNAME " +
                    "FROM " +
                    " DGMOMPTMOMGLLJWLGLPLJLB lb " +
                    " LEFT JOIN DGMOMPTDGMOMGLFGMGSK sk ON sk.id = lb.WORKSHOPLD  " +
                    " AND sk.momplantdesc LIKE '%103%'  " +
                    " AND sk.momdatastate = '0'  " +
                    " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on lb.MOMPRODUCTIONORDERID LIKE '%'||gl.id||'%' " +
                    "WHERE " +
                    " lb.MOMDATASTATE = '0'  " +
                    " AND lb.MOMDISCHARGER IS NOT NULL  " +
                    " AND lb.MOMXFSTATUS = '1' ");
            if (materialPreparation.getSTATUS() != null && !materialPreparation.getSTATUS().equals("")) {
                if (materialPreparation.getSTATUS().equals("0"))
                    dataSql.append("and  (lb.momby10=0 or lb.momby10 is null) ");
                else
                    dataSql.append("and  lb.momby10='" + materialPreparation.getSTATUS() + "' ");
            }
            if (materialPreparation.getMOMJOBNUMBER() != null && !materialPreparation.getMOMJOBNUMBER().equals("")) {
                dataSql.append("and  lb.MOMJOBNUMBER like'%" + materialPreparation.getMOMJOBNUMBER() + "%' ");
            }
            if (materialPreparation.getMOMCOMPONENTDRAWINGNO() != null && !materialPreparation.getMOMCOMPONENTDRAWINGNO().equals("")) {
                dataSql.append("and  lb.MOMCOMPONENTDRAWINGNO like'%" + materialPreparation.getMOMCOMPONENTDRAWINGNO() + "%' ");
            }
            //项目日期筛选
            if (materialPreparation.getStartTime() != null && !materialPreparation.getStartTime().equals("")) {
                dataSql.append(" and gl.MOMPROJECTPLAN >= '" + materialPreparation.getStartTime() + "'");
            }
            if (materialPreparation.getEndTime() != null && !materialPreparation.getEndTime().equals("")) {
                dataSql.append(" and gl.MOMPROJECTPLAN <= '" + materialPreparation.getEndTime() + "'");
            }
            dataSql.append(" GROUP BY " +
                    " lb.id, " +
                    " lb.MOMJOBNUMBER, " +
                    " lb.MOMCOMPONENTDRAWINGNO, " +
                    " lb.MOMDISCHARGER, " +
                    " TO_CHAR( lb.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS.FF' ), " +
                    " lb.MOMPRODUCTIONORDERID, " +
                    " lb.momby10 " +
                    " ORDER BY MOMDISCHARGINGTIME DESC ");
            String sql = "select count(*)  from (" + dataSql + ")";//总数

            String dataSql1 = "SELECT DISTINCT " +
                    "ID," +
                    "MOMJOBNUMBER," +
                    "MOMCOMPONENTDRAWINGNO," +
                    "MOMDISCHARGER," +
                    "MOMDISCHARGINGTIME," +
                    "MOMPRODUCTIONORDERID," +
                    "STATUS," +
                    "MOMPROJECTPLAN," +
                    "MOMPROJECTNAME," +
                    "PARTNAME" +
                    " FROM ( SELECT D.*,ROWNUM R FROM (" + dataSql;
            dataSql1 = dataSql1 +
                    ") d " +
                    " WHERE" +
                    " ROWNUM <=  " + materialPreparation.getPageSize() * materialPreparation.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (materialPreparation.getPageSize() * (materialPreparation.getCurrentPage() - 1) + 1);
            dataSql1 = dataSql1 + " ORDER BY MOMDISCHARGINGTIME DESC ";
            List<MaterialPreparation> data = jdbcutils.getForList(conn, MaterialPreparation.class, dataSql1);
            if (ObjectUtil.isEmpty(data) || data.size() == 0) {
                JS.put("data", new ArrayList<>());
                return JS;
            }

            for (int i = 0; i < data.size(); i++) {
                String qtySql = "SELECT DISTINCT " +
                        " fb.MOMNUMBER, " +
                        " fb.MOMPIPESECTION, " +
                        " fb.MOMSTOCKLENGTH," +
                        " fb.MOMPRODUCTIONORDERID," +
                        " fb.MOMSTOCKDEMAND," +
                        " to_number(nvl(fb.momby2,0)) TUBECOMPLETEQTY " +
                        "FROM " +
                        " DGMOMPTMOMGLLJWLGLPLJLB lb, " +
                        " DGMOMPTMOMGLLJWLGLPLJGQFB fb  " +
                        "WHERE " +
                        " fb.MOMPLJLBID = lb.id  " +
                        " AND fb.MOMPIPESECTION IS NOT NULL" +
                        " and lb.id=?" +
                        " and lb.momdatastate='0'" +
                        " and fb.momdatastate='0'";
                List<MaterialPreparation> preparations = jdbcutils.getForList(conn, MaterialPreparation.class, qtySql, data.get(i).getID());
                //已切原料数
                if (preparations != null && preparations.size() > 0)
                    data.get(i).setCUTRAWMATERIALSQTY(preparations.stream().map(MaterialPreparation::getTUBECOMPLETEQTY).reduce(BigDecimal.ZERO, BigDecimal::add));
                data = data.stream().map(object -> {
                    MaterialPreparation detail = new MaterialPreparation();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getEDGEQTY() == null)
                        detail.setEDGEQTY(new BigDecimal("0"));
                    if (detail.getTUBECUTTINGQTY() == null)
                        detail.setTUBECUTTINGQTY(new BigDecimal("0"));
                    if (detail.getDEMANDSEGMENTSQTY() == null)
                        detail.setDEMANDSEGMENTSQTY(new BigDecimal("0"));
                    return detail;
                }).collect(Collectors.toList());
                BigDecimal completeqty = new BigDecimal("0");
                if (ObjectUtil.isNotEmpty(preparations) && preparations.size() > 0)
                    for (MaterialPreparation preparation : preparations) {
                        int cnt = 0;
                        if (preparation.getMOMPIPESECTION().contains(","))
                            cnt = preparation.getMOMPIPESECTION().length() - preparation.getMOMPIPESECTION().replaceAll(",", "").length();
                        String[] pipe = preparation.getMOMPIPESECTION().split(",");
                        Integer DKQty = cnt;
                        Integer GDQty = cnt + 1;
                        if (preparation.getTUBECOMPLETEQTY() != null)
                            completeqty = completeqty.add(preparation.getTUBECOMPLETEQTY().multiply(new BigDecimal(GDQty)));

                        //刀口数量
//                    if (DKQty == 0)
//                        DKQty = 1;
                        data.get(i).setEDGEQTY(data.get(i).getEDGEQTY().add(new BigDecimal(DKQty * Integer.parseInt(preparation.getMOMNUMBER()))));
                        //切管管段
                        data.get(i).setTUBECUTTINGQTY(data.get(i).getTUBECUTTINGQTY().add(new BigDecimal(GDQty * Integer.parseInt(preparation.getMOMNUMBER()))));

                        //减掉余量管段
                        if ("1".equals(preparation.getMOMSTOCKDEMAND())) {
                            GDQty = GDQty - 1;
                        }
                        //需求段数
                        data.get(i).setDEMANDSEGMENTSQTY(data.get(i).getDEMANDSEGMENTSQTY().add(new BigDecimal((GDQty) * Integer.parseInt(preparation.getMOMNUMBER()))));
                    }

                //赋值左右倒角数
                //赋值左右倒角数
                MaterialPreparation dj = jdbcutils.getInstance(conn, MaterialPreparation.class, getDJDataSql, data.get(i).getID());
                if (ObjectUtil.isNotEmpty(dj)) {
                    data.get(i).setLEFTCHEMFERSQTY(dj.getLEFTCHEMFERSQTY());
                    data.get(i).setRIGHTCHEMFERSQTY(dj.getRIGHTCHEMFERSQTY());
                    data.get(i).setLEFTANDRIGHTCHEMFERSQTY(dj.getLEFTANDRIGHTCHEMFERSQTY());
                }

                //赋值原材料数
                data.get(i).setRAWMATERIALSQTY(preparations.stream().map(obj -> {
                            return new BigDecimal(obj.getMOMNUMBER());
                        }
                ).reduce(BigDecimal.ZERO, BigDecimal::add));
                data.get(i).setTUBECOMPLETEQTY(completeqty);

                String weightSql = "WITH ranked_data AS ( " +
                        "  SELECT " +
                        "    nt.SSBJBB, " +
                        "    nt.SINGLEWEIGHT, " +
                        "    nt.SUMWEIGHT, " +
                        "    nt.SSBJGUID, " +
                        "    ROW_NUMBER () OVER (PARTITION BY nt.SSBJGUID ORDER BY nt.SSBJBB DESC) AS rn " +
                        "  FROM " +
                        "    DGMOMPTDGFGMCOMPONENT nt " +
                        "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.SSBJID = nt.SSBJGUID " +
                        "  WHERE " +
                        "    sc.id IN (" + StringUtil.conversionDataForIn(data.get(i).getMOMPRODUCTIONORDERID()) + " ) " +
                        "    AND nt.SEQNO = '0' " +
                        ") SELECT " +
                        "  sum(to_number(SUMWEIGHT)) weight " +
                        "FROM " +
                        "  ranked_data " +
                        "WHERE" +
                        "  rn = 1 ";
                //重量赋值
                BigDecimal weight = jdbcutils.getValue(conn, weightSql);
                data.get(i).setWEIGHT(weight != null ? weight : new BigDecimal("0"));
                Map<String, Object> map = queryDJAndHK(conn, data.get(i).getMOMPRODUCTIONORDERID());
                data.get(i).setWELDCOMPLETEQTY(ObjectUtil.isEmpty(map.get("WELDCOMPLETEQTY"))
                        ?new BigDecimal("0"):(BigDecimal)map.get("WELDCOMPLETEQTY"));
                data.get(i).setWELDTOTALNUMBER(ObjectUtil.isEmpty(map.get("WELDTOTALNUMBER"))
                        ?new BigDecimal("0"):(BigDecimal) map.get("WELDTOTALNUMBER"));
                data.get(i).setCHAMFERCOMPLETEQTY(ObjectUtil.isEmpty(map.get("CHAMFERCOMPLETEQTY"))
                        ?new BigDecimal("0"):(BigDecimal)map.get("CHAMFERCOMPLETEQTY"));

                //赋值屏米数
                String getScreenMeterSql = "-- 使用XMLTABLE拆分逗号分隔的字符串\n" +
                        "WITH split_orders AS (\n" +
                        "  SELECT\n" +
                        "    TRIM( COLUMN_VALUE ) AS order_id \n" +
                        "  FROM\n" +
                        "    DGMOMPTMOMGLLJWLGLPLJLB t,\n" +
                        "    XMLTABLE ( ( '\"' || REPLACE ( t.MOMPRODUCTIONORDERID, ',', '\",\"' ) || '\"' ) COLUMNS COLUMN_VALUE VARCHAR2 ( 100 ) PATH '.' ) \n" +
                        "  WHERE\n" +
                        "    t.ID =? -- 这里替换为具体的ID值\n" +
                        "    \n" +
                        "  ),\n" +
                        "  calculated_values AS (\n" +
                        "  SELECT\n" +
                        "    so.order_id,\n" +
                        "    dgl.MOMPARTORDERPLANID,\n" +
                        "    dgl.MOMSPLICINGSCREENFORM,\n" +
                        "    dgl.MOMREQUIREDLENGTH,\n" +
                        "    dgl.MOMSCREENNUMBER,\n" +
                        "-- 计算单个零件的值\n" +
                        "    (\n" +
                        "      ( LENGTH( dgl.MOMSPLICINGSCREENFORM ) - LENGTH( REPLACE ( dgl.MOMSPLICINGSCREENFORM, '+', '' ) ) + 1 ) * NVL( dgl.MOMREQUIREDLENGTH, 0 ) * NVL( dgl.MOMSCREENNUMBER, 0 ) \n" +
                        "    ) AS single_value \n" +
                        "  FROM\n" +
                        "    split_orders so\n" +
                        "    INNER JOIN DGMOMPTDGMOMGLLXLLDZDH dgl ON so.order_id = TO_CHAR( dgl.MOMPARTORDERPLANID ) \n" +
                        "  WHERE\n" +
                        "    dgl.MOMDATASTATE = 0 \n" +
                        "    AND NVL( dgl.MOMLSABANDON, 0 ) = 0 \n" +
                        "  ) SELECT\n" +
                        "  SUM( single_value ) AS total_accumulated_value\n" +
                        "FROM\n" +
                        "  calculated_values" ;
                BigDecimal screenMeterQty = jdbcutils.getValue(conn,getScreenMeterSql,data.get(i).getID());
                data.get(i).setSCREENMETERQTY(screenMeterQty==null?new BigDecimal("0"):screenMeterQty);

            }
            data = data.stream().map(object -> {
                MaterialPreparation detail = new MaterialPreparation();
                BeanUtils.copyProperties(object, detail);
                if (detail.getSTATUS() == null)
                    detail.setSTATUS("0");
                if (detail.getTUBECOMPLETEQTY() == null)
                    detail.setTUBECOMPLETEQTY(new BigDecimal("0"));
                return detail;
            }).map(object -> {
                MaterialPreparation detail = new MaterialPreparation();
                BeanUtils.copyProperties(object, detail);
                String[] jobNumbers = detail.getMOMJOBNUMBER().split(",");
                Map<String, String> map = new HashMap<>();
                for (String s : jobNumbers) {
                    if (!map.containsKey(s)) {
                        map.put(s, "1");
                    }
                }
                String jobNumberStr = "";
                for (String key : map.keySet()) {
                    jobNumberStr += key + ",";
                }
                jobNumberStr = jobNumberStr.substring(0, jobNumberStr.length() - 1);
                detail.setMOMJOBNUMBER(jobNumberStr);
                return detail;
            }).collect(Collectors.toList());
            BigDecimal totality = jdbcutils.getValue(conn, sql);//备料首页数据总数
            JS.put("totality", totality);
            JS.put("data", data);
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
     * 备料明细表数据查询
     *
     * @param materialPreparation
     * @return
     */
    @Override
    public JSONObject getDetailListData(MaterialPreparation materialPreparation) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String ids = "";
            for (int i = 0; i < materialPreparation.getMOMPRODUCTIONORDERID().split(",").length; i++) {
                if (i < materialPreparation.getMOMPRODUCTIONORDERID().split(",").length - 1) {
                    ids += "'" + materialPreparation.getMOMPRODUCTIONORDERID().split(",")[i] + "',";
                } else
                    ids += "'" + materialPreparation.getMOMPRODUCTIONORDERID().split(",")[i] + "'";
            }
            StringBuilder dataSql = new StringBuilder("SELECT DISTINCT" +
                    " gl.id," +
                    " lb.id pid," +
                    " jh.id jid," +
                    " gl.MOMJOBNUMBER," +
                    " gl.MOMPARTSDRAWINGNAME MOMCOMPONENTDRAWINGNANE," +
                    " gl.MOMPARTSDRAWINGNUMBER MOMCOMPONENTDRAWINGNO," +
                    " gl.MOMPROJECTPLAN," +
                    " lb.MOMBY2|| ' '||lb.MOMBY1 MATERIALSPECIFICATIONS," +
                    " lb.momby9 status," +
                    " jh.MOMCOMPLETEQTY CHAMFERCOMPLETEQTY," +
                    "  TO_CHAR(jh.MomCompeteTime, 'YYYY-MM-DD HH24:MI:SS') endtime," +
                    " TO_CHAR( jh.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') starttime," +
                    " jh.MomIssuedStatus" +
                    " FROM" +
                    " DGMOMPTMOMGLLJWLGLPLJLB lb" +
                    " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id IN ( " + ids + " ) AND lb.MOMPRODUCTIONORDERID LIKE '%'||gl.id||'%' " +
                    " left join DGMOMPTDGMOMGLFGMGSK sk on sk.id=lb.WORKSHOPLD and sk.momplantdesc like '%103%' and sk.momdatastate='0'" +
                    " left join DGMOMPTDGMOMGLLJJJHGLBLJH jh on jh.MOMPRODUCTIONORDERID=gl.id and jh.momdatastate='0'" +
                    " WHERE " +
                    " gl.id is not null " +
                    " and lb.MOMXFSTATUS='1'" +
                    " and lb.momdatastate='0'");
            if (materialPreparation.getSTATUS() != null && !materialPreparation.getSTATUS().equals("")) {
                if (materialPreparation.getSTATUS().equals("0"))
                    dataSql.append("and  (lb.momby10=0 or lb.momby10 is null) ");
                else
                    dataSql.append("and  lb.momby10='" + materialPreparation.getSTATUS() + "' ");
            }
            if (materialPreparation.getMATERIALSPECIFICATIONS() != null && !materialPreparation.getMATERIALSPECIFICATIONS().equals("")) {
                dataSql.append(" and lb.momby1='" + materialPreparation.getMATERIALSPECIFICATIONS().split(" ")[1] + "' and lb.momby2='" + materialPreparation.getMATERIALSPECIFICATIONS().split(" ")[0] + "'");
            }

            String sql = "select count(*)  from (" + dataSql + ")";//总数

            String dataSql1 = "SELECT DISTINCT" +
                    " id, " +
                    "pid," +
                    "jid," +
                    "MOMJOBNUMBER," +
                    "MOMCOMPONENTDRAWINGNANE," +
                    "MOMCOMPONENTDRAWINGNO," +
                    "MOMPROJECTPLAN," +
                    "MATERIALSPECIFICATIONS," +
                    "CHAMFERCOMPLETEQTY," +
                    " status ," +
                    "endtime," +
                    "starttime," +
                    "MomIssuedStatus " +
                    " FROM ( select d.*,ROWNUM r from (" + dataSql;
            dataSql1 = dataSql1 +
                    ") d " +
                    " WHERE" +
                    " ROWNUM <=  " + materialPreparation.getPageSize() * materialPreparation.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (materialPreparation.getPageSize() * (materialPreparation.getCurrentPage() - 1) + 1);
            List<MaterialPreparationDetail> data = jdbcutils.getForList(conn, MaterialPreparationDetail.class, dataSql1);
            String disOrderQtySql = "SELECT DISTINCT  " +
                    " sum(FINISHEDNUM)" +
                    "FROM  " +
                    "  DGMOMPTDISPATCHORDER dis   " +
                    "WHERE  " +
                    "  dis.HASDELETED = '0'   " +
                    "  AND ( " +
                    "   dis.processname = '左倒角' OR dis.processname = '右倒角' " +
                    " OR dis.processname = '左磨光'  OR dis.processname = '右磨光' " +
                    " OR dis.processname = '左内镗' OR dis.processname = '右内镗' )   " +
                    "  AND dis.PARTORDERPLANID = ?";
//            for (int i = 0; i < data.size(); i++) {
//                BigDecimal qty = jdbcutils.getValue(conn, disOrderQtySql, data.get(i).getID());
//                data.get(i).setCHAMFERCOMPLETEQTY(qty);
//            }
            data = data.stream().map(object -> {//状态赋值
                MaterialPreparationDetail detail = new MaterialPreparationDetail();
                BeanUtils.copyProperties(object, detail);
                if (detail.getSTATUS() != null && detail.getSTATUS().contains(detail.getID())) {
                    detail.setSTATUS("1");
                } else
                    detail.setSTATUS("0");
                return detail;
            })
                    .collect(Collectors.toList());
            if (data != null && data.size() > 0) {
                for (int i = 0; i < data.size(); i++) {
                    Map<String, Object> map = queryDJAndHK(conn, data.get(i).getID());
                    data.get(i).setWELDCOMPLETEQTY(ObjectUtil.isEmpty(map.get("WELDCOMPLETEQTY"))
                            ?new BigDecimal("0"):(BigDecimal)map.get("WELDCOMPLETEQTY"));
                    data.get(i).setCHAMFERNUMBER(ObjectUtil.isEmpty(map.get("CHAMFERNUMBER"))
                            ?new BigDecimal("0"):(BigDecimal)map.get("CHAMFERNUMBER"));
                    data.get(i).setWELDTOTALNUMBER(ObjectUtil.isEmpty(map.get("WELDTOTALNUMBER"))
                            ?new BigDecimal("0"):(BigDecimal) map.get("WELDTOTALNUMBER"));
                    data.get(i).setCHAMFERCOMPLETEQTY(ObjectUtil.isEmpty(map.get("CHAMFERCOMPLETEQTY"))
                            ?new BigDecimal("0"):(BigDecimal)map.get("CHAMFERCOMPLETEQTY"));
                }
                //赋默认值
                data = data.stream().map(object -> {
                    MaterialPreparationDetail detail = new MaterialPreparationDetail();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getCHAMFERNUMBER() == null)
                        detail.setCHAMFERNUMBER(new BigDecimal("0"));
                    if (detail.getCOMPLETETOTALNUMBER() == null)
                        detail.setCOMPLETETOTALNUMBER(new BigDecimal("0"));
                    if (detail.getCHAMFERCOMPLETEQTY() == null)
                        detail.setCHAMFERCOMPLETEQTY(new BigDecimal("0"));
                    if (detail.getWELDCOMPLETEQTY() == null)
                        detail.setWELDCOMPLETEQTY(new BigDecimal("0"));
                    detail.setPID(materialPreparation.getID());
                    if (detail.getSTATUS() == null)
                        detail.setSTATUS("0");
                    if (detail.getMOMISSUEDSTATUS() == null)
                        detail.setMOMISSUEDSTATUS("0");
                    return detail;
                }).collect(Collectors.toList());
            }
            BigDecimal totality = jdbcutils.getValue(conn, sql);//备料明细数据总数
            JS.put("totality", totality);
            JS.put("data", data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    private Map<String,Object> queryDJAndHK(Connection conn, String ids) {
        if(ids.contains(","))
            ids=StringUtil.conversionDataForIn(ids);
        else ids="'"+ids+"'";
        Map<String,Object> map = new HashMap<>();
        String sql1 = "SELECT" +
                " xx.id qid," +
                " xx.MOMLEFTCHAMFER," +
                " xx.momnumber MOMUSENUMBER," +
                "xx.MOMRIGHTCHAMFER," +
                " CASE  " +
                " WHEN xx.MOMBY3 in('1','2') THEN " +
                " TO_NUMBER(nvl(NVL(xx.MOMBY1, xx.MOMBY2),0)) " +
                " ELSE " +
                " TO_NUMBER(NVL(xx.MOMBY1, 0))+TO_NUMBER(NVL(xx.MOMBY2, 0)) " +
                "END  AS  CHAMFERCOMPLETEQTY " +
                " FROM" +
                " DGMOMPTDGMOMGLCLFSCGL gl" +
                " LEFT JOIN DGMOMPTDGMOMGLLXPLDJXXB xx ON xx.MOMPARTORDERPLANID LIKE '%' || gl.id || '%' " +
                " AND xx.momdatastate = '0' " +
                " AND xx.id IS NOT NULL " +
                " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.momdatastate = '0' " +
                " AND gc.id = gl.MOMWORKSHOPLD " +
                " AND gc.MOMFACTORYNAME_CHS LIKE '%103%' " +
                " WHERE" +
                " gl.id in(#{ids}) " +
                " AND gl.HASDELETED = '0'";
        List<MaterialPreparationDetail> details = jdbcutils.getForList(conn, MaterialPreparationDetail.class, sql1.replace("#{ids}", ids));
        BigDecimal countChamfer = new BigDecimal("0");
        BigDecimal compChamfer = new BigDecimal("0");
        if (details != null && details.size() > 0) {
            List<MaterialPreparationDetail> detailList = details.stream().filter(t -> t.getQID() != null).collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getQID()))), ArrayList::new));
            if (detailList.size() > 0 && detailList != null) {
                for (MaterialPreparationDetail d : detailList) {
                    //
                    Integer countC = 0;

                    for (MaterialPreparationDetail l : details) {
                        if (d.getQID() != null && d.getQID().equals(l.getQID())) {

                            if (l.getMOMLEFTCHAMFER() != null)
                                countC++;
                            if (l.getMOMRIGHTCHAMFER() != null)
                                countC++;
                        }
                    }
                    if (d.getMOMUSENUMBER() == null) {
                        d.setMOMUSENUMBER(new BigDecimal("0"));
                    }
                    countChamfer = countChamfer.add(d.getMOMUSENUMBER().multiply(new BigDecimal(countC)));
                    compChamfer = compChamfer.add(d.getCHAMFERCOMPLETEQTY().multiply(new BigDecimal(countC)));
                }
            }
        }
        //焊口计划量
        String sql2 = "SELECT  " +
                " fb.id qid," +
                " mx.MOMLEFTCHAMFER, " +
                " fb.momrootnumber MOMUSENUMBER, " +
                " mx.MOMRIGHTCHAMFER " +
                "FROM " +
                " DGMOMPTDGMOMGLCLFSCGL gl  " +
                " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB fb on fb.MOMPARTORDERPLANID like '%'|| gl.id ||'%' and fb.momdatastate='0' and fb.id is not null " +
                " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx on mx.PARENTID= fb.id and mx.momdatastate='0' " +
                " LEFT JOIN DGMOMPTGCJMSYMGCGL gc on gc.momdatastate='0' and gc.id=gl.MOMWORKSHOPLD and gc.MOMFACTORYNAME_CHS like '%103%'" +
                " WHERE " +
                "  gl.id in (#{ids}) and gl.HASDELETED='0'";
        //焊口完成数
        String HKCompSql2 = "SELECT  " +
                " Sum(MOMCOMPLETEQUANTITY*MOMONEWELDJUNCTION) " +
                "FROM " +
                "    DGMOMPTDGMOMGLLJSCZXJCBJH  where mompartid in(#{ids}) and momdatastate='0'";
        BigDecimal HKComp = jdbcutils.getValue(conn, HKCompSql2.replace("#{ids}", ids));
        map.put("WELDCOMPLETEQTY", HKComp);
//        data.setWELDCOMPLETEQTY(HKComp);
        List<MaterialPreparationDetail> detailsH = jdbcutils.getForList(conn, MaterialPreparationDetail.class, sql2.replace("#{ids}", ids));
        BigDecimal countHanKou = new BigDecimal("0");
        if (detailsH != null && detailsH.size() > 0) {
            List<MaterialPreparationDetail> detailsHList = detailsH.stream().filter(t -> t.getQID() != null).collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getQID()))), ArrayList::new));
            if (detailsHList.size() > 0 && detailsHList != null) {
                for (MaterialPreparationDetail d : detailsHList) {
                    //焊口数
                    Integer countH = 0;
                    for (MaterialPreparationDetail l : detailsH) {
                        if (d.getQID() != null && d.getQID().equals(l.getQID())) {
                            countH++;
                        }
                    }
                    if (d.getMOMUSENUMBER() == null) {
                        d.setMOMUSENUMBER(new BigDecimal("0"));
                    }
                    countHanKou = countHanKou.add(d.getMOMUSENUMBER().multiply(new BigDecimal(countH - 1)));
                }
            }

        }
        if (countHanKou.compareTo(new BigDecimal("-1")) == 0)
            countHanKou = new BigDecimal("0");
        map.put("CHAMFERNUMBER", countChamfer);
        map.put("WELDTOTALNUMBER", countHanKou);
        map.put("CHAMFERCOMPLETEQTY", compChamfer);
//        data.setCHAMFERNUMBER(countChamfer);
//        data.setWELDTOTALNUMBER(countHanKou);
//        data.setCHAMFERCOMPLETEQTY(compChamfer);
        return map;
    }

    /**
     * 材质规格下拉
     *
     * @param materialPreparation
     * @return
     */
    @Override
    public JSONObject getMaterialSpeData(MaterialPreparation materialPreparation) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String ids = "";
            for (int i = 0; i < materialPreparation.getMOMPRODUCTIONORDERID().split(",").length; i++) {
                if (i < materialPreparation.getMOMPRODUCTIONORDERID().split(",").length - 1) {
                    ids += "'" + materialPreparation.getMOMPRODUCTIONORDERID().split(",")[i] + "',";
                } else
                    ids += "'" + materialPreparation.getMOMPRODUCTIONORDERID().split(",")[i] + "'";
            }
            StringBuilder dataSql = new StringBuilder("SELECT DISTINCT" +
                    " lb.MOMBY2|| ' '||lb.MOMBY1 MATERIALSPECIFICATIONS" +
                    " FROM" +
                    " DGMOMPTMOMGLLJWLGLPLJLB lb" +
                    " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id IN ( " + ids + " ) AND lb.MOMPRODUCTIONORDERID LIKE '%'||gl.id||'%' " +
                    " left join DGMOMPTDGMOMGLFGMGSK sk on sk.id=lb.WORKSHOPLD and sk.momplantdesc like '%103%' and sk.momdatastate='0'" +
                    " WHERE " +
                    " gl.id is not null " +
                    " and lb.MOMXFSTATUS='2'");
            if (materialPreparation.getSTATUS() != null && !materialPreparation.getSTATUS().equals("")) {
                if (materialPreparation.getSTATUS().equals("0"))
                    dataSql.append("and  (lb.momby10=0 or lb.momby10 is null) ");
                else
                    dataSql.append("and  lb.momby10='" + materialPreparation.getSTATUS() + "' ");
            }
            List<MaterialPreparationDetail> data = jdbcutils.getForList(conn, MaterialPreparationDetail.class, dataSql.toString());
            JS.put("data", data);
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

    private Map<String, String> returnHeaderMap(String lm, String zd) {
        Map<String, String> map = new HashMap<>();
        map.put("lm", lm);
        map.put("zd", zd);
        return map;
    }

    @Override
    public JSONObject getPurpose(String id) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {
            // 校验输入数据
            if (ObjectUtil.isEmpty(id)) {
                throw new IllegalArgumentException("排料记录表id不能为空！");
            }
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询用途列表数据开始,参数{}", id);
            List<SortMeterHeader> list = jdbcutils.getForList(conn, SortMeterHeader.class, selectYTData, id);//SortMeterHeader
            List<String> data = new ArrayList<>();
            if (list != null && list.size() > 0) {
                for (SortMeterHeader s : list) {
                    if (s.getMomPurpose() != null && s.getMomPurpose().contains(",")) {
                        String[] arr = s.getMomPurpose().split(",");
                        for (int i = 0; i < arr.length; i++) {
                            data.add(arr[i]);
                        }
                    }
                }
            }
            data = data.stream().distinct().filter(t -> ObjectUtil.isNotEmpty(t)).collect(Collectors.toList());
            JS.put("data", ObjectUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "查询数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询用途列表数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }

        return JS;
    }

    /**
     * 获取排序表头
     *
     * @param sortMeterHeader
     * @return
     */
    @Override
    public JSONObject getSortMeterHeader(SortMeterHeader sortMeterHeader) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序表头开始");
            List<Object> returnList = new ArrayList<>();
            returnList.add(returnHeaderMap("顺序号", "momno"));
            returnList.add(returnHeaderMap("工号", "momjobnumber"));
            returnList.add(returnHeaderMap("部件图号", "mompartno"));
            returnList.add(returnHeaderMap("材质规格", "momspecifications"));
            returnList.add(returnHeaderMap("原料长度", "materiallength"));
            returnList.add(returnHeaderMap("数量", "momnumber"));

            BigDecimal count = jdbcutils.getValue(conn, selectQFCount, sortMeterHeader.getID());
            if (count.compareTo(new BigDecimal("0")) == 1) {
                for (int i = 1; i <= count.intValue(); i++) {
                    returnList.add(returnHeaderMap("第" + i + "段", "d" + i));
                    returnList.add(returnHeaderMap("第" + i + "段用途", "y" + i));
                }
            }
            JS.put("data", returnList);
            conn.commit();
        } catch (BaseRuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getAlterErrMessage());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序表头结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取排序数据
     *
     * @param sortMeterHeader
     * @return
     */
    @Override
    public JSONObject getSortData(SortMeterHeader sortMeterHeader) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询表格数据开始");
            List<Object> returnList = new ArrayList<>();

            List<SortMeterHeader> sortMeterHeaders = jdbcutils.getForList(conn, SortMeterHeader.class, selectQFData(selectQFData, sortMeterHeader), sortMeterHeader.getID());
            if (sortMeterHeaders != null && sortMeterHeaders.size() > 0) {
                if ("1".equals(sortMeterHeader.getStatus()))
                    sortMeterHeaders = sortMeterHeaders.stream().filter(t -> t.getStatus().equals(sortMeterHeader.getStatus()) && (t.getCompqty() == null || new BigDecimal("0").compareTo(t.getCompqty()) == 0)).collect(Collectors.toList());
                if ("2".equals(sortMeterHeader.getStatus()))
                    sortMeterHeaders = sortMeterHeaders.stream().filter(t -> StringUtils.isNotEmpty(t.getUserdata())).collect(Collectors.toList());
                for (SortMeterHeader s : sortMeterHeaders) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", s.getID());
                    map.put("momno", s.getMOMBY3());
                    map.put("momjobnumber", s.getMOMJOBNUMBER());
                    map.put("mompartno", s.getMOMPARTNO());
                    map.put("momspecifications", s.getMOMSPECIFICATIONS());
                    map.put("momnumber", s.getMOMNUMBER());
                    map.put("materiallength", s.getMATERIALLENGTH());
                    map.put("status", s.getStatus());
                    map.put("userdata", s.getUserdata());
                    map.put("jkstatus", s.getJkstatus());
                    String[] pipes = s.getMOMPIPESECTION().split(",");
                    for (int i = 0; i < pipes.length; i++) {
                        if (StringUtils.isNotEmpty(pipes[i])) {
                            map.put("d" + (i + 1), pipes[i]);
                        }
                    }
                    if (StringUtils.isNotEmpty(s.getMomPurpose())) {
                        String[] momPurpose = s.getMomPurpose().split(",");
                        if (momPurpose != null && momPurpose.length > 0) {
                            for (int i = 0; i < momPurpose.length; i++) {
                                if (StringUtils.isNotEmpty(momPurpose[i])) {
                                    map.put("y" + (i + 1), momPurpose[i]);
                                }
                            }
                        }
                    }
                    returnList.add(map);
                }
            }
            JS.put("data", returnList);
            conn.commit();
        } catch (BaseRuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getAlterErrMessage());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询表格数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 保存排序数据
     *
     * @param list
     * @return
     */
    @Override
    public JSONObject saveSortData(List<HashMap<String, Object>> list) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据开始");
            for (HashMap<String, Object> map : list) {
                SortMeterHeader no = jdbcutils.getInstance(conn, SortMeterHeader.class, getQFSXH, map.get("id"));
                if (no != null && StringUtils.isNotEmpty(no.getMOMBY3())) {
                    throw new RuntimeException("顺序号已存在,不可修改!");
                } else {
                    Integer res = jdbcutils.update(conn, updateQFSXH, map.get("momno").toString(), map.get("id"));
                    if (res == 0) {
                        throw new RuntimeException("保存数据失败!");
                    }
                }
            }
            conn.commit();
        } catch (BaseRuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getAlterErrMessage());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 下发集控修改状态
     *
     * @param
     * @return
     */
    @Override
    public JSONObject getIssued(JSONObject jsonObject) {
        JSONObject JS = new JSONObject();
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (StringUtils.isEmpty(jsonObject))
                throw new RuntimeException("参数为空,请检查传参");
            String ids = (String) jsonObject.get("ids");
            String mompljlbid = jdbcutils.getValue(conn, "select mompljlbid  from DGMOMPTMOMGLLJWLGLPLJGQFB where id=?", ids.split(",")[0]);
            JS = getResult(ids, mompljlbid);
            if ((Integer) JS.get("status") == 200) {
                Integer res = jdbcutils.update(conn, "update DGMOMPTMOMGLLJWLGLPLJGQFB set momby4='1' where id in(" + StringUtils.conversionDataForIn(ids) + ")");

                if (StringUtils.isNotEmpty(mompljlbid)) {
                    BigDecimal count = jdbcutils.getValue(conn, "select count(*) from DGMOMPTMOMGLLJWLGLPLJGQFB where mompljlbid=? and (momby4 is null or momby4=0)", mompljlbid);
                    if (count == null || count.compareTo(new BigDecimal("0")) == 0) {
                        Integer result = jdbcutils.update(conn, updateIssuedStatusSql, mompljlbid);
                        if (result == 0)
                            throw new RuntimeException("下发集控数据更新失败!");
                    }
                }

                if (res == 0)
                    throw new RuntimeException("更新切法表数据失败!");
            }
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
     * 集控撤回
     *
     * @param
     * @return
     */
    @Override
    public JSONObject withdrawJK(JSONObject jsonObject) {
        JSONObject JS = new JSONObject();
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (StringUtils.isEmpty(jsonObject))
                throw new RuntimeException("参数为空,请检查传参");
            long timestamp = new java.util.Date().getTime() / 1000L;
            List<String> list = (ArrayList) jsonObject.get("taskids");
            String lidtStr = list.stream().collect(Collectors.joining(","));
            jdbcutils.update(conn, "update DGMOMPTMOMGLLJWLGLPLJGQFB set momby6='1' where id in(" + StringUtils.conversionDataForIn(lidtStr) + ")");
            //请求集控撤回
            String url = HttpUtil.ESB_ZS + "/" + HttpUtil.PostTaskCancelOrder;
            String str = HttpRequest
                    .post(url)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                    .header("X-ECC-Current-Tenant", "921184")
                    .header("ClientId", HttpUtil.clientId)
                    .header("OperationCode", HttpUtil.PostTaskCancelOrder)
                    .body(jsonObject.toJSONString(), "application/json")
                    .execute().body();
            com.alibaba.fastjson.JSONObject data = JSON.parseObject(str);
            String code = data.getString("code");
            if ("100".equals(code)) {
                JS.put("info", "撤回成功");
                JS.put("status", 200);
            } else {
                JS.put("info", data.get("mesg"));
                JS.put("data", data.get("data"));
                JS.put("status", 500);

                if (data.get("mesg") != null && !"".equals(data.get("mesg"))) {
                    String mesg = data.get("mesg").toString();
                    String mesgstr = mesg.substring(mesg.indexOf("[") + 1, mesg.indexOf("]"));
                    if (StringUtils.isNotEmpty(mesgstr))
                        jdbcutils.update(conn, "update DGMOMPTMOMGLLJWLGLPLJGQFB set momby6='0' where id in(" + StringUtils.conversionDataForIn(mesgstr) + ")");

                }
            }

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
     * 保存备料计划
     *
     * @param saveVo
     * @return
     */
    @Override
    public JSONObject saveMaterialPreparationPlanData(SaveMaterialPreparationVo saveVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "下发数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>保存备料计划开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            java.util.Date d = new java.util.Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();

            Timestamp timestamp = new Timestamp(time);
            String orderIds = "";
            for (MaterialPreparationDetail detail : saveVo.getMaterialPreparationDetails()) {
                orderIds = orderIds + detail.getID() + ",";
                String disOrderSql = "SELECT DISTINCT  " +
                        "  dis.id DISPATCHINGORDERID," +
                        "  dis.BATCHCOMPONENTORDERID did," +
                        " dis.qty PLANQTY ," +
                        " dis.TEAMPLANFINISHQTY  " +
                        "FROM  " +
                        "  DGMOMPTDISPATCHORDER dis   " +
                        "WHERE  " +
                        "  dis.HASDELETED = '0'   " +
                        "  AND ( " +
                        " dis.processname = '切管' or " +
                        " dis.processname = '左倒角' OR dis.processname = '右倒角' " +
                        " OR dis.processname = '左磨光'  OR dis.processname = '右磨光' " +
                        " OR dis.processname = '左内镗' OR dis.processname = '右内镗' )   " +
                        " AND dis.PARTORDERPLANID = ? " +
                        " and dis.PLANSTATUS!=2 ";
                List<MaterialPreparation> planDetails = jdbcutils.getForList(conn, MaterialPreparation.class, disOrderSql, detail.getID());
                if (planDetails == null) {
                    throw new RuntimeException("未查询到派工单数据!");
                }
                for (int i = 0; i < planDetails.size(); i++) {
                    String selectDataSql = "select er.id cid from  DGMOMPTCOMPONENTBATCHORDER bat    " +
                            "  LEFT JOIN DGMOMPTCOMPONENTORDER er  ON bat.COMPONENTORDERID = er.id   " +
                            "  AND bat.HASDELETED = '0' and bat.id=? " +
                            "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id   " +
                            "  AND dis.HASDELETED = '0' and dis.id=?" +
                            " where  er.HASDELETED = '0'" +
                            " and er.PARTORDERPLANID=?";
                    MaterialPreparation materialPreparation = jdbcutils.getInstance(conn, MaterialPreparation.class, selectDataSql, planDetails.get(i).getDID(), planDetails.get(i).getDISPATCHINGORDERID(), detail.getID());
//                    if(materialPreparation==null||StringUtils.isEmpty(materialPreparation.getCID()))
//                        throw new RuntimeException("派工单ID为:"+ planDetails.get(i).getDISPATCHINGORDERID()+"未找到相对于的零件订单数据!");
                    planDetails.get(i).setCID((materialPreparation == null || StringUtils.isEmpty(materialPreparation.getCID())) ? "" : materialPreparation.getCID());
                }
                for (MaterialPreparation planDetail : planDetails) {
                    if (planDetail == null || planDetail.getDISPATCHINGORDERID() == null) {
                        throw new RuntimeException("未找到派工单数据!");
                    }
                    String id = UUID.randomUUID().toString();
                    //新增派工单明细
                    StringBuilder insertPGMXSql = new StringBuilder("INSERT INTO DGMOMPTDISPATCHORDERDETAIL " +
                            "( id, " +
                            "DISPATCHNUMBER, " +
                            "DISPATCHORDERID," +
                            "HASDELETED, " +
                            "TEAMID, " +
                            "MOMCREATEEDIT_CREATEDBY," +
                            "MOMCREATEEDIT_CREATEDON," +
                            "MOMCREATEEDIT_LASTCHANGEDBY," +
                            "MOMCREATEEDIT_LASTCHANGEDON," +
                            "VERSION," +
                            "REPORTQTY ) " +
                            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?) ");
                    Integer result1 = jdbcutils.update(conn, insertPGMXSql.toString(),
                            id,
                            planDetail.getPLANQTY(),
                            planDetail.getDISPATCHINGORDERID(),
                            "0",
                            0,
                            new UserData().getUserData(),
                            new UserData().getUserData(),
                            0);
                    //修改派工单数据
                    Integer result = jdbcutils.update(conn, updateDisSql, planDetail.getPLANQTY(), "2", planDetail.getDISPATCHINGORDERID());
                    if (result == 0) {
                        throw new RuntimeException("修改派工单失败!");
                    }
                    String status = "0";
                    //修改零件订单数据状态

                    StringBuilder updateLJDDSql = new StringBuilder("update  DGMOMPTCOMPONENTORDER " +
                            "set ORDERSTATUS='1' where id=?");
                    Integer result2 = 1;
                    if (StringUtils.isNotEmpty(planDetail.getCID()))
                        result2 = jdbcutils.update(conn, updateLJDDSql.toString(), planDetail.getCID());
                    if (result1 == 0 || result2 == 0) {
                        throw new RuntimeException("修改零件订单订单状态失败！");
                    }
                }

                //新增备料
                StringBuilder insertWGZXSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJJJHGLBLJH " +
                        "( id, " +
                        "MomJobNumber," +
                        "MomPartName," +
                        "MomPartDrawNo, " +
                        "MomMaterialQuality," +
                        "MomSpecifications, " +
                        "MomChamferQty," +
                        "MomWeldTotalQty," +
                        "MomCompeteTime," +
                        "MOMPRODUCTIONORDERID," +
                        "MOMDISCHARGEID," +
                        "MomCompleteQty," +
                        "MOMCREATEEDIT_CREATEDBY," +
                        "MOMCREATEEDIT_CREATEDON," +
                        "MOMCREATEEDIT_LASTCHANGEDBY," +
                        "MOMCREATEEDIT_LASTCHANGEDON," +
                        " momdatastate) " +
                        "VALUES(?,?,?,?,?,?,?,?,TO_TIMESTAMP('" + detail.getMOMCOMPLETETIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?) ");
                if (StringUtils.isEmpty(detail.getjId())) {
                    Integer result = jdbcutils.update(conn, insertWGZXSql.toString(),
                            UUID.randomUUID().toString(),
                            detail.getMOMJOBNUMBER(),
                            detail.getMOMCOMPONENTDRAWINGNANE(),
                            detail.getMOMCOMPONENTDRAWINGNO(),
                            detail.getMATERIALSPECIFICATIONS().split(" ")[1],
                            detail.getMATERIALSPECIFICATIONS().split(" ")[0],
                            detail.getCHAMFERNUMBER(),
                            detail.getWELDTOTALNUMBER(),
                            detail.getID(),
                            detail.getPID(),
                            0,
                            new UserData().getUserData(),
                            new UserData().getUserData(),
                            "0");
                    if (result == 0)
                        throw new RuntimeException("新增备料计划失败!!");
                }
            }
            StringBuilder selectStatusSql = new StringBuilder("SELECT DISTINCT " +
                    " MOMPRODUCTIONORDERID id," +
                    " momby9 MOMPRODUCTIONORDERID" +
                    " FROM" +
                    " DGMOMPTMOMGLLJWLGLPLJLB " +
                    " WHERE" +
                    " momdatastate='0'" +
                    " and ID=? ");
            MaterialPreparation materialPreparations = jdbcutils.getInstance(conn, MaterialPreparation.class, selectStatusSql.toString(), saveVo.getMaterialPreparationDetails().get(0).getPID());
            orderIds = orderIds.substring(0, orderIds.length() - 1);
            Integer count = 0;
            String status;
            String[] ids = materialPreparations.getID().split(",");
            if (materialPreparations.getMOMPRODUCTIONORDERID() != null) {
                orderIds = materialPreparations.getMOMPRODUCTIONORDERID() + "," + orderIds;
            }
            for (String s : ids) {
                if (orderIds.contains(s))
                    count++;
            }
            if (count > 0 && count == ids.length) {
                status = "2";
            } else if (count > 0 && count < ids.length) {
                status = "1";
            } else
                status = "0";
            StringBuilder updateStatusSql = new StringBuilder("update  DGMOMPTMOMGLLJWLGLPLJLB " +
                    "set momby10='" + status + "',momby9='" + orderIds + "',MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + saveVo.getMaterialPreparationDetails().get(0).getPID() + "'");
            Integer result3 = jdbcutils.update(conn, updateStatusSql.toString(), new UserData().getUserData());
            if (result3 == 0) {
                throw new RuntimeException("修改排料记录表下发状态失败！");
            }
            StringBuilder queryQfDataSql = new StringBuilder("select LISTAGG ( ID, ',' ) WITHIN GROUP ( ORDER BY ID ) as ids from DGMOMPTMOMGLLJWLGLPLJGQFB where mompljlbid=? and momdatastate='0'");
            String pfids = jdbcutils.getValue(conn, queryQfDataSql.toString(), saveVo.getMaterialPreparationDetails().get(0).getPID());
            JSONObject pfJson = new JSONObject();
            pfJson.put("ids", pfids);
//            getIssued(pfJson);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>保存备料计划结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 下发集控调光明接口
     *
     * @param ids
     * @param pid
     * @return
     */
    public com.alibaba.fastjson.JSONObject getResult(String ids, String pid) throws RuntimeException {
        com.alibaba.fastjson.JSONObject JS = new com.alibaba.fastjson.JSONObject();
//        String appKey = "controlApi";
//        String appSecret = "0571c586df89b45571c2a9e";
        long timestamp = new java.util.Date().getTime() / 1000L;
//        String accessToken = Sm3Tools.Sm3EncryptText(appKey + "mom" + appSecret + String.valueOf(timestamp));
        Map<String, String> map = new HashMap<>();
        map.put("id", pid);
        map.put("qfids", ids);
        map.put("username", new UserData().getUserData());
        String url = "http://36e79824.r1.cpolar.top/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/momToJKPostProductionPlanBLX103";
        //esb
        //String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.getProductOrder?line_id=" + LineId;
        String str = HttpRequest
                .post(url)
                //.header("X-App-Key", appKey)
                //.header("X-Account", "mom")
                //.header("X-Access-Token", accessToken)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .body(JSON.toJSONString(map), "application/json")
                .execute().body();
        com.alibaba.fastjson.JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("200".equals(code)) {
            JS.put("info", data.get("mesg"));
            JS.put("status", 200);
        } else {
            JS.put("info", data.get("mesg"));
            JS.put("data", data.get("data"));
            JS.put("status", 500);
        }
        return JS;
    }

    // public static final String getPLJLBIdSql="select MomDischargeId pid from DGMOMPTDGMOMGLLJJJHGLBLJH where id=?";
    public static final String updateIssuedStatusSql = "update DGMOMPTDGMOMGLLJJJHGLBLJH set MomIssuedStatus='1' where MomDischargeId=?";
    public static final String updateDisSql = "update DGMOMPTDISPATCHORDER set TEAMPLANFINISHQTY=TEAMPLANFINISHQTY+?,PLANSTATUS=? where id=?";
    public static final String selectQFCount = "select  MAX(REGEXP_COUNT (MOMPIPESECTION,',')) from  DGMOMPTMOMGLLJWLGLPLJGQFB where MOMPLJLBID=? and MOMDATASTATE='0'";
    public static final String selectYTData = "select MomPurpose from DGMOMPTMOMGLLJWLGLPLJGQFB where MOMPLJLBID=? and MOMDATASTATE='0' ";

    public static String selectQFData(String sql, SortMeterHeader sortMeterHeader) {
        if (sortMeterHeader != null) {
            String sort = "";
            if (sortMeterHeader != null && StringUtils.isNotEmpty(sortMeterHeader.getSort()))
                if (sortMeterHeader.getSort().equals("0"))
                    sort = " DESC ";
                else
                    sort = " ASC ";
            if (StringUtils.isNotEmpty(sortMeterHeader.getMomPurpose())) {
                sql += " case ";
                String[] purpose = sortMeterHeader.getMomPurpose().split(",");

                for (int i = 1; i <= purpose.length; i++) {
                    sql += " WHEN INSTR(MomPurpose,'" + purpose[i - 1] + "') > 0 THEN " + i;
                }
                sql += " else 999 end  " + sort + ",";
            }

            sql += " to_number( nvl( momby3, 0 ) ) " + sort + "," +
                    "to_number( MOMNUMBER ) " + sort;

        }
        return sql;
    }

    public static final String selectQFData = "select " +
            " fb.id," +
            " fb.MOMLENGTH materiallength," +
            " regexp_replace(lb.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMJOBNUMBER, " +
            " regexp_replace(lb.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMPARTNO, " +
            " fb.MOMCOMPONENTDRAWINGNO                                               MOMCOMPNO, " +
            " fb.momby3," +
            " to_number(nvl(fb.momby2,0)) comqty," +
            " nvl(fb.momby4,0) status," +
            " fb.momby5 userdata," +
            " nvl(fb.momby6,0) jkstatus," +
            " fb.MOMPIPESECTION, " +
            " fb.MomPurpose," +
            " CONCAT(CONCAT(fb.MOMSPECIFICATIONS, '/'), fb.MOMMATERIALQUALITY) AS    MOMSPECIFICATIONS, " +
            " to_number(fb.MOMNUMBER) MOMNUMBER " +
            "from DGMOMPTMOMGLLJWLGLPLJGQFB fb " +
            " left join DGMOMPTMOMGLLJWLGLPLJLB lb on lb.MOMDATASTATE = '0' and lb.id = fb.MOMPLJLBID " +
            "where fb.MOMPLJLBID = ? " +
            " and fb.MOMDATASTATE = '0'" +
            " order by ";
    public static final String getQFSXH = "select id,momby3 from DGMOMPTMOMGLLJWLGLPLJGQFB where id=?";
    public static final String updateQFSXH = "update DGMOMPTMOMGLLJWLGLPLJGQFB set momby3=?  where id=?";
    public static final String getDJDataSql = "SELECT " +
            " sum( LEFTNUMBER ) LEFTCHEMFERSQTY, " +
            " sum( RIGHTNUMBER ) RIGHTCHEMFERSQTY, " +
            " sum( LEFTANDRIGHTNUMBER ) LEFTANDRIGHTCHEMFERSQTY " +
            "FROM " +
            " ( " +
            " SELECT " +
            " CASE " +
            "  " +
            " WHEN " +
            " MOMLEFTCHAMFER IS NOT NULL  " +
            " AND MOMRIGHTCHAMFER IS NULL THEN " +
            " MOMNUMBER ELSE 0  " +
            " END AS LEFTNUMBER, " +
            " CASE " +
            "  " +
            " WHEN MOMLEFTCHAMFER IS NULL  " +
            " AND MOMRIGHTCHAMFER IS NOT NULL THEN " +
            " MOMNUMBER ELSE 0  " +
            " END AS RIGHTNUMBER, " +
            " CASE " +
            "  " +
            " WHEN MOMLEFTCHAMFER IS NOT NULL  " +
            " AND MOMRIGHTCHAMFER IS NOT NULL THEN " +
            "  MOMNUMBER ELSE 0  " +
            "  END AS LEFTANDRIGHTNUMBER  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB  " +
            " WHERE " +
            " MOMPLJLBID = ?  " +
            " AND MOMDATASTATE = 0  " +
            " ) ";
}
