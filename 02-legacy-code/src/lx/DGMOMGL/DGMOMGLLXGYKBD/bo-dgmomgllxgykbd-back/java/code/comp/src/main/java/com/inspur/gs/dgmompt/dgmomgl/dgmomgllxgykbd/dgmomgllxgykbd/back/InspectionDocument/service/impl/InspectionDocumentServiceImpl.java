package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.bean.InspectionDocument;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.service.InspectionDocumentService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.sql.InspectionDocumentSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.vo.QueryDocumentVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.BaseUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class InspectionDocumentServiceImpl implements InspectionDocumentService {
    public JSONObject queryDataList(QueryDocumentVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryFileMaintenanceSql = InspectionDocumentSql.queryInspectionDocumentSql();
            StringBuilder queryCountSql = InspectionDocumentSql.queryCountSql();
            if(StringUtils.isNotEmpty(queryVo.getMominspectionnumber())){
                queryFileMaintenanceSql.append(" and MOMINSPECTIONNUMBER like '%" +queryVo.getMominspectionnumber() + "%'");
                queryCountSql.append(" and MOMINSPECTIONNUMBER like '%" +queryVo.getMominspectionnumber() + "%'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomtype())){
                queryFileMaintenanceSql.append(" and MOMTYPE = '" +queryVo.getMomtype() + "'");
                queryCountSql.append(" and MOMTYPE = '" +queryVo.getMomtype() + "'");
            }
            queryFileMaintenanceSql.append(" order by MOMUPLOADTIME ASC ");

            List<InspectionDocument> dataList = JDBCUtils.getForList(conn,InspectionDocument.class, StringUtils.getPageSqlByOracle(
                    queryFileMaintenanceSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());

            JS.put("data", dataList);
            if(StringUtils.isEmpty(dataList) || dataList.size() == 0){
                JS.put("count", new BigDecimal(0));
            }else{
                JS.put("count", count);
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

    public JSONObject addInspectionDocument(InspectionDocument param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

            StringBuilder sql = InspectionDocumentSql.addInspectionDocumentSql();
            JDBCUtils.update(conn,sql.toString(), UUID.randomUUID().toString(),new Timestamp(new Date().getTime()),"0","0",curSession.getUserName(),new Timestamp(new Date().getTime())
                    ,workShop.getMOMWORKSHOPLD(),param.getMominspectionnumber(),param.getMomfileid(),param.getMomfilename(),param.getMomtype(),curSession.getUserName(),new Timestamp(new Date().getTime()));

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

    public JSONObject updateInspectionDocument(InspectionDocument param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = InspectionDocumentSql.updateInspectionDocumentSql();
            JDBCUtils.update(conn,sql.toString(),param.getMominspectionnumber(),param.getMomfileid(),param.getMomfilename(),param.getMomtype()
                    ,param.getId());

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

    public JSONObject deleteInspectionDocument(QueryDocumentVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = InspectionDocumentSql.deleteInspectionDocumentSql();
            sql.append(" where ID in (" + StringUtils.conversionDataForIn(queryVo.getIds())+ ")");
            JDBCUtils.update(conn,sql.toString());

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
