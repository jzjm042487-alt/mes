package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.service.impl;


import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.impl.PublicStatisticsMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.entity.DisDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.entity.ReportWorks;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.entity.ReportWorksVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.service.MomToScadaService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author LJ
 * @date 2024/2/23$
 * @see
 */
@Service
public class MomToScadaServiceImpl implements MomToScadaService {
    JDBCUtils jdbcutils=new JDBCUtils();
    @Override
    public JSONObject getShotBlastingAppMainData(ReportWorksVo reportWorks) {
        JSONObject JS = new JSONObject();
        JS.put("mesg"," 报工成功!");
        JS.put("code", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            for (ReportWorks res: reportWorks.getReportWorks()) {
                //调光明接口===================================================
                List<Object> list = new ArrayList<>();
                HashMap<String, String> map = new HashMap<>();
                map.put("dispatchorderid", res.getTaskID());
                map.put("reportingworker", res.getWorkers());
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                String date = format.format(new Date());
                map.put("reportworktime", date);
                list.add(map);
                String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list);
                if (codeNum.equals("5000"))
                    throw new RuntimeException("调用统计报工人员接口失败");
                Integer result=jdbcutils.update(conn,updateDisQtySql,res.getNUM(),res.getTaskID());
                jdbcutils.update(conn,updateDisStatusSql,res.getTaskID());
                List<DisDetail> disDetails=jdbcutils.getForList(conn,DisDetail.class,selectDisStatusSql,res.getTaskID());
                Integer num=res.getNUM();
                for (DisDetail detail: disDetails) {
                    if(num<=0)
                        break;
                    else if(detail.getDISPATCHNUMBER().intValue()>=num){
                        Integer result3=jdbcutils.update(conn,updateDisDetailQtySql,num,detail.getID());
                        num-=detail.getDISPATCHNUMBER().intValue();
                    }
                    else if(detail.getDISPATCHNUMBER().intValue()<num){
                        Integer result3=jdbcutils.update(conn,updateDisDetailQtySql,detail.getDISPATCHNUMBER(),detail.getID());
                        num-=detail.getDISPATCHNUMBER().intValue();
                    }
                    updateBgData(conn,res,detail.getID());
                }
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("mesg", e.getLocalizedMessage());
            JS.put("code",5000);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    private void  updateBgData(Connection conn,ReportWorks reportWorks,  String ilid ) throws Exception {
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        String userId = "";
        String id = UUID.randomUUID().toString();
        //新增报工记录主表数据
        String reportingForWorkMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
                "id," +
                "MOMDISPATCHORDER," +
                "MOMDISPATCHORDERDETAIL," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "MOMDATASTATE," +
                "MOMENDTIME" +
                ")  values (?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')) ";
        Integer result4 = jdbcutils.update(conn, reportingForWorkMainSql,
                id,
                reportWorks.getTaskID(),
                ilid,
                reportWorks.getNUM(),
                new UserData().getUserData(),
                "0");
        if (result4 == 0) {
            throw new RuntimeException("新增切法报工记录主表数据失败!");
        }
        String[] reportWork=reportWorks.getWorkers().split(",");
        for (int i = 0; i < reportWork.length; i++) {
            String mxid = UUID.randomUUID().toString();
            //新增报工记录明细数据
            String reportingForWorkDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
                    "PARENTID," +
                    "MOMCOMPLETEDQUANTNO," +
                    "MOMCREATEEDIT_CREATEDBY," +
                    "MOMCREATEEDIT_CREATEDON," +
                    "MOMDATASTATE," +
                    "MOMUSERNAME) " +
                    "values (?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
            Integer result5 = jdbcutils.update(conn, reportingForWorkDetailSql, mxid, id, reportWorks.getNUM(), new UserData().getUserData(), "0", reportWork[i]);
            if (result5 == 0) {
                throw new RuntimeException("新增切法报工记录明细表数据失败！");
            }
        }

    }

    public static final String updateDisQtySql="update DGMOMPTDISPATCHORDER set FINISHEDNUM=FINISHEDNUM+?,PRODUCTIONSTATUS='1' where id=?";
    public static final String updateDisStatusSql="update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS='2' where id=? and FINISHEDNUM=qty ";
    public static final String selectDisStatusSql="select id,DISPATCHNUMBER from  DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? and HASDELETED='0' ";
    public static final String updateDisDetailQtySql="update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=REPORTQTY+? where id=?";

}
