package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.sql;

public class WmsSql {
    public static StringBuilder queryRawMaterialCatalogSql() {
        StringBuilder sql = new StringBuilder(" select ITEMNO as itemcode,ITEMNAME,ITEMTYPE,EXTERNALDIAMETER,THICKNESS,MRL,LENGTH" +
                ",LEFTCHAMFER,RIGHTCHAMFER,LEFTINSIDEBORING,RIGHTLNSIDEBORING as RIGHTINSIDEBORING,LEFTNECKING,RIGHTNECKING,LEFTPOLISH,RIGHTPOLISH,LEFTWELD,RIGHTWELD from RAWMATERIALCATALOG  ");
        return sql;
    }

    public static StringBuilder queryMaterSumSql(String partplanid) {
        StringBuilder sql = new StringBuilder(" select ms.* from DGMOMPTDGMOMGLFGMMATERSUM ms " +
                " INNER JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.SSBJID = ms.SSBJGUID " +
                " WHERE  ms.MOMMRLNAME = '钢管'  " +
                " AND sc.id = '" + partplanid + "'");
        return sql;
    }

    public static StringBuilder queryComponentBatchOrderSql(String partplanid) {
        StringBuilder sql = new StringBuilder(" select cb.ID,cb.QTY,cb.MATERIAL,cb.SPECIFICATION,cb.LENGTHNUM,cb.LEFTCHAMFER,cb.LEFTINSIDEBORING,cb.LEFTPOLISH" +
                " ,cb.RIGHTCHAMFER,cb.RIGHTLNSIDEBORING,cb.RIGHTPOLISH from DGMOMPTCOMPONENTBATCHORDER cb " +
                " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl on pl.ID = cb.MOMDISCHARGEID " +
                " where pl.MOMPRODUCTIONORDERID = '" + partplanid + "'" +
                " and cb.LJLB = '管段'  and cb.HASDELETED = '0' ");
        return sql;
    }

    public static StringBuilder queryRawMaterialSql(String partplanid) {
        StringBuilder sql = new StringBuilder(" SELECT sum(yc.MOMLENGTH *  yc.MOMROOTNUMBER) as quota,NVL( yc.MOMREALSPECIFICATIONS, yc.MOMSPECIFICATIONS ) AS mommrlspec,NVL( yc.MOMREALMATERIALQUALITY, yc.MOMMATERIALQUALITY ) AS mommrlraw" +
                " FROM DGMOMPTMOMGLLJWLGLPLYCLB yc " +
                " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl on pl.id = yc.MOMPLJLBID " +
                " WHERE pl.MOMPRODUCTIONORDERID like '%"+ partplanid +"%'" +
                " AND yc.MOMDATASTATE = '0'  and pl.MOMDATASTATE = '0' " +
                " GROUP BY yc.MOMMATERIALQUALITY,yc.MOMSPECIFICATIONS,yc.MOMREALSPECIFICATIONS,yc.MOMREALMATERIALQUALITY");
        return sql;
    }

    public static StringBuilder queryMaterialListSql(String partplanid) {
        StringBuilder sql = new StringBuilder("SELECT yc.MOMPLJLBID,yc.MOMLENGTH,sum(yc.MOMROOTNUMBER) as MOMROOTNUMBER,NVL( yc.MOMREALSPECIFICATIONS, yc.MOMSPECIFICATIONS ) AS mommrlspec,NVL( yc.MOMREALMATERIALQUALITY, yc.MOMMATERIALQUALITY ) AS mommrlraw " +
                " FROM DGMOMPTMOMGLLJWLGLPLYCLB yc " +
                " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl on pl.id = yc.MOMPLJLBID " +
                " WHERE pl.MOMPRODUCTIONORDERID like '%"+ partplanid +"%'" +
                " AND yc.MOMDATASTATE = '0'  and pl.MOMDATASTATE = '0' " +
                " GROUP BY yc.MOMPLJLBID,yc.MOMLENGTH,yc.MOMMATERIALQUALITY,yc.MOMSPECIFICATIONS,yc.MOMREALSPECIFICATIONS,yc.MOMREALMATERIALQUALITY " +
                " ORDER BY yc.MOMPLJLBID,yc.MOMREALMATERIALQUALITY,yc.MOMREALSPECIFICATIONS,yc.MOMMATERIALQUALITY,yc.MOMSPECIFICATIONS,yc.MOMLENGTH ");
        return sql;
    }
}
