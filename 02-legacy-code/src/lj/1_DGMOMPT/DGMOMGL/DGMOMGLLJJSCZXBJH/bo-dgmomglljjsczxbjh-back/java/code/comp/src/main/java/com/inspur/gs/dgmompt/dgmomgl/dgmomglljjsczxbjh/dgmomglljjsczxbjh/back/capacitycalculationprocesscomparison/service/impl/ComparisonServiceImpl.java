package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity.Comparison;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity.ComparisonDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity.dto.ComparisonDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.service.ComparisonService;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.sql.ComparisonSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.vo.ComparisonVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Slf4j
@Service
public class ComparisonServiceImpl implements ComparisonService {

    @Override
    public JSONObject queryDataList(ComparisonVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<Comparison> data = new ArrayList<>();
            if(CollectionUtil.isNotEmpty(vo.getDtoList())&&vo.getDtoList().size()>0) {
                for (ComparisonDto dto:
                        vo.getDtoList()) {
                    Comparison comparison = new Comparison();
                    comparison.setId(UUID.randomUUID().toString());
                    comparison.setJobNumber(dto.getJobNumber());
                    comparison.setPartsdrawingNumber(dto.getPartNumber());
                    comparison.setComponentdrawingNumber(dto.getCompNumber());
                    comparison.setProcessName(dto.getBigProcessName());
                    comparison.setQty(dto.getQty());
                    List<ComparisonDetail> details = JDBCUtils.getForList(conn, ComparisonDetail.class, ComparisonSql.queryDataSql(dto, vo.getType()));
                    comparison.setDetails(details);
                    data.add(comparison);
                }

            }
            JS.put("data", data);
            return JS;
        });
    }
}
