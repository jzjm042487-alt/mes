package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.entity.MaterialType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.service.MaterialTypeService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.sql.MaterialTypeSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.vo.MaterialTypeVo;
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

public class MaterialTypeServiceImpl implements MaterialTypeService {

    public JSONObject addMaterialType(MaterialType param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

            StringBuilder sql = MaterialTypeSql.addMaterialTypeSql();
            int updateCount = JDBCUtils.update(conn,sql.toString(), UUID.randomUUID().toString(),new Timestamp(new Date().getTime()),"0","0",curSession.getUserName(),new Timestamp(new Date().getTime())
                    ,workShop.getMOMWORKSHOPLD(),param.getMomMaterialTypeName());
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

    public JSONObject updateMaterialType(MaterialType param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            //查询修改的类型名称是否已存在
            StringBuilder queryMaterialTypeSql = MaterialTypeSql.queryMaterialTypeSql();
            queryMaterialTypeSql.append(" and ID != '" + param.getId() + "'");
            queryMaterialTypeSql.append(" and MomMaterialTypeName = '" + param.getMomMaterialTypeName() + "'");
            List<MaterialType> dataList = JDBCUtils.getForList(conn,MaterialType.class,queryMaterialTypeSql.toString());
            if(!dataList.isEmpty() && dataList.size()>0){
                throw new RuntimeException("零件名称" + param.getMomMaterialTypeName() + "已存在");
            }

            StringBuilder sql = MaterialTypeSql.updateMaterialTypeSql();
            int updateCount = JDBCUtils.update(conn,sql.toString(), param.getMomMaterialTypeName(),curSession.getUserName(),new Timestamp(new Date().getTime()),param.getId());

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

    public JSONObject queryDataList(MaterialTypeVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询最顶层数据
            StringBuilder sql = MaterialTypeSql.queryMaterialTypeSql();
            if(StringUtil.isNotEmpty(queryVo.getMomMaterialTypeName())){
                sql.append(" and MomMaterialTypeName like '%" + queryVo.getMomMaterialTypeName() + "%'");
            }
            List<MaterialType> dataList = JDBCUtils.getForList(conn,MaterialType.class,sql.toString());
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

    public JSONObject deleteMaterialType(MaterialTypeVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //判断是否有进行绑定物料
            StringBuilder queryKittingCountSql = MaterialTypeSql.queryKittingCountSql();
            queryKittingCountSql.append(" and qm.MOMMATERIALTYPEID in (" + StringUtil.conversionDataForIn(queryVo.getIds()) + ")");
            BigDecimal count = JDBCUtils.getValue(conn, queryKittingCountSql.toString());
            if(count.compareTo(BigDecimal.ZERO) > 0 ){
                throw new RuntimeException("当前选中物料已绑定大工序，不能删除！");
            }

            StringBuilder sql = MaterialTypeSql.deleteMaterialTypeSql();
            sql.append(" where ID in (" + StringUtil.conversionDataForIn(queryVo.getIds()) + ")");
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
