package com.yuejun.plm.sym.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.yuejun.plm.gzy.controller.SyncWeldingController;
import com.yuejun.plm.sym.domain.*;
import com.yuejun.plm.sym.mapper.MaterialSummaryMapper;
import com.yuejun.plm.sym.mapper.PipeTechnologyMainMapper;
import com.yuejun.plm.sym.mapper.WeldingMaterialSummaryMapper;
import com.yuejun.plm.sym.service.*;
import com.yuejun.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Author sym
 * @name INPLMServiceImpl
 * @title null.java
 * @Date 2024:08:12 16:02:17
 **/
@Service
@Slf4j
public class INPLMServiceImpl implements INPLMService {
    private static final Logger logger = LoggerFactory.getLogger(SyncWeldingController.class);

    @Resource
    private IMaterialSummaryService iMaterialSummaryService;
    @Resource
    private IMaterialSummaryChildService iMaterialSummaryChildService;
    @Resource
    private MaterialSummaryMapper materialSummaryMapper;
    @Resource
    private IWeldingMaterialSummaryService iWeldingMaterialSummaryService;
    @Resource
    private IWeldingMaterialSummaryChildService iWeldingMaterialSummaryChildService;
    @Resource
    private WeldingMaterialSummaryMapper weldingMaterialSummaryMapper;
    @Resource
    private IPipeTechnologyMainService iPipeTechnologyMainService;
    @Resource
    private IPipeTechnologyChildService iPipeTechnologyChildService;
    @Resource
    private IPipeTechnologyInfoService iPipeTechnologyInfoService;
    @Resource
    private PipeTechnologyMainMapper pipeTechnologyMainMapper;

    @Override
    @Transactional
    public Result synchronizationMaterialSummary(JSONObject jsonObject) {
        logger.error("材料汇总数据同步,参数:{}", jsonObject);
        try {
            Parent parent = JSON.parseObject(jsonObject.toJSONString(), Parent.class);
            Map<String, Object> map = encapsulatingData(parent);
            List<MaterialSummaryMain> list = materialSummaryMapper.selectByMap(map);
            if (list == null || list.size() == 0) {
                List<?> mainDataList = parent.getData();
                List<MaterialSummaryMain> mainList = new ArrayList<>();
                List<MaterialSummaryChild> childList = new ArrayList<>();
                for (Object data : mainDataList) {
                    MaterialSummaryMain mainData = JSON.parseObject(data.toString(), MaterialSummaryMain.class);
                    String mainId = UUID.randomUUID().toString();
                    mainData.setID(mainId);
                    mainList.add(mainData);
                    mainData.setBjth(parent.getBjth());
                    mainData.setSsbjbb(parent.getSsbjbb());
                    mainData.setSsbjguid(parent.getBjth() + "-" + parent.getSsbjbb());
                    List<MaterialSummaryChild> clhzb = mainData.getClhzb();
                    if (CollectionUtils.isEmpty(clhzb)) {
                        continue;
                    }
                    clhzb.stream().forEach(e -> {
                        e.setParentID(mainId);
                        e.setID(UUID.randomUUID().toString());
                    });
                    childList.addAll(clhzb);
                }
                iMaterialSummaryService.saveBatch(mainList);
                iMaterialSummaryChildService.saveBatch(childList);
            }
        } catch (Exception e) {
            throw new RuntimeException("材料汇总数据接收失败" + e.getLocalizedMessage());
        }
        return Result.success("材料汇总数据接收成功");
    }

    @Override
    @Transactional
    public Result synchronizationWeldingMaterialSummary(JSONObject jsonObject) {
        logger.error("焊材汇总数据同步,参数:{}", jsonObject);
        try {
            Parent parent = JSON.parseObject(jsonObject.toJSONString(), Parent.class);
            Map<String, Object> map = encapsulatingData(parent);
            List<WeldingMaterialsSummaryMain> list = weldingMaterialSummaryMapper.selectByMap(map);
            if (list == null || list.size() == 0) {
                List<?> mainDataList = parent.getData();
                List<WeldingMaterialsSummaryMain> mainList = new ArrayList<>();
                List<WeldingMaterialsSummaryChild> childList = new ArrayList<>();
                for (Object data : mainDataList) {
                    WeldingMaterialsSummaryMain mainData = JSON.parseObject(data.toString(), WeldingMaterialsSummaryMain.class);
                    String mainId = UUID.randomUUID().toString();
                    mainData.setID(mainId);
                    mainList.add(mainData);
                    mainData.setBjth(parent.getBjth());
                    mainData.setSsbjbb(parent.getSsbjbb());
                    mainData.setSsbjguid(parent.getBjth() + "-" + parent.getSsbjbb());
                    List<WeldingMaterialsSummaryChild> hchz = mainData.getHchz();
                    if (CollectionUtils.isEmpty(hchz)) {
                        continue;
                    }
                    hchz.stream().forEach(e -> {
                        e.setParentID(mainId);
                        e.setID(UUID.randomUUID().toString());
                    });
                    childList.addAll(hchz);
                }
                iWeldingMaterialSummaryService.saveBatch(mainList);
                iWeldingMaterialSummaryChildService.saveBatch(childList);
            }
        } catch (Exception e) {
            throw new RuntimeException("焊材汇总数据接收失败" + e.getLocalizedMessage());
        }
        return Result.success("焊材汇总数据接收成功");
    }

    @Override
    @Transactional
    public Result synchronizationPipeTechnologyInfo(JSONObject jsonObject) {
        logger.error("管子工艺数据同步,参数:{}", jsonObject);
        try {
            Parent parent = JSON.parseObject(jsonObject.toJSONString(), Parent.class);
            Map<String, Object> map = encapsulatingData(parent);
            List<PipeTechnologyMain> list = pipeTechnologyMainMapper.selectByMap(map);
            if (list == null || list.size() == 0) {
                List<?> mainDataList = parent.getData();
                if (mainDataList == null) {
                    throw new Exception("接收实体主表对象不能为空");
                }
                List<PipeTechnologyMain> mainList = new ArrayList<>();
                List<PipeTechnologyChild> childList = new ArrayList<>();
                List<PipeTechnologyInfo> infoList = new ArrayList<>();
                for (Object data : mainDataList) {
                    PipeTechnologyMain mainData = JSON.parseObject(data.toString(), PipeTechnologyMain.class);
                    String mainId = UUID.randomUUID().toString();
                    mainData.setID(mainId);
                    mainList.add(mainData);
                    mainData.setBjth(parent.getBjth());
                    mainData.setSsbjbb(parent.getSsbjbb());
                    mainData.setSsbjguid(parent.getBjth() + "-" + parent.getSsbjbb());
                    List<PipeTechnologyChild> clhzb = mainData.getGzysjb();
                    if (CollectionUtils.isEmpty(clhzb)) {
                        continue;
                    }
                    clhzb.stream().forEach(e -> {
                        e.setParentID(mainId);
                        String childId = UUID.randomUUID().toString();
                        e.setID(childId);
                        List<PipeTechnologyInfo> gzxx = e.getPiptinfo();
                        if (!CollectionUtils.isEmpty(gzxx)) {
                            gzxx.stream().forEach(a -> {
                                a.setParentID(childId);
                                a.setID(UUID.randomUUID().toString());
                            });
                            infoList.addAll(gzxx);
                        }
                    });
                    childList.addAll(clhzb);
                }
                iPipeTechnologyMainService.saveBatch(mainList);
                iPipeTechnologyChildService.saveBatch(childList);
                iPipeTechnologyInfoService.saveBatch(infoList);
            }
        } catch (Exception e) {
            throw new RuntimeException("管子信息数据接收失败" + e.getLocalizedMessage());
        }
        return Result.success("管子信息数据接收成功");
    }

    public Map<String, Object> encapsulatingData(Parent parent) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("BJTH", parent.getBjth());
        map.put("SSBJBB", parent.getSsbjbb());
        return map;
    }

}
