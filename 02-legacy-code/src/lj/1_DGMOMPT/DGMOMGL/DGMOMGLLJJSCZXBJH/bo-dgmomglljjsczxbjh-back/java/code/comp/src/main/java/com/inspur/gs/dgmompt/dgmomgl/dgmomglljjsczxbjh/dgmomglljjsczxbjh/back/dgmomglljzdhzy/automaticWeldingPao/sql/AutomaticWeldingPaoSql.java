package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.sql;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

import java.lang.reflect.Field;
import java.util.List;

public enum AutomaticWeldingPaoSql {
    /**
     * 查询首页信息sql
     */
//    getHomePage("SELECT DISTINCT " +
//            " er.partorderplanid id, " +
//            " er.JOBNUMBER MOMJOBNUMBER, " +
//            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
//            " CONCAT( CONCAT( dh.MOMSPECIFICATION, '/' ), dh.MOMMATERIAL ) AS SPECIFICATIONS, " +
//            " jh.MOMPLANSTATUS STATUS  " +
//            "FROM " +
//            " DGMOMPTCOMPONENTBATCHORDER bat, " +
//            " DGMOMPTCOMPONENTORDER er, " +
//            " DGMOMPTDGMOMGLLXLLDZDH dh,  " +
//            " DGMOMPTDGMOMGLFGMZDHEWB jh " +
//            "WHERE " +
//            " er.partorderplanid = dh.MOMPARTORDERPLANID  " +
//            " AND bat.COMPONENTORDERID = er.id  " +
//            " AND bat.CDPANDXPSTAUE='1' " +
//            " AND jh.MOMPARTORDERID=er.partorderplanid"),
    selectDataByCode("SELECT " +
            " er.id, " +
            " er.JOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNAME, " +
            " er.MOMBY10 spellingform, " +
            " er.TUBENUM, " +
            " er.TUBELENGTH, " +
            " bat.BATCHNO  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id  " +
            " AND bat.HASDELETED = 0  " +
            "WHERE " +
            " er.HASDELETED = 0  " +
            " AND er.id = ( " +
            " SELECT DISTINCT " +
            "  er.COMPONENTORDERPID  " +
            " FROM " +
            "  DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJJSLJLB sl ON sl.MOMXBKID = xbk.id " +
            "  LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id = sl.MOMCOMPORDERID  " +
            " WHERE " +
            "  xbk.MOMDATASTATE = 0  " +
            "  AND sl.MOMDATASTATE = 0  " +
            "  AND er.HASDELETED = 0  " +
            " AND ( MOMTUBECOILTOPCODE = ? OR MOMTUBECOILTAILCODE = ? )  " +
            " )"),
    selectDataByCodeDetail("SELECT DISTINCT " +
            " xbk.id, " +
            " xbk.MOMTUBECOILTOPCODE, " +
            " xbk.MOMTUBECOILTAILCODE, " +
            " xbk.MOMEXTENSIONFORM  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJSLJLB sl ON sl.MOMCOMPORDERID = er.ID " +
            " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON sl.MOMXBKID = xbk.id  " +
            "WHERE " +
            " er.COMPONENTORDERPID = ?  " +
            " AND sl.MOMDATASTATE = 0  " +
            " AND er.HASDELETED =0" +
            " AND xbk.MOMDATASTATE=0"),
    selectJCFromSql("SELECT " +
            " LISTAGG ( TO_CHAR( CONCAT( mx.MOMLEFTCHAMFER, CONCAT( MOMLENGTH, mx.MOMRIGHTCHAMFER ) ) ), '+' ) WITHIN GROUP ( ORDER BY mx.MOMSERIALNUMBER ) " +
            "  EXTENSIONFORM  " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = pf.ID  " +
            "WHERE " +
            " pf.MOMDATASTATE = 0  " +
            " AND pf.MOMJOBNUMBER = ?  " +
            " AND pf.MomPartDrawingNo = ?  " +
            " AND pf.MomComponentDrawingNo = ?  " +
            " AND pf.MomBlankingLength = ? "),
    selectXBKSql("select id,MomExtensionForm EXTENSIONFORM,MomLength from DGMOMPTDGMOMGLLJEJKGLXBK where MOMNUMBER>0 and (MomTubeCoilTopCode=? or MomTubeCoilTailCode=?) "),
    selectCompDrawNo("select MOMPARTDRAWINGNUMBER from DGMOMPTDGMOMGLLJEJKGLXBK where MOMNUMBER>0 and (MomTubeCoilTopCode=? or MomTubeCoilTailCode=?)"),
    getHomePage("SELECT DISTINCT " +
            " gl.id," +
            " gl.MOMJOBNUMBER MOMJOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER," +
            " jh.workcenter " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL gl, " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh " +
//            " DGMOMPTCOMPONENTBATCHORDER er  " +
            "WHERE " +
            " jh.MOMDATASTATE = '0'  " +
            " AND gl.HASDELETED = '0'  " +
            " AND jh.MOMPARTORDERID = gl.id" +
//            " AND er.id=jh.MOMCOMPONENTORDERID " +
//            " AND er.HASDELETED = '0'" +
            " AND jh.momby9='小屏'"),
    insertSLJLB("insert into DGMOMPTDGMOMGLLJJSLJLB(id, momcompdrawingno, momcreateedit_createdby, momcreateedit_createdon, momcreateedit_lastchangedby, momcreateedit_lastchangedon, momdatastate, momisused, momjobnumber, momlength, momlsabandon, mompartsdrawingno, momxbkid, version, workshopld, MomCompOrderId) " +
            " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"),
    getMaterial("SELECT " +
            "CONCAT( CONCAT(MOMSPECIFICATION, '/' ), MOMMATERIAL ) AS SPECIFICATIONS " +
            " FROM " +
            " DGMOMPTDGMOMGLLXLLDZDH " +
            " WHERE " +
            " MOMJOBNUMBER=? " +
            " AND MOMCOMPONENTDRAWINGNO=? " +
            " AND MOMPARTDRAWINGNO=? " +
            " AND MOMREQUIREDLENGTH=? " +
            " AND rownum=1"),

    //    getDetail("SELECT " +
//            " MOMJOBNUMBER, " +
//            " MOMPARTSDRAWINGNUMBER, " +
//            " MOMCOMPONENTDRAWINGNO, " +
//            " TUBELENGTH, " +
//            " sum( qty ) qty, " +
//            " LISTAGG ( to_char( TUBENUM ), ',' ) WITHIN GROUP ( ORDER BY MOMCOMPONENTDRAWINGNO, TUBELENGTH ) TUBENUM, " +
//            " ISLONGTUBES  " +
//            "FROM " +
//            " ( " +
//            " SELECT " +
//            " MOMJOBNUMBER, " +
//            " MOMPARTSDRAWINGNUMBER, " +
//            " MOMCOMPONENTDRAWINGNO, " +
//            " TUBELENGTH, " +
//            " sum( qty ) qty, " +
//            " TUBENUM,  " +
//            " ISLONGTUBES " +
//            " FROM " +
//            " ( " +
//            " SELECT " +
//            " er.JOBNUMBER MOMJOBNUMBER, " +
//            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
//            " er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
//            " er.TUBELENGTH, " +
//            " er.TUBENUM, " +
//            " er.qty qty, " +
//            " CASE " +
//            "  nvl( pf.id, '0' )  " +
//            "  WHEN '0' THEN " +
//            "  '0' ELSE '1'  " +
//            " END ISLONGTUBES " +
//            "FROM " +
//            " DGMOMPTCOMPONENTORDER er " +
//            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERIDS LIKE '%' || er.id || '%' " +
//            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.MOMDATASTATE = '0'  " +
//            " AND pf.MOMJOBNUMBER = er.JOBNUMBER  " +
//            " AND pf.MOMCOMPONENTDRAWINGNO = er.COMPONENTDRAWINGNUMBER  " +
//            " AND pf.MOMPARTDRAWINGNO = er.COMPONENTDRAWINGNUMBER  " +
//            "WHERE " +
//            "  er.ljlb = '小屏'  " +
//            " AND bat.CDPANDXPSTAUE = '1'  "
//    ),
    getHDetail("SELECT DISTINCT " +
            " id, " +
            " MOMJOBNUMBER, " +
            " MOMPARTSDRAWINGNUMBER, " +
            " MOMCOMPONENTDRAWINGNO, " +
            " TUBELENGTH, " +
            " to_number( qty ) qty, " +
            " TUBENUM, " +
            " PLANTIME, " +
            " ISLONGTUBES, " +
            " MOMPLANSTATUS status, " +
            " COMPQTY, " +
            " SPECIFICATIONS  " +
            "FROM " +
            " ( " +
            " SELECT DISTINCT " +
            "  jh.id, " +
            "  er.JOBNUMBER MOMJOBNUMBER, " +
            "  er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
            "  er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
            "  er.TUBELENGTH, " +
            "  er.TUBENUM, " +
            "  MOMDEMANDQTY qty, " +
            "  SUBSTR( jh.MOMPLANSTARTTIME, 0, 10 ) PLANTIME, " +
            "  MOMPLANSTATUS, " +
            "  er.pfid, " +
            " CASE " +
            "   nvl( pf.id, '0' )  " +
            "   WHEN '0' THEN " +
            "   '0' ELSE '1'  " +
            "  END ISLONGTUBES, " +
            " nvl( jh.MOMCOMPLETEQTY, 0 ) COMPQTY , " +
            " CONCAT( CONCAT(dh.MOMSPECIFICATION, '/' ), dh.MOMMATERIAL ) AS SPECIFICATIONS " +
            "FROM " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON jh.MOMCOMPONENTORDERID = bat.id " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON bat.COMPONENTORDERIDS LIKE '%' || er.id || '%' " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.MOMDATASTATE = '0'  " +
            " AND pf.MOMJOBNUMBER = er.JOBNUMBER  " +
            " AND pf.MOMCOMPONENTDRAWINGNO = er.COMPONENTDRAWINGNUMBER  " +
            " AND pf.MOMPARTDRAWINGNO = er.PARTSDRAWINGNUMBER  " +
            " LEFT JOIN DGMOMPTDGMOMGLLXLLDZDH dh on  dh.MOMJOBNUMBER=er.JOBNUMBER  " +
            "             AND dh.MOMCOMPONENTDRAWINGNO=er.COMPONENTDRAWINGNUMBER   " +
            "             AND dh.MOMPARTDRAWINGNO=er.PARTSDRAWINGNUMBER " +
            "             AND dh.MOMREQUIREDLENGTH=er.TUBELENGTH  " +
            "WHERE " +
            " bat.ljlb = '小屏'  " +
            " AND bat.CDPANDXPSTAUE = '1'  " +
            " AND jh.MOMDATASTATE = '0'  "),
    getFDetail("SELECT DISTINCT id, " +
            "                MOMJOBNUMBER, " +
            "                MOMPARTSDRAWINGNUMBER, " +
            "                MOMCOMPONENTDRAWINGNO, " +
            "                TUBELENGTH, " +
            "                sum(to_number(qty)) qty, " +
            "                TUBENUM, " +
            "                PLANTIME, " +
            "                ISLONGTUBES, " +
            " " +
            "                to_char(sum(COMPQTY)) COMPQTY, " +
            "                SPECIFICATIONS " +
            "FROM ( " +
            "         SELECT DISTINCT jh.MOMPARTORDERID id," +
            "                         jh.id jid, " +
            "                         er.JOBNUMBER                                                MOMJOBNUMBER, " +
            "                         er.PARTSDRAWINGNUMBER                                       MOMPARTSDRAWINGNUMBER, " +
            "                         er.COMPONENTDRAWINGNUMBER                                   MOMCOMPONENTDRAWINGNO, " +
            "                         er.TUBELENGTH, " +
            "                         er.TUBENUM, " +
            "                         MOMDEMANDQTY                                                qty, " +
            "                         SUBSTR(jh.MOMPLANSTARTTIME, 0, 10)                          PLANTIME, " +
            "                         er.pfid, " +
            "                         CASE " +
            "                             nvl(pf.id, '0') " +
            "                             WHEN '0' THEN " +
            "                                 '0' " +
            "                             ELSE '1' " +
            "                             END                                                     ISLONGTUBES, " +
            "                         nvl(jh.MOMCOMPLETEQTY, 0)                                   COMPQTY, " +
            "                         CONCAT(CONCAT(dh.MOMSPECIFICATION, '/'), dh.MOMMATERIAL) AS SPECIFICATIONS " +
            "         FROM DGMOMPTDGMOMGLFGMZDHEWB jh " +
            "                  LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id=jh.MOMCOMPONENTORDERIDP " +
            "                  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.MOMDATASTATE = '0' " +
            "             AND pf.MOMJOBNUMBER = er.JOBNUMBER " +
            "             AND pf.MOMCOMPONENTDRAWINGNO = er.COMPONENTDRAWINGNUMBER " +
            "             AND pf.MOMPARTDRAWINGNO = er.PARTSDRAWINGNUMBER " +
            "                  LEFT JOIN DGMOMPTDGMOMGLLXLLDZDH dh on dh.MOMJOBNUMBER = er.JOBNUMBER " +
            "             AND dh.MOMCOMPONENTDRAWINGNO = er.COMPONENTDRAWINGNUMBER " +
            "             AND dh.MOMPARTDRAWINGNO = er.PARTSDRAWINGNUMBER " +
            "             AND dh.MOMREQUIREDLENGTH = er.TUBELENGTH " +
            "         WHERE  jh.MOMDATASTATE = '0'" +
            " and jh.momby9='小屏' " +
            " and er.HASDELETED='0' "),
    getSpe("select CONCAT( CONCAT(dh.MOMSPECIFICATION, '/' ), dh.MOMMATERIAL ) AS SPECIFICATIONS from DGMOMPTDGMOMGLLXLLDZDH dh " +
            "where  dh.MOMJOBNUMBER=?" +
            "             AND dh.MOMCOMPONENTDRAWINGNO = ? " +
            "             AND dh.MOMPARTDRAWINGNO = ? " +
            "             AND dh.MOMREQUIREDLENGTH = ? " ),
    getCompParentId("SELECT  " +
            "  COMPONENTORDERPID ID,  " +
            "  COUNT( GROUPSCREEN ) R,  " +
            "  GROUPSCREEN ISGROUPSCREEN   " +
            "FROM  " +
            "  (  " +
            "  SELECT  " +
            "  CASE  " +
            "  nvl( ISGROUPSCREEN, '0' )   " +
            "  WHEN '0' THEN  " +
            "  '0' ELSE '1'   " +
            "  END GROUPSCREEN,  " +
            "  COMPONENTORDERPID   " +
            "FROM  " +
            "  DGMOMPTCOMPONENTORDER   " +
            "WHERE  " +
            "  COMPONENTORDERPID = ( SELECT COMPONENTORDERPID FROM DGMOMPTCOMPONENTORDER WHERE id = ? )   " +
            "  )   " +
            "GROUP BY  " +
            "  GROUPSCREEN,  " +
            "  COMPONENTORDERPID "),
    getSpellingData("SELECT " +
            " LISTAGG ( jh.MOMCOMPONENTORDERIDP, ',' ) WITHIN GROUP ( ORDER BY  jh.MOMPARTORDERID ) id," +
            " sum(to_number(jh.MOMCOMPLETEQTY))  COMPQTY " +
            "FROM " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh " +
            " left join DGMOMPTCOMPONENTORDER er on er.id=jh.MOMCOMPONENTORDERIDP " +
            "WHERE " +
            "jh.MOMPARTORDERID=? " +
            " and er.tubenum=?" +
            " and er.TUBELENGTH=?" +
            " and er.COMPONENTDRAWINGNUMBER=? "
    ),
    getExtensionForm("SELECT DISTINCT" +
            " fb.id," +
            "mx.MOMLENGTH ," +
            "mx.MOMISSTANDARDEND, " +
            "mx.MOMORIENTATION," +
            "fb.MOMROOTNUMBER MOMNUMBER," +
            "to_number(mx.MOMSERIALNUMBER) MOMSERIALNUMBER " +
            " FROM " +
            "DGMOMPTDGMOMGLLXWLGLLJPFB fb " +
            "LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = fb.id " +
            " WHERE" +
            " MOMJOBNUMBER = ? " +
            " AND MOMPARTDRAWINGNO = ? " +
            " AND MOMCOMPONENTDRAWINGNO = ? " +
            " AND fb.MOMDATASTATE='0' " +
            " and fb.MOMBLANKINGLENGTH=? "),
    getExtensionFormByPid("SELECT DISTINCT" +
            " fb.id," +
            "mx.MOMLENGTH ," +
            "mx.MOMISSTANDARDEND, " +
            "mx.MOMORIENTATION," +
            "fb.MOMROOTNUMBER MOMNUMBER," +
            "to_number(mx.MOMSERIALNUMBER) MOMSERIALNUMBER " +
            " FROM " +
            "DGMOMPTDGMOMGLLXWLGLLJPFB fb " +
            "LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = fb.id " +
            " WHERE" +
            "  fb.MOMDATASTATE='0' " +
            " and fb.id=? "),
    getExtensionForm1("SELECT DISTINCT " +
            " FB.ID, " +
            " fb.MOMJOBNUMBER MOMJOBNUMBER, " +
            " fb.MOMPARTDRAWINGNO MOMPARTSDRAWINGNUMBER, " +
            " fb.MOMCOMPONENTDRAWINGNO MOMCOMPONENTDRAWINGNO, " +
            " fb.MOMBLANKINGLENGTH MOMLENGTH, " +
            " LISTAGG ( TO_CHAR( MX.EXTENSIONFORM ), '+' ) WITHIN GROUP ( ORDER BY MX.MOMSERIALNUMBER ) EXTENSIONFORM  " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB FB " +
            " LEFT JOIN ( SELECT PARENTID, CONCAT( CONCAT( MOMLEFTCHAMFER, MOMLENGTH ), MOMRIGHTCHAMFER ) EXTENSIONFORM, MOMSERIALNUMBER FROM DGMOMPTDGMOMGLLXWLGLLJPFBMX WHERE MOMDATASTATE = '0' ) MX ON MX.PARENTID = FB.ID  " +
            "WHERE " +
            " FB.id = ?  " +
            "GROUP BY " +
            " fb.id, " +
            " fb.MOMJOBNUMBER, " +
            " fb.MOMPARTDRAWINGNO, " +
            " fb.MOMCOMPONENTDRAWINGNO, " +
            " fb.MOMBLANKINGLENGTH"),
    getXBKData("SELECT  " +
            " ID," +
            " MOMNUMBER, " +
            " MOMJOBNUMBER," +
            " MOMPARTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO," +
            " MOMCOMPONENTDRAWINGNO MOMPARTSDRAWINGNUMBER," +
            " MOMEXTENSIONFORM EXTENSIONFORM," +
            " MOMLENGTH " +
            " FROM DGMOMPTDGMOMGLLJEJKGLXBK " +
            " WHERE MOMJOBNUMBER = ? " +
            "  AND MOMPARTDRAWINGNUMBER = ? " +
            "  AND MOMCOMPONENTDRAWINGNO = ? " +
            "  AND MOMEXTENSIONFORM = ? " +
            "  AND MOMDATASTATE = '0' " +
            "  AND MOMNUMBER > 0 " +
            "  AND (MOMMATERIALSTATE = '0' OR MOMMATERIALSTATE IS NULL)"),
    selectSLJLBSql("select " +
            " sl.ID," +
            " xbk.MOMNUMBER, " +
            " xbk.MOMTUBECOILTOPCODE," +
            " xbk.MOMTUBECOILTAILCODE," +
//            " xbk.MOMCOMPONENTDRAWINGNO MOMPARTSDRAWINGNUMBER," +
            " xbk.MOMEXTENSIONFORM EXTENSIONFORM," +
            " xbk.MOMLENGTH " +
            "from DGMOMPTDGMOMGLLJEJKGLXBK xbk, " +
            "     DGMOMPTDGMOMGLLJJSLJLB sl " +
            "where sl.MOMCOMPBATORDERID = ? " +
            "  and sl.MOMXBKID = xbk.id " +
            " and sl.MOMISUSED='0' " +
            " and sl.MOMDATASTATE='0'"),
    updateXBKSqlStatus("UPDATE DGMOMPTDGMOMGLLJEJKGLXBK SET MOMMATERIALSTATE='1' WHERE ID=?"),
    updateXBKStatusZeroSql("update DGMOMPTDGMOMGLLJEJKGLXBK set mommaterialstate='0' where id in (select MOMXBKID from DGMOMPTDGMOMGLLJJSLJLB where id =?)"),
    updateSLJLBStatusSql("update DGMOMPTDGMOMGLLJJSLJLB set momdatastate='1' where id=?"),
    getDiagramsData("SELECT DISTINCT " +
            " dh.MOMSKETCHNO," +
            " dh.MOMSLOPE SLOPE," +
            " dh.MOMSECTIONDISTANCE ," +
            " dh.MOMRIGHTSECTIONDISTANCE," +
            " dh.MOMDATUMTERMINAL," +
            " dh.MOMFLATSTEELPOSITION1," +
            " dh.MOMFLATSTEELPOSITION2," +
            " dh.MOMFLATSTEELLENGTH   " +
            "FROM " +
            " DGMOMPTDGMOMGLLXLLDZDH dh " +
            "WHERE " +
            " dh.MOMCOMPONENTDRAWINGNO = ? " +
            " AND dh.MOMPARTDRAWINGNO = ?  " +
            " AND dh.MOMJOBNUMBER = ?  " +
            " AND dh.MOMREQUIREDLENGTH=? "),
    updateXBKJCSql("update DGMOMPTDGMOMGLLJEJKGLXBK set mommaterialstate='0',momnumber=momnumber+1 where id in (select MOMXBKID from DGMOMPTDGMOMGLLJJSLJLB where momby9=?)"),
    updateBG("insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
            "id," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMBY10," +
            "MOMBY8" +
            ")  values (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?) "),
    deleteSLJLBData("UPDATE DGMOMPTDGMOMGLLJJSLJLB SET MOMDATASTATE='1' WHERE MOMBY9=?"),
    sljlbCount("SELECT COUNT(*) FROM DGMOMPTDGMOMGLLJJSLJLB WHERE MOMBY9=? AND MOMDATASTATE='0' AND MOMISUSED='1'"),
    updateXBKReturnJCSql("update "),
    updateBGMX("insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID) " +
            "values (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?)"),
    deleteBGJL("update DGMOMPTDGMOMGLSCZXBZBG set momdatastate='1' where momby8 in(?) "),
    //deleteBGJLMX("update DGMOMPTDGMOMHQYBZBGDMX set momdatastate='1' where PARENTID in (select id from  DGMOMPTDGMOMGLSCZXBZBG where id in(?) and to_char(MOMENDTIME,'YYYY-MM-DD HH24:MI:SS.FF')=?)"),
    selectBGJL("SELECT DISTINCT " +
            " bg.MOMCOMPONENTORDERID id, " +
            " gspuser.name_chs REPORTWORKER, " +
            " gl.MOMTEAMNAME REPORTTEAM, " +
            " to_char( bg.MOMENDTIME, 'YYYY-MM-DD HH24:MI:SS.FF' ) REPORTTIME, " +
            " er.TUBENUM SPELLINGS  " +
            "FROM " +
            " DGMOMPTDGMOMGLSCZXBZBG bg " +
            " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX mx ON bg.id = mx.PARENTID " +
            " LEFT JOIN DGMOMPTABOUTUSERS ers ON mx.MOMEMPLOYEEID = ers.MOMEMPLOYEEID " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL gl ON gl.id = ers.PARENTID " +
            " LEFT JOIN GSPUSER gspuser ON gspuser.id = mx.MOMEMPLOYEEID " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.JOBNUMBER =?  " +
            " AND er.PARTSDRAWINGNUMBER =?  " +
            " AND er.COMPONENTDRAWINGNUMBER =?  " +
            " AND er.TUBENUM =?  " +
            "WHERE " +
            " bg.MOMCOMPONENTORDERID = er.id  " +
            " AND bg.momdatastate = '0' "),
    getBZBGCOMPQTY("select  sum(TO_NUMBER(MOMCOMPLETEDQUANTNO)) COMPQTY from  DGMOMPTDGMOMGLSCZXBZBG  where momby8=? and  momdatastate='0'" ),
    selectBGJLData(
            "SELECT " +
                    "  BID," +
                    " REGEXP_REPLACE(LISTAGG ( ID, ',' ) WITHIN GROUP ( ORDER BY BID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3')  ID, " +
                    " REGEXP_REPLACE(LISTAGG ( TO_CHAR( REPORTWORKER ), ',' ) WITHIN GROUP ( ORDER BY BID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3') REPORTWORKER, " +
                    " REGEXP_REPLACE(LISTAGG ( TO_CHAR( REPORTTEAM ), ',' ) WITHIN GROUP ( ORDER BY BID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3')  REPORTTEAM, " +
                    " REPORTTIME " +
                    "FROM (" +
                    "SELECT DISTINCT " +
                    " BG.MOMBY8 BID," +
                    " er.ID," +
                    " GSPUSER.NAME_CHS REPORTWORKER, " +
                    " GL.MOMTEAMNAME REPORTTEAM, " +
                    " TO_CHAR( BG.MOMENDTIME, 'YYYY-MM-DD HH24:MI:SS' ) REPORTTIME " +
                    "FROM " +
                    " DGMOMPTDGMOMGLSCZXBZBG BG " +
                    " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX MX ON BG.ID = MX.PARENTID " +
                    " LEFT JOIN DGMOMPTABOUTUSERS ERS ON MX.MOMEMPLOYEEID = ERS.MOMEMPLOYEEID " +
                    " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL GL ON GL.ID = ERS.PARENTID AND GL.MOMDATASTATE='0' " +
                    " LEFT JOIN GSPUSER GSPUSER ON GSPUSER.ID = MX.MOMEMPLOYEEID " +
                    " LEFT JOIN DGMOMPTDGMOMGLFGMZDHEWB JH ON JH.MOMCOMPONENTORDERIDP = BG.MOMBY10 " +
                    " left join DGMOMPTCOMPONENTORDER er on er.id=jh.MOMCOMPONENTORDERIDP and er.id=bg.momby10 " +
                    "WHERE " +
                    " BG.MOMDATASTATE = '0' " +
                    " AND JH.MOMPARTORDERID=? " +
                    " and er.tubenum=?" +
                    " and er.TUBELENGTH=?" +
                    " and er.COMPONENTDRAWINGNUMBER=? "+
                    ")" +
                    "GROUP BY" +
                    " BID," +
                    " REPORTTIME "

//            "group by" +
//            " id, " +
//            " REPORTTEAM, " +
//            " REPORTTIME, " +
//            "REPORTWORKER"

    ),
    updateXBKByCode("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER-1 where MOMNUMBER>0 and (MomTubeCoilTopCode=? or MomTubeCoilTailCode=?)"),
    getCompDataById("SELECT DISTINCT " +
            " er.JOBNUMBER MOMJOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
            " er.TUBELENGTH, " +
            " er.TUBENUM TUBENUM " +
            " from DGMOMPTCOMPONENTORDER er  where er.id=?"),
    selectXPZZPByCompId("SELECT DISTINCT" +
            " xbk.id,xbk.MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk," +
            " DGMOMPTCOMPONENTORDER er " +
            "WHERE " +
            " xbk.MOMCOMPONENTDRAWINGNO =er.PARTSDRAWINGNUMBER  " +
            " AND xbk.MOMJOBNUMBER =er.JOBNUMBER  " +
            " AND xbk.MOMPARTDRAWINGNUMBER =er.COMPONENTDRAWINGNUMBER  " +
            " AND xbk.MOMMATERIALQUALITY =?  " +
            " AND xbk.MOMSPECIFICATIONS =?  " +
            " AND xbk.MOMRUNNINGSCREENFFORMAT =er.tubenum" +
            " AND xbk.MOMLENGTH=er.TUBELENGTH " +
            " AND xbk.MOMNUMBER>0 " +
            " AND er.id=?" ),
    updateXPZZPById("update  DGMOMPTDGMOMGLLJEJKGLXBK " +
            " set MOMNUMBER=MOMNUMBER-?  " +
            "WHERE " +
            " id =?"),
    selectXPZZP("SELECT " +
            " id,MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMCOMPONENTDRAWINGNO =?  " +
            " AND MOMJOBNUMBER =?  " +
            " AND MOMPARTDRAWINGNUMBER =?  " +
            " AND MOMMATERIALQUALITY =?  " +
            " AND MOMSPECIFICATIONS =?  " +
            " AND MOMRUNNINGSCREENFFORMAT =?" +
            " AND MOMLENGTH=?" +
            " AND MOMRELATEDPROCESSES='自动焊' " ),
    selectZGQty("select id,MOMNUMBER TUBENUM from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER like '%'||?||'%' " +
//            "and MOMCOMPONENTDRAWINGNO like '%'||?||'%'" +
            " AND MOMMATERIALQUALITY =? " +
            "AND MOMSPECIFICATIONS =? " +
            "and MOMLENGTH=? " +
            "and MOMRELATEDPROCESSES='切管' "),
    selectJCQty("select id,MOMNUMBER TUBENUM from DGMOMPTDGMOMGLLJEJKGLXBK where " +
            "MOMJOBNUMBER =? " +
            "and MOMCOMPONENTDRAWINGNO=? and MOMCOMPONENTDRAWINGNO =? AND MOMMATERIALQUALITY =? AND MOMSPECIFICATIONS =? and MOMEXTENSIONFORM=? and MOMLENGTH=?"),
    subZGQty("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER-?,MOMREPORTINGWORKERS=? where id=?"),
    subZGQtyBySLID("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER-1,MOMREPORTINGWORKERS=? where id=(select MOMXBKID from DGMOMPTDGMOMGLLJJSLJLB where id=?)"),
    subZGAddQtyBySLID("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER+1,MOMREPORTINGWORKERS=? where id=(select MOMXBKID from DGMOMPTDGMOMGLLJJSLJLB where id=?)"),
    subZGAddQty("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER+?,MOMREPORTINGWORKERS=? where id=?"),
    updateZZPById("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER+?,MOMREPORTINGWORKERS=? where id=?"),
    updateJHById("update DGMOMPTDGMOMGLFGMZDHEWB set MOMCOMPLETEQTY=nvl(MOMCOMPLETEQTY,0)+?,MOMPLANSTATUS='1' where MOMCOMPONENTORDERIDP=? or id=?"),
    updateJHReturnByCOMPId("update DGMOMPTDGMOMGLFGMZDHEWB set MOMCOMPLETEQTY=nvl(MOMCOMPLETEQTY,0)-?,MOMPLANSTATUS='1' where MOMCOMPONENTORDERIDP=? and to_number(MOMCOMPLETEQTY)>=0"),
    updateJHReturnStatusById("update DGMOMPTDGMOMGLFGMZDHEWB set MOMPLANSTATUS='0' where id=? and MOMCOMPLETEQTY=0"),
    updateJHQtyById("update DGMOMPTDGMOMGLFGMZDHEWB set MOMPLANSTATUS='2' where id=? and MOMCOMPLETEQTY=MOMDEMANDQTY"),
    selectSLByComBatId("select lb.id from DGMOMPTDGMOMGLLJJSLJLB lb,DGMOMPTCOMPONENTBATCHORDER bat where bat.COMPONENTORDERIDS like '%'||lb.MOMCOMPORDERID||'%' and lb.MOMISUSED='0' and lb.momdatastate='0' and bat.id=? group by lb.id"),
    selectSLReturnByComBatId("select lb.id from DGMOMPTDGMOMGLLJJSLJLB lb,DGMOMPTCOMPONENTBATCHORDER bat where bat.COMPONENTORDERIDS like '%'||lb.MOMCOMPORDERID||'%' and lb.MOMISUSED='1' and lb.momdatastate='0' and bat.id=? group by lb.id"),
    updateSLById("update DGMOMPTDGMOMGLLJJSLJLB set MOMISUSED='1',momby9=?  where id=? and MOMISUSED='0' and momdatastate='0'"),
    insertZZP("INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK (  " +
            "  ID,  " +
            " MOMCOMPONENTDRAWINGNO,  " +
            " MOMDATASTATE,  " +
            " MOMJOBNUMBER,  " +
            " MOMLENGTH,  " +
            " MOMMATERIALQUALITY, " +
            " MOMMATERIALTYPE, " +
            " MOMNUMBER, " +
            " MOMPARTDRAWINGNUMBER," +
            " MOMRELATEDPROCESSES, " +
            " MOMSCREENSPLICINGFORM," +
            " MOMSPECIFICATIONS," +
            " MOMWAREHOUSE, " +
            " MOMREPORTINGWORKERS," +
            " momby1, " +
            " MomPartName," +
            " MomRunningScreenfFormat, " +
            " MOMEXTENSIONFORM)  " +
            " VALUES " +
            "  (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"),
    updateCompOrderSql("update DGMOMPTCOMPONENTORDER set FINISHQTY=nvl(FINISHQTY,0)+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),ORDERSTATUS='1'  where id =? "),
    updateCompOrderStatusSql("update DGMOMPTCOMPONENTORDER set MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),ORDERSTATUS='2'  where id =? and qty=FINISHQTY"),
    updateCompOrderReturnSql("update DGMOMPTCOMPONENTORDER set FINISHQTY=FINISHQTY-?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),ORDERSTATUS='1'  where id in(?)"),
    updateCompOrderReturnStatusSql("update DGMOMPTCOMPONENTORDER set MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),ORDERSTATUS='0'  where id =? and FINISHQTY=0"),
    selectCompById("select er.id,er.qty,nvl(er.FINISHQTY,0) FINISHQTY from DGMOMPTCOMPONENTORDER er  where  er.qty>er.FINISHQTY "),

    selectDisOrderDetailSql("select id,DISPATCHNUMBER qty,REPORTQTY FINISHQTY from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? and  DISPATCHNUMBER>nvl(REPORTQTY,0) "),
    selectDisOrderDetailReturnSql("select id,DISPATCHNUMBER qty,REPORTQTY FINISHQTY from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? "),
    updateDisOrderDetailSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=nvl(REPORTQTY,0)+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),REPORTSTATUS ='1'  " +
            " where id=? and REPORTQTY<DISPATCHNUMBER"),
    updateDisOrderDetailReturnSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=nvl(REPORTQTY,0)-?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),REPORTSTATUS ='1'  " +
            " where id=?"),
    updateDisOrderDetailStatusSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS ='2'  " +
            " where id=? and REPORTQTY=DISPATCHNUMBER"),
    updateDisOrderDetailStatusReturnSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS ='0'  " +
            " where id=? and REPORTQTY=0"),
    selectDisOrderSql("select id,qty,FINISHEDNUM FINISHQTY from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=?  "),

    selectDisOrderReturnSql("select id,qty,FINISHEDNUM FINISHQTY from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? "),
    updateDisOrderSql("update DGMOMPTDISPATCHORDER set FINISHEDNUM=nvl(FINISHEDNUM,0)+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),PRODUCTIONSTATUS='1'  " +
            " where id= ? and FINISHEDNUM<qty"),
    updateDisOrderReturnSql("update DGMOMPTDISPATCHORDER set FINISHEDNUM=nvl(FINISHEDNUM,0)-?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),PRODUCTIONSTATUS='1'  " +
            " where id= ? and  FINISHEDNUM>=0"),
    updateDisOrderStatusSql("update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS='2'  " +
            " where id= ? and FINISHEDNUM=qty "),
    updateDisOrderStatusReturnSql("update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS='0'  " +
            " where id= ? and FINISHEDNUM=0 "),
    selectCompOrderBatSql("select id from DGMOMPTCOMPONENTBATCHORDER where COMPONENTORDERID=?  "),
    selectCompOrderBatReturnSql("select id,qty,FINISHQTY from DGMOMPTCOMPONENTBATCHORDER where COMPONENTORDERIDS like '%'||?||'%' "),
    updateCompOrderBatSql("update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=nvl(FINISHQTY,0)+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),ORDERSTATUS='1'  where id=? and FINISHQTY<qty "),
    updateCompOrderBatStatusSql("update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS='2',MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')  where id=? and FINISHQTY=qty "),
    updateCompOrderBatReturnSql("update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=FINISHQTY-?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),ORDERSTATUS='1'  where id=? and  FINISHQTY>=0"),
    updateCompOrderBatReturnStatusSql("update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS='0',MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')  where id=? and FINISHQTY=0"),
    selectCompBatSql("select MOMCOMPONENTORDERID id from DGMOMPTDGMOMGLFGMZDHEWB where MOMCOMPONENTORDERIDP=?"),
    selectCompReturnByIds("select er.id,er.qty,er.FINISHQTY from DGMOMPTCOMPONENTORDER er where er.hasdeleted='0' ");
    public static final String queryStatisticsSql = "WITH bg AS ( " +
            " SELECT " +
            " wb.MOMPARTORDERID " +
            " FROM " +
            " DGMOMPTDGMOMGLSCZXBZBG bg " +
            " LEFT JOIN DGMOMPTDGMOMGLFGMZDHEWB wb on wb.MOMDATASTATE=0 " +
            " WHERE " +
            " bg.MOMDATASTATE = 0  " +
            " AND  bg.MOMBY10=wb.id  " +
            " AND bg.momby10 IS NOT NULL  " +
            " ORDER BY " +
            " bg.MOMENDTIME DESC " +
            " FETCH FIRST 1 ROW ONLY " +
            " ), " +
            " result as( " +
            " SELECT JOBNUMBER MOMJOBNUMBER, " +
            " PARTSDRAWINGNUMBER MOMPARTDRAWNO, " +
            " SUM(qty) TOTALQTY, " +
            " SUM(FINISHQTY) COMPQTY, " +
            " SUM(TUBELENGTH/1000*QTY) PMQTY," +
            " SUM(TUBELENGTH/1000*FINISHQTY) PMCOMPQTY"+
            " FROM bg  " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er on bg.MOMPARTORDERID=er.PARTORDERPLANID " +
            " WHERE " +
            " er.HASDELETED=0 " +
            " AND er.LJLB='小屏' " +
            " GROUP  BY " +
            " JOBNUMBER, " +
            " PARTSDRAWINGNUMBER " +
            " ) " +
            "  SELECT " +
            " MOMPARTDRAWNO, " +
            " MOMJOBNUMBER, " +
            " to_char(TOTALQTY)||'/'||to_char(PMQTY) TOTALQTY, " +
            " to_char(COMPQTY)||'/'||to_char(PMCOMPQTY) COMPQTY, " +
            " ROUND( COMPQTY / nvl( TOTALQTY, 0 ), 4 )*100 AS RATE " +
            "FROM " +
            " result  ";

    private String automaticWeldingPaoSql;

    AutomaticWeldingPaoSql(String automaticWeldingPaoSql) {
        this.automaticWeldingPaoSql = automaticWeldingPaoSql;
    }

    public String getAutomaticWeldingPaoSql() {
        return automaticWeldingPaoSql;
    }

    public void setAutomaticWeldingPaoSql(String automaticWeldingPaoSql) {
        this.automaticWeldingPaoSql = automaticWeldingPaoSql;
    }

    /**
     * 条件筛选
     *
     * @param sql
     * @param t
     * @param
     * @param <T>
     * @return
     */
    public static <T> String conditionalQuerySqlNew(String sql, T t, Integer status) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                //部件订单id
                if (field.getName().equals("ID") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and er.partorderplanid" + " ='" + field.get(t) + "' ");
                //工号
                if (field.getName().equals("MOMJOBNUMBER") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString())) {
                    if (status == 1)
                        sqlBuilder.append(" and er.JOBNUMBER" + " = '" + field.get(t) + "' ");
                    else if (status == 0)
                        sqlBuilder.append(" and gl.MOMJOBNUMBER" + " like '%" + field.get(t) + "%' ");
                }
                //部件图号
                if (field.getName().equals("MOMPARTSDRAWINGNUMBER") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString())) {
                    if (status == 1)
                        sqlBuilder.append(" and er.PARTSDRAWINGNUMBER " + " ='" + field.get(t) + "' ");
                    else if (status == 0)
                        sqlBuilder.append(" and gl.MOMPARTSDRAWINGNUMBER " + " like '%" + field.get(t) + "%' ");
                }
                //零件图号
                if (field.getName().equals("MOMCOMPONENTDRAWINGNO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and er.COMPONENTDRAWINGNUMBER " + " like '%" + field.get(t) + "%' ");
                //管子长度
                if (field.getName().equals("TUBELENGTH") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and er.TUBELENGTH " + " like '%" + field.get(t) + "%' ");
                //管子数量
                if (field.getName().equals("TUBENUM") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and er.TUBENUM " + " =" + field.get(t) + " ");
                //计划时间
                if (field.getName().equals("PLANTIMES") && field.get(t) != null) {
                    if (((List<String>) field.get(t)).size() > 0) {
                        sqlBuilder.append(" and  SUBSTR(jh.MOMPLANSTARTTIME,0,10) " + " >='" + ((List<String>) field.get(t)).get(0) + "' ");
                        sqlBuilder.append(" and  SUBSTR(jh.MOMPLANSTARTTIME,0,10) " + " <= '" + ((List<String>) field.get(t)).get(1) + "' ");
                    }
                }
                //项目日期筛选
                if (field.getName().equals("momYear") && field.get(t) != null&& !"".equals(field.get(t))) {
                    sqlBuilder.append(" and gl.MOMPLANYEAR = '" + field.get(t) + "'");
                }
                if (field.getName().equals("momMonth") && field.get(t) != null&& !"".equals(field.get(t))) {
                    sqlBuilder .append(" and gl.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn((String)field.get(t)) + ")");
                }
                //状态
                if (field.getName().equals("STATUS") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString())) {
                    if (field.get(t).equals("0"))
                        sqlBuilder.append(" and jh.MOMPLANSTATUS='0' and jh.MOMPLANSTATUS is null");
                    else
                        sqlBuilder.append(" and jh.MOMPLANSTATUS " + " ='" + field.get(t) + "' ");
                }

            }
            if (status == 1) {
                sqlBuilder.append(" ) GROUP by id, " +
                        "         MOMJOBNUMBER, " +
                        "         MOMPARTSDRAWINGNUMBER, " +
                        "         MOMCOMPONENTDRAWINGNO, " +
                        "         TUBELENGTH,TUBENUM, " +
                        "         PLANTIME, " +
                        "         ISLONGTUBES, " +
                        "         SPECIFICATIONS");
                sqlBuilder.append(
                        " order by  SUBSTR(MOMCOMPONENTDRAWINGNO,0,INSTR( MOMCOMPONENTDRAWINGNO, '-') - 1) asc,to_number(  " +
                                "    SUBSTR(  " +
                                "      MOMCOMPONENTDRAWINGNO,  " +
                                "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 ) + 1,  " +
                                "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 2 ) - INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 )-1  " +
                                "    )   " +
                                "  ) ASC, to_number(TUBELENGTH) asc");

            } else if (status == 0) {
                sqlBuilder.append("  order by MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER ");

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
