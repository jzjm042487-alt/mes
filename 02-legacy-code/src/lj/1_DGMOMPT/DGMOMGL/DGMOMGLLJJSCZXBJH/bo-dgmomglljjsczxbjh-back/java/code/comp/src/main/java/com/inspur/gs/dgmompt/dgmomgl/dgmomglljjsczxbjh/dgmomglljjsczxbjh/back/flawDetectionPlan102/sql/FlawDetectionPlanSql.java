package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.sql;


import cn.hutool.core.collection.CollectionUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.dto.FlawDetectionPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.stream.Collectors;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/13$
 * @see
 */
@Slf4j
public class FlawDetectionPlanSql {


    public static String queryJobNumberAndPartDrawNo(FlawDetectionPlanDto dto) {
        StringBuilder sql = new StringBuilder("SELECT DISTINCT" +
                "  a.MOMJOBNUMBER AS jobNumber," +
                "  b.PARTDRAWINGNUMBER AS partDrawNo" +
                " FROM" +
                "  DGMOMPTDGMOMGLFGMXNXBK a" +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = a.MOMSPELLINGID" +
                "  AND pfb.MOMDATASTATE = '0'" +
                "  LEFT JOIN DGMOMPTDGMOMGLLXHFMXB c ON a.id = c.ZZPIDXN" +
                "  AND c.MOMDATASTATE = '0'" +
                "  LEFT JOIN DGMOMPTWELDQCTASK b ON c.id = b.WELDDETAILID" +
                " WHERE" +
                "  a.MOMDATASTATE = '0' ");
        if (StringUtil.isNotEmpty(dto.getJobNumber())) {
            sql.append(" AND a.MOMJOBNUMBER in '" + dto.getJobNumber() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getPartDrawNo())) {
            sql.append(" AND b.PARTDRAWINGNUMBER = '" + dto.getPartDrawNo() + "'");
        }
        log.info("查询探伤计划sql:{}", sql);
        return sql.toString();
    }

    public static String queryJobNumberAndPartDrawNoSCGL(FlawDetectionPlanDto dto) {
        StringBuilder sql = new StringBuilder("SELECT " +
                "  MOMJOBNUMBER jobNumber, " +
                "  MOMPARTSDRAWINGNUMBER partDrawNo " +
                "FROM " +
                "  DGMOMPTDGMOMGLCLFSCGL " +
                "WHERE " +
                "MOMORDERSTATUS !='1' " +
                "AND HASDELETED='0'");
        if (StringUtil.isNotEmpty(dto.getJobNumber())) {
            sql.append(" AND MOMJOBNUMBER in '" + dto.getJobNumber() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getPartDrawNo())) {
            sql.append(" AND MOMPARTSDRAWINGNUMBER like '%" + dto.getPartDrawNo() + "%'");
        }
        sql.append(" AND MOMWORKSHOPLD in (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
        log.info("查询委托下发工号、部件号sql:{}", sql);
        return sql.toString();
    }

    public static String queryMainData(FlawDetectionPlanDto dto) {
        StringBuilder sql = new StringBuilder("SELECT DISTINCT" +
                "  a.MOMJOBNUMBER AS jobNumber," +
                "  b.PARTDRAWINGNUMBER AS partDrawNo," +
                "  a.MOMPARTDRAWINGNUMBER AS compDrawNo, " +
                "  pfb.MOMNONUMBER AS momNoNumber," +
                "  pfb.MOMROOTNUMBER AS momRootNumber," +
                "  a.MOMEXTENSIONFORM AS splicingForm " +
                " FROM" +
                "  DGMOMPTDGMOMGLFGMXNXBK a" +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = a.MOMSPELLINGID" +
                "    AND pfb.MOMDATASTATE = '0'" +
                "  LEFT JOIN DGMOMPTDGMOMGLLXHFMXB c ON a.id = c.ZZPIDXN" +
                "    AND c.MOMDATASTATE = '0'" +
                "  LEFT JOIN DGMOMPTWELDQCTASK b ON c.id = b.WELDDETAILID" +
                " WHERE" +
                "  a.MOMDATASTATE = '0'");
        if (StringUtil.isNotEmpty(dto.getJobNumber())) {
            sql.append(" AND a.MOMJOBNUMBER = '" + dto.getJobNumber() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getPartDrawNo())) {
            sql.append(" AND b.PARTDRAWINGNUMBER = '" + dto.getPartDrawNo() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getCompDrawNo())) {
            sql.append(" AND a.MOMPARTDRAWINGNUMBER = '" + dto.getCompDrawNo() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getMomNoNumber())) {
            sql.append(" AND pfb.MOMNONUMBER = '" + dto.getMomNoNumber() + "'");
        }
        sql.append(" ORDER BY " +
                "  compDrawNo,momNoNumber ");
        log.info("查询探伤计划主sql:{}", sql);
        return sql.toString();

    }

    public static String queryDetailData(FlawDetectionPlanDto dto,String status) {
        StringBuilder sql = new StringBuilder("SELECT DISTINCT" +
                "  b.id," +
                "  a.id xid," +
                "  a.MOMJOBNUMBER AS jobNumber," +
                "  b.PARTDRAWINGNUMBER AS partDrawNo," +
                "  b.PARTDRAWINGNAME AS partName," +
                "  a.MOMPARTDRAWINGNUMBER AS compDrawNo, " +
                "  pfb.MOMNONUMBER AS momNoNumber," +
                "  pfb.MOMROOTNUMBER AS momRootNumber," +
                "  a.MOMEXTENSIONFORM AS splicingForm, " +
                "  a.SXH AS assemblyBatchNo," +
                "  b.WELDCODE AS weldCode," +
                "  b.BASEMETAL AS baseMetal," +
                "  NVL(b.BASEMETALDIAMETER, '') || '×' || NVL(b.BASEMETALTHICKNESS, '') AS baseMetalSpec," +
                "  b.SONMETAL AS sonMetal," +
                "  NVL(b.SONMETALDIAMETER, '') || '×' || NVL(b.SONMETALTHICKNESS, '') AS sonMetalSpec," +
                "  b.FLAWTYPE AS flawType," +
                "  b.FLAWNODE AS flawNode," +
                "  b.QCSTANDARDNAME AS qcStandardName," +
                "  b.QUALIFIED AS qualified," +
                "  nvl(b.DELEGATEPLAN,'0') AS DELEGATEPLAN," +
                "  nvl(b.DELEGATEISSUE,'0') AS DELEGATEISSUE," +
                "  TO_NUMBER(c.HKWZXHXN) AS weldSequenceNumber," +
                "  b.cxmc,b.groove,b.samplingProportion,b.WELDPDFFILEID " +
                " FROM" +
                "  DGMOMPTDGMOMGLFGMXNXBK a" +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = a.MOMSPELLINGID" +
                "    AND pfb.MOMDATASTATE = '0'" +
                "  LEFT JOIN DGMOMPTDGMOMGLLXHFMXB c ON a.id = c.ZZPIDXN" +
                "    AND c.MOMDATASTATE = '0'" +
                "  LEFT JOIN DGMOMPTWELDQCTASK b ON c.id = b.WELDDETAILID" +
                " WHERE" +
                "  a.MOMDATASTATE = '0'");
        if (StringUtil.isNotEmpty(dto.getJobNumber())) {
            sql.append(" AND a.MOMJOBNUMBER = '" + dto.getJobNumber() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getPartDrawNo())) {
            sql.append(" AND b.PARTDRAWINGNUMBER = '" + dto.getPartDrawNo() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getCompDrawNo())) {
            sql.append(" AND a.MOMPARTDRAWINGNUMBER = '" + dto.getCompDrawNo() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getMomNoNumber())) {
            sql.append(" AND pfb.MOMNONUMBER = '" + dto.getMomNoNumber() + "'");
        }
        if (StringUtil.isNotEmpty(dto.getMomRootNumber()))
            sql.append(" AND pfb.MOMROOTNUMBER = '" + dto.getMomRootNumber() + "'");
        if (StringUtil.isNotEmpty(dto.getSplicingForm()))
            sql.append(" AND a.MOMEXTENSIONFORM = '" + dto.getSplicingForm() + "'");
        if(StringUtil.isNotEmpty(dto.getAssemblyBatchNo()))
            sql.append(" AND b.SXH = '" + dto.getAssemblyBatchNo() + "'");
        if(StringUtil.isNotEmpty(dto.getBaseMetal()))
            sql.append(" AND b.BASEMETAL = '" + dto.getBaseMetal() + "'");
        if(StringUtil.isNotEmpty(dto.getSonMetal()))
            sql.append(" AND b.SONMETAL = '" + dto.getSonMetal() + "'");
        if(StringUtil.isNotEmpty(dto.getBaseMetalSpec()))
            sql.append(" AND NVL(b.BASEMETALDIAMETER, '') || '×' || NVL(b.BASEMETALTHICKNESS, '') = '" + dto.getBaseMetalSpec() + "'");
        if(StringUtil.isNotEmpty(dto.getSonMetalSpec()))
            sql.append(" AND NVL(b.SONMETALDIAMETER, '') || '×' || NVL(b.SONMETALTHICKNESS, '') = '" + dto.getSonMetalSpec() + "'");
        if(CollectionUtil.isNotEmpty(dto.getWeldSequenceNumbers())) {
            String weldSeqNos = dto.getWeldSequenceNumbers().stream()
                    .map(Object::toString)
                    .collect(Collectors.joining(","));
            sql.append(" AND TO_NUMBER(c.HKWZXHXN) IN (").append(weldSeqNos).append(")");
        }
        if (StringUtil.isNotEmpty(status)) {
            sql.append(" AND (delegateIssue='0' or delegateIssue is null) ");
        }
        sql.append(" ORDER BY " +
                " to_number(assemblyBatchNo),weldSequenceNumber ");
        if (dto.getPageSize() != null && dto.getCurrentPage() != null){
            return PublicDataSql.pageDataSql(sql.toString(), dto.getPageSize(), dto.getCurrentPage());
        }
        return sql.toString();
    }


    public static final String updateDetailData = "UPDATE DGMOMPTWELDQCTASK SET DELEGATEPLAN='1',flawType = ? , qcStandardName=? ,cxmc =?  WHERE ID = ?";
    public static final String queryWeldDetailSql = " SELECT * FROM (" +
            "  SELECT t.*," +
            "         ROW_NUMBER() OVER (ORDER BY TO_NUMBER(t.HKWZXHXN) DESC) rn" +
            "  FROM DGMOMPTDGMOMGLLXHFMXB t " +
            "  WHERE t.ZZPIDXN =?  " +
            "    AND t.MOMDATASTATE = '0' " +
            ") t WHERE rn = 1";
    public static final String insertHFMXDataSql = "INSERT INTO DGMOMPTDGMOMGLLXHFMXB (ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMDATASTATE, MOMLSABANDON, MOMWELDCODE, PARENTID, WORKSHOPID, MOMISOCCUPY, QCSYNCWELD, GZZPID, HKWZXH, ZZPID, MOMSPELLINGID, MOMISOCCUPYXN, GZZPIDXN, HKWZXHXN, ZZPIDXN) \n" +
            "VALUES (?, ?, TO_TIMESTAMP(?, 'SYYYY-MM-DD HH24:MI:SS:FF6'), '0', '0', ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?)";
    public static final String queryWeldCodeSql = "select count(*) FROM DGMOMPTWELDQCTASK WHERE WELDID = ? and WELDCODE=?";
    public static final String insertQcTaskSql = "INSERT INTO DGMOMPTWELDQCTASK " +
            "(ID, BASEMETAL, BASEMETALDIAMETER, BASEMETALTHICKNESS, SONMETAL, SONMETALDIAMETER, SONMETALTHICKNESS, WELDCODE, WELDDETAILID, ACTUALFLAWTYPE, CURRENTWORKER, DECLARANTER, DECLARANTTIME, DISPATCHTIME, DISPATCHWORKER, FLAWNODE, FLAWPROCESSID, FLAWPROCESSNAME, FLAWTYPE, GROOVE, JOBNUMBER, " +
            "MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMWORKSHOPID, PARTDRAWINGNUMBER, QCFORMTEMPLATEID, QCFORMTEMPLATENAME, QCSTANDARDID, QCSTANDARDNAME, QUALIFIED, REPORTTIME, SAMPLINGPROPORTION, TASKSTATUS, VERSION, WELDCODES, WELDID, WELDINGMETHOD, WELDPROCESSID, WELDPROCESSNAME," +
            " WELDTOTALNUM, WELDTYPEID, WELDTYPENAME, SLICEBITSTATUS, WELDLENGTH, WELDSLICEBITCOUNT, DISPATCHORDERID, PDRAWINGNAME, PDRAWINGNUMBER, QCTASKTYPE, SDRAWINGLNUMBER, SDRAWINGNAME, QCPOINTTYPENAME, PARTDRAWINGNAME, PROJECTNAME, PARTORDERID, FLAWPROCESSCODE, DECLARANTERID, DISPATCHWORKERID," +
            " ZZPID, GENERATEQCREPORT, WELDQCREPORTID, BEVELFORM, FINISHSLICEBITSLEN, FINISHSLICEBITSNUM, GUIDINGID, SLICEBITSNUM, SURFACECONDITION, UNQUALIFIEDLEN, UNQUALIFIEDNUM, REPAIRSTATUS, SCADAREPORT, SCADAREPORTDATE, ASSEMBLYBATCHNO, TYPEINDATE, PACKAGENOID, MOMISFILE, PACKAGENO, SPECIALQCSTATUS, QDTDEFAULTID, ACTUALSTANDARDID, ACTUALSTANDARDNAME, " +
            "REMARK, WELDPLANID104, DELEGATEISSUE, DELEGATEPLAN, GROOVEPICID, WELDPICID, WELDPDFFILEID, TASKSTATUSXN, ASSEMBLYBNNUM) " +
            "SELECT ?, ?, ?, ?, ?, ?, ?, ?, ?, ACTUALFLAWTYPE, CURRENTWORKER, DECLARANTER, DECLARANTTIME, DISPATCHTIME, DISPATCHWORKER, FLAWNODE, FLAWPROCESSID, FLAWPROCESSNAME, FLAWTYPE, GROOVE, JOBNUMBER, ?, TO_TIMESTAMP(?, 'SYYYY-MM-DD HH24:MI:SS:FF6'), MOMWORKSHOPID, PARTDRAWINGNUMBER, QCFORMTEMPLATEID, QCFORMTEMPLATENAME, QCSTANDARDID, QCSTANDARDNAME," +
            " QUALIFIED, REPORTTIME, SAMPLINGPROPORTION, TASKSTATUS, VERSION, WELDCODES, WELDID, WELDINGMETHOD, WELDPROCESSID, WELDPROCESSNAME, WELDTOTALNUM, WELDTYPEID, WELDTYPENAME, SLICEBITSTATUS, WELDLENGTH, WELDSLICEBITCOUNT, DISPATCHORDERID, PDRAWINGNAME, PDRAWINGNUMBER, QCTASKTYPE, SDRAWINGLNUMBER, SDRAWINGNAME, QCPOINTTYPENAME, PARTDRAWINGNAME, " +
            "PROJECTNAME, PARTORDERID, FLAWPROCESSCODE, DECLARANTERID, DISPATCHWORKERID, ZZPID, GENERATEQCREPORT, WELDQCREPORTID, BEVELFORM, FINISHSLICEBITSLEN, FINISHSLICEBITSNUM, GUIDINGID, SLICEBITSNUM, SURFACECONDITION, UNQUALIFIEDLEN, UNQUALIFIEDNUM, REPAIRSTATUS, SCADAREPORT, SCADAREPORTDATE, ASSEMBLYBATCHNO, TYPEINDATE, PACKAGENOID, MOMISFILE," +
            " PACKAGENO, SPECIALQCSTATUS, QDTDEFAULTID, ACTUALSTANDARDID, ACTUALSTANDARDNAME, REMARK, WELDPLANID104, DELEGATEISSUE, DELEGATEPLAN, GROOVEPICID, WELDPICID, WELDPDFFILEID, TASKSTATUSXN, ASSEMBLYBNNUM FROM DGMOMPTWELDQCTASK WHERE WELDDETAILID = ?";
    public static final String insertWithdrawalMainSql = "INSERT INTO DGMOMPTDGMOMGLLJWTXFSP (" +
            "ID, " +
            "MOMJOBNUMBER, " +
            "MOMPARTDRAWNO, " +
            "MOMTYPE, " +
            "MOMWITHDRAWALREASON, " +
            "MOMWITHDRAWALPERSON, " +
            "MOMWITHDRAWALTIME, " +
            "MOMCREATEEDIT_CREATEDBY, " +
            "MOMCREATEEDIT_CREATEDON, " +
            "MOMDATASTATE" +
            ") VALUES (?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?, 'SYYYY-MM-DD HH24:MI:SS:FF6'),? , TO_TIMESTAMP(?, 'SYYYY-MM-DD HH24:MI:SS:FF6'), '0')";

    public static final String insertWithdrawalDetailSql = "INSERT INTO DGMOMPTDGMOMGLLJWTXFSPMX (" +
            "ID, " +
            "PARENTID, " +
            "MOMTASKID, " +
            "BASEMETAL, " +
            "BASEMETALDIAMETER, " +
            "BASEMETALTHICKNESS, " +
            "SONMETAL, " +
            "SONMETALDIAMETER, " +
            "SONMETALTHICKNESS, " +
            "MOMDATASTATE" +
            ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, '0')";

    public static final String updateDelegateIssueSql = "UPDATE DGMOMPTWELDQCTASK SET delegateIssue='1' where id in({ids}) ";

    public static String updateDelegateIssueSql(String ids) {
        return "UPDATE DGMOMPTWELDQCTASK SET delegateIssue='1',ENTRUSTID=? WHERE ID IN ("
                + StringUtils.conversionDataForIn(ids) + ")";
    }

}
