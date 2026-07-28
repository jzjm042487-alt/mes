package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.sql;





import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

import java.lang.reflect.Field;

public enum AutomaticWeldingSpellingSql {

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
            " AND jh.MOMPARTORDERID = gl.id"
//            " AND er.id=jh.MOMCOMPONENTORDERID " +
//            " AND er.HASDELETED = '0'"
    ),
    getCompDataByJHId("SELECT DISTINCT " +
            " er.JOBNUMBER MOMJOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
            " er.TUBELENGTH, " +
            " er.TUBENUM TUBENUM " +
            " from DGMOMPTCOMPONENTORDER er where er.id=? "),
    updateJHStatusSql("update DGMOMPTDGMOMGLFGMZDHEWB set MOMPLANSTATUS='2',MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=?"),
    selectStatus("SELECT to_number(nvl(momplanstatus,0)) FROM DGMOMPTDGMOMGLFGMZDHEWB  where id=?  "),
    getPCompId(" select to_char(COMPONENTORDERIDS) id from DGMOMPTDGMOMGLFGMZDHEWB wb,DGMOMPTCOMPONENTBATCHORDER er where wb.MOMCOMPONENTORDERID=er.id and wb.id=?"),
    //    getDetail("SELECT DISTINCT " +
//            " er.id, " +
//            " er.JOBNUMBER MOMJOBNUMBER, " +
//            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
//            " er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
//            " er.momby5 MOMSPLICINGSCREENGROUP, " +
//            " er.momby10 MOMSPLICINGSCREENFORM, " +
//            " bat.CDPANDXPSTAUE STATUS, " +
//            " bat.BATCHNO  " +
//            "FROM " +
//            " DGMOMPTCOMPONENTORDER er, " +
//            " DGMOMPTCOMPONENTBATCHORDER bat, " +
//            " DGMOMPTDGMOMGLFGMZDHEWB jh  " +
//            "WHERE " +
//            " er.COMPONENTORDERPID IN ( SELECT id FROM DGMOMPTCOMPONENTORDER WHERE COMPONENTDRAWINGNAME LIKE '%管屏%' AND partorderplanid = ? AND HASDELETED = '0' )  " +
//            " AND er.ljlb = '次大屏'  " +
//            " AND bat.COMPONENTORDERID = er.id  " +
//            " AND bat.CDPANDXPSTAUE = '1'  " +
//            " AND jh.MOMPARTORDERID = er.partorderplanid  " +
//            "ORDER BY " +
//            " er.id, " +
//            " er.COMPONENTDRAWINGNUMBER, " +
//            " bat.BATCHNO, " +
//            " er.momby5"),
    selectJobAndPartSql("select    er.JOBNUMBER MOMJOBNUMBER,  " +
            "  er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
            "   er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO from DGMOMPTCOMPONENTORDER er where er.id=? "),
    getDetail("SELECT DISTINCT " +
            " jh.id, " +
            " er.id eid," +
            " er.JOBNUMBER MOMJOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
            " er.momby5 MOMSPLICINGSCREENGROUP, " +
            " er.momby10 MOMSPLICINGSCREENFORM, " +
            " nvl(jh.MOMPLANSTATUS,'0') STATUS," +
            " SUBSTR(jh.MOMPLANSTARTTIME,0,10) PLANTIME " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er, " +
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh  " +
            "WHERE " +
            " bat.COMPONENTORDERIDS LIKE '%'||er.id||'%' " +
            " AND er.ljlb = '次大屏'  " +
            " AND bat.COMPONENTORDERID = er.id   " +
            " AND jh.MOMPARTORDERID = er.partorderplanid  " +
            " AND jh.MOMCOMPONENTORDERID=bat.id" +
            " AND er.partorderplanid=?" +
            " AND jh.momby9='次大屏'" +
            " and er.hasdeleted=0 " +
            " ORDER BY" +
            " to_number(  " +
            "    SUBSTR(  " +
            "      MOMCOMPONENTDRAWINGNO,  " +
            "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 ) + 1,  " +
            "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 2 ) - INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 )-1  " +
            "    )   " +
            "  ) ASC"),
    getDetail1("SELECT DISTINCT " +
            " jh.id, " +
            " er.JOBNUMBER MOMJOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
            " er.momby5 MOMSPLICINGSCREENGROUP, " +
            " er.momby10 MOMSPLICINGSCREENFORM, " +
            " nvl(jh.MOMPLANSTATUS,'0') STATUS," +
            " SUBSTR(jh.MOMPLANSTARTTIME,0,10) PLANTIME " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er, " +
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh  " +
            "WHERE " +
            " bat.COMPONENTORDERIDS LIKE '%'||er.id||'%' " +
            " AND er.ljlb = '次大屏'  " +
            " AND bat.COMPONENTORDERID = er.id   " +
            " AND jh.MOMPARTORDERID = er.partorderplanid  " +
            " AND jh.MOMCOMPONENTORDERID=bat.id" +
            " AND er.partorderplanid=?" +
            " AND jh.momby9='次大屏'" +
            " and (jh.MOMPLANSTATUS='0' or jh.MOMPLANSTATUS is null or jh.MOMPLANSTATUS='1') " +
            " and er.hasdeleted=0 " +
            " ORDER BY" +
            " to_number(  " +
            "    SUBSTR(  " +
            "      MOMCOMPONENTDRAWINGNO,  " +
            "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 ) + 1,  " +
            "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 2 ) - INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 )-1  " +
            "    )   " +
            "  ) ASC"),
    getDetail2("SELECT DISTINCT " +
            " jh.id, " +
            " er.JOBNUMBER MOMJOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER, " +
            " er.COMPONENTDRAWINGNUMBER MOMCOMPONENTDRAWINGNO, " +
            " er.momby5 MOMSPLICINGSCREENGROUP, " +
            " er.momby10 MOMSPLICINGSCREENFORM, " +
            " nvl(jh.MOMPLANSTATUS,'0') STATUS," +
            " SUBSTR(jh.MOMPLANSTARTTIME,0,10) PLANTIME " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er, " +
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh  " +
            "WHERE " +
            " bat.COMPONENTORDERIDS LIKE '%'||er.id||'%' " +
            " AND er.ljlb = '次大屏'  " +
            " AND bat.COMPONENTORDERID = er.id   " +
            " AND jh.MOMPARTORDERID = er.partorderplanid  " +
            " AND jh.MOMCOMPONENTORDERID=bat.id" +
            " AND er.partorderplanid=?" +
            " AND jh.momby9='次大屏'" +
            " and (jh.MOMPLANSTATUS='2') " +
            " and er.hasdeleted=0 " +
            " ORDER BY" +
            " to_number(  " +
            "    SUBSTR(  " +
            "      MOMCOMPONENTDRAWINGNO,  " +
            "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 ) + 1,  " +
            "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 2 ) - INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 )-1  " +
            "    )   " +
            "  ) ASC"),
    replace("update DGMOMPTCOMPONENTORDER set momby7=replace(momby7,?,''),momby9=replace(momby9,?,''),momby4=replace(momby4,?,'') where id=?"),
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
    getCompsIds("select " +
            " bat.id bid " +
            "from "+
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh  where" +
            " jh.id=? " +
            "AND jh.MOMCOMPONENTORDERID=bat.id"
    ),
    getCompParentId("SELECT to_char(er.COMPONENTORDERIDS) ID,er.id bid  FROM DGMOMPTDGMOMGLFGMZDHEWB jh,DGMOMPTCOMPONENTBATCHORDER er where jh.id=? and er.id=jh.MOMCOMPONENTORDERID "),
    //    getSpellingData("SELECT " +
//            " id, " +
//            " TUBENUM, " +
//            " TUBELENGTH, " +
//            " MOMBY6  SEQUENCE," +
//            " QTY," +
//            "nvl(ISGROUPSCREEN,'0') ISGROUPSCREEN " +
//            "FROM " +
//            " ( SELECT * FROM DGMOMPTCOMPONENTORDER START WITH COMPONENTORDERPID = ? CONNECT BY COMPONENTORDERPID = PRIOR ID )  " +
//            "WHERE " +
//            " ljlb = '小屏'" +
//            " ORDER BY to_number(MOMBY6)"),
    getCount("select COMPONENTORDERPID id,momby9 ISGROUPSCREEN,MOMBY7 ISGROUPSCREEN1, count(*) qty from DGMOMPTCOMPONENTORDER  where COMPONENTORDERPID=(SELECT COMPONENTORDERPID FROM DGMOMPTCOMPONENTORDER WHERE id = ?) group by COMPONENTORDERPID ,momby9,MOMBY7 "),
    updateCompByPid(" update DGMOMPTCOMPONENTORDER set MOMBY7=nvl(MOMBY7,'')||? where COMPONENTORDERPID=?"),
    getSpellingData("SELECT " +
            " id, " +
            " TUBENUM, " +
            " TUBELENGTH, " +
            " MOMBY6 SEQUENCE, " +
            " MOMBY7 ISGROUPSCREEN1, " +
            " QTY, " +
            " momby9 ISGROUPSCREEN, " +
            " momby4 COMPIDS  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER  " +
            "WHERE " +
            " ljlb = '小屏'  " +
            " AND momby5 =?  " +
            " AND hasdeleted = '0'  " +
            " AND id in ( SELECT id FROM DGMOMPTCOMPONENTORDER START WITH COMPONENTORDERPID = ? CONNECT BY COMPONENTORDERPID = PRIOR ID )  " +
            "ORDER BY " +
            " to_number( MOMBY6 )"
    ),
    getCompDataById("SELECT " +
            " id, " +
            " TUBENUM, " +
            " TUBELENGTH, " +
            " MOMBY6 SEQUENCE, " +
            " MOMBY7 ISGROUPSCREEN1, " +
            " QTY, " +
            " momby9 ISGROUPSCREEN, " +
            " momby4 COMPIDS  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER  " +
            "WHERE " +
            " hasdeleted='0' "
    ),
    getSpellingData1("SELECT " +
            " id, " +
            " TUBENUM, " +
            " TUBELENGTH, " +
            " MOMBY6 SEQUENCE, " +
            " MOMBY7 ISGROUPSCREEN1, " +
            " QTY, " +
            " momby9 ISGROUPSCREEN, " +
            " momby4 COMPIDS  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER  " +
            "WHERE " +
            " ljlb = '小屏'  " +
            " AND momby5 is null " +
            " AND hasdeleted = '0'  " +
            " AND id in ( SELECT id FROM DGMOMPTCOMPONENTORDER START WITH COMPONENTORDERPID = ? CONNECT BY COMPONENTORDERPID = PRIOR ID )  " +
            "ORDER BY " +
            " to_number( MOMBY6 )"),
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
    getCompsCount("SELECT momby4 COMPIDS,count(*) qty from (SELECT * FROM DGMOMPTCOMPONENTORDER START WITH COMPONENTORDERPID =?  CONNECT BY COMPONENTORDERPID = PRIOR ID ) WHERE COMPONENTDRAWINGNAME like '%小屏%' GROUP BY momby4"),
    selectCompDataById("select ID from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID=(select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID=?) and TUBENUM=? and ISGROUPSCREEN='1'"),
    selectXPZZPByCompBatId("SELECT DISTINCT" +
            " xbk.id,xbk.MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk," +
            " DGMOMPTCOMPONENTORDER er," +
            " DGMOMPTCOMPONENTBATCHORDER bat," +
            " DGMOMPTDGMOMGLFGMZDHEWB jh " +
            "WHERE " +
            " xbk.MOMCOMPONENTDRAWINGNO =er.PARTSDRAWINGNUMBER  " +
            " AND xbk.MOMJOBNUMBER =er.JOBNUMBER  " +
            " AND xbk.MOMPARTDRAWINGNUMBER =er.COMPONENTDRAWINGNUMBER  " +
//            " AND xbk.MOMMATERIALQUALITY =?  " +
//            " AND xbk.MOMSPECIFICATIONS =?  " +
            " AND xbk.MOMRUNNINGSCREENFFORMAT =er.tubenum" +
            " AND xbk.MOMLENGTH=er.TUBELENGTH " +
            " AND xbk.MOMNUMBER>0 " +
            " AND jh.id=?" +
            " AND bat.COMPONENTORDERIDS LIKE '%' || er.id || '%'" +
            " AND jh.MOMCOMPONENTORDERID=bat.id " +
            " AND MOMSCREENSPLICINGFORM =? "),
    updateBG("insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
            "id," +
//            "MOMDISPATCHORDER," +
//            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMBY10," +
            "MOMBY8," +
            "MOMBY7," +
            "momby6," +
            "momby9,MomSpellNum,MomScreenMeters " +
            ")  values (?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?) "),
    updateBGMX("insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID) " +
            "values (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?)"),
    deleteBGJL("update DGMOMPTDGMOMGLSCZXBZBG set momdatastate='1' where momby10=? and momby8=?"),
    deleteBGJLMX("update DGMOMPTDGMOMHQYBZBGDMX set momdatastate='1' where PARENTID=(select id from DGMOMPTDGMOMGLSCZXBZBG where  MOMCOMPONENTORDERID=? and momby6=?)"),
    selectBGJL("SELECT DISTINCT " +
            "  id," +
            "  bid," +
            " compids," +
            " regexp_replace(LISTAGG ( to_char( REPORTWORKER ), ',' ) WITHIN GROUP ( ORDER BY bid,id,compids ), '([^,]+)(,\\1)*(,|$)', '\\1\\3') REPORTWORKER, " +
            "  regexp_replace(LISTAGG ( to_char( REPORTTEAM ), ',' ) WITHIN GROUP ( ORDER BY bid,id,compids ), '([^,]+)(,\\1)*(,|$)', '\\1\\3')  REPORTTEAM, " +
            " REPORTTIME, " +
            " SPELLINGS," +
            " nos " +
            " from (  " +
            "SELECT DISTINCT " +
            " bg.MOMBY10 id," +
            " bg.MOMBY8 bid," +
            " bg.momby7 compids," +
            " gspuser.name_chs REPORTWORKER, " +
            " gl.MOMTEAMNAME REPORTTEAM, " +
            " to_char(bg.MOMENDTIME,'YYYY-MM-DD HH24:MI:SS') REPORTTIME, " +
            " bg.momby6 SPELLINGS," +
            " bg.momby9 nos " +
            "FROM " +
            " DGMOMPTDGMOMGLSCZXBZBG bg " +
            " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX mx ON bg.id = mx.PARENTID " +
            " LEFT JOIN DGMOMPTABOUTUSERS ers ON mx.MOMEMPLOYEEID = ers.MOMEMPLOYEEID " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL gl ON gl.id = ers.PARENTID " +
            " LEFT JOIN GSPUSER gspuser on  gspuser.id=mx.MOMEMPLOYEEID " +
            "WHERE " +
            " bg.MOMBY10 =? " +
            " and bg.momdatastate='0'" +
            " and gl.MOMDATASTATE='0'" +
            ")" +
            " group by " +
            " id," +
            " bid," +
            " compids," +
            " REPORTTIME, " +
            " SPELLINGS,nos  " +
            " order by REPORTTIME desc"),
    selectBGJLFirst(
            "SELECT DISTINCT " +
                    " id," +
                    " bid," +
                    " compids," +
                    " REPORTTIME, " +
                    " SPELLINGS," +
                    " nos from (" +
                    " SELECT DISTINCT " +
                    " bg.MOMBY10 id," +
                    " bg.MOMBY8 bid," +
                    " bg.momby7 compids," +
                    " to_char(bg.MOMENDTIME,'YYYY-MM-DD HH24:MI:SS') REPORTTIME, " +
                    " bg.momby6 SPELLINGS," +
                    " bg.momby9 nos, " +
                    " rownum r " +
                    "FROM " +
                    " DGMOMPTDGMOMGLSCZXBZBG bg " +
                    "WHERE " +
                    " bg.momby10=? and bg.momby8!=? and ? like '%'||bg.momby7||'%' and to_char(bg.MOMENDTIME,'YYYY-MM-DD HH24:MI:SS')< ? and momdatastate='0' order by REPORTTIME DESC) where r=1  "),
    selectXPZZP("SELECT " +
            " id,MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMCOMPONENTDRAWINGNO =?  " +
            " AND MOMJOBNUMBER =?  " +
            " AND MOMPARTDRAWINGNUMBER =?  " +
//            " AND MOMMATERIALQUALITY =?  " +
//            " AND MOMSPECIFICATIONS =?  " +
            " AND MOMRUNNINGSCREENFFORMAT =?" +
            " AND MOMLENGTH=?" +
            " AND MOMNUMBER>0 " +
            " AND MOMRELATEDPROCESSES='自动焊'"),
    selectXPZZPNoComp("SELECT " +
            " id,MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMCOMPONENTDRAWINGNO =?  " +
            " AND MOMJOBNUMBER =?  " +
//            " AND MOMPARTDRAWINGNUMBER =?  " +
//            " AND MOMMATERIALQUALITY =?  " +
//            " AND MOMSPECIFICATIONS =?  " +
            " AND MOMRUNNINGSCREENFFORMAT =?" +
            " AND MOMLENGTH=?" +
            " AND MOMNUMBER>0 " +
            " AND MOMRELATEDPROCESSES='自动焊'"),
    selectReturnXPZZP("SELECT " +
            " id,MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMCOMPONENTDRAWINGNO =?  " +
            " AND MOMJOBNUMBER =?  " +
            " AND MOMPARTDRAWINGNUMBER =?  " +
//            " AND MOMMATERIALQUALITY =?  " +
//            " AND MOMSPECIFICATIONS =?  " +
            " AND MOMRUNNINGSCREENFFORMAT =?" +
            " AND MOMLENGTH=?"+
            " AND MOMRELATEDPROCESSES='自动焊'" ),
    selectReturnXPZZPNoComp("SELECT " +
            " id,MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMCOMPONENTDRAWINGNO =?  " +
            " AND MOMJOBNUMBER =?  " +
//            " AND MOMPARTDRAWINGNUMBER =?  " +
//            " AND MOMMATERIALQUALITY =?  " +
//            " AND MOMSPECIFICATIONS =?  " +
            " AND MOMRUNNINGSCREENFFORMAT =?" +
            " AND MOMLENGTH=?"+
            " AND MOMRELATEDPROCESSES='自动焊'" ),
    selectCDPZZP("SELECT " +
            " id,MOMNUMBER qty,MOMSCREENSPLICINGFORM  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMCOMPONENTDRAWINGNO =?  " +
            " AND MOMJOBNUMBER =?  " +
            " AND MOMPARTDRAWINGNUMBER =?  " +
//            " AND MOMMATERIALQUALITY =?  " +
//            " AND MOMSPECIFICATIONS =?  " +
            " AND momby1 =?  " +
            " AND LENGTH(MOMSCREENSPLICINGFORM) =?"),
    selectCDPReturnZZP("SELECT " +
            " id,MOMNUMBER qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMCOMPONENTDRAWINGNO =?  " +
            " AND MOMJOBNUMBER =?  " +
            " AND MOMPARTDRAWINGNUMBER =?  " +
//            " AND MOMMATERIALQUALITY =?  " +
//            " AND MOMSPECIFICATIONS =?  " +
            " AND momby1 =?  " +
            " AND LENGTH(MOMSCREENSPLICINGFORM) =?" ),

    updateZZPById("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER-1,MOMREPORTINGWORKERS=? where id=?"),
    updateZZPReturnById("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER+1,MOMREPORTINGWORKERS=? where id=?"),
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
            " MomRunningScreenfFormat " +
            "  )  " +
            " VALUES " +
            "  (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"),
    updateJHById("update DGMOMPTDGMOMGLFGMZDHEWB set MOMCOMPLETEQTY=1,MOMPLANSTATUS='2' where id=?"),
    updateJHReturnById("update DGMOMPTDGMOMGLFGMZDHEWB set MOMCOMPLETEQTY=0,MOMPLANSTATUS='1' where id=?"),
    updateJHReturnStatusById("update DGMOMPTDGMOMGLFGMZDHEWB set MOMPLANSTATUS='0',MOMCOMPLETEQTY=0 where id=?  "),
    updateJHQtyById("update DGMOMPTDGMOMGLFGMZDHEWB set MOMPLANSTATUS='2' where id=? and MOMCOMPLETEQTY=MOMDEMANDQTY"),
    updateCompOrderSql("update DGMOMPTCOMPONENTORDER set FINISHQTY=QTY,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),ISGROUPSCREEN='1'  where id =? "),
    updateCompOrderQtySql("update DGMOMPTCOMPONENTORDER set FINISHQTY=QTY,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')  where id =? "),
    updateCompOrderStatusSql1("update DGMOMPTCOMPONENTORDER set MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),momby9=nvl(momby9,'')||?,momby4=?  where id =? "),
    updateCompOrderStatusSql2("update DGMOMPTCOMPONENTORDER set MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),momby9=nvl(momby9,'')||?,MOMBY7=nvl(MOMBY7,'')||?,momby4=?  where id =? "),

    updateCompOrderStatusSql("update DGMOMPTCOMPONENTORDER set MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),MOMBY7=nvl(MOMBY7,'')||?,momby4=?  where id =? "),
    updateCompOrderReturnSql("update DGMOMPTCOMPONENTORDER set momby9='',momby7='',momby4=''  where id =?"),
    selectDisOrderDetailSql("select id,DISPATCHNUMBER qty,REPORTQTY FINISHQTY from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? and  DISPATCHNUMBER>nvl(REPORTQTY,0) and ZDHTASKID=? "),
    selectDisOrderDetailReturnSql("select id,DISPATCHNUMBER qty,REPORTQTY FINISHQTY from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? and ZDHTASKID=? "),
    updateDisOrderDetailSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=nvl(REPORTQTY,0)+1,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),REPORTSTATUS ='1'  " +
            " where id=?"),
    updateDisOrderDetailReturnSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=nvl(REPORTQTY,0)-1,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),REPORTSTATUS ='1'  " +
            " where id=?"),
    updateDisOrderDetailStatusSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS ='2'  " +
            " where id=? "),
    updateDisOrderDetailStatusReturnSql("update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS ='0'  " +
            " where id=? and REPORTQTY=0"),
    selectDisOrderSql("select id,qty,FINISHEDNUM FINISHQTY from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and qty>nvl(FINISHEDNUM,0) "),
    selectDisOrderReturnSql("select id,qty,FINISHEDNUM FINISHQTY from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? "),
    updateDisOrderSql("update DGMOMPTDISPATCHORDER set FINISHEDNUM=nvl(FINISHEDNUM,0)+1,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),PRODUCTIONSTATUS='1'  " +
            " where id= ?"),
    updateDisOrderReturnSql("update DGMOMPTDISPATCHORDER set FINISHEDNUM=nvl(FINISHEDNUM,0)-1,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),PRODUCTIONSTATUS='1'  " +
            " where id= ? and FINISHEDNUM>0"),
    updateDisOrderStatusSql("update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS='2'  " +
            " where id= ? and FINISHEDNUM=qty "),
    updateDisOrderStatusReturnSql("update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS='0'  " +
            " where id= ? and FINISHEDNUM=0 "),
    selectCompOrderBatSql("select id,qty,FINISHQTY from DGMOMPTCOMPONENTBATCHORDER where COMPONENTORDERIDS like '%'||?||'%' and qty>nvl(FINISHQTY,0) "),
    selectCompOrderBatReturnSql("select id,qty,FINISHQTY from DGMOMPTCOMPONENTBATCHORDER where id=? "),
    updateCompOrderBatSql("update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=nvl(FINISHQTY,0)+1,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')  where id=? and qty>nvl(FINISHQTY,0)"),
    updateCompOrderBatReturnSql("update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=nvl(FINISHQTY,0)-1,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')  where id=? and FINISHQTY>0");


    private String automaticWeldingSpellingSql;

    public String getAutomaticWeldingSpellingSql() {
        return automaticWeldingSpellingSql;
    }

    public void setAutomaticWeldingSpellingSql(String automaticWeldingSpellingSql) {
        this.automaticWeldingSpellingSql = automaticWeldingSpellingSql;
    }

    AutomaticWeldingSpellingSql(String automaticWeldingSpellingSql) {
        this.automaticWeldingSpellingSql = automaticWeldingSpellingSql;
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
    public static <T> String conditionalQuerySqlNew(String sql, T t) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                //工号
                if (field.getName().equals("MOMJOBNUMBER") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and gl.MOMJOBNUMBER" + " like '%" + field.get(t) + "%' ");
                //部件图号
                if (field.getName().equals("MOMPARTSDRAWINGNUMBER") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and gl.MOMPARTSDRAWINGNUMBER " + " like '%" + field.get(t) + "%' ");
                //项目日期筛选
                if (field.getName().equals("momYear") && field.get(t) != null&&!"".equals(field.get(t))) {
                    sqlBuilder.append(" and gl.MOMPLANYEAR = '" + field.get(t) + "'");
                }
                if (field.getName().equals("momMonth") && field.get(t) != null&&!"".equals(field.get(t))) {
                    sqlBuilder .append(" and gl.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn((String)field.get(t)) + ")");
                }
                //状态
                if (field.getName().equals("STATUS") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString())) {
                    if (field.get(t).equals("0"))
                        sqlBuilder.append(" and (jh.MOMPLANSTATUS='0' or jh.MOMPLANSTATUS is null or jh.MOMPLANSTATUS='1')");
                    else if(field.get(t).equals("1"))
                        sqlBuilder.append(" and jh.MOMPLANSTATUS " + " ='2' ");
                }

            }
            sqlBuilder.append("  order by MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER ");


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