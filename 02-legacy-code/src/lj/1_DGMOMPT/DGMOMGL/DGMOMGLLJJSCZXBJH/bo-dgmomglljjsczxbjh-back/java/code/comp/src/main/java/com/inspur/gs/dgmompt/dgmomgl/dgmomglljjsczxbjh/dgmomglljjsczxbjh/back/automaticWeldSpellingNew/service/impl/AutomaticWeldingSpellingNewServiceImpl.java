package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.entity.AutomaticWeldSpellingNew;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.entity.AutomaticWeldingSpellingDetailNew;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.entity.dto.AutomaticWeldSpellingNewDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.service.AutomaticWeldingSpellingNewService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.sql.AutomaticWeldingSpellingNewSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.Diagrams;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.ReportingRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.SmallScreenType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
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
public class AutomaticWeldingSpellingNewServiceImpl implements AutomaticWeldingSpellingNewService {


    /**
     * 查询首页数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getDataByDto(AutomaticWeldSpellingNewDto dto) {
        return PuMethod.method(conn -> {
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询拼屏数据开始");
            JSONObject JS = new JSONObject();
            List<AutomaticWeldSpellingNew> data = JDBCUtils.getForList(conn, AutomaticWeldSpellingNew.class, PublicDataSql.pageDataSql(AutomaticWeldingSpellingNewSql.getDataByDto(dto), dto.getPageSize(), dto.getCurrentPage()));
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("total", CollectionUtil.isEmpty(data) ? 0 : data.get(0).getTotal());
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询拼屏数据结束");
            JS.put("info", "获取数据成功!");
            return JS;
        });
    }


    @Override
    public JSONObject reportingRecords(ReportingRecords reportingRecords) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询报工记录开始");
            JSONObject JS = new JSONObject();
            List<ReportingRecords> records = JDBCUtils.getForList(conn, ReportingRecords.class, AutomaticWeldingSpellingNewSql.selectBGJLData,
                    reportingRecords.getID());
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询报工记录结束");
            JS.put("data", records == null ? new ArrayList<>() : records);
            return JS;
        });
    }

    @Override
    public JSONObject getSpellingData(AutomaticWeldSpellingNewDto dto) {
        return PuMethod.method(conn -> {
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询拼法数据开始,请求参数:{}", dto);
            JSONObject JS = new JSONObject();
            if(StringUtils.isNotEmpty(dto.getIds())) {
                Map<String,Object> map = new HashMap<>();
                for (int i = 0; i < dto.getIds().split(",").length; i++) {

                    List<SmallScreenType> smallScreenTypes = JDBCUtils.getForList(conn, SmallScreenType.class,
                            AutomaticWeldingSpellingNewSql.getSpellingDataSql, dto.getIds().split(",")[ i]);

                    if (smallScreenTypes != null && smallScreenTypes.size() > 0) {
                        for (int j = 0; j < smallScreenTypes.size(); j++) {
                            Diagrams diagrams = JDBCUtils.getInstance(conn, Diagrams.class,
                                    AutomaticWeldingSpellingNewSql.getDiagramsDataSql,
                                    dto.getMomComponentDrawingNo(),
                                    dto.getMomPartsDrawingNumber(),
                                    dto.getMomJobNumber(),
                                    smallScreenTypes.get(j).getTUBELENGTH());
                            smallScreenTypes.get(j).setDIAGRAMS(diagrams);
                            //查询JID
                            String jid = JDBCUtils.getValue(conn, AutomaticWeldingSpellingNewSql.getJIDDataSql,
                                    dto.getIds().split(",")[ i]);
                            if(StringUtils.isNotEmpty(jid)){
                                String status = JDBCUtils.getValue(conn, AutomaticWeldingSpellingNewSql.getJHStatusSql,
                                        dto.getIds().split(",")[ i]);
                                smallScreenTypes.get(j).setStatus(status);
                            }
                            smallScreenTypes.get(j).setJID(jid);
                        }

                    }
                    map.put(dto.getIds().split(",")[ i], smallScreenTypes);
                }

                JS.put("data", map);
            }else
                JS.put("smallScreenTypes", new ArrayList<>());


            JS.put("info", "获取拼法数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询拼法数据结束");
            return JS;
        });
    }

    @Override
    public JSONObject getComponentDrawingNoList(String partOrderId) {
        return PuMethod.method(conn -> {
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询零件图号下拉开始");
            JSONObject JS = new JSONObject();

            if (StringUtils.isEmpty(partOrderId)) {
                throw new RuntimeException("请选择正确的数据");
            }

            List<AutomaticWeldingSpellingDetailNew> data = JDBCUtils.getForList(conn, AutomaticWeldingSpellingDetailNew.class,
                    AutomaticWeldingSpellingNewSql.getComponentDrawingNoListSql, partOrderId);

            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "获取零件图号下拉数据成功!");
            JS.put("status", 200);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询零件图号下拉结束");
            return JS;
        });
    }
}

