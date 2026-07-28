package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.entity.CodeFormationQueryEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.service.CodeFormationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo.CodeFormationChildVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo.CodeFormationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo.RecallNumber;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LcpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @Date 2024:01:08 18:14:11
 **/
@Service
public class CodeFormationServiceImpl extends BaseServiceImpl implements CodeFormationService {

    public static final String QUERY_ISPL_SQL = "select distinct  MOMJOBNUMBER,MOMPARTDRAWINGNO MOMPARTSDRAWINGNUMBER\n" + "from DGMOMPTDGMOMGLLXWLGLLJPFB\n" + "where MOMDATASTATE = 0\n" + "  and MOMPARTORDERPLANID IN (select\n" + "                                 PRODUCTIONORDERID\n" + "                             from DGMOMPTDGMOMGLHQYSCZXBHBZ\n" + "                             where ID IN (%s))";
    public static final String FORMAT_STR = "以下工号部件号【%s】已排料，不允许撤回！";
    public static final String MOM_TASK_STATUS = "0";

    /**
     * 根据查询条件获取主列表数据
     *
     * @param queryEntity@return
     */
    @Override
    public JSONObject getMainListData(CodeFormationQueryEntity queryEntity) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(), EntityIdEnum.LJQDMETAID.getMetaId(), EntityIdEnum.SCGLMETAID.getMetaId(), EntityIdEnum.BHBZMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getListSql(queryEntity);
            List<CodeFormationVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<CodeFormationVo>() {
            });
            String countSql = getListCountSql(queryEntity);
            Object obj = getBqlExecuter().executeScalar(countSql, refIds);
            int count = obj == null ? 0 : Integer.parseInt(String.valueOf(obj));
            if (!mainDataList.isEmpty()) {
                for (CodeFormationVo mainData : mainDataList) {
                    String childListSql = getChildListSql(mainData.getID());
                    List<CodeFormationChildVo> childDataList = getBqlExecuter().executeSelectStatement(childListSql, refIds, new BaseConvertToList<CodeFormationChildVo>() {
                    });
                    List<String> list = new ArrayList<>();
                    String res = "";
                    if (!childDataList.isEmpty()) {
                        outer:
                        for (CodeFormationChildVo childData : childDataList) {
                            if (childData.getMOMCODENUMBER() != null && childData.getMOMCODENUMBER().contains("-") && childData.getMOMCODENUMBER().contains("#")) {
                                list.add(childData.getMOMCODENUMBER().split("-")[0].split("#")[0]);
                                list.add(childData.getMOMCODENUMBER().split("-")[1].split("#")[0]);
                                continue outer;
                            } else if (childData.getMOMCODENUMBER() != null && childData.getMOMCODENUMBER().contains("#")) {
                                list.add(childData.getMOMCODENUMBER().split("#")[0]);
                                continue outer;
                            } else if (childData.getMOMCODENUMBER() != null && childData.getMOMCODENUMBER().matches("-?\\d+(\\.\\d+)?")) {
                                list.add(childData.getMOMCODENUMBER().matches("-?\\d+(\\.\\d+)?") ? childData.getMOMCODENUMBER() : "1");
                                continue outer;
                            } else {
                                continue outer;
                            }
                        }
                    }
                    if (!list.isEmpty()) {
                        Collections.sort(list, (s1, s2) -> Integer.parseInt(s1) - Integer.parseInt(s2));
                        res = list.get(0) + "#" + "-" + list.get(list.size() - 1) + "#";
                    }
                    mainData.setMomNumberRange(res);
                    List<CodeFormationChildVo> resChildList = new ArrayList<>();
                    Map<String, List<CodeFormationChildVo>> collect = childDataList.stream().collect(Collectors.groupingBy(CodeFormationChildVo::getDRAWING));
                    Set<String> keySet = collect.keySet();
                    for (String key : keySet) {
                        if (collect.get(key).size() > 1) {
                            List<CodeFormationChildVo> collect1 = collect.get(key).stream().filter(e -> e.getMOMCODENUMBER() != null && !"".equals(e.getMOMCODENUMBER())).sorted(Comparator.comparing(e -> e.getMOMCODENUMBER().replaceAll("\\D", ""), Comparator.comparingInt(Integer::parseInt))).collect(Collectors.toList());
                            if (collect1.size() == 1) {
                                res = collect1.get(0).getMOMCODENUMBER();
                            }
                            if (collect1.size() > 1) {
                                res = collect1.get(0).getMOMCODENUMBER() + "-" + collect1.get(collect1.size() - 1).getMOMCODENUMBER();
                            }
                            CodeFormationChildVo codeFormationChildVo = collect.get(key).get(0);
                            codeFormationChildVo.setMOMCODENUMBER(res);
                            codeFormationChildVo.setQTY(new BigDecimal(collect1.size()));
                            resChildList.add(codeFormationChildVo);
                        } else {
                            resChildList.add(collect.get(key).get(0));
                        }
                    }
                    resChildList = resChildList.stream().sorted(Comparator.comparing(e -> e.getDRAWING().split("-")[1])).collect(Collectors.toList());
                    mainData.setChildVoList(resChildList);
                }
            }
            resJson.put("data", mainDataList);
            resJson.put("total", count);
        } catch (Exception e) {
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据部件订单Id查询子表数据
     *
     * @param partOrderIds@return
     */
    @Override
    public JSONObject getChildListData(List<String> partOrderIds) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(), EntityIdEnum.LJQDMETAID.getMetaId(), EntityIdEnum.SCGLMETAID.getMetaId(), EntityIdEnum.BHBZMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            List<CodeFormationChildVo> resList = new ArrayList<>();
            for (String partOrderId : partOrderIds) {
                String childListSql = getChildListSql(partOrderId);
                List<CodeFormationChildVo> childDataList = getBqlExecuter().executeSelectStatement(childListSql, refIds, new BaseConvertToList<CodeFormationChildVo>() {
                });
                resList.addAll(childDataList);
            }
            resJson.put("data", resList);
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 流程号保存
     *
     * @param mainList@return
     */
    @Override
    public JSONObject saveProcessNumber(List<CodeFormationVo> mainList) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "保存成功!");
        resJson.put("status", 200);

        if (CollectionUtils.isEmpty(mainList)) {
            resJson.put("info", "不能保存空对象!");
            resJson.put("status", 500);
            return resJson;
        }
        try {
            syncTransaction(() -> {
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                IStandardLcp bhbzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BHBZMETAID.getMetaId());
                String mainId = "";
                ArrayList<String> nodeCodes = new ArrayList<>(Collections.singletonList("DGMOMGLHQYSCZXBHBZMX"));

                for (CodeFormationVo mainData : mainList) {
                    ArrayList<String> list = new ArrayList<>();
                    if (mainData.getBHID() != null) {
                        mainId = mainData.getBHID();
                        list.add(mainId);
                        ModifyChangeDetail mainChange = buildMainChange(mainData, mainData.getBHID());
                        bhbzLcp.modify(mainChange);
                        handleChildData(mainData, bhbzLcp, nodeCodes, list, true);
                    } else {
                        IEntityData data = bhbzLcp.retrieveDefault();
                        mainId = data.getID();
                        list.add(mainId);
                        ModifyChangeDetail mainChange = buildMainChange(mainData, data.getID());
                        bhbzLcp.modify(mainChange);
                        mainData.setBHID(data.getID());
                        handleChildData(mainData, bhbzLcp, nodeCodes, list, false);
                    }
                }
                bhbzLcp.save();
                CodeFormationVo vo = mainList.get(0);
                String deleteSql = " delete\n" + "from DGMOMPTDGMOMGLHQYSCZXBHBZMX\n" + "where PARENTID = '" + mainId + "'\n" + "and MomBuildType = '2' ";
                getBqlExecuter().executeBqlStatement(deleteSql);
                String sql = buildDynamicSQL(vo);
                List<CodeFormationChildVo> childDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CodeFormationChildVo>() {
                });
                ArrayList<String> list = new ArrayList<>(Collections.singletonList(mainId));
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
//                if (!CollectionUtils.isEmpty(childDataList)) {
//                    List<CodeFormationChildVo> filteredList = new ArrayList<>();
//                    List<String> batchIds = childDataList.stream().map(CodeFormationChildVo::getID).filter(Objects::nonNull).distinct().collect(Collectors.toList());
//                    List<String> codeList = childDataList.stream().map(CodeFormationChildVo::getMOMCODENUMBER).filter(Objects::nonNull).distinct().collect(Collectors.toList());
//                    for (int i = 0; i < batchIds.size(); i++) {
//
//                        CodeFormationChildVo childVo = childDataList.get(i);
//                        childVo.setID(batchIds.get(i));
//                        childVo.setMOMCODENUMBER(codeList.get(i));
//                        filteredList.add(childVo);
//                    }
                for (CodeFormationChildVo childData : childDataList) {
                    IEntityData newChildData = bhbzLcp.retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail childChange = buildChildChange(childData, newChildData.getID(), "1");
                    mainChange.addChildChangeSet("DGMOMGLHQYSCZXBHBZMX", childChange);
                    bhbzLcp.modify(mainChange);
                }
                bhbzLcp.save();
//                }
            });
        } catch (Throwable e) {
            resJson.put("info", "保存失败!" + e.getLocalizedMessage());
            resJson.put("status", 500);
        }
        return resJson;
    }

    private void handleChildData(CodeFormationVo mainData, IStandardLcp bhbzLcp, List<String> nodeCodes, List<String> list, boolean isModify) {
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getBHID());
        for (CodeFormationChildVo childData : mainData.getChildVoList()) {
            ModifyChangeDetail childChange;
            if (isModify && childData.getBHBZMXID() != null) {
                childChange = buildChildChange(childData, childData.getBHBZMXID(), "0");
            } else {
                IEntityData newChildData = bhbzLcp.retrieveDefaultChild(nodeCodes, list);
                childChange = buildChildChange(childData, newChildData.getID(), "0");
            }
            mainChange.addChildChangeSet("DGMOMGLHQYSCZXBHBZMX", childChange);
            bhbzLcp.modify(mainChange);
        }
    }

    private ModifyChangeDetail buildMainChange(CodeFormationVo mainData, String id) {
        ModifyChangeDetail mainChange = new ModifyChangeDetail(id);
        mainChange.getPropertyChanges().put("ProductionOrderID", mainData.getID());
        mainChange.getPropertyChanges().put("MomFactoryId", mainData.getCjId());
        mainChange.getPropertyChanges().put("MomJobNumber", mainData.getMOMJOBNUMBER());
        mainChange.getPropertyChanges().put("MomPartsDrawingNumber", mainData.getMOMPARTSDRAWINGNUMBER());
        return mainChange;
    }

    private ModifyChangeDetail buildChildChange(CodeFormationChildVo childData, String id, String flag) {
        ModifyChangeDetail change = new ModifyChangeDetail(id);
        change.getPropertyChanges().put("MomComponentId", childData.getCOMPID());
        change.getPropertyChanges().put("MomMaterial", childData.getMRL());
        change.getPropertyChanges().put("MomSpecifications", childData.getPLMGUIGE());
        change.getPropertyChanges().put("MomComponentOrderId", childData.getCOMPONENTORDERID());
        change.getPropertyChanges().put("MomComponentBatchId", childData.getID());
        change.getPropertyChanges().put("MomCodeNumber", childData.getMOMCODENUMBER());
        change.getPropertyChanges().put("MomTaskStatus", MOM_TASK_STATUS);
        change.getPropertyChanges().put("MomNotes", childData.getMOMNOTES());
        change.getPropertyChanges().put("MomDrawing", childData.getDRAWING());
        if (flag.equals("1")) {
            change.getPropertyChanges().put("MomBuildType", "2");
        } else {
            change.getPropertyChanges().put("MomBuildType", "0");
        }
        return change;
    }

    private String buildDynamicSQL(CodeFormationVo vo) {
        return " WITH BaseData AS (\n" +
                "  SELECT DISTINCT\n" +
                "    t.id2 AS COMPONENTORDERID,\n" +
                "    c.ID AS ID,\n" +
                "    d.COMPONENTGID AS COMPID,\n" +
                "    e.MOMCODENUMBER,\n" +
                "    d.COMPONENTDRAWINGNUMBER AS DRAWING,\n" +
                "    e.MOMMATERIAL AS MRL,\n" +
                "    e.MOMSPECIFICATIONS AS PLMGUIGE\n" +
                "  FROM\n" +
                "    (\n" +
                "      SELECT\n" +
                "        a.SEQNUMBER,\n" +
                "        a.SSBJGUID,\n" +
                "        b.id AS id2,\n" +
                "        b.COMPONENTDRAWINGNAME,\n" +
                "        b.COMPONENTDRAWINGNUMBER,\n" +
                "        a.id AS BID\n" +
                "      FROM\n" +
                "        DGMOMPTCOMPONENTBATCHORDER a\n" +
                "        LEFT JOIN DGMOMPTCOMPONENTORDER b ON a.COMPONENTORDERID = b.id\n" +
                "      WHERE\n" +
                "        b.JOBNUMBER = '" + vo.getMOMJOBNUMBER() + "'\n" +
                "        AND b.PARTSDRAWINGNUMBER = '" + vo.getMOMPARTSDRAWINGNUMBER() + "'\n" +
                "        AND b.LEVELCODE = 2\n" +
                "        AND b.COMPONENTDRAWINGNUMBER LIKE '%-0'\n" +
                "    ) t\n" +
                "    LEFT JOIN DGMOMPTCOMPONENTBATCHORDER c ON t.SSBJGUID = c.SSBJGUID\n" +
                "    AND t.SEQNUMBER = SUBSTR(c.SEQNUMBER, 0, INSTR(c.SEQNUMBER, '/') - 1)\n" +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER d ON c.COMPONENTORDERID = d.id\n" +
                "    AND d.JOBNUMBER = '" + vo.getMOMJOBNUMBER() + "'\n" +
                "    AND d.PARTSDRAWINGNUMBER = '" + vo.getMOMPARTSDRAWINGNUMBER() + "'\n" +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX e ON t.BID = e.MOMCOMPONENTBATCHID\n" +
                "    AND e.MOMDATASTATE = 0\n" +
                "  WHERE\n" +
                "    d.COMPONENTDRAWINGNAME = '筒身主体'\n" +
                "),\n" +
                "ID_DATA AS (\n" +
                "  SELECT DISTINCT\n" +
                "    COMPONENTORDERID,\n" +
                "    ID,\n" +
                "    COMPID,\n" +
                "    DRAWING,\n" +
                "    ROW_NUMBER () OVER (PARTITION BY COMPID ORDER BY ID) AS RN\n" +
                "  FROM\n" +
                "    BaseData\n" +
                "   ),\n" +
                "FLOW_DATA AS (\n" +
                "  SELECT DISTINCT\n" +
                "    COMPID,\n" +
                "    MOMCODENUMBER,\n" +
                "    MRL,\n" +
                "    PLMGUIGE,\n" +
                "    ROW_NUMBER () OVER (PARTITION BY COMPID ORDER BY MOMCODENUMBER) AS RN\n" +
                "  FROM\n" +
                "    BaseData\n" +
                "   ) \n" +
                "SELECT DISTINCT\n" +
                "  A.COMPONENTORDERID,\n" +
                "  A.ID,\n" +
                "  A.COMPID,\n" +
                "  B.MOMCODENUMBER,\n" +
                "  A.DRAWING,\n" +
                "  B.MRL,\n" +
                "  B.PLMGUIGE\n" +
                "FROM\n" +
                "  ID_DATA A\n" +
                "  LEFT JOIN FLOW_DATA B ON A.COMPID = B.COMPID\n" +
                "  AND A.RN = B.RN\n" +
                "ORDER BY\n" +
                "  B.MOMCODENUMBER ";
    }


    /**
     * 确认
     *
     * @param mainIds@return
     */
    @Override
    public JSONObject processNumberConfirmation(List<String> mainIds) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "流程编号确认成功!");
        resJson.put("status", 200);
        if (mainIds.isEmpty()) {
            resJson.put("info", "确认数据不能为空!");
            resJson.put("status", 200);
            return resJson;
        }
        try {
            syncTransaction(new CallBack() {
                @Override
                public void execute() {
                    ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                    IStandardLcp bhbzLcp = iLcpFactory.createLcpByBEId("92b33341-8dda-4725-8227-d16eebd1fb0a");
                    IStandardLcp batchLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
                    IStandardLcp xbkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
                    getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                    for (String mainId : mainIds) {
                        EntityFilter filter = new EntityFilter();
                        FilterCondition condition = new FilterCondition(0, "ProductionOrderID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                        filter.addFilterCondition(condition);
                        List<IEntityData> bhbzDatas = bhbzLcp.query(filter);
                        if (!CollectionUtils.isEmpty(bhbzDatas)) {
                            IEntityData bhbzData = bhbzDatas.get(0);
                            Object momJobNumber = bhbzData.getValue("MomJobNumber");
                            Object momPartsDrawingNumber = bhbzData.getValue("MomPartsDrawingNumber");
                            Object factoryId = bhbzData.getValue("MomFactoryId");
                            //流程号回写到零件订单分批   OPERATIONSEQUENCE
                            String sql = "select MomXBKId MOMNOTES, " +
                                    "       MomComponentBatchId ID,\n" +
                                    "       ID BHBZMXID,\n" +
                                    "       MomCodeNumber MOMCODENUMBER,\n" +
                                    "       MomDrawing DRAWING,\n" +
                                    "       MomMaterial MRL,\n" +
                                    "       MomSpecifications PLMGUIGE\n" +
                                    "from DGMOMPTDGMOMGLHQYSCZXBHBZMX\n" +
                                    "where MOMDATASTATE = 0\n" +
                                    "  and ParentID = '" + bhbzData.getID() + "'\n" +
                                    "  and NVL(MOMBUILDTYPE, '0') = '0' ";
                            List<CodeFormationChildVo> bhbzDataMXs = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CodeFormationChildVo>() {
                            });
                            ModifyChangeDetail detail = new ModifyChangeDetail(bhbzData.getID());
                            detail.getPropertyChanges().put("MomMatchrOrNot", true);
                            if (!bhbzDataMXs.isEmpty()) {
                                for (CodeFormationChildVo bhbzDataMX : bhbzDataMXs) {
                                    ModifyChangeDetail batchChange = new ModifyChangeDetail(bhbzDataMX.getID());
                                    batchChange.putItem("operationSequence", bhbzDataMX.getMOMCODENUMBER());
                                    batchLcp.modify(batchChange);
                                    if (bhbzDataMX.getMOMNOTES() == null) {
                                        IEntityData xbkData = xbkLcp.retrieveDefault();
                                        ModifyChangeDetail xbkChange = new ModifyChangeDetail(xbkData.getID());
                                        xbkChange.getPropertyChanges().put("MomBatchNo", bhbzDataMX.getMOMCODENUMBER());
                                        xbkChange.getPropertyChanges().put("MomMaterialQuality", bhbzDataMX.getMRL());
                                        xbkChange.getPropertyChanges().put("MomSpecifications", bhbzDataMX.getPLMGUIGE());
                                        xbkChange.getPropertyChanges().put("MomJobNumber", momJobNumber);
                                        xbkChange.getPropertyChanges().put("MomComponentDrawingNo", momPartsDrawingNumber);
                                        xbkChange.getPropertyChanges().put("MomPartDrawingNumber", bhbzDataMX.getDRAWING());
                                        xbkChange.getPropertyChanges().put("MomBatchProductionOrderId", bhbzDataMX.getID());
                                        xbkChange.getPropertyChanges().put("MomMaterialForm", "2");
                                        xbkChange.getPropertyChanges().put("MomMaterialType", "1");
                                        xbkChange.getPropertyChanges().put("MomNumber", 1);
                                        xbkChange.getPropertyChanges().put("Workshopld", factoryId == null ? "" : factoryId.toString());
                                        xbkLcp.modify(xbkChange);
                                        ModifyChangeDetail bhbzMxChange = new ModifyChangeDetail(bhbzDataMX.getBHBZMXID());
                                        bhbzMxChange.getPropertyChanges().put("MomXBKId", xbkData.getID());
                                        detail.addChildChangeSet("DGMOMGLHQYSCZXBHBZMX", bhbzMxChange);
                                    }
                                    bhbzLcp.modify(detail);
                                }
                                batchLcp.save();
                            }
                        }
                    }
                    bhbzLcp.save();
                    xbkLcp.save();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", "流程编号确认失败!" + e.getLocalizedMessage());
            resJson.put("status", 500);
        }
        return resJson;
    }

    /**
     * 流程号编制撤回
     *
     * @param list@return
     */
    @Override
    public JSONObject recallNumber(List<RecallNumber> list) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "流程号编制撤回成功!");
        resJson.put("status", 200);
        if (CollectionUtils.isEmpty(list)) {
            resJson.put("info", "请选择需要撤回的数据!");
            resJson.put("status", 500);
            return resJson;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bhbzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BHBZMETAID.getMetaId());
        IStandardLcp xbkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> mainIds = list.stream().map(e -> e.getMainId()).collect(Collectors.toList());
            String sql = String.format(QUERY_ISPL_SQL, StringConvertUtil.listConvertInString(mainIds));
            List<CodeFormationVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CodeFormationVo>() {
            });
            if (!CollectionUtils.isEmpty(mainDataList)) {
                String result = mainDataList.stream()
                        .map(e -> e.getMOMJOBNUMBER() + "，" + e.getMOMPARTSDRAWINGNUMBER())
                        .collect(Collectors.joining("；"));
                throw new Exception(String.format(FORMAT_STR, result));
            }
            for (RecallNumber recallNumber : list) {
                String mainId = recallNumber.getMainId();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                mainChange.getPropertyChanges().put("MomDataState", true);
                Iterator<IEntityData> bhmx = bhbzLcp.retrieve(mainId).getData().getChilds().get("DGMOMGLHQYSCZXBHBZMX").iterator();
                while (bhmx.hasNext()) {
                    IEntityData bhmxData = bhmx.next();
                    Object momBuildType = bhmxData.getValue("MomBuildType");
                    if (momBuildType == null || "0".equals(momBuildType) || "2".equals(momBuildType)) {
                        ModifyChangeDetail childChange = new ModifyChangeDetail(bhmxData.getID());
                        childChange.getPropertyChanges().put("MomDataState", true);
                        mainChange.addChildChangeSet("DGMOMGLHQYSCZXBHBZMX", childChange);
                        bhbzLcp.modify(mainChange);
                        Object momXBKId = bhmxData.getValue("MomXBKId");
                        if (momXBKId != null && !"".equals(momXBKId)) {
                            ModifyChangeDetail xbkChange = new ModifyChangeDetail(momXBKId.toString());
                            xbkChange.getPropertyChanges().put("MomDataState", "1");
                            xbkLcp.modify(xbkChange);
                        }
                    }
                }
            }
            xbkLcp.save();
            bhbzLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("info", "流程号编制撤回失败!" + e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    @Override
    public Result updateProcessNumber(CodeFormationVo mainData) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp bhbzLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.BHBZMETAID.getMetaId());
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getBHID());
            for (CodeFormationChildVo childData : mainData.getChildVoList()) {
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getBHBZMXID());
                childChange.getPropertyChanges().put("MomNotes", childData.getMOMNOTES());
                mainChange.addChildChangeSet("DGMOMGLHQYSCZXBHBZMX", childChange);
            }
            bhbzLcp.save();
            return Result.OK("修改成功！");
        });
    }


    //获取主列表sql
    private String getListSql(CodeFormationQueryEntity queryEntity) {
//        String factoryId = new CommonMethods().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  res.ID, " +
                " res.MOMJOBNUMBER, " +
                " res.MOMPARTSDRAWINGNUMBER, " +
                " res.MOMPARTSDRAWINGNAME, " +
                " res.PRODUCTIONSTATUS, " +
                " res.BHID, " +
                " res.PARENTID," +
                " res.factoryName," +
                " res.cjId," +
                " res.MOMMATCHRORNOT " +
                " FROM(SELECT " +
                " a.ID, " +
                " a.MOMJOBNUMBER, " +
                " a.MOMPARTSDRAWINGNUMBER, " +
                " a.MOMPARTSDRAWINGNAME, " +
                " a.MOMBY1 PRODUCTIONSTATUS, " +
                " a.BHID, " +
                " a.PARENTID, " +
                " a.MOMMATCHRORNOT, " +
                " a.factoryName, " +
                " a.cjId, " +
                " rownum rn " +
                " FROM " +
                " ( " +
                " SELECT " +
                " s.ID, " +
                " s.MOMJOBNUMBER, " +
                " s.MOMPARTSDRAWINGNUMBER, " +
                " s.MOMPARTSDRAWINGNAME, " +
                " s.MOMBY1, " +
                " b.ID BHID," +
                " b.ID PARENTID, " +
                " g.MOMFACTORYNAME_CHS FACTORYNAME, " +
                " s.MOMWORKSHOPLD cjId, " +
                " nvl(b.MOMMATCHRORNOT,'0') MOMMATCHRORNOT " +
                " FROM DGMOMPTDGMOMGLCLFSCGL s  " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZ b ON b.PRODUCTIONORDERID = s.ID AND b.MOMDATASTATE = 0 " +
                " LEFT JOIN DGMOMPTGCJMSYMGCGL g on g.ID = s.MOMWORKSHOPLD " +
                " WHERE s.HASDELETED = 0  AND s.MOMWORKSHOPLD = '" + queryEntity.getCjId() + "' ");
        if (queryEntity.getJobNumber() != null && !"".equals(queryEntity.getJobNumber())) {
            sb.append(" AND s.MOMJOBNUMBER LIKE '%" + queryEntity.getJobNumber() + "%' ");
        }
        if (queryEntity.getPartsDrawingNumber() != null && !"".equals(queryEntity.getPartsDrawingNumber())) {
            sb.append(" AND s.MOMPARTSDRAWINGNUMBER LIKE  '%" + queryEntity.getPartsDrawingNumber() + "%' ");
        }
        if (queryEntity.getProductionStatus() != null && !"".equals(queryEntity.getProductionStatus())) {
            sb.append(" AND s.MOMBY1 = '" + queryEntity.getProductionStatus() + "' ");
        }
        sb.append(" ) a " + " WHERE 1=1 ");
        if (queryEntity.getMatchrOrNot() != null && !"".equals(queryEntity.getMatchrOrNot())) {
            sb.append(" AND  a.MOMMATCHRORNOT = '" + queryEntity.getMatchrOrNot() + "' ");
        }
        sb.append(" ) res " + " WHERE rn > (" + queryEntity.getCurrentPage() + "-1) * " + queryEntity.getPageSize() + "  " + "  AND rn <= " + queryEntity.getCurrentPage() + " * " + queryEntity.getPageSize() + " ");
        return sb.toString();
    }

    //查询总条数
    private String getListCountSql(CodeFormationQueryEntity queryEntity) {
//        String factoryId = new CommonMethods().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " count(1) " +
                " FROM " +
                " ( " +
                " SELECT " +
                " nvl(b.MOMMATCHRORNOT,'0') MOMMATCHRORNOT, " +
                " ROWNUM rn " + " FROM DGMOMPTDGMOMGLCLFSCGL s  " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZ b ON b.PRODUCTIONORDERID = s.ID  AND b.MOMDATASTATE = 0 " +
                " WHERE s.HASDELETED = 0  AND s.MOMWORKSHOPLD  = '" + queryEntity.getCjId() + "' ");
        if (queryEntity.getJobNumber() != null && !"".equals(queryEntity.getJobNumber())) {
            sb.append(" AND s.MOMJOBNUMBER LIKE '%" + queryEntity.getJobNumber() + "%' ");
        }
        if (queryEntity.getPartsDrawingNumber() != null && !"".equals(queryEntity.getPartsDrawingNumber())) {
            sb.append(" AND s.MOMPARTSDRAWINGNUMBER LIKE  '%" + queryEntity.getPartsDrawingNumber() + "%' ");
        }
        if (queryEntity.getProductionStatus() != null && !"".equals(queryEntity.getProductionStatus())) {
            sb.append(" AND s.MOMBY1 = '" + queryEntity.getProductionStatus() + "' ");
        }
        sb.append(" ) a " + " WHERE 1=1 ");
        if (queryEntity.getMatchrOrNot() != null && !"".equals(queryEntity.getMatchrOrNot())) {
            sb.append(" AND a.MOMMATCHRORNOT = '" + queryEntity.getMatchrOrNot() + "'");
        }
        return sb.toString();
    }

    //根据主表id查询子表数据
    private String getChildListSql(String id) {
//        String factoryId = new CommonMethods().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT\n" + "    c.ID,\n" + "    c.QTY,\n" +
                "    c.COMPONENTORDERID,\n" + "    q.DRAWING,\n" +
                "    q.COMPNAME,\n" + "    (select CASE\n" + "                WHEN DIAMETER IS NULL THEN\n" +
                "                        'δ' || THICK\n" + "                ELSE 'φ' || DIAMETER || '×' || WALLTHICK\n" +
                "                END AS PLMGUIGE\n" +
                "     from DGMOMPTDGFGMCOMPONENT\n" +
                "     where SSBJGUID = q.SSBJGUID\n" +
                "       and SEQNO like '%' || q.SEQNO || '/' || '%'\n" +
                "       and (LJLB in ('筒身', '管子', '减温器筒身') OR COMPNAME like '%筒身%')\n" +
                "       and COMPNAME NOT like '%筒身主体%'\n" +
                "       and ROWNUM = 1) PLMGUIGE,\n" +
                "    (select MRL\n" + "     from DGMOMPTDGFGMCOMPONENT\n" +
                "     where SSBJGUID = q.SSBJGUID\n" +
                "       and SEQNO like '%' || q.SEQNO || '/' || '%'\n" +
                "       and (LJLB in ('筒身', '管子', '减温器筒身') OR COMPNAME like '%筒身%' )\n" +
                "       and COMPNAME NOT like '%筒身主体%'\n" +
                "       and ROWNUM = 1) MRL,\n" +
                "    q.LEN,\n" + "    q.PLMNAME,\n" +
                "    q.SINGLEWEIGHT,\n" + "    q.ID               COMPID,\n" +
                "    b.MOMCODENUMBER,\n" + "    b.MOMNOTES,\n" + "    b.ID               BHBZMXID,\n" +
                "    s.MOMPARTSDRAWINGNUMBER,\n" + "    s.MOMJOBNUMBER\n" +
                "FROM DGMOMPTCOMPONENTBATCHORDER c\n" +
                "         LEFT JOIN DGMOMPTDGFGMCOMPONENT q ON c.COMPONENTGID = q.ID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX b ON c.ID = b.MOMCOMPONENTBATCHID AND b.MOMDATASTATE = 0 AND NVL(b.MOMBUILDTYPE,'0') = '0' \n" +
                "         LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = c.PARTORDERPLANID\n" +
                "WHERE \n" +
                "  q.SEQNO != '0' AND c.PARTORDERPLANID = '" + id + "'\n" +
                "  AND q.ljlb in ('集箱', '减温器', '管件')\n" +
                "GROUP BY q.SEQNO, c.ID, c.QTY, c.COMPONENTORDERID, q.DRAWING, q.COMPNAME, q.MRL, q.PLMGUIGE, q.LEN, q.PLMNAME,\n" +
                "         q.SINGLEWEIGHT, q.ID, b.MOMCODENUMBER, b.MOMNOTES, b.ID, q.ZJLXH, s.MOMPARTSDRAWINGNUMBER,\n" +
                "         s.MOMJOBNUMBER, q.SSBJGUID\n" + "having count(c.ID) = 1\n" + "ORDER BY q.ZJLXH ASC ");
        return sb.toString();
    }

    private String getBHBZIdByProductionOrderId(String ProductionOrderId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " + " ID " + " FROM DGMOMPTDGMOMGLHQYSCZXBHBZ  " + " WHERE MOMDATASTATE = 0 AND PRODUCTIONORDERID = '" + ProductionOrderId + "'");
        return sb.toString();
    }

    private String getBHBZMXIdByProductionOrderId(CodeFormationChildVo childData) {
        StringBuilder sb = new StringBuilder();
        sb.append("   SELECT  " + " ID " + " FROM DGMOMPTDGMOMGLHQYSCZXBHBZMX  " + " WHERE  " + " MOMDATASTATE = 0  " + " AND MOMCOMPONENTID = '" + childData.getCOMPID() + "' " + " AND MOMCOMPONENTORDERID = '" + childData.getCOMPONENTORDERID() + "' " + " AND MOMCOMPONENTBATCHID = '" + childData.getID() + "'");
        return sb.toString();
    }
}
