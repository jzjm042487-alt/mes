package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.entity.PartMergingRule;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.entity.PartMergingRuleDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.entity.dto.PartMergingRuleDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.service.PartMergingRuleService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.sql.PartMergingRuleServiceSql106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.PiggingData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


/**
 * 部件合并规则106实现类
 *
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class PartMergingRuleServiceImpl106 implements PartMergingRuleService106 {
    /**
     * 查询数据
     *
     * @param
     * @return
     */
    @Override
    public JSONObject queryData(PartMergingRuleDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<PartMergingRule> list = JDBCUtils.getForList(conn, PartMergingRule.class, PublicDataSql.pageDataSql(PartMergingRuleServiceSql106.queryDataSql,
                    dto.getPageSize(), dto.getCurrentPage()));
            BigDecimal totality = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(PartMergingRuleServiceSql106.queryDataSql));
            if (list != null)
                list.forEach(item -> {
                    List<PartMergingRuleDetail> details = JDBCUtils.getForList(conn, PartMergingRuleDetail.class,
                            PartMergingRuleServiceSql106.queryDataDetailSql, item.getId());
                    item.setDetails(details == null ? new ArrayList<>() : details);
                });
            JS.put("data", list);
            JS.put("total", totality == null ? new BigDecimal("0") : totality);
            JS.put("info", "查询部件合并规则106数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject saveData(List<PartMergingRule> partMergingRuleList) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存部件合并规则106数据开始, 输入参数: {}", partMergingRuleList);
                for (PartMergingRule partMergingRule : partMergingRuleList) {
                    Integer res = 0;
                    if (StringUtils.isNotEmpty(partMergingRule.getId())) {
                        res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateDataSql,
                                partMergingRule.getMomRuleName(),
                                partMergingRule.getMomNotes(),
                                UserData.getInstance().getUserData(),
                                new UserData().getNowTime().toString(),
                                partMergingRule.getId());
                        if (partMergingRule.getDetails() != null && partMergingRule.getDetails().size() > 0)
                            for (PartMergingRuleDetail detail : partMergingRule.getDetails()) {
                                if (StringUtils.isNotEmpty(detail.getId())) {
                                    JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateDetailDataSql, detail.getMomPartDrawNo(), detail.getId());
                                } else {
                                    isDetailExit(conn, detail);
                                    JDBCUtils.update(conn, PartMergingRuleServiceSql106.insertDetailDataSql,
                                            UUID.randomUUID().toString(),
                                            detail.getMomPartDrawNo(),
                                            partMergingRule.getId()
                                    );
                                }
                            }
                    } else {
                        BigDecimal isExit = JDBCUtils.getValue(conn, PartMergingRuleServiceSql106.isExitDataSql, partMergingRule.getMomRuleName());
                        if (isExit != null && isExit.compareTo(BigDecimal.ZERO) == 1)
                            throw new RuntimeException(partMergingRule.getMomRuleName() + "已存在同规则名数据!");
                        partMergingRule.setId(UUID.randomUUID().toString());
                        res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.insertDataSql,
                                partMergingRule.getId(),
                                partMergingRule.getMomRuleName(),
                                partMergingRule.getMomNotes(),
                                UserData.getInstance().getUserData(),
                                new UserData().getNowTime().toString());
                        if (partMergingRule.getDetails() != null && partMergingRule.getDetails().size() > 0)
                            for (PartMergingRuleDetail detail : partMergingRule.getDetails()) {
                                isDetailExit(conn, detail);
                                JDBCUtils.update(conn, PartMergingRuleServiceSql106.insertDetailDataSql,
                                        UUID.randomUUID().toString(),
                                        detail.getMomPartDrawNo(),
                                        partMergingRule.getId()
                                );
                            }
                    }
                    if (res <= 0)
                        throw new RuntimeException("保存数据失败!");
                }
                JS.put("info", "保存数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存部件合并规则106数据结束");
            }


            return JS;
        });
    }

    private void isDetailExit(Connection conn, PartMergingRuleDetail detail) throws Exception {
        BigDecimal isDetailExit = JDBCUtils.getValue(conn, PartMergingRuleServiceSql106.isExitDetailDataSql, detail.getMomPartDrawNo());
        if (isDetailExit != null && isDetailExit.compareTo(BigDecimal.ZERO) == 1)
            throw new RuntimeException(detail.getMomPartDrawNo() + "已存在同部件名数据!");
    }

    @Override
    public JSONObject deleteMainData(PartMergingRuleDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除部件合并规则106数据开始, 输入参数: {}", dto);
                if (dto == null || dto.getIds() == null || StringUtils.isEmpty(dto.getIds()))
                    throw new IllegalArgumentException("删除数据失败,请选择要删除的数据");
                String[] ids = dto.getIds().split(",");
                for (int i = 0; i < ids.length; i++) {
                    Integer res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.deleteDataSql, ids[i]);
                    if (res == 0)
                        throw new RuntimeException("删除第" + i + 1 + "行数据发生了SQL异常!!!");
                    JDBCUtils.update(conn, PartMergingRuleServiceSql106.deleteDetailDataByParentIdSql, ids[i]);
                }
                JS.put("info", "删除部件合并规则106数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除部件合并规则106数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject deleteDetailData(PartMergingRuleDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除部件合并规则106数据开始, 输入参数: {}", dto);
                if (dto == null || dto.getIds() == null || StringUtils.isEmpty(dto.getIds()))
                    throw new IllegalArgumentException("删除数据失败,请选择要删除的数据");
                String[] ids = dto.getIds().split(",");
                for (int i = 0; i < ids.length; i++) {
                    Integer res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.deleteDetailDataSql, ids[i]);
                    if (res == 0)
                        throw new RuntimeException("删除第" + i + 1 + "行数据发生了SQL异常!!!");
                }
                JS.put("info", "删除部件合并规则106数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除部件合并规则106数据结束");
            }
            return JS;
        });
    }
    @Override
    public JSONObject deleteOrderData(String orderId) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            PiggingData data=JDBCUtils.getInstance(conn, PiggingData.class, PartMergingRuleServiceSql106.querySCGLDataSql, orderId);
            if(ObjectUtil.isEmpty( data)|| StringUtils.isEmpty(data.getMomJobNumber())|| StringUtils.isEmpty(data.getMomPartDrawNo()))
                throw new RuntimeException("通过部件订单ID未找到部件订单数据!");
            Integer res = 0;
            //删除部件订单数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateSCGLDataSql, orderId);
            if (res <= 0)
                throw new RuntimeException("删除部件数据失败!");
            //删除排料记录表数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updatePLJLBDataSql, orderId);
//            if (res <= 0)
//                throw new RuntimeException("删除排料记录表数据失败!");
            //删除拼法表数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updatePFBDataSql, orderId);
//            if (res <= 0)
//                throw new RuntimeException("删除拼法表数据失败!");
            //删除零件订单数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateCOMPDataSql, orderId);
//            if (res <= 0)
//                throw new RuntimeException("删除零件订单数据失败!");
            //删除派工单数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateDISDataSql, orderId);
//            if (res <= 0)
//                throw new RuntimeException("删除派工单数据失败!");
            //删除料单数据表数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateSJBDataSql, data.getMomJobNumber(), data.getMomPartDrawNo());
            //删除焊缝表数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateHFBDataSql, orderId);
//            if (res <= 0)
//                throw new RuntimeException("删除焊缝表数据失败!");
            //删除焊缝探伤表数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateQCTASKDataSql, orderId);
//            if (res <= 0)
//                throw new RuntimeException("删除焊缝探伤表数据失败!");
            //删除订单分批表数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateBATDataSql, orderId);
//            if (res <= 0)
//                throw new RuntimeException("删除订单分批表数据失败!");
            //删除排料原材料表数据
            res = JDBCUtils.update(conn, PartMergingRuleServiceSql106.updateYCLBDataSql, orderId);
            JS.put("info", "删除部件数据成功!");
            return JS;
        });
    }

}
