package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.entity.AutomaticWeldPaoNew;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.entity.AutomaticWeldingPaoDetailNew;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.entity.dto.AutomaticWeldPaoNewDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.service.AutomaticWeldingPaoNewService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.sql.AutomaticWeldingPaoNewSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.ReportingRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.sql.AutomaticWeldingPaoSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
@Slf4j
@Service
public class AutomaticWeldingPaoNewServiceImpl implements AutomaticWeldingPaoNewService {

    /**
     * 查询首页数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getDataByDto(AutomaticWeldPaoNewDto dto) {
        return PuMethod.method(conn -> {
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询跑屏数据开始");
            JSONObject JS = new JSONObject();
            List<AutomaticWeldPaoNew> data = JDBCUtils.getForList(conn, AutomaticWeldPaoNew.class, PublicDataSql.pageDataSql(AutomaticWeldingPaoNewSql.getDataByDto(dto), dto.getPageSize(), dto.getCurrentPage()));
            JS.put("data", CollectionUtil.isEmpty( data) ? new ArrayList<>() : data);
            JS.put("total", CollectionUtil.isEmpty( data) ? 0 : data.get(0).getTotal());
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询跑屏数据结束");
            JS.put("info", "获取数据成功!");
            return JS;
        });
    }

    /**
     * 查询明细数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getDetailDataByDto(AutomaticWeldPaoNewDto dto) {
        return PuMethod.method(conn -> {
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询跑屏明细数据开始");
            JSONObject JS = new JSONObject();
            List<AutomaticWeldingPaoDetailNew> data = JDBCUtils.getForList(conn, AutomaticWeldingPaoDetailNew.class, PublicDataSql.pageDataSql(AutomaticWeldingPaoNewSql.getDetailDataByDto(dto),
                    dto.getPageSize(), dto.getCurrentPage()), dto.getId());
            JS.put("data",CollectionUtil.isEmpty( data) ? new ArrayList<>() : data);
            JS.put("total",CollectionUtil.isEmpty( data) ? 0 : data.get(0).getTotal());
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询跑屏明细数据结束");
            JS.put("info", "获取数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject reportingRecords(ReportingRecords reportingRecords) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询报工记录开始");
            JSONObject JS = new JSONObject();
            List<ReportingRecords> records = JDBCUtils.getForList(conn, ReportingRecords.class, AutomaticWeldingPaoNewSql.selectBGJLData,
                    reportingRecords.getID());

            if (CollectionUtil.isNotEmpty(records) && records.size() > 0) {
                String ids = records.stream()
                        .map(ReportingRecords::getBID)
                        .filter(bid -> bid != null && !bid.isEmpty())
                        .distinct()
                        .collect(Collectors.joining(","));
                if (StringUtils.isNotEmpty(ids)) {
                    List<ReportingRecords> resList = JDBCUtils.getForList(conn, ReportingRecords.class, AutomaticWeldingPaoNewSql.getBZBGCOMPQTY.replace("@ids", StringUtils.conversionDataForIn(ids)));
                    if(CollectionUtil.isNotEmpty(resList)) {
                        Map<String, BigDecimal> compQtyMap = resList.stream()
                                .filter(record -> StringUtils.isNotEmpty(record.getBID()) && record.getCOMPQTY() != null)
                                .collect(Collectors.toMap(
                                        ReportingRecords::getBID,
                                        ReportingRecords::getCOMPQTY,
                                        (existing, replacement) -> existing
                                ));
                        records.forEach(record -> {
                            String bid = record.getBID();
                            BigDecimal compQty = bid != null ? compQtyMap.getOrDefault(bid, BigDecimal.ZERO) : BigDecimal.ZERO;
                            record.setCOMPQTY(compQty);
                        });
                    }
                }
                records.forEach(record -> {
                    if (record.getCOMPQTY() == null)
                        record.setCOMPQTY(BigDecimal.ZERO);
                });
            }
            if (records == null) {
                JS.put("info", "无报工记录!");
                JS.put("data", new ArrayList<>());
            }
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询报工记录结束");
            JS.put("data", records == null ? new ArrayList<>() : records);
            return JS;
        });
    }

}

