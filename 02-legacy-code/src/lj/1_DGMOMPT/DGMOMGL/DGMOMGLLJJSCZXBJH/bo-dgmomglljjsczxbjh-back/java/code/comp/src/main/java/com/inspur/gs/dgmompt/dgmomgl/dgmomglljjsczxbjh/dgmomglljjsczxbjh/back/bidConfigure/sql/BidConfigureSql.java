package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.entity.dto.BidConfigureDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;


/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Slf4j
public class BidConfigureSql {
    public static String deleteData(String sql, String ids) {
        return sql.replace("?", StringUtils.conversionDataForIn(ids));
    }

    public static String queryData(String sql, BidConfigureDto dto, Integer status) {
        if (ObjectUtil.isNotEmpty(dto)) {
            if (ObjectUtil.isNotEmpty(dto.getMomBidNumber()) && status == 0)
                sql += " and MOMBIDNUMBER like '%" + dto.getMomBidNumber() + "%'";
            if (ObjectUtil.isNotEmpty(dto.getMomManufacturer()))
                sql += " and MOMMANUFACTURER like '%" + dto.getMomManufacturer() + "%'";
        }
        return sql;
    }

    public static String queryJSData(String sql, BidConfigureDto dto) {
        if (ObjectUtil.isNotEmpty(dto)) {
            if (ObjectUtil.isNotEmpty(dto.getMomBidNumber()))
                sql += " and RFQCODE = '" + dto.getMomBidNumber() + "'";
            if (ObjectUtil.isNotEmpty(dto.getMomManufacturer()))
                sql += " and suppliername = '" + dto.getMomManufacturer() + "'";
        }
        log.error("==============>sql:{}", sql);
        return sql;
    }

    public static final String insertBSSql = "INSERT INTO DGMOMPTDGMOMGLLJJSCZXBSPZ (ID, MOMBIDNUMBER, MOMBUDGETAMOUNT, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMDATASTATE, MOMFIXEDAMOUNT, MOMLSABANDON, MOMTOTALAMOUNT, VERSION, WORKSHOPLD) VALUES (?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), '0', ?, '0', ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?)";
    public static final String insertBSMXSql = "INSERT INTO DGMOMPTDGMOMGLLJJSCZXBSMX (ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMDATASTATE, MOMISNEWMANUFACTURER, MOMLSABANDON, MOMMANUFACTURER, MOMPROPORTION, PARENTID, WORKSHOPLD,momWinningBidAmount) VALUES (?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), '0', ?, '0', ?, ?, ?, ?,?)";
    public static final String updateBSMXSql = "UPDATE DGMOMPTDGMOMGLLJJSCZXBSMX SET " +
            "MOMCREATEEDIT_LASTCHANGEDBY = ?, " +
            "MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "MOMISNEWMANUFACTURER=?," +
            "MOMMANUFACTURER=?," +
            "MOMPROPORTION=?," +
            "momWinningBidAmount=? " +
            " where id=? ";
    public static final String queryExistsSql = "SELECT count(*) FROM DGMOMPTDGMOMGLLJJSCZXBSPZ WHERE id=? and momdatastate='0'";
    public static final String updateBSSql = "UPDATE DGMOMPTDGMOMGLLJJSCZXBSPZ SET " +
            "MOMCREATEEDIT_LASTCHANGEDBY = ?, " +
            "MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "MOMBUDGETAMOUNT=?," +
            "MOMFIXEDAMOUNT=?," +
            "MOMTOTALAMOUNT=?," +
            "MOMBIDNUMBER=?" +
            " where id=? ";
    public static final String deleteBSMXSqlById = "UPDATE DGMOMPTDGMOMGLLJJSCZXBSMX SET MOMDATASTATE='1' WHERE ID=? and momdatastate='0' ";
    public static final String deleteBSMXSqlByParentId = "UPDATE DGMOMPTDGMOMGLLJJSCZXBSMX SET MOMDATASTATE='1' WHERE PARENTID=? and momdatastate='0' ";
    public static final String deleteBSSqlById = "UPDATE DGMOMPTDGMOMGLLJJSCZXBSPZ SET MOMDATASTATE='1' WHERE ID=?";
    public static final String queryBSMXSql = "SELECT * FROM DGMOMPTDGMOMGLLJJSCZXBSMX WHERE PARENTID=? and momdatastate='0'";
    public static final String queryBSSql = "SELECT * FROM DGMOMPTDGMOMGLLJJSCZXBSPZ WHERE  momdatastate='0' ";
    public static final String queryBSJCSql = "SELECT " +
            " rfqitemid, " +
            " materialname, " +
            " bidquantity, " +
            " conbidprice, " +
            " taxrate, " +
            " bidvalue, " +
            " customfield5, " +
            " customfield1  " +
            "FROM " +
            " DGMOMPTDGMOMGLXMBSJSB  " +
            "WHERE " +
            " 1=1 ";
    public static final String queryJSQtySql = "SELECT " +
            " sum(bidvalue) " +
            "FROM " +
            " DGMOMPTDGMOMGLXMBSJSB  " +
            "WHERE " +
            " 1=1 ";
}
