package com.yuejun.springboot.wjjk.component;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.wjjk.component.dao.QueryComponent;
import com.yuejun.springboot.wjjk.component.model.DGMOMPTDGFGMCOMPONENT;
import com.yuejun.springboot.wjjk.util.WJUtils;
import net.minidev.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Iterator;
import java.util.List;

@Service
public class ComponentServiceImpl {
    private static final Logger log = LoggerFactory.getLogger(ComponentServiceImpl.class);

    public AjaxResult queryComponent(QueryComponent queryComponent) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (!ObjectUtil.isEmpty(queryComponent) || !StrUtil.isEmpty(queryComponent.getSSBJDH()) || !StrUtil.isEmpty(queryComponent.getSSBJBB())) {
                StringBuilder sql = new StringBuilder(" SELECT ID, BJGUID, BLANKSIZE, CLBZ, CODE, COMPCODE, COMPNAME, CREATEID, DATAROLE, DATAROLE1, DATAROLE2, DE, DIAMETER, DRAWING, FARM, FILEGUID, FILELD, FILENO, GYBZ, GYSL, HEIGHT, ISACTIVE, ISDELETE, JLXH, LEN, LJLB, MODIFYID, MOMCOUNT, MOMVERSION, MRL, PID, PLMGUIGE, PLMNAME, QTY, REVISENO, ROUTELINE, SEQNO, SINGLEWEIGHT, SJBZ, SSBJBB, SSBJDH, SSBJGUID, SSLIGUID, SSLJBB, SSLJDH, SUMWEIGHT, T5LJDH, THICK, WALLTHICK, WIDTH, WL, WLLBGID, ZJLXH, UNWELDABLEAREA, LJFL, MOMVIRTUALPARTSTATUS, BENDREGION, GZLENGTH   FROM  DGMOMPTDGFGMCOMPONENT ccl   WHERE  ccl.SSBJGUID IN ( SELECT  SSBJGUID FROM DGMOMPTDGFGMCOMPONENT ccl WHERE ccl.DRAWING = '" + queryComponent.getSSBJDH() + " ' AND ccl.MOMVERSION = '" + queryComponent.getSSBJBB() + "' )  ");
                WJUtils.appendCondition(sql, "COMPNAME", queryComponent.getCOMPNAME());
                WJUtils.appendCondition(sql, "DRAWING", queryComponent.getDRAWING());
                sql.append(" ORDER BY ZJLXH ");
                log.info("查询零件清单:{}", sql);
                List<DGMOMPTDGFGMCOMPONENT> componentList = JDBCUtils.getForLists(conn, DGMOMPTDGFGMCOMPONENT.class, sql.toString(), new Object[0]);
                js.put("componentList", componentList);
                conn.commit();
                AjaxResult var6 = AjaxResult.success("查询零件清单成功", js);
                return var6;
            }

            var4 = AjaxResult.error("查询零件清单失败", "部件图号或部件版本为空!");
        } catch (Exception var10) {
            JDBCUtils.dataRollback(conn);
            var10.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询零件清单失败", var10.toString());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult updateComponent(List<DGMOMPTDGFGMCOMPONENT> componentList) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isNotEmpty(componentList)) {
                Iterator var3 = componentList.iterator();

                while(var3.hasNext()) {
                    DGMOMPTDGFGMCOMPONENT component = (DGMOMPTDGFGMCOMPONENT)var3.next();
                    if (ObjectUtil.isNotEmpty(component.getJLXH()) && StrUtil.isNotEmpty(component.getID())) {
                        String sql = "UPDATE DGMOMPTDGFGMCOMPONENT  SET   JLXH='" + component.getJLXH() + "', ZJLXH='" + component.getJLXH() + "' WHERE ID='" + component.getID() + "'";
                        WJUtils.handleExceptions(JDBCUtils.update(conn, sql, new Object[0]), "修改零件清单");
                    }
                }
            }

            conn.commit();
            AjaxResult var11 = AjaxResult.success("修改零件清单成功");
            return var11;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var4 = AjaxResult.error("修改零件清单失败", var9.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }
}
