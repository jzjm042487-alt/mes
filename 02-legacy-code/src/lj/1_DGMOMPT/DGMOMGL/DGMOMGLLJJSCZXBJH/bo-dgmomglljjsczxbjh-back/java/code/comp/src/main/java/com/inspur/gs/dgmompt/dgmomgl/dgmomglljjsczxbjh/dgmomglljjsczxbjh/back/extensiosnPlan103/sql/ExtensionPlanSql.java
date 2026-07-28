package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.sql;





import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

import java.lang.reflect.Field;

public enum ExtensionPlanSql {
    /**
     * 查询开始时间sql
     */
    getStartTime("SELECT DISTINCT " +
            " substr( MOMPROJECTPLAN, 0, 7 )  PLANTIME " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL  " +
            " WHERE  " +
            " HASDELETED='0' " +
            " AND MOMWORKSHOPLD in("+ LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId()+")"+
            "GROUP BY " +
            " MOMPROJECTPLAN  " +
            "ORDER BY " +
            " PLANTIME ASC "),

    getxfStatus("select  " +
            "       case " +
            "           when llhk = 0 then '请联系技术组进行焊缝生成' " +
            "           when jmhk = 0 then '请联系质量部进行焊缝建模' " +
            "           when ldhk > llhk then '请联系技术组做料单升版后的焊缝生成' " +
            "           when llhk > jmhk then '请联系质量部做料单升版后的焊缝建模' " +
            "           when  llhk = jmhk then '该部件机焊任务满足下发条件' " +
            "           else '未知异常，请联系系统管理员' " +
            "           end as momxfstatus " +
            "from (((select 0 as hft, COUNT(hfmx.id) qty " +
            "        from DGMOMPTDGMOMGLCLFSCGL scgl, " +
            "             DGMOMPTDGMOMGLLXHFB hfb, " +
            "             DGMOMPTDGMOMGLLXHFMXB hfmx " +
            "        where scgl.ID = ? " +
            "          and scgl.HASDELETED = '0' " +
            "          and hfb.MOMDATASTATE = '0' " +
            "          and hfmx.MOMDATASTATE = '0' " +
            "          and scgl.ID = hfb.MOMPARTORDERPLANID " +
            "          and hfb.ID = hfmx.PARENTID) " +
            "       union all " +
            "       (select 1 as hft, COUNT(mqt.id) qty " +
            "        from DGMOMPTDGMOMGLCLFSCGL scgl, " +
            "             DGMOMPTDGMOMGLLXHFB hfb, " +
            "             DGMOMPTDGMOMGLLXHFMXB hfmx, " +
            "             DGMOMPTWELDQCTASK mqt " +
            "        where scgl.ID = ? " +
            "          and scgl.HASDELETED = '0' " +
            "          and hfb.MOMDATASTATE = '0' " +
            "          and hfmx.MOMDATASTATE = '0' " +
            "          and scgl.ID = hfb.MOMPARTORDERPLANID " +
            "          and hfb.ID = hfmx.PARENTID " +
            "          and mqt.WELDDETAILID = hfmx.ID) " +
            "       union all " +
            "       (select 2 as                    hft, " +
            "               sum(ldsj.MOMCUTTINGQTY) qty " +
            "        from DGMOMPTDGMOMGLCLFSCGL scgl, " +
            "             DGMOMPTMOMGLLJWLGLPLJLB pljl, " +
            "             DGMOMPTDGMOMGLLJJWLGLLDSJB ldsj " +
            "        where scgl.ID = pljl.MOMPRODUCTIONORDERID " +
            "          and pljl.ID = ldsj.MOMPLJLBID " +
            "          and scgl.HASDELETED = '0' " +
            "          and pljl.MOMDATASTATE = '0' " +
            "          and ldsj.MOMLEFTWELD is not null " +
            "          and scgl.ID = ?)) PIVOT ( sum(qty) FOR hft IN ( '0' llhk, '1' jmhk,'2' ldhk) )) "),
    /**
     * 查询首页信息sql
     */
    getHomePage("SELECT " +
            " id, " +
            " MOMJOBNUMBER JOBNUMBER, " +
            " MOMPARTSDRAWINGNUMBER PARTDRAWINGNO, " +
            " MOMPARTSDRAWINGNAME PARTDRAWINGNAME, " +
            " MOMPROJECTPLAN PLANTIME, " +
            " MomMachineWeldType, " +
            " sum( MOMROOTNUMBER ) planqty," +
            " MOMWORKSHOPLD  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " gl.id, " +
            " gl.MOMJOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER, " +
            " MOMPARTSDRAWINGNAME, " +
            " MOMPROJECTPLAN, " +
            " pf.MOMROOTNUMBER MOMROOTNUMBER, " +
            " pf.MOMMACHINEWELDINGOUTPUT, " +
            " pf.MOMNONUMBER, " +
            " pf.MOMCOMPONENTDRAWINGNO, " +
            " CASE " +
            " pfmx.MOMLEFTWELD  " +
            " WHEN '机焊' THEN " +
            " '0' ELSE '1'  " +
            " END MomMachineWeldType, " +
            " pfmx.MOMLEFTWELD MOMLEFTWELD," +
            " GL.MOMWORKSHOPLD  " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL gl " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON pl.MOMPRODUCTIONORDERID LIKE '%' || gl.id || '%' " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pl.id = pf.mompljlbid " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx ON pf.id = pfmx.PARENTID  " +
            "WHERE " +
            " gc.id = gl.PRODUCTIONWORKSHOP  " +
            " AND gc.MOMFACTORYNAME_CHS LIKE '%103%'  " +
            " AND pf.MOMDATASTATE = '0'  " +
            " AND pfmx.MOMLEFTWELD IS NOT NULL  " +
            " AND gl.HASDELETED = '0' " +
            " ) gl  " +
            "WHERE " +
            " 1=1 "),
    /**
     * 下发量以及完成量
     */
    getHomePageQty("SELECT " +
            " SUM( planqty ) HASDISPQTY, " +
            " SUM( endqty ) COMPLETEQTY  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " jcjh.MOMPARTID id, " +
            " CASE " +
            " nvl( jcjh.MOMMACHINEWELDTYPE, '0' )  " +
            " WHEN '1' THEN " +
            " '1' ELSE '0'  " +
            " END MOMMACHINEWELDTYPE, " +
            " MOMPLANQUANTITY * NVL( MOMONEWELDJUNCTION, 0 ) planqty, " +
            " NVL( MOMCOMPLETEQUANTITY, 0 ) * NVL( MOMONEWELDJUNCTION, 0 ) endqty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJSCZXJCBJH jcjh  " +
            "WHERE " +
            " jcjh.MOMPARTID = ?  " +
            " AND jcjh.MOMDATASTATE = '0'  " +
            " )  " +
            "WHERE " +
            " MOMMACHINEWELDTYPE = ?"),
    /**
     * 查询明细信息sql
     */
    getDetail(" SELECT DISTINCT" +
            " gl.MOMJOBNUMBER JOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER PARTDRAWINGNO, " +
            " pfzb.id PFID, " +
            " pfzb.MomComponentDrawingNo COMPDRAWINGNO, " +
            " pfzb.MomNONumber TUBECOILNO, " +
            " pfzb.MomRootNumber REQUIREMENT," +
            " pfzb.MOMMACHINEWELDINGOUTPUT," +
            " mco.id  lid " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pfzb " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON pfzb.MOMPRODUCTIONORDERID = gl.id " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER mco ON gl.MOMJOBNUMBER = mco.JOBNUMBER  " +
            " AND mco.PARTSDRAWINGNUMBER = gl.MOMPARTSDRAWINGNUMBER  " +
            " AND pfzb.MOMCOMPONENTDRAWINGNO = mco.COMPONENTDRAWINGNUMBER " +
            " AND  mco.pfid like '%'||pfzb.ID||'%' " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx ON pfzb.id = pfmx.PARENTID " +
            "WHERE " +
            "  mco.LJLB = '管圈'  " +
            " AND mco.BOMID IS NULL  " +
            " AND pfzb.momdatastate='0'"
    ),
    selectCompQty("select sum(MOMCOMPLETEQUANTITY) COMPLETEQTY from DGMOMPTDGMOMGLLJSCZXJCBJH where momspellingid=? and MomIsFullTurn='1' "),
    /**
     * 拼法sql
     */
    getSpelling("SELECT " +
            " pf.id," +
            " pf.MOMJOBNUMBER JOBNUMBER," +
            " pf.MOMPARTDRAWINGNO PARTDRAWINGNO," +
            " pf.MOMCOMPONENTDRAWINGNO COMPDRAWINGNO," +
            " to_char(mx.MOMLENGTH) LENGTH, " +
            " mx.MOMSERIALNUMBER NO, " +
            " mx.MOMSERIALNUMBER MOMBY10, " +
            " mx.MOMMATERIAL MATERIAL, " +
            " mx.MOMSPECIFICATION SPECIFICATIONS, " +
            " mx.MOMLEFTWELD, " +
            " mx.MOMRIGHTWELD, " +
            " mx.MOMBENDNUMBER," +
            " mx.MomLeftChamfer," +
            " mx.MomRightChamfer," +
            " CONCAT(CONCAT(mx.MomLeftChamfer,mx.MomLength),mx.MomRightChamfer) SPELLINGFORM," +
            " pf.MOMROOTNUMBER PLANQTY " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.id = mx.PARENTID  " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'  "),
    /**
     * 获取派工数量
     */
    getDisQty("select sum(MOMPLANQUANTITY)  from DGMOMPTDGMOMGLLJSCZXJCBJH where MOMSPELLINGID=? AND momby9 LIKE '%' || ? || '%' and MomMachineWeldType=? and momdatastate='0'" +
            " AND ( " +
            "  SUBSTR( MOMNOS, INSTR( MOMNOS, '(' ) + 1, INSTR( MOMNOS, ')' ) - INSTR( MOMNOS, '(' ) - 1 ) NOT LIKE '%' || ? || '%'  " +
            " OR SUBSTR( MOMNOS, INSTR( MOMNOS, '(' ) + 1, INSTR( MOMNOS, ')' ) - INSTR( MOMNOS, '(' ) - 1 ) IS NULL  " +
            " )"),
    /**
     * 获取派工数量以及momby9字段
     */
    getDisQtyAndMomby9("select MOMBY9 MOMNOS,MOMPLANQUANTITY qty,momby1 momtype from DGMOMPTDGMOMGLLJSCZXJCBJH where MOMSPELLINGID=?  and MomMachineWeldType=? and momdatastate='0'" +
            " AND ( " +
            "  SUBSTR( MOMNOS, INSTR( MOMNOS, '(' ) + 1, INSTR( MOMNOS, ')' ) - INSTR( MOMNOS, '(' ) - 1 ) NOT LIKE '%' || ? || '%'  " +
            " OR SUBSTR( MOMNOS, INSTR( MOMNOS, '(' ) + 1, INSTR( MOMNOS, ')' ) - INSTR( MOMNOS, '(' ) - 1 ) IS NULL  " +
            " )   "),
    /**
     * 设备查询sql
     */
    getDevice("SELECT " +
            " nt.id, " +
            " MOMLINENAME MOMEQUIPMENTNAME  " +
            "FROM " +
            " DGMOMPTDGYJYLINEMANAGEMENT nt  " +
            " LEFT JOIN DGMOMPTGCJMHQYGZZXGL gzzx on nt.MOMWORKCENTERNAME=gzzx.id " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON   gzzx.MOMASSOCIATEDFACTORY=gc.id " +
            "WHERE " +
            " nt.MOMLINENAME LIKE '%对接%' " +
            " and nt.MOMDATASTATE='0' " +
            " and gc.MOMDATASTATE = '0' " +
            " and gzzx.MOMDATASTATE='0' " +
            " AND gc.MOMFACTORYNAME_CHS LIKE '%103%'"),
    /**
     * 工作中心下拉sql
     */
    getWorkCenter(" SELECT " +
            " gzzx.id," +
            " gzzx.MOMWORKCENTERNAME  WORKCENTERNAME " +
            "FROM " +
            " DGMOMPTDGYJYLINEMANAGEMENT nt, " +
            " DGMOMPTGCJMHQYGZZXGL gzzx " +
            "WHERE " +
            " nt.MOMWORKCENTERNAME = gzzx.id  " +
            " AND nt.MOMLINENAME LIKE '102%焊%'"),
    /**
     * 获取连续管段的材质规格
     */
    getSpeAndMatSql("SELECT " +
            "LISTAGG ( to_char( MOMLENGTH ), '+' ) WITHIN GROUP ( ORDER BY MOMSERIALNUMBER )   LENGTH," +
            "LISTAGG ( to_char( MOMMATERIAL ), ',' ) WITHIN GROUP ( ORDER BY MOMSERIALNUMBER )  MATERIAL, " +
            "LISTAGG ( to_char( MOMSPECIFICATION ), ',' ) WITHIN GROUP ( ORDER BY MOMSERIALNUMBER )  SPECIFICATIONS " +
            "FROM " +
            "( " +
            "SELECT " +
            " mx.MOMLENGTH, " +
            " mx.MOMMATERIAL, " +
            " mx.MOMSPECIFICATION," +
            " mx.MOMSERIALNUMBER " +
            " FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.id = mx.PARENTID  " +
            "WHERE " +
            " mx.MOMDATASTATE = '0' " +
            " AND pf.id=? " +
            " AND instr(?,mx.MOMSERIALNUMBER)>0 " +
            " )"),
    /**
     * 获取左焊口
     */
    getHanKouSql("SELECT " +
            " mx.MOMLEFTWELD, " +
            " mx.MOMRIGHTWELD " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.id = mx.PARENTID  " +
            "WHERE " +
            " mx.MOMDATASTATE = '0' " +
            " AND pf.id=? " +
            " AND mx.MOMSERIALNUMBER=? "),
    /**
     * 获取计划中的连续管段数据
     */
    getJHData("SELECT " +
            " pf.id," +
            " pf.MOMJOBNUMBER JOBNUMBER," +
            " pf.MOMPARTDRAWINGNO PARTDRAWINGNO," +
            " pf.MOMCOMPONENTDRAWINGNO COMPDRAWINGNO," +
            " JH.MOMNOS NOS," +
            " JH.MOMBY10, " +
            " JH.MOMSPELLINGDETAIL SPELLINGFORM," +
            " pf.MOMROOTNUMBER PLANQTY," +
            " sum(JH.MOMPLANQUANTITY) HASDISPATCHEDQTY " +
            "FROM " +
            "  DGMOMPTDGMOMGLLXWLGLLJPFB pf  " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH JH ON JH.MOMSPELLINGID = pf.id " +
            "WHERE " +
            " JH.MOMDATASTATE = '0' " +
            " and JH.MOMISFULLTURN!='1' "),
    getNos("SELECT  " +
            "  LISTAGG ( to_char( mx.MomSerialNumber ), '+' ) WITHIN GROUP ( ORDER BY pf.id, to_number(mx.MomSerialNumber) ) NOS   " +
            "FROM  " +
            "  DGMOMPTDGMOMGLLXWLGLLJPFB pf  " +
            "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.MOMDATASTATE = '0'   " +
            "WHERE  " +
            "  pf.id = mx.parentid   " +
            "  AND pf.id = ?   " +
            "GROUP BY  " +
            "  pf.id "  ),
    getGYDQty(" " +
//            "SELECT DISTINCT " +
//            " id, " +
//            " JOBNUMBER, " +
//            " PARTDRAWINGNO, " +
//            " COMPDRAWINGNO, " +
//            " NOS, " +
//            " PLANQTY " +
//            " LISTAGG ( SPELLINGFORM, '+' ) WITHIN GROUP ( ORDER BY nos,MOMSERIALNUMBER ) SPELLINGFORM, " +
//            " LISTAGG ( to_char( MOMLENGTH ), '+' ) WITHIN GROUP ( ORDER BY MOMSERIALNUMBER ) LENGTH, " +
//            " LISTAGG ( to_char( MOMMATERIAL ), ',' ) WITHIN GROUP ( ORDER BY MOMSERIALNUMBER ) MATERIAL, " +
//            " LISTAGG ( to_char( MOMSPECIFICATION ), ',' ) WITHIN GROUP ( ORDER BY MOMSERIALNUMBER ) SPECIFICATIONS " +
//            " HASDISPATCHEDQTY  " +
//            " FROM " +
//            " ( " +
//            " SELECT DISTINCT " +
//            " id, " +
//            " JOBNUMBER, " +
//            " PARTDRAWINGNO, " +
//            " COMPDRAWINGNO, " +
//            " NOS, " +
//            " PLANQTY " +
//            " SPELLINGFORM, " +
//            " MOMLENGTH, " +
//            " MOMMATERIAL, " +
//            " MOMSPECIFICATION, " +
//            " MomSerialNumber  " +
//            " FROM " +
//            " ( " +
            " SELECT " +
            "  pf.id, " +
            "  pf.MOMJOBNUMBER JOBNUMBER, " +
            "  pf.MOMPARTDRAWINGNO PARTDRAWINGNO, " +
            "  pf.MOMCOMPONENTDRAWINGNO COMPDRAWINGNO, " +
            "  mx.MomNos NOS, " +
            "  pf.MOMROOTNUMBER PLANQTY " +
//            "  CONCAT( CONCAT( pfmx.MomLeftChamfer, pfmx.MomLength ), pfmx.MomRightChamfer ) SPELLINGFORM, " +
//            "  pfmx.MOMLENGTH, " +
//            "  pfmx.MOMMATERIAL, " +
//            "  pfmx.MOMSPECIFICATION, " +
//            "  pfmx.MomSerialNumber  " +
            " FROM " +
            "  DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJJGYDBMX mx ON mx.MOMDATASTATE = '0' " +
//            "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx ON pfmx.MOMDATASTATE = '0'  " +
//            "  LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jh on jh.momspellingid=pf.id " +
            " WHERE " +
            "  pf.MOMDATASTATE = '0'  " +
            "  AND mx.MomSpellingId = pf.id  " +
            "  AND pf.id = ?  "
//            "  AND pf.id = pfmx.PARENTID  "
//            "  AND mx.MOMNOS LIKE '%' || pfmx.MomSerialNumber || '%' " +
//            " ORDER BY " +
//            "  pfmx.MomSerialNumber  "
//            +
//            " )  " +
//            " )  "
//            " GROUP BY " +
//            " id, " +
//            " JOBNUMBER, " +
//            " PARTDRAWINGNO, " +
//            " COMPDRAWINGNO, " +
//            " NOS, " +
//            " PLANQTY "
    ),
    getSpe("select " +
            "  CONCAT( CONCAT( pfmx.MomLeftChamfer, pfmx.MomLength ), pfmx.MomRightChamfer ) SPELLINGFORM, " +
            "  to_char(pfmx.MOMLENGTH) LENGTH, " +
            "  pfmx.MOMMATERIAL MATERIAL, " +
            "  pfmx.MOMSPECIFICATION SPECIFICATIONS" +
            " from "+
            "  DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx ON pfmx.MOMDATASTATE = '0'  " +
            " WHERE " +
            "  pf.MOMDATASTATE = '0'  " +
//            "  AND mx.MomSpellingId = pf.id  " +
            "  AND pf.id = ?  " +
            "  AND pf.id = pfmx.PARENTID  " +
            "  AND  pfmx.MomSerialNumber =? "
    ),
    getGYDQtyByNos("SELECT  " +
            "  sum( MomPlanQuantity ) HASDISPATCHEDQTY   " +
            "FROM  " +
            "  DGMOMPTDGMOMGLLJSCZXJCBJH jh  " +
            "  LEFT JOIN  " +
            "  DGMOMPTDGMOMGLLJJGYDBMX mx  on PARENTID=(SELECT parentid from DGMOMPTDGMOMGLLJJGYDBMX where MomSpellingId=? and momnos=?)  " +
            "WHERE  " +
            "  jh.MomSpellingId =mx.MomSpellingId   " +
            "  AND jh.momby10 like '%'||mx.momnos||'%'   " +
            "  AND jh.momdatastate = '0' "),
    getGYD("SELECT " +
            " pf.id, " +
            " mx.MOMSERIALNUMBER NO, " +
            " CONCAT(CONCAT(CONCAT( CONCAT(mx.MOMMATERIAL, CONCAT(mx.MOMSPECIFICATION, CONCAT( mx.MomLeftChamfer, mx.MomLength ))), mx.MomRightChamfer ), mx.MOMLEFTWELD), mx.MOMRIGHTWELD) SPELLINGFORM ," +
            "CONCAT(CONCAT(CONCAT( CONCAT(mx.MOMMATERIAL, CONCAT(mx.MOMSPECIFICATION, CONCAT( mx.MomRightChamfer, mx.MomLength ))), mx.MomLeftChamfer ), mx.MOMRIGHTWELD), mx.MOMLEFTWELD) SPELLINGFORMR " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.id = mx.PARENTID   " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'" +
            " and pf.MOMPLJLBID=(SELECT MOMPLJLBID from DGMOMPTDGMOMGLLXWLGLLJPFB WHERE ID=?) " +
            " ORDER BY id,to_number(MOMSERIALNUMBER) " +
            " "),
    getGYDData("SELECT " +
            " CONCAT(CONCAT(CONCAT( CONCAT(mx.MOMMATERIAL, CONCAT(mx.MOMSPECIFICATION, CONCAT( mx.MomLeftChamfer, mx.MomLength ))), mx.MomRightChamfer ), mx.MOMLEFTWELD), mx.MOMRIGHTWELD) SPELLINGFORM " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.id = mx.PARENTID   " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'" +
            " and pf.id=? " +
            " and mx.MOMSERIALNUMBER=? " +
            " "),
    selectGYD("SELECT " +
            " id  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDB  " +
            "WHERE " +
            " id in (select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND MOMDATASTATE = '0'  " ),
    updateXBKById("update DGMOMPTDGMOMGLLJEJKGLXBK  set MOMTUBECOILTOPCODE=?,MOMTUBECOILTAILCODE=? where id=?"),
    updateXBKById1("update DGMOMPTDGMOMGLLJEJKGLXBK  set MOMBY3=MOMBY3||?,MOMTUBECOILTAILCODE=? where id=?"),
    selectDataByCode("SELECT " +
            " id, " +
            " MOMJOBNUMBER jobnumber, " +
            " MOMCOMPONENTDRAWINGNO partno, " +
            " MOMPARTDRAWINGNUMBER compno, " +
            " MomMaterialForm FORM, " +
            " MOMTUBECOILTOPCODE headcode, " +
            " MOMTUBECOILTAILCODE tailcode  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " ( MomTubeCoilTopCode =? OR MOMTUBECOILTAILCODE =? )  " +
            " AND MOMDATASTATE = '0'  " +
            " AND MOMNUMBER >0"),
    selectGYDMX("SELECT " +
            " MomSpellingId id," +
            " MomNos nos  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX  " +
            "WHERE " +
            " parentid =(select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND MOMDATASTATE = '0'  " ),
    selectTotalNumber("SELECT " +
            " sum(momrootnumber) " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX mx" +
            " left join  DGMOMPTDGMOMGLLXWLGLLJPFB pf on pf.id=mx.MomSpellingId " +
            "WHERE " +
            " parentid =(select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND mx.MOMDATASTATE = '0'" +
            " and pf.momdatastate='0'  " ),
    selectNos("SELECT " +
            " MomSpellingId,MomNos " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX mx" +
            " left join  DGMOMPTDGMOMGLLXWLGLLJPFB pf on pf.id=mx.MomSpellingId " +
            "WHERE " +
            " parentid =(select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND mx.MOMDATASTATE = '0'" +
            " and pf.momdatastate='0'  " ),
    selectUseNumber("SELECT " +
            " sum(MomPlanQuantity) " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX mx" +
            " left join  DGMOMPTDGMOMGLLJSCZXJCBJH jh on jh.MomSpellingId=mx.MomSpellingId and jh.MomNos=mx.MomNos " +
            "WHERE " +
            " parentid =(select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND mx.MOMDATASTATE = '0'" +
            " and jh.momdatastate='0'  " ),
    selectUseNumberByNo("SELECT " +
            " sum(MomPlanQuantity) " +
            "FROM " +
            "  DGMOMPTDGMOMGLLJSCZXJCBJH  " +
            "WHERE " +
            "  MomSpellingId=? " +
            " and instr(momby9,?)>0  " +
            " and momdatastate='0'  " ),
    insertGYDMX("INSERT INTO DGMOMPTDGMOMGLLJJGYDBMX ( id,MomSpellingId,MomNos,ParentID,  MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON,momdatastate,momqty,MomBy1) values (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?) "),
    updateGYDMX("update DGMOMPTDGMOMGLLJJGYDBMX set momqty=nvl(momqty,0)+? where parentid=?  "),
    getXbkQtySY("SELECT " +
            " momtype, " +
            " sum( momnumber ) momnumber  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " CASE " +
            "   xbk.MomMaterialForm  " +
            "   WHEN '7' THEN " +
            "   '否' ELSE '是'  " +
            "  END MOMTYPE, " +
            " xbk.MOMNUMBER  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX mx, " +
            " DGMOMPTDGMOMGLLJJGYDB gy, " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk  " +
            "WHERE " +
            " mx.parentid IN ( SELECT parentid FROM DGMOMPTDGMOMGLLJJGYDBMX WHERE MomSpellingId = ? AND MomNos = ? )  " +
            " AND gy.MOMDATASTATE = '0'  " +
            " AND gy.id = mx.PARENTID  " +
            " AND mx.MomSpellingId = xbk.MomSpellingid  " +
            " AND mx.MomNos = REPLACE ( REPLACE ( xbk.MomNos, '(' ), ')', '' )  " +
            " AND xbk.MomMaterialState = '0'  " +
            " AND xbk.MomMaterialForm IN ( '7', '8' ) " +
            " AND xbk.momnumber>0 " +
            " )  " +
            "GROUP BY " +
            " MOMTYPE"),
    getXbkQtyJH(
            " SELECT " +
                    " sum(xbk.MOMNUMBER)  " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJJGYDBMX mx, " +
                    " DGMOMPTDGMOMGLLJJGYDB gy, " +
                    " DGMOMPTDGMOMGLLJEJKGLXBK xbk  " +
                    "WHERE " +
                    " mx.parentid IN ( SELECT parentid FROM DGMOMPTDGMOMGLLJJGYDBMX WHERE MomSpellingId = ? AND MomNos = ? )  " +
                    " AND gy.MOMDATASTATE = '0'  " +
                    " AND gy.id = mx.PARENTID  " +
                    " AND mx.MomSpellingId = xbk.MomSpellingid  " +
                    " AND mx.MomNos = REPLACE ( REPLACE ( xbk.MomNos, '(' ), ')', '' )  " +
                    " AND xbk.MomMaterialState = '0'  " +
                    " AND xbk.MomMaterialForm = '7'  " +
                    "GROUP BY " +
                    " gy.id "),
    queryDataByCode("SELECT " +
            " xbk.MOMTUBECOILTAILCODE, " +
            " xbk.MOMTUBECOILTOPCODE, " +
            " xbk.MOMJOBNUMBER, " +
            " xbk.MOMCOMPONENTDRAWINGNO, " +
            " xbk.MOMPARTDRAWINGNUMBER, " +
            " pfb.MOMNONUMBER, " +
            "CASE " +
            "  jcbjh.MOMISFULLTURN  " +
            "  WHEN '0' THEN " +
            "  '非整圈' ELSE '整圈'  " +
            " END AS MOMISFULLTURN, " +
            " jcbjh.MOMNOS, " +
            " to_char( xbk.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD' ) MOMCREATEEDIT_CREATEDON, " +
            " xbk.MOMCREATEEDIT_CREATEDBY, " +
            "CASE " +
            "  xbk.MOMMATERIALFORM  " +
            "  WHEN '0' THEN " +
            "  '整圈焊接'  " +
            "  WHEN '7' THEN " +
            "  '分段焊接'  " +
            "  WHEN '8' THEN " +
            "  '分段弯管'  " +
            "  WHEN '1' THEN " +
            "  '整圈弯管'  " +
            " END AS MOMMATERIALFORM, " +
            "CASE " +
            "  xbk.MOMMATERIALSTATE  " +
            "  WHEN '0' THEN " +
            "  '未使用'  " +
            "  WHEN '1' THEN " +
            "  '使用中'  " +
            "  WHEN '2' THEN " +
            "  '已使用'  " +
            " END AS MOMMATERIALSTATE, " +
            " listagg ( users.NAME_CHS, ',' ) within GROUP ( ORDER BY users.NAME_CHS ) workers, " +
            " to_char( xbk.MOMELBOWWORKTIME, 'YYYY-MM-DD' ) workertime  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
            " LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jcbjh ON xbk.MOMBY1 = jcbjh.ID " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = jcbjh.MOMSPELLINGID " +
            " LEFT JOIN GSPUSER users ON instr( xbk.MOMELBOWWORKER, users.ID ) > 0  " +
            "WHERE " +
            "  ( xbk.MOMTUBECOILTAILCODE =  #{code} OR MOMTUBECOILTOPCODE =  #{code} OR instr( xbk.MOMBY3, #{code} ) > 0 ) " +
            " AND xbk.MOMDATASTATE = '0'  " +
            " AND xbk.MOMNUMBER > 0  " +
            "GROUP BY " +
            " xbk.MOMTUBECOILTAILCODE, " +
            " jcbjh.MOMISFULLTURN, " +
            " xbk.MOMTUBECOILTOPCODE, " +
            " xbk.MOMJOBNUMBER, " +
            " xbk.MOMCOMPONENTDRAWINGNO, " +
            " xbk.MOMPARTDRAWINGNUMBER, " +
            " pfb.MOMNONUMBER, " +
            " xbk.MOMCREATEEDIT_CREATEDON, " +
            " xbk.MOMCREATEEDIT_CREATEDBY, " +
            " xbk.MOMMATERIALFORM, " +
            " xbk.MOMMATERIALSTATE, " +
            " jcbjh.MOMNOS, " +
            " xbk.MOMELBOWWORKTIME  " +
            "ORDER BY " +
            " xbk.MOMCREATEEDIT_CREATEDON"),
    getFlawdetectionDataSql("SELECT DISTINCT" +
            " sk.WELDCODE MOMWELDCODE, " +
            " sk.QUALIFIED MOMFLAWDETECTIONSTATUS, " +
            " rd.DEFECTDESC MOMDEFECTMESSAGE, " +
            " to_char( sk.SCADAREPORTDATE, 'yyyy-mm-dd HH24:MI:SS' ) MOMFLAWDETECTIONTIME, " +
            " sk.CURRENTWORKER MOMFLAWDETECTIONWORKER, " +
            " jy.MOMLLEVELCODE QCSTANDARDNAME, " +
            " nvl( xbk.MOMREPAIRFREQUENCY, 0 ) MOMREPAIRFREQUENCY, " +
            "CASE " +
            "  WHEN sk.TASKSTATUS = '4' THEN " +
            "  '评片已完成' ELSE '评片未完成'  " +
            " END AS TASKSTATUS, " +
            "CASE " +
            "  WHEN sk.SCADAREPORT = '1' THEN " +
            "  '已探伤' ELSE '未探伤'  " +
            " END AS SCADAREPORT, " +
            "CASE " +
            "  WHEN sk.QUALIFIED = '1' THEN " +
            "  '不合格' ELSE '合格'  " +
            " END AS QUALIFIED, " +
            "CASE " +
            "  WHEN sk.REPAIRSTATUS = '1' THEN " +
            "  '已返修' ELSE '未返修'  " +
            " END AS REPAIRSTATUS, " +
            " rd.IMAGENAME  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
            " LEFT JOIN DGMOMPTWELDQCTASK sk ON sk.ZZPID = xbk.ID  " +
            " AND sk.flawnode = '热处理前' " +
            " LEFT JOIN DGMOMPTQCDEFECTRECORD rd ON rd.WELDQCTASKID = sk.id " +
            " LEFT JOIN DGMOMPTDGMOMGLYJYZZJY jy ON jy.id = sk.QCSTANDARDID  " +
            "WHERE " +
            " xbk.id =?  " +
            " AND xbk.MOMDATASTATE = '0' " ),
    queryDataByCode103("SELECT " +
            " xbk.ID," +
            " xbk.MOMJOBNUMBER, " +
            " xbk.MOMCOMPONENTDRAWINGNO, " +
            " xbk.MOMPARTDRAWINGNUMBER, " +
            " xbk.MomExtensionForm EXTENSIONTYPE, " +
            " nt.MOMLINENAME MOMPRODUCTIONLINE, " +
            " xbk.MomTQReportResult MOMPASSBALLSTATUS, " +
            " count(DISTINCT(sk.id)) MOMWELDNUMBER, " +
            " regexp_replace( LISTAGG ( to_char( bg.MOMPEPORTINGWORKER ), ',' ) WITHIN GROUP ( ORDER BY bg.MOMPEPORTINGWORKER ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMCREATEEDIT_CREATEDBY, " +
            " regexp_replace( LISTAGG ( to_char( bg.momendtime, 'yyyy-mm-dd  HH24:MI:SS' ), ',' ) WITHIN GROUP ( ORDER BY bg.momendtime ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMCREATEEDIT_CREATEDON  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bg.MOMHEADERCODE = xbk.MOMTUBECOILTAILCODE  " +
            " AND bg.MOMTAILCODE = xbk.MOMTUBECOILTOPCODE " +
            " LEFT JOIN DGMOMPTWELDQCTASK sk ON sk.ZZPID = xbk.ID AND sk.flawnode='热处理前' " +
            " LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT nt on nt.id=xbk.MOMLINEID  " +
            " LEFT JOIN DGMOMPTQCDEFECTRECORD rd on  rd.WELDQCTASKID=sk.id " +
            "WHERE " +
            " ( xbk.MOMTUBECOILTAILCODE = #{code} OR MOMTUBECOILTOPCODE = #{code} )  " +
            " AND xbk.MOMDATASTATE = '0'  " +
            "GROUP BY " +
            " xbk.id," +
            " xbk.MOMJOBNUMBER, " +
            " xbk.MOMCOMPONENTDRAWINGNO, " +
            " xbk.MOMPARTDRAWINGNUMBER, " +
            " xbk.MomExtensionForm, " +
            " nt.MOMLINENAME, " +
            " xbk.MomTQReportResult"),
    //    queryDataByCode103("SELECT " +
//            " xbk.ID," +
//            " xbk.MOMJOBNUMBER, " +
//            " xbk.MOMCOMPONENTDRAWINGNO, " +
//            " xbk.MOMPARTDRAWINGNUMBER, " +
//            " xbk.MomExtensionForm EXTENSIONTYPE, " +
//            " nt.MOMLINENAME MOMPRODUCTIONLINE, " +
//            " xbk.MomTQReportResult MOMPASSBALLSTATUS, " +
//            " count(sk.id) MOMWELDNUMBER, " +
//            " regexp_replace( LISTAGG ( to_char( sk.WELDCODE ), ',' ) WITHIN GROUP ( ORDER BY sk.WELDCODE ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMWELDCODE, " +
//            "  " +
//            " regexp_replace( LISTAGG ( to_char( sk.QUALIFIED ), ',' ) WITHIN GROUP ( ORDER BY sk.QUALIFIED ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMFLAWDETECTIONSTATUS, " +
//            " regexp_replace( LISTAGG ( to_char( bg.MOMPEPORTINGWORKER ), ',' ) WITHIN GROUP ( ORDER BY bg.MOMPEPORTINGWORKER ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMCREATEEDIT_CREATEDBY, " +
//            " regexp_replace( LISTAGG ( to_char(rd.DEFECTDESC), ',' ) WITHIN GROUP ( ORDER BY rd.DEFECTDESC ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMDEFECTMESSAGE, " +
//            " regexp_replace( LISTAGG ( to_char( bg.momendtime, 'yyyy-mm-dd yyyy-mm-dd HH24:MI:SS' ), ',' ) WITHIN GROUP ( ORDER BY bg.momendtime ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMCREATEEDIT_CREATEDON  " +
//            "FROM " +
//            " DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
//            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bg.MOMHEADERCODE = xbk.MOMTUBECOILTAILCODE  " +
//            " AND bg.MOMTAILCODE = xbk.MOMTUBECOILTOPCODE " +
//            " LEFT JOIN DGMOMPTWELDQCTASK sk ON sk.ZZPID = xbk.ID AND sk.flawnode='热处理前' " +
//            " LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT nt on nt.id=xbk.MOMLINEID  " +
//            " LEFT JOIN DGMOMPTQCDEFECTRECORD rd on  rd.WELDQCTASKID=sk.id " +
//            "WHERE " +
//            " ( xbk.MOMTUBECOILTAILCODE = #{code} OR MOMTUBECOILTOPCODE = #{code} )  " +
//            " AND xbk.MOMDATASTATE = '0'  " +
//            "GROUP BY " +
//            " xbk.MOMJOBNUMBER, " +
//            " xbk.MOMCOMPONENTDRAWINGNO, " +
//            " xbk.MOMPARTDRAWINGNUMBER, " +
//            " xbk.MomExtensionForm, " +
//            " nt.MOMLINENAME, " +
//            " xbk.MomTQReportResult"),
    selectCodeXBK("SELECT CONCAT(CONCAT(MOMTUBECOILTOPCODE, ','), MOMTUBECOILTAILCODE) TAILCODE " +
            " FROM DGMOMPTDGMOMGLLJEJKGLXBK WHERE ID=?"),
    insertGYD("INSERT INTO DGMOMPTDGMOMGLLJJGYDB(id,MomSpllingId,MomPartNo,MOMDATASTATE,MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON) VALUES(?,?,?,'0',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'))");
    private String extensionPlanSql;

    public String getExtensionPlanSql() {
        return extensionPlanSql;
    }

    public void setExtensionPlanSql(String extensionPlanSql) {
        this.extensionPlanSql = extensionPlanSql;
    }

    ExtensionPlanSql(String extensionPlanSql) {
        this.extensionPlanSql = extensionPlanSql;
    }

    /**
     * 条件筛选
     *
     * @param sql
     * @param t
     * @param status(status为 1 加order by)
     * @param <T>
     * @return
     */
    public static <T> String conditionalQuerySqlNew(String sql, T t, Integer status, String type) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                //ID
                if (field.getName().equals("ID") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and gl.ID" + "='" + field.get(t) + "'");
                //工号
                if (field.getName().equals("JOBNUMBER") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and gl.MOMJOBNUMBER" + " like '%" + field.get(t) + "%' ");
                //部件图号
                if (field.getName().equals("PARTDRAWINGNO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and gl.MOMPARTSDRAWINGNUMBER" + " like '%" + field.get(t) + "%' ");
                //开始时间
                if (field.getName().equals("PLANTIME") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and gl.MOMPROJECTPLAN" + " like '%" + field.get(t) + "%' ");
                //零件图号
                if (field.getName().equals("COMPDRAWINGNO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and mco.COMPONENTDRAWINGNUMBER" + " like '%" + field.get(t) + "%' ");
                //拼法id
                if (field.getName().equals("PFID") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and pf.id " + " ='" + field.get(t) + "' ");

            }

            if (status == 0) {
//                sqlBuilder.append("AND GL.MOMWORKSHOPLD in("+ LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() +")");
                if(type.equals("0"))
                    sqlBuilder.append(" and MOMMACHINEWELDTYPE ='0' ");
                if(type.equals("1"))
                    sqlBuilder.append(" and MOMMACHINEWELDTYPE ='1' ");
                sqlBuilder.append(" GROUP BY " +
                        " id, " +
                        " MOMJOBNUMBER, " +
                        " MOMPARTSDRAWINGNUMBER, " +
                        " MOMPARTSDRAWINGNAME, " +
                        " MOMPROJECTPLAN, " +
                        " MOMLEFTWELD, " +
                        " MomMachineWeldType," +
                        " MOMWORKSHOPLD");
            }
            if (status == 1) {
                if(type.equals("0"))
                    sqlBuilder.append(" and MOMLEFTWELD ='机焊' ");
                if(type.equals("1"))
                    sqlBuilder.append(" and MOMLEFTWELD ='手氩' ");
                sqlBuilder.append(" ORDER BY " +
                        " SUBSTR( pfzb.MomComponentDrawingNo, 0, instr( pfzb.MomComponentDrawingNo, '-', 1, 1 ) ), " +
                        " to_number( " +
                        " SUBSTR( " +
                        " SUBSTR( pfzb.MomComponentDrawingNo, instr( pfzb.MomComponentDrawingNo, '-', 1, 1 )+ 1 ), " +
                        " 0, " +
                        " instr( SUBSTR( pfzb.MomComponentDrawingNo, instr( pfzb.MomComponentDrawingNo, '-', 1, 1 ) +1 ), '-', 1, 1 ) - 1  " +
                        " )  " +
                        " ), " +
                        " to_number( SUBSTR( pfzb.MomComponentDrawingNo, instr( pfzb.MomComponentDrawingNo, '-', 1, 2 ) +1 ) ),pfzb.MomNONumber ASC");
            }
            if (status == 2) {
                sqlBuilder.append(" group by " +
                        "pf.id," +
                        "pf.MOMJOBNUMBER, " +
                        " pf.MOMPARTDRAWINGNO, " +
                        " pf.MOMCOMPONENTDRAWINGNO," +
                        " JH.MOMBY10, " +
                        " JH.MOMNOS, " +
                        " JH.MOMSPELLINGDETAIL, " +
                        " pf.MOMROOTNUMBER");
            }

            //现在最新的要求是左焊口为手氩 + 右焊口为Null ; 左焊口为null + 右焊口手氩 ；左右焊口均为手氩  殷庆文2024-05-30日提
            if(status==99){
                if(type.equals("0"))
                    sqlBuilder.append(" and (MOMLEFTWELD ='机焊' or MOMRIGHTWELD='机焊') ");
                if(type.equals("1"))
                    sqlBuilder.append(" and ((MOMLEFTWELD ='手氩' and MOMRIGHTWELD is null) or (MOMLEFTWELD is null and MOMRIGHTWELD='手氩' ) or (MOMLEFTWELD ='手氩' and MOMRIGHTWELD='手氩')) ");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }

    public static boolean isAcronym(String word) {
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }
}
