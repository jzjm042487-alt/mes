package com.yuejun.springboot.lj.SyncWeldingMaterials.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.BaseRuntimeException;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.StringUtil;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.SyncWeldingMaterials.entity.DGMOMPTDGMOMGLLJJJCSJWLMX;
import com.yuejun.springboot.lj.SyncWeldingMaterials.service.SyncWeldingMaterialsService;
import com.yuejun.springboot.lj.entity.TeamPlanData;
import com.yuejun.springboot.mapper.UserData;
import io.swagger.annotations.Api;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/1/24$
 * @see
 */
@Slf4j
@Service
public class SyncWeldingMaterialsServiceImpl implements SyncWeldingMaterialsService {
    JDBCUtils jdbcutils = new JDBCUtils();

    @Override
    public JSONObject getData() {
        com.alibaba.fastjson.JSONObject JS = new JSONObject();
        JS.put("info", "同步数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<DGMOMPTDGMOMGLLJJJCSJWLMX> data = jdbcutils.getForList(conn, DGMOMPTDGMOMGLLJJJCSJWLMX.class, selectSql);
            if (data == null || data.size() == 0)
                throw new RuntimeException("未查询到同步数据!");
            data = data.stream().map(detail -> {
                if(detail.getMOMISSPECIALUSE().equals("Y")){
                    if (StringUtil.isNotEmpty(detail.getMOMJOBNUMBER())) {
                        detail.setMOMJOBNUMBER(detail.getMOMJOBNUMBER().split("\\.")[0]);
                    }
                    if(StringUtil.isNotEmpty(detail.getMOMPARTNO())) {
                        detail.setMOMPARTNO(detail.getMOMPARTNO().split("\\.").length < 2 ? detail.getMOMPARTNO() : detail.getMOMPARTNO().split("\\.")[1]);
                    }
                } else {
                    detail.setMOMJOBNUMBER("");
                    detail.setMOMPARTNO("");
                }
                if(StringUtil.isNotEmpty(detail.getMOMSKUDESCR())) {
                    detail.setMOMSPECIFICATIONS(detail.getMOMSKUDESCR().split("\\\\").length > 2 ? detail.getMOMSKUDESCR().split("\\\\")[2] : null);
                    detail.setMOMMATERIALQUALITY(((detail.getMOMSKUDESCR().split("\\\\").length < 2) || (StringUtil.isEmpty(detail.getMOMSKUDESCR().split("\\\\")))) ? null : detail.getMOMSKUDESCR().split("\\\\")[1]);
                    detail.setMOMSKUDESCR(detail.getMOMSKUDESCR().split("\\\\")[0]);
                }
                if (detail.getMOMSKUDESCR().contains("钢管")) {
                    detail.setMOMTYPE("1");
                }
                if (detail.getMOMSKUDESCR().contains("焊")) {
                    detail.setMOMTYPE("0");
                }
                detail.setMOMDATASTATE("0");
                return detail;
            }).collect(Collectors.toList());
            for (int i = 0; i < data.size(); i++) {
                DGMOMPTDGMOMGLLJJJCSJWLMX id = new DGMOMPTDGMOMGLLJJJCSJWLMX();
                Integer result;
                if (StringUtil.isNotEmpty(data.get(i).getMOMTYPE()) && data.get(i).getMOMTYPE().equals("0")) {
                    StringBuilder sql = new StringBuilder(selectHQtySql);

                    if (StringUtil.isNotEmpty(data.get(i).getMOMISSPECIALUSE())) {
                        sql.append(" and MomIsSpecialUse=" + (data.get(i).getMOMISSPECIALUSE().equals("N") ? '0' : '1') + "");
                        if (data.get(i).getMOMISSPECIALUSE().equals("Y")) {
                            if (StringUtil.isNotEmpty(data.get(i).getMOMJOBNUMBER())) {
                                sql.append(" and MomJobNumber='" + data.get(i).getMOMJOBNUMBER() + "'");
                            }
                            if (StringUtil.isNotEmpty(data.get(i).getMOMPARTNO())) {
                                sql.append(" and MomPartNo='" + data.get(i).getMOMPARTNO() + "'");
                            }
                        }
                    }
                    if (StringUtil.isNotEmpty(data.get(i).getWORKSHOPLD())) {
                        sql.append(" and Workshopld='" + data.get(i).getWORKSHOPLD() + "'");
                    }
                    id = jdbcutils.getInstance(conn, DGMOMPTDGMOMGLLJJJCSJWLMX.class, sql.toString(),
                            data.get(i).getMOMQCNO(),
                            data.get(i).getMOMSKU(),
                            data.get(i).getMOMWELDVALIDITY());
                    DGMOMPTDGMOMGLLJJJCSJWLMX wLId = jdbcutils.getInstance(conn, DGMOMPTDGMOMGLLJJJCSJWLMX.class, selectWLIDSql, data.get(i).getMOMSKU());
                    if (wLId != null && StringUtil.isNotEmpty(wLId.getMOMMATERIALID())) {
                        data.get(i).setMOMMATERIALID(wLId.getMOMMATERIALID());
                    } else {
                        String wlid = UUID.randomUUID().toString();
                        Integer res = jdbcutils.update(conn, insertWLMXSql,
                                wlid,
                                data.get(i).getMOMMATERIALQUALITY(),
                                data.get(i).getMOMSKU(),
                                data.get(i).getMOMSKUDESCR(),
                                data.get(i).getMOMSPECIFICATIONS(),
                                new UserData().getNowTime().toString(),
                                data.get(i).getMOMQCNO(),
                                data.get(i).getMOMLENGTH()
                        );
                        if (res == 0)
                            throw new RuntimeException("保存基础数据失败!");
                        data.get(i).setMOMMATERIALID(wlid);
                    }

                } else if (StringUtil.isNotEmpty(data.get(i).getMOMTYPE()) && data.get(i).getMOMTYPE().equals("1")) {
                    id = jdbcutils.getInstance(conn, DGMOMPTDGMOMGLLJJJCSJWLMX.class, selectGQtySql,
                            data.get(i).getMOMSKU(),
                            data.get(i).getMOMJOBNUMBER(),
                            data.get(i).getMOMPARTNO(),
                            data.get(i).getMOMLENGTH(),
                            data.get(i).getMOMMATERIALQUALITY(),
                            data.get(i).getMOMSPECIFICATIONS());
                }
                if (StringUtil.isNotEmpty(data.get(i).getMOMTYPE())) {
                    if (id != null && StringUtil.isNotEmpty(id.getID())) {
                        result = jdbcutils.update(conn, updateQtySql, data.get(i).getMOMWEIGHT().floatValue(), data.get(i).getMOMBRANCHQTY().floatValue(), new UserData().getUserData(), new UserData().getNowTime().toString(), id.getID());
                        if (result == 0)
                            throw new RuntimeException("同步物料明细失败!");
                    } else {
                        String sql = insertSql;
                        result = jdbcutils.update(conn, sql,
                                UUID.randomUUID().toString(),
                                data.get(i).getMOMBRANCHQTY().floatValue(),
                                data.get(i).getMOMCONSUMERANCH(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                "0",
                                data.get(i).getMOMJOBNUMBER(),
                                data.get(i).getMOMLENGTH().floatValue(),
                                "0",
                                data.get(i).getMOMMANUFACTURER(),
                                data.get(i).getMOMPARTNO(),
                                data.get(i).getMOMQCNO(),
                                data.get(i).getMOMSKU(),
                                data.get(i).getMOMSKUDESCR(),
                                data.get(i).getMOMTHICKNESS(),
                                data.get(i).getMOMTYPE(),
                                data.get(i).getMOMWEIGHT().floatValue(),
                                data.get(i).getMOMWELDVALIDITY(),
                                new UserData().getNowTime().toString(),
                                data.get(i).getWORKSHOPLD(),
                                data.get(i).getMOMMATERIALQUALITY(),
                                data.get(i).getMOMSPECIFICATIONS(),
                                data.get(i).getMOMSHIPTIME(),
                                data.get(i).getMOMMATERIALID(),
                                data.get(i).getMOMORDERNO(),
                                StringUtil.isEmpty(data.get(i).getMOMISSPECIALUSE()) ? "0" : (data.get(i).getMOMISSPECIALUSE().equals("N") ? "0" : "1")
                        );

                    }
                    jdbcutils.update(conn, updateStatus, data.get(i).getID());
                }
//                if (result==0){
//                    throw new RuntimeException("同步失败!");
//                }
                //
            }
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    public static final String selectWLIDSql = "select id MOMMATERIALID from DGMOMPTDGMOMGLLJJCKGLJCSJWH where mommaterialcode=? and momdatastate='0'";
    public static final String updateStatus = "update DGMOMPTDGMOMGLHQYSCZXCCGLMX set MomSyncStatus='1' where id=?";
    public static final String updateQtySql = "update DGMOMPTDGMOMGLLJJJCSJWLMX set MomWeight=MomWeight+?,MomBranchQty=MomBranchQty+?, MOMCREATEEDIT_LASTCHANGEDBY=?, MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=? ";
    public static final String selectHQtySql = "select id from DGMOMPTDGMOMGLLJJJCSJWLMX where MomQcNo=?  and  MomSku=? and momweldvalidity=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') and momdatastate='0'";

    public static final String selectGQtySql = "select id from DGMOMPTDGMOMGLLJJJCSJWLMX where  MomSku=? and MomJobNumber=? and MomPartNo=? and MomLength=? and MomMaterialQuality=? and MomSpecifications=? and momdatastate='0'";

    public static final String insertSql = "INSERT  INTO DGMOMPTDGMOMGLLJJJCSJWLMX (" +
            "ID, MOMBRANCHQTY,  MOMCONSUMERANCH, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, " +
            "MOMCREATEEDIT_LASTCHANGEDON, MOMDATASTATE, MOMJOBNUMBER, MOMLENGTH, MOMLSABANDON, MOMMANUFACTURER, MOMPARTNO, MOMQCNO, MOMSKU," +
            " MOMSKUDESCR, MOMTHICKNESS, MOMTYPE, MOMWEIGHT, MOMWELDVALIDITY, VERSION, WORKSHOPLD, MOMMATERIALQUALITY, MOMSPECIFICATIONS,momshiptime,mommaterialid,MOMORDERNO,momunit,MomIsSpecialUse)" +
            " VALUES (?, ?, ?, ?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,'KG',?)";
    public static final String selectSql = "select * from (SELECT mx.id, " +
            "       mx.JOBNUMBER                                     MOMJOBNUMBER, " +
            "       mx.FIGURENO                                      MOMPARTNO, " +
            "       to_number(nvl(mx.BRANCHQTY, 0))                  MOMBRANCHQTY, " +
            "       mx.CONSUMEBRANCH                                 MOMCONSUMERANCH, " +
            "       to_number(nvl(mx.LENGTH, 0))                     MOMLENGTH, " +
            "       mx.MANUFACTURER                                  MOMMANUFACTURER, " +
            "       mx.QCNO                                          MOMQCNO, " +
            "       mx.SKU                                           MOMSKU, " +
            "       mx.THICKNESS                                     MOMTHICKNESS, " +
            "       to_number(nvl(mx.WEIGHT, 0))                     MOMWEIGHT, " +
            "       to_char(mx.WELDVALIDITY)                         MOMWELDVALIDITY, " +
            "       mx.SKUDESCR                                      MOMSKUDESCR, " +
            "       to_char(mx.shiptime, 'YYYY-MM-DD HH24:MI:SS.FF') momshiptime, " +
            "       mx.orderno                                       momorderno, " +
            "       nvl(mx.DEDICATED,'N') MomIsSpecialUse, " +
            "       gl.id WORKSHOPLD" +
            " FROM DGMOMPTDGMOMGLHQYSCZXCCGLMX mx " +
            " left join DGMOMPTGCJMSYMGCGL gl on gl.MOMDATASTATE='0' " +
            " WHERE (mx.MomSyncStatus IS NULL OR mx.MomSyncStatus = '0') " +
            "  AND mx.CONSUMEBRANCH LIKE '%'||gl.MOMFACTORYSHORTNAME||'%'  " +
            "  AND( mx.SKUDESCR LIKE '%焊%' OR mx.SKUDESCR='钢管') )   ";
    public static final String insertWLMXSql = "INSERT INTO DGMOMPTDGMOMGLLJJCKGLJCSJWH ( ID, MOMDATASTATE, MOMMARK, MOMMATERIALCODE, MOMMATERIALNAME, MOMSPECIFICATIONS, MOMPERIODVALIDITY, MOMQUANTITY, MOMUNIT, MOMINSPECTIONCODE, MOMWEIGTH ) " +
            "VALUES " +
            " ( ?, '0', ?, ?, ?, ?, TO_TIMESTAMP( ?, 'YYYY-MM-DD HH24:MI:SS:FF6' ), NULL, 'KG', ?, ? )";
}
