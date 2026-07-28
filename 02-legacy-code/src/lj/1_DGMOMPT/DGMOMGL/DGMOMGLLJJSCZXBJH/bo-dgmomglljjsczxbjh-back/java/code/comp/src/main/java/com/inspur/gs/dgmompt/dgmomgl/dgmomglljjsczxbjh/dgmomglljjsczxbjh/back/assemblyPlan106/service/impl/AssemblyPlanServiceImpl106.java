package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.AssemblyPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.AssemblyPlanDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.CompQtData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.service.AssemblyPlanService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.sql.AssemblyPlan106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.vo.AssemblyPlanVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.sql.AssemblyReportSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.sql.MaterialPreparationPlanService106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.sql.WeeklyPlanPreparation106Sql;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;


/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class AssemblyPlanServiceImpl106 implements AssemblyPlanService106 {
    /**
     * 获取装配计划编制部件数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getAssemblyPlanPartData(AssemblyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配计划编制部件数据开始, 输入参数: {}", dto);
                List<AssemblyPlan> dates = JDBCUtils.getForList(conn, AssemblyPlan.class, PublicDataSql.pageDataSql(AssemblyPlan106Sql.getAssemblyPlanData(dto, AssemblyPlan106Sql.getAssemblyPlanPartSql, 0), dto.getPageSize(), dto.getCurrentPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(AssemblyPlan106Sql.getAssemblyPlanData(dto, AssemblyPlan106Sql.getAssemblyPlanPartSql, 0)));
                JS.put("info", "获取装配计划编制部件数据成功!");
                JS.put("total", total == null ? new BigDecimal("0") : total);
                JS.put("data", dates);

            } catch (Exception e) {
                throw new RuntimeException("获取装配计划编制部件数据失败");
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配计划编制部件数据结束");
            }
            return JS;
        });
    }

    /**
     * 获取装配计划编制数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getAssemblyPlanData(AssemblyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配计划编制数据开始, 输入参数: {}", dto);
                List<AssemblyPlan> data = JDBCUtils.getForList(conn, AssemblyPlan.class, PublicDataSql.pageDataSql(AssemblyPlan106Sql.getAssemblyPlanData(dto, AssemblyPlan106Sql.getAssemblyPlanSql, 0), dto.getPageSize(), dto.getCurrentPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(AssemblyPlan106Sql.getAssemblyPlanData(dto, AssemblyPlan106Sql.getAssemblyPlanSql, 0)));
                if (CollectionUtil.isNotEmpty(data))
                    data.forEach(t -> {
                        CompQtData compQtData = JDBCUtils.getInstance(conn, CompQtData.class,AssemblyPlan106Sql.queryQtySql,  t.getCid());
//                        BigDecimal JjQty = JDBCUtils.getValue(conn, AssemblyPlan106Sql.queryQtySql, Number.FIRST.getNumber(), t.getMomJobNumber(), t.getMomCompSerialNumber(), t.getCid(), t.getMomCompSerialNumber());
                        if (ObjectUtil.isNotEmpty(compQtData)) {
                            t.setMomBLQty( compQtData.getMomBlQty());
                            t.setMomJJQty(compQtData.getMomJjQty());
                            t.setMomBLStatus(compQtData.getMomBlStatus());
                            t.setMomJJStatus(compQtData.getMomJjStatus());
                        }
                    });
                JS.put("info", "获取装配计划编制数据成功!");
                JS.put("total", total == null ? new BigDecimal("0") : total);
                JS.put("data", data);
            } catch (Exception e) {
                throw new RuntimeException("获取装配计划编制数据失败");
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配计划编制数据结束");
            }
            return JS;
        });
    }

    /**
     * 获取装配计划编制明细数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getAssemblyDetailData(AssemblyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配计划编制明细数据开始, 输入参数: {}", dto);
                List<AssemblyPlan> data = JDBCUtils.getForList(conn, AssemblyPlan.class, PublicDataSql.pageDataSql(AssemblyPlan106Sql.getAssemblyDetailData(dto), dto.getPageSize(), dto.getCurrentPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(AssemblyPlan106Sql.getAssemblyDetailData(dto)));

                JS.put("info", "获取装配计划编制明细数据成功!");
                JS.put("data", data);
                JS.put("total", total == null ? new BigDecimal("0") : total);
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配计划编制明细数据结束");
            }
            return JS;
        });
    }

    /**
     * 查询计划编制数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getAssemblyPlanIndexData(AssemblyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制数据开始, 输入参数: {}", dto);
                List<AssemblyPlan> dates = JDBCUtils.getForList(conn, AssemblyPlan.class, PublicDataSql.pageDataSql(AssemblyPlan106Sql.getAssemblyPlanData(dto, AssemblyPlan106Sql.queryAssemblyPlanSql, 1), dto.getPageSize(), dto.getCurrentPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(AssemblyPlan106Sql.getAssemblyPlanData(dto, AssemblyPlan106Sql.queryAssemblyPlanSql, 1)));

                JS.put("data", dates);
                JS.put("total", total == null ? new BigDecimal("0") : total);
                JS.put("info", "查询计划编制数据成功!");
            } catch (Exception e) {
                throw new RuntimeException("查询计划编制数据失败");
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制数据结束");
            }
            return JS;
        });
    }

    /**
     * 查询计划编制明细数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getAssemblyPlanDetailData(AssemblyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            JS.put("info", "查询计划编制明细数据成功!");
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制明细数据开始, 输入参数: {}", dto);
                List<AssemblyPlanDetail> dates = JDBCUtils.getForList(conn, AssemblyPlanDetail.class, AssemblyPlan106Sql.queryWeeklyPlanDetail(dto, AssemblyPlan106Sql.queryWeeklyPlanDetailSqlNew), dto.getId());
                JS.put("data", dates);
            } catch (Exception e) {
                throw new RuntimeException("查询计划编制明细数据失败");
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制明细数据结束");
            }
            return JS;
        });
    }

    /**
     * 保存装配计划编制数据
     *
     * @param weeklyPlanVo
     * @return
     */
    @Override
    public JSONObject saveAssemblyPlanData(AssemblyPlanVo weeklyPlanVo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            JS.put("info", "保存装配计划编制数据成功!");
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存装配计划编制数据开始, 输入参数: {}", weeklyPlanVo);
                PreparedStatement ps = null;
                ps = conn.prepareStatement(AssemblyPlan106Sql.insertBZSql);
                int i = 1;
                for (AssemblyPlan plan : weeklyPlanVo.getWeeklyPlans()) {
                    if (plan.getMomAssemblyPlanTime() == null || plan.getMomAssemblyPlanTime().isEmpty()) {
                        throw new IllegalArgumentException("装配计划编制数据中,第" + i + "条数据计划时间不能为空");
                    }
                    if (plan.getMomAssemblyPlanTeam() == null || plan.getMomAssemblyPlanTeam().isEmpty())
                        throw new IllegalArgumentException("装配计划编制数据中,第" + i + "条数据班组不能为空");
                    String id = UUID.randomUUID().toString();
                    ps.setObject(1, id);
                    ps.setObject(2, plan.getBid());
                    ps.setObject(3, plan.getMomCompDrawNo());
                    ps.setObject(4, plan.getMomCompName());
                    ps.setObject(5, plan.getCid());
                    ps.setObject(6, plan.getMomCompSerialNumber());
                    ps.setObject(7, UserData.getInstance().getUserData());
                    ps.setObject(8, UserData.getInstance().getNowTime().toString());
                    ps.setObject(9, UserData.getInstance().getUserData());
                    ps.setObject(10, UserData.getInstance().getNowTime().toString());
                    ps.setObject(11, plan.getMomJobNumber());
                    ps.setObject(12, plan.getMomPartDrawNo());
                    ps.setObject(13, plan.getMomPartName());
                    ps.setObject(14, plan.getMomPlanQty());
                    ps.setObject(15, UserData.getInstance().getNowTime().toString());
                    ps.setObject(16, plan.getMomWorkShopId());
                    ps.setObject(17, plan.getMomAssemblyPlanTeam());
                    ps.setObject(18, plan.getMomAssemblyPlanTime());
                    ps.setObject(19, plan.getMomClasses());
                    ps.setObject(20, plan.getId());
                    ps.addBatch();

                    // 更新派工单下发数及新增派工单明细
                    List<AssemblyPlan> list = JDBCUtils.getForList(conn, AssemblyPlan.class, AssemblyPlan106Sql.selectDisOrderSql, plan.getBid());
                    if(CollectionUtil.isEmpty( list ) || list.size() == 0)
                        throw new RuntimeException("第"+i+"行数据未找到需要更新的派工单");
                    processDispatchOrder(conn, plan, list, id);
                    i++;
                }
                ps.executeBatch();
                ps.close();
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存装配计划编制数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject revokeAssemblyPlanDetailData(List<AssemblyPlan> data) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (data == null || data.size() == 0)
                throw new IllegalArgumentException("撤销装配计划编制明细数据失败, 请选择数据");
            for (AssemblyPlan plan : data) {
                Integer res = JDBCUtils.update(conn, AssemblyPlan106Sql.deleteZPDataSql,
                        plan.getBid());
                if (res == 0)
                    throw new RuntimeException("撤销装配计划编制明细数据失败!");
                // 更新派工单下发数及新增派工单明细
                List<AssemblyPlan> list = JDBCUtils.getForList(conn, AssemblyPlan.class, AssemblyPlan106Sql.selectSubDisOrderSql, plan.getBid());
                revokeDispatchOrderData(conn, plan, list);
                //更新在制品数据
                JDBCUtils.update(conn, AssemblyReportSql.updateInProcessZEROSql, plan.getBid());
            }
            JS.put("info", "撤销装配计划编制明细数据成功!");
            return JS;
        });
    }

    /**
     * 更新派工单数据
     *
     * @param conn
     * @param plan
     * @param list
     * @param id
     * @throws Exception
     */
    private void processDispatchOrder(Connection conn, AssemblyPlan plan, List<AssemblyPlan> list, String id) throws Exception {
        for (AssemblyPlan item : list) {
            String status = "1";
            if (item.getMomDesignQty().intValue() ==
                    (item.getMomCompPlanQty().intValue() + plan.getMomPlanQty().intValue())) {
                status = "2";
            }

            int updateResult = JDBCUtils.update(conn, MaterialPreparationPlanService106Sql.updateDisOrderSql,
                    plan.getMomPlanQty(),
                    status,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    item.getId());

            int insertResult = JDBCUtils.update(conn, WeeklyPlanPreparation106Sql.insertDispDetailSql,
                    UUID.randomUUID().toString(),
                    plan.getMomPlanQty(),
                    item.getId(),
                    "0",
                    "",
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    new UserData().getNowTime().toString(),
                    0,
                    id);

            if (updateResult == 0) {
                throw new RuntimeException("派工单更新失败!");
            }
            if (insertResult == 0) {
                throw new RuntimeException("派工单明细新增失败!");
            }
        }
    }

    /**
     * 撤回派工单数据
     */
    public void revokeDispatchOrderData(Connection conn, AssemblyPlan plan, List<AssemblyPlan> list) throws RuntimeException {
        for (AssemblyPlan item : list) {
            String status = "1";
            if (item.getMomCompPlanQty().intValue() - plan.getMomCompPlanQty().intValue() <= 0) {
                status = "0";
            }

            int deleteResult = JDBCUtils.update(conn, MaterialPreparationPlanService106Sql.updateSubDisOrderSql,
                    status,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    item.getId());

            int deleteResult1 = JDBCUtils.update(conn, WeeklyPlanPreparation106Sql.deleteDispDetailSql,
                    item.getId());
//            //删除报工记录
//            JDBCUtils.update(conn, AssemblyReportSql.deleteBGDetailSql,item.getId());
//            JDBCUtils.update(conn, AssemblyReportSql.deleteBGMainSql,item.getId());

//            if (deleteResult == 0) {
//                throw new RuntimeException("撤回派工单失败!");
//            }
//            if (deleteResult1 == 0) {
//                throw new RuntimeException("撤回派工单明细失败!");
//            }
        }
    }

}
