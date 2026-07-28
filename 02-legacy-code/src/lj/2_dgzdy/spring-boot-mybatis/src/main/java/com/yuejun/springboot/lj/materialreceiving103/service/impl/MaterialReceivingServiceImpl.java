package com.yuejun.springboot.lj.materialreceiving103.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.HttpUtil;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.PuMethod;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.materialreceiving103.entity.MaterialOrder;
import com.yuejun.springboot.lj.materialreceiving103.entity.dto.MaterialOrderDto;
import com.yuejun.springboot.lj.materialreceiving103.service.MaterialReceivingService;
import com.yuejun.springboot.lj.materialreceiving103.sql.MaterialReceivingSql;
import com.yuejun.springboot.mapper.UserData;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @author LJ
 * @date 2025/10/11$
 * @see
 */
@Service
@Slf4j
public class MaterialReceivingServiceImpl implements MaterialReceivingService {
    /**
     * 查询工单、部件图号数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getPartOrderData(MaterialOrderDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询工单数据开始");
                List<MaterialOrder> list = JDBCUtils.getForList(conn, MaterialOrder.class,
                        MaterialReceivingSql.getPartOrderData(MaterialReceivingSql.partOrderDataSql, dto));
                JS.put("data", CollectionUtil.isNotEmpty(list) ? list : new ArrayList<>());
                JS.put("info", "查询数据成功！");
            } finally {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询工单数据结束");
            }
            return JS;
        });
    }

    /**
     * 部件集合
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getPartData(MaterialOrderDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();

            log.error(">>>>>>>>>>>>>>>>>>>>>>查询部件集合数据开始");
            if (StringUtils.isEmpty(dto.getMomJobNumber()))
                throw new IllegalArgumentException("工号不能为空");
            if (StringUtils.isEmpty(dto.getMomPartDrawNo()))
                throw new IllegalArgumentException("部件图号不能为空");
            MaterialOrder partNo = JDBCUtils.getInstance(conn, MaterialOrder.class, MaterialReceivingSql.queryPartSql, dto.getMomJobNumber(), dto.getMomPartDrawNo());
            JS.put("data", ObjectUtil.isNotEmpty(partNo) ? partNo : new MaterialOrder());
            JS.put("info", "查询数据成功！");
            log.error(">>>>>>>>>>>>>>>>>>>>>>查询部件集合数据结束");
            return JS;
        });
    }

    /**
     * 查询零件图号数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getCompData(MaterialOrderDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询零件图号数据开始");
                List<MaterialOrder> list = JDBCUtils.getForList(conn, MaterialOrder.class,
                        MaterialReceivingSql.getCompOrderData(MaterialReceivingSql.compOrderDataSql, dto));
                JS.put("data", CollectionUtil.isNotEmpty(list) ? list : new ArrayList<>());
                JS.put("info", "查询查询零件图号数据成功！");
            } finally {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询零件图号数据结束");
            }
            return JS;
        });
    }

    /**
     * 查询接长形式数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getMomFormData(MaterialOrderDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询接长形式数据开始");
                List<MaterialOrder> list = JDBCUtils.getForList(conn, MaterialOrder.class,
                        MaterialReceivingSql.getMomFormData(MaterialReceivingSql.getMomFormSql, dto));
                JS.put("data", CollectionUtil.isNotEmpty(list) ? list : new ArrayList<>());
                JS.put("info", "查询查询接长形式数据成功！");
            } finally {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询接长形式数据结束");
            }
            return JS;
        });
    }

    /**
     * 材质或规格数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getMaterOrSpeData(MaterialOrderDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询材质或规格数据开始");
                List<MaterialOrder> list = JDBCUtils.getForList(conn, MaterialOrder.class,
                        MaterialReceivingSql.getMaterOrSpeData(MaterialReceivingSql.getMaterOrSpeSql, dto));
                JS.put("data", CollectionUtil.isNotEmpty(list) ? list : new ArrayList<>());
                JS.put("info", "查询材质或规格数据成功！");
            } finally {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询材质或规格数据结束");
            }
            return JS;
        });
    }

    /**
     * 保存收料数据
     *
     * @param order
     * @return
     */
    @Override
    public JSONObject saveData(MaterialOrder order) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.error(">>>>>>>>>>>>>>>>>>>>>>保存收料数据开始");
                order.setId(UUID.randomUUID().toString());
                sendToAS(covert(order));
                JDBCUtils.update(conn, MaterialReceivingSql.insertDataSql,
                        order.getId(), order.getMomCompDrawNo(),
                        UserData.getInstance().getUserData(),
                        UserData.getInstance().getUserIDData(),
                        new UserData().getNowTime().toString(),
                        UserData.getInstance().getUserData(),
                        UserData.getInstance().getUserIDData(),
                        new UserData().getNowTime().toString(), "0",
                        order.getMomForm(), order.getMomIsPip(),
                        order.getMomJobNumber(), order.getMomLeft(), order.getMomLength(), "0",
                        order.getMomMaterial(), order.getMomPartDrawNo(), order.getMomQty(),
                        order.getMomRight(), order.getMomSpecifications(), order.getMomStock(),
                        new UserData().getNowTime().toString(), "ba78a506-8f9f-49d3-8632-e548746c7b56",
                        order.getMomWorkCenterCode(),
                        order.getMomTransferWarehouseID(),
                        order.getMomDestinationWarehouseID(),
                        order.getMomLineId());
                JS.put("info", "保存收料数据成功！");
            } finally {
                log.error(">>>>>>>>>>>>>>>>>>>>>>保存收料数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject getData(MaterialOrderDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询收料记录数据开始");
                List<MaterialOrder> list = JDBCUtils.getForList(conn, MaterialOrder.class,
                        MaterialReceivingSql.queryData(MaterialReceivingSql.queryDataSql, dto));
                JS.put("data", CollectionUtil.isNotEmpty(list) ? list : new ArrayList<>());
                JS.put("info", "查询收料记录数据成功！");
            } finally {
                log.error(">>>>>>>>>>>>>>>>>>>>>>查询收料记录数据结束");
            }
            return JS;
        });
    }

    private void sendToAS(Map<String, Object> map) throws RuntimeException {
        //请求立库入库接口
        String url = HttpUtil.ESB_ZS + "/" + HttpUtil.PostInputWarehouseOrder;
        String str = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.PostInputWarehouseOrder)
                .body(JSON.toJSONString(map), "application/json")
                .timeout(5000)
                .execute().body();
        com.alibaba.fastjson.JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if (!"100".equals(code)) {
            throw new RuntimeException(data.get("mesg").toString());
        }
    }

    private Map<String, Object> covert(MaterialOrder order) throws RuntimeException {
        Map<String, Object> map = new HashMap<>();
        if (StringUtils.isEmpty(order.getMomSpecifications()))
            throw new RuntimeException("规格不能为空!!!");
        if (!order.getMomSpecifications().contains("×"))
            throw new RuntimeException("规格格式错误!!!");
        map.put("WorkCenterID", "LK01");
        map.put("TaskID", order.getId());
        map.put("OutputRackID", order.getMomTransferWarehouseID());
        map.put("WarehouseID", order.getMomDestinationWarehouseID());
        map.put("CenterPosition", order.getMomStock());
        map.put("part_no", order.getMomJobNumber());
        map.put("part_drawing_no", order.getMomPartDrawNo());
        map.put("component_no", order.getMomCompDrawNo());
        map.put("material_quality", order.getMomMaterial());
        map.put("outside_diameter", order.getMomSpecifications().split("×")[0].replace("φ", "").replace("Φ", ""));
        map.put("wall_thickness", order.getMomSpecifications().split("×")[1]);
        map.put("material_length", order.getMomLength());
        map.put("material_reallength", order.getMomLength());
        map.put("material_number", order.getMomQty());
        map.put("broove_1", order.getMomLeft());
        map.put("broove_2", order.getMomRight());
        map.put("splicing", order.getMomForm());
        map.put("line_id", order.getMomLineId());
        map.put("priority", 1);
        map.put("pipe_property", order.getPipeProperty());
        log.error("=================>请求智能立库接口参数：" + JSON.toJSONString(map));
        return map;
    }
}
