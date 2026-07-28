package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.service.PartsWarehousingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.vo.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import jdk.nashorn.internal.scripts.JS;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * @Author sym
 * @Date 2023:10:09 09:22:03
 **/
@Service
public class PartsWarehousingServiceImpl implements PartsWarehousingService {
    JDBCUtils jdbcutils = new JDBCUtils();

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    /**
     * 新增入库信息
     * @param partsWareHousing@return
     */
    @Override
    public JSONObject insertOrUpdateWareHousing(PartsWareHousing partsWareHousing) {
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "新增入库成功");
        JS.put("status", 200);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //零件出入库的beId
        IStandardLcp warehousingLcp = iLcpFactory.createLcpByBEId("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8");
        //新增
        if (partsWareHousing.getID() == null || "".equals(partsWareHousing.getID())) {
            //============================================存草稿========================================================
            if (partsWareHousing.getMomDocumentState().equals("1")) {
                //主表
                IEntityData mainData = warehousingLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                //单据编号
                mainChange.getPropertyChanges().put("MomCode", "LJRK" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + String.valueOf(new Random().nextInt(9999) + 1000));
                //厂商
                mainChange.getPropertyChanges().put("MomManufacturers", partsWareHousing.getMomManufacturers());
                //入库仓库
                AssociationInfo WarehouseAssociationInfo = new AssociationInfo();
                WarehouseAssociationInfo.setValue("MomWarehouseId", partsWareHousing.getMomWarehouseId());
                mainChange.getPropertyChanges().put("MomWarehouseId", WarehouseAssociationInfo);
                //单据类型
                mainChange.getPropertyChanges().put("MomDocumentType", "0");
                //单据时间
                mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                //经手人
                String userId = CAFContext.current.getCurrentSession().getUserId();
                AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                EmployeeAssociationInfo.setValue("MomHandledBy", userId);
                mainChange.getPropertyChanges().put("MomHandledBy", EmployeeAssociationInfo);
                //生产计划id
                AssociationInfo ProductionPlanAssociationInfo = new AssociationInfo();
                ProductionPlanAssociationInfo.setValue("MomProductionPlan", partsWareHousing.getMomProductionPlan());
                mainChange.getPropertyChanges().put("MomProductionPlan", ProductionPlanAssociationInfo);
                //备注
                mainChange.getPropertyChanges().put("MomNotes", partsWareHousing.getMomNotes());
                //单据状态  草稿
                mainChange.getPropertyChanges().put("MomDocumentState", "1");
                //库存总数
                mainChange.getPropertyChanges().put("MomTotalNumber", 0);
                for (PartsWareHousingMX partsWareHousingMX : partsWareHousing.getMxList()) {
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("DGMOMLJCRKMXSYM");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(mainData.getID());
                    IEntityData childData = warehousingLcp.retrieveDefaultChild(childCode, mainId);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    //零件清单id
                    AssociationInfo PartListAssociationInfo = new AssociationInfo();
                    PartListAssociationInfo.setValue("MomPartList", partsWareHousingMX.getMomPartList());
                    childChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                    //入库货位
                    AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                    GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", partsWareHousingMX.getMomGoodsAllocation());
                    childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                    //入库库区
                    AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                    ReservoirAreaAssociationInfo.setValue("MomReservoirArea", partsWareHousingMX.getMomReservoirArea());
                    childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                    childChange.getPropertyChanges().put("MomNumber", partsWareHousingMX.getMomNumber());
                    childChange.getPropertyChanges().put("MomBoxNo", partsWareHousingMX.getMomBoxNo());
                    childChange.getPropertyChanges().put("MomNotes", partsWareHousingMX.getMomNotes());
                    childChange.getPropertyChanges().put("MomRedRush", "0");
                    childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                    mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                }
                warehousingLcp.modify(mainChange);
                warehousingLcp.save();
                JS.put("info", "保存草稿成功！");
            }
            //============================================直接保存========================================================
            else {
                //主表
                IEntityData mainData = warehousingLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                //单据编号
                mainChange.getPropertyChanges().put("MomCode", "LJRK" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + String.valueOf(new Random().nextInt(9999) + 1000));
                //厂商
                mainChange.getPropertyChanges().put("MomManufacturers", partsWareHousing.getMomManufacturers());
                //入库仓库
                AssociationInfo WarehouseAssociationInfo = new AssociationInfo();
                WarehouseAssociationInfo.setValue("MomWarehouseId", partsWareHousing.getMomWarehouseId());
                mainChange.getPropertyChanges().put("MomWarehouseId", WarehouseAssociationInfo);
                //单据类型
                mainChange.getPropertyChanges().put("MomDocumentType", "0");
                //单据时间
                mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                //经手人
                String userId = CAFContext.current.getCurrentSession().getUserId();
                AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                EmployeeAssociationInfo.setValue("MomHandledBy", userId);
                mainChange.getPropertyChanges().put("MomHandledBy", EmployeeAssociationInfo);
                //生产计划id
                AssociationInfo ProductionPlanAssociationInfo = new AssociationInfo();
                ProductionPlanAssociationInfo.setValue("MomProductionPlan", partsWareHousing.getMomProductionPlan());
                mainChange.getPropertyChanges().put("MomProductionPlan", ProductionPlanAssociationInfo);
                //备注
                mainChange.getPropertyChanges().put("MomNotes", partsWareHousing.getMomNotes());
                //单据状态  已完成
                mainChange.getPropertyChanges().put("MomDocumentState", "0");
                //库存总数
                int sum = partsWareHousing.getMxList().stream().mapToInt(PartsWareHousingMX::getMomNumber).sum();
                mainChange.getPropertyChanges().put("MomTotalNumber", sum);
                for (PartsWareHousingMX partsWareHousingMX : partsWareHousing.getMxList()) {
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("DGMOMLJCRKMXSYM");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(mainData.getID());
                    IEntityData childData = warehousingLcp.retrieveDefaultChild(childCode, mainId);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    //零件清单id
                    AssociationInfo PartListAssociationInfo = new AssociationInfo();
                    PartListAssociationInfo.setValue("MomPartList", partsWareHousingMX.getMomPartList());
                    childChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                    //入库货位
                    AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                    GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", partsWareHousingMX.getMomGoodsAllocation());
                    childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                    //入库库区
                    AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                    ReservoirAreaAssociationInfo.setValue("MomReservoirArea", partsWareHousingMX.getMomReservoirArea());
                    childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                    childChange.getPropertyChanges().put("MomNumber", partsWareHousingMX.getMomNumber());
                    childChange.getPropertyChanges().put("MomBoxNo", partsWareHousingMX.getMomBoxNo());
                    childChange.getPropertyChanges().put("MomNotes", partsWareHousingMX.getMomNotes());
                    childChange.getPropertyChanges().put("MomRedRush", "0");
                    childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                    mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                }
                warehousingLcp.modify(mainChange);
                warehousingLcp.save();
                JS.put("info", "新增成功！");
            }
        }
        //编辑    只有单据状态为草稿才能进行编辑
        else {
            if (partsWareHousing.getMomDocumentType().equals("1")) {
                IEntityData mainData = warehousingLcp.retrieve(partsWareHousing.getID()).getData();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                //厂商
                mainChange.getPropertyChanges().put("MomManufacturers", partsWareHousing.getMomManufacturers());
                //入库仓库
                AssociationInfo WarehouseAssociationInfo = new AssociationInfo();
                WarehouseAssociationInfo.setValue("MomWarehouseId", partsWareHousing.getMomWarehouseId());
                mainChange.getPropertyChanges().put("MomWarehouseId", WarehouseAssociationInfo);
                //单据类型
                mainChange.getPropertyChanges().put("MomDocumentType", "0");
                //经手人
                String userId = CAFContext.current.getCurrentSession().getUserId();
                AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                EmployeeAssociationInfo.setValue("MomHandledBy", userId);
                mainChange.getPropertyChanges().put("MomHandledBy", EmployeeAssociationInfo);
                //生产计划id
                AssociationInfo ProductionPlanAssociationInfo = new AssociationInfo();
                ProductionPlanAssociationInfo.setValue("MomProductionPlan", partsWareHousing.getMomProductionPlan());
                mainChange.getPropertyChanges().put("MomProductionPlan", ProductionPlanAssociationInfo);
                //备注
                mainChange.getPropertyChanges().put("MomNotes", partsWareHousing.getMomNotes());
                //单据状态  草稿
                mainChange.getPropertyChanges().put("MomDocumentState", "1");
                //库存总数
                mainChange.getPropertyChanges().put("MomTotalNumber", 0);
                for (PartsWareHousingMX partsWareHousingMX : partsWareHousing.getMxList()) {
                    //需要新增的
                    if (partsWareHousingMX.getID() == null || "".equals(partsWareHousingMX.getID())) {
                        ArrayList<String> childCode = new ArrayList<>();
                        childCode.add("DGMOMLJCRKMXSYM");
                        ArrayList<String> mainId = new ArrayList<>();
                        mainId.add(mainData.getID());
                        IEntityData childData = warehousingLcp.retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                        //零件清单id
                        AssociationInfo PartListAssociationInfo = new AssociationInfo();
                        PartListAssociationInfo.setValue("MomPartList", partsWareHousingMX.getMomPartList());
                        childChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                        //入库货位
                        AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                        GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", partsWareHousingMX.getMomGoodsAllocation());
                        childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                        //入库库区
                        AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                        ReservoirAreaAssociationInfo.setValue("MomReservoirArea", partsWareHousingMX.getMomReservoirArea());
                        childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                        childChange.getPropertyChanges().put("MomNumber", partsWareHousingMX.getMomNumber());
                        childChange.getPropertyChanges().put("MomBoxNo", partsWareHousingMX.getMomBoxNo());
                        childChange.getPropertyChanges().put("MomNotes", partsWareHousingMX.getMomNotes());
                        childChange.getPropertyChanges().put("MomRedRush", "0");
                        childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                        mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                    }
                    //需要编辑的
                    if (partsWareHousingMX.getID() != null && !"".equals(partsWareHousing.getID())) {
                        ModifyChangeDetail childChange = new ModifyChangeDetail(partsWareHousingMX.getID());
                        //零件清单id
                        AssociationInfo PartListAssociationInfo = new AssociationInfo();
                        PartListAssociationInfo.setValue("MomPartList", partsWareHousingMX.getMomPartList());
                        childChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                        //入库货位
                        AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                        GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", partsWareHousingMX.getMomGoodsAllocation());
                        childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                        //入库库区
                        AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                        ReservoirAreaAssociationInfo.setValue("MomReservoirArea", partsWareHousingMX.getMomReservoirArea());
                        childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                        childChange.getPropertyChanges().put("MomNumber", partsWareHousingMX.getMomNumber());
                        childChange.getPropertyChanges().put("MomBoxNo", partsWareHousingMX.getMomBoxNo());
                        childChange.getPropertyChanges().put("MomNotes", partsWareHousingMX.getMomNotes());
                        childChange.getPropertyChanges().put("MomRedRush", "0");
                        childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                        mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                    }
                    EntityFilter entityFilter = new EntityFilter();
                    FilterCondition condition1 = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, partsWareHousing.getID(), 0, ExpressRelationType.And, ExpressValueType.Value);
                    entityFilter.addFilterCondition(condition1);
                    List<IEntityData> dgmomljcrkmxsym = warehousingLcp.query("DGMOMLJCRKMXSYM", entityFilter);
                    //原有的明细id
                    List<String> oldMXIds = new ArrayList<>();
                    if (dgmomljcrkmxsym != null && dgmomljcrkmxsym.size() > 0){
                        for (IEntityData dgmomljcrkmxsym1 : dgmomljcrkmxsym) {
                            oldMXIds.add(dgmomljcrkmxsym1.getID());
                        }
                    }
                    List<String> nowMXIds = new ArrayList<>();
                    for (PartsWareHousingMX mx : partsWareHousing.getMxList()) {
                        if (mx.getID()!=null){
                            nowMXIds.add(mx.getID());
                        }
                    }
                    //需要删除的
                    List<String> res = new ArrayList<>();
                    for (String oldMXId : oldMXIds){
                        if (!nowMXIds.contains(oldMXId)){
                            res.add(oldMXId);
                        }
                    }
                    if (res.size()>0){
                        for (String id : res) {
                        ModifyChangeDetail childChange = new ModifyChangeDetail(id);
                        childChange.getPropertyChanges().put("MomDataState","1");
                        mainChange.addChildChangeSet("DGMOMLJCRKMXSYM",childChange);
                        }
                    }

                }
                warehousingLcp.modify(mainChange);
                warehousingLcp.save();
                JS.put("info", "保存数据成功！");
            }
        }
        return JS;
    }

    /**
     * 入库仓库
     *
     * @return
     */
    @Override
    public JSONObject getWareHouses(WareHouseInfo wareHouseInfo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取仓库信息成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = "SELECT ID,MOMWAREHOUSENAME FROM DGMOMPTDGMOMGLLJJCKGLCKXX WHERE MOMDATASTATE = 0 ";
            if (wareHouseInfo.getMOMWAREHOUSENAME() != null && !"".equals(wareHouseInfo.getMOMWAREHOUSENAME())) {
                mainSql = mainSql + " AND MOMWAREHOUSENAME like '%" + wareHouseInfo.getMOMWAREHOUSENAME() + "%'";
            }
            List<WareHouseInfo> result = jdbcutils.getForList(conn, WareHouseInfo.class, mainSql);
            JS.put("data", result);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取人员信息
     *
     * @return
     */
    @Override
    public JSONObject getPeopleInfo(PeopleInfo peopleInfo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取人员信息成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = " SELECT ID,NAME_CHS NAME FROM GSPUSER WHERE 1=1";
            if (peopleInfo.getNAME() != null && !"".equals(peopleInfo.getNAME())) {
                mainSql = mainSql + " WHERE NAME_CHS like '%" + peopleInfo.getNAME() + "%'";
            }
            List<PeopleInfo> result = jdbcutils.getForList(conn, PeopleInfo.class, mainSql);
            JS.put("data", result);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取工号部件图号部件名称
     * @param productionManagementInfo@return
     */
    @Override
    public JSONObject getProductionManagementInfo(ProductionManagementInfo productionManagementInfo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取获取工号部件图号部件名称信息成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = " SELECT ID,MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER,MOMPARTSDRAWINGNAME FROM DGMOMPTDGMOMGLCLFSCGL WHERE HASDELETED = 0 ";
            if (productionManagementInfo.getMOMJOBNUMBER() != null && !"".equals(productionManagementInfo.getMOMJOBNUMBER())) {
                mainSql = mainSql + " AND MOMJOBNUMBER like '%" + productionManagementInfo.getMOMJOBNUMBER() + "%'";
            }
            List<ProductionManagementInfo> result = jdbcutils.getForList(conn, ProductionManagementInfo.class, mainSql);
            JS.put("data", result);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取货位信息
     * @param goodsAllocationInfo@return
     */
    @Override
    public JSONObject getGoodsAllocationInfo(GoodsAllocationInfo goodsAllocationInfo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取货位信息!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = " SELECT ID,MOMGOODSALLOCATION FROM DGMOMPTDGMOMGLLJJCKGLHWXX WHERE MOMDATASTATE = 0 ";
            if (goodsAllocationInfo.getMOMGOODSALLOCATION() != null && !"".equals(goodsAllocationInfo.getMOMGOODSALLOCATION())) {
                mainSql = mainSql + " AND MOMGOODSALLOCATION like '%" + goodsAllocationInfo.getMOMGOODSALLOCATION() + "%'";
            }
            List<GoodsAllocationInfo> result = jdbcutils.getForList(conn, GoodsAllocationInfo.class, mainSql);
            JS.put("data", result);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取零件信息
     * @param @return
     */
    @Override
    public JSONObject getPartInformation(PartInfo partInfo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取货位信息!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = " SELECT ID,COMPCODE,COMPNAME,DRAWING,MRL,PLMGUIGE,SINGLEWEIGHT,ROUTELINE FROM DGMOMPTDGFGMCOMPONENT WHERE 1=1 ";
            if (partInfo.getCOMPCODE() != null && !"".equals(partInfo.getCOMPCODE())) {
                mainSql = mainSql + " AND COMPCODE like '%" + partInfo.getCOMPCODE() + "%'";
            }

            List<GoodsAllocationInfo> result = jdbcutils.getForList(conn, GoodsAllocationInfo.class, mainSql);
            JS.put("data", result);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取默认登录人
     *
     * @return
     */
    @Override
    public JSONObject getDefaultLoginPeople() {
        String id = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        PeopleInfo peopleInfo = new PeopleInfo();
        peopleInfo.setID(id);
        peopleInfo.setNAME(userName);
        JSONObject res = new JSONObject();
        res.put("info","获取当前登录用户成功！");
        res.put("status",200);
        res.put("data",peopleInfo);
        return res;
    }

    /**
     * 复制数据
     * @param partsWareHousing@return
     */
    @Override
    public JSONObject copyData(PartsWareHousing partsWareHousing) {
        JSONObject res = new JSONObject();
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        res.put("info", "复制数据成功");
        res.put("status", 200);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //零件出入库的beId
        IStandardLcp warehousingLcp = iLcpFactory.createLcpByBEId("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8");
        IEntityData oldMainData = warehousingLcp.retrieve(partsWareHousing.getID()).getData();
        IEntityData newMainData = warehousingLcp.clone(oldMainData.getID(), null);
        ModifyChangeDetail newMainChange = new ModifyChangeDetail(newMainData.getID());
        Iterator<IEntityData> dgmomljcrkmxsym = oldMainData.getChilds().get("DGMOMLJCRKMXSYM").iterator();
        ArrayList<String> mainId = new ArrayList<>();
        mainId.add(newMainData.getID());
        ArrayList<String> childCode = new ArrayList<>();
        childCode.add("DGMOMLJCRKMXSYM");
        while (dgmomljcrkmxsym.hasNext()){
            IEntityData next = dgmomljcrkmxsym.next();
            IEntityData newChildData = warehousingLcp.retrieveDefaultChild(childCode, mainId);
            ModifyChangeDetail childChange = new ModifyChangeDetail(newChildData.getID());
            //零件清单id
            AssociationInfo PartListAssociationInfo = new AssociationInfo();
            PartListAssociationInfo.setValue("MomPartList", ((AssociationInfo)next.getValue("MomPartList")).getValue("MomPartList"));
            childChange.getPropertyChanges().put("MomPartList",PartListAssociationInfo);
            //入库货位
            AssociationInfo MomGoodsAllocationAssociationInfo = new AssociationInfo();
            MomGoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", ((AssociationInfo)next.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
            childChange.getPropertyChanges().put("MomGoodsAllocation",MomGoodsAllocationAssociationInfo);
            //入库库区
            AssociationInfo MomReservoirAreaAssociationInfo = new AssociationInfo();
            MomReservoirAreaAssociationInfo.setValue("MomReservoirArea", ((AssociationInfo)next.getValue("MomReservoirArea")).getValue("MomReservoirArea"));
            childChange.getPropertyChanges().put("MomReservoirArea",MomReservoirAreaAssociationInfo);
            //入库数量
            childChange.getPropertyChanges().put("MomNumber",Integer.valueOf(next.getValue("MomNumber").toString()));
            //箱号
            childChange.getPropertyChanges().put("MomBoxNo",next.getValue("MomBoxNo"));
            //箱号
            childChange.getPropertyChanges().put("MomNotes",next.getValue("MomNotes"));
            //出入库时间
            childChange.getPropertyChanges().put("MomlnOrOutBoundTime",new Date());
            newMainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
        }
        warehousingLcp.modify(newMainChange);
        warehousingLcp.save();
        return res;
    }
}
