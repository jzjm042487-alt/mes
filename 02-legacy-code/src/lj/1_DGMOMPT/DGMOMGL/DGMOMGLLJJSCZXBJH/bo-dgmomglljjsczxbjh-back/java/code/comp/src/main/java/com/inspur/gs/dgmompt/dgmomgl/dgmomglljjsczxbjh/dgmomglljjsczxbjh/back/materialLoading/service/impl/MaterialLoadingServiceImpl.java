package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.entity.MaterialLoading;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.entity.dto.MaterialLoadingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.service.MaterialLoadingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.sql.MaterialLoadingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author LJ
 * @date 2025/9/10$
 * @see
 */
@Slf4j
@Service
public class MaterialLoadingServiceImpl implements MaterialLoadingService {


    @Override
    public JSONObject getMaterialLoadingList(MaterialLoadingDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询物料上料列表数据开始, 输入参数: {}", dto);
            List<MaterialLoading> returnData = JDBCUtils.getForList(conn, MaterialLoading.class, MaterialLoadingSql.getMaterialLoadingListSql(MaterialLoadingSql.materialLoadingListSql,dto), UserData.getInstance().getUserData());
            JS.put("data", CollectionUtil.isEmpty(returnData) ? new ArrayList<>() : returnData);
            JS.put("info", "查询物料上料列表数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject saveMaterialLoadingData(MaterialLoading materialLoading) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.error(">>>>>>>>>>>>>>>>>>>>>>保存焊材上料数据开始,参数{}", materialLoading);
            try {
                Integer res = JDBCUtils.update(conn, MaterialLoadingSql.saveMaterialLoadingDataSql,
                        UUID.randomUUID().toString(),
                        materialLoading.getMomDeviceName(),
                        materialLoading.getMomGunCode(),
                        materialLoading.getMomInspectionNumber(),
                        materialLoading.getMomLoadingTime(),
                        UserData.getInstance().getUserData(),
                        UserData.getInstance().getUserIDData(),
                        materialLoading.getMomMaterialGrade(),
                        materialLoading.getMomMaterialId(),
                        materialLoading.getMomMaterialName(),
                        materialLoading.getMomSlmxId(),
                        materialLoading.getMomSpecification(),
                        new UserData().getNowTime().toString()
                );
                if (res == 0)
                    throw new RuntimeException("保存上料数据失败!");
                JS.put("info", "保存上料数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存焊材上料数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject getMaterialLoadingRecord(MaterialLoadingDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询物料上料记录数据开始, 输入参数: {}", dto);
            List<MaterialLoading> returnData = JDBCUtils.getForList(conn, MaterialLoading.class, MaterialLoadingSql.getMaterialLoadingListSql(MaterialLoadingSql.getMaterialLoadingRecordSql,dto), UserData.getInstance().getUserIDData());
            JS.put("data", CollectionUtil.isEmpty(returnData) ? new ArrayList<>() : returnData);
            JS.put("info", "查询物料上料列表记录数据成功!");
            return JS;
        });
    }
}
