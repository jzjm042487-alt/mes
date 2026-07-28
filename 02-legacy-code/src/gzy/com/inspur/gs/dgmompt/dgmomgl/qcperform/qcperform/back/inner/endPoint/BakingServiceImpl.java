package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.clone.CloneParameter;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking.*;
import io.iec.edp.caf.boot.context.CAFContext;
import org.jetbrains.annotations.NotNull;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: WeldQcTaskServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:40
 */
public class BakingServiceImpl extends BaseServiceImpl implements BakingService {
    private String updateHjgl = "update DGMOMGLSYMHJGL.DGMOMGLSYMHJGL set MOMDRYINGMACHINESTATUS = @changeStatus where id = @hjId";
    private List<String> SHORT_NAMES = Arrays.asList("201", "104");

    @Override
    public InventoryPage inventoryDetails(Inventory inventory) {
        return beginBefSession(new CallBackReturn<InventoryPage>() {
            @Override
            public InventoryPage execute() {
                String bql = "select jc.MOMMATERIALNAME materialName,kc.MOMISGRANT hasGrant,ck.MOMWAREHOUSENAME wareHouseName,kq.MOMRESERVOIRAREANAME reservoirAreaName,kw.MOMGOODSALLOCATION goodsLocationName,kc.id inventoryId,jc.MOMSPECIFICATIONS spec,jc.MOMMARK brand,kc.MOMINSPECTIONCODE inspectCode,kc.MOMISSPECIALUSE dedicated,kc.MOMJOBNUMBER jobNumber,kc.MOMPARTNO partsDrawingNumber,kc.MOMBAKINGCOUNT bakingFrequency,kc.MOMPHYSICALLNVENTORY inventoryNum from DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX kc,DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH jc,DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX kq,DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX ck,DGMOMGLLJJCKGLHWXX.DGMOMGLLJJCKGLHWXX kw where kc.MOMMATERIALID = jc.ID  and jc.ID = '" + inventory.getMaterialId() + "' and (kc.MOMDATASTATE = 0 or kc.MOMDATASTATE is null) and (jc.MOMDATASTATE = 0 or jc.MOMDATASTATE is null) and kc.MOMRESERVOIRAREAID = kq.id and kq.MOMRESERVOIRAREATYPE = '0' and kc.MOMPHYSICALLNVENTORY is not null and kc.MOMPHYSICALLNVENTORY > 0 and kc.MOMWAREHOUSEID = ck.id and kc.MOMGOODSALLOCATIONID = kw.ID and nvl(kc.MomBakingCount,0) < nvl(jc.MOMREGULARMAXIMUMBAKINGTIMES,0) and kc.MOMPERIODVALIDITY >= @curDate  and ck.id = '" + inventory.getInventoryId() + "'";
                RowCount rowCount = new RowCount();
                RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
                Pagination pagination = new Pagination(10, 1);
                if (inventory != null) {
                    Pagination p = inventory.getPagination();
                    if (p != null) {
                        pagination = new Pagination(p.getPageSize(), p.getPageIndex());
                    }
                    String brand = inventory.getBrand();
                    String jobNumber = inventory.getJobNumber();
                    String partsDrawingNumber = inventory.getPartsDrawingNumber();
                    String inspectCode = inventory.getInspectCode();
                    String spec = inventory.getSpec();
                    String shortName = getByJobNumberAndPartsDrawingNumber(jobNumber, partsDrawingNumber);
                    if (!StringUtils.isEmpty(brand)) {
                        bql += " and jc.MOMMARK = '" + brand + "'";
                    }
                    if (!StringUtils.isEmpty(jobNumber)) {
                        bql += " and kc.MOMJOBNUMBER like '%" + jobNumber + "%'";
                    }
                    if (!StringUtils.isEmpty(partsDrawingNumber) && !SHORT_NAMES.contains(shortName)) {
                        bql += " and kc.MOMPARTNO = '" + partsDrawingNumber + "'";
                    }
                    if (!StringUtils.isEmpty(inspectCode)) {
                        bql += " and jc.MOMINSPECTIONCODE = '" + inspectCode + "'";
                    }
                    if (!StringUtils.isEmpty(spec)) {
                        bql += " and jc.MOMSPECIFICATIONS = '" + spec + "'";
                    }

                    if (StringUtils.isEmpty(jobNumber) && StringUtils.isEmpty(partsDrawingNumber)) {
                        bql += " and kc.MOMISSPECIALUSE = '0' ";
                    } else {
                        bql += " and kc.MOMISSPECIALUSE = '1' ";
                    }
                }
                bql += " order by kc.MOMISGRANT asc,kc.MOMPERIODVALIDITY asc,kc.MOMBAKINGCOUNT desc";

                List<Inventory> inventories = bqlQueryByPaginationWithCondition(bql, Arrays.asList(NameSpaceEnum.DGMOMGLLJJCKGLKCMX
                        , NameSpaceEnum.DGMOMGLLJJCKGLJCSJWH
                        , NameSpaceEnum.DGMOMGLLJJCKGLHWXX
                        , NameSpaceEnum.DGMOMGLLJJCKGLKQXX
                        , NameSpaceEnum.DGMOMGLLJJCKGLCKXX
                ), new BaseConvertToList<Inventory>() {
                }, Arrays.asList("curDate"), Arrays.asList(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant())), pagination, rowCount, revisedPageNumber);
                pagination.setTotalCount(rowCount.number);
                pagination.setPageCount(revisedPageNumber.number);

                InventoryPage inventoryPage = new InventoryPage();
                inventoryPage.setInventorys(inventories);
                inventoryPage.setPagination(pagination);

                return inventoryPage;
            }
        });
    }

    public String getByJobNumberAndPartsDrawingNumber(String jobNumber, String partsDrawingNumber) {
        if (StringUtils.hasText(jobNumber) && StringUtils.hasText(partsDrawingNumber)) {
            String sql = "select distinct gcgl.MOMFACTORYSHORTNAME fsn from DGMOMPTDGMOMGLCLFSCGL scgl ,DGMOMPTGCJMSYMGCGL gcgl where scgl.MOMWORKSHOPLD = gcgl.id and scgl.MOMJOBNUMBER = '" + jobNumber + "' and scgl.MOMPARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' and scgl.HASDELETED = '0' and gcgl.MOMDATASTATE = '0'";
            Object o = sqlQuery(sql);
            if (Objects.nonNull(o)) {
                return (String) o;
            }
        }
        return "";
    }

    @Override
    public void doBaking(List<BakingMainList> bakingMainLists) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                BakingMain bakingMain = buildBakingMain(bakingMainLists);
                checkBakingMain(bakingMain);
                String ykrwId = bakingMain.getYkrwId();
                List<BakingDetail> bakingDetails = bakingMain.getBakingDetails();
                //1、生成烘焙记录卡
                BakingRecord bakingRecord = buildBakingRecord(ykrwId, bakingDetails);
                String bakingRecordId = save(bakingRecord, NameSpaceEnum.DGMOMGLHQYHBJLK);

                //2、移库任务明细 计算待烘量
                String updateBakingDetailBql = "update DGMOMGLYKRW.DGMOMGLYKRWMX set MOMWAITBAKINGVOLUME = MOMWAITBAKINGVOLUME + @ykmxBakingCount where id = @ykrwmxId";
                for (BakingDetail bakingDetail : bakingDetails) {
                    String ykrwmxId = bakingDetail.getYkrwmxId();
                    BigDecimal ykmxBakingCount = getYkmxBakingCount(bakingDetail);
                    int i = bqlExecute(updateBakingDetailBql, Arrays.asList(NameSpaceEnum.DGMOMGLYKRW), Arrays.asList("ykmxBakingCount", "ykrwmxId"), Arrays.asList(ykmxBakingCount, ykrwmxId));
                }

                Set<String> dryingMachineIds = new HashSet<>();
                List<BakingRecordDetail> bakingRecordDetails = new ArrayList<>();
                for (BakingDetail bakingDetail : bakingDetails) {
                    List<Baking> bakings = bakingDetail.getBakings();
                    for (Baking baking : bakings) {
                        //3、复制库存 设置库存量
                        String newKcmxId = copyKcmx(baking, bakingRecord, bakingMain.getWareHouseId(), baking.getReservoirAreaId());
                        //4、生成烘焙记录明细
                        BakingRecordDetail bakingRecordDetail = buildBakingRecordDetail(bakingRecordId, bakingDetail, baking, newKcmxId, bakingMain);
                        bakingRecordDetails.add(bakingRecordDetail);

                        dryingMachineIds.add(baking.getDryingMachineId());
                    }
                }
                batchSave(bakingRecordDetails, NameSpaceEnum.BakingRecordDetail);

                //烘焙设备 更新 未烘焙中   烘机状态（0：空闲中 1：烘焙中 2：保温中 3：维修中 4：暂停中）
                for (String dryingMachineId : dryingMachineIds) {
                    bqlExecute(updateHjgl, Arrays.asList(NameSpaceEnum.DGMOMGLSYMHJGL), Arrays.asList("changeStatus", "hjId"), Arrays.asList("5", dryingMachineId));
                }

                IStandardLcp ykrw = getLcp(NameSpaceEnum.DGMOMGLYKRW.getNameSpace());
                RespectiveRetrieveResult retrieve = ykrw.retrieve(ykrwId);
                IEntityData data = retrieve.getData();
                String s = getAllYkmxFinishBaking(data.getID());
                data.setValue("MomExecutionStatus", s);
                ykrw.save();
            }
        });
    }

    public String getAllYkmxFinishBaking(String id) {
        String sql = "select count(1) nonFinishBaking from DGMOMPTDGMOMGLYKRW yk,DGMOMPTDGMOMGLYKRWMX ykmx where yk.id = ykmx.PARENTID and nvl(ykmx.MOMWAITBAKINGVOLUME,0) < nvl(ykmx.MOMNUMBER,0) and yk.id = '" + id + "'";
        int i = sqlExecuteCount(sql);
        return i > 0 ? "1" : "2";
    }

    private BakingMain buildBakingMain(List<BakingMainList> bakingMainLists) {
        for (BakingMainList bakingMainList : bakingMainLists) {
            if (org.apache.commons.lang3.StringUtils.isAnyBlank(bakingMainList.getInventoryId(),
                    bakingMainList.getPositionId(), bakingMainList.getDryingMachineId(), bakingMainList.getYkrwId()
                    , bakingMainList.getYkrwmxId(), bakingMainList.getWareHouseId(), bakingMainList.getReservoirAreaId()
            )) {
                throw new RuntimeException("部分参数为空!");
            }
            BigDecimal stoveLoadingNum = bakingMainList.getStoveLoadingNum();
            if (BigDecimal.ZERO.compareTo(stoveLoadingNum) >= 0) {
                throw new RuntimeException("stoveLoadingNum[" + stoveLoadingNum + "]参数有误!");
            }
        }
        BakingMain bakingMain = new BakingMain();
        Map<String, List<BakingMainList>> bmGroup = bakingMainLists.stream().collect(Collectors.groupingBy(x -> x.getYkrwId() + "," + x.getWareHouseId()));
        if (bmGroup.size() > 1) {
            throw new RuntimeException("参数错误!");
        }

//        bakingMainLists.stream().collect(Collectors.groupingBy(BakingMainList::getInventoryId,Collectors.summingDouble(BakingMainList::getStoveLoadingNum)))

        bmGroup.forEach((k, v) -> {
            String[] bmKey = k.split(",");
            bakingMain.setYkrwId(bmKey[0]);
            bakingMain.setWareHouseId(bmKey[1]);
            bakingMain.setBakingDetails(getBakingDetails(v));
        });
        return bakingMain;
    }

    private List<BakingDetail> getBakingDetails(List<BakingMainList> bakingMainLists) {
        List<BakingDetail> bakingDetails = new ArrayList<>();
        Map<String, List<BakingMainList>> rwmxGroup = bakingMainLists.stream().collect(Collectors.groupingBy(BakingMainList::getYkrwmxId));
        rwmxGroup.forEach((k, v) -> {
            BakingDetail bakingDetail = new BakingDetail();
            bakingDetail.setYkrwmxId(k);
            bakingDetail.setBakings(getBaking(v));
            bakingDetails.add(bakingDetail);
        });
        return bakingDetails;
    }

    private List<Baking> getBaking(List<BakingMainList> v) {
        List<Baking> bakings = new ArrayList<>();
        for (BakingMainList bakingMainList : v) {
            Baking baking = new Baking();
            baking.setInventoryId(bakingMainList.getInventoryId());
            baking.setPositionId(bakingMainList.getPositionId());
            baking.setDryingMachineId(bakingMainList.getDryingMachineId());
            baking.setReservoirAreaId(bakingMainList.getReservoirAreaId());
            baking.setStoveLoadingNum(bakingMainList.getStoveLoadingNum());
            bakings.add(baking);
        }
        return bakings;
    }

    @Override
    public void bakingFinish(List<BakingFinish> bakingFinishes) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (BakingFinish bakingFinish : bakingFinishes) {
                    //1、烘焙记录卡状态更新
                    String bakingRecordId = bakingFinish.getBakingRecordId();
                    checkExistById(bakingRecordId, NameSpaceEnum.DGMOMGLHQYHBJLK);
                    IStandardLcp jlkLcp = getLcp(NameSpaceEnum.DGMOMGLHQYHBJLK.getNameSpace());
                    IEntityData entityData = jlkLcp.retrieve(bakingRecordId).getData();
                    String mombakingstatus = (String) entityData.getValue("MomBakingStatus");
                    if (!"1".equals(mombakingstatus)) {
                        throw new RuntimeException("该记录卡的当前状态为非烘焙中.");
                    }
                    Date now = new Date();
                    entityData.setValue("MomBakingStatus", "4");
                    entityData.setValue("MomBakingStartTime", now);
                    entityData.setValue("MomBWStartTime", now);
                    entityData.setValue("MomBakingEndTime", now);
                    jlkLcp.save();


                    Set<String> dryingMachineIds = new HashSet<>();
                    List<IEntityData> dryingMachineEd = getManyByEntityFilter(NameSpaceEnum.BakingRecordDetail, getEntityFilter(Arrays.asList("bakingRecordId"), Arrays.asList(bakingRecordId)));
                    if (!CollectionUtils.isEmpty(dryingMachineEd)) {
                        for (IEntityData iEntityData : dryingMachineEd) {
                            String dryingMachineId = (String) iEntityData.getValue("dryingMachineId");
                            if (!StringUtils.isEmpty(dryingMachineId)) {
                                dryingMachineIds.add(dryingMachineId);
                            }
                        }
                    }

                    /*if (dryingMachineIds.size() > 0) {
                        for (String dryingMachineId : dryingMachineIds) {
                            bqlExecute(updateHjgl,Arrays.asList(NameSpaceEnum.DGMOMGLSYMHJGL),Arrays.asList("changeStatus","hjId"),Arrays.asList("2",dryingMachineId));
                        }
                    }*/

                    //2、
                    List<InventoryFinish> inventoryFinishes = bakingFinish.getInventoryFinishes();
                    IStandardLcp kcLcp = getLcp(NameSpaceEnum.DGMOMGLLJJCKGLKCMX.getNameSpace());

                    for (InventoryFinish inventoryFinish : inventoryFinishes) {
                        String inventoryId = inventoryFinish.getInventoryId();
                        String oldInventoryId = inventoryFinish.getOldInventoryId();
                        checkExistById(inventoryId, NameSpaceEnum.DGMOMGLLJJCKGLKCMX);
                        checkExistById(oldInventoryId, NameSpaceEnum.DGMOMGLLJJCKGLKCMX);
                        IEntityData kcEntityData = kcLcp.retrieve(inventoryId).getData();

                        BigDecimal momPhysicallnventory = (BigDecimal) kcEntityData.getValue("MomPhysicallnventory");
                        kcEntityData.setValue("MomAvailableStock", momPhysicallnventory);
                        kcEntityData.setValue("MomCollectibleQuantity", momPhysicallnventory);
                        kcEntityData.setValue("MomOutBoundQuantity", momPhysicallnventory);

                        kcEntityData.setValue("MomIsGrant", "1");

                        /*IEntityData oldEntityData = kcLcp.retrieve(oldInventoryId).getData();
                        BigDecimal oldPhysicallnventory = (BigDecimal)oldEntityData.getValue("MomPhysicallnventory");
                        oldEntityData.setValue("MomPhysicallnventory",oldPhysicallnventory.subtract(momPhysicallnventory).setScale(2, RoundingMode.DOWN));*/
                        kcLcp.save();
                    }

                }
            }
        });
    }

    @NotNull
    private BakingRecordDetail buildBakingRecordDetail(String bakingRecordId, BakingDetail bakingDetail, Baking baking, String newKcmxId, BakingMain bakingMain) {
        BakingRecordDetail bakingRecordDetail = new BakingRecordDetail();
        bakingRecordDetail.setYkrwId(bakingMain.getYkrwId());
        bakingRecordDetail.setYkrwmxId(bakingDetail.getYkrwmxId());
        bakingRecordDetail.setInventoryId(newKcmxId);
        bakingRecordDetail.setOldInventoryId(baking.getInventoryId());
        bakingRecordDetail.setLocationId(baking.getPositionId());
        bakingRecordDetail.setBakingNum(baking.getStoveLoadingNum());
        bakingRecordDetail.setBakingRecordId(bakingRecordId);
        bakingRecordDetail.setDryingMachineId(baking.getDryingMachineId());
        return bakingRecordDetail;
    }

    private String copyKcmx(Baking baking, BakingRecord bakingRecord, String whID, String areaID) {
        String inventoryId = baking.getInventoryId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLLJJCKGLKCMX.getNameSpace());
        IEntityData entityData = lcp.retrieveDefault();
        IEntityData oldEntityData = lcp.retrieve(inventoryId).getData();


        BigDecimal momPhysicallnventoryNum = (BigDecimal) oldEntityData.getValue("MomPhysicallnventory");
        momPhysicallnventoryNum = momPhysicallnventoryNum == null ? BigDecimal.ZERO : momPhysicallnventoryNum;
        if (momPhysicallnventoryNum.compareTo(baking.getStoveLoadingNum()) == -1) {
            throw new RuntimeException("烘焙数量[" + baking.getStoveLoadingNum() + "]大于了,实物库存数量[" + momPhysicallnventoryNum + "].");
        }
        oldEntityData.setValue("MomPhysicallnventory", momPhysicallnventoryNum.subtract(baking.getStoveLoadingNum()).setScale(2, RoundingMode.HALF_DOWN));

        String targetId = entityData.getID();
        IEntityData newKcmx = lcp.clone(inventoryId, targetId, new CloneParameter());
        newKcmx.setValue("MomPhysicallnventory", baking.getStoveLoadingNum());
        Integer momBakingCount = (Integer) newKcmx.getValue("MomBakingCount");
//        newKcmx.setValue("MomBakingCount", momBakingCount == null ? 1 : momBakingCount.intValue() + 1);

        newKcmx.setValue("MomAvailableStock", null);
        newKcmx.setValue("MomCollectibleQuantity", null);
        newKcmx.setValue("MomlnOrOutBoundId", null);
        newKcmx.setValue("MomOutBoundQuantity", null);

        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue("MomWarehouseId", whID);
        newKcmx.setValue("MomWarehouseId", associationInfo);
        associationInfo = new AssociationInfo();
        associationInfo.setValue("MomReservoirAreaId", areaID);
        newKcmx.setValue("MomReservoirAreaId", associationInfo);
        associationInfo = new AssociationInfo();
        associationInfo.setValue("MomGoodsAllocationId", baking.getPositionId());
        newKcmx.setValue("MomGoodsAllocationId", associationInfo);


        newKcmx.setValue("MomEndBakingTime", bakingRecord.getMomBakingEndTime());
        newKcmx.setValue("MomStartBakingTime", bakingRecord.getMomBakingStartTime());
        newKcmx.setValue("MomActualMaxTemp", bakingRecord.getMomactualmaxtemperature());
        newKcmx.setValue("MomActualMinTemp", bakingRecord.getMomactualmintemperature());
        newKcmx.setValue("MomReachTempTime", null);
        newKcmx.setValue("MomIsGrant", "0");

        lcp.save();
        return targetId;
    }

    public BakingRecord buildBakingRecord(String ykrwId, List<BakingDetail> bakingDetails) {
        BigDecimal total = BigDecimal.ZERO;
        for (BakingDetail bakingDetail : bakingDetails) {
            total = total.add(getYkmxBakingCount(bakingDetail));
        }
        BakingRecord bakingRecord = new BakingRecord();
        IEntityData ykrw = getById(ykrwId, NameSpaceEnum.DGMOMGLYKRW);
        String momBakingTime = (String) ykrw.getValue("MomBakingTime");
        String momBakingTemperature = (String) ykrw.getValue("MomBakingTemperature");
        BigDecimal bt = StringUtils.isEmpty(momBakingTime) ? BigDecimal.ZERO : new BigDecimal(momBakingTime);
        BigDecimal btt = StringUtils.isEmpty(momBakingTemperature) ? BigDecimal.ZERO : new BigDecimal(momBakingTemperature);

        bakingRecord.setMomactualmaxtemperature(btt);
        bakingRecord.setMomactualmintemperature(btt);
        bakingRecord.setMomEmployeeId(CAFContext.current.getUserId());
        bakingRecord.setMomHJGLId(bakingDetails.get(0).getBakings().get(0).getDryingMachineId());
//        bakingRecord.setMomBakingStartTime(new Date());
//        bakingRecord.setMomBakingEndTime(Date.from(LocalDateTime.ofInstant(bakingRecord.getMomBakingStartTime().toInstant(), ZoneId.systemDefault()).plusMinutes(bt.multiply(new BigDecimal("60")).longValue()).atZone(ZoneId.systemDefault()).toInstant()));
        bakingRecord.setMomBakingStatus("1");
        bakingRecord.setMomMigrationTaskId(ykrwId);
        bakingRecord.setMomActualFurnacesNum(total);
        bakingRecord.setMomMaxFurnacesNum(null);
        return bakingRecord;
    }

    private BigDecimal getYkmxBakingCount(BakingDetail bakingDetail) {
        return new BigDecimal(bakingDetail.getBakings().stream().mapToDouble(x -> x.getStoveLoadingNum().doubleValue()).sum()).setScale(2, BigDecimal.ROUND_DOWN);
    }

    public void checkBakingMain(BakingMain bakingMain) {
        String ykrwId = bakingMain.getYkrwId();
        checkExistById(ykrwId, NameSpaceEnum.DGMOMGLYKRW);
        List<BakingDetail> bakingDetails = bakingMain.getBakingDetails();
        if (CollectionUtils.isEmpty(bakingDetails)) {
            throw new RuntimeException("bakingDetails参数为空!");
        }
        String dryingMachineRuleSql = "select distinct jc.MOMSTANDARDBAKINGTIME bakingTime,jc.MOMUPPERLIMITOFBAKINGTEMP bakingTempUpper,jc.MOMBAKINGTIMELOWERLIMIT lowerLimit,jc.MOMBAKINGTIMEUPPERLIMIT upperLimit,jc.MOMLOWERLIMITOFBAKINGTEMP bakingTempLower from DGMOMPTDGMOMGLLJJCKGLKCMX kc,DGMOMPTDGMOMGLLJJCKGLJCSJWH jc,DGMOMPTDGMOMGLSYMHJGL hj where kc.MOMMATERIALID = jc.id and kc.MOMRESERVOIRAREAID = hj.MOMRESERVOIRAREAID and hj.id = '%s' and kc.MOMDATASTATE = '0' AND kc.MOMPHYSICALLNVENTORY>0";
        String inventoryRuleSql = "select distinct jc.MOMSTANDARDBAKINGTIME bakingTime,jc.MOMUPPERLIMITOFBAKINGTEMP bakingTempUpper,jc.MOMBAKINGTIMELOWERLIMIT lowerLimit,jc.MOMBAKINGTIMEUPPERLIMIT upperLimit,jc.MOMLOWERLIMITOFBAKINGTEMP bakingTempLower from DGMOMPTDGMOMGLLJJCKGLKCMX kc,DGMOMPTDGMOMGLLJJCKGLJCSJWH jc where kc.MOMMATERIALID = jc.id and kc.id = '%s' and kc.MOMDATASTATE = '0' AND kc.MOMPHYSICALLNVENTORY>0";
        for (BakingDetail bakingDetail : bakingDetails) {
            String ykrwmxId = bakingDetail.getYkrwmxId();
            List<Baking> bakings = bakingDetail.getBakings();
            for (Baking baking : bakings) {
                String inventoryId = baking.getInventoryId();
                String positionId = baking.getPositionId();
                BigDecimal stoveLoadingNum = baking.getStoveLoadingNum();
                if (BigDecimal.ZERO.compareTo(stoveLoadingNum) >= 0) {
                    throw new RuntimeException("stoveLoadingNum[" + stoveLoadingNum + "]参数有误!");
                }
                String dryingMachineId = baking.getDryingMachineId();
                checkExistById(dryingMachineId, NameSpaceEnum.DGMOMGLSYMHJGL);
                checkExistById(inventoryId, NameSpaceEnum.DGMOMGLLJJCKGLKCMX);
                checkExistById(positionId, NameSpaceEnum.DGMOMGLLJJCKGLHWXX);
                IEntityData dryingMachineIdEd = getById(dryingMachineId, NameSpaceEnum.DGMOMGLSYMHJGL);
                String sqlByDryingMachineId = "select distinct kc.MOMINSPECTIONCODE inspectCode,kc.MOMBAKINGCOUNT bakingFrequency,jwh.MOMSPECIFICATIONS spec,jwh.MOMMARK brand,jwh.MOMMATERIALNAME materialName from DGMOMPTDGMOMGLLJJCKGLKCMX kc, DGMOMPTDGMOMGLLJJCKGLJCSJWH jwh, DGMOMPTDGMOMGLSYMHJGL hj where kc.MOMRESERVOIRAREAID = hj.MOMRESERVOIRAREAID and kc.MOMMATERIALID = jwh.ID and hj.id = '" + dryingMachineId + "' and kc.MOMISGRANT = '0' AND kc.MOMPHYSICALLNVENTORY > 0 and (kc.MOMDATASTATE = 0 or kc.MOMDATASTATE is null) and (jwh.MOMDATASTATE = 0 or jwh.MOMDATASTATE is null)";
                String sqlByInventoryId = "select distinct kc.MOMINSPECTIONCODE inspectCode,kc.MOMBAKINGCOUNT bakingFrequency, jwh.MOMSPECIFICATIONS spec, jwh.MOMMARK brand, jwh.MOMMATERIALNAME   materialName from DGMOMPTDGMOMGLLJJCKGLKCMX kc, DGMOMPTDGMOMGLLJJCKGLJCSJWH jwh, DGMOMPTDGMOMGLSYMHJGL hj where kc.MOMRESERVOIRAREAID = hj.MOMRESERVOIRAREAID and kc.MOMMATERIALID = jwh.ID and kc.id = '" + inventoryId + "' and (kc.MOMDATASTATE = 0 or kc.MOMDATASTATE is null) and (jwh.MOMDATASTATE = 0 or jwh.MOMDATASTATE is null)";
                List<Inventory> inventoriesByDryingMachineId = sqlQuery(sqlByDryingMachineId, new BaseConvertToList<Inventory>() {
                });
                List<Inventory> inventoriesByInventoryId = sqlQuery(sqlByInventoryId, new BaseConvertToList<Inventory>() {
                });

                if (!CollectionUtils.isEmpty(inventoriesByDryingMachineId) && !CollectionUtils.isEmpty(inventoriesByInventoryId)) {
                    Inventory inventory = inventoriesByInventoryId.get(0);
                    if (inventoriesByDryingMachineId.stream().anyMatch(x -> x.getSpec().equals(inventory.getSpec())
                            && x.getBrand().equals(inventory.getBrand())
                            && x.getInspectCode().equals(inventory.getInspectCode())
                            && x.getMaterialName().equals(inventory.getMaterialName())
                            && x.getBakingFrequency().intValue() != (inventory.getBakingFrequency() == null ? 0 : inventory.getBakingFrequency().intValue())
                    )) {
                        throw new RuntimeException("该烘焙设备[" + dryingMachineIdEd.getValue("MomDryingMachineName") + "]中,存在相同检验编码[" + inventory.getInspectCode() + "],规格[" + inventory.getSpec() + "],牌号[" + inventory.getBrand() + "],但烘焙次数不同的焊条.");
                    }
                }

                List<BakingRules> dryingMachineBrs = sqlQuery(String.format(dryingMachineRuleSql, dryingMachineId), new BaseConvertToList<BakingRules>() {
                });
                List<BakingRules> inventoryBrs = sqlQuery(String.format(inventoryRuleSql, inventoryId), new BaseConvertToList<BakingRules>() {
                });
                if (!CollectionUtils.isEmpty(dryingMachineBrs) && !CollectionUtils.isEmpty(inventoryBrs)) {
                    BakingRules dryingMachineBakingRules = dryingMachineBrs.get(0);
                    BakingRules inventoryBakingRules = inventoryBrs.get(0);
                    BigDecimal bakingTime = dryingMachineBakingRules.getBakingTime();
                    BigDecimal bakingTempLower = dryingMachineBakingRules.getBakingTempLower();
                    BigDecimal bakingTempUpper = dryingMachineBakingRules.getBakingTempUpper();
                    BigDecimal lowerLimit = dryingMachineBakingRules.getLowerLimit();
                    BigDecimal upperLimit = dryingMachineBakingRules.getUpperLimit();
                    if (!Optional.ofNullable(bakingTime).orElse(BigDecimal.ZERO).equals(inventoryBakingRules.getBakingTime())
                            || !Optional.ofNullable(bakingTempLower).orElse(BigDecimal.ZERO).equals(inventoryBakingRules.getBakingTempLower())
                            || !Optional.ofNullable(bakingTempUpper).orElse(BigDecimal.ZERO).equals(inventoryBakingRules.getBakingTempUpper())
                            || !Optional.ofNullable(lowerLimit).orElse(BigDecimal.ZERO).equals(inventoryBakingRules.getLowerLimit())
                            || !Optional.ofNullable(upperLimit).orElse(BigDecimal.ZERO).equals(inventoryBakingRules.getUpperLimit())
                    ) {
                        throw new RuntimeException("当前设备烘焙规则[" + dryingMachineBakingRules + "]与库存[" + inventoryBakingRules + "]关联烘焙规则不匹配.");
                    }
                }
            }
        }
    }

}
