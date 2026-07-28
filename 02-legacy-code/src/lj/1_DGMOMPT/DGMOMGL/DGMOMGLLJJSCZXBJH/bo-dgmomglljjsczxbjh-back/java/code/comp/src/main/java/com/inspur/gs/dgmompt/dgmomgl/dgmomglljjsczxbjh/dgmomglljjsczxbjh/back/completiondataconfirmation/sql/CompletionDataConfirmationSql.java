package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.entity.dto.CompletionDataConfirmationDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/24$
 * @see
 */
@Slf4j
public class CompletionDataConfirmationSql {
    public static String queryMainData(CompletionDataConfirmationDto dto) {
        StringBuilder sql = new StringBuilder(queryMainDataSql);
        if (StringUtils.isNotEmpty(dto.getMomJobNumber()))
            sql.append("  AND MOMJOBNUMBER like '%" + dto.getMomJobNumber() + "%'");
        if (StringUtils.isNotEmpty(dto.getMomPartDrawNo()))
            sql.append("  AND MOMPARTSDRAWINGNUMBER like '%" + dto.getMomPartDrawNo() + "%'");
        if (StringUtils.isNotEmpty(dto.getMomOrderStatus()))
            sql.append("  AND MOMBY1 = '" + dto.getMomOrderStatus() + "'");
        sql.append("  AND MOMWORKSHOPLD in(" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
        log.info("==========================>查询数据sql:{}", sql);
        return sql.toString();
    }

    public static String queryDetailData(CompletionDataConfirmationDto dto) {
        StringBuilder sql = new StringBuilder(queryDetailDataSql);
        if (StringUtils.isNotEmpty(dto.getMomJobNumber()))
            sql.append("  AND a.MOMJOBNUMBER = '" + dto.getMomJobNumber() + "'");
        if (StringUtils.isNotEmpty(dto.getMomPartDrawNo()))
            sql.append("  AND a.MOMCOMPONENTDRAWING = '" + dto.getMomPartDrawNo() + "'");
        sql.append("  AND xx.MOMAFFILIATEDFACTORY in(" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
        sql.append(" ORDER BY a.MOMDOCUMENTTIME DESC ");
        log.info("==========================>查询数据sql:{}", sql);
        return sql.toString();
    }

    private static final String queryMainDataSql = "SELECT " +
            "  MOMJOBNUMBER momJobNumber, " +
            "  MOMPARTSDRAWINGNUMBER momPartDrawNo, " +
            "  MOMBY1 momOrderStatus " +
            "FROM " +
            "  DGMOMPTDGMOMGLCLFSCGL " +
            "WHERE " +
            "  HASDELETED = '0' ";

    private static final String queryDetailDataSql = "SELECT " +
            "  qr.ID AS id, " +
            "  b.id AS MOMINOROUTDETAILID, " +
            "  COALESCE(qr.MOMJOBNUMBER, a.MOMJOBNUMBER) AS momJobNumber, " +
            "  COALESCE(qr.MOMPARTDRAWNO, a.MOMCOMPONENTDRAWING) AS momPartDrawNo, " +
            "  COALESCE(qr.MOMCOMPDRAWNO, a.MOMCOMPDRAWNO) AS momCompDrawNo, " +
            "  COALESCE(qr.MOMPROCESSNUMBER, a.momprocessnumber) AS momProcessNumber, " +
            "  COALESCE(qr.MOMWELDEDPARTS, a.MOMWELDEDPARTS) AS momWeldedParts, " +
            "  COALESCE(qr.MOMSTEELSEALNUMBER, a.MOMSTEELSEALNUMBER) AS momSteelSealNumber, " +
            "  COALESCE(qr.MOMAPPLICANT, a.MOMAPPLICANT) AS momApplicant, " +
            "  COALESCE(qr.MOMREVIEWER, a.MOMREVIEWER) AS momReviewer, " +
            "  COALESCE(qr.MOMHANDLEDBY, a.MOMHANDLEDBY) AS momHandledBy, " +
            "  COALESCE(qr.MOMMATERIALNAME, c.MOMMATERIALNAME) AS momMaterialName, " +
            "  COALESCE(qr.MOMMARK, c.MOMMARK) AS momMark, " +
            "  COALESCE(qr.MOMSPECIFICATIONS, C.MOMSPECIFICATIONS) AS momSpecifications, " +
            "  COALESCE(qr.MOMINSPECTIONCODE, b.MOMINSPECTIONCODE) AS momInspectionCode, " +
            "  COALESCE(qr.MOMAPPLYQUANTITY, b.MOMINITIALQTY) AS momApplyQuantity, " +
            "  COALESCE(qr.MOMQUANTITY, b.MOMQUANTITY) AS momQuantity, " +
            "  COALESCE(qr.MOMRETURNQUANTITY, b1.MOMQUANTITY) AS momReturnQuantity, " +
            "  COALESCE(qr.MOMNOTES, a.momnotes) AS momNotes, " +
            "  to_char(COALESCE(qr.MOMDOCUMENTTIME, b.MOMINOROUTBOUNDTIME),'yyyy-mm-dd') AS momDocumentTime, " +
            "  COALESCE(qr.WORKSHOPLD, xx.MOMAFFILIATEDFACTORY) AS workshopId " +
            "FROM " +
            "  DGMOMPTDGMOMGLLJJCKGLSLCRK a " +
            "  LEFT JOIN DGMOMPTLJSLCRKMX b ON a.id = b.PARENTID AND b.MOMDATASTATE = '0' " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH c ON b.MOMMATERIALID = c.id " +
            "  LEFT JOIN DGMOMPTLJSLCRKMX b1 ON b.id = b1.MOMOUTBOUNDID AND b1.MOMDATASTATE = '0' " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX xx ON xx.id = a.MOMWAREHOUSE AND xx.MOMDATASTATE = '0' " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJHCSJQR qr ON qr.MOMINOROUTDETAILID = b.id  " +
            "WHERE " +
            "  a.MOMDOCUMENTSTATUS = '1' " +
            "  AND a.MOMDATASTATE = '0' " +
            "  AND a.MOMDOCUMENTTYPE = '1' " +
            "  AND b.MOMREDRUSH = '0' " +
            "  AND b.MOMDATASTATE = '0'";


    public static final String insertCompletionDataSql = "INSERT INTO DGMOMPTDGMOMGLLJHCSJQR (" +
            "ID, MOMINOROUTDETAILID, MOMJOBNUMBER, MOMPARTDRAWNO, MOMCOMPDRAWNO, MOMPROCESSNUMBER, " +
            "MOMWELDEDPARTS, MOMSTEELSEALNUMBER, MOMAPPLICANT, MOMREVIEWER, MOMHANDLEDBY, " +
            "MOMMATERIALNAME, MOMMARK, MOMSPECIFICATIONS, MOMINSPECTIONCODE, MOMAPPLYQUANTITY, " +
            "MOMQUANTITY, MOMRETURNQUANTITY, MOMNOTES, MOMDOCUMENTTIME, WORKSHOPLD, " +
            "MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMDATASTATE" +
            ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?, 'SYYYY-MM-DD HH24:MI:SS:FF6'), ?, ?, TO_TIMESTAMP(?, 'SYYYY-MM-DD HH24:MI:SS:FF6'), '0')";


    public static final String updateCompletionDataSql = "UPDATE DGMOMPTDGMOMGLLJHCSJQR SET " +
            "MOMWELDEDPARTS = ?, " +
            "MOMSTEELSEALNUMBER = ?, " +
            "MOMMATERIALNAME = ?, " +
            "MOMMARK = ?, " +
            "MOMSPECIFICATIONS = ?, " +
            "MOMINSPECTIONCODE = ?, " +
            "MOMAPPLYQUANTITY = ?, " +
            "MOMQUANTITY = ?, " +
            "MOMRETURNQUANTITY = ?, " +
            "MOMNOTES = ?, " +
            "MOMCREATEEDIT_LASTCHANGEDBY = ?, " +
            "MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?, 'SYYYY-MM-DD HH24:MI:SS:FF6') " +
            "WHERE ID = ?";
    public static final String updatePartOrderStatusSql = "UPDATE DGMOMPTDGMOMGLCLFSCGL SET " +
            "MOMBY1 = ? " +
            "WHERE MOMJOBNUMBER = ? " +
            "AND MOMPARTSDRAWINGNUMBER = ? " +
            "AND HASDELETED = '0'";
}
