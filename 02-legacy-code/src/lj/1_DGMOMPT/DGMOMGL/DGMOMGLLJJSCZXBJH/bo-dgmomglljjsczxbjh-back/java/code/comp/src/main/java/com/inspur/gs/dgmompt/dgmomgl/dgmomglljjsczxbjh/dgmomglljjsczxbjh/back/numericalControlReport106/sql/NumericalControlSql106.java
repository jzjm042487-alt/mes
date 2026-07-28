package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity.dto.NumericalControlDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
public class NumericalControlSql106 {
    public static String queryFirstPageData(String sql, NumericalControlDto dto){
        if(ObjectUtil.isNotEmpty(dto))
            if(StringUtils.isNotEmpty(dto.getJobNumber()))
                sql += " and ER.JOBNUMBER = '"+dto.getJobNumber()+"'";
        if(StringUtils.isNotEmpty(dto.getPartsDrawingNumber()))
            sql += " and PL.PARTSDRAWINGNUMBER = '"+dto.getPartsDrawingNumber()+"'";
        if(StringUtils.isNotEmpty(dto.getMaterial()))
            sql += " and PL.YCLCZ = '"+dto.getMaterial()+"'";
        if(StringUtils.isNotEmpty(dto.getTypesettingNo()))
            sql += " and PL.PBTH = '"+dto.getTypesettingNo()+"'";
        if(ObjectUtil.isNotEmpty(dto.getStatus())) {
            if(dto.getStatus().equals("0"))
                sql += " and PL.MOMBY2 ='1' ";
            else
                sql += " and PL.MOMBY2 = '2'";
        }
        if(StringUtils.isNotEmpty(dto.getDischargeId()))
            sql += " and PLJL = '"+dto.getDischargeId()+"'";
        return sql;
    }
    public static final String getFirstPageDataSql = "SELECT DISTINCT " +
            " PLJL DISCHARGEID, " +
            " ER.JOBNUMBER, " +
            " ER.PARTSDRAWINGNUMBER, " +
            " PL.YCLCZ MATERIAL, " +
            " PL.PBTH TYPESETTINGNO, " +
            " to_char(PL.MOMXFTIME,'yyyy-mm-dd') ISSUEDTIME, " +
            " PL.MOMBY3 momSize," +
            " PL.MOMBY4 wallThickness," +
            " to_number(nvl(PL.YCLPLNUMBER,0))  YCLPLNUMBER," +
            " to_number(nvl(PL.MOMBY6,0))  completeQty " +
            "FROM " +
            " DGMOMPTDGFGMLJPLJL PL " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BAT ON BAT.HASDELETED = 0  " +
            " AND BAT.ID = PL.COMPONENTORDERBATCHID " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER ER ON ER.HASDELETED = 0  " +
            " AND ER.ID = BAT.COMPONENTORDERID  " +
            "WHERE " +
            " PL.MOMDATASTATE = 0  " ;
    public static final String getSecondPageDataSql = "SELECT DISTINCT " +
            " pl.id," +
            " bat.id bid, " +
            " ER.JOBNUMBER, " +
            " ER.PARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNAME," +
            " bat.SEQNUMBER componentSequenceNumber, " +
            " PL.YCLCZ MATERIAL," +
            " PL.MOMBY5 SPECIFICATION," +
            " pl.BCQTY " +
            "FROM " +
            " DGMOMPTDGFGMLJPLJL PL " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BAT ON BAT.HASDELETED = 0  " +
            " AND BAT.ID = PL.COMPONENTORDERBATCHID " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER ER ON ER.HASDELETED = 0  " +
            " AND ER.ID = BAT.COMPONENTORDERID  " +
            "WHERE " +
            " PL.MOMDATASTATE = 0  " +
            " AND pl.BCQTY>0" ;
    public static final String compQtySql="select to_number(nvl(momby6,0)) from DGMOMPTDGFGMLJPLJL where id=?";
    public static final String updatePLJLSql = "UPDATE DGMOMPTDGFGMLJPLJL SET MOMBY2 = ?,momby6=? WHERE ID = ?";
    public static final String updateBGMainSql = "INSERT INTO  DGMOMPTDGMOMGLSCZXBZBG(" +
            "ID," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMPARTORDER" +
            ")  VALUES (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?) ";
    public static final String queryDispatchOrderSql = "select id, from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and hasdeleted=0";
}
