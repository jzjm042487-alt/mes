package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.sql;


import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.StandardSystem;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.dto.StandardSystemDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class StandardSystemServiceSql {
    public static String getDataSql(StandardSystemDto dto) {
        StringBuilder sb = new StringBuilder(queryDataSql);
        if (StringUtils.isNotEmpty(dto.getBztx())) {
            sb.append(" and bztx like '%").append(dto.getBztx()).append("%'");
        }
        if (StringUtils.isNotEmpty(dto.getFcmc())) {
            sb.append(" and fcmc like '%").append(dto.getFcmc()).append("%'");
        }
        return sb.toString();
    }
    public static String existsData(StandardSystem standardSystem) {
        StringBuilder sb = new StringBuilder(existsDataSql);
        if (StringUtils.isNotEmpty(standardSystem.getId())) {
            sb.append(" and id != '").append(standardSystem.getId()).append("'");
        }
        if (StringUtils.isNotEmpty(standardSystem.getBztx())) {
            sb.append(" and bztx = '").append(standardSystem.getBztx()).append("'");
        }
        if (StringUtils.isNotEmpty(standardSystem.getFcmc())) {
            sb.append(" and fcmc = '").append(standardSystem.getFcmc()).append("'");
        }
        return sb.toString();
    }
    public static String getDetailDataSql(StandardSystemDto dto) {
        StringBuilder sb = new StringBuilder(querydetailByBztxAndFcmcAndXmdh);
        if (StringUtils.isNotEmpty(dto.getBztx())) {
            sb.append(" and zb.bztx like '%").append(dto.getBztx()).append("%'");
        }
        if (StringUtils.isNotEmpty(dto.getFcmc())) {
            sb.append(" and zb.fcmc like '%").append(dto.getFcmc()).append("%'");
        }
        if (ObjectUtil.isNotEmpty(dto.getXmdhs()))
            sb.append(" and mx.xmdh in (").append(StringUtils.conversionDataForIn(dto.getXmdhs())).append(")");
        return sb.toString();
    }
    public static final String queryDataSql = "select * from DGMOMPTDGMOMGLLJCJBZTXB where momdatastate='0' ";
    public static final String queryDetailDataSql = "select * from DGMOMPTDGMOMGLRYHGZZB where momdatastate='0' and parentid=? ";
    public static final String updateDataSql = "update DGMOMPTDGMOMGLLJCJBZTXB set Bztx=?,Fcmc=? where id=? ";
    public static final String updateDataStatusSql = "update DGMOMPTDGMOMGLLJCJBZTXB set momHasDetails='1' where id=? ";
    public static final String addDataSql = "insert  into DGMOMPTDGMOMGLLJCJBZTXB (id,Bztx,Fcmc,momHasDetails,MOMDATASTATE,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
            " values(?,?,?,'0','0',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'))";
    public static final String addDetailDataSql = "INSERT INTO DGMOMPTDGMOMGLRYHGZZB " +
            "(ID, BZTX, GYH, HGXM, HJFF, MOMDATASTATE, PARENTID, QZRQ, SQRQ, XMDH, YGBH, ZSBH, ZSYXQ,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
            "VALUES (?, ?, ?, ?, ?, '0', ?, ?, ?, ?, ?, ?, ?,?,SYSDATE)";
    public static final String addFJSql="insert into DGMOMPTDGMOMGLRYHGZZFJB (ID,fileName,fileBase64,MomDataState,ParentID) values(?,?,?,'0',?)";
    public static final String deleteDataSql = "update DGMOMPTDGMOMGLLJCJBZTXB set momdatastate='1' where id=? ";
    public static final String deleteDetailDataSql = "update DGMOMPTDGMOMGLRYHGZZB set momdatastate='1' where parentid=? ";
    public static final String deleteFJSql="update DGMOMPTDGMOMGLRYHGZZFJB set momdatastate='1' where parentid in ( select id from DGMOMPTDGMOMGLRYHGZZB where parentid=? and momdatastate='0') ";
    public static final String getCertificateListSql="select * from DGMOMPTDGMOMGLRYHGZZFJB where momdatastate='0' and parentid=? ";
    public static final String existsDataSql="select count(1) from DGMOMPTDGMOMGLLJCJBZTXB where momdatastate='0' ";
    public static final String querydetailByBztxAndFcmcAndXmdh="select mx.*,u.id userId from DGMOMPTDGMOMGLLJCJBZTXB zb " +
            " left join DGMOMPTDGMOMGLRYHGZZB mx on mx.parentid=zb.id " +
            " LEFT JOIN GSPUSER u ON instr(mx.ygbh,u.code)>0 or instr(u.code,mx.ygbh)>0 OR mx.ygbh=u.code" +
            " where " +
            " zb.momdatastate='0' and mx.momdatastate='0' ";
}
