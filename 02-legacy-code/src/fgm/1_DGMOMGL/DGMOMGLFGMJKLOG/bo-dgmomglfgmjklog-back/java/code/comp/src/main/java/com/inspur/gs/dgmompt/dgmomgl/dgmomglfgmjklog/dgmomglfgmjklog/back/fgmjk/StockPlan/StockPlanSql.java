package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.LayoutApprove;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

public class StockPlanSql {


    public static StringBuilder findPardPlanSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT   " +
                "    scgl.MOMJOBNUMBER  " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.HASDELETED = 0 ");
        if(StringUtils.isNotEmpty(layoutApprove.getLINENAME())){
            sql.append(" and scgl.linename = '"+layoutApprove.getLINENAME()+"' ");
        }
        sql.append(" order by scgl.MOMJOBNUMBER ");
        return sql;
    }

    public static StringBuilder findPardPlanInfoSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT scgl.ID,  " +
                "   scgl.MOMJOBNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.MOMJOBNUMBER = '"+layoutApprove.getMOMJOBNUMBER()+"' "+
                "   AND scgl.HASDELETED = 0 ");
        if(StringUtils.isNotEmpty(layoutApprove.getLINENAME())){
            sql.append(" and scgl.linename = '"+layoutApprove.getLINENAME()+"' ");
        }
        return sql;
    }


    public static StringBuilder queryLineManagementSql() {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   cx.ID,   " +
                "   cx.MOMLINENAME   " +
                " FROM   " +
                "   DGMOMPTDGYJYLINEMANAGEMENT cx    " +
                " WHERE   " +
                "   cx.MOMDATASTATE = 0   " +
                "   ORDER BY cx.MOMLINECODE ");
        return sql;
    }

    public static StringBuilder queryPartHKData(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   ldhk,  " +
                "   llhk,  " +
                "   jmhk,  " +
                " CASE  " +
                "        " +
                "      WHEN llhk = 0 THEN  " +
                "      '请联系技术组进行焊缝生成'   " +
                "      WHEN jmhk = 0 THEN  " +
                "      '请联系质量部进行焊缝建模'   " +
                "      WHEN ldhk > llhk THEN  " +
                "      '请联系技术组做料单升版后的焊缝生成'   " +
                "      WHEN llhk > jmhk THEN  " +
                "      '请联系质量部做料单升版后的焊缝建模'   " +
                "      WHEN llhk = ldhk   " +
                "      AND llhk = jmhk THEN  " +
                "         '该部件机焊任务满足下发条件' ELSE '位置异常，请联系系统管理员'   " +
                "         END AS message   " +
                "   FROM  " +
                "      (  " +
                "         (  " +
                "            (  " +
                "            SELECT  " +
                "               0 AS hft,  " +
                "               COUNT( hfmx.id ) qty   " +
                "            FROM  " +
                "               DGMOMPTDGMOMGLCLFSCGL scgl,  " +
                "               DGMOMPTDGMOMGLLXHFB hfb,  " +
                "               DGMOMPTDGMOMGLLXHFMXB hfmx   " +
                "            WHERE  " +
                "               scgl.ID = '"+layoutApprove.getID()+"'   " +
                "               AND scgl.HASDELETED = '0'   " +
                "               AND hfb.MOMDATASTATE = '0'   " +
                "               AND hfmx.MOMDATASTATE = '0'   " +
                "               AND scgl.ID = hfb.MOMPARTORDERPLANID   " +
                "               AND hfb.ID = hfmx.PARENTID   " +
                "            ) UNION ALL  " +
                "            (  " +
                "            SELECT  " +
                "               1 AS hft,  " +
                "               COUNT( mqt.id ) qty   " +
                "            FROM  " +
                "               DGMOMPTDGMOMGLCLFSCGL scgl,  " +
                "               DGMOMPTDGMOMGLLXHFB hfb,  " +
                "               DGMOMPTDGMOMGLLXHFMXB hfmx,  " +
                "               DGMOMPTWELDQCTASK mqt   " +
                "            WHERE  " +
                "               scgl.ID = '"+layoutApprove.getID()+"'   " +
                "               AND scgl.HASDELETED = '0'   " +
                "               AND hfb.MOMDATASTATE = '0'   " +
                "               AND hfmx.MOMDATASTATE = '0'   " +
                "               AND scgl.ID = hfb.MOMPARTORDERPLANID   " +
                "               AND hfb.ID = hfmx.PARENTID   " +
                "               AND mqt.WELDDETAILID = hfmx.ID   " +
                "            ) UNION ALL  " +
                "            (  " +
                "            SELECT  " +
                "               2 AS hft,  " +
                "               sum( ldsj.MOMCUTTINGQTY ) qty   " +
                "            FROM  " +
                "               DGMOMPTDGMOMGLCLFSCGL scgl,  " +
                "               DGMOMPTMOMGLLJWLGLPLJLB pljl,  " +
                "               DGMOMPTDGMOMGLLJJWLGLLDSJB ldsj   " +
                "            WHERE  " +
                "               scgl.ID = pljl.MOMPRODUCTIONORDERID   " +
                "               AND pljl.ID = ldsj.MOMPLJLBID   " +
                "               AND scgl.HASDELETED = '0'   " +
                "               AND pljl.MOMDATASTATE = '0'   " +
                "               AND ldsj.MOMLEFTWELD IS NOT NULL   " +
                "               AND scgl.ID = '"+layoutApprove.getID()+"'   " +
                "            )   " +
                "         ) PIVOT ( sum( qty ) FOR hft IN ( '0' llhk, '1' jmhk, '2' ldhk ) )   " +
                "   )  ");
        return sql;
    }


    public static StringBuilder findStockPreparation(String qfids) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   *   " +
                " FROM  " +
                "   DGMOMPTFGMBLJHCH BLJH   " +
                " WHERE  " +
                "   BLJH.QFID IN ("+ StringUtils.conversionDataForIn(qfids) +") AND XQS > 0 ");
        return sql;
    }


    public static StringBuilder updateStockPreparationJL(String qfids) {

        StringBuilder sql = new StringBuilder(" update  " +
                "   DGMOMPTFGMBLJHCH set XQS = 0    " +
                " WHERE  " +
                "   QFID IN ("+ StringUtils.conversionDataForIn(qfids) +") AND XQS > 0 ");
        return sql;
    }

    public static StringBuilder updateQfbSql(String gxinfo, String qfids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTMOMGLLJWLGLPLJGQFB " +
                " set momby4='0'," +
                " momby5='"+gxinfo+"'" +
                " where id in("+StringUtils.conversionDataForIn(qfids)+")  ");
        return sql;
    }
}
