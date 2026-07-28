package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.google.common.base.CharMatcher;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveChildResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveParam;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.blankingGraded.ZdhBlanking;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.blankingGraded.ZdhBlankingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.layout.ComponentOrderBe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.layout.ZdhData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.GenerateComponentOrderByLld;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.Collator;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class BlankingUpgradedServiceImpl extends BaseServiceImpl implements BlankingUpgradedService {
    private Logger logger = LoggerFactory.getLogger(BlankingUpgradedServiceImpl.class);

    @Override
    public Boolean upgradeVerification(String componentOrderId) {
        return beginBefSession(new CallBackReturn<Boolean>() {
            @Override
            public Boolean execute() {
                checkExistById(componentOrderId, NameSpaceEnum.componentOrder);
                int count = getReportCount(componentOrderId);
                return count == 0;
            }
        });
    }

    @Override
    public ZdhBlanking blankingDetail(String componentOrderId) {
        return beginBefSession(new CallBackReturn<ZdhBlanking>() {
            @Override
            public ZdhBlanking execute() {
                checkExistById(componentOrderId, NameSpaceEnum.componentOrder);

                ComponentOrderBe co = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrderBe>() {
                });
                String weldingBlankingId = co.getWeldingBlankingId();
                if (StringUtils.isBlank(weldingBlankingId)) {
                    return null;
                }
                String componentDrawingNumber = co.getComponentDrawingNumber();

                ZdhBlanking zdhBlanking = new ZdhBlanking();
                zdhBlanking.setJobNumber(co.getJobNumber());
                zdhBlanking.setPartsDrawingNumber(co.getPartsDrawingNumber());
                zdhBlanking.setComponentDrawingNumber(componentDrawingNumber);
                zdhBlanking.setComponentOrderId(co.getId());

                String bql = "select MOMSCREENNUMBER  MomScreenNumber,MOMSPLICINGSCREENORDER MomSplicingScreenOrder,zdh.MOMUPGRADEVERSION upgradeVersion,zdh.id id,zdh.MomSplicingScreenGroup MomSplicingScreenGroup,zdh.MomSplicingScreenForm MomSplicingScreenForm,zdh.MomSmallScreenForm MomSmallScreenForm,zdh.MomRequiredNumber MomRequiredNumber,zdh.MomRequiredLength MomRequiredLength,zdh.MomReorderNumber MomReorderNumber,zdh.MomReorder MomReorder from DGMOMGLLXLLD.DGMOMGLLXLLD lld,DGMOMGLLXLLD.DGMOMGLLXLLDZDH zdh where lld.id = zdh.PARENTID and (zdh.MOMDATASTATE = 0 or zdh.MOMDATASTATE is null) and (lld.MOMDATASTATE = 0 or lld.MOMDATASTATE is null) and lld.id = @weldingBlankingId and zdh.MOMCOMPONENTDRAWINGNO = @componentDrawingNumber";
                List<ZdhBlankingDetail> zdhBlankingDetails = bqlQuery(bql, Arrays.asList(NameSpaceEnum.DGMOMGLLXLLD), new BaseConvertToList<ZdhBlankingDetail>() {
                }, Arrays.asList("weldingBlankingId", "componentDrawingNumber"), Arrays.asList(weldingBlankingId, componentDrawingNumber));
                zdhBlankingDetails.forEach(s->s.setUpgradeVersion(StringUtils.isBlank(s.getUpgradeVersion()) ? "0" : s.getUpgradeVersion()));
                int maxVersion = zdhBlankingDetails.stream().mapToInt(z -> Integer.parseInt(z.getUpgradeVersion())).max().getAsInt();
                Map<String, List<ZdhBlankingDetail>> r = zdhBlankingDetails.stream().collect(Collectors.groupingBy(ZdhBlankingDetail::getUpgradeVersion));
                List<ZdhBlankingDetail> data = r.get(String.valueOf(maxVersion));
                data.stream().sorted(Comparator.comparing(ZdhBlankingDetail::getMomSplicingScreenGroup,Comparator.nullsLast(Collator.getInstance(Locale.CHINA))));
                data.stream().forEach(x->x.setMomRequiredNumber((Stream.of(x.getMomSplicingScreenForm().replaceAll(" ","").split("\\+")).mapToInt(i -> Integer.parseInt(CharMatcher.inRange('0', '9').retainFrom(i))).sum()) + (x.getMomReorderNumber() == null ? 0 : x.getMomReorderNumber())));
                zdhBlanking.setZdhBlankingDetails(data);
                return zdhBlanking;
            }
        });
    }

    @Override
    public void upgrade(ZdhBlanking zdhBlanking) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                checkParam(zdhBlanking);
                String componentOrderId = zdhBlanking.getComponentOrderId();

                checkExistById(componentOrderId, NameSpaceEnum.componentOrder);
                int count = getReportCount(componentOrderId);
                if (count > 0) {
                    throw new RuntimeException("该管屏下有次大屏或小屏派工单已报工!");
                }

                ComponentOrderBe co = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrderBe>() {
                });

                updateComponentBatchOrderXfStatus(componentOrderId);

                String weldingBlankingId = co.getWeldingBlankingId();
                String componentDrawingNumber = co.getComponentDrawingNumber();
                String partOrderPlanId = co.getPartOrderPlanId();
                if (StringUtils.isBlank(weldingBlankingId)) {
                    throw new RuntimeException("数据异常,零件订单[" + componentOrderId + "]还未绑定落料单id");
                }
                List<ZdhBlankingDetail> zdhBlankingDetails = zdhBlanking.getZdhBlankingDetails();
                zdhBlankingDetails.forEach(z -> {
                    String newSplicingScreenForm = z.getNewSplicingScreenForm();
                    if (StringUtils.isBlank(newSplicingScreenForm)) {
                        z.setNewSplicingScreenForm(z.getMomSplicingScreenForm());
                    } else {
                        z.setMomSmallScreenForm(newSplicingScreenForm.replaceAll("\\+", ","));
                    }
                });
                Map<String, List<ZdhBlankingDetail>> idGroup = zdhBlankingDetails.stream().collect(Collectors.groupingBy(ZdhBlankingDetail::getId));
                //删除原订单 分批订单 派工单 派工单详情 次大屏小屏拼法详情
                deleteAllByComponentOrderId(componentOrderId);

                //更新是否升版字段为已升版，版本号数字递增；更新剩余根数，转序字符串；更新到原自动焊落料单数据
                IStandardLcp lcpLLD = getLcp(NameSpaceEnum.DGMOMGLLXLLD.getNameSpace());
                RetrieveChildResult dgmomgllxlldzdh = lcpLLD.retrieveChild(Arrays.asList("DGMOMGLLXLLDZDH"), Arrays.asList(weldingBlankingId), new ArrayList<>(zdhBlankingDetails.stream().map(ZdhBlankingDetail::getId).collect(Collectors.toList())), new RetrieveParam());
                HashMap<String, IEntityData> oldDatas = dgmomgllxlldzdh.getDatas();
                if (oldDatas != null && !oldDatas.isEmpty()) {
                    //新增落料单数据
                    oldDatas.forEach((k, v) -> {
                        IEntityData newEd = lcpLLD.retrieveDefaultChild(Arrays.asList("DGMOMGLLXLLDZDH"), Arrays.asList(weldingBlankingId));
                        for (String propertyName : v.getPropertyNames()) {
                            if (!propertyName.equalsIgnoreCase("id") && !propertyName.equalsIgnoreCase("MomCreateEdit")) {
                                newEd.setValue(propertyName, v.getValue(propertyName));
                            }
                        }
                        List<ZdhBlankingDetail> zdbL = idGroup.get(k);
                        if (CollectionUtils.isEmpty(zdbL) || zdbL.size() != 1) {
                            throw new RuntimeException("数据异常!");
                        }
                        ZdhBlankingDetail one = zdbL.get(0);
                        newEd.setValue("MomSplicingScreenForm", one.getNewSplicingScreenForm());
                        newEd.setValue("MomSmallScreenForm", one.getMomSmallScreenForm());
                        newEd.setValue("MomReorderNumber", one.getMomReorderNumber());
                        newEd.setValue("MomReorder", one.getMomReorder());
                        newEd.setValue("MomSplicingScreenOrder", one.getMomSplicingScreenOrder());
                        newEd.setValue("MomUpgradeVersion", v.getValue("MomUpgradeVersion") == null ? "1" : String.valueOf(Integer.parseInt((String) v.getValue("MomUpgradeVersion")) + 1));
                        lcpLLD.save();
                    });
                }
                //新增订单 分批订单 派工单 派工单详情
                String zdhBql = "select MOMUPGRADEVERSION upgradeVersion,PARENTID parentId,MOMSPECIFICATION specification,MOMMATERIAL material,ID id,MOMISBENDING isBending,MOMSCREENNUMBER screenNumber,MOMSPLICINGSCREENGROUP splicingScreenGroup,MOMSPLICINGSCREENORDER splicingScreenOrder,MOMHANDWELDING handWelding,MOMCOMPONENTID momComponentId,MOMPARTORDERPLANID partOrderPlanId,MOMJOBNUMBER jobNumber,MOMPARTDRAWINGNO partsDrawingNumber,MOMCOMPONENTDRAWINGNO componentDrawingNumber,MOMSMALLSCREENFORM smallScreenForm,MOMSPLICINGSCREENFORM splicingScreenForm,MOMFLATSTEELLENGTH flatSteelLength,MomSketchNo sketchNo,MomRequiredNumber requiredNum,MOMREQUIREDLENGTH requiredLength from DGMOMGLLXLLD.DGMOMGLLXLLDZDH where MOMDATASTATE = '0' and MOMPARTORDERPLANID = @partPlanOrderId and MOMCOMPONENTDRAWINGNO = @componentDrawingNumber";
                List<ZdhData> zdhData = bqlQuery(zdhBql, Arrays.asList(NameSpaceEnum.DGMOMGLLXLLD), new BaseConvertToList<ZdhData>() {
                }, Arrays.asList("partPlanOrderId", "componentDrawingNumber"), Arrays.asList(partOrderPlanId, componentDrawingNumber));

                zdhData.forEach(s->s.setUpgradeVersion(StringUtils.isBlank(s.getUpgradeVersion()) ? "0" : s.getUpgradeVersion()));
                int maxVersion = zdhData.stream().mapToInt(z -> Integer.parseInt(z.getUpgradeVersion())).max().getAsInt();
                Map<String, List<ZdhData>> r = zdhData.stream().collect(Collectors.groupingBy(ZdhData::getUpgradeVersion));
                List<ZdhData> data = r.get(String.valueOf(maxVersion));
                new GenerateComponentOrderByLld().preGenerateZdhData(getLcp(NameSpaceEnum.componentOrder.getNameSpace())
                        , getLcp(NameSpaceEnum.componentBatchOrder.getNameSpace()), data);
            }
        });
    }

    @Override
    public void upgrade103(ZdhBlanking zdhBlanking) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String componentOrderId = zdhBlanking.getComponentOrderId();
                if (StringUtils.isBlank(componentOrderId)) {
                    throw new RuntimeException("零件订单id为空!");
                }
                checkExistById(componentOrderId, NameSpaceEnum.componentOrder);
                int count = getReportCount(componentOrderId);
                if (count > 0) {
                    throw new RuntimeException("该管屏下有次大屏或小屏派工单已报工!");
                }

                ComponentOrderBe co = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrderBe>() {
                });
                String componentDrawingNumber = co.getComponentDrawingNumber();
                String partOrderPlanId = co.getPartOrderPlanId();
                deleteAllByComponentOrderId(componentOrderId);
                String zdhBql = "select MOMUPGRADEVERSION upgradeVersion,PARENTID parentId,MOMSPECIFICATION specification,MOMMATERIAL material,ID id,MOMISBENDING isBending,MOMSCREENNUMBER screenNumber,MOMSPLICINGSCREENGROUP splicingScreenGroup,MOMSPLICINGSCREENORDER splicingScreenOrder,MOMHANDWELDING handWelding,MOMCOMPONENTID momComponentId,MOMPARTORDERPLANID partOrderPlanId,MOMJOBNUMBER jobNumber,MOMPARTDRAWINGNO partsDrawingNumber,MOMCOMPONENTDRAWINGNO componentDrawingNumber,MOMSMALLSCREENFORM smallScreenForm,MOMSPLICINGSCREENFORM splicingScreenForm,MOMFLATSTEELLENGTH flatSteelLength,MomSketchNo sketchNo,MomRequiredNumber requiredNum,MOMREQUIREDLENGTH requiredLength from DGMOMPTDGMOMGLLXLLDZDHSB where MOMDATASTATE = '0' and MOMPARTORDERPLANID = '"+ partOrderPlanId +"' and MOMCOMPONENTDRAWINGNO = '"+ componentDrawingNumber +"'";
                List<ZdhData> zdhData = sqlQuery(zdhBql,new BaseConvertToList<ZdhData>() {
                });
                if (zdhData.isEmpty()) {
                    throw new RuntimeException("未找到自动焊落料单数据!");
                }
                zdhData.forEach(s->s.setUpgradeVersion(StringUtils.isBlank(s.getUpgradeVersion()) ? "0" : s.getUpgradeVersion()));
                int maxVersion = zdhData.stream().mapToInt(z -> Integer.parseInt(z.getUpgradeVersion())).max().getAsInt();
                Map<String, List<ZdhData>> r = zdhData.stream().collect(Collectors.groupingBy(ZdhData::getUpgradeVersion));
                List<ZdhData> data = r.get(String.valueOf(maxVersion));
                new GenerateComponentOrderByLld().preGenerateZdhData(getLcp(NameSpaceEnum.componentOrder.getNameSpace())
                        , getLcp(NameSpaceEnum.componentBatchOrder.getNameSpace()), data);
            }
        });
    }

    public void updateComponentBatchOrderXfStatus(String componentOrderId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.componentBatchOrder.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(getEntityFilter(Arrays.asList("componentOrderId"), Arrays.asList(componentOrderId)));
        if (entityDataList == null || entityDataList.isEmpty()) {
            throw new RuntimeException("查询不到分批订单,零件ID:" + componentOrderId);
        }
        for (IEntityData entityData : entityDataList) {
            RespectiveRetrieveResult retrieve = lcp.retrieve(entityData.getID());
            retrieve.getData().setValue("cdpandxpstaue","0");
        }
        lcp.save();
    }

    private List<String> generateIds(int size) {
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            ids.add(UUID.randomUUID().toString());
        }
        return ids;
    }

    public void deleteAllByComponentOrderId(String componentOrderId) {
        String sqlBswelddetail = "delete from DGMOMPTBSWELDDETAIL where BIGSCREENWELDID in (select id from DGMOMPTBIGSCREENWELD where COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')))))";
        String sqlSswelddetail = "delete from DGMOMPTSSWELDDETAIL where SMALLSCREENWELDID in (select id from DGMOMPTSMALLSCREENWELD where COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')))))";
        String sqlBigscreenweld = "delete from DGMOMPTBIGSCREENWELD where COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2'))))";
        String sqlSmallscreenweld = "delete from DGMOMPTSMALLSCREENWELD where COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2'))))";

        String sqlDispatchorderdetail = "delete from DGMOMPTDISPATCHORDERDETAIL dod where dod.DISPATCHORDERID in (select do.id from DGMOMPTDISPATCHORDER do where do.BATCHCOMPONENTORDERID in (select cbo.id from DGMOMPTCOMPONENTBATCHORDER cbo where COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2'))))))";
        String sqlDispatchorder = "delete from DGMOMPTDISPATCHORDER do where do.BATCHCOMPONENTORDERID in (select cbo.id from DGMOMPTCOMPONENTBATCHORDER cbo where COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')))))";
        String sqlComponentbatchorder = "delete from DGMOMPTCOMPONENTBATCHORDER cbo where COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2'))))";
        String sqlComponentorder = "delete from DGMOMPTCOMPONENTORDER co where co.id in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2') union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID = '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2')) union select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID in (select id from DGMOMPTCOMPONENTORDER where COMPONENTORDERPID =  '" + componentOrderId + "' and COMPONENTTYPE in ('1', '2'))))";
        sqlExecute(sqlBigscreenweld);
        sqlExecute(sqlBswelddetail);
        sqlExecute(sqlSmallscreenweld);
        sqlExecute(sqlSswelddetail);

        sqlExecute(sqlDispatchorderdetail);
        sqlExecute(sqlDispatchorder);
        sqlExecute(sqlComponentbatchorder);
        sqlExecute(sqlComponentorder);
    }

    public void checkParam(ZdhBlanking zdhBlanking) {
        String componentOrderId = zdhBlanking.getComponentOrderId();
        List<ZdhBlankingDetail> zdhBlankingDetails = zdhBlanking.getZdhBlankingDetails();
        if (StringUtils.isBlank(componentOrderId)) {
            throw new RuntimeException("零件订单id为空!");
        }
        if (CollectionUtils.isEmpty(zdhBlankingDetails)) {
            throw new RuntimeException("自动焊拼屏形式详情为空!");
        }
        for (ZdhBlankingDetail zdhBlankingDetail : zdhBlankingDetails) {
            String momSplicingScreenForm = zdhBlankingDetail.getMomSplicingScreenForm().replaceAll(" ", "");
            if (StringUtils.isAnyBlank(zdhBlankingDetail.getId(), momSplicingScreenForm)) {
                throw new RuntimeException("自动焊拼屏形式详情参数异常!");
            }
            String newSplicingScreenForm = zdhBlankingDetail.getNewSplicingScreenForm();
            if (StringUtils.isNotBlank(newSplicingScreenForm)) {
                String[] oldCount = momSplicingScreenForm.replaceAll(" ", "").split("\\+");
                String[] newCount = newSplicingScreenForm.replaceAll(" ", "").split("\\+");

                int oldSum = zdhBlankingDetail.getMomRequiredNumber();
                int newSum = Stream.of(newCount).mapToInt(x -> Integer.parseInt(CharMatcher.inRange('0', '9').retainFrom(x))).sum();
                if (oldSum < newSum + (zdhBlankingDetail.getMomReorderNumber() == null ? 0 : zdhBlankingDetail.getMomReorderNumber())) {
                    throw new RuntimeException("分组:" + zdhBlankingDetail.getMomSplicingScreenGroup() + ",长度:" + zdhBlankingDetail.getMomRequiredLength() + ";拼屏形式配置有误,超出原总根数[" + oldSum + "]!");
                }
            }

        }
    }


    public int getReportCount(String componentOrderId) {
        String bql = "select count(distinct do.id) reportCount from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo,dispatchOrder.dispatchOrder do where co.ID = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and do.PRODUCTIONSTATUS != 0 and co.id in (select id from componentOrder.componentOrder where COMPONENTORDERPID = @componentOrderId   and COMPONENTTYPE in ('1', '2') union select id from componentOrder.componentOrder where COMPONENTORDERPID in (select id from componentOrder.componentOrder where COMPONENTORDERPID = @componentOrderId   and COMPONENTTYPE in ('1', '2')) union select id from componentOrder.componentOrder where COMPONENTORDERPID in (select id from componentOrder.componentOrder where COMPONENTORDERPID in (select id from componentOrder.componentOrder where COMPONENTORDERPID = @componentOrderId   and COMPONENTTYPE in ('1', '2'))))";
        int count = bqlExecuteScalar(bql, Arrays.asList(NameSpaceEnum.componentOrder,NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder), Arrays.asList("componentOrderId"), Arrays.asList(componentOrderId));
        return count;
    }
}
