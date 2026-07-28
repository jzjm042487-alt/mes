package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.entity.CompletionDataConfirmation;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.entity.CompletionDataConfirmationDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.entity.dto.CompletionDataConfirmationDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.service.CompletionDataConfirmationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.sql.CompletionDataConfirmationSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.vo.CompletionDataConfirmationVo;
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
 * @author LJ
 * @DESC
 * @date 2026/4/24$
 * @see
 */
@Service
@Slf4j
public class CompletionDataConfirmationServiceImpl implements CompletionDataConfirmationService {
    @Override
    public JSONObject queryMainData(CompletionDataConfirmationDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info("==========================>查询完工数据确认主表数据开始,参数{}", dto);
            List<CompletionDataConfirmation> data = JDBCUtils.getForList(conn, CompletionDataConfirmation.class,
                    PublicDataSql.pageDataSql(CompletionDataConfirmationSql.queryMainData(dto), dto.getPageSize(), dto.getCurrentPage()));
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("total", CollectionUtil.isEmpty(data) ? BigDecimal.ZERO : data.get(0).getTotal());
            log.info("==========================>查询完工数据确认主表数据结束");
            return JS;
        });
    }

    @Override
    public JSONObject queryDetailData(CompletionDataConfirmationDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info("==========================>查询完工数据确认明细数据开始,参数{}", dto);
            List<CompletionDataConfirmationDetail> data = JDBCUtils.getForList(conn, CompletionDataConfirmationDetail.class,
                    CompletionDataConfirmationSql.queryDetailData(dto));
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            log.info("==========================>查询完工数据确认明细数据结束");
            return JS;
        });
    }

    @Override
    public JSONObject saveData(CompletionDataConfirmationVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info("==========================>保存完工数据确认明细数据开始,参数{}", vo);

            if (ObjectUtil.isEmpty(vo) || CollectionUtil.isEmpty(vo.getDetails())) {
                throw new RuntimeException("完工数据确认参数不能为空!");
            }

            int successCount = 0;
            int failCount = 0;

            for (CompletionDataConfirmationDetail detail : vo.getDetails()) {
                try {
                    if (StringUtils.isEmpty(detail.getId())) {
                        saveNewDetail(conn, detail);
                    } else {
                        updateExistingDetail(conn, detail);
                    }
                    successCount++;
                    log.info("处理明细数据成功, 零件图号: {}", detail.getMomCompDrawNo());
                } catch (Exception e) {
                    failCount++;
                    log.error("处理明细数据失败, 零件图号: {}, 错误: {}", detail.getMomCompDrawNo(), e.getMessage(), e);
                    throw new RuntimeException("保存明细数据失败[零件图号:" + detail.getMomCompDrawNo() + "]: " + e.getMessage());
                }
            }

            updatePartOrderStatus(conn, vo.getMomJobNumber(), vo.getMomPartDrawNo());

            JS.put("info", String.format("保存完工数据确认明细数据成功! 成功:%d条, 失败:%d条", successCount, failCount));
            JS.put("successCount", successCount);
            JS.put("failCount", failCount);
            log.info("==========================>保存完工数据确认明细数据结束");
            return JS;
        });
    }

    private void saveNewDetail(Connection conn, CompletionDataConfirmationDetail detail) throws RuntimeException {
        Integer res = JDBCUtils.update(conn, CompletionDataConfirmationSql.insertCompletionDataSql,
                UUID.randomUUID().toString(),
                detail.getMomInOrOutDetailId(),
                detail.getMomJobNumber(),
                detail.getMomPartDrawNo(),
                detail.getMomCompDrawNo(),
                detail.getMomProcessNumber(),
                detail.getMomWeldedParts(),
                detail.getMomSteelSealNumber(),
                detail.getMomApplicant(),
                detail.getMomReviewer(),
                detail.getMomHandledBy(),
                detail.getMomMaterialName(),
                detail.getMomMark(),
                detail.getMomSpecifications(),
                detail.getMomInspectionCode(),
                detail.getMomApplyQuantity(),
                detail.getMomQuantity(),
                detail.getMomReturnQuantity(),
                detail.getMomNotes(),
                detail.getMomDocumentTime(),
                detail.getWorkshopId(),
                UserData.getInstance().getUserData(),
                new UserData().getNowTime().toString()
        );

        if (res <= 0) {
            throw new RuntimeException("新增焊材数据确认记录失败");
        }
    }

    private void updateExistingDetail(Connection conn, CompletionDataConfirmationDetail detail) throws RuntimeException {
        Integer res = JDBCUtils.update(conn, CompletionDataConfirmationSql.updateCompletionDataSql,
                detail.getMomWeldedParts(),
                detail.getMomSteelSealNumber(),
                detail.getMomMaterialName(),
                detail.getMomMark(),
                detail.getMomSpecifications(),
                detail.getMomInspectionCode(),
                detail.getMomApplyQuantity(),
                detail.getMomQuantity(),
                detail.getMomReturnQuantity(),
                detail.getMomNotes(),
                UserData.getInstance().getUserData(),
                new UserData().getNowTime().toString(),
                detail.getId()
        );

        if (res <= 0) {
            throw new RuntimeException("更新焊材数据确认记录失败, ID: " + detail.getId());
        }
    }


    private void updatePartOrderStatus(Connection conn, String jobNumber, String partDrawNo) throws RuntimeException {
        if (StringUtils.isEmpty(jobNumber) || StringUtils.isEmpty(partDrawNo)) {
            log.warn("工号或部件图号为空, 跳过订单状态更新");
            return;
        }

        Integer res = JDBCUtils.update(conn, CompletionDataConfirmationSql.updatePartOrderStatusSql,
                "3",
                jobNumber,
                partDrawNo
        );

        if (res <= 0) {
            log.warn("未找到匹配的部件订单记录, 工号: {}, 部件图号: {}", jobNumber, partDrawNo);
        } else {
            log.info("更新部件订单状态成功, 工号: {}, 部件图号: {}", jobNumber, partDrawNo);
        }
    }
}
