package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.entity.PartType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.service.PartTypeService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.sql.PartTypeSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.vo.QueryPartTypeVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.BaseUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class PartTypeServiceImpl implements PartTypeService {
    public JSONObject addPartType(PartType param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

            //查询类型名称是否已存在
            StringBuilder queryPartTypeSql = PartTypeSql.queryPartTypeSql();
            queryPartTypeSql.append(" and MomPartTypeName = '" + param.getMomPartTypeName() + "'");
            List<PartType> dataList = JDBCUtils.getForList(conn,PartType.class,queryPartTypeSql.toString());
            if(!dataList.isEmpty() && dataList.size()>0){
                throw new RuntimeException("部件名称" + param.getMomPartTypeName() + "已存在");
            }

            StringBuilder sql = PartTypeSql.addPartTypeSql();
            if(StringUtil.isEmpty(param.getMomPPartTypeId())){
                //查询当前最顶层最大层级码
                StringBuilder queryMaxLevel = PartTypeSql.queryMaxLevel();
                PartType maxLevelPartType = JDBCUtils.getInstance(conn,PartType.class,queryMaxLevel.toString());
                String levels = "";
                // 没有查找到层级码，赋值“10001”
                if (StringUtil.isEmpty(maxLevelPartType) || StringUtil.isEmpty(maxLevelPartType.getMomLevelCode())) {
                    levels = "10001";
                } else {
                    levels = String.valueOf(Long.valueOf(maxLevelPartType.getMomLevelCode()) + 1);
                }
                param.setMomLevelCode(levels);
            }else{
                //查询当前最顶层最大层级码
                StringBuilder queryMaxLevel = PartTypeSql.getLevesCodeByParentLevelsCode(param.getMomPLevelCode());
                PartType maxLevelPartType = JDBCUtils.getInstance(conn,PartType.class,queryMaxLevel.toString());
                String levels = "";
                // 没有查找到层级码，赋值“10001”
                if (StringUtil.isEmpty(maxLevelPartType) || StringUtil.isEmpty(maxLevelPartType.getMomLevelCode())) {
                    levels = param.getMomPLevelCode() + "0001";
                } else {
                    levels = String.valueOf(Long.valueOf(maxLevelPartType.getMomLevelCode()) + 1);
                }
                param.setMomLevelCode(levels);
            }

            int updateCount = JDBCUtils.update(conn,sql.toString(), UUID.randomUUID().toString(),new Timestamp(new Date().getTime()),"0","0",curSession.getUserName(),new Timestamp(new Date().getTime())
                    ,workShop.getMOMWORKSHOPLD(),param.getMomPartTypeName(),param.getMomLevelCode(),param.getMomPPartTypeId());

            if (updateCount == 0) {
                throw new RuntimeException("新增数据失败！");
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject updatePartType(PartType param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询修改的类型名称是否已存在
            StringBuilder queryPartTypeSql = PartTypeSql.queryPartTypeSql();
            queryPartTypeSql.append(" and ID != '" + param.getId() + "'");
            queryPartTypeSql.append(" and MomPartTypeName = '" + param.getMomPartTypeName() + "'");
            List<PartType> dataList = JDBCUtils.getForList(conn,PartType.class,queryPartTypeSql.toString());
            if(!dataList.isEmpty() && dataList.size()>0){
                throw new RuntimeException("部件名称" + param.getMomPartTypeName() + "已存在");
            }

            StringBuilder sql = PartTypeSql.updatePartTypeSql();
            int updateCount = JDBCUtils.update(conn,sql.toString(), param.getMomPartTypeName(),param.getId());

            if (updateCount == 0) {
                throw new RuntimeException("更新数据失败！");
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryDataList() {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询最顶层数据
            StringBuilder sql = PartTypeSql.queryPartTypeSql();
            sql.append(" and MomLevelCode like '_____' ");
            List<PartType> dataList = JDBCUtils.getForList(conn,PartType.class,sql.toString());

            StringBuilder queryChildrenSql = PartTypeSql.queryPartTypeSql();
            sql.append(" and MomLevelCode like '_________%' ");
            List<PartType> childrenList = JDBCUtils.getForList(conn,PartType.class,queryChildrenSql.toString());

            if(!dataList.isEmpty()){
                for(PartType partType:dataList){
                    getChildren(partType,childrenList);
                }
            }

            JS.put("data", dataList);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    public void getChildren(PartType partType,List<PartType> childrenList) {
        List<PartType> oneList = childrenList.stream().filter(vo -> partType.getId().equals(vo.getMomPPartTypeId())).collect(Collectors.toList());
        if(!oneList.isEmpty()){
            partType.setChildren(oneList);
            for(PartType next:oneList){
                getChildren(next,childrenList);
            }
        }
    }

    public JSONObject deletePartType(QueryPartTypeVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询其本级和下级是否新增工序信息
            StringBuilder queryProcessingCountSql = PartTypeSql.queryProcessingCountSql();
            queryProcessingCountSql.append(" and p.MomLevelCode like '" + queryVo.getMomLevelCode() + "%'");
            BigDecimal count = JDBCUtils.getValue(conn, queryProcessingCountSql.toString());
            if(count.compareTo(BigDecimal.ZERO) > 0 ){
                throw new RuntimeException("当前部件已绑定大工序，不能删除！");
            }


            StringBuilder sql = PartTypeSql.deletePartTypeSql();
            sql.append(" where MomLevelCode like '" + queryVo.getMomLevelCode() + "%'");
            int updateCount = JDBCUtils.update(conn,sql.toString());

            if (updateCount == 0) {
                throw new RuntimeException("删除数据失败！");
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
