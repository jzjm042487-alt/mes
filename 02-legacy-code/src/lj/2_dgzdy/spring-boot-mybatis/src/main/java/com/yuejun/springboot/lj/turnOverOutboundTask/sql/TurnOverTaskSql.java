package com.yuejun.springboot.lj.turnOverOutboundTask.sql;

import com.alibaba.druid.VERSION;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.turnOverOutboundTask.vo.TurnOverTaskQueryVo;
import com.yuejun.springboot.lj.vo.TeamPlanDataVo;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
public class TurnOverTaskSql {
    public static final String queryMaimDataSql = "SELECT " +
            " ZB.ID, ZB.MOMJOBNUMBER, ZB.MOMMATERIAL,ZB.MOMPARTDRAWNO, ZB.MOMPROCESS, ZB.MOMRESULT, ZB.MOMSPECIFICATIONS,ZB.MOMTYPE,to_char(ZB.MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS.FF') MOMCREATEEDIT_CREATEDON,nvl(zb.MOMSTATUS,'0') MOMSTATUS " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJZKCKRWB ZB " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJZKCKRWMXB MX ON MX.PARENTID = ZB.ID " +
            " WHERE " +
            " ZB.MOMDATASTATE='0' ";
    public static final String getJCForm = "select LISTAGG(to_char(t.form), '+') WITHIN GROUP ( ORDER BY t.MOMSERIALNUMBER ) MOMFORM " +
            "from (select pf.id, " +
            "             case " +
            "                 when (mx.MOMISSTANDARDEND = '1' and REGEXP_LIKE(mx.MOMORIENTATION, '上|左')) " +
            "                     then concat(mx.MOMORIENTATION, mx.MOMLENGTH) " +
            "                 when (mx.MOMISSTANDARDEND = '1' and not REGEXP_LIKE(mx.MOMORIENTATION, '上|左')) " +
            "                     then concat(mx.MOMLENGTH, mx.MOMORIENTATION) " +
            "                 else to_char(mx.MOMLENGTH) " +
            "                 end as form, " +
            "             mx.MOMSERIALNUMBER " +
            "      from DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            "               LEFT JOIN " +
            "           DGMOMPTDGMOMGLLXWLGLLJPFBMX mx on pf.id = mx.parentid and mx.MOMDATASTATE = '0' " +
            "      where " +
            "              MOMJOBNUMBER=? and MOMPARTDRAWINGNO=? and MOMCOMPONENTDRAWINGNO=? " +
            "        and MOMBLANKINGLENGTH=? " +
            "        and pf.MOMDATASTATE='0'" +
            "    ) t " +
            "group by t.id";
    public static final String getJCFormById = "select LISTAGG(to_char(t.form), '+') WITHIN GROUP ( ORDER BY t.MOMSERIALNUMBER ) MOMFORM " +
            "from (select pf.id, " +
            "             case " +
            "                 when (mx.MOMISSTANDARDEND = '1' and REGEXP_LIKE(mx.MOMORIENTATION, '上|左')) " +
            "                     then concat(mx.MOMORIENTATION, mx.MOMLENGTH) " +
            "                 when (mx.MOMISSTANDARDEND = '1' and not REGEXP_LIKE(mx.MOMORIENTATION, '上|左')) " +
            "                     then concat(mx.MOMLENGTH, mx.MOMORIENTATION) " +
            "                 else to_char(mx.MOMLENGTH) " +
            "                 end as form, " +
            "             mx.MOMSERIALNUMBER " +
            "      from DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            "               LEFT JOIN " +
            "           DGMOMPTDGMOMGLLXWLGLLJPFBMX mx on pf.id = mx.parentid and mx.MOMDATASTATE = '0' " +
            "      where " +
            "              pf.id=? " +
            "        and pf.MOMDATASTATE='0'" +
            "    ) t " +
            "group by t.id";
    public static final String queryDetailDataSql = "SELECT " +
            " mx.id," +
            " MOMDEMANDQTY, " +
            " MOMEXTENSIONFORM, " +
            " MOMLEFTCHAMFER, " +
            " MOMLENGTH, " +
            " MOMRIGHTCHAMFER, " +
            " MOMSTOCKQTY," +
            " REGEXP_REPLACE(LISTAGG ( TO_CHAR( momlinename ), ',' ) WITHIN GROUP ( ORDER BY mx.id ),'([^,]+)(,\\1)*(,|$)', '\\1\\3') momlinename  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJZKCKRWB zb " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJZKCKRWMXB mx ON mx.PARENTID = zb.id  " +
            " left join DGMOMPTDGYJYLINEMANAGEMENT nt on instr(mx.momlineid,nt.id)>0 " +
            "WHERE " +
            " zb.MOMDATASTATE = '0'" +
            " and zb.id=?" +
            " group by " +
            " mx.id," +
            " MOMDEMANDQTY, " +
            " MOMEXTENSIONFORM, " +
            " MOMLEFTCHAMFER, " +
            " MOMLENGTH, " +
            " MOMRIGHTCHAMFER, " +
            " MOMSTOCKQTY";
    public static final String queryBLDataSql = "SELECT * from( SELECT bl.id,bl.MOMJOBNUMBER MOMJOBNUMBER, " +
            "       bl.MOMPARTDRAWINGNO MOMPARTDRAWNO," +
            "       bl.MOMCOMPONENTDRAWINGNO MOMCOMPDRAWNO, " +
            "       bl.MOMMATERIAL MOMMATERIAL, " +
            "       bl.MOMSPECIFICATION MOMSPECIFICATIONS, " +
            "       bl.MOMMERGELENGTH MOMMERGEDLENGTH " +
            "       ,bl.MOMBLANKINGLENGTH MOMLENGTH, " +
            "       bl.MOMCONVERSIONSEQ1 MOMCONVERSIONSEQ1, " +
            "       nvl(bl.MOMDESIGNNUMBER,0) MOMCONVERQTY," +
            "       to_number(nvl(bl.momby2,0)) MOMHASCONVERQTY " +
            "from DGMOMPTDGMOMGLLXLLDBL bl " +
            "WHERE bl.MOMDATASTATE = '0'" +
            " and nvl(bl.MOMDESIGNNUMBER,0)-to_number(nvl(bl.momby2,0))>0 " +
//            " and bl.MomConversionSeqNumber1>0 " +
            ") where 1=1 ";
    public static final String queryWGDataSql = "SELECT * from( SELECT wg.id,wg.MOMJOBNUMBER MOMJOBNUMBER, " +
            "       wg.MOMPARTDRAWINGNO MOMPARTDRAWNO," +
            "       wg.MOMCOMPONENTDRAWINGNO MOMCOMPDRAWNO," +
            "       wg.MOMMATERIAL MOMMATERIAL, " +
            "       wg. MOMSPECIFICATION MOMSPECIFICATIONS, " +
            "       wg.MOMMERGELENGTH MOMMERGEDLENGTH,wg.MOMBLANKINGLENGTH MOMLENGTH, " +
            "       wg. MOMREORDER MOMCONVERSIONSEQ1, " +
            "       nvl(wg.MOMREQUIREDNUMBER,0) MOMCONVERQTY, " +
            "       to_number(nvl(wg.momby2,0)) MOMHASCONVERQTY " +
            "from DGMOMPTDGMOMGLLXLLDWG wg " +
            "WHERE wg.MOMDATASTATE = '0'" +
            " and nvl(wg.MOMREQUIREDNUMBER,0)-to_number(nvl(wg.momby2,0))>0 " +
//            " and wg.MOMREORDERNUMBER>0" +
            ") where 1=1 ";
    public static final String queryJCDataSql="SELECT " +
            " *  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " pf.id, " +
            " pf.MOMJOBNUMBER MOMJOBNUMBER, " +
            " pf.MOMPARTDRAWINGNO MOMPARTDRAWNO, " +
            " pf.MOMCOMPONENTDRAWINGNO MOMCOMPDRAWNO, " +
            " pf.MOMBLANKINGLENGTH MOMLENGTH," +
            " pf.MOMROOTNUMBER QTY, " +
            " sum( jh.MomCompleteQuantity ) MOMCONVERQTY, " +
            " pf.MOMMATERIAL MOMMATERIAL, " +
            " pf.MOMSPECIFICATION MOMSPECIFICATIONS, " +
            " TO_NUMBER( NVL( pf.momby4, 0 ) ) MOMHASCONVERQTY  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
//            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = pf.ID " +
            " LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jh ON jh.MOMDATASTATE = 0  " +
            " AND jh.MomIsFullTurn = '1'  " +
            " AND jh.MomSpellingId = pf.id  " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on gl.id=pf.MomPartOrderPlanId and gl.MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56'" +
            " WHERE " +
            " pf.MOMDATASTATE = 0  " +
            " AND jh.MomCompleteQuantity > 0  " +
            " GROUP BY " +
            " pf.id, " +
            " pf.MOMJOBNUMBER, " +
            " pf.MOMPARTDRAWINGNO, " +
            " pf.MOMCOMPONENTDRAWINGNO, " +
            " pf.MOMBLANKINGLENGTH, " +
            " pf.MOMMATERIAL, " +
            " pf.MOMSPECIFICATION," +
            " pf.MOMROOTNUMBER, " +
            " TO_NUMBER( NVL( pf.momby4, 0 ) )" +
            " )  " +
            "WHERE " +
            " 1=1 ";

    public static final String queryBLDataSql1 = "SELECT * from( SELECT bl.id,bl.MOMJOBNUMBER MOMJOBNUMBER, " +
            "       bl.MOMPARTDRAWINGNO MOMPARTDRAWNO," +
            "       bl.MOMCOMPONENTDRAWINGNO MOMCOMPDRAWNO, " +
            "       bl.MOMMATERIAL MOMMATERIAL, " +
            "       bl.MOMSPECIFICATION MOMSPECIFICATIONS, " +
            "       bl.MOMMERGELENGTH MOMMERGEDLENGTH " +
            "       ,bl.MOMBLANKINGLENGTH MOMLENGTH, " +
            "       bl.MOMCONVERSIONSEQ1 MOMCONVERSIONSEQ1, " +
            "       nvl(bl.MOMDESIGNNUMBER,0) MOMCONVERQTY," +
            "       to_number(nvl(bl.momby2,0)) MOMHASCONVERQTY " +
            "from DGMOMPTDGMOMGLLXLLDBL bl " +
            "WHERE bl.MOMDATASTATE = '0'" +
//            " and nvl(bl.MOMDESIGNNUMBER,0)-to_number(nvl(bl.momby2,0))>0 " +
//            " and bl.MomConversionSeqNumber1>0 " +
            ") where 1=1 ";
    public static final String queryWGDataSql1 = "SELECT * from( SELECT wg.id,wg.MOMJOBNUMBER MOMJOBNUMBER, " +
            "       wg.MOMPARTDRAWINGNO MOMPARTDRAWNO," +
            "       wg.MOMCOMPONENTDRAWINGNO MOMCOMPDRAWNO," +
            "       wg.MOMMATERIAL MOMMATERIAL, " +
            "       wg. MOMSPECIFICATION MOMSPECIFICATIONS, " +
            "       wg.MOMMERGELENGTH MOMMERGEDLENGTH,wg.MOMBLANKINGLENGTH MOMLENGTH, " +
            "       wg. MOMREORDER MOMCONVERSIONSEQ1, " +
            "       nvl(wg.MOMREQUIREDNUMBER,0) MOMCONVERQTY, " +
            "       to_number(nvl(wg.momby2,0)) MOMHASCONVERQTY " +
            "from DGMOMPTDGMOMGLLXLLDWG wg " +
            "WHERE wg.MOMDATASTATE = '0'" +
//            " and nvl(wg.MOMREQUIREDNUMBER,0)-to_number(nvl(wg.momby2,0))>0 " +
//            " and wg.MOMREORDERNUMBER>0" +
            ") where 1=1 ";
    public static final String getUnCoverQtySql = "select TO_NUMBER(nvl(MomConversionSeqNumber1,MOMDESIGNNUMBER)-to_number(nvl(MOMBY2,0))) from DGMOMPTDGMOMGLLXLLDBL where id=#{id}  UNION ALL (" +
            "select TO_NUMBER(nvl(MOMREORDERNUMBER,MOMREQUIREDNUMBER)-to_number(nvl(MOMBY2,0))) from DGMOMPTDGMOMGLLXLLDWG where id=#{id})";
    public static final String updateBLDataSql = " update  " +
            " DGMOMPTDGMOMGLLXLLDBL  " +
            " set momby2=to_number( nvl( MOMBY2, 0 ) )+?,momby10=? " +
            " WHERE " +
            " id = ?";
    public static final String updateWGDataSql = " update  " +
            " DGMOMPTDGMOMGLLXLLDWG  " +
            " set momby2=to_number( nvl( MOMBY2, 0 ) )+?,momby10=? " +
            " WHERE " +
            " id = ?";
    public static final String updateJCDataSql = " update  " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB  " +
            " set MOMBY4=nvl(MOMBY4,0)+?,momby5=? " +
            " WHERE " +
            " id = ?";
    public static final String insertZBData = "INSERT INTO DGMOMPTDGMOMGLLJJZKCKRWB (" +
            "ID," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMCREATEEDIT_LASTCHANGEDBY," +
            "MOMCREATEEDIT_LASTCHANGEDON," +
            "MOMDATASTATE," +
            " MOMJOBNUMBER," +
            " MOMLSABANDON," +
            " MOMMATERIAL," +
            " MOMPARTDRAWNO," +
            " MOMPROCESS," +
            " MOMSPECIFICATIONS," +
            " MOMTYPE," +
            " VERSION," +
            " WORKSHOPLD," +
            "MomCompDrawNo," +
            "MomStatus," +
            "MomJHIds,MomResult " +
            ")" +
            "VALUES" +
            "(?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,'0',?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?)";
    public static final String insertMXData = "INSERT INTO DGMOMPTDGMOMGLLJJZKCKRWMXB ( ID, MOMDEMANDQTY, MOMEXTENSIONFORM, MOMLEFTCHAMFER, MOMLENGTH, MOMRIGHTCHAMFER, MOMSTOCKQTY, PARENTID ,MomLineId,momstatus," +
            "MomMaterialName,MomQlc,MomMdc) VALUES ( ?, ?, ?, ?, ?, ?, ?, ? ,?,?,?,?,?)";

    public static final String queryZKDataSql="SELECT " +
            " id, " +
            " broove1 boove1, " +
            " broove2 boove2, " +
            " demandqty, " +
            " materialLength, " +
            " materialnumber, " +
            " materialquality, " +
            " materialRealLength, " +
            " outsideDiameter, " +
            " partdrawingno, " +
            " partno, " +
            " returnqty, " +
            " splicing," +
            " to_char(printtime,'YYYY-MM-DD HH24:MI:SS.FF') printtime, " +
//            "CASE  " +
//            " WHEN stops=1 or stops=3 THEN " +
//            " '南' " +
//            " ELSE " +
//            " '北' " +
//            "END  as " +
            " stops,"+
            " taskid, " +
            " wallthickness, " +
            " nvl(momarrivalstatus,0) momarrivalstatus," +
            " nvl(MOMSTATE,0) momstate," +
            " MomPhotoelectricSignal," +
            " mommaterialname " +
            "FROM " +
            " DGMOMPTDGMOMGLHQYCKZKRW WHERE MOMDATASTATE='0' " +
//            "AND MOMSTATE='0'  " +
            "and jcid is null  ";


    public static final String queryPrintDataSql="SELECT " +
            " id, " +
            " broove1 boove1, " +
            " broove2 boove2, " +
            " demandqty, " +
            " materialLength, " +
            " materialnumber, " +
            " materialquality, " +
            " materialRealLength, " +
            " outsideDiameter, " +
            " partdrawingno, " +
            " partno, " +
            " returnqty, " +
            " splicing," +
            " to_char(printtime,'YYYY-MM-DD HH24:MI:SS.FF') printtime, " +
//            "CASE  " +
//            " WHEN stops=1 or stops=3 THEN " +
//            " '南' " +
//            " ELSE " +
//            " '北' " +
//            "END  as " +
            " stops,"+
            " taskid, " +
            " wallthickness, " +
            " nvl(momarrivalstatus,0) momarrivalstatus," +
            " nvl(MOMSTATE,0) momstate," +
            " MomPhotoelectricSignal," +
            " momMaterialName  " +
            "FROM " +
            " DGMOMPTDGMOMGLHQYCKZKRW WHERE MOMDATASTATE='0'   and jcid is null  and printtime is not null order by printtime desc";

    public static final String queryMomPhotoelectricSignalSql="SELECT " +
            " id, " +
            "momphotoelectricsignal "+
            "FROM " +
            " DGMOMPTDGMOMGLHQYCKZKRW WHERE MOMDATASTATE='0' AND MOMSTATE='0' and stops=? and jcid is null ";
    public static  String queryJobNumberOrPartNo(TurnOverTaskQueryVo vo){
        StringBuilder sql=new StringBuilder();
        if("0".equals(vo.getStatus()))
            sql.append( "select DISTINCT momjobnumber ");
        else if("1".equals(vo.getStatus()))
            sql.append( "select DISTINCT MOMPARTSDRAWINGNUMBER MOMPARTDRAWNO ");
        sql.append(" from DGMOMPTDGMOMGLCLFSCGL where hasdeleted=0 and  blankingimport=1 and momworkshopld='ba78a506-8f9f-49d3-8632-e548746c7b56'");
        if(StringUtils.isNotEmpty(vo.getMOMJOBNUMBER()))
            sql.append(" and momjobnumber like '%"+vo.getMOMJOBNUMBER()+"%'");
        if("0".equals(vo.getStatus()))
            sql.append( "order by momjobnumber ");
        else if("1".equals(vo.getStatus()))
            sql.append( "order by MOMPARTSDRAWINGNUMBER ");
        return sql.toString();
    }
}
