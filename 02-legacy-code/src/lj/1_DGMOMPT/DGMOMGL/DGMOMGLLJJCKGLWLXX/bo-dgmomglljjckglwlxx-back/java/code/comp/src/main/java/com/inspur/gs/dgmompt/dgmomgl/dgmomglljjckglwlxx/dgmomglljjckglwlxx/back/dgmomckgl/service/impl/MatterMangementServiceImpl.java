package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.service.MatterMangementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.vo.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;


import io.swagger.models.auth.In;

import net.bytebuddy.implementation.bytecode.Throw;
import org.apache.ignite.internal.util.typedef.internal.S;
import org.apache.kafka.common.protocol.types.Field;

import javax.persistence.criteria.CriteriaBuilder;
import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialClob;
import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Date;

/**
 * @author LJ
 * @date 2023/7/24$
 * @see
 */
public class MatterMangementServiceImpl implements MatterMangementService {
    JDBCUtils jdbcutils=new JDBCUtils();
    @Override
    public JSONObject insertMatterMangement(MatterMangement matterMangement) {
        JSONObject JS = new JSONObject();
        JS.put("info", "新增数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Date d = new Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602,这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            //生成id
            String id=UUID.randomUUID().toString();
            matterMangement.setId(id);
            String bqlStatement = "insert into DGMOMPTDGMOMGLLJWLXX (id,momdatastate,mommaterialname,mommaterialcode,mommaterialtype,mommaterialstatus,momdiameter,momwallthickness,mommaterialquality,momunit,momnotes,momcreateedit_createdon,momcreateedit_lastchangedon) values(?,?,?,?,?,?,?,?,?,?,?," +
                    "TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),"+
                    "TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')"+
                    ")";
            jdbcutils.update(conn,bqlStatement,
                    matterMangement.getId(),
                            0,
                            matterMangement.getMommaterialname(),
                            matterMangement.getMommaterialcode(),
                            matterMangement.getMommaterialtype(),
                            matterMangement.getMommaterialstatus(),
                            matterMangement.getMomdiameter(),
                            matterMangement.getMomwallthickness(),
                            matterMangement.getMommaterialquality(),
                            matterMangement.getMomunit(),
                            matterMangement.getMomnotes()
                    );
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "新增数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;

    }

    @Override
    public JSONObject updateMatterMangement(MatterMangement matterMangement) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Date d = new Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602,这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            if(matterMangement.getId()==null){
                throw new RuntimeException();
            }

            String bqlStatement = "update DGMOMPTDGMOMGLLJWLXX set"+
                    " mommaterialname=?,"+
                    " mommaterialcode=?,"+
                    " mommaterialtype=?,"+
                    " mommaterialstatus=?,"+
                    " momdiameter=?,"+
                    " momwallthickness=?,"+
                    " mommaterialquality=?,"+
                    " momunit=?,"+
                    " momnotes=?,"+
                    " momcreateedit_lastchangedon=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')"+

                    " where id='"+matterMangement.getId()+"'";
            jdbcutils.update(conn,bqlStatement,
                    matterMangement.getMommaterialname(),
                    matterMangement.getMommaterialcode(),
                    matterMangement.getMommaterialtype(),
                    matterMangement.getMommaterialstatus(),
                    matterMangement.getMomdiameter(),
                    matterMangement.getMomwallthickness(),
                    matterMangement.getMommaterialquality(),
                    matterMangement.getMomunit(),
                    matterMangement.getMomnotes()
                    );
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "修改数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject deleteMatterMangement(List<String> ids) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        String deleteIds="";
        for (int i=0;i<ids.size();i++){

                if(i< ids.size()-1){
                    deleteIds=deleteIds+"'"+ids.get(i)+"',";
                }else
                    deleteIds=deleteIds+"'"+ids.get(i)+"'";
        }

        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql="select count(*) from DGMOMPTRKMX where momproductname in ("+deleteIds+")";
            BigDecimal count=jdbcutils.getValue(conn,sql);
            if (count.compareTo(new BigDecimal(0))==1){
                JS.put("info", "数据被引用,无法删除!");
                JS.put("status", 512);
                return JS;
            }
            String bqlStatement = "update DGMOMPTDGMOMGLLJWLXX set momdatastate='1' where id in("+deleteIds+")";
            jdbcutils.update(conn,bqlStatement);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "删除数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject selectMatterMangement(MatterMangementVo mangementVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<MatterMangement> matterMangements=new ArrayList<>();
            BigDecimal pageSum=new BigDecimal(0);
            if(!mangementVo.equals("")&& mangementVo != null){
                String sql="SELECT COUNT(*) pageSum FROM DGMOMPTDGMOMGLLJWLXX xx where ";
                String bqlStatement = "Select xx.id,xx.mommaterialname,xx.mommaterialcode,xx.mommaterialtype,xx.mommaterialstatus,xx.momdiameter,xx.momwallthickness,xx.mommaterialquality,xx.momunit,dbms_lob.substr(xx.momnotes) momnotes,TO_CHAR(xx.momcreateedit_createdon,'yyyy-MM-dd hh:mm:ss') momcreateedit_createdon,TO_CHAR(xx.momcreateedit_lastchangedon,'yyyy-MM-dd hh:mm:ss') momcreateedit_lastchangedon from (select xx.*,ROWNUM r from DGMOMPTDGMOMGLLJWLXX xx ";
                boolean b=true;
                bqlStatement=bqlStatement+" where";
                if (!mangementVo.getMommaterialname().equals("")&& mangementVo.getMommaterialname()!= null&&!mangementVo.getMommaterialname().isEmpty()){
                    if (b){
                        sql=sql+" xx.mommaterialname like '%"+mangementVo.getMommaterialname()+"%'";
                        bqlStatement=bqlStatement+" xx.mommaterialname like '%"+mangementVo.getMommaterialname()+"%'";
                        b=false;
                    }else{
                        sql=sql+" and xx.mommaterialname like '%"+mangementVo.getMommaterialname()+"%'";
                        bqlStatement=bqlStatement+" and xx.mommaterialname like '%"+mangementVo.getMommaterialname()+"%'";
                    }

                }
                if (!mangementVo.getMommaterialcode().equals("")&& mangementVo.getMommaterialcode()!= null&&!mangementVo.getMommaterialcode().isEmpty()){
                    if (b){
                        sql=sql+" xx.mommaterialcode like '%"+mangementVo.getMommaterialcode()+"%'";
                        bqlStatement=bqlStatement+" xx.mommaterialcode like '%"+mangementVo.getMommaterialcode()+"%'";
                        b=false;
                    }else{
                        sql=sql+" and xx.mommaterialcode like '%"+mangementVo.getMommaterialcode()+"%'";
                        bqlStatement=bqlStatement+" and xx.mommaterialcode like '%"+mangementVo.getMommaterialcode()+"%'";
                    }

                }
                if (!mangementVo.getMomwallthickness().equals("")&& mangementVo.getMomwallthickness()!= null&&!mangementVo.getMomwallthickness().isEmpty()){
                    if (b){
                        sql=sql+" xx.momwallthickness like '%"+mangementVo.getMomwallthickness()+"%'";
                        bqlStatement=bqlStatement+" xx.momwallthickness like '%"+mangementVo.getMomwallthickness()+"%'";
                        b=false;
                    }else{
                        sql=sql+" and xx.momwallthickness like '%"+mangementVo.getMomwallthickness()+"%'";
                        bqlStatement=bqlStatement+" and xx.momwallthickness like '%"+mangementVo.getMomwallthickness()+"%'";
                    }

                }
                if (!mangementVo.getMomdiameter().equals("")&& mangementVo.getMomdiameter()!= null&&!mangementVo.getMomdiameter().isEmpty()){
                    if (b){
                        sql=sql+" xx.momdiameter like '%"+mangementVo.getMomdiameter()+"%'";
                        bqlStatement=bqlStatement+" xx.momdiameter like '%"+mangementVo.getMomdiameter()+"%'";
                        b=false;
                    }else{
                        sql=sql+" and xx.momdiameter like %'"+mangementVo.getMomdiameter()+"'";
                        bqlStatement=bqlStatement+" and xx.momdiameter like '%"+mangementVo.getMomdiameter()+"%'";
                    }

                }
                if (!mangementVo.getMommaterialquality().equals("")&& mangementVo.getMommaterialquality()!= null&&!mangementVo.getMommaterialquality().isEmpty()){
                    if (b){
                        sql=sql+"  xx.mommaterialquality like '%"+mangementVo.getMommaterialquality()+"%'";
                        bqlStatement=bqlStatement+" xx.mommaterialquality like '%"+mangementVo.getMommaterialquality()+"%'";
                        b=false;
                    }else{
                        sql=sql+" and xx.mommaterialquality like '%"+mangementVo.getMommaterialquality()+"%'";
                        bqlStatement=bqlStatement+" and xx.mommaterialquality like '%"+mangementVo.getMommaterialquality()+"%'";
                    }

                }
                if (!mangementVo.getMommaterialstatus().equals("")&& mangementVo.getMommaterialstatus()!= null&&!mangementVo.getMommaterialstatus().isEmpty()){
                    if (b){
                        sql=sql+"  xx.mommaterialstatus = '"+mangementVo.getMommaterialstatus()+"'";
                        bqlStatement=bqlStatement+" xx.mommaterialstatus = '"+mangementVo.getMommaterialstatus()+"'";
                        b=false;
                    }else{
                        sql=sql+" and xx.mommaterialstatus = '"+mangementVo.getMommaterialstatus()+"'";
                        bqlStatement=bqlStatement+" and xx.mommaterialstatus = '"+mangementVo.getMommaterialstatus()+"'";
                    }

                }else {
                    if (b){
                        sql=sql+" xx.mommaterialstatus = '0'";
                        bqlStatement=bqlStatement+" xx.mommaterialstatus = '0'";
                        b=false;
                    }else{
                        sql=sql+" and xx.mommaterialstatus = '0'";
                        bqlStatement=bqlStatement+"and xx.mommaterialstatus = '0'";
                    }

                }
                bqlStatement=bqlStatement+" and xx.momdatastate ='0'";
                sql=sql+" and xx.momdatastate ='0'";
                if(mangementVo.getPageNumber()!=null&&mangementVo.getPageSize()!=null){
                    bqlStatement=bqlStatement+" and ROWNUM <="+mangementVo.getPageSize()*mangementVo.getPageNumber()+") xx where r>="+(mangementVo.getPageSize()*(mangementVo.getPageNumber()-1)+1);
                }else
                    bqlStatement=bqlStatement+" and ROWNUM <="+10+") xx where r>="+1;
                 matterMangements=jdbcutils.getForList(conn,MatterMangement.class,bqlStatement);
                 pageSum=jdbcutils.getValue(conn,sql);
            }

            JS.put("data",matterMangements);
            JS.put("pageSum",pageSum);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject selectMatterMangement() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            String bqlStatement = "Select xx.id,xx.mommaterialname,xx.mommaterialcode,xx.mommaterialtype,xx.mommaterialstatus,xx.momdiameter,xx.momwallthickness,xx.mommaterialquality,xx.momunit,dbms_lob.substr(xx.momnotes) momnotes,TO_CHAR(xx.momcreateedit_createdon,'yyyy-MM-dd hh:mm:ss') momcreateedit_createdon,TO_CHAR(xx.momcreateedit_lastchangedon,'yyyy-MM-dd hh:mm:ss') momcreateedit_lastchangedon from DGMOMPTDGMOMGLLJWLXX xx" +
                    " where xx.momdatastate ='0' and xx.mommaterialstatus='0'";
            List<MatterMangement> matterMangements=jdbcutils.getForList(conn,MatterMangement.class,bqlStatement);
            JS.put("data",matterMangements);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject modifyStatus(String id, String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改状态成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if(id.isEmpty()||status.isEmpty()){
                throw new RuntimeException("ID或Status不为空！");
            }
            String bqlStatement = "update DGMOMPTDGMOMGLLJWLXX set"+
                    " mommaterialstatus='"+ status+"'"+
                    " where id='"+id+"'";
            jdbcutils.update(conn,bqlStatement);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "修改状态失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getMaxCode() {
        CafSession curSession = CAFContext.current.getCurrentSession();

        JSONObject JS = new JSONObject();
        JS.put("info", "获取编码成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            String bqlStatement = "SELECT" +
                    " max( dx.SB ) mommaterialcode" +
                    " FROM" +
                    " ( SELECT xx.mommaterialcode, SUBSTR( xx.mommaterialcode, 3, length( xx.mommaterialcode ) - 2 ) sb FROM DGMOMPTDGMOMGLLJWLXX xx ) dx ";
            String maxCode=jdbcutils.getValue(conn,bqlStatement);
            JS.put("MaxCode",maxCode);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取编码失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject selectWarehousingList(WarehousingVo warehousingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql="SELECT COUNT(*) pageSum FROM ( SELECT DISTINCT dk.*," +
                    "dx.mommaterialname momproductname," +
                    "dm.mominspectioncode,ROWNUM r FROM" +
                    " DGMOMPTDGMOMGLLJCKGLWLRK dk," +
                    " DGMOMPTRKMX dm," +
                    " DGMOMPTDGMOMGLLJWLXX dx  where dm.PARENTID = dk.ID AND dx.id = dm.momproductname and dk.momdatastate='0' ";
            String bqlStatement = "SELECT  dk.id,dk.momproductnumber,dk.momnumber,dk.momwarehousingwarehouse,dk.momwarehousingunit,dk.momdocumenttime,dk.momdocumentstatus,dk.momdocumenttype,dk.mombranch,dk.momassignmentgroup, dk.momhandledby, dk.mominspectioncode,dk.MOMLENGTH momtotallength,dk.MOMQUANTITY momtotalnumber,dk.momproductname,dk.momworkorderremarks,TO_CHAR(dk.momwarehousingtime,'YYYY-MM-DD HH24:MI:SS.FF')  momwarehousingtime FROM ( " +
                    "SELECT" +
                    " d.*,ROWNUM r" +
                    " FROM (" +
                    " SELECT  " +
                    "dk.*," +
                    "dx.mommaterialname momproductname," +
                    "dm.mominspectioncode,dm.momproductnumber,dm.MOMLENGTH," +
                    "dm.MOMQUANTITY" +
                    " FROM DGMOMPTDGMOMGLLJCKGLWLRK  dk , DGMOMPTRKMX dm, DGMOMPTDGMOMGLLJWLXX dx where  dm.PARENTID=dk.ID  AND dx.id=dm.momproductname and dk.momdatastate='0' ";
            if (warehousingVo.getMomdiameter()!=null&&!warehousingVo.getMomdiameter().equals("")){
                sql=sql+" and dm.momdiameter like '%"+warehousingVo.getMomdiameter()+"%'";
                bqlStatement=bqlStatement+" and dm.momdiameter like '%"+warehousingVo.getMomdiameter()+"%'";
            }
            if (warehousingVo.getMomassignmentgroup()!=null&&!warehousingVo.getMomassignmentgroup().equals("")){
                sql=sql+" and dk.momassignmentgroup like '%"+warehousingVo.getMomassignmentgroup()+"%'";
                bqlStatement=bqlStatement+" and dk.momassignmentgroup like '%"+warehousingVo.getMomassignmentgroup()+"%'";
            }
            if (warehousingVo.getMombranch()!=null&&!warehousingVo.getMombranch().equals("")){
                sql=sql+" and dk.mombranch like '%"+warehousingVo.getMombranch()+"%'";
                bqlStatement=bqlStatement+" and dk.mombranch like '%"+warehousingVo.getMombranch()+"%'";
            }
            if (warehousingVo.getMomwallthickness()!=null&&!warehousingVo.getMomwallthickness().equals("")){
                sql=sql+" and dm.momwallthickness like '%"+warehousingVo.getMomwallthickness()+"%'";
                bqlStatement=bqlStatement+" and dm.momwallthickness like '%"+warehousingVo.getMomwallthickness()+"%'";
            }
            if (warehousingVo.getMomnumber()!=null&&!warehousingVo.getMomnumber().equals("")){
                sql=sql+" and dk.momnumber like '%"+warehousingVo.getMomnumber()+"%'";
                bqlStatement=bqlStatement+" and dk.momnumber like '%"+warehousingVo.getMomnumber()+"%'";
            }
            if (warehousingVo.getMomwarehousingwarehouse()!=null&&!warehousingVo.getMomwarehousingwarehouse().equals("")){
                sql=sql+" and dk.momwarehousingwarehouse like '%"+warehousingVo.getMomwarehousingwarehouse()+"%'";
                bqlStatement=bqlStatement+" and dk.momwarehousingwarehouse like '%"+warehousingVo.getMomwarehousingwarehouse()+"%'";
            }
            if (warehousingVo.getMomhandledby()!=null&&!warehousingVo.getMomhandledby().equals("")){
                sql=sql+" and dk.momhandledby like '%"+warehousingVo.getMomhandledby()+"%'";
                bqlStatement=bqlStatement+" and dk.momhandledby like '%"+warehousingVo.getMomhandledby()+"%'";
            }
            if (warehousingVo.getMomdocumenttimestart()!=null&&!warehousingVo.getMomdocumenttimestart().equals("")&&warehousingVo.getMomdocumenttimeend()!=null&&!warehousingVo.getMomdocumenttimeend().equals("")){
                sql=sql+" and TO_CHAR(to_date(dk.momdocumenttime,'yyyy-MM-dd hh24:mi:ss'),'yyyy-MM-dd')>= '" + warehousingVo.getMomdocumenttimestart() + "'";
                sql=sql+" and TO_CHAR(to_date(dk.momdocumenttime,'yyyy-MM-dd hh24:mi:ss'),'yyyy-MM-dd')<= '" + warehousingVo.getMomdocumenttimeend() + "'";

                bqlStatement=bqlStatement+" and TO_CHAR(to_date(dk.momdocumenttime,'yyyy-MM-dd hh24:mi:ss'),'yyyy-MM-dd')>= '" + warehousingVo.getMomdocumenttimestart() + "'";
                bqlStatement=bqlStatement+" and TO_CHAR(to_date(dk.momdocumenttime,'yyyy-MM-dd hh24:mi:ss'),'yyyy-MM-dd')<= '" + warehousingVo.getMomdocumenttimeend() + "'";
            }
            if (warehousingVo.getMomdocumentstatus()!=null&&!warehousingVo.getMomdocumentstatus().equals("")&&!warehousingVo.getMomdocumentstatus().equals("3")){
                sql=sql+" and dk.momdocumentstatus ='"+warehousingVo.getMomdocumentstatus()+"'";
                bqlStatement=bqlStatement+" and dk.momdocumentstatus ='"+warehousingVo.getMomdocumentstatus()+"'";
            }
                sql=sql+" AND ((dm.MOMREDFLUSHSTATE='0' and dk.MOMDOCUMENTSTATUS!='2') or (dk.MOMDOCUMENTSTATUS='2' and dm.MOMREDFLUSHSTATE='1')) ";
                bqlStatement=bqlStatement+" AND ((dm.MOMREDFLUSHSTATE='0' and dk.MOMDOCUMENTSTATUS!='2') or (dk.MOMDOCUMENTSTATUS='2' and dm.MOMREDFLUSHSTATE='1'))";
            if (warehousingVo.getMomproductname()!=null&&!warehousingVo.getMomproductname().equals("")){
                sql=sql+" and dx.MomMaterialName like '%"+warehousingVo.getMomproductname()+"%'";
                bqlStatement=bqlStatement+" and dx.MomMaterialName like '%"+warehousingVo.getMomproductname()+"%'";
            }
            if (warehousingVo.getMominspectioncode()!=null&&!warehousingVo.getMominspectioncode().equals("")){
                sql=sql+" and dm.MomProductNumber like '%"+warehousingVo.getMominspectioncode()+"%'";
                bqlStatement=bqlStatement+" and dm.MomProductNumber like '%"+warehousingVo.getMominspectioncode()+"%'";
            }
            if (warehousingVo.getMomdocumenttype()!=null&&!warehousingVo.getMomdocumenttype().equals("")){
                sql=sql+" and dk.momdocumenttype ='"+warehousingVo.getMomdocumenttype()+"'";
                bqlStatement=bqlStatement+" and dk.momdocumenttype ='"+warehousingVo.getMomdocumenttype()+"'";

            }
            bqlStatement=bqlStatement+" ORDER BY" +
                    " dk.momdocumenttime DESC,dk.MOMNUMBER DESC " +
                    ") d " +
                    "WHERE" +
                    " ROWNUM <=  " +warehousingVo.getPageSize()* warehousingVo.getPageNumber()+
                    ") dk " +
                    " WHERE" +
                    " dk.R >="+(warehousingVo.getPageSize()* (warehousingVo.getPageNumber()-1)+1);

            sql=sql+") ";
           BigDecimal pageSum=jdbcutils.getValue(conn,sql);
            List<WarehousingData> warehousingDataList=jdbcutils.getForList(conn, WarehousingData.class,bqlStatement);
            JS.put("pageSum",pageSum);
            JS.put("data",warehousingDataList);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }
    /**
     * String 转 byte[]
     * @param str 请求进入字符串
     * @return 返回byte[] 数组
     * @throws Exception 抛出错误
     */
    public byte[] readStream(String str) throws Exception {
        InputStream inStream=new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len = 0;
        while ((len = inStream.read(buffer)) != -1) {
            outStream.write(buffer, 0, len);
        }
        outStream.close();
        inStream.close();
        return outStream.toByteArray();
    }
    @Override
    public JSONObject insertWarehousing(WarehousingData warehousingData) {


        CafSession curSession = CAFContext.current.getCurrentSession();
        warehousingData.setMomhandledbyid(curSession.getUserId());
        JSONObject JS1 = new JSONObject();
        JS1.put("info", "新增入库数据成功!");
        JS1.put("status", 200);
        Connection conn = null;
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            if(warehousingData.getMomdocumentstatus().equals("1")&&(warehousingData.getMomdocumenttype().equals("2")||warehousingData.getMomdocumenttype().equals("3"))) {
                Map<String, Integer> map = new HashMap<>();
                for (WarehousingDetail warehousingDetail : warehousingData.getWarehousingDetails()) {
                    if (warehousingDetail.getMomredflushstate().equals("0")) {
                        Boolean b = map.containsKey(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength());
                        if (b) {
                            map.put(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength(), map.get(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength()) + Integer.parseInt(warehousingDetail.getMomquantity()));
                        } else
                            map.put(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength(), Integer.parseInt(warehousingDetail.getMomquantity()));
                    }
                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        String sql = "select id,momtotallength,momcomponentdrawingno,momjobnumber,mominspectioncode,momtotallength,momwarehousename,mommaterialname,momproductnumber,mommaterialtype,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength  from DGMOMPTDGMOMGLLJCKGLBMKCCX where MomMaterialName=? and MomProductNumber=? and mominspectioncode=? and momphysicallength=?";
                        CodingInventoryData codingInventoryData = jdbcutils.getInstance(conn, CodingInventoryData.class, sql, entry.getKey().split(",")[0], entry.getKey().split(",")[1], entry.getKey().split(",")[2], entry.getKey().split(",")[3]);
                        if (entry.getValue() > Integer.parseInt(codingInventoryData.getMomphysicalinventory())) {
                            JS1.put("info", "库存不足!");
                            JS1.put("status", 511);
                            return JS1;
                        }
                    }

                }
            }
            String uuid=UUID.randomUUID().toString();
            warehousingData.setId(uuid);
            String bqlStatement = "insert into DGMOMPTDGMOMGLLJCKGLWLRK (id,momwarehousingtime,momdocumentstatus,momtotallength,momtotalnumber,momassignmentgroup,mombranch,momdocumenttype,momhandledby,momhandledbyid,momwarehousingwarehouse,Momworkorderremarks,Momnumber,Momwarehousingunit,Momdocumenttime,momdatastate) values (?,TO_TIMESTAMP('"+timestamp+"','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            jdbcutils.update(conn,bqlStatement, uuid,
                            warehousingData.getMomdocumentstatus(),
                            warehousingData.getMomtotallength(),
                            warehousingData.getMomtotalnumber(),
                            warehousingData.getMomassignmentgroup(),
                            warehousingData.getMombranch(),
                            warehousingData.getMomdocumenttype(),
                            warehousingData.getMomhandledby(),
                            warehousingData.getMomhandledbyid(),
                            warehousingData.getMomwarehousingwarehouse(),
                            warehousingData.getMomworkorderremarks(),
                            warehousingData.getMomnumber(),
                            warehousingData.getMomwarehousingunit(),
                            warehousingData.getMomdocumenttime(),
                            0
                    );

            for ( WarehousingDetail warehousingDetail: warehousingData.getWarehousingDetails()){
                String uuid1=UUID.randomUUID().toString();
                if (warehousingData.getMomdocumentstatus().equals("1")&&warehousingDetail.getMomredflushstate().equals("0")){
                    String sql2="select id,momwarehousename,mommaterialname,momproductnumber,mommaterialtype,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength  from DGMOMPTDGMOMGLLJCKGLKCCX where MomMaterialName=? and MomProductNumber=?";
                    InventoryData inventoryData=jdbcutils.getInstance(conn,InventoryData.class,sql2,warehousingDetail.getMomproductname(),warehousingDetail.getMomproductnumber());
                    String sql4="select id,momtotallength,momcomponentdrawingno,momjobnumber,mominspectioncode,momtotallength,momwarehousename,mommaterialname,momproductnumber,mommaterialtype,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength  from DGMOMPTDGMOMGLLJCKGLBMKCCX where MomMaterialName=? and MomProductNumber=? and mominspectioncode=? and momphysicallength=?";
                    CodingInventoryData codingInventoryData=jdbcutils.getInstance(conn,CodingInventoryData.class,sql4,warehousingDetail.getMomproductname(),warehousingDetail.getMomproductnumber(),warehousingDetail.getMominspectioncode(),warehousingDetail.getMomlength());
                    String sql3="";
                    String sql5="";
                    if(codingInventoryData==null){
                        sql5="insert into DGMOMPTDGMOMGLLJCKGLBMKCCX(id,momcomponentdrawingno,momjobnumber,mominspectioncode,momtotallength,momwarehousename,mommaterialname,momproductnumber,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength)"
                                +"values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                        String totallength=(Float.parseFloat(warehousingDetail.getMomlength())*Integer.parseInt(warehousingDetail.getMomquantity()))+"";
                        jdbcutils.update(conn,sql5,
                                uuid1,
                                warehousingDetail.getMomcomponentdrawingno(),
                                warehousingDetail.getMomjobnumber(),
                                warehousingDetail.getMominspectioncode(),
                                totallength,
                                warehousingData.getMomwarehousingwarehouse(),
                                warehousingDetail.getMomproductname(),
                                warehousingDetail.getMomproductnumber(),
                                warehousingDetail.getMommaterialquality(),
                                warehousingDetail.getMomdiameter(),
                                warehousingDetail.getMomwallthickness(),
                                warehousingDetail.getMomunit(),
                                warehousingDetail.getMomquantity(),
                                warehousingDetail.getMomlength()
                                );
                    }else {
                        if (warehousingData.getMomdocumenttype().equals("0")||warehousingData.getMomdocumenttype().equals("1")){
                            codingInventoryData.setMomphysicalinventory((Integer.parseInt(codingInventoryData.getMomphysicalinventory())+Integer.parseInt(warehousingDetail.getMomquantity()))+"");
                            codingInventoryData.setMomtotallength((Float.parseFloat(codingInventoryData.getMomtotallength())+Integer.parseInt(warehousingDetail.getMomquantity())*Float.parseFloat(warehousingDetail.getMomlength()))+"");
                            sql5="update  DGMOMPTDGMOMGLLJCKGLBMKCCX set Momphysicalinventory=?, momtotallength=? where id=?";
                            jdbcutils.update(conn,sql5,codingInventoryData.getMomphysicalinventory(),codingInventoryData.getMomtotallength(),codingInventoryData.getId());
                        }else if(warehousingData.getMomdocumenttype().equals("2")||warehousingData.getMomdocumenttype().equals("3")){
                            codingInventoryData.setMomphysicalinventory((Integer.parseInt(codingInventoryData.getMomphysicalinventory())-Integer.parseInt(warehousingDetail.getMomquantity()))+"");
                            codingInventoryData.setMomtotallength((Float.parseFloat(codingInventoryData.getMomtotallength())-Integer.parseInt(warehousingDetail.getMomquantity())*Float.parseFloat(warehousingDetail.getMomlength()))+"");
                            sql5="update  DGMOMPTDGMOMGLLJCKGLBMKCCX set Momphysicalinventory=?, momtotallength=? where id=?";
                            jdbcutils.update(conn,sql5,codingInventoryData.getMomphysicalinventory(),codingInventoryData.getMomtotallength(),codingInventoryData.getId());
                        }
                    }
                    if(inventoryData==null){
                        sql3="insert into DGMOMPTDGMOMGLLJCKGLKCCX(id,momwarehousename,mommaterialname,momproductnumber,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength)"
                                +"values(?,?,?,?,?,?,?,?,?,?)";
                        jdbcutils.update(conn,sql3,
                                uuid1,
                                warehousingData.getMomwarehousingwarehouse(),
                                warehousingDetail.getMomproductname(),
                                warehousingDetail.getMomproductnumber(),
                                warehousingDetail.getMommaterialquality(),
                                warehousingDetail.getMomdiameter(),
                                warehousingDetail.getMomwallthickness(),
                                warehousingDetail.getMomunit(),
                                warehousingDetail.getMomquantity(),
                                Float.parseFloat(warehousingDetail.getMomlength())*Integer.parseInt(warehousingDetail.getMomquantity())
                        );
                    }else {
                        if (warehousingData.getMomdocumenttype().equals("0") || warehousingData.getMomdocumenttype().equals("1")) {
                            inventoryData.setMomphysicalinventory((Integer.parseInt(inventoryData.getMomphysicalinventory()) + Integer.parseInt(warehousingDetail.getMomquantity())) + "");
                            inventoryData.setMomphysicallength((Float.parseFloat(inventoryData.getMomphysicallength()) + Integer.parseInt(warehousingDetail.getMomquantity()) * Float.parseFloat(warehousingDetail.getMomlength())) + "");
                            sql3 = "update  DGMOMPTDGMOMGLLJCKGLKCCX set Momphysicalinventory=?,Momphysicallength=? where id=?";
                            jdbcutils.update(conn, sql3, inventoryData.getMomphysicalinventory(), inventoryData.getMomphysicallength(), inventoryData.getId());
                        } else if (warehousingData.getMomdocumenttype().equals("2") || warehousingData.getMomdocumenttype().equals("3")) {
                            inventoryData.setMomphysicalinventory((Integer.parseInt(inventoryData.getMomphysicalinventory()) - Integer.parseInt(warehousingDetail.getMomquantity())) + "");
                            inventoryData.setMomphysicallength((Float.parseFloat(inventoryData.getMomphysicallength()) - Integer.parseInt(warehousingDetail.getMomquantity()) * Float.parseFloat(warehousingDetail.getMomlength())) + "");
                            sql3 = "update  DGMOMPTDGMOMGLLJCKGLKCCX set Momphysicalinventory=?,Momphysicallength=? where id=?";
                            jdbcutils.update(conn, sql3, inventoryData.getMomphysicalinventory(), inventoryData.getMomphysicallength(), inventoryData.getId());
                        }
                    }
                }
                if(warehousingDetail.getMomredflushstate()==null||warehousingDetail.getMomredflushstate().equals("")){
                    warehousingDetail.setMomredflushstate("0");
                }

                String sql = "insert into DGMOMPTRKMX (id,parentid,momproductname,momproductnumber,mominspectioncode,momspecifications,mommaterialquality,momdiameter,momwallthickness,momunit,momquantity,momlength,momnotes,momjobnumber,momredflushstate,momcomponentdrawingno) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)" ;
                jdbcutils.update(conn,sql,
                        uuid1,
                        warehousingData.getId(),
                        warehousingDetail.getMomproductname(),
                        warehousingDetail.getMomproductnumber(),
                        warehousingDetail.getMominspectioncode(),
                        warehousingDetail.getMomspecifications(),
                        warehousingDetail.getMommaterialquality(),
                        warehousingDetail.getMomdiameter(),
                        warehousingDetail.getMomwallthickness(),
                        warehousingDetail.getMomunit(),
                        warehousingDetail.getMomquantity(),
                        warehousingDetail.getMomlength(),
                        warehousingDetail.getMomnotes(),
                        warehousingDetail.getMomjobnumber(),
                        0,
                        warehousingDetail.getMomcomponentdrawingno()
                );
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS1.put("info", e.getMessage());
            }
            JS1.put("info", "新增数据失败!");
            JS1.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS1;
    }

    @Override
    public JSONObject updateWarehousing(WarehousingData warehousingData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改入库数据成功!");
        JS.put("status", 200);
        CafSession curSession = CAFContext.current.getCurrentSession();
        if(!curSession.getUserId().equals(warehousingData.getMomhandledbyid())){
            JS.put("info", "非创建人不得修改!");
            JS.put("status", 511);
            return JS;
        }
        Connection conn = null;
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if(warehousingData.getMomdocumentstatus().equals("1")&&(warehousingData.getMomdocumenttype().equals("2")||warehousingData.getMomdocumenttype().equals("3"))){
                Map<String,Integer> map=new HashMap<>();
                for (WarehousingDetail warehousingDetail:warehousingData.getWarehousingDetails()) {
                    if (warehousingDetail.getMomredflushstate().equals("0")) {
                        Boolean b = map.containsKey(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength());
                        if (b) {
                            map.put(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength(), map.get(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength()) + Integer.parseInt(warehousingDetail.getMomquantity()));
                        } else
                            map.put(warehousingDetail.getMomproductname() + "," + warehousingDetail.getMomproductnumber() + "," + warehousingDetail.getMominspectioncode() + "," + warehousingDetail.getMomlength(), Integer.parseInt(warehousingDetail.getMomquantity()));
                    }
                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        String sql = "select id,momtotallength,momcomponentdrawingno,momjobnumber,mominspectioncode,momtotallength,momwarehousename,mommaterialname,momproductnumber,mommaterialtype,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength  from DGMOMPTDGMOMGLLJCKGLBMKCCX where MomMaterialName=? and MomProductNumber=? and mominspectioncode=? and momphysicallength=?";
                        CodingInventoryData codingInventoryData = jdbcutils.getInstance(conn, CodingInventoryData.class, sql, entry.getKey().split(",")[0], entry.getKey().split(",")[1], entry.getKey().split(",")[2], entry.getKey().split(",")[3]);
                        if (entry.getValue() > Integer.parseInt(codingInventoryData.getMomphysicalinventory())) {
                            JS.put("info", "库存不足!");
                            JS.put("status", 511);
                            return JS;
                        }
                    }
                }
            }
            String sql1="delete  from DGMOMPTRKMX where parentid='"+warehousingData.getId()+"'";
            jdbcutils.update(conn,sql1);
            String uuid=UUID.randomUUID().toString();
            String bqlStatement = "update  DGMOMPTDGMOMGLLJCKGLWLRK set " +
                    " momdocumentstatus=?,"+
                    " momassignmentgroup=?,"+
                    " mombranch=?,"+
                    " momdocumenttype=?,"+
                    " momhandledby=?,"+
                    " momhandledbyid=?,"+
                    " momwarehousingwarehouse=?,"+
                    " Momworkorderremarks=?,"+
                    " Momnumber=?,"+
                    " Momwarehousingunit=?,"+
                    " Momdocumenttime=?,"+
                    "momwarehousingtime=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),"+
                    " momtotallength=?,"+
                    " momtotalnumber=?"+
                    " where id=?";
            jdbcutils.update(conn,bqlStatement,
                    warehousingData.getMomdocumentstatus(),
                    warehousingData.getMomassignmentgroup(),
                    warehousingData.getMombranch(),
                    warehousingData.getMomdocumenttype(),
                    warehousingData.getMomhandledby(),
                    warehousingData.getMomhandledbyid(),
                    warehousingData.getMomwarehousingwarehouse(),
                    warehousingData.getMomworkorderremarks(),
                    warehousingData.getMomnumber(),
                    warehousingData.getMomwarehousingunit(),
                    warehousingData.getMomdocumenttime(),
                    warehousingData.getMomtotallength(),
                    warehousingData.getMomtotalnumber(),
                    warehousingData.getId()
            );

            for ( WarehousingDetail warehousingDetail: warehousingData.getWarehousingDetails()){
                if (warehousingData.getMomdocumentstatus().equals("1")&&warehousingDetail.getMomredflushstate().equals("0")) {
                    String uuid1=UUID.randomUUID().toString();
                    String sql2 = "select id,momwarehousename,mommaterialname,momproductnumber,mommaterialtype,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength  from DGMOMPTDGMOMGLLJCKGLKCCX where MomMaterialName=? and MomProductNumber=?";
                    InventoryData inventoryData = jdbcutils.getInstance(conn, InventoryData.class, sql2, warehousingDetail.getMomproductname(), warehousingDetail.getMomproductnumber());
                    String sql4="select id,momtotallength,momcomponentdrawingno,momjobnumber,mominspectioncode,momtotallength,momwarehousename,mommaterialname,momproductnumber,mommaterialtype,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength  from DGMOMPTDGMOMGLLJCKGLBMKCCX where MomMaterialName=? and MomProductNumber=? and mominspectioncode=? and momphysicallength=?";
                    CodingInventoryData codingInventoryData=jdbcutils.getInstance(conn,CodingInventoryData.class,sql4,warehousingDetail.getMomproductname(),warehousingDetail.getMomproductnumber(),warehousingDetail.getMominspectioncode(),warehousingDetail.getMomlength());
                    String sql5="";
                    if(codingInventoryData==null){
                        sql5="insert into DGMOMPTDGMOMGLLJCKGLBMKCCX(id,momcomponentdrawingno,momjobnumber,mominspectioncode,momtotallength,momwarehousename,mommaterialname,momproductnumber,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength)"
                                +"values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                        jdbcutils.update(conn,sql5,
                                uuid1,
                                warehousingDetail.getMomcomponentdrawingno(),
                                warehousingDetail.getMomjobnumber(),
                                warehousingDetail.getMominspectioncode(),
                                Float.parseFloat(warehousingDetail.getMomlength())*Integer.parseInt(warehousingDetail.getMomquantity()),
                                warehousingData.getMomwarehousingwarehouse(),
                                warehousingDetail.getMomproductname(),
                                warehousingDetail.getMomproductnumber(),
                                warehousingDetail.getMommaterialquality(),
                                warehousingDetail.getMomdiameter(),
                                warehousingDetail.getMomwallthickness(),
                                warehousingDetail.getMomunit(),
                                warehousingDetail.getMomquantity(),
                                warehousingDetail.getMomlength()
                        );
                    }else {
                        if (warehousingData.getMomdocumenttype().equals("0")||warehousingData.getMomdocumenttype().equals("1")){
                            codingInventoryData.setMomphysicalinventory((Integer.parseInt(codingInventoryData.getMomphysicalinventory())+Integer.parseInt(warehousingDetail.getMomquantity()))+"");
                            codingInventoryData.setMomtotallength((Float.parseFloat(codingInventoryData.getMomtotallength())+Integer.parseInt(warehousingDetail.getMomquantity())*Float.parseFloat(warehousingDetail.getMomlength()))+"");
                            sql5="update  DGMOMPTDGMOMGLLJCKGLBMKCCX set Momphysicalinventory=?, momtotallength=? where id=?";
                            jdbcutils.update(conn,sql5,codingInventoryData.getMomphysicalinventory(),codingInventoryData.getMomtotallength(),codingInventoryData.getId());
                        }else if(warehousingData.getMomdocumenttype().equals("2")||warehousingData.getMomdocumenttype().equals("3")){
                            codingInventoryData.setMomphysicalinventory((Integer.parseInt(codingInventoryData.getMomphysicalinventory())-Integer.parseInt(warehousingDetail.getMomquantity()))+"");
                            codingInventoryData.setMomtotallength((Float.parseFloat(codingInventoryData.getMomtotallength())-Integer.parseInt(warehousingDetail.getMomquantity())*Float.parseFloat(warehousingDetail.getMomlength()))+"");
                            sql5="update  DGMOMPTDGMOMGLLJCKGLBMKCCX set Momphysicalinventory=?, momtotallength=? where id=?";
                            jdbcutils.update(conn,sql5,codingInventoryData.getMomphysicalinventory(),codingInventoryData.getMomtotallength(),codingInventoryData.getId());
                        }
                    }
                    String sql3 = "";

                    if (inventoryData == null) {
                        sql3 = "insert into DGMOMPTDGMOMGLLJCKGLKCCX(id,momwarehousename,mommaterialname,momproductnumber,mommaterialquality,momdiameter,momwallthickness,momunit,momphysicalinventory,momphysicallength)"
                                + "values(?,?,?,?,?,?,?,?,?,?)";
                        jdbcutils.update(conn, sql3,
                                uuid1,
                                warehousingData.getMomwarehousingwarehouse(),
                                warehousingDetail.getMomproductname(),
                                warehousingDetail.getMomproductnumber(),
                                warehousingDetail.getMommaterialquality(),
                                warehousingDetail.getMomdiameter(),
                                warehousingDetail.getMomwallthickness(),
                                warehousingDetail.getMomunit(),
                                warehousingData.getMomtotalnumber(),
                                Float.parseFloat(warehousingDetail.getMomlength())*Integer.parseInt(warehousingDetail.getMomquantity())
                        );
                    } else {
                        if (warehousingData.getMomdocumenttype().equals("0") || warehousingData.getMomdocumenttype().equals("1")) {
                            inventoryData.setMomphysicalinventory((Integer.parseInt(inventoryData.getMomphysicalinventory()) + Integer.parseInt(warehousingDetail.getMomquantity())) + "");
                            inventoryData.setMomphysicallength((Float.parseFloat(inventoryData.getMomphysicallength()) + Integer.parseInt(warehousingDetail.getMomquantity()) * Float.parseFloat(warehousingDetail.getMomlength())) + "");
                            sql3 = "update  DGMOMPTDGMOMGLLJCKGLKCCX set Momphysicalinventory=?,Momphysicallength=? where id=?";
                            jdbcutils.update(conn, sql3, inventoryData.getMomphysicalinventory(), inventoryData.getMomphysicallength(), inventoryData.getId());
                        } else if (warehousingData.getMomdocumenttype().equals("2") || warehousingData.getMomdocumenttype().equals("3")) {
                            inventoryData.setMomphysicalinventory((Integer.parseInt(inventoryData.getMomphysicalinventory()) - Integer.parseInt(warehousingDetail.getMomquantity())) + "");
                            inventoryData.setMomphysicallength((Float.parseFloat(inventoryData.getMomphysicallength()) - Integer.parseInt(warehousingDetail.getMomquantity()) * Float.parseFloat(warehousingDetail.getMomlength())) + "");
                            sql3 = "update  DGMOMPTDGMOMGLLJCKGLKCCX set Momphysicalinventory=?,Momphysicallength=? where id=?";
                            jdbcutils.update(conn, sql3, inventoryData.getMomphysicalinventory(), inventoryData.getMomphysicallength(), inventoryData.getId());
                        }
                    }
                }
                if(warehousingDetail.getMomredflushstate()==null||warehousingDetail.getMomredflushstate().equals("")){
                    warehousingDetail.setMomredflushstate("0");
                }
                if(warehousingDetail.getMomnotes()!=null){
                    Blob momNotes=new SerialBlob(readStream(warehousingDetail.getMomnotes()));
                }
                    String uuid1=UUID.randomUUID().toString();
                    warehousingDetail.setId(uuid1);
                String sql = "insert into DGMOMPTRKMX (id,parentid,momproductname,momproductnumber,mominspectioncode,momspecifications,mommaterialquality,momdiameter,momwallthickness,momunit,momquantity,momlength,momnotes,momjobnumber,momredflushstate,momcomponentdrawingno) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)" ;
                jdbcutils.update(conn,sql,
                        uuid1,
                        warehousingData.getId(),
                        warehousingDetail.getMomproductname(),
                        warehousingDetail.getMomproductnumber(),
                        warehousingDetail.getMominspectioncode(),
                        warehousingDetail.getMomspecifications(),
                        warehousingDetail.getMommaterialquality(),
                        warehousingDetail.getMomdiameter(),
                        warehousingDetail.getMomwallthickness(),
                        warehousingDetail.getMomunit(),
                        warehousingDetail.getMomquantity(),
                        warehousingDetail.getMomlength(),
                        warehousingDetail.getMomnotes(),
                        warehousingDetail.getMomjobnumber(),
                        warehousingDetail.getMomredflushstate(),
                        warehousingDetail.getMomcomponentdrawingno()
                );
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
                JS.put("info", "修改入库数据失败!");
                JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject deleteWarehousing(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除数据成功!");
        JS.put("status", 200);
        CafSession curSession = CAFContext.current.getCurrentSession();

        Connection conn = null;
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql="select momhandledbyid  from DGMOMPTDGMOMGLLJCKGLWLRK where id='"+id+"'";
            String momhandledbyid=jdbcutils.getValue(conn,sql);
            if(!curSession.getUserId().equals(momhandledbyid)){
                JS.put("info", "非创建人不得修改!");
                JS.put("status", 511);
                return JS;
            }
            String sql1="update   DGMOMPTDGMOMGLLJCKGLWLRK set momdatastate='1' where id='"+id+"'";
           jdbcutils.update(conn,sql1);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "删除数据失败!");
            JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getWarehousingMessage(String nowdate,String status) {
        CafSession curSession = CAFContext.current.getCurrentSession();
        WarehousingData warehousingData=new WarehousingData();
         warehousingData.setMomhandledby(curSession.getUserName());
        warehousingData.setMomhandledbyid(curSession.getUserId());
        warehousingData.setMombranch(curSession.getSysOrgName());
        JSONObject JS = new JSONObject();
        JS.put("info", "获取编码成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql="SELECT " +
                    " max( dx.SB ) momnumber" +
                    " FROM " +
                    "( SELECT SUBSTR( xx.momnumber, 12, length( xx.momnumber ) - 2 ) sb FROM DGMOMPTDGMOMGLLJCKGLWLRK xx where xx.momdocumenttype='"+status+"' and xx.momnumber like '%"+nowdate+"%' and xx.momdatastate='0') dx ";

            String codenumber=jdbcutils.getValue(conn,sql);
            String code="";
            Integer integer=0;
            if(codenumber!=null&&!codenumber.equals("")) {
                integer = Integer.parseInt(codenumber) + 1;
            }

            String s=integer.toString();
            if(status.equals("0")||Integer.parseInt(status)==0||status=="0"){
                if(codenumber==null||codenumber.equals("")){
                    code="RKD"+nowdate+"0001";
                }
                else if (codenumber.length()<=4&&(!codenumber.equals("9999")||codenumber=="9999")){

                    for (int i=0;i<(codenumber.length()-integer.toString().length());i++){
                        s="0"+s;
                    }
                    code="RKD"+nowdate+s;
                }else
                    code="RKD"+nowdate+s;


            }else if (status.equals("1")||Integer.parseInt(status)==1||status=="1"){
                if(codenumber==null||codenumber.equals("")){
                    code="TKD"+nowdate+"0001";
                }
                else if (codenumber.length()<=4&&(!codenumber.equals("9999")||codenumber=="9999")){

                    for (int i=0;i<(codenumber.length()-integer.toString().length());i++){
                        s="0"+s;
                    }
                    code="TKD"+nowdate+s;
                }else
                    code="TKD"+nowdate+s;
            }else if (status.equals("2")||Integer.parseInt(status)==2||status=="2"){
                if(codenumber==null||codenumber.equals("")){
                    code="CKD"+nowdate+"0001";
                }
                else if (codenumber.length()<=4&&(!codenumber.equals("9999")||codenumber=="9999")){

                    for (int i=0;i<(codenumber.length()-integer.toString().length());i++){
                        s="0"+s;
                    }
                    code="CKD"+nowdate+s;
                }else
                    code="CKD"+nowdate+s;
            }else if (status.equals("3")||Integer.parseInt(status)==3||status=="3"){
                if(codenumber==null||codenumber.equals("")){
                    code="BSD"+nowdate+"0001";
                }
                else if (codenumber.length()<=4&&(!codenumber.equals("9999")||codenumber=="9999")){

                    for (int i=0;i<(codenumber.length()-integer.toString().length());i++){
                        s="0"+s;
                    }
                    code="BSD"+nowdate+s;
                }else
                    code="BSD"+nowdate+s;
            }

            warehousingData.setMomnumber(code);
            String sql1="select dl.MOMTEAMNAME from DGMOMPTABOUTUSERS ds,DGMOMPTDGMOMGLHQYBZGL dl where ds.MOMEMPLOYEEID='"+curSession.getUserId()+"' and ds.PARENTID=dl.id";
            warehousingData.setMomassignmentgroup(jdbcutils.getValue(conn,sql1));
            JS.put("data",warehousingData);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取编码失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject modifyWarehousingData(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            String bqlStatement = "SELECT  dk.id,dk.momnumber,dk.momwarehousingwarehouse,dk.momwarehousingunit,dk.momdocumenttime,dk.momdocumentstatus,dk.momdocumenttype,dk.mombranch,dk.momassignmentgroup, dk.momhandledby,dk.momhandledbyid,dk.momtotallength,dk.momtotalnumber,dk.momworkorderremarks FROM DGMOMPTDGMOMGLLJCKGLWLRK dk where dk.id='"+id+"'  and dk.momdatastate='0'";
            WarehousingData warehousingData=jdbcutils.getInstance(conn,WarehousingData.class,bqlStatement);

            String sql="select id,parentid,momproductname,momproductnumber,mominspectioncode,momspecifications,mommaterialquality,momdiameter,momwallthickness,momunit,momquantity,momlength,momjobnumber,momcomponentdrawingno,momnotes notes,momredflushstate from DGMOMPTRKMX where parentid='"+id+"'";
            List<WarehousingDetail> warehousingDetails=jdbcutils.getForList(conn,WarehousingDetail.class,sql);

            for (WarehousingDetail warehousingDetail:warehousingDetails){

                List<CodingInventoryData> list=(List<CodingInventoryData>) getInspectioncodeData(warehousingDetail.getMomproductname()).get("data");
                warehousingDetail.setCodelist(list);
                if(warehousingDetail.getNotes()!=null){
                    warehousingDetail.setMomnotes(ClobToString(warehousingDetail.getNotes()));
                    warehousingDetail.setNotes(null);
                }

            }
            warehousingData.setWarehousingDetails(warehousingDetails);
            JS.put("data",warehousingData);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject copyWarehousingData(String id) {

        JSONObject JS = new JSONObject();
        JS.put("info", "复制数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            String bqlStatement = "select id, momnumber, momwarehousingunit, momwarehousingwarehouse, mombranch, momassignmentgroup, momhandledby, momdocumenttime, momdocumenttype, momworkorderremarks, momdocumentstatus, momhandledbyid, momtotallength, momtotalnumber, TO_CHAR(momwarehousingtime,'yyyy-MM-dd hh:mm:ss') momwarehousingtime  from DGMOMPTDGMOMGLLJCKGLWLRK "+
                    " where id='"+id+"'";
           WarehousingData warehousingData= jdbcutils.getInstance(conn,WarehousingData.class,bqlStatement);
           String sql1="select id,parentid,momproductname,momproductnumber,mominspectioncode,momspecifications,mommaterialquality,momdiameter,momwallthickness,momunit,momquantity,momlength,momjobnumber,momcomponentdrawingno,momnotes notes,momredflushstate from DGMOMPTRKMX where parentid='"+id+"' and momredflushstate!=2";
           List<WarehousingDetail> warehousingDetails=jdbcutils.getForList(conn,WarehousingDetail.class,sql1);
                Integer totalNumber=0;
                Float totalLength=0.0f;
            for (WarehousingDetail warehousingDetail:warehousingDetails){

                if (warehousingDetail.getNotes()!=null){
                    warehousingDetail.setMomnotes(ClobToString(warehousingDetail.getNotes()));
                    warehousingDetail.setNotes(null);
                }
                if (warehousingDetail.getMomlength()!=null){
                    totalLength=totalLength+Float.parseFloat(warehousingDetail.getMomlength())*Integer.parseInt(warehousingDetail.getMomquantity());
                }
                if (warehousingDetail.getMomquantity()!=null){
                   totalNumber=totalNumber+Integer.parseInt(warehousingDetail.getMomquantity());
                }
            }
                warehousingData.setMomtotallength(String.valueOf(totalLength));
                warehousingData.setMomtotalnumber(String.valueOf(totalNumber));
                warehousingData.setWarehousingDetails(warehousingDetails);
                LocalDate date = LocalDate.now();
                JSONObject js=getWarehousingMessage(date.toString().replace("-",""),warehousingData.getMomdocumenttype());
                WarehousingData data=(WarehousingData) js.get("data");
                String code=((WarehousingData) js.get("data")).getMominspectioncode();
                warehousingData.setMomnumber(((WarehousingData) js.get("data")).getMomnumber());
                warehousingData.setMomhandledby(((WarehousingData) js.get("data")).getMomhandledby());
                warehousingData.setMomhandledbyid(((WarehousingData) js.get("data")).getMomhandledbyid());
                warehousingData.setMomdocumentstatus("0");
                warehousingData.setMombranch(((WarehousingData) js.get("data")).getMombranch());
               JSONObject json=insertWarehousing(warehousingData);
               if((Integer) json.get("status")==200){
                   conn.commit();
               }else {
                   JS.put("info", "复制数据失败!");
                   JS.put("status", 510);
                   return JS;
               }

        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "复制数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject redFlush(WarehousingData warehousingData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改入库数据成功!");
        JS.put("status", 200);
        CafSession curSession = CAFContext.current.getCurrentSession();
        if(!curSession.getUserId().equals(warehousingData.getMomhandledbyid())){
            JS.put("info", "非创建人不得修改!");
            JS.put("status", 511);
            return JS;
        }
        Connection conn = null;
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if( warehousingData!=null&&warehousingData.getWarehousingDetails()!=null){
                Integer totalnumber=0;
                Float totallength=0.0f;

            for ( WarehousingDetail warehousingDetail: warehousingData.getWarehousingDetails()){
                String sql3="select id,momphysicalinventory,momphysicallength from DGMOMPTDGMOMGLLJCKGLKCCX where mommaterialname=? and momproductnumber=?";
                String sql4="select id,momphysicalinventory,momtotallength from DGMOMPTDGMOMGLLJCKGLBMKCCX where mommaterialname=? and momproductnumber=? and mominspectioncode=? and momphysicallength=?";
                InventoryData inventoryData=jdbcutils.getInstance(conn,InventoryData.class,sql3,warehousingDetail.getMomproductname(),warehousingDetail.getMomproductnumber());
                CodingInventoryData codingInventoryData=jdbcutils.getInstance(conn,CodingInventoryData.class,sql4,warehousingDetail.getMomproductname(),warehousingDetail.getMomproductnumber(),warehousingDetail.getMominspectioncode(),warehousingDetail.getMomlength());
               if (inventoryData!=null&&codingInventoryData!=null&&warehousingData.getMomdocumentstatus().equals("1")) {
                   String sql5 = "update DGMOMPTDGMOMGLLJCKGLKCCX set Momphysicalinventory=?, Momphysicallength=? where id=?";
                   String sql6 = "update DGMOMPTDGMOMGLLJCKGLBMKCCX set Momphysicalinventory=?, momtotallength=? where id=?";
                   if (warehousingData.getMomdocumenttype().equals("0") || warehousingData.getMomdocumenttype().equals("1")) {
                       inventoryData.setMomphysicalinventory(String.valueOf(Integer.parseInt(inventoryData.getMomphysicalinventory()) - Integer.parseInt(warehousingDetail.getMomquantity())));
                       inventoryData.setMomphysicallength(String.valueOf(Float.parseFloat(inventoryData.getMomphysicallength()) - Float.parseFloat(warehousingDetail.getMomlength()) * Integer.parseInt(warehousingDetail.getMomquantity())));
                       codingInventoryData.setMomphysicalinventory(String.valueOf(Integer.parseInt(codingInventoryData.getMomphysicalinventory()) - Integer.parseInt(warehousingDetail.getMomquantity())));
                       codingInventoryData.setMomtotallength(String.valueOf(Float.parseFloat(codingInventoryData.getMomtotallength()) - Float.parseFloat(warehousingDetail.getMomlength()) * Integer.parseInt(warehousingDetail.getMomquantity())));


                   } else if (warehousingData.getMomdocumenttype().equals("2") || warehousingData.getMomdocumenttype().equals("3")) {
                       inventoryData.setMomphysicalinventory(String.valueOf(Integer.parseInt(inventoryData.getMomphysicalinventory()) + Integer.parseInt(warehousingDetail.getMomquantity())));
                       inventoryData.setMomphysicallength(String.valueOf(Float.parseFloat(inventoryData.getMomphysicallength()) + Float.parseFloat(warehousingDetail.getMomlength()) * Integer.parseInt(warehousingDetail.getMomquantity())));
                       codingInventoryData.setMomphysicalinventory(String.valueOf(Integer.parseInt(codingInventoryData.getMomphysicalinventory()) + Integer.parseInt(warehousingDetail.getMomquantity())));
                       codingInventoryData.setMomtotallength(String.valueOf(Float.parseFloat(codingInventoryData.getMomtotallength()) + Float.parseFloat(warehousingDetail.getMomlength()) * Integer.parseInt(warehousingDetail.getMomquantity())));

                   }
                   jdbcutils.update(conn, sql5, inventoryData.getMomphysicalinventory(), inventoryData.getMomphysicallength(), inventoryData.getId());
                   jdbcutils.update(conn,sql6,codingInventoryData.getMomphysicalinventory(),codingInventoryData.getMomtotallength(),codingInventoryData.getId());
               }
                totallength=totallength+(Integer.parseInt(warehousingDetail.getMomquantity())*Float.parseFloat(warehousingDetail.getMomlength()));
                totalnumber=totalnumber+Integer.parseInt(warehousingDetail.getMomquantity());
                String uuid1=UUID.randomUUID().toString();
                String sql = "insert into DGMOMPTRKMX (id,parentid,momproductname,momproductnumber,mominspectioncode,momspecifications,mommaterialquality,momdiameter,momwallthickness,momunit,momquantity,momlength,momnotes,momjobnumber,momredflushstate,momcomponentdrawingno) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)" ;
                jdbcutils.update(conn,sql,
                        uuid1,
                        warehousingData.getId(),
                        warehousingDetail.getMomproductname(),
                        warehousingDetail.getMomproductnumber(),
                        warehousingDetail.getMominspectioncode(),
                        warehousingDetail.getMomspecifications(),
                        warehousingDetail.getMommaterialquality(),
                        warehousingDetail.getMomdiameter(),
                        warehousingDetail.getMomwallthickness(),
                        warehousingDetail.getMomunit(),
                        "-"+warehousingDetail.getMomquantity(),
                        "-"+warehousingDetail.getMomlength(),
                        warehousingDetail.getMomnotes(),
                        warehousingDetail.getMomjobnumber(),
                                2,
                        warehousingDetail.getMomcomponentdrawingno()
                        );
                String sql2="update DGMOMPTRKMX set momredflushstate='1' where id='"+warehousingDetail.getId()+"'";
                jdbcutils.update(conn,sql2);

            }
                warehousingData.setMomtotalnumber(String.valueOf(Integer.parseInt(warehousingData.getMomtotalnumber())-totalnumber));
                warehousingData.setMomtotallength(String.valueOf(Float.parseFloat(warehousingData.getMomtotallength())-totallength));
            String sql3="SELECT COUNT(*) FROM ( SELECT DISTINCT MOMREDFLUSHSTATE FROM DGMOMPTRKMX  where PARENTID='"+warehousingData.getId()+"')";
                 BigDecimal count=jdbcutils.getValue(conn,sql3);
                 if(new BigDecimal("2").compareTo(count)==0){
                     warehousingData.setMomdocumentstatus("2");
                 }
                String bqlStatement = "update  DGMOMPTDGMOMGLLJCKGLWLRK set " +
                        " momdocumentstatus=?,"+
                        " momassignmentgroup=?,"+
                        " mombranch=?,"+
                        " momdocumenttype=?,"+
                        " momhandledby=?,"+
                        " momhandledbyid=?,"+
                        " momwarehousingwarehouse=?,"+
                        " Momworkorderremarks=?,"+
                        " Momnumber=?,"+
                        " Momwarehousingunit=?,"+
                        " Momdocumenttime=?,"+
                        "momwarehousingtime=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),"+
                        " momtotallength=?,"+
                        " momtotalnumber=?"+
                        " where id=?";
                jdbcutils.update(conn,bqlStatement,
                        warehousingData.getMomdocumentstatus(),
                        warehousingData.getMomassignmentgroup(),
                        warehousingData.getMombranch(),
                        warehousingData.getMomdocumenttype(),
                        warehousingData.getMomhandledby(),
                        warehousingData.getMomhandledbyid(),
                        warehousingData.getMomwarehousingwarehouse(),
                        warehousingData.getMomworkorderremarks(),
                        warehousingData.getMomnumber(),
                        warehousingData.getMomwarehousingunit(),
                        warehousingData.getMomdocumenttime(),
                        warehousingData.getMomtotallength(),
                        warehousingData.getMomtotalnumber(),
                        warehousingData.getId()
                );
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "修改入库数据失败!");
            JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getMonthData(WarehousingVo warehousingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String bqlStatement = "SELECT DISTINCT" +
                    " SUM( dk.MOMQUANTITY ) totalNumber,SUM( dk.MOMQUANTITY*dk.momlength ) totalLength" +
                    " FROM" +
                    " (" +
                    " SELECT " +
                    " *" +
                    " FROM" +
                    " DGMOMPTDGMOMGLLJCKGLWLRK dk," +
                    " DGMOMPTRKMX dm," +
                    " DGMOMPTDGMOMGLLJWLXX dx " +
                    " WHERE" +
                    " dm.PARENTID = dk.ID " +
                    " AND dx.id = dm.momproductname and dk.momdatastate='0'";
            if (warehousingVo.getMomdiameter()!=null&&!warehousingVo.getMomdiameter().equals("")){

                bqlStatement=bqlStatement+" and dm.momdiameter like '%"+warehousingVo.getMomdiameter()+"%'";
            }
            if (warehousingVo.getMomassignmentgroup()!=null&&!warehousingVo.getMomassignmentgroup().equals("")){

                bqlStatement=bqlStatement+" and dk.momassignmentgroup like '%"+warehousingVo.getMomassignmentgroup()+"%'";
            }
            if (warehousingVo.getMombranch()!=null&&!warehousingVo.getMombranch().equals("")){

                bqlStatement=bqlStatement+" and dk.mombranch like '%"+warehousingVo.getMombranch()+"%'";
            }
            if (warehousingVo.getMomwallthickness()!=null&&!warehousingVo.getMomwallthickness().equals("")){

                bqlStatement=bqlStatement+" and dm.momwallthickness like '%"+warehousingVo.getMomwallthickness()+"%'";
            }
            if (warehousingVo.getMomnumber()!=null&&!warehousingVo.getMomnumber().equals("")){

                bqlStatement=bqlStatement+" and dk.momnumber like '%"+warehousingVo.getMomnumber()+"%'";
            }
            if (warehousingVo.getMomwarehousingwarehouse()!=null&&!warehousingVo.getMomwarehousingwarehouse().equals("")){

                bqlStatement=bqlStatement+" and dk.momwarehousingwarehouse like '%"+warehousingVo.getMomwarehousingwarehouse()+"%'";
            }
            if (warehousingVo.getMomhandledby()!=null&&!warehousingVo.getMomhandledby().equals("")){

                bqlStatement=bqlStatement+" and dk.momhandledby like '%"+warehousingVo.getMomhandledby()+"%'";
            }
                bqlStatement=bqlStatement+" AND ((dm.MOMREDFLUSHSTATE='0' and dk.MOMDOCUMENTSTATUS!='2') or (dk.MOMDOCUMENTSTATUS='2' and dm.MOMREDFLUSHSTATE='1'))";

            if (warehousingVo.getMomdocumenttimestart()!=null&&!warehousingVo.getMomdocumenttimestart().equals("")&&warehousingVo.getMomdocumenttimeend()!=null&&!warehousingVo.getMomdocumenttimeend().equals("")){

                bqlStatement=bqlStatement+" and TO_CHAR(to_date(dk.momdocumenttime,'yyyy-MM-dd hh24:mi:ss'),'yyyy-MM-dd')>= '" + warehousingVo.getMomdocumenttimestart() + "'";
                bqlStatement=bqlStatement+" and TO_CHAR(to_date(dk.momdocumenttime,'yyyy-MM-dd hh24:mi:ss'),'yyyy-MM-dd')<= '" + warehousingVo.getMomdocumenttimeend() + "'";
            }
            if (warehousingVo.getMomdocumentstatus()!=null&&!warehousingVo.getMomdocumentstatus().equals("")&&!warehousingVo.getMomdocumentstatus().equals("3")){

                bqlStatement=bqlStatement+" and dk.momdocumentstatus ='"+warehousingVo.getMomdocumentstatus()+"'";
            }
            if (warehousingVo.getMomproductname()!=null&&!warehousingVo.getMomproductname().equals("")){

                bqlStatement=bqlStatement+" and dx.MomMaterialName like '%"+warehousingVo.getMomproductname()+"%'";
            }
            if (warehousingVo.getMominspectioncode()!=null&&!warehousingVo.getMominspectioncode().equals("")){

                bqlStatement=bqlStatement+" and dm.momproductnumber like '%"+warehousingVo.getMominspectioncode()+"%'";
            }
            if (warehousingVo.getMomdocumenttype()!=null&&!warehousingVo.getMomdocumenttype().equals("")){

                bqlStatement=bqlStatement+" and dk.momdocumenttype ='"+warehousingVo.getMomdocumenttype()+"'";
            }
            bqlStatement=bqlStatement+") dk";
            List<TotalData> totalDatas=jdbcutils.getForList(conn, TotalData.class,bqlStatement);
            JS.put("data",totalDatas);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getInventoryData(InventoryDataVo inventoryDataVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql1="SELECT COUNT(*) pageSum FROM ("+
                    " SELECT" +
                    " dc.id," +
                    " dc.momwarehousename," +
                    " dx.MOMMATERIALNAME MOMMATERIALNAME," +
                    " dc.momproductnumber," +
                    " dx.MOMMATERIALTYPE," +
                    " dc.mommaterialquality," +
                    " dc.momdiameter," +
                    " dc.momwallthickness," +
                    " dc.momunit," +
                    " dc.momphysicalinventory," +
                    " dc.momphysicallength," +
                    " ROWNUM r " +
                    " FROM" +
                    " DGMOMPTDGMOMGLLJCKGLKCCX dc," +
                    " DGMOMPTDGMOMGLLJWLXX dx" +
                    " WHERE " +
                    " dx.id=dc.MOMMATERIALNAME";
            String sql2 = "SELECT" +
                    " dc.id," +
                    " dc.momwarehousename," +
                    " dc.MOMMATERIALNAME MOMMATERIALNAME," +
                    " dc.momproductnumber," +
                    " dc.MOMMATERIALTYPE," +
                    " dc.mommaterialquality," +
                    " dc.momdiameter," +
                    " dc.momwallthickness," +
                    " dc.momunit," +
                    " dc.momphysicalinventory," +
                    " dc.momphysicallength" +
                    " FROM (" +
                    " SELECT" +
                    " dc.id," +
                    " dc.momwarehousename," +
                    " dx.MOMMATERIALNAME MOMMATERIALNAME," +
                    " dc.momproductnumber," +
                    " dx.MOMMATERIALTYPE," +
                    " dc.mommaterialquality," +
                    " dc.momdiameter," +
                    " dc.momwallthickness," +
                    " dc.momunit," +
                    " dc.momphysicalinventory," +
                    " dc.momphysicallength," +
                    " ROWNUM r " +
                    " FROM" +
                    " DGMOMPTDGMOMGLLJCKGLKCCX dc," +
                    " DGMOMPTDGMOMGLLJWLXX dx" +
                    " WHERE " +
                    " dx.id=dc.MOMMATERIALNAME";
            if(inventoryDataVo.getMommaterialname()!=null&&!inventoryDataVo.getMommaterialname().equals("")){
                sql2=sql2+" and dx.mommaterialname like '%"+inventoryDataVo.getMommaterialname()+"%'";
                sql1=sql1+" and dx.mommaterialname like '%"+inventoryDataVo.getMommaterialname()+"%'";
            }
            if(inventoryDataVo.getMomproductnumber()!=null&&!inventoryDataVo.getMomproductnumber().equals("")){
                sql2=sql2+" and dc.momproductnumber like '%"+inventoryDataVo.getMomproductnumber()+"%'";
                sql1=sql1+" and dx.momproductnumber like '%"+inventoryDataVo.getMomproductnumber()+"%'";
            }
            if(inventoryDataVo.getMommaterialtype()!=null&&!inventoryDataVo.getMommaterialtype().equals("")){
                sql2=sql2+" and dx.mommaterialtype like '%"+inventoryDataVo.getMommaterialtype()+"%'";
                sql1=sql1+" and dx.mommaterialtype like '%"+inventoryDataVo.getMommaterialtype()+"%'";
            }
            if(inventoryDataVo.getMommaterialquality()!=null&&!inventoryDataVo.getMommaterialquality().equals("")){
                sql2=sql2+" and dc.mommaterialquality like '%"+inventoryDataVo.getMommaterialquality()+"%'";
                sql1=sql1+" and dx.mommaterialquality like '%"+inventoryDataVo.getMommaterialquality()+"%'";
            }
            if(inventoryDataVo.getMomdiameter()!=null&&!inventoryDataVo.getMomdiameter().equals("")){
                sql2=sql2+" and dc.momdiameter like '%"+inventoryDataVo.getMomdiameter()+"%'";
                sql1=sql1+" and dx.momdiameter like '%"+inventoryDataVo.getMomdiameter()+"%'";
            }
            if(inventoryDataVo.getMomwarehousename()!=null&&!inventoryDataVo.getMomwarehousename().equals("")){
                sql2=sql2+" and dc.momwarehousename like '%"+inventoryDataVo.getMomwarehousename()+"%'";
                sql1=sql1+" and dx.momwarehousename like '%"+inventoryDataVo.getMomwarehousename()+"%'";
            }
            if(inventoryDataVo.getMomwallthickness()!=null&&!inventoryDataVo.getMomwallthickness().equals("")){
                sql2=sql2+" and dc.momwallthickness like '%"+inventoryDataVo.getMomwallthickness()+"%'";
                sql1=sql1+" and dx.momwallthickness like '%"+inventoryDataVo.getMomwallthickness()+"%'";
            }
            if(inventoryDataVo.getMomunit()!=null&&!inventoryDataVo.getMomunit().equals("")){
                sql2=sql2+" and dc.momunit like '%"+inventoryDataVo.getMomunit()+"%'";
                sql1=sql1+" and dx.momunit like '%"+inventoryDataVo.getMomunit()+"%'";
            }
            if(inventoryDataVo.getMomphysicalinventory()!=null&&!inventoryDataVo.getMomphysicalinventory().equals("")){
                if (inventoryDataVo.getMomphysicalinventory().equals("0")){
                    sql2=sql2+" and dc.momphysicalinventory > 0";
                    sql1=sql1+" and dc.momphysicalinventory > 0";
                }else if(inventoryDataVo.getMomphysicalinventory().equals("1")){
                    sql2=sql2+" and dc.momphysicalinventory < 0";
                    sql1=sql1+" and dc.momphysicalinventory < 0";
                }
            }
            sql2=sql2+" AND ROWNUM <=  " +inventoryDataVo.getPageSize()* inventoryDataVo.getPageNumber()+
                    ") dc " +
                    " WHERE" +
                    " R >="+(inventoryDataVo.getPageSize()* (inventoryDataVo.getPageNumber()-1)+1);
            sql1=sql1+") ";

            List<InventoryData> inventoryDatas = jdbcutils.getForList(conn, InventoryData.class, sql2);
            BigDecimal pageSum=jdbcutils.getValue(conn,sql1);
            JS.put("data",inventoryDatas);
            JS.put("pageSum",pageSum);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getCodingInventoryData(CodingInventoryDataVo codingInventoryDataVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql1="SELECT COUNT(*) pageSum FROM ("+
                    " SELECT" +
                    " dc.id," +
                    " dc.momwarehousename," +
                    " dx.MOMMATERIALNAME MOMMATERIALNAME," +
                    " dc.mominspectioncode,"+
                    " dc.momproductnumber," +
                    " dx.MOMMATERIALTYPE," +
                    " dc.momjobnumber,"+
                    " dc.momcomponentdrawingno,"+
                    " dc.mommaterialquality," +
                    " dc.momdiameter," +
                    " dc.momwallthickness," +
                    " dc.momunit," +
                    " dc.momphysicalinventory," +
                    " dc.momphysicallength," +
                    " dc.momtotallength"+
                    " FROM" +
                    " DGMOMPTDGMOMGLLJCKGLBMKCCX dc," +
                    " DGMOMPTDGMOMGLLJWLXX dx" +
                    " WHERE " +
                    " dx.id=dc.MOMMATERIALNAME";
            String sql2 = "SELECT" +
                    " dc.id," +
                    " dc.momwarehousename," +
                    " dc.MOMMATERIALNAME MOMMATERIALNAME," +
                    " dc.mominspectioncode,"+
                    " dc.momproductnumber," +
                    " dc.MOMMATERIALTYPE," +
                    " dc.momjobnumber,"+
                    " dc.momcomponentdrawingno,"+
                    " dc.mommaterialquality," +
                    " dc.momdiameter," +
                    " dc.momwallthickness," +
                    " dc.momunit," +
                    " dc.momphysicalinventory," +
                    " dc.momphysicallength," +
                    " dc.momtotallength"+
                    " FROM (" +
                    " SELECT" +
                    " dc.id," +
                    " dc.momwarehousename," +
                    " dx.MOMMATERIALNAME MOMMATERIALNAME," +
                    " dc.mominspectioncode,"+
                    " dc.momproductnumber," +
                    " dx.MOMMATERIALTYPE," +
                    " dc.momjobnumber,"+
                    " dc.momcomponentdrawingno,"+
                    " dc.mommaterialquality," +
                    " dc.momdiameter," +
                    " dc.momwallthickness," +
                    " dc.momunit," +
                    " dc.momphysicalinventory," +
                    " dc.momphysicallength," +
                    " dc.momtotallength,"+
                    " ROWNUM r " +
                    " FROM" +
                    " DGMOMPTDGMOMGLLJCKGLBMKCCX dc," +
                    " DGMOMPTDGMOMGLLJWLXX dx" +
                    " WHERE " +
                    " dx.id=dc.MOMMATERIALNAME";
            if(codingInventoryDataVo.getMommaterialname()!=null&&!codingInventoryDataVo.getMommaterialname().equals("")){
                sql2=sql2+" and dx.mommaterialname like '%"+codingInventoryDataVo.getMommaterialname()+"%'";
                sql1=sql1+" and dx.mommaterialname like '%"+codingInventoryDataVo.getMommaterialname()+"%'";
            }
            if(codingInventoryDataVo.getMomproductnumber()!=null&&!codingInventoryDataVo.getMomproductnumber().equals("")){
                sql2=sql2+" and dc.momproductnumber like '%"+codingInventoryDataVo.getMomproductnumber()+"%'";
                sql1=sql1+" and dc.momproductnumber like '%"+codingInventoryDataVo.getMomproductnumber()+"%'";
            }
            if(codingInventoryDataVo.getMommaterialtype()!=null&&!codingInventoryDataVo.getMommaterialtype().equals("")){
                sql2=sql2+" and dx.mommaterialtype like '%"+codingInventoryDataVo.getMommaterialtype()+"%'";
                sql1=sql1+" and dx.mommaterialtype like '%"+codingInventoryDataVo.getMommaterialtype()+"%'";
            }
            if(codingInventoryDataVo.getMommaterialquality()!=null&&!codingInventoryDataVo.getMommaterialquality().equals("")){
                sql2=sql2+" and dc.mommaterialquality like '%"+codingInventoryDataVo.getMommaterialquality()+"%'";
                sql1=sql1+" and dc.mommaterialquality like '%"+codingInventoryDataVo.getMommaterialquality()+"%'";
            }
            if(codingInventoryDataVo.getMomdiameter()!=null&&!codingInventoryDataVo.getMomdiameter().equals("")){
                sql2=sql2+" and dc.momdiameter like '%"+codingInventoryDataVo.getMomdiameter()+"%'";
                sql1=sql1+" and dc.momdiameter like '%"+codingInventoryDataVo.getMomdiameter()+"%'";
            }
            if(codingInventoryDataVo.getMomwarehousename()!=null&&!codingInventoryDataVo.getMomwarehousename().equals("")){
                sql2=sql2+" and dc.momwarehousename like '%"+codingInventoryDataVo.getMomwarehousename()+"%'";
                sql1=sql1+" and dc.momwarehousename like '%"+codingInventoryDataVo.getMomwarehousename()+"%'";
            }
            if(codingInventoryDataVo.getMomwallthickness()!=null&&!codingInventoryDataVo.getMomwallthickness().equals("")){
                sql2=sql2+" and dc.momwallthickness like '%"+codingInventoryDataVo.getMomwallthickness()+"%'";
                sql1=sql1+" and dc.momwallthickness like '%"+codingInventoryDataVo.getMomwallthickness()+"%'";
            }
            if(codingInventoryDataVo.getMomunit()!=null&&!codingInventoryDataVo.getMomunit().equals("")){
                sql2=sql2+" and dc.momunit like '%"+codingInventoryDataVo.getMomunit()+"%'";
                sql1=sql1+" and dc.momunit like '%"+codingInventoryDataVo.getMomunit()+"%'";
            }
            if(codingInventoryDataVo.getMomphysicallength()!=null&&!codingInventoryDataVo.getMomphysicallength().equals("")){
                sql2=sql2+" and dc.momphysicallength like '%"+codingInventoryDataVo.getMomphysicallength()+"%'";
                sql1=sql1+" and dc.momphysicallength like '%"+codingInventoryDataVo.getMomphysicallength()+"%'";
            }
            if(codingInventoryDataVo.getMominspectioncode()!=null&&!codingInventoryDataVo.getMominspectioncode().equals("")){
                sql2=sql2+" and dc.mominspectioncode like '%"+codingInventoryDataVo.getMominspectioncode()+"%'";
                sql1=sql1+" and dc.mominspectioncode like '%"+codingInventoryDataVo.getMominspectioncode()+"%'";
            }
            sql2=sql2+" AND ROWNUM <=  " +codingInventoryDataVo.getPageSize()* codingInventoryDataVo.getPageNumber()+
                    ") dc " +
                    " WHERE" +
                    " R >="+(codingInventoryDataVo.getPageSize()* (codingInventoryDataVo.getPageNumber()-1)+1);
            sql1=sql1+") ";

            List<CodingInventoryData> codingInventoryData = jdbcutils.getForList(conn, CodingInventoryData.class, sql2);
            BigDecimal pageSum=jdbcutils.getValue(conn,sql1);
            JS.put("data",codingInventoryData);
            JS.put("pageSum",pageSum);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getInspectioncodeData(String mid) {
        CafSession curSession = CAFContext.current.getCurrentSession();

        JSONObject JS = new JSONObject();
        JS.put("info", "获取编码数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            String bqlStatement = "SELECT" +
                    " mominspectioncode,momphysicalinventory,momphysicallength" +
                    " FROM DGMOMPTDGMOMGLLJCKGLBMKCCX where MOMMATERIALNAME=?";
                   List<CodingInventoryData> codingInventoryDatas=jdbcutils.getForList(conn,CodingInventoryData.class,bqlStatement,mid);
            JS.put("data",codingInventoryDatas);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException){
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取编码失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }


    //将clob转string
    public String ClobToString(Clob clob) throws SQLException, IOException {
        String reString = "";
        Reader is = clob.getCharacterStream();// 得到流
        BufferedReader br = new BufferedReader(is);
        String s = br.readLine();
        StringBuffer sb = new StringBuffer();
        while (s != null) {// 执行循环将字符串全部取出付值给StringBuffer由StringBuffer转成STRING
            sb.append(s);
            s = br.readLine();
        }
        reString = sb.toString();
        return reString;//返回转换完的字符串
    }
}
