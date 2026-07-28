package com.yuejun.springboot.lj.capacitycalculationprocesscomparison.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.PuMethod;
import com.yuejun.springboot.fgmjk.util.StringUtil;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.entity.Comparison;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.entity.ComparisonDetail;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.entity.dto.ComparisonDto;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.service.ComparisonService;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.sql.ComparisonSql;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.vo.ComparisonVo;
import com.yuejun.springboot.lj.entity.SortMeterHeader;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.*;
import java.util.stream.Collectors;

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
