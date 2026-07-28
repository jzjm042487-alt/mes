package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity.BakingTime;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity.ChangeFurnaceEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity.DryingMachineManagement;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity.RelocationEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.service.IDryingMachineManagementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.vo.MigrationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.vo.RelocationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import io.iec.edp.caf.boot.context.CAFContext;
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
 * @name DryingMachineManagementServiceImpl
 * @title null.java
 * @Date 2024:04:24 10:23:54
 **/
@Service
public class DryingMachineManagementServiceImpl extends BaseService implements IDryingMachineManagementService {

    /**
     * 获取主表数据
     *
     * @param dryingMachineManagement
     * @return
     */
    @Override
    public JSONObject getMainList(DryingMachineManagement dryingMachineManagement) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String hjSql = getHJData(dryingMachineManagement.getCKID(), dryingMachineManagement.getID());
        try {
            List<DryingMachineManagement> machineManagements = getBqlExecuter().executeSelectStatement(hjSql, new BaseConvertToList<DryingMachineManagement>() {
            });
            if (machineManagements.isEmpty()) {
                resJson.put("data", "");
                return resJson;
            }
            for (DryingMachineManagement machineManagement : machineManagements) {
                String kcmxId = machineManagement.getMOMINVENTORYID();
                String momdryingmachinetype = machineManagement.getMOMDRYINGMACHINETYPE();
                String getBakingTimeSql = getBakingTimeSql(kcmxId, momdryingmachinetype);
                List<BakingTime> bakingTimes = getBqlExecuter().executeSelectStatement(getBakingTimeSql, new BaseConvertToList<BakingTime>() {
                });
                if (!bakingTimes.isEmpty()) {
                    BakingTime bakingTime = bakingTimes.get(0);
                    machineManagement.setSTANDARDBAKINGTIME(bakingTime.getSTANDARDBAKINGTIME());
                    BigDecimal day = BigDecimal.valueOf(60).multiply(BigDecimal.valueOf(12));
                    if (bakingTime.getMOMUNIT() != null && !"".equals(bakingTime.getMOMUNIT())) {
                        if (bakingTime.getMOMUNIT().equals("0")) {
                            machineManagement.setMomMaxBWTime(new BigDecimal(bakingTime.getMOMHOLDINGTIMEUPPER()).multiply(BigDecimal.valueOf(60)).toString());
                        }
                        if (bakingTime.getMOMUNIT().equals("1")) {
                            machineManagement.setMomMaxBWTime(new BigDecimal(bakingTime.getMOMHOLDINGTIMEUPPER()).multiply(day).toString());
                        }
                        if (bakingTime.getMOMUNIT().equals("2")) {
                            machineManagement.setMomMaxBWTime(new BigDecimal(bakingTime.getMOMHOLDINGTIMEUPPER()).multiply(day.multiply(BigDecimal.valueOf(7))).toString());
                        }
                        if (bakingTime.getMOMUNIT().equals("3")) {
                            machineManagement.setMomMaxBWTime(new BigDecimal(bakingTime.getMOMHOLDINGTIMEUPPER()).multiply(day.multiply(BigDecimal.valueOf(30))).toString());
                        }
                    }
                }
            }
            resJson.put("data", machineManagements);
        } catch (Exception e) {
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String getBakingTimeSql(String kcmxId, String momdryingmachinetype) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " k.ID, ");
        if (momdryingmachinetype.equals("0")) {
            sb.append(" TO_CHAR(w.MOMSTANDARDBAKINGTIME) BAKINGTIME," +
                    "  w.MOMSTANDARDBAKINGTIME STANDARDBAKINGTIME,");
        }
        if (momdryingmachinetype.equals("1")) {
            sb.append(" TO_CHAR(w.MOMHDSTANDARDBAKINGTIME) BAKINGTIME," +
                    " w.MOMHDSTANDARDBAKINGTIME STANDARDBAKINGTIME,");
        }
        sb.append(" b.MOMHOLDINGTIMEUPPER, " +
                " b.MOMUNIT " +
                " FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX k " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON k.MOMMATERIALID = w.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJHCRJKBWSJ b ON b.PARENTID = w.ID  ");
        if (momdryingmachinetype != null && !"".equals(momdryingmachinetype)) {
            sb.append(" AND b.MOMTYPE = '" + momdryingmachinetype + "' ");
        }
        sb.append(" WHERE " +
                " k.MOMDATASTATE = 0  " +
                " AND w.MOMDATASTATE = 0  " +
                " AND k.ID = '" + kcmxId + "'");

        return sb.toString();
    }

    private String getHJData(String warehouseId, String id) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " a.ID, " +
                " a.MOMDRYINGMACHINENUMBER, " +
                " a.MOMDRYINGMACHINENAME, " +
                " a.MOMDRYINGMACHINETYPE, " +
                " a.MOMDRYINGMACHINESTATUS, " +
                " a.CKID, " +
                " a.MOMWAREHOUSENAME, " +
                " a.KQID, " +
                " a.MOMRESERVOIRAREANAME, " +
                " a.MOMBAKINGSTARTTIME, " +
                " a.MOMBAKINGENDTIME," +
                " a.MOMINVENTORYID," +
                " ( SELECT " +
                " sum(MOMPHYSICALLNVENTORY) " +
                " FROM DGMOMPTDGMOMGLLJJCKGLKCMX " +
                " WHERE MOMDATASTATE = 0  " +
                " AND MOMPHYSICALLNVENTORY > 0 " +
                " AND MOMWAREHOUSEID = a.CKID " +
                " AND MOMRESERVOIRAREAID = a.KQID) MOMACTUALFURNACESNUM " +
                " FROM " +
                " ( " +
                " SELECT " +
                " h.ID, " +
                " h.MOMDRYINGMACHINENUMBER, " +
                " h.MOMDRYINGMACHINENAME, " +
                " h.MOMDRYINGMACHINETYPE, " +
                " h.MOMDRYINGMACHINESTATUS, " +
                " c.ID CKID, " +
                " c.MOMWAREHOUSENAME, " +
                " q.ID KQID, " +
                " q.MOMRESERVOIRAREANAME, " +
                " TO_CHAR(k.MOMBAKINGSTARTTIME,'YYYY-MM-DD HH24:MI:SS') MOMBAKINGSTARTTIME," +
                " TO_CHAR(k.MOMBAKINGENDTIME,'YYYY-MM-DD HH24:MI:SS') MOMBAKINGENDTIME," +
                " k.MOMINVENTORYID, " +
                " ROW_NUMBER ( ) OVER ( PARTITION BY h.ID ORDER BY k.MOMBAKINGSTARTTIME DESC ) rn  " +
                " FROM " +
                " DGMOMPTDGMOMGLSYMHJGL h " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON h.MOMWAREHOUSEID = c.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON q.ID = h.MOMRESERVOIRAREAID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYHBJLK k ON k.MOMHJGLID = h.ID AND k.MOMTYPE = '正常烘焙' " +
                " WHERE " +
                " h.MOMDATASTATE = 0 ");
        if (id != null && !"".equals(id)) {
            sb.append(" AND h.ID = '" + id + "'");
        }
        if (warehouseId != null && !"".equals(warehouseId)) {
            sb.append(" AND h.MOMWAREHOUSEID = '" + warehouseId + "'");
        }
        sb.append(" ) a  " +
                " WHERE " +
                " a.rn = 1 " +
                " ORDER BY a.MOMDRYINGMACHINENUMBER ASC ");
        return sb.toString();
    }

    /**
     * 获取当前用户所在仓库信息
     *
     * @return
     */
    @Override
    public JSONObject getDefaultWarehouse() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询仓库数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ryfzxxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.RYFZXXMETAID.getMetaId());
        IStandardLcp ckxxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.CKXXMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        try {
            EntityFilter filter = new EntityFilter();
            FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.Equal, userId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(condition1);
            List<IEntityData> dataList = ryfzxxLcp.query(filter);
            if (dataList.size() == 0) {
                throw new Exception("人员辅助信息表不存在此用户，请配置好再试！");
            }
            List<Map> res = new ArrayList<>();
//            List<String> list = new ArrayList<>();
            for (IEntityData data : dataList) {
                if (data.getValue("MomWareHouseId") != null && !"".equals((String) data.getValue("MomWareHouseId"))) {
                    String momWareHouseIds = data.getValue("MomWareHouseId").toString();
                    String workshopId = (String) data.getValue("WorkshopId");
                    if (momWareHouseIds.contains(",")) {
                        String[] split = momWareHouseIds.split(",");
                        List<String> list = Arrays.asList(split);
                        for (String id : list) {
                            EntityFilter filter1 = new EntityFilter();
                            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, id, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                            filter1.addFilterCondition(condition);
                            List<IEntityData> ckDatas = ckxxLcp.query(filter1);
                            for (IEntityData ckData : ckDatas) {
                                HashMap<String, String> map = new HashMap<>();
                                map.put("ID", ckData.getID());
                                map.put("warehouseName", ckData.getValue("MomWarehouseName").toString());
                                map.put("workshopId", workshopId);
                                res.add(map);
                            }
                        }
                    } else {
//                        list.add(momWareHouseIds);
                        EntityFilter filter1 = new EntityFilter();
                        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, momWareHouseIds, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                        filter1.addFilterCondition(condition);
                        List<IEntityData> ckDatas = ckxxLcp.query(filter1);
                        for (IEntityData ckData : ckDatas) {
                            HashMap<String, String> map = new HashMap<>();
                            map.put("ID", ckData.getID());
                            map.put("warehouseName", ckData.getValue("MomWarehouseName").toString());
                            map.put("workshopId", workshopId);
                            res.add(map);
                        }
                    }
                }
            }
          /*  if (list.size() == 0) {
                throw new Exception("请在人员辅助信息页面维护仓库信息！");
            }
            for (String id : list) {
                EntityFilter filter1 = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, id, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter1.addFilterCondition(condition);
                List<IEntityData> ckDatas = ckxxLcp.query(filter1);
                for (IEntityData ckData : ckDatas) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("ID", ckData.getID());
                    map.put("warehouseName", ckData.getValue("MomWarehouseName").toString());
                    res.add(map);
                }
            }*/
            resJson.put("data", res);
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
     * 查询仓库下的库区
     *
     * @param warehouseId
     * @param type
     * @return
     */
    @Override
    public JSONObject getWarehouseArea(String warehouseId, String type) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询库区数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp kqxxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.KQXXMETAID.getMetaId());
        try {
            EntityFilter filter = new EntityFilter();
            FilterCondition condition1 = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, warehouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
            filter.addFilterCondition(condition1);
            FilterCondition condition = null;
            if (type.equals("1")) {
                condition = new FilterCondition(0, "MomReservoirAreaType", ExpressCompareType.Equal, type, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(condition);
            }
            if (type.equals("0")) {
                condition = new FilterCondition(0, "MomReservoirAreaType", ExpressCompareType.Equal, type, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(condition);
            }
            //排序条件
            ArrayList<SortCondition> sortlist = new ArrayList<>();
            //排序条件1，可以是多个
            SortCondition sortCondition = new SortCondition("MomReservoirAreaCode", SortType.Asc);
            sortlist.add(sortCondition);
            filter.setSortConditions(sortlist);
            filter.getFilterConditions().get(filter.getFilterConditions().size() - 1).setRelation(ExpressRelationType.Empty);
            List<IEntityData> query = kqxxLcp.query(filter);
            List<Map> res = new ArrayList<>();
            for (IEntityData data : query) {
                Map<String, Object> map = new HashMap<>();
                map.put("ID", data.getID());
                map.put("MomReservoirAreaName", data.getValue("MomReservoirAreaName"));
                res.add(map);
            }
            resJson.put("data", res);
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
     * 查询库区下的货位
     *
     * @param kqId@return
     */
    @Override
    public JSONObject getStorageLocation(String kqId) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询货位数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp hwxxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HWXXMETAID.getMetaId());
        try {
            EntityFilter filter = new EntityFilter();
            FilterCondition condition1 = new FilterCondition(0, "MomReservoirAreaMessage", ExpressCompareType.Equal, kqId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(condition1);
            ArrayList<SortCondition> sortlist = new ArrayList<>();
            SortCondition sortCondition = new SortCondition("MomGoodsAllocation", SortType.Asc);
            sortlist.add(sortCondition);
            filter.setSortConditions(sortlist);
            List<IEntityData> query = hwxxLcp.query(filter);
            List<Map> res = new ArrayList<>();
            for (IEntityData data : query) {
                Map<String, Object> map = new HashMap<>();
                map.put("ID", data.getID());
                map.put("MomGoodsAllocation", data.getValue("MomGoodsAllocation"));
                res.add(map);
            }
            resJson.put("data", res);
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
     * 换炉
     *
     * @param changeFurnaceEntity@return
     */
    @Override
    public JSONObject changeFurnace(ChangeFurnaceEntity changeFurnaceEntity) {
        LogUtil.error("=======================换炉开始==========================");
        JSONObject resJson = new JSONObject();
        resJson.put("info", "换炉成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        IStandardLcp kcmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.KCMXMETAID.getMetaId());
        IStandardLcp hjglLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HJGLMETAID.getMetaId());
        IStandardLcp hlmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HLMXJLMETAID.getMetaId());
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, changeFurnaceEntity.getMomWarehouseId(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition1 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, changeFurnaceEntity.getKqId(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(condition);
        entityFilter.addFilterCondition(condition1);
        List<IEntityData> query1 = hjglLcp.query(entityFilter);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (query1.isEmpty()) {
                throw new Exception("此仓库库区下没有烘机");
            }
            String momDryingMachineStatus = query1.get(0).getValue("MomDryingMachineStatus").toString();
            if (momDryingMachineStatus.equals("1")) {
                throw new Exception("正在烘焙中，暂不支持换炉操作，请稍后再试！");
            }
            String sql = pdIsLevelFloorSql(changeFurnaceEntity);
            List<ChangeFurnaceEntity> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ChangeFurnaceEntity>() {
            });
            if (result != null && !result.isEmpty()) {
                List<ChangeFurnaceEntity> collect = result.stream().filter(e -> e.getMomBakingCount() != null && !e.getMomBakingCount().equals(changeFurnaceEntity.getMomBakingCount())).collect(Collectors.toList());
                if (!collect.isEmpty()) {
                    throw new Exception("相同检验编号的烘焙次数不同不允许换在同一层！");
                }
            }
            List<IEntityData> dataList = queryCKMXDataList(kcmxLcp, changeFurnaceEntity);
            IEntityData oldData = kcmxLcp.retrieve(changeFurnaceEntity.getID()).getData();
            ModifyChangeDetail oldChange = new ModifyChangeDetail(changeFurnaceEntity.getID());
            BigDecimal inventory = new BigDecimal(oldData.getValue("MomPhysicallnventory") == null ? "0" : oldData.getValue("MomPhysicallnventory").toString()).subtract(new BigDecimal(changeFurnaceEntity.getMomNumber()));
            oldChange.getPropertyChanges().put("MomPhysicallnventory", inventory);
            kcmxLcp.modify(oldChange);
            IEntityData hlmxData = hlmxLcp.retrieveDefault();
            ModifyChangeDetail hlmxChange = new ModifyChangeDetail(hlmxData.getID());
            hlmxChange.getPropertyChanges().put("MomOldInventoryId", changeFurnaceEntity.getID());
            hlmxChange.getPropertyChanges().put("MomChangeFurnaceNumber", changeFurnaceEntity.getMomNumber());
            hlmxChange.getPropertyChanges().put("MomWarehouseAreaId", changeFurnaceEntity.getKqId());
            hlmxChange.getPropertyChanges().put("MomStorageLocationId", changeFurnaceEntity.getHwId());
            hlmxChange.getPropertyChanges().put("MomType", "0");
            //新增库存明细
            if (dataList.isEmpty()) {
                IEntityData newData = kcmxLcp.retrieveDefault();
                IEntityData kcmxNewData = kcmxLcp.clone(oldData.getID(), newData.getID(), null);
                ModifyChangeDetail newDataChange = new ModifyChangeDetail(kcmxNewData.getID());
                AssociationInfo kqAssociationInfo = new AssociationInfo();
                kqAssociationInfo.setValue("MomReservoirAreaId", changeFurnaceEntity.getKqId());
                newDataChange.getPropertyChanges().put("MomReservoirAreaId", kqAssociationInfo);
                AssociationInfo hwAssociationInfo = new AssociationInfo();
                hwAssociationInfo.setValue("MomGoodsAllocationId", changeFurnaceEntity.getHwId());
                newDataChange.getPropertyChanges().put("MomGoodsAllocationId", hwAssociationInfo);
                newDataChange.getPropertyChanges().put("MomPhysicallnventory", new BigDecimal(changeFurnaceEntity.getMomNumber()));
                kcmxLcp.modify(newDataChange);
                hlmxChange.getPropertyChanges().put("MomNowInventoryId", kcmxNewData.getID());
            } else {
                IEntityData data = dataList.get(0);
                hlmxChange.getPropertyChanges().put("MomNowInventoryId", data.getID());
                ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                detail.getPropertyChanges().put("MomPhysicallnventory", new BigDecimal(data.getValue("MomPhysicallnventory") == null ? "0" : data.getValue("MomPhysicallnventory").toString()).add(new BigDecimal(changeFurnaceEntity.getMomNumber())));
                kcmxLcp.modify(detail);
            }
            hlmxLcp.modify(hlmxChange);
            hlmxLcp.save();
            kcmxLcp.save();
            IEntityData oldHgData = hjglLcp.retrieve(changeFurnaceEntity.getHjId()).getData();
            //原来的烘机状态
            String oldMachineStatus = oldHgData.getValue("MomDryingMachineStatus").toString();
            ModifyChangeDetail nowHgChange = new ModifyChangeDetail(query1.get(0).getID());
            if (momDryingMachineStatus.equals("2") && oldMachineStatus.equals("0")) {
                throw new Exception("空闲不能转保温，请稍后再试！");
            }
            if (!momDryingMachineStatus.equals(oldMachineStatus)) {
                nowHgChange.getPropertyChanges().put("MomDryingMachineStatus", oldMachineStatus);
            }
            hjglLcp.modify(nowHgChange);
            List<IEntityData> query = queryKCDataList(kcmxLcp, changeFurnaceEntity);
            if (query.isEmpty()) {
                ModifyChangeDetail detail = new ModifyChangeDetail(changeFurnaceEntity.getHjId());
                detail.getPropertyChanges().put("MomDryingMachineStatus", "0");
                hjglLcp.modify(detail);
            }
            hjglLcp.save();
            LogUtil.error("=======================换炉结束==========================");
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String pdIsLevelFloorSql(ChangeFurnaceEntity changeFurnaceEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select ID,\n" +
                "       TO_CHAR(MOMBAKINGCOUNT) MOMBAKINGCOUNT\n" +
                "from DGMOMPTDGMOMGLLJJCKGLKCMX\n" +
                "where MOMDATASTATE = 0 AND MOMPHYSICALLNVENTORY > 0 \n" +
                "  and MOMMATERIALID = '" + changeFurnaceEntity.getMomMaterialId() + "'\n" +
                "  and MOMINSPECTIONCODE = '" + changeFurnaceEntity.getMomInspectionCode() + "'\n" +
                "  and MOMGOODSALLOCATIONID = '" + changeFurnaceEntity.getHwId() + "'\n" +
                "  and MOMWAREHOUSEID = '" + changeFurnaceEntity.getMomWarehouseId() + "'\n" +
                "  and MOMRESERVOIRAREAID = '" + changeFurnaceEntity.getKqId() + "' ");
        return sb.toString();
    }

    /**
     * 退炉
     *
     * @param changeFurnaceEntity@return
     */
    @Override
    public JSONObject decommissioning(ChangeFurnaceEntity changeFurnaceEntity) {
        LogUtil.error("=======================退炉开始==========================");
        JSONObject resJson = new JSONObject();
        resJson.put("info", "退炉成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp kcmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.KCMXMETAID.getMetaId());
        IStandardLcp hjglLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HJGLMETAID.getMetaId());
        IStandardLcp hlmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HLMXJLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<IEntityData> dataList = queryCKMXDataList(kcmxLcp, changeFurnaceEntity);
            IEntityData oldData = kcmxLcp.retrieve(changeFurnaceEntity.getID()).getData();
            ModifyChangeDetail oldChange = new ModifyChangeDetail(changeFurnaceEntity.getID());
            BigDecimal inventory = new BigDecimal(oldData.getValue("MomPhysicallnventory") == null ? "0" : oldData.getValue("MomPhysicallnventory").toString()).subtract(new BigDecimal(changeFurnaceEntity.getMomNumber()));
            oldChange.getPropertyChanges().put("MomPhysicallnventory", inventory);
            kcmxLcp.modify(oldChange);
            IEntityData hlmxData = hlmxLcp.retrieveDefault();
            ModifyChangeDetail hlmxChange = new ModifyChangeDetail(hlmxData.getID());
            hlmxChange.getPropertyChanges().put("MomOldInventoryId", changeFurnaceEntity.getID());
            hlmxChange.getPropertyChanges().put("MomChangeFurnaceNumber", changeFurnaceEntity.getMomNumber());
            hlmxChange.getPropertyChanges().put("MomWarehouseAreaId", changeFurnaceEntity.getKqId());
            hlmxChange.getPropertyChanges().put("MomStorageLocationId", changeFurnaceEntity.getHwId());
            hlmxChange.getPropertyChanges().put("MomType", "1");
            //新增库存明细
            if (dataList.isEmpty()) {
                IEntityData newData = kcmxLcp.retrieveDefault();
                IEntityData kcmxNewData = kcmxLcp.clone(oldData.getID(), newData.getID(), null);
                ModifyChangeDetail newDataChange = new ModifyChangeDetail(kcmxNewData.getID());
                AssociationInfo kqAssociationInfo = new AssociationInfo();
                kqAssociationInfo.setValue("MomReservoirAreaId", changeFurnaceEntity.getKqId());
                newDataChange.getPropertyChanges().put("MomReservoirAreaId", kqAssociationInfo);
                AssociationInfo hwAssociationInfo = new AssociationInfo();
                hwAssociationInfo.setValue("MomGoodsAllocationId", changeFurnaceEntity.getHwId());
                newDataChange.getPropertyChanges().put("MomGoodsAllocationId", hwAssociationInfo);
                newDataChange.getPropertyChanges().put("MomPhysicallnventory", new BigDecimal(changeFurnaceEntity.getMomNumber()));
                newDataChange.getPropertyChanges().put("MomIsGrant", "0");
                kcmxLcp.modify(newDataChange);
                hlmxChange.getPropertyChanges().put("MomNowInventoryId", kcmxNewData.getID());
            } else {
                IEntityData data = dataList.get(0);
                hlmxChange.getPropertyChanges().put("MomNowInventoryId", data.getID());
                ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                detail.getPropertyChanges().put("MomPhysicallnventory", new BigDecimal(data.getValue("MomPhysicallnventory") == null ? "0" : data.getValue("MomPhysicallnventory").toString()).add(new BigDecimal(changeFurnaceEntity.getMomNumber())));
                kcmxLcp.modify(detail);
            }
            hlmxLcp.modify(hlmxChange);
            hlmxLcp.save();
            kcmxLcp.save();
            List<IEntityData> query = queryKCDataList(kcmxLcp, changeFurnaceEntity);
            if (query.isEmpty()) {
                ModifyChangeDetail detail = new ModifyChangeDetail(changeFurnaceEntity.getHjId());
                detail.getPropertyChanges().put("MomDryingMachineStatus", "0");
                hjglLcp.modify(detail);
            }
            hjglLcp.save();
            LogUtil.error("=======================退炉结束==========================");
            tran.commit();
            resJson.put("data", "");
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 获取移库列表数据
     *
     * @param relocationEntity@return
     */
    @Override
    public JSONObject getRelocationMainList(RelocationEntity relocationEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String getRelocationMainListSql = getRelocationMainListSql(relocationEntity);
            String getRelocationMainListCountSql = getRelocationMainListCountSql(relocationEntity);
            List<RelocationVo> relocationVoList = getBqlExecuter().executeSelectStatement(getRelocationMainListSql, new BaseConvertToList<RelocationVo>() {
            });
            Object o = getBqlExecuter().executeScalar(getRelocationMainListCountSql);
            resJson.put("data", relocationVoList);
            resJson.put("count", Integer.valueOf(o == null ? "0" : o.toString()));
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
     * 移库
     *
     * @param migrationVo@return
     */
    @Override
    public JSONObject relocation(MigrationVo migrationVo) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "移库成功!");
        resJson.put("status", 200);
        resJson.put("data", "");
        if (migrationVo == null) {
            resJson.put("info", "请选择需要移库的数据!");
            resJson.put("status", 500);
            return resJson;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp kcmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.KCMXMETAID.getMetaId());
        IStandardLcp hlmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HLMXJLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            EntityFilter filter = new EntityFilter();
            FilterCondition filterCondition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, migrationVo.getCkId(), 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition filterCondition1 = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, migrationVo.getWlId(), 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition filterCondition2 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, migrationVo.getKqId(), 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition filterCondition3 = new FilterCondition(0, "MomInspectionCode", ExpressCompareType.Equal, migrationVo.getMomInspectionCode(), 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition filterCondition4 = new FilterCondition(0, "MomBakingCount", ExpressCompareType.Equal, migrationVo.getMomBakingCount(), 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition filterCondition5 = new FilterCondition(0, "MomGoodsAllocationId", ExpressCompareType.Equal, migrationVo.getHwId(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(filterCondition);
            filter.addFilterCondition(filterCondition1);
            filter.addFilterCondition(filterCondition2);
            filter.addFilterCondition(filterCondition3);
            filter.addFilterCondition(filterCondition4);
            filter.addFilterCondition(filterCondition5);
            List<IEntityData> kcmxList = kcmxLcp.query(filter);
            IEntityData oldData = kcmxLcp.retrieve(migrationVo.getId()).getData();
            ModifyChangeDetail oldChange = new ModifyChangeDetail(migrationVo.getId());
            BigDecimal inventory = new BigDecimal(oldData.getValue("MomPhysicallnventory") == null ? "0" : oldData.getValue("MomPhysicallnventory").toString()).subtract(new BigDecimal(migrationVo.getNumber()));
            oldChange.getPropertyChanges().put("MomPhysicallnventory", inventory);
            kcmxLcp.modify(oldChange);
            IEntityData hlmxData = hlmxLcp.retrieveDefault();
            ModifyChangeDetail hlmxChange = new ModifyChangeDetail(hlmxData.getID());
            hlmxChange.getPropertyChanges().put("MomOldInventoryId", migrationVo.getId());
            hlmxChange.getPropertyChanges().put("MomChangeFurnaceNumber", migrationVo.getNumber());
            hlmxChange.getPropertyChanges().put("MomWarehouseAreaId", migrationVo.getKqId());
            hlmxChange.getPropertyChanges().put("MomStorageLocationId", migrationVo.getHwId());
            //类型-移库
            hlmxChange.getPropertyChanges().put("MomType", "2");
            //新增库存明细
            if (CollectionUtils.isEmpty(kcmxList)) {
                IEntityData newData = kcmxLcp.retrieveDefault();
                IEntityData kcmxNewData = kcmxLcp.clone(oldData.getID(), newData.getID(), null);
                ModifyChangeDetail newDataChange = new ModifyChangeDetail(kcmxNewData.getID());
                AssociationInfo kqAssociationInfo = new AssociationInfo();
                kqAssociationInfo.setValue("MomReservoirAreaId", migrationVo.getKqId());
                newDataChange.getPropertyChanges().put("MomReservoirAreaId", kqAssociationInfo);
                AssociationInfo hwAssociationInfo = new AssociationInfo();
                hwAssociationInfo.setValue("MomGoodsAllocationId", migrationVo.getHwId());
                newDataChange.getPropertyChanges().put("MomGoodsAllocationId", hwAssociationInfo);
                newDataChange.getPropertyChanges().put("MomPhysicallnventory", new BigDecimal(migrationVo.getNumber()));
                kcmxLcp.modify(newDataChange);
                hlmxChange.getPropertyChanges().put("MomNowInventoryId", kcmxNewData.getID());
            } else {
                IEntityData data = kcmxList.get(0);
                hlmxChange.getPropertyChanges().put("MomNowInventoryId", data.getID());
                ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                BigDecimal sum = new BigDecimal(data.getValue("MomPhysicallnventory") == null ? "0" : data.getValue("MomPhysicallnventory").toString()).add(new BigDecimal(migrationVo.getNumber()));
                detail.getPropertyChanges().put("MomPhysicallnventory", sum);
                kcmxLcp.modify(detail);
            }
            hlmxLcp.modify(hlmxChange);
            hlmxLcp.save();
            kcmxLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("info", "移库失败！" + e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String getRelocationMainListCountSql(RelocationEntity relocationEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT COUNT(1) COUNT " +
                "   FROM DGMOMPTDGMOMGLLJJCKGLKCMX m " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX k ON m.MOMRESERVOIRAREAID = k.ID " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON w.ID = m.MOMMATERIALID " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON m.MOMWAREHOUSEID = c.ID " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON m.MOMGOODSALLOCATIONID = h.ID " +
                "   WHERE 1 = 1 " +
                "        AND k.MOMRESERVOIRAREATYPE = 0 " +
                "        AND MOMPHYSICALLNVENTORY > 0 ");
        if (relocationEntity.getCkName() != null && !"".equals(relocationEntity.getCkName())) {
            sb.append("  AND c.MOMWAREHOUSENAME LIKE '%" + relocationEntity.getCkName() + "%' ");
        }
        if (relocationEntity.getKqName() != null && !"".equals(relocationEntity.getKqName())) {
            sb.append("  AND k.MOMRESERVOIRAREANAME LIKE '%" + relocationEntity.getKqName() + "%' ");
        }
        if (relocationEntity.getHwName() != null && !"".equals(relocationEntity.getHwName())) {
            sb.append("  AND h.MOMGOODSALLOCATION LIKE '%" + relocationEntity.getHwName() + "%' ");
        }
        if (relocationEntity.getMark() != null && !"".equals(relocationEntity.getMark())) {
            sb.append("  AND (w.MOMMARK LIKE '%" + relocationEntity.getMark() + "%' OR m.MOMINSPECTIONCODE LIKE '%" + relocationEntity.getInspectionCode() + "%') ");
        }
//        sb.append("  AND m.MOMDATASTATE = 0 " +
//                "  AND k.MOMDATASTATE = 0 " +
//                "  AND w.MOMDATASTATE = 0 " +
//                "  AND c.MOMDATASTATE = 0 " +
//                "  AND h.MOMDATASTATE = 0 ");
        return sb.toString();
    }

    private String getRelocationMainListSql(RelocationEntity relocationEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT a.ID, " +
                "       a.WLID, " +
                "       a.MOMMATERIALNAME, " +
                "       a.MOMMARK, " +
                "       a.MOMSPECIFICATIONS, " +
                "       a.MOMUNIT, " +
                "       a.MOMJOBNUMBER, " +
                "       a.MOMPARTDRAWNO, " +
                "       a.MOMINSPECTIONCODE, " +
                "       a.MOMBAKINGCOUNT, " +
                "       a.MOMPHYSICALLNVENTORY, " +
                "       a.CKID, " +
                "       a.MOMWAREHOUSENAME, " +
                "       a.HWID, " +
                "       a.MOMGOODSALLOCATION, " +
                "       a.KQID, " +
                "       a.MOMRESERVOIRAREANAME " +
                " FROM (" +
                " SELECT m.ID, " +
                "        w.ID   WLID, " +
                "        w.MOMMATERIALNAME, " +
                "        w.MOMMARK, " +
                "        w.MOMSPECIFICATIONS, " +
                "        w.MOMUNIT, " +
                "        w.MOMJOBNUMBER, " +
                "        w.MOMPARTDRAWNO, " +
                "        m.MOMINSPECTIONCODE, " +
                "        m.MOMBAKINGCOUNT, " +
                "        m.MOMPHYSICALLNVENTORY, " +
                "        c.ID   CKID, " +
                "        c.MOMWAREHOUSENAME, " +
                "        h.ID   HWID, " +
                "        h.MOMGOODSALLOCATION, " +
                "        k.ID   KQID, " +
                "        k.MOMRESERVOIRAREANAME, " +
                "        ROWNUM rn " +
                "   FROM DGMOMPTDGMOMGLLJJCKGLKCMX m " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX k ON m.MOMRESERVOIRAREAID = k.ID " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON w.ID = m.MOMMATERIALID " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON m.MOMWAREHOUSEID = c.ID " +
                "        LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON m.MOMGOODSALLOCATIONID = h.ID " +
                "   WHERE 1 = 1 " +
                "        AND k.MOMRESERVOIRAREATYPE = 0 " +
                "        AND MOMPHYSICALLNVENTORY > 0 ");
        if (relocationEntity.getCkName() != null && !"".equals(relocationEntity.getCkName())) {
            sb.append("  AND c.MOMWAREHOUSENAME LIKE '%" + relocationEntity.getCkName() + "%' ");
        }
        if (relocationEntity.getKqName() != null && !"".equals(relocationEntity.getKqName())) {
            sb.append("  AND k.MOMRESERVOIRAREANAME LIKE '%" + relocationEntity.getKqName() + "%' ");
        }
        if (relocationEntity.getHwName() != null && !"".equals(relocationEntity.getHwName())) {
            sb.append("  AND h.MOMGOODSALLOCATION LIKE '%" + relocationEntity.getHwName() + "%' ");
        }
        if (relocationEntity.getMark() != null && !"".equals(relocationEntity.getMark())) {
            sb.append("  AND (w.MOMMARK LIKE '%" + relocationEntity.getMark() + "%' OR m.MOMINSPECTIONCODE LIKE '%" + relocationEntity.getInspectionCode() + "%') ");
        }
        sb.append("  AND m.MOMDATASTATE = 0 " +
//                "  AND k.MOMDATASTATE = 0 " +
//                "  AND w.MOMDATASTATE = 0 " +
//                "  AND c.MOMDATASTATE = 0 " +
//                "  AND h.MOMDATASTATE = 0 " +
                "  AND ROWNUM <= " + relocationEntity.getCurrentPage() + " * " + relocationEntity.getPageSize() + " " +
                "     ) a " +
                " WHERE a.rn > (" + relocationEntity.getCurrentPage() + " - 1) * " + relocationEntity.getPageSize() + " ");
        return sb.toString();
    }

    private List<IEntityData> queryKCDataList(IStandardLcp kcmxLcp, ChangeFurnaceEntity changeFurnaceEntity) {
        EntityFilter filter1 = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, changeFurnaceEntity.getMomWarehouseId(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition1 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, changeFurnaceEntity.getOldKQId(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition2 = new FilterCondition(0, "MomPhysicallnventory", ExpressCompareType.Greater, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filter1.addFilterCondition(condition);
        filter1.addFilterCondition(condition1);
        filter1.addFilterCondition(condition2);
        List<IEntityData> query = kcmxLcp.query(filter1);
        return query;
    }

    private List<IEntityData> queryCKMXDataList(IStandardLcp kcmxLcp, ChangeFurnaceEntity changeFurnaceEntity) {
        EntityFilter filter = new EntityFilter();
        //过滤条件
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition filterCondition = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, changeFurnaceEntity.getMomMaterialId() == null ? "" : changeFurnaceEntity.getMomMaterialId(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition1 = new FilterCondition(0, "MomInspectionCode", ExpressCompareType.Equal, changeFurnaceEntity.getMomInspectionCode() == null ? "" : changeFurnaceEntity.getMomInspectionCode(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition2 = new FilterCondition(0, "MomPeriodValidity", ExpressCompareType.Equal, changeFurnaceEntity.getMomPeriodValidity() == null ? "" : changeFurnaceEntity.getMomPeriodValidity(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition3 = new FilterCondition(0, "MomBakingCount", ExpressCompareType.Equal, changeFurnaceEntity.getMomBakingCount() == null ? "" : changeFurnaceEntity.getMomBakingCount(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition4 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, changeFurnaceEntity.getKqId() == null ? "" : changeFurnaceEntity.getKqId(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition5 = new FilterCondition(0, "MomGoodsAllocationId", ExpressCompareType.Equal, changeFurnaceEntity.getHwId() == null ? "" : changeFurnaceEntity.getHwId(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition6 = new FilterCondition(0, "MomJobNumber", ExpressCompareType.Equal, changeFurnaceEntity.getMomJobNumber() == null ? "" : changeFurnaceEntity.getMomJobNumber(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition7 = new FilterCondition(0, "MomPartNo", ExpressCompareType.Equal, changeFurnaceEntity.getMomPartNo() == null ? "" : changeFurnaceEntity.getMomPartNo(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition8 = new FilterCondition(0, "MomIsGrant", ExpressCompareType.Equal, changeFurnaceEntity.getMomIsGrant() == null ? "" : changeFurnaceEntity.getMomIsGrant(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition9 = new FilterCondition(0, "MomIsSpecialUse", ExpressCompareType.Equal, changeFurnaceEntity.getMomIsSpecialUse() == null ? "" : changeFurnaceEntity.getMomIsSpecialUse(), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition10 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, changeFurnaceEntity.getMomWarehouseId() == null ? "" : changeFurnaceEntity.getMomWarehouseId(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);
        list.add(filterCondition1);
        list.add(filterCondition2);
        list.add(filterCondition3);
        list.add(filterCondition4);
        list.add(filterCondition5);
        list.add(filterCondition6);
        list.add(filterCondition7);
        list.add(filterCondition8);
        list.add(filterCondition9);
        list.add(filterCondition10);
        filter.addFilterConditions(list);
        List<IEntityData> dataList = kcmxLcp.query(filter);
        return dataList;
    }
}



