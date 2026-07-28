package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.entity.SpectrumInspect;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.service.SpectrumInspectService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.sql.SpectrumInspectSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.vo.SpectrumInspectVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2025/2/19$
 * @see
 */
@Slf4j
@Service
public class SpectrumInspectServiceImpl implements SpectrumInspectService {
    JDBCUtils jdbcutils=new JDBCUtils();

    @Override
    public JSONObject queryData(String momJobNumber, String momPartDrawNo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据开始");
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //校验工号部件号不能为空
            if(StringUtils.isEmpty(momJobNumber)||StringUtils.isEmpty(momPartDrawNo))
                throw new RuntimeException("传入工号部件号不能为空!");
            //查询数据
            List<SpectrumInspect> data = jdbcutils.getForList(conn,SpectrumInspect.class, SpectrumInspectSql.selectDataSql, momJobNumber, momPartDrawNo);
            BigDecimal count=jdbcutils.getValue(conn,SpectrumInspectSql.queryExistSql, momJobNumber, momPartDrawNo);

            //校验数据是否已经存在
            if(ObjectUtil.isEmpty(count)||count.compareTo(new BigDecimal("0"))==0) {
                if(ObjectUtil.isEmpty(data))
                    throw new RuntimeException("查询数据为空!");
                //赋值数据
                data=data.stream().map(obj->{
                    obj.setMOMCREATEEDIT_CREATEDBY(new UserData().getUserData());
                    obj.setMOMDATASTATE("0");
                    return obj;
                }).collect(Collectors.toList());
                //插入数据
                PreparedStatement ps = null;
                ps = conn.prepareStatement(SpectrumInspectSql.insertDataToZJLGBSql);
                for (SpectrumInspect insert: data) {
                    ps.setObject(1, UUID.randomUUID().toString());
                    ps.setObject(2, insert.getMOMCHECKNO());
                    ps.setObject(3, insert.getMOMCOMPDRAWNO());
                    ps.setObject(4, insert.getMOMCOMPDRAWNOP());
                    ps.setObject(5, insert.getMOMCOMPID());
                    ps.setObject(6, insert.getMOMCOMPNAME());
                    ps.setObject(7, insert.getMOMCOMPORDERID());
                    ps.setObject(8, insert.getMOMCOMPORDERPID());
                    ps.setObject(9, insert.getMOMCREATEEDIT_CREATEDBY());
                    ps.setObject(10, new UserData().getNowTime());
                    ps.setObject(11, insert.getMOMCREATEEDIT_LASTCHANGEDBY());
                    ps.setObject(12, null);
                    ps.setObject(13, insert.getMOMDATASTATE());
                    ps.setObject(14, insert.getMOMJOBNUMBER());
                    ps.setObject(15, insert.getMOMMATERIAL());
                    ps.setObject(16, insert.getMOMNUMBER());
                    ps.setObject(17, insert.getMOMPARTDRAWNO());
                    ps.setObject(18, insert.getMOMPARTNAME());
                    ps.setObject(19, insert.getMOMPROCESSNUMBER());
                    ps.setObject(20, insert.getMOMSPECIFICATION());
                    ps.setObject(21, new UserData().getNowTime());
                    ps.setObject(22, insert.getWORKSHOPLD());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            List<SpectrumInspect> returnData=jdbcutils.getForList(conn,SpectrumInspect.class, SpectrumInspectSql.selectSpectrumInspectDataSql, momJobNumber, momPartDrawNo);
            JS.put("data",ObjectUtil.isEmpty(returnData)?new ArrayList<>():returnData);
            conn.commit();
        } catch (RuntimeException e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚

        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());

        } finally {
            jdbcutils.closeResource(conn,null,null);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据结束");
        }
        return JS;
    }

    @Override
    public JSONObject saveData(SpectrumInspectVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        log.info(">>>>>>>>>>>>>>>>>>>>>>保存质检临检数据开始");
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if(ObjectUtil.isEmpty(vo))
                throw new RuntimeException("传入数据为空!");
            //更新数据
            PreparedStatement ps = null;
            ps = conn.prepareStatement(SpectrumInspectSql.updateDataToZJLGBSql);
            for (SpectrumInspect spectrumInspect : vo.getInspects()) {
                ps.setObject(1, spectrumInspect.getMOMMATERIAL());
                ps.setObject(2, spectrumInspect.getMOMSPECIFICATION());
                ps.setObject(3, spectrumInspect.getMOMNUMBER());
                ps.setObject(4, new UserData().getUserData());
                ps.setObject(5, new UserData().getNowTime());
                ps.setObject(6, spectrumInspect.getID());
                ps.addBatch();
            }
            ps.executeBatch();
            conn.commit();
        }catch (RuntimeException e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚

        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());

        } finally {
            jdbcutils.closeResource(conn,null,null);
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存质检临检数据结束");
        }
        return JS;
    }
}
