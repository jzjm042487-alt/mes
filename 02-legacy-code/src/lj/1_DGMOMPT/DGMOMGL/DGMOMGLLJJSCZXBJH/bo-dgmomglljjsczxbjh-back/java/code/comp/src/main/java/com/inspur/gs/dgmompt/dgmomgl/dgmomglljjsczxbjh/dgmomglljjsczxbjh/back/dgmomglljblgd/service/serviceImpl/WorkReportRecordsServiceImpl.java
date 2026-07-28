package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service.serviceImpl;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.WorkReportRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service.WorkReportRecordsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

/**
 * @author LJ
 * @date 2023/12/11$
 * @see
 */
@Service
public class WorkReportRecordsServiceImpl implements WorkReportRecordsService {
    JDBCUtils jdbcutils = new JDBCUtils();
    @Override
    public JSONObject getWorkReportRecords(WorkReportRecords workReportRecords) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取报工记录数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<WorkReportRecords> workReportRecordsList=new ArrayList<>();
            String userId=new UserData().getUserIDData();
            //0:切割、倒角 1:弯管 2:自动焊 3:接长 4:水压 5:气割 6:加工坡口
            if(workReportRecords.getStatus().equals("0")){
                workReportRecordsList=jdbcutils.getForList(conn,WorkReportRecords.class,selectQGAndDJSql,
                        userId,
                        workReportRecords.getStartTime(),
                        workReportRecords.getEndTime()
                );
            }else if(workReportRecords.getStatus().equals("1")){
                workReportRecordsList=jdbcutils.getForList(conn,WorkReportRecords.class,selectWGJSql,
                        userId,
                        workReportRecords.getStartTime(),
                        workReportRecords.getEndTime()
                );
            }else if(workReportRecords.getStatus().equals("2")){

                workReportRecordsList=jdbcutils.getForList(conn,WorkReportRecords.class,selectZDHSql,
                        userId,
                        workReportRecords.getStartTime(),
                        workReportRecords.getEndTime()
                );
            }else if(workReportRecords.getStatus().equals("3")){
                workReportRecordsList=jdbcutils.getForList(conn,WorkReportRecords.class,selectJCSql,
                        userId,
                        workReportRecords.getStartTime(),
                        workReportRecords.getEndTime()
                );
            }else{
                String status=null;
                if(workReportRecords.getStatus().equals("4"))
                    status="2";
                if(workReportRecords.getStatus().equals("5"))
                    status="3";
                if(workReportRecords.getStatus().equals("6"))
                    status="4";

                if(StringUtils.isNotEmpty(status))
                    workReportRecordsList=jdbcutils.getForList(conn,WorkReportRecords.class,selectDataSql,
                            userId,
                            workReportRecords.getStartTime(),
                            workReportRecords.getEndTime(),
                            status);
                if(workReportRecords.getStatus().equals("7"))//装配
                    workReportRecordsList=jdbcutils.getForList(conn,WorkReportRecords.class,selectZpDataSql,
                            userId,
                            workReportRecords.getStartTime(),
                            workReportRecords.getEndTime());
            }
            JS.put("data",workReportRecordsList);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    public static final String selectQGAndDJSql="SELECT  " +
            "  SUM( bzbg.MOMCOMPLETEDQUANTNO ) compQty," +
            "  CASE " +
            "  dis.PROCESSName  " +
            "  WHEN '左倒角' THEN " +
            "  '倒角'  " +
            "  WHEN '右倒角' THEN " +
            "  '倒角' ELSE dis.PROCESSName " +
            " END PROCESSName   " +
            "FROM  " +
            "  DGMOMPTDGMOMHQYBZBGDMX bgmx,  " +
            "  DGMOMPTDGMOMGLSCZXBZBG bzbg,  " +
            "  DGMOMPTDISPATCHORDERDETAIL detail,  " +
            "  DGMOMPTDISPATCHORDER dis   " +
            "WHERE  " +
            "  bzbg.id = bgmx.PARENTID   " +
            "  AND bgmx.MOMEMPLOYEEID = ?   " +
            "  AND detail.id = bzbg.MOMDISPATCHORDERDETAIL   " +
            "  AND dis.id = bzbg.MOMDISPATCHORDER   " +
            "  AND detail.DISPATCHORDERID = dis.id   " +
            "  AND TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) BETWEEN ? AND ? " +
            "  and   (dis.PROCESSName='切管' or dis.PROCESSName like '%倒角%') " +
            "GROUP BY  " +
            "  CASE " +
            "  dis.PROCESSName  " +
            "  WHEN '左倒角' THEN " +
            "  '倒角'  " +
            "  WHEN '右倒角' THEN " +
            "  '倒角' ELSE dis.PROCESSName " +
            " END ";
    public static final String selectWGJSql="SELECT    " +
            "   dis.PROCESSNAME,dis.PARTSDRAWINGNUMBER， SUM( bzbg.MOMCOMPLETEDQUANTNO*wg.MOMELBOWHEADNUMBER/wg.MOMREQUIREDNUMBER ) compQty   " +
            "FROM   " +
            "   DGMOMPTDGMOMHQYBZBGDMX bgmx,   " +
            "   DGMOMPTDGMOMGLSCZXBZBG bzbg,   " +
            "   DGMOMPTDISPATCHORDERDETAIL detail,   " +
            "   DGMOMPTDISPATCHORDER dis,   " +
            "   DGMOMPTCOMPONENTORDER er,   " +
            "   DGMOMPTDGMOMGLLXLLDWG wg   " +
            "WHERE   " +
            "   bzbg.id = bgmx.PARENTID    " +
            "   AND bgmx.MOMEMPLOYEEID = ?    " +
            "   AND detail.id = bzbg.MOMDISPATCHORDERDETAIL    " +
            "   AND dis.id = bzbg.MOMDISPATCHORDER    " +
            "   AND detail.DISPATCHORDERID = dis.id" +
            "   AND  wg.id=er.ELBOWID   " +
            "   AND bzbg.MOMCOMPONENTORDERID=er.id   " +
            "   AND dis.PROCESSName LIKE '%弯管%'    " +
            "   AND TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) BETWEEN ? AND ? " +
            "GROUP BY   " +
            "   dis.PROCESSNAME,dis.PARTSDRAWINGNUMBER";
    public static final String selectZDHSql="SELECT  " +
            " er.ljlb, " +
            " dis.PROCESSNAME," +
            " dis.PARTSDRAWINGNUMBER, " +
            " SUM( bzbg.MOMCOMPLETEDQUANTNO * ( jt.MOMPIPELENGTH - ( jt.MOMWELDPOS2 - jt.MOMWELDPOS ) ) / 1000 ) compQty  " +
            "FROM " +
            " DGMOMPTDGMOMHQYBZBGDMX bgmx, " +
            " DGMOMPTDGMOMGLSCZXBZBG bzbg, " +
            " DGMOMPTDISPATCHORDERDETAIL detail, " +
            " DGMOMPTDISPATCHORDER dis, " +
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGMOMGLLXLLDZDH dh, " +
            " DGMOMPTDGMOMGLHQYHJJTWH jt, " +
            " DGMOMPTCOMPONENTORDER er  " +
            "WHERE " +
            " bzbg.id = bgmx.PARENTID  " +
            " AND bgmx.MOMEMPLOYEEID = ?  " +
            " AND detail.id = bzbg.MOMDISPATCHORDERDETAIL  " +
            " AND dis.id = bzbg.MOMDISPATCHORDER  " +
            " AND detail.DISPATCHORDERID = dis.id  " +
            " AND TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) BETWEEN ? AND ? " +
            " AND bat.COMPONENTORDERIDS LIKE '%' || er.id || '%'  " +
            " AND dis.PROCESSName LIKE '%自动焊焊妥管屏%'  " +
            " AND bat.id = dis.BATCHCOMPONENTORDERID  " +
            " AND dh.MOMJOBNUMBER = dis.JOBNUMBER  " +
            " AND dh.MOMPARTDRAWINGNO = dis.PARTSDRAWINGNUMBER  " +
            " AND dh.MOMCOMPONENTDRAWINGNO = dis.COMPONENTDRAWINGNUMBER  " +
            " AND bat.LENGTHNUM = dh.MOMREQUIREDLENGTH  " +
            " AND jt.MOMDIAGRAM = dh.MOMSKETCHNO  " +
            " AND bzbg.MOMCOMPONENTORDERID = er.id  " +
            "GROUP BY " +
            " dis.PROCESSNAME, " +
            " dis.PARTSDRAWINGNUMBER, " +
            " er.ljlb";
    public static final String selectJCSql="SELECT " +
            " dis.PROCESSName, " +
            " dis.PARTSDRAWINGNUMBER, " +
            " SUM( bzbg.MOMCOMPLETEDQUANTNO * fb.qty ) compQty  " +
            "FROM " +
            " DGMOMPTDGMOMGLSCZXBZBG bzbg, " +
            " DGMOMPTDISPATCHORDERDETAIL detail, " +
            " DGMOMPTDISPATCHORDER dis, " +
            " DGMOMPTCOMPONENTORDER er, " +
            " ( " +
            " SELECT " +
            "  fb.id, " +
            "  count( * ) - 1 qty  " +
            " FROM " +
            "  DGMOMPTDGMOMGLLXWLGLLJPFB fb, " +
            "  DGMOMPTDGMOMGLLXWLGLLJPFBMX mx  " +
            " WHERE " +
            "  mx.PARENTID = fb.id  " +
            " GROUP BY " +
            "  fb.id  " +
            " ) fb  " +
            "WHERE " +
            " bzbg.MOMPEPORTINGWORKER = ?  " +
            " AND detail.id = bzbg.MOMDISPATCHORDERDETAIL  " +
            " AND dis.id = bzbg.MOMDISPATCHORDER  " +
            " AND detail.DISPATCHORDERID = dis.id  " +
            " AND fb.ID = er.PFID  " +
            " AND TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) BETWEEN ? AND ? " +
            " AND dis.PROCESSName = '机械焊接长'  " +
            "GROUP BY " +
            "dis.PARTSDRAWINGNUMBER, " +
            " dis.PROCESSName";

    public static final String selectDataSql="SELECT DISTINCT " +
            " dis.JOBNUMBER, " +
            " dis.PARTSDRAWINGNUMBER, " +
            " dis.COMPONENTDRAWINGNUMBER, " +
            " dis.PROCESSCONTENT, " +
            "CASE " +
            "  WHEN bgmx.MOMCOMPLETEDQUANTNO < 1 THEN " +
            "  bgmx.MOMCOMPLETEDQUANTNO * 100 || '%' ELSE bgmx.MOMCOMPLETEDQUANTNO  " +
            " END AS MOMCOMPLETEDQUANTNO, " +
            " TO_CHAR( bzbg.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' ) reporttime  " +
            "FROM " +
            " DGMOMPTDGMOMHQYBZBGDMX bgmx, " +
            " DGMOMPTDGMOMGLSCZXBZBG bzbg, " +
            " DGMOMPTDISPATCHORDERDETAIL detail, " +
            " DGMOMPTDISPATCHORDER dis, " +
            " DGMOMPTDGMOMGLSYMZZPPZ pz, " +
            " DGMOMPTDGYJYSTANDARDPROCESS pr  " +
            "WHERE " +
            " bzbg.id = bgmx.PARENTID  " +
            " AND bgmx.MOMEMPLOYEEID = ? " +
            " AND bgmx.MOMDATASTATE = 0  " +
            " AND bzbg.MOMDATASTATE = 0  " +
            " AND dis.HASDELETED = 0  " +
            " AND detail.HASDELETED = 0  " +
            " AND pz.MOMDATASTATE = 0  " +
            " AND pr.MOMDATASTATE = 0  " +
            " AND detail.id = bzbg.MOMDISPATCHORDERDETAIL  " +
            " AND dis.id = bzbg.MOMDISPATCHORDER  " +
            " AND detail.DISPATCHORDERID = dis.id  " +
            "  AND TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) BETWEEN ?  " +
            " AND ? " +
            " AND pr.id = pz.MOMSTANDARDPROCESSID  " +
            " AND dis.PROCESSNO = pr.MOMPROCESSCODE  " +
            " AND pz.MOMPROCESSTYPE = ?  " +
            "ORDER BY " +
            " reporttime DESC";

    public static final String selectZpDataSql="SELECT DISTINCT " +
            " dis.JOBNUMBER, " +
            " dis.PARTSDRAWINGNUMBER, " +
            " dis.COMPONENTDRAWINGNUMBER, " +
            " dis.PROCESSCONTENT, " +
            " bgmx.MOMCOMPLETEDQUANTNO, " +
            " TO_CHAR( bzbg.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' ) reporttime  " +
            "FROM " +
            " DGMOMPTDGMOMHQYBZBGDMX bgmx, " +
            " DGMOMPTDGMOMGLSCZXBZBG bzbg, " +
            " DGMOMPTDISPATCHORDERDETAIL detail, " +
            " DGMOMPTDISPATCHORDER dis, " +
            " DGMOMPTCOMPONENTBATCHORDER bat  " +
            "WHERE " +
            " bzbg.id = bgmx.PARENTID  " +
            " AND bgmx.MOMEMPLOYEEID = ?  " +
            " AND bgmx.MOMDATASTATE = 0  " +
            " AND bzbg.MOMDATASTATE = 0  " +
            " AND dis.HASDELETED = 0  " +
            " AND detail.HASDELETED = 0  " +
            " AND bat.HASDELETED = 0  " +
            " AND detail.id = bzbg.MOMDISPATCHORDERDETAIL  " +
            " AND dis.id = bzbg.MOMDISPATCHORDER  " +
            " AND detail.DISPATCHORDERID = dis.id  " +
            " AND TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) BETWEEN ?  " +
            " AND ?  " +
            " AND bat.momby5 = 1  " +
            "ORDER BY " +
            " reporttime DESC";
}
