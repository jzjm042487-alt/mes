package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class AssemblyPlan106Sql {
    public static String getAssemblyDetailData(AssemblyPlanDto dto){

        return  getAssemblyPlanDetailSql
                .replace("#{momPartDrawNo}",dto.getMomPartDrawNo())
                .replace("#{momCompSerialNumber}",dto.getMomCompSerialNumber());
    }
    public static String getAssemblyPlanData(AssemblyPlanDto dto, String reSql, Integer status) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(dto)) {
            if (StringUtils.isNotEmpty(dto.getId())) {
                sql.append(" AND gl.id ='" + dto.getId() + "'");
            }
            if (StringUtils.isNotEmpty(dto.getMomJobNumber())) {
                if (status == 0)
                    sql.append(" AND gl.MOMJOBNUMBER LIKE '%" + dto.getMomJobNumber() + "%'");
                else
                    sql.append(" AND MOMJOBNUMBER LIKE '%" + dto.getMomJobNumber() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomPartDrawNo())) {
                if (status == 0)
                    sql.append(" AND gl.MOMPARTSDRAWINGNUMBER LIKE '%" + dto.getMomPartDrawNo() + "%'");
                else
                    sql.append(" AND momPartDrawNo LIKE '%" + dto.getMomPartDrawNo() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomPartName())) {
                if (status == 0)
                    sql.append(" and gl.MOMPARTSDRAWINGNAME LIKE '%" + dto.getMomPartName() + "%'");
                else
                    sql.append(" and momPartName LIKE '%" + dto.getMomPartName() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomCompDrawNo())) {
                if (status == 0)
                    sql.append(" and er.COMPONENTDRAWINGNUMBER LIKE '%" + dto.getMomCompDrawNo() + "%'");
                else
                    sql.append(" and momCompDrawNo LIKE '%" + dto.getMomCompDrawNo() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomCompName())) {
                if (status == 0)
                    sql.append(" and er.COMPONENTDRAWINGNAME LIKE '%" + dto.getMomCompName() + "%'");
                else
                    sql.append(" and momCompName LIKE '%" + dto.getMomCompName() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getStartTime()) && status == 0)
                sql.append(" and to_timestamp(MOMPROJECTPLAN,'YYYY-MM-DD HH24:MI:SS')>=to_timestamp('" + dto.getStartTime() + "','YYYY-MM-DD HH24:MI:SS')");
            if (StringUtils.isNotEmpty(dto.getEndTime()) && status == 0)
                sql.append(" and  to_timestamp(MOMPROJECTPLAN,'YYYY-MM-DD HH24:MI:SS')<=to_timestamp('" + dto.getEndTime() + "','YYYY-MM-DD HH24:MI:SS')");
        }
        if(StringUtils.isNotEmpty(dto.getId()))
            sql.append(" order by nt.zjlxh ");
        return sql.toString();
    }

    public static String queryWeeklyPlanDetail(AssemblyPlanDto dto, String reSql) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(dto)) {
            if (StringUtils.isNotEmpty(dto.getProcessName()))
                sql.append("and PROCESSNAME LIKE '%" + dto.getProcessName() + "%'");
        }
        sql.append(" order by PROCESSSERIALNUMBER");
        return sql.toString();
    }
    public static final String queryQtySql="SELECT \n" +
            "  -- 备料统计\n" +
            "  SUM(CASE WHEN LJLB106 = '0' THEN QTY END) AS MOMBLQTY,\n" +
            "  CASE\n" +
            "    WHEN SUM(CASE WHEN LJLB106 = '0' THEN QTY END) IS NULL THEN NULL\n" +
            "    WHEN COUNT(CASE WHEN LJLB106 = '0' THEN 1 END) > 0\n" +
            "      AND COUNT(CASE WHEN LJLB106 = '0' AND sfqt = '1' AND MOMBY3 != '装配件' THEN 1 END) = COUNT(CASE WHEN LJLB106 = '0' AND MOMBY3 != '装配件' THEN 1 END) THEN\n" +
            "      '1'\n" +
            "    ELSE\n" +
            "      '0'\n" +
            "  END AS MomBlStatus,\n" +
            "  -- 机加统计\n" +
            "  SUM(CASE WHEN LJLB106 = '1' THEN QTY END) AS momjjqty,\n" +
            "  CASE\n" +
            "    WHEN SUM(CASE WHEN LJLB106 = '1' THEN QTY END) IS NULL THEN NULL\n" +
            "    WHEN COUNT(CASE WHEN LJLB106 = '1' THEN 1 END) > 0\n" +
            "      AND COUNT(CASE WHEN LJLB106 = '1' AND sfqt = '1' THEN 1 END) = COUNT(CASE WHEN LJLB106 = '1' THEN 1 END) THEN\n" +
            "      '1'\n" +
            "    ELSE\n" +
            "      '0'\n" +
            "  END AS momjjstatus\n" +
            "FROM\n" +
            "  DGMOMPTCOMPONENTORDER\n" +
            "WHERE\n" +
            "  COMPONENTORDERPID = ? \n" +
            "  AND LJLB106 IS NOT NULL\n" +
            "GROUP BY\n" +
            "  COMPONENTORDERPID";
    //    public static final String queryQtySql="SELECT DISTINCT " +
//            " SUM( nvl(bl.MOMCOMPLETEDQTY,0) ) MOMQTY  " +
//            "FROM " +
//            " DGMOMPTDGMOMGLLJJSCZXBLB106 bl " +
//            "WHERE " +
//            " bl.MOMDATASTATE = '0'  " +
//            " AND bl.MOMTYPE =?  " +
//            " AND bl.MOMJOBNUMBER =?  " +
//            " AND bl.MOMCOMPDRAWNO IN ( " +
//            " SELECT DISTINCT " +
//            "  DRAWING  " +
//            " FROM " +
//            "  DGMOMPTDGFGMCOMPONENT  " +
//            " WHERE " +
//            "  SEQNO LIKE ?|| '-%'  " +
//            "  AND SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTCOMPONENTORDER WHERE id = ? )  " +
//            "  AND ROUTELINE NOT LIKE '%外购%'  " +
//            "  AND ROUTELINE NOT LIKE '%外委%'  " +
//            "  AND ROUTELINE NOT LIKE '%外协%'  " +
//            " )  " +
//            " AND bl.MOMCOMPONENTNO LIKE ?|| '-%' " ;
    public static final String queryWeeklyPlanDetailSql = "SELECT " +
            " dis.ID," +
            " il.REPORTSTATUS, " +
            " dis.PROCESSSERIALNUMBER, " +
            " dis.PROCESSNO, " +
            " dis.PROCESSNAME, " +
            " dis.PROCESSCONTENT, " +
            " dis.SINGLEMANHOUR  " +
            "FROM DGMOMPTDGMOMGLLJJSCZXZJHBZ bz " +
            " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il on il.MomWeeklyPlanId=bz.id " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis on il.DISPATCHORDERID=dis.id " +
            " WHERE " +
            " dis.HASDELETED=0 " +
            " AND il.HASDELETED=0" +
            " AND bz.id=? ";
    public static final String queryWeeklyPlanDetailSqlNew = "SELECT " +
            " dis.ID," +
//            " il.REPORTSTATUS, " +
            " dis.PROCESSSERIALNUMBER, " +
            " dis.PROCESSNO, " +
            " dis.PROCESSNAME, " +
            " dis.PROCESSCONTENT, " +
            " dis.SINGLEMANHOUR," +
            " dis.qty momDesignQuantity," +
            " nvl(il.momPlanQuantity,0) momPlanQuantity  " +
            "FROM DGMOMPTDISPATCHORDER dis " +
            " LEFT JOIN (  " +
            "        SELECT  " +
            "            DISPATCHORDERID, " +
            "            sum(nvl(DISPATCHNUMBER, 0)) momPlanQuantity  " +
            "        FROM DGMOMPTDISPATCHORDERDETAIL  " +
            "        WHERE HASDELETED = 0  " +
            "        GROUP BY DISPATCHORDERID " +
            "    ) il ON il.DISPATCHORDERID = dis.id " +
            " WHERE " +
            " dis.HASDELETED=0 " +
            " AND dis.BATCHCOMPONENTORDERID=? " +
            " AND dis.processno IN ( " +
            "  SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "    FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "     JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "     JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "  WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "    AND (gxgl.MOMPROCESSNAME = '装配')) ";
    public static final String queryAssemblyPlanSql = "select  bz.ID, " +
            " bz.MOMBATCHORDERID, " +
            " bz.MOMCOMPDRAWNO, " +
            " nvl(bz.MOMCOMPLETEQTY,0) MOMCOMPLETEQTY, " +
            " bz.MOMCOMPNAME, " +
            " bz.MOMCOMPORDERID, " +
            " bz.MOMCOMPSERIALNUMBER, " +
            " bz.MOMCREATEEDIT_CREATEDBY, " +
            " bz.MOMCREATEEDIT_CREATEDON, " +
            " bz.MOMCREATEEDIT_LASTCHANGEDBY, " +
            " bz.MOMCREATEEDIT_LASTCHANGEDON, " +
            " bz.MOMDATASTATE, " +
            " bz.MOMJOBNUMBER, " +
            " bz.MOMLSABANDON, " +
            " bz.MOMPARTDRAWNO, " +
            " bz.MOMPARTNAME, " +
            " bz.MOMPLANQTY, " +
            " er.QTY momDesignQty, " +
            " bz.MomClasses," +
            " to_char(bz.MOMPLANTIME,'yyyy-mm-dd') MOMPLANTIME, " +
            " to_char(bz.momAssemblyPlanTime,'yyyy-mm-dd') momAssemblyPlanTime," +
            " bz.MomAssemblyPlanTeam," +
            " gl.MOMTEAMNAME " +
            "from DGMOMPTDGMOMGLLJJSCZXZJHBZ bz" +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL gl ON bz.MomAssemblyPlanTeam = gl.ID and gl.momdatastate=0 " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id = MOMCOMPORDERID " +
            " where bz.MOMDATASTATE=0 and bz.momAssemblyPlanStatus=1 " ;
    public static final String getAssemblyPlanSql = "SELECT DISTINCT " +
            " gl.id, " +
            " er.id cid, " +
            " bat.id bid, " +
            " gl.MOMJOBNUMBER momJobNumber, " +
            " gl.MOMPARTSDRAWINGNAME momPartName, " +
            " gl.MOMPARTSDRAWINGNUMBER momPartDrawNo, " +
            " bat.SEQNUMBER momCompSerialNumber, " +
            " er.COMPONENTDRAWINGNAME momCompName, " +
            " er.COMPONENTDRAWINGNUMBER momCompDrawNo, " +
            " bat.QTY momDesignQty, " +
            " nvl( bz.momCompPlanQty, 0 ) momCompPlanQty, " +
            " gl.MOMWORKSHOPLD momWorkShopId,nt.zjlxh  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID " +
            " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.id = er.COMPONENTGID " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id" +
            " LEFT JOIN ( SELECT MOMCOMPORDERID, sum( MOMPLANQTY ) momCompPlanQty FROM DGMOMPTDGMOMGLLJJSCZXZJHBZ WHERE momdatastate = '0' GROUP BY MOMCOMPORDERID ) bz ON bz.MOMCOMPORDERID = er.id  " +
            "WHERE " +
            " er.hasdeleted = '0'  " +
//            " AND er.momby3 = '装配件'  " +
            " AND nt.ROUTELINE NOT LIKE '%外购%'  " +
            " AND nt.ROUTELINE NOT LIKE '%外委%'  " +
            " AND nt.ROUTELINE NOT LIKE '%外协%' "+
            " AND dis.processno IN ( " +
            "  SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "    FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "     JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "     JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "  WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "    AND (gxgl.MOMPROCESSNAME = '装配')) " ;

    public static final String getAssemblyPlanPartSql ="SELECT " +
            " id, " +
            " MOMJOBNUMBER momJobNumber, " +
            " MOMPARTSDRAWINGNUMBER momPartDrawNo, " +
            " MOMPARTSDRAWINGNAME momPartName, " +
            " MOMPROJECTNAME, " +
            " MOMPROJECTPLAN  " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL gl " +
            "WHERE " +
            " HASDELETED = 0  " +
            " AND HASSCROLLPLAN = '1'  " +
            " AND MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a'";
    public static final String updateBZSql="update DGMOMPTDGMOMGLLJJSCZXZJHBZ set " +
            " MomAssemblyPlanStatus='1',MomAssemblyPlanTeam=?,MomClasses=?,momAssemblyPlanTime=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')," +
            "MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
            " where id=?";
    public static final String insertBZSql="INSERT INTO DGMOMPTDGMOMGLLJJSCZXZJHBZ ( " +
            " ID, " +
            " MOMBATCHORDERID, " +
            " MOMCOMPDRAWNO, " +
            " MOMCOMPLETEQTY, " +
            " MOMCOMPNAME, " +
            " MOMCOMPORDERID, " +
            " MOMCOMPSERIALNUMBER, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, " +
            " MOMJOBNUMBER, " +
            " MOMLSABANDON, " +
            " MOMPARTDRAWNO, " +
            " MOMPARTNAME, " +
            " MOMPLANQTY, " +
            " VERSION, " +
            " WORKSHOPLD, " +
            " MOMASSEMBLYPLANSTATUS, " +
            " MOMASSEMBLYPLANTEAM, " +
            " MOMASSEMBLYPLANTIME, " +
            " MOMCLASSES, " +
            " MOMPARTORDERID  " +
            ") " +
            "VALUES " +
            " ( ?,?,?, '0',?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), '0',?, '0', ?,?, ?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?, '1',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,? )";
    public static final String selectDisOrderSql="select id,qty MomDesignQty,TEAMPLANFINISHQTY momCompPlanQty from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and hasdeleted=0 and qty>TEAMPLANFINISHQTY "+
            " AND processno IN ( " +
            "  SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "    FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "     JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "     JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "  WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "    AND (gxgl.MOMPROCESSNAME = '装配')) ";
    public static final String selectSubDisOrderSql="select id,qty MomDesignQty,TEAMPLANFINISHQTY momCompPlanQty from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and hasdeleted=0 and TEAMPLANFINISHQTY>0";
    public static final String getAssemblyPlanDetailSql = "SELECT " +
            " nt.DRAWING momCompDrawNo, " +
            " nt.SEQNO momCompSerialNumber, " +
            " nt.COMPNAME momCompName  " +
            "FROM " +
            " DGMOMPTDGFGMCOMPONENT nt  " +
            "WHERE " +
            " SSBJDH LIKE '%#{momPartDrawNo}%'  " +
            " AND SEQNO LIKE '#{momCompSerialNumber}%'  " +
            "ORDER BY " +
            " SEQNO ";
    public static final String deleteZPDataSql = "update DGMOMPTDGMOMGLLJJSCZXZJHBZ set momdatastate='1' where MOMBATCHORDERID=? ";
}

