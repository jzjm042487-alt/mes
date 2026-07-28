package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomglljplgl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomLxProblemDisasm;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl.MaterialMangementServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.ProblemDisasmVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.ResultVo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 获取102排料结果定时任务
 */
public class GetDischargeResult {
    public void getDischargeResult() {
        long timestamp = new Date().getTime() / 1000L;

        System.out.println(new Date().getTime());
        Connection conn = null;
        try {
            conn= JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            MaterialMangementServiceImpl materialMangementService=new MaterialMangementServiceImpl();
            //查询当前还没获取到排料结果的问题数据
            //根据id查询问题json
            StringBuilder querySql = new StringBuilder(" select ID,MOMPLJLBID,MOMMATERIAL,MOMOUTSIDEDIAMETER,MOMWALLTHICKNESS,MOMSUBMITSTATUS,MOMCALCULATESTATUS," +
                    "MOMPROBLEMNO,MOMPROBLEMJSON,MOMRESULTJSON" +
                    ",MOMMATERIALRATE,MOMIMPORTSTATUS from DGMOMPTDGMOMGLLXWTFJB where MOMDATASTATE = '0' ");
            querySql.append(" and MOMSUBMITSTATUS = '1' and (MOMCALCULATESTATUS is null or MOMCALCULATESTATUS = '0')");
            List<DgMomLxProblemDisasm> problemDisasmList = JDBCUtils.getForList(conn, DgMomLxProblemDisasm.class, querySql.toString());
            for(DgMomLxProblemDisasm problemDisasm:problemDisasmList){
                ProblemDisasmVo problemDisasmVo = new ProblemDisasmVo();
                problemDisasmVo.setId(problemDisasm.getId());
                materialMangementService.getNestIdResult(problemDisasmVo,conn);
            }

//            //获取排料结果
//            String getResulturl = "http://10.81.132.7:8080/get_nest_result";
//            String result = OkHttpUtils.get(getResulturl,"");
//            if(StringUtil.isNotEmpty(result)){
//                Map<String,Object> nestSubResultMap = JSONUtils.readJson2Map(result,Map.class,String.class,Object.class);
//                if(StringUtils.isNotEmpty(nestSubResultMap)){
//                    //判断是否还在计算过程中
//                    Map<String,Object> statusMap = (Map<String, Object>) nestSubResultMap.get("Status");
//                    //Status数据为空，证明已排好料
//                    if(StringUtils.isEmpty(statusMap)){
//                        MaterialMangementServiceImpl materialMangementService=new MaterialMangementServiceImpl();
//                        //解析排料结果存入数据库
//                        materialMangementService.analyseSubDischargeResult(result);
//                    }
//                }
//
//            }
        }catch (Exception e) {
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            e.printStackTrace();
            throw new RuntimeException(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }
}