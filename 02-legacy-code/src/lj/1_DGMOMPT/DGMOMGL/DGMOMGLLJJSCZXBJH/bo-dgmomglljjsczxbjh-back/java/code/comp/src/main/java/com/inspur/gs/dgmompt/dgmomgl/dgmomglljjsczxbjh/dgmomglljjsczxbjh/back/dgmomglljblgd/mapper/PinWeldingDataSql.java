package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.mapper;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.Pin;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;

/**
 * @author LJ
 * @date 2023/12/15$
 * @see
 */
public class PinWeldingDataSql {
    public static String pinPageSql(String sql,Integer pageSize,Integer currentPage){
        StringBuilder datasql=new StringBuilder(sql);
        if(pageSize!=null&&currentPage!=null){
            datasql.insert(0,"SELECT " +
                    " *" +
                    " FROM ( select d.*,ROWNUM r from (");
            datasql.append(
                    ") d " +
                            "WHERE" +
                            " ROWNUM <=  " + pageSize * currentPage +
                            ") dk " +
                            " WHERE" +
                            " dk.R >=" + (pageSize * (currentPage - 1) + 1));
        }
        return datasql.toString();
    }
    public static String pinCountSql(String sql){

        StringBuilder datasql=new StringBuilder(sql);
        datasql.insert(0,"select count(*)  from (");
        datasql.append(" )");
        return datasql.toString();
    }
    public static String pinConditionalQuerySql(Pin pin, String querySql)   {
        StringBuilder sqlBuilder=new StringBuilder(querySql);
        if(pin.getJOBNUMBER()!=null&&!pin.getJOBNUMBER().equals("")){
            sqlBuilder.append(" and er.JOBNUMBER like '%"+pin.getJOBNUMBER()+"%'");
        }
        if(pin.getPARTSDRAWINGNUMBER()!=null&&!pin.getPARTSDRAWINGNUMBER().equals("")){
            sqlBuilder.append(" and er.PARTSDRAWINGNUMBER like '%"+pin.getPARTSDRAWINGNUMBER()+"%'");
        }
        if(pin.getCOMPONENTDRAWINGNUMBER()!=null&&!pin.getCOMPONENTDRAWINGNUMBER().equals("")){
            sqlBuilder.append(" and er.COMPONENTDRAWINGNUMBER like '%"+pin.getCOMPONENTDRAWINGNUMBER()+"%'");
        }
        if(pin.getPLANTIME()!=null&&!pin.getPLANTIME().equals("")){
            sqlBuilder.append(" and bat.ENDDATE like '"+pin.getPLANTIME()+"%'");
        }
        //项目日期筛选
        if (StringUtils.isNotEmpty(pin.getStarttime())) {
            sqlBuilder.append(" and er.MOMPLANYEAR = '" + pin.getStarttime() + "'") ;
        }
        if (StringUtils.isNotEmpty(pin.getEndtime())) {
            sqlBuilder.append(" and er.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn(pin.getEndtime()) + ")");
        }
        if(pin.getMomstatus()!=null&&!pin.getMomstatus().equals("")){
            if(pin.getMomstatus().equals("0"))
                sqlBuilder.append(" and (er.momby8 ='0' or er.momby8 is null)");
            else
                sqlBuilder.append(" and er.momby8 ='1' ");
        }
        sqlBuilder.append(" and er.MOMWORKSHOPLD in("+ LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() +")");
        return sqlBuilder.toString();
    }
    public static String getMaxCompNT(){
        StringBuilder sqlBuilder=new StringBuilder(getMaxCompNTSql);
        return sqlBuilder.toString();
    }
    public static String getCompData(String id){
        String getBATDataSql=
                " SELECT   " +
                        "  id cid,FINISHQTY  " +
                        "FROM  " +
                        "  DGMOMPTCOMPONENTORDER   " +
                        "WHERE  " +
                        "  id='"+id+"' ";
        StringBuilder sqlBuilder=new StringBuilder(getBATDataSql);
        return sqlBuilder.toString();
    }
    public static String updateCompData(String id){
        String getBATDataSql=
                " update DGMOMPTCOMPONENTORDER   " +
                        " set FINISHQTY=FINISHQTY+?,momby8=? WHERE  " +
                        "  id='"+id+"' ";
        StringBuilder sqlBuilder=new StringBuilder(getBATDataSql);
        return sqlBuilder.toString();
    }
    public static String reportingForWorkMainSql(){
        //新增报工记录主表数据
        String reportingForWorkMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
                "id," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "MOMDATASTATE," +
                "MOMENDTIME," +
                "MOMPARTORDER," +
                "MOMCOMPONENTORDERID" +
                ")  values (?,?,'"+new UserData().getUserData()+
                "',TO_TIMESTAMP('" + new UserData().getNowTime() +
                "','YYYY-MM-DD HH24:MI:SS.FF'),'0',TO_TIMESTAMP('" +
                new UserData().getNowTime() +
                "','YYYY-MM-DD HH24:MI:SS.FF'),?,?) ";

        StringBuilder sqlBuilder=new StringBuilder(reportingForWorkMainSql);
        return sqlBuilder.toString();
    }
    public static String reportingForWorkDetailSql(){
        //新增报工记录明细数据
        String reportingForWorkDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
                "PARENTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "MOMDATASTATE," +
                "MOMEMPLOYEEID) " +
                "values (?,?,?,'"+new UserData().getUserData()+"',TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',?)";

        StringBuilder sqlBuilder=new StringBuilder(reportingForWorkDetailSql);
        return sqlBuilder.toString();
    }
    public static String getXDGid(String ids){
        String getXDGidSql=
                " SELECT DISTINCT " +
                        "  MOMCOMPONENTGID id " +
                        " FROM " +
                        "  DGMOMPTDGFGMBOM  " +
                        " WHERE " +
                        "  MOMLEVELCODE LIKE ( " +
                        "  SELECT " +
                        "   MOMLEVELCODE  " +
                        "  FROM " +
                        "   DGMOMPTDGFGMBOM  " +
                        "  WHERE " +
                        "   MOMCOMPONENTGID IN ("+ids+")  " +
                        "  ) || '%' ";
        StringBuilder sqlBuilder=new StringBuilder(getXDGidSql);
        return sqlBuilder.toString();
    }
    public static String getDetail(String bid){
        String getDetailSql="SELECT DISTINCT " +
                " per.id cid, " +
                " bat.id BID, " +
                " per.COMPONENTDRAWINGNAME, " +
                " nt.MRL MATERIALQUALITY," +
                " per.FINISHQTY," +
                " per.qty/er.qty qty " +
                "FROM " +
                " ( SELECT COMPONENTORDERPID,id,COMPONENTDRAWINGNAME,qty,FINISHQTY, HASDELETED,COMPONENTGID FROM DGMOMPTCOMPONENTORDER WHERE COMPONENTDRAWINGNAME LIKE '%销钉%' ) per " +
                " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON per.COMPONENTORDERPID = bat.COMPONENTORDERID  " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER er ON per.COMPONENTORDERPID = er.id  " +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.id=per.COMPONENTGID  " +
                "WHERE " +
                " bat.momby5 = 1  " +
                " AND bat.HASDELETED = '0'  " +
                " AND bat.COMPONENTORDERID = er.id  " +
                " AND per.HASDELETED = '0'  " +
                " AND er.HASDELETED = '0' " +
                " AND bat.id='"+bid+"'";
        StringBuilder sqlBuilder=new StringBuilder(getDetailSql);
        return sqlBuilder.toString();
    }

    public static  final String sql ="SELECT DISTINCT " +
            " bat.id BID, " +
            " er.JOBNUMBER JOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER PARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
            " bat.ENDDATE PLANTIME," +
            " bat.BATCHNO batno  " +
            "FROM " +
            " ( SELECT COMPONENTORDERPID,id,COMPONENTDRAWINGNAME,qty,FINISHQTY, HASDELETED,COMPONENTGID FROM DGMOMPTCOMPONENTORDER WHERE COMPONENTDRAWINGNAME LIKE '%销钉%' ) per " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON per.COMPONENTORDERPID = bat.COMPONENTORDERID " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON per.COMPONENTORDERPID = er.id   " +
            "WHERE " +
            " bat.momby5 = 1  " +
            " AND bat.HASDELETED = '0'  " +
            " AND bat.COMPONENTORDERID = er.id  " +
            " AND per.HASDELETED = '0'  " +
            " AND er.HASDELETED = '0'" ;
    public static  final String firstPageSql ="SELECT DISTINCT " +
            " er.JOBNUMBER JOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER PARTSDRAWINGNUMBER " +
//            " bat.ENDDATE PLANTIME  " +
            "FROM " +
            "  DGMOMPTCOMPONENTBATCHORDER bat " +
            " LEFT JOIN ( SELECT DISTINCT er.COMPONENTORDERPID id,er.JOBNUMBER,er.PARTSDRAWINGNUMBER,er.momby8, er.HASDELETED,gl.MOMWORKSHOPLD,gl.MOMPLANYEAR,gl.MOMPLANMONTHLY FROM DGMOMPTCOMPONENTORDER er left join DGMOMPTDGMOMGLCLFSCGL gl on gl.id=er.PARTORDERPLANID WHERE er.COMPONENTDRAWINGNAME LIKE '%销钉%' and gl.hasdeleted='0' ) er  ON er.id = bat.COMPONENTORDERID " +
            "WHERE " +
            " bat.momby5 = '1'  " +
            " AND bat.HASDELETED = '0'  " +
            " AND bat.COMPONENTORDERID = er.id  " +
            " AND er.HASDELETED = '0' ";
    //通过零件订单分批id获取最大版本的零件清单ids
    public static  final String getMaxCompNTSql=" SELECT" +
            " er.ID " +
            " FROM  ( " +
            " SELECT " +
            " nt.ID, " +
            " nt.SSBJBB, " +
            " ROWNUM r  " +
            " FROM " +
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGFGMCOMPONENT nt, " +
            " DGMOMPTCOMPONENTORDER er  " +
            " WHERE " +
            " bat.momby5 = 1  " +
            " AND bat.HASDELETED = '0'  " +
            " AND nt.SSBJGUID = bat.SSBJGUID  " +
            " AND er.id = bat.COMPONENTORDERID  " +
            " AND er.HASDELETED = '0'  " +
            " AND nt.id=er.COMPONENTGID  " +
            " AND bat.id = ?  " +
            " ORDER BY " +
            " nt.SSBJBB DESC " +
            " ) er  " +
            " WHERE " +
            " er.r = 1 ";

}
