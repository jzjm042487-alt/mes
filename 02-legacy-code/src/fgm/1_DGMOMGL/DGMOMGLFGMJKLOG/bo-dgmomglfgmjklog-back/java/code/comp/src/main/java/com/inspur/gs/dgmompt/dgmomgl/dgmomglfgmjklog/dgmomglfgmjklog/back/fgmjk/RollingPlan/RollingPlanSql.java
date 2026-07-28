package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

public class RollingPlanSql {


    public static StringBuilder findPartPlanList(DgMomPartPlan dgMomPartPlan) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  MOMBY1,  " +
                "  MOMJOBNUMBER,  " +
                "  MOMPROJECTNAME,  " +
                "  MOMPARTSDRAWINGNAME,  " +
                "  MOMPARTSDRAWINGNUMBER,  " +
                "  PRODUCTIONWORKSHOP,  " +
                "  TO_CHAR(MOMTOWERDATE,'yyyy-MM-dd hh24:mi:ss' ) AS MOMTOWERDATESTR,  " +
                "  MOMFULLSET,  " +
                "  MOMMATERIAL,  " +
                "  MOMOUTSIDEFACTORY,  " +
                "  MOMOUTSIDEPER,  " +
                "  MOMOUTSOURCINGFACTORY,  " +
                "  MOMOUTSOURCINGPER,  " +
                "  MOMISCOMPLETEBUY,  " +
                "  MOMMONTHLY,  " +
                "  TO_CHAR(SCROLLPLANDATE,'yyyy-MM-dd hh24:mi:ss' ) AS SCROLLPLANDATESTR  ,  " +
                "  MOMTOTALWEIGHT,  " +
                "  MOMSETTLEMENTWEIGHT,  " +
                "  MOMREPORTWEIGHT,  " +
                "  MOMTOTALWORKHOURS,  " +
                "  MOMWORKSHOPHOURS,   " +
                "  MOMREPORTHOURS,  " +
                "  MOMTOTALPACKAGE,  " +
                "  MOMSENDPACKAGE,  " +
                "  MOMREMARK,PARTPRODUCTIONTYPE,ID,MOMPROJECTPLAN,MOMPLANYEAR,MOMPLANQUARTER,MOMPLANMONTHLY  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl   " +
                " WHERE  " +
                "  scgl.HASDELETED = 0 ");
//        sql.append(" AND scgl.ID IN ( " +
////                " 'f2006a21-7749-48eb-9d19-7634d8d280d9', " +
////                " 'db760520-0b20-41f2-ac64-cd83d09791fa', " +
////                " '616f534f-17a6-4d94-92ca-c45e155c7952', " +
////                " '03d2c59f-69e2-4d50-b9f2-9d1c5e801ee7', " +
////                " '8e81881b-c038-44a6-a858-9bbde8c0947a', " +
////                " '5b7bbd6b-6c7b-4855-b9fd-a00526440c0c' " +
//                " ) ");
        //查询条件封装；
        if(dgMomPartPlan != null){

            //搜索条件;
            sql.append(" and scgl.MOMWORKSHOPLD in ("+dgMomPartPlan.getPRIVILEGE()+") ");

            if(!StringUtils.isNull(dgMomPartPlan.getMOMJOBNUMBER())){
                //工号
                sql.append("  and scgl.MOMJOBNUMBER = '"+dgMomPartPlan.getMOMJOBNUMBER()+"' ");
            }
            if(!StringUtils.isNull(dgMomPartPlan.getMOMPARTSDRAWINGNUMBER())){
                //部件号
                sql.append("  and scgl.MOMPARTSDRAWINGNUMBER = '"+dgMomPartPlan.getMOMPARTSDRAWINGNUMBER()+"' ");
            }
            //年度
            if(!StringUtils.isNull(dgMomPartPlan.getMOMPLANYEAR())){
                sql.append("  and scgl.MOMPLANYEAR = '"+dgMomPartPlan.getMOMPLANYEAR()+"' ");
            }
            //季度
            if(!StringUtils.isNull(dgMomPartPlan.getMOMPLANQUARTER())){
                sql.append("  and scgl.MOMPLANQUARTER = '"+dgMomPartPlan.getMOMPLANQUARTER()+"' ");
            }
            //月度
            if(!StringUtils.isNull(dgMomPartPlan.getMOMPLANMONTHLY1())){
                sql.append("  and scgl.MOMPLANMONTHLY >= '"+dgMomPartPlan.getMOMPLANMONTHLY1()+"' ");
            }
            if(!StringUtils.isNull(dgMomPartPlan.getMOMPLANMONTHLY2())){
                sql.append("  and scgl.MOMPLANMONTHLY <= '"+dgMomPartPlan.getMOMPLANMONTHLY2()+"' ");
            }
        }
        sql.append(" order by MOMJOBNUMBER ");
        return sql;
    }


    public static StringBuilder findPartPlanListXZ(DgMomPartPlan dgMomPartPlan) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  MOMBY1,  " +
                "  MOMJOBNUMBER,  " +
                "  MOMPROJECTNAME,  " +
                "  MOMPARTSDRAWINGNAME,  " +
                "  MOMPARTSDRAWINGNUMBER,  " +
                "  PRODUCTIONWORKSHOP,  " +
                "  TO_CHAR(MOMTOWERDATE,'yyyy-MM-dd hh24:mi:ss' ) AS MOMTOWERDATESTR,  " +
                "  MOMFULLSET,  " +
                "  MOMMATERIAL,  " +
                "  MOMOUTSIDEFACTORY,  " +
                "  MOMOUTSIDEPER,  " +
                "  MOMOUTSOURCINGFACTORY,  " +
                "  MOMOUTSOURCINGPER,  " +
                "  MOMISCOMPLETEBUY,  " +
                "  MOMMONTHLY,  " +
                "  TO_CHAR(SCROLLPLANDATE,'yyyy-MM-dd hh24:mi:ss' ) AS SCROLLPLANDATESTR  ,  " +
                "  MOMTOTALWEIGHT,  " +
                "  MOMSETTLEMENTWEIGHT,  " +
                "  MOMREPORTWEIGHT,  " +
                "  MOMTOTALWORKHOURS,  " +
                "  MOMWORKSHOPHOURS,   " +
                "  MOMREPORTHOURS,  " +
                "  MOMTOTALPACKAGE,  " +
                "  MOMSENDPACKAGE,  " +
                "  MOMREMARK,PARTPRODUCTIONTYPE,ID,MOMPROJECTPLAN,scgl.SSBJID  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl   " +
                " WHERE  " +
                "  scgl.HASDELETED = 0 ");
//        sql.append(" AND scgl.ID IN ( " +
//                " '8e81881b-c038-44a6-a858-9bbde8c0947a', " +
//                " '5b7bbd6b-6c7b-4855-b9fd-a00526440c0c' " +
//                " ) ");
        //查询条件封装；
        if(dgMomPartPlan != null){


            //搜索条件;
            sql.append(" and scgl.MOMWORKSHOPLD in ("+dgMomPartPlan.getPRIVILEGE()+") ");

            if(!StringUtils.isNull(dgMomPartPlan.getMOMJOBNUMBER())){
                //工号
                sql.append("  and scgl.MOMJOBNUMBER = '"+dgMomPartPlan.getMOMJOBNUMBER()+"' ");
            }
            if(!StringUtils.isNull(dgMomPartPlan.getMOMPARTSDRAWINGNUMBER())){
                //部件号
                sql.append("  and scgl.MOMPARTSDRAWINGNUMBER = '"+dgMomPartPlan.getMOMPARTSDRAWINGNUMBER()+"' ");
            }
            //日期搜索
            if(!StringUtils.isNull(dgMomPartPlan.getMOMTOWERDATESTR1())){
                sql.append(" and scgl.MOMPROJECTPLAN >= '"+dgMomPartPlan.getMOMTOWERDATESTR1()+"'");
            }
            if(!StringUtils.isNull(dgMomPartPlan.getMOMTOWERDATESTR2())){
                sql.append(" and scgl.MOMPROJECTPLAN <= '"+dgMomPartPlan.getMOMTOWERDATESTR2()+"'");
            }
            if(!StringUtils.isNull(dgMomPartPlan.getMOMFULLSET())){
                //原材料齐套
                sql.append("  and scgl.MOMFULLSET = '"+dgMomPartPlan.getMOMFULLSET()+"' ");
            }
            if(!StringUtils.isNull(dgMomPartPlan.getMOMMATERIAL())){
                //资料是否齐套
                sql.append("  and scgl.MOMMATERIAL = '"+dgMomPartPlan.getMOMMATERIAL()+"' ");
            }
        }
        sql.append(" order by MOMJOBNUMBER ");
        return sql;
    }

    public static StringBuilder findAreaList(DgMomQygl dgMomQygl) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   qygl.ID,   " +
                "   qygl.MOMAREANAME    " +
                " FROM   " +
                "   DGMOMPTGCJMSYMQYGL qygl   " +
                "   LEFT JOIN DGMOMPTGCJMSYMGCGL gcgl ON qygl.MOMASSOCIATEDFACTORY = gcgl.ID    " +
                " WHERE   " +
                "   qygl.MOMDATASTATUS = 0    " +
                "   AND gcgl.MOMDATASTATUS = 0    " +
                "   AND gcgl.MOMFACTORYNAME_CHS LIKE '%102%'    " +
                " ORDER BY   " +
                "   qygl.MOMAREANAME ");
        return sql;
    }

    public static StringBuilder updatePartPlanInfo(DgMomPartPlan dgMomPartPlan) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLCLFSCGL SET " +
                " SCROLLPLANDATE = ?," +
                " MOMAREAID = ? " +
                " WHERE ID = ?  ");
        return sql;
    }


    public static StringBuilder findPardPlanSql(DgMomPartPlan dgMomPartPlan) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT   " +
                "    scgl.MOMJOBNUMBER  " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.HASDELETED = 0 ");
        //搜索条件;
        sql.append(" and scgl.MOMWORKSHOPLD in ("+dgMomPartPlan.getPRIVILEGE()+") ");
        sql.append(" order by scgl.MOMJOBNUMBER ");
        return sql;
    }


    public static StringBuilder findPardPlanInfoSql(DgMomPartPlan dgMomPartPlan) {
        StringBuilder sql = new StringBuilder(" SELECT scgl.ID,  " +
                "   scgl.MOMJOBNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.MOMJOBNUMBER = '"+dgMomPartPlan.getMOMJOBNUMBER()+"' "+
                "   AND scgl.HASDELETED = 0 ");
        //搜索条件;
        sql.append(" and scgl.MOMWORKSHOPLD in ("+dgMomPartPlan.getPRIVILEGE()+") ");
        return sql;
    }



}
