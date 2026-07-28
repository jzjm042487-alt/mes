package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WallThickness;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.DgMomZzmKc;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

public class WallThicknessSql {



    public static StringBuilder findCjInfo() {
        StringBuilder sql = new StringBuilder("select  " +
                "  cj.id,  " +
                "  cj.momfactoryname_chs as momfactoryname   " +
                "from  " +
                "  dgmomptgcjmsymgcgl cj   " +
                "where  " +
                "  cj.momdatastate = '0'");
        return sql;
    }

    public static StringBuilder queryqueryPartTypeSql() {
        StringBuilder sql = new StringBuilder(" select    " +
                "     parttype.id,    " +
                "     parttype.momparttype     " +
                "from    " +
                "     dgmomptdgfgmparttype parttype     " +
                "where    " +
                "     parttype.momdatastate = '0'     " +
                "     and parttype.momdatatype = '质量'     " +
                "order by    " +
                "     parttype.momparttype ");
        return sql;
    }

    public static StringBuilder queryStandardProcessSql() {
        StringBuilder sql = new StringBuilder(" select     " +
                "     process.id,     " +
                "     process.momprocesscode,     " +
                "     process.momprocessname      " +
                "from     " +
                "     dgmomptdgyjystandardprocess process      " +
                "where     " +
                "     process.momdatastate = '0'      " +
                "order by     " +
                "     process.momprocessname ");
        return sql;
    }

    public static StringBuilder queryMaterialinfoSql() {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
                "  MOMMATERIALQUALITY MOMMATERIAL   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLHQYCZGL   " +
                " WHERE  " +
                "   MOMDATASTATE = '0'   " +
                " ORDER BY  " +
                "  MOMMATERIALQUALITY ");
        return sql;
    }

    public static StringBuilder checkWallThickness(DgMomFgmWallthickness dgmomfgmwallthickness) {
        StringBuilder sql = new StringBuilder(" select      " +
                "      t.id       " +
                " from      " +
                "      dgmomptdgmomglfgmwallthickness t       " +
                " where      " +
                "      t.momdatastate = '0'       " +
                "      and t.momjcle = '"+dgmomfgmwallthickness.getMOMJCLE()+"'       " +
                "      and t.momcjid = '"+dgmomfgmwallthickness.getMOMCJID()+"'       " +
                "      and t.mombjlxid = '"+dgmomfgmwallthickness.getMOMBJLXID()+"'       " +
                "      and t.momzzpxs = '"+dgmomfgmwallthickness.getMOMZZPXS()+"' " +
                "      and rownum = 1 ");
        return sql;
    }

    public static StringBuilder insertWallthickness() {
        StringBuilder sql = new StringBuilder("insert into dgmomptdgmomglfgmwallthickness " +
                " (ID,MOMJCLE,MOMBJLXID,MOMZZPXS,MOMGXXXID,MOMCJID," +
                "  MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MOMDATASTATE," +
                "  MOMCREATEEDIT_LASTCHANGEDBY,MOMCREATEEDIT_LASTCHANGEDON,MRBL) values (?,?,?,?,?,?,?,?,?,?,?,?)");
        return sql;
    }

    public static StringBuilder insertWallthicknessMx() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomglfgmwallthicknemx (" +
                "ID,MOMMOMMATERIAL,MOMWJ,MOMBH,MOMGG,MOMCJBL,MOMCJGS,PARENTID," +
                "MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MOMDATASTATE,JCSX,JCXX,BCZ,MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }

    public static StringBuilder findWallThicknessDataList(DgMomFgmWallthickness dgmomfgmwallthickness) {
        StringBuilder sql = new StringBuilder(" select      " +
                "      bh.id,      " +
                "      bh.momjcle,      " +
                "      bh.mombjlxid,      " +
                "      bh.momzzpxs,      " +
                "      bh.momgxxxid,      " +
                "      bh.momcjid,      " +
                "      bh.momcreateedit_createdby momcreateeditcreatedby,        " +
                "      to_char(bh.momcreateedit_createdon,'yyyy-mm-dd hh24:mi:ss' ) as momcreateeditcreatedon,      " +
                "      bh.momcreateedit_lastchangedby momcreateeditlastchangedby,"+
                "      to_char(bh.momcreateedit_lastchangedon,'yyyy-mm-dd hh24:mi:ss' ) as momcreateeditlastchangedon,"+
                "      bh.momdatastate,      " +
                "      cj.momfactoryname_chs as momfactoryname,      " +
                "      bjlx.momparttype," +
                "      process.momprocesscode, " +
                "      process.momprocessname,bh.MRBL        " +
                "from      " +
                "      dgmomptdgmomglfgmwallthickness bh      " +
                "      left join dgmomptgcjmsymgcgl cj on cj.id = bh.momcjid      " +
                "      left join dgmomptdgfgmparttype bjlx on bjlx.id = bh.mombjlxid       " +
                "      left join dgmomptdgyjystandardprocess process on process.id=bh.momgxxxid "+
                "where      " +
                "      bh.momdatastate = '0' ");
        sql.append(" order by bh.momcreateedit_createdon desc ");
        //数据过滤
        if(dgmomfgmwallthickness!=null){
            if(StringUtils.isNotEmpty(dgmomfgmwallthickness.getMOMCJID())){
                sql.append(" and bh.momcjid = '"+dgmomfgmwallthickness.getMOMCJID()+"' ");
            }
            if(StringUtils.isNotEmpty(dgmomfgmwallthickness.getMOMBJLXID())){
                sql.append(" and bh.mombjlxid = '"+dgmomfgmwallthickness.getMOMBJLXID()+"' ");
            }
            if(StringUtils.isNotEmpty(dgmomfgmwallthickness.getMOMZZPXS())){
                sql.append(" and bh.momzzpxs = '"+dgmomfgmwallthickness.getMOMZZPXS()+"' ");
            }
        }




        return sql;
    }

    public static StringBuilder findWallThicknessMxDataList(DgMomFgmWallthickness dgmomfgmwallthickness) {
        StringBuilder sql = new StringBuilder(" select      " +
                "      mx.id,      " +
                "      mx.mommommaterial,      " +
                "      mx.momwj,      " +
                "      mx.mombh,      " +
                "      mx.momgg,      " +
                "      mx.momcjbl,      " +
                "      mx.momcjgs,      " +
                "      mx.parentid,      " +
                "      mx.momcreateedit_createdby,      " +
                "      to_char(mx.momcreateedit_createdon,'yyyy-mm-dd hh24:mi:ss' ) as momcreatetime,mx.JCSX,mx.JCXX,mx.BCZ,mx.MOMJOBNUMBER,mx.MOMPARTSDRAWINGNUMBER       " +
                " from      " +
                "      dgmomptdgmomglfgmwallthicknemx mx       " +
                " where      " +
                "      mx.momdatastate = '0'  " +
                " and mx.parentid = '"+dgmomfgmwallthickness.getID()+"'  ");
        return sql;
    }

    public static StringBuilder deleteZBSql(String id) {
        StringBuilder sql = new StringBuilder(" delete from " +
                " dgmomptdgmomglfgmwallthickness where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder deleteMXSql(String id) {
        StringBuilder sql = new StringBuilder(" delete from " +
                " dgmomptdgmomglfgmwallthicknemx where parentid = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder deleteUpdateZBSql(String id) {
        StringBuilder sql = new StringBuilder(" update  " +
                " dgmomptdgmomglfgmwallthickness set momdatastate = '1'  where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder deleteUpdateMXSql(String id) {
        StringBuilder sql = new StringBuilder(" update  " +
                " dgmomptdgmomglfgmwallthicknemx set momdatastate = '1' where parentid = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder deleteUpdateMXSql111(String id) {
        StringBuilder sql = new StringBuilder(" update  " +
                " dgmomptdgmomglfgmwallthicknemx set momdatastate = '1' " +
                " where id in ("+StringUtils.conversionDataForIn(id)+")  ");
        return sql;
    }

    public static StringBuilder findToDoWallThicknessXBKSql(DgMomZzmKc dgmomzzmkc) {
//        StringBuilder sql = new StringBuilder(" select  " +
//                "  xbk.id,  " +
//                "  xbk.momcomponentdrawingno mompartsdrawingnumber,  " +
//                "  xbk.momjobnumber,  " +
//                "  xbk.mompartdrawingnumber momcomponentdrawingno,  " +
//                "  xbk.mombatchno,  " +
//                "  to_char(xbk.momcreateedit_createdon,'yyyy-mm-dd hh24:mi:ss' ) as momcreateeditcreatedon," +
//                "  nvl(xbk.momby7,'0') momby7,model.FACSTANDARDNAME   " +
//                " from  " +
//                "  dgmomptdgmomglljejkglxbk xbk   " +
//                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON ( scgl.MOMJOBNUMBER = xbk.momjobnumber AND scgl.MOMPARTSDRAWINGNUMBER = xbk.momcomponentdrawingno ) "+
//                "  LEFT JOIN DGMOMPTQCPROJECTMODEL model ON model.id = scgl.QCPROJECTMODELID  "+
//                " where  " +
//                "  xbk.momdatastate = '0' and xbk.mommaterialform = '2'  " +
//                "  and xbk.momcomponentdrawingno is not null  " +
//                "  and xbk.mompartdrawingnumber is not null  " +
//                "  and xbk.momcreateedit_createdon is not null ");

        StringBuilder sql = new StringBuilder("  WITH pzxxlist AS (  " +
                "   SELECT  " +
                "      bjlx.momparttype,  " +
                "      process.momprocesscode,  " +
                "      process.momprocessname,  " +
                "      bh.MOMZZPXS   " +
                "   FROM  " +
                "      dgmomptdgmomglfgmwallthickness bh  " +
                "      LEFT JOIN dgmomptgcjmsymgcgl cj ON cj.id = bh.momcjid  " +
                "      LEFT JOIN dgmomptdgfgmparttype bjlx ON bjlx.id = bh.mombjlxid  " +
                "      LEFT JOIN dgmomptdgyjystandardprocess process ON process.id = bh.momgxxxid   " +
                "   WHERE  " +
                "      bh.momdatastate = '0'   " +
                "      AND cj.momfactoryname_chs = '102蛇形管分厂'   " +
                "      AND bh.momjcle = '0'   " +
                "   )   " +
                "   SELECT  " +
                "   xbk.id,  " +
                "   xbk.momcomponentdrawingno mompartsdrawingnumber,  " +
                "   xbk.momjobnumber,  " +
                "   xbk.mompartdrawingnumber momcomponentdrawingno,  " +
                "   xbk.mombatchno,  " +
                "   to_char( xbk.momcreateedit_createdon, 'yyyy-mm-dd hh24:mi:ss' ) AS momcreateeditcreatedon,  " +
                "   nvl( xbk.momby7, '0' ) momby7,xbk.momby19,  " +
                "   model.FACSTANDARDNAME   " +
                "FROM  " +
                "   dgmomptdgmomglljejkglxbk xbk  " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON ( scgl.MOMJOBNUMBER = xbk.momjobnumber AND scgl.MOMPARTSDRAWINGNUMBER = xbk.momcomponentdrawingno )  " +
                "   LEFT JOIN DGMOMPTQCPROJECTMODEL model ON model.id = scgl.QCPROJECTMODELID  " +
                "   LEFT JOIN pzxxlist pzxx ON ( pzxx.momparttype = scgl.PARTQUALITYTYPE AND xbk.MOMMATERIALFORM = pzxx.MOMZZPXS )   " +
                "WHERE  " +
                "   xbk.momdatastate = '0'   " +
                "   AND xbk.mommaterialform = '2'   " +
                "   AND xbk.momcomponentdrawingno IS NOT NULL   " +
                "   AND xbk.mompartdrawingnumber IS NOT NULL   " +
                "   AND xbk.momcreateedit_createdon IS NOT NULL   " +
                //"   AND nvl( xbk.momby7, '0' ) = '1'   " +
                "   AND scgl.HASDELETED = '0'   " +
                "   AND pzxx.momparttype IS NOT NULL  ");

        //条件过滤
        if(dgmomzzmkc != null){

            sql.append(" and scgl.MOMWORKSHOPLD in ("+dgmomzzmkc.getPRIVILEGE()+") ");

            //工号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMJOBNUMBER())){
                sql.append(" and  xbk.momjobnumber = '"+dgmomzzmkc.getMOMJOBNUMBER()+"' ");
            }
            //部件号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMPARTSDRAWINGNUMBER())){
                sql.append(" and  xbk.momcomponentdrawingno = '"+dgmomzzmkc.getMOMPARTSDRAWINGNUMBER()+"' ");
            }
            //零件号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMCOMPONENTDRAWINGNO())){
                sql.append(" and  xbk.mompartdrawingnumber = '"+dgmomzzmkc.getMOMCOMPONENTDRAWINGNO()+"' ");
            }
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMBY7())){
                sql.append(" and  nvl(xbk.momby7,'0') = '"+dgmomzzmkc.getMOMBY7()+"' ");
            }
            //批次号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMBATCHNO())){
                sql.append(" and  xbk.mombatchno = '"+dgmomzzmkc.getMOMBATCHNO()+"' ");
            }

        }

        return sql;
    }

    public static StringBuilder findToDoWallThicknessXBKSql222(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" WITH pzxxlist AS (    " +
                "    SELECT    " +
                "        bjlx.momparttype,    " +
                "        process.momprocesscode,    " +
                "        process.momprocessname,    " +
                "        bh.MOMZZPXS     " +
                "    FROM    " +
                "        dgmomptdgmomglfgmwallthickness bh    " +
                "        LEFT JOIN dgmomptgcjmsymgcgl cj ON cj.id = bh.momcjid    " +
                "        LEFT JOIN dgmomptdgfgmparttype bjlx ON bjlx.id = bh.mombjlxid    " +
                "        LEFT JOIN dgmomptdgyjystandardprocess process ON process.id = bh.momgxxxid     " +
                "    WHERE    " +
                "        bh.momdatastate = '0'     " +
                "        AND cj.momfactoryname_chs = '102蛇形管分厂'     " +
                "        AND bh.momjcle = '0'     " +
                "    )     " +
                "    SELECT    " +
                "    count(1)    " +
                " FROM    " +
                "    dgmomptdgmomglljejkglxbk xbk    " +
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON ( scgl.MOMJOBNUMBER = xbk.momjobnumber AND scgl.MOMPARTSDRAWINGNUMBER = xbk.momcomponentdrawingno )    " +
                "    LEFT JOIN DGMOMPTQCPROJECTMODEL model ON model.id = scgl.QCPROJECTMODELID    " +
                "    LEFT JOIN pzxxlist pzxx ON ( pzxx.momparttype = scgl.PARTQUALITYTYPE AND xbk.MOMMATERIALFORM = pzxx.MOMZZPXS )     " +
                " WHERE    " +
                "    xbk.momdatastate = '0'     " +
                "    AND xbk.mommaterialform = '2'     " +
                "    AND xbk.momcomponentdrawingno IS NOT NULL     " +
                "    AND xbk.mompartdrawingnumber IS NOT NULL     " +
                "    AND xbk.momcreateedit_createdon IS NOT NULL     " +
                //"    AND nvl( xbk.momby7, '0' ) = '1'     " +
                "    AND scgl.HASDELETED = '0'     " +
                "    AND pzxx.momparttype IS NOT NULL  ");
        if(dgmomzzmkc != null){
            sql.append(" and scgl.MOMWORKSHOPLD in ("+dgmomzzmkc.getPRIVILEGE()+") ");
            //工号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMJOBNUMBER())){
                sql.append(" and  xbk.momjobnumber = '"+dgmomzzmkc.getMOMJOBNUMBER()+"' ");
            }
            //部件号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMPARTSDRAWINGNUMBER())){
                sql.append(" and  xbk.momcomponentdrawingno = '"+dgmomzzmkc.getMOMPARTSDRAWINGNUMBER()+"' ");
            }
            //零件号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMCOMPONENTDRAWINGNO())){
                sql.append(" and  xbk.mompartdrawingnumber = '"+dgmomzzmkc.getMOMCOMPONENTDRAWINGNO()+"' ");
            }
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMBY7())){
                sql.append(" and  nvl(xbk.momby7,'0') = '"+dgmomzzmkc.getMOMBY7()+"' ");
            }
            //批次号
            if(StringUtils.isNotEmpty(dgmomzzmkc.getMOMBATCHNO())){
                sql.append(" and  xbk.mombatchno = '"+dgmomzzmkc.getMOMBATCHNO()+"' ");
            }
        }
        return sql;
    }

    public static StringBuilder yqfindSql(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  yq.id,  " +
                "  gcgl.MOMFACTORYNAME_CHS || '-' || yq.TESTINGINSTRUMNAME || '-' || yq.testinginstrumcode AS testinginstrumcode,  " +
                "  to_char( yq.validityperiod, 'yyyy-mm-dd hh24:mi:ss' ) validityperiod2   " +
                "FROM  " +
                "  dgmomptdgmomglhqyjcyqpz yq  " +
                "  LEFT JOIN DGMOMPTGCJMSYMGCGL gcgl ON gcgl.ID = yq.WORKSHOP   " +
                "WHERE  " +
                "  yq.momdatastate = '0'   " +
                "  AND yq.DETECTIONTYPE = '1'   " +    //壁厚
                "  AND yq.validityperiod >= ( SELECT SYSDATE FROM dual ) ");
        sql.append(" and gcgl.ID in ("+dgmomzzmkc.getPRIVILEGE()+") ");
        return sql;
    }

    public static StringBuilder findMaterialAndSpecificationSQL(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" select   " +
                "   bom.momlevelcode," +
                "   bom.momssbjguid     " +
                " from   " +
                "   dgmomptdgmomglljejkglxbk xbk,   " +
                "   dgmomptdgfgmbom bom,   " +
                "   dgmomptcomponentbatchorder mcob    " +
                " where   " +
                "   xbk.mommaterialform = '2'    " +
                "   and xbk.mombatchproductionorderid = mcob.id    " +
                "   and mcob.componentgid = bom.momcomponentgid    " +
                "   and xbk.id = '"+dgmomzzmkc.getID()+"' AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder findMaterialAndSpecificationSQL2(DgMomZzmKc instance) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT   " +
                "     NVL( czb.MOMMATERIALQUALITY, ccl.mrl ) material,   " +
                "     'φ' || ccl.diameter || '×' || ccl.wallthick specification    " +
                " FROM   " +
                "     dgmomptdgfgmbom bom   " +
                "     LEFT JOIN dgmomptdgfgmcomponent ccl ON ccl.id = bom.momcomponentgid   " +
                "     LEFT JOIN DGMOMPTDGMOMGLHQYCZGL czb ON ccl.mrl = czb.MOMYTHMATERIAL    " +
                " WHERE   " +
                "     bom.momlevelcode LIKE '"+instance.getMOMLEVELCODE()+"%'    " +
                "     AND ccl.wallthick IS NOT NULL    " +
                "     AND ccl.diameter IS NOT NULL    " +
                "     AND bom.momdatastate = '0'    " +
                "     AND bom.momssbjguid = '"+instance.getMOMSSBJGUID()+"' ");
        sql.append(" order by NVL( czb.MOMMATERIALQUALITY, ccl.mrl ),'φ' || ccl.diameter || '×' || ccl.wallthick ");
        return sql;
    }



    public static StringBuilder findMaterialAndSpecificationSQL3(DgMomZzmKc instance) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
                "  czgg.MRL material,  " +
                "  czgg.SPEC specification,  " +
                "  czgg.POSITIVEDEVIATION,  " +
                "  czgg.NEGATIVEDEVIATION   " +
                " FROM  " +
                "  DGMOMPTELBOWWTCONFIG czgg   " +
                " WHERE  " +
                "  czgg.JOBNUMBER = '"+instance.getMOMJOBNUMBER()+"'   " +
                "  AND czgg.PARTSDRAWINGNUMBER = '"+instance.getMOMPARTSDRAWINGNUMBER()+"'  ");
        return sql;
    }

    public static StringBuilder saveWallThicknessResultSQL(DgMomFgmWallthickneRecords dgMomFgmWallthickneRecords) {
        StringBuilder sql = new StringBuilder("insert into" +
                " dgmomptfgmwallthicknerecords (" +
                " ID,MATERIAL,SPECIFICATION,DATA1,DATA2,CHECKRESULT,ZZPID,YQID," +
                " MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MOMDATASTATE,JSYQSX,JSYQXX,HFBM,CHECKDATE) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateXBKsql(String zzpid,String checkdate) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglljejkglxbk " +
                " set momby7 = '1'," +
                " momby19 = '"+checkdate+"' where id = '"+zzpid+"' ");
        return sql;
    }

    public static StringBuilder findWallThicknessResultSql(DgMomFgmWallthickneRecords dgmomfgmwallthicknerecords) {
        StringBuilder sql = new StringBuilder(" select      " +
                "        jcjl.id,      " +
                "        jcjl.material,      " +
                "        jcjl.specification,      " +
                "        jcjl.data1,      " +
                "        jcjl.data2,      " +
                "        jcjl.checkresult,      " +
                "        jcjl.zzpid,      " +
                "        jcjl.yqid,      " +
                "        jcjl.momcreateedit_createdby as momcreateeditcreatedby,      " +
                "        to_char(jcjl.momcreateedit_createdon,'yyyy-mm-dd hh24:mi:ss' ) as momcreateeditcreatedon,       " +
                "        yqb.testinginstrumcode,"+
                "        to_char( yqb.validityperiod, 'yyyy-mm-dd hh24:mi:ss' ) validityperiod2, " +
                "        jcjl.JSYQSX,jcjl.JSYQXX,jcjl.HFBM "+
                " from      " +
                "        dgmomptfgmwallthicknerecords jcjl       " +
                "        LEFT JOIN dgmomptdgmomglhqyjcyqpz yqb ON yqb.ID = jcjl.yqid  "+
                " where      " +
                "        jcjl.momdatastate = '0'       " +
                "        and jcjl.zzpid = '"+dgmomfgmwallthicknerecords.getID()+"' ");
        return sql;
    }

    public static StringBuilder findMomJobnumberSQL(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT       " +
                "       xbk.momjobnumber        " +
                " FROM       " +
                "       dgmomptdgmomglljejkglxbk xbk       " +
                "       LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON scgl.MOMJOBNUMBER = xbk.MOMJOBNUMBER AND scgl.MOMPARTSDRAWINGNUMBER = xbk.MOMCOMPONENTDRAWINGNO        " +
                " WHERE       " +
                "       xbk.momdatastate = '0'        " +
                "       AND xbk.mommaterialform = '2'        " +
                "       AND xbk.momcomponentdrawingno IS NOT NULL        " +
                "       AND xbk.mompartdrawingnumber IS NOT NULL        " +
                "       AND xbk.momcreateedit_createdon IS NOT NULL        " +
                "       AND scgl.MOMWORKSHOPLD IS NOT NULL ");

        sql.append(" and scgl.MOMWORKSHOPLD in ("+dgmomzzmkc.getPRIVILEGE()+") ");
        return sql;
    }
    public static StringBuilder findMomPartsdrawingnumber(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" select DISTINCT  " +
                "  xbk.momcomponentdrawingno mompartsdrawingnumber  " +
                " from  " +
                "  dgmomptdgmomglljejkglxbk xbk   " +
                " where  " +
                "  xbk.momdatastate = '0' and xbk.mommaterialform = '2'  " +
                "  and xbk.momcomponentdrawingno is not null  " +
                "  and xbk.mompartdrawingnumber is not null  " +
                "  and xbk.momcreateedit_createdon is not null " +
                "  and xbk.momjobnumber = '"+dgmomzzmkc.getMOMJOBNUMBER()+"' ");
        return sql;
    }




    public static StringBuilder findMomJobnumberSQLQX(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  DISTINCT  " +
                "  scgl.MOMJOBNUMBER  " +
                "FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl   " +
                "WHERE  " +
                "  scgl.HASDELETED = '0'   " +
                "  ");
        sql.append(" and scgl.MOMWORKSHOPLD in ("+dgmomzzmkc.getPRIVILEGE()+") ");
        return sql;
    }

    public static StringBuilder findMomPartsdrawingnumberQX(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT   " +
                "   scgl.MOMPARTSDRAWINGNUMBER    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.HASDELETED = '0'    " +
                "  and scgl.momjobnumber = '"+dgmomzzmkc.getMOMJOBNUMBER()+"' ");
        return sql;
    }




    public static StringBuilder findMomcomponentdrawingno(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" select DISTINCT  " +
                "  xbk.mompartdrawingnumber momcomponentdrawingno  " +
                " from  " +
                "  dgmomptdgmomglljejkglxbk xbk   " +
                " where  " +
                "  xbk.momdatastate = '0' and xbk.mommaterialform = '2'  " +
                "  and xbk.momcomponentdrawingno is not null  " +
                "  and xbk.mompartdrawingnumber is not null  " +
                "  and xbk.momcreateedit_createdon is not null " +
                "  and xbk.momjobnumber = '"+dgmomzzmkc.getMOMJOBNUMBER()+"' " +
                "  and  xbk.momcomponentdrawingno = '"+dgmomzzmkc.getMOMPARTSDRAWINGNUMBER()+"' ");
        return sql;
    }

    public static StringBuilder pfbInfoListSql(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" SELECT      " +
                "      aaa.MOMJOBNUMBER,      " +
                "      aaa.MOMPARTDRAWINGNO as MOMPARTSDRAWINGNUMBER,      " +
                "      aaa.MOMMATERIAL,      " +
                "      aaa.MOMSPECIFICATION,      " +
                "      SUM( MOMROOTNUMBER ) AS MOMROOTNUMBER       " +
                "FROM      " +
                "      (      " +
                "      SELECT      " +
                "            PFB.ID,      " +
                "            PFB.MOMJOBNUMBER,      " +
                "            PFB.MOMPARTDRAWINGNO,      " +
                "            mx.MOMMATERIAL,      " +
                "            mx.MOMSPECIFICATION,      " +
                "            max( PFB.MOMROOTNUMBER ) MOMROOTNUMBER       " +
                "      FROM      " +
                "            DGMOMPTDGMOMGLLXWLGLLJPFB PFB      " +
                "            LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON PFB.ID = mx.PARENTID       " +
                "      WHERE      " +
                "            PFB.MOMDATASTATE = '0'       " +
                "            AND PFB.MOMJOBNUMBER = '"+dgmomzzmkc.getMOMJOBNUMBER()+"'       " +
                "            AND PFB.MOMPARTDRAWINGNO = '"+dgmomzzmkc.getMOMPARTSDRAWINGNUMBER()+"'       " +
//                "            AND PFB.MOMPLJLBID = ( SELECT pljl.ID FROM DGMOMPTMOMGLLJWLGLPLJLB pljl WHERE " +
//                " pljl.MOMDATASTATE = '0' AND pljl.MOMJOBNUMBER LIKE '%"+dgmomzzmkc.getMOMJOBNUMBER()+"%' AND pljl.MOMCOMPONENTDRAWINGNO LIKE '%"+dgmomzzmkc.getMOMPARTSDRAWINGNUMBER()+"%' )       " +
                "      GROUP BY      " +
                "            PFB.ID,      " +
                "            PFB.MOMJOBNUMBER,      " +
                "            PFB.MOMPARTDRAWINGNO,      " +
                "            mx.MOMMATERIAL,      " +
                "            mx.MOMSPECIFICATION       " +
                "      ) aaa       " +
                " GROUP BY      " +
                "      aaa.MOMJOBNUMBER,      " +
                "      aaa.MOMPARTDRAWINGNO,      " +
                "      aaa.MOMMATERIAL,      " +
                "      aaa.MOMSPECIFICATION ");
        return sql;
    }


    public static StringBuilder findYjBhInfo(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   count( bhjcjl.ID ) yjnumber   " +
                "FROM  " +
                "   DGMOMPTFGMWALLTHICKNERECORDS bhjcjl  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON bhjcjl.ZZPID = xbk.ID   " +
                "WHERE  " +
                "   bhjcjl.MOMDATASTATE = '0'   " +
                "   AND xbk.MOMDATASTATE = '0'   " +
                "   AND xbk.MOMJOBNUMBER = '"+dgMomZzmKc.getMOMJOBNUMBER()+"'   " +
                "   AND xbk.MOMCOMPONENTDRAWINGNO = '"+dgMomZzmKc.getMOMPARTSDRAWINGNUMBER()+"'   " +
                "   AND bhjcjl.MATERIAL = '"+dgMomZzmKc.getMOMMATERIAL()+"'   " +
                "   AND bhjcjl.SPECIFICATION = '"+dgMomZzmKc.getMOMSPECIFICATION()+"'  ");
        return sql;
    }

    public static StringBuilder findPzZb(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    bhjc.ID    " +
                " FROM    " +
                "    DGMOMPTDGMOMGLFGMWALLTHICKNESS bhjc    " +
                "    LEFT JOIN DGMOMPTGCJMSYMGCGL gcgl ON bhjc.MOMCJID = gcgl.ID     " +
                " WHERE    " +
                "    gcgl.MOMFACTORYNAME_CHS LIKE '%102蛇形管分厂%'     " +
                "    AND bhjc.MOMDATASTATE = '0'     " +
                "    AND bhjc.MOMJCLE = '0'     " +
                "    AND bhjc.MOMZZPXS = '2'     " +
                "    AND bhjc.MOMBJLXID = (    " +
                "    SELECT    " +
                "        pattype.ID     " +
                "    FROM    " +
                "        DGMOMPTDGMOMGLCLFSCGL scgl    " +
                "        LEFT JOIN DGMOMPTDGFGMPARTTYPE pattype ON scgl.PARTQUALITYTYPE = pattype.MOMPARTTYPE    " +
                "        LEFT JOIN DGMOMPTGCJMSYMGCGL gcgl ON pattype.MOMWORKSHOP = gcgl.ID     " +
                "    WHERE    " +
                "        scgl.MOMPARTSDRAWINGNUMBER = '"+dgMomZzmKc.getMOMPARTSDRAWINGNUMBER()+"'     " +
                "        AND scgl.MOMJOBNUMBER = '"+dgMomZzmKc.getMOMJOBNUMBER()+"'     " +
                "        AND scgl.HASDELETED = '0'     " +
                "    AND gcgl.MOMFACTORYNAME_CHS LIKE '%102蛇形管分厂%'     " +
                "    ) ");
        return sql;
    }

    public static StringBuilder findPzMb(String id, DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     mx.ID,     " +
                "     mx.MOMCJBL,     " +
                "     mx.MOMCJGS      " +
                " FROM     " +
                "     DGMOMPTDGMOMGLFGMWALLTHICKNEMX mx      " +
                " WHERE     " +
                "     PARENTID = '"+id+"'      " +
                "");
        if(dgMomZzmKc != null){
            sql.append(" AND mx.MOMMOMMATERIAL = '"+dgMomZzmKc.getMOMMATERIAL()+"' ");
            sql.append(" AND mx.MOMGG = '"+dgMomZzmKc.getMOMSPECIFICATION()+"' ");
        }else{
            sql.append(" AND mx.MOMMOMMATERIAL is null ");
            sql.append(" AND mx.MOMGG  is null  ");
        }
        return sql;
    }


    public static StringBuilder updateXBKJCsql(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder(" UPDATE dgmomptdgmomglljejkglxbk       " +
                " SET momby7 = '1'       " +
                " WHERE      " +
                "      MOMDATASTATE = '0'       " +
                "      AND MOMJOBNUMBER = '"+dgmomzzmkc.getMOMJOBNUMBER()+"'       " +
                "      AND MOMCOMPONENTDRAWINGNO = '"+dgmomzzmkc.getMOMPARTSDRAWINGNUMBER()+"' ");
        return sql;
    }

    public static StringBuilder updateScglState(DgMomZzmKc dgmomzzmkc) {
        StringBuilder sql = new StringBuilder("  UPDATE DGMOMPTDGMOMGLCLFSCGL       " +
                " SET momby18 = '1'       " +
                " WHERE      " +
                "      HASDELETED = '0'       " +
                "      AND MOMJOBNUMBER = '"+dgmomzzmkc.getMOMJOBNUMBER()+"'       " +
                "      AND MOMPARTSDRAWINGNUMBER = '"+dgmomzzmkc.getMOMPARTSDRAWINGNUMBER()+"' ");
        return sql;
    }


}
