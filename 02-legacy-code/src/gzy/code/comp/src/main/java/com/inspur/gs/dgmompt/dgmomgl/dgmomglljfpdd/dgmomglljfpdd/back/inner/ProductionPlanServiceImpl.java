package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.InterfaceConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.ProductionPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.HttpClientUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.SM3Utils2;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.text.Collator;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

public class ProductionPlanServiceImpl {
    private static final ProductionPlanServiceImpl singleton = new ProductionPlanServiceImpl();

    private ProductionPlanServiceImpl() {
    }

    public static ProductionPlanServiceImpl getInstance() {
        return singleton;
    }

    private Logger logger = LoggerFactory.getLogger(ProductionPlanServiceImpl.class);
    String urlCode = "com.dec.mfg.mdc.controlApi.productionTaskSave";
    String appKey = "controlApi";
    String appSecret = "0571c586df89b45571c2a9e";
    String account = "mom";
    String ClientId = "com.dec.mfg.mom";
    String OperationCode = "com.dec.mfg.mdc.controlApi.productionTaskSave";
    ObjectMapper objectMapper = new ObjectMapper();
    private IBqlExecuter bqlExecuter;

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    private String updateDispatchDetailBql = "update dispatchOrderDetail.dispatchOrderDetail dod set dod.centralizedLocking = 2 where dod.id in (@dodIds)";
    private List<String> dispatchDetailMetaDataId = Arrays.asList("018220d8-3684-4e02-bc85-8b0043938394");
    private String bql = "select dor.PARTORDERPLANID partplanorderid,dor.PROJECTNAME projectName,c.ljlb ljlb,c.GYBZ gybz,dod.ID id,ycl.MomisExtended isExtended,dor.jobNumber,dor.partsDrawingNumber partsdrawingnumber,pl.MOMMATERIALQUALITY mommaterialquality,qf.MOMNUMBER momnumber,qf.MOMLENGTH momlength,dod.CUTTINGWAYID cuttingwayid,qf.MOMPIPESECTION mompipesection,qf.MOMSTOCKDEMAND momstockdemand,qf.MOMSTOCKLENGTH momstocklength,pl.MOMOUTSIDEDIAMETER diameter,pl.MOMWALLTHICKNESS wallthick,dor.BATCHCOMPONENTORDERID batchcomponentorderid,dor.componentDrawingNumber componentdrawingnumber,pl.MOMBLANKINGLENGTH as len,dod.DISPATCHNUMBER dispatchnumber,dod.productionLineid productionlineid,TO_CHAR(dod.PLANDATE,'YYYY-MM-DD') as plandate,cm.MOMCLASSESNAME momclassesname,dod.GROUPNO groupno,dod.SEQUENCENO sequenceno,dor.PROCESSNAME processname,c.MRL mrl,c.PLMGUIGE plmguige,dor.processSerialNumber processserialnumber,lm.MOMLINENAME momlinename,dod.RAWMATERIAL rawmaterial"
            + " from dispatchOrderDetail.dispatchOrderDetail dod "
            + " LEFT JOIN dispatchOrder.dispatchOrder dor on dod.DISPATCHORDERID = dor.ID "
            + " LEFT JOIN componentBatchOrder.componentBatchOrder cbo on cbo.ID = dor.BATCHCOMPONENTORDERID "
            + " LEFT JOIN DgFgmComponent.DgFgmComponent c on c.ID = dor.COMPONENTGID "
            + " LEFT JOIN DgYjyClassesManage.DgYjyClassesManage cm on cm.ID = dod.TEAMCLASSES "
            + " LEFT JOIN MOMGLLJWLGLPLJGQFB.MOMGLLJWLGLPLJGQFB qf on qf.ID = dod.CUTTINGWAYID  and (qf.MOMDATASTATE is null or qf.MOMDATASTATE = '0') "
            + " LEFT JOIN DgYjylineManagement.DgYjylineManagement  lm on lm.ID = dod.productionLineid "
            + " LEFT JOIN MOMGLLJWLGLPLMXB.MOMGLLJWLGLPLMXB pl on pl.MOMPRODUCTIONORDERID = dor.BATCHCOMPONENTORDERID "
            + " LEFT JOIN MOMGLLJWLGLPLYCLB.MOMGLLJWLGLPLYCLB ycl on pl.MomPLJLBId = ycl.MOMPLJLBID "
            + " where dod.HASDELETED = 0 and (dod.APSGENERATE = 1 or dod.APSGENERATE = 0) and dod.centralizedLocking = 1 "
            + " and dor.BATCHCOMPONENTORDERID in (@bcoIds)  and pl.MOMDATASTATE = '0' and ycl.MOMDATASTATE = '0'"
            + " order by TO_CHAR( dod.PLANDATE, 'YYYY-MM-DD' ),dod.GROUPNO,dod.TEAMCLASSES,lm.MOMLINENAME";
    private List<String> metaDataIds = Arrays.asList("cc03758a-a7ae-4962-b833-af78337a09f2", "508d2db0-5258-4479-8de4-8c50e7d5f330", "a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab", "d0680bb2-01f4-494a-9ab1-fa69e7a5fd63", "1ba986fe-f70a-4713-89dc-4ba03ab4c9e8", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "018220d8-3684-4e02-bc85-8b0043938394");

    public boolean pushProductionPlan(List<String> bcoIds) {
        logger.error("开始请求集控.");
        List<Map<String, Object>> dataList = new ArrayList<>();
        //查询派工单明细及其相关信息
        List<ProductionPlan> resultList = getBqlExecuter().executeSelectStatement(bql, metaDataIds, new BaseConvertToList<ProductionPlan>() {
        }, new IDbParameter[]{getBqlExecuter().makeInParam("bcoIds", bcoIds)});
        if (resultList.isEmpty()) {
            logger.error("暂无数据发给集控!");
            return false;
        }
        resultList = resultList.stream().distinct().collect(Collectors.toList());
        resultList.forEach(rl -> rl.setCuttingwayid(StringUtils.isEmpty(rl.getCuttingwayid()) ? "" : rl.getCuttingwayid()));
        //按切法分组
        Map<String, List<ProductionPlan>> groupByMap = resultList.stream()
                .collect(Collectors.groupingBy(ProductionPlan::getCuttingwayid));
        for (String key : groupByMap.keySet()) {
            createParam(dataList, groupByMap, key);
        }
        executeRequest(dataList);
        List<String> dispatchDetailIds = resultList.stream().map(ProductionPlan::getId).collect(Collectors.toList());
        int i = getBqlExecuter().executeBqlStatement(updateDispatchDetailBql, dispatchDetailMetaDataId, getBqlExecuter().makeInParam("dodIds", dispatchDetailIds));
        logger.error("结束请求集控.");
        return true;
    }

    private void createParam(List<Map<String, Object>> dataList, Map<String, List<ProductionPlan>> groupByMap, String key) {
        List<ProductionPlan> groupByList = groupByMap.get(key);
        Map<String, Object> dataMap = new HashMap();
        ProductionPlan data = groupByList.get(0);
        String gybz = data.getGybz();

        //原材料材质
        dataMap.put("material_quality", data.getMommaterialquality());
        dataMap.put("requestId", UUID.randomUUID());
        dataMap.put("xmmc", data.getProjectName());
        dataMap.put("ljlb", data.getLjlb());
        //原材料外径
        dataMap.put("outside_diameter", null);
        if (StringUtils.isNotEmpty(data.getDiameter())) {
            dataMap.put("outside_diameter", Double.valueOf(data.getDiameter()));
        }
        //原材料壁厚
        dataMap.put("wall_thickness", null);
        if (StringUtils.isNotEmpty(data.getWallthick())) {
            dataMap.put("wall_thickness", Double.valueOf(data.getWallthick()));
        }
        //原材料长度
        dataMap.put("material_length", null);
        if (StringUtils.isNotEmpty(data.getMomlength())) {
            dataMap.put("material_length", Double.valueOf(data.getMomlength()));
        }
        //原材料数量
        dataMap.put("material_number", null);
        if (StringUtils.isNotEmpty(data.getMomnumber())) {
            dataMap.put("material_number", Integer.valueOf(data.getMomnumber()));
        }
        //原材料总长度
        dataMap.put("material_length_total", null);
        if (StringUtils.isNotEmpty(data.getMomlength()) && StringUtils.isNotEmpty(data.getMomnumber())) {
            //长管 大管
            dataMap.put("material_length_total", Double.valueOf(data.getMomlength()) * Double.valueOf(data.getMomnumber()));
            //短管
            dataMap.put("material_length_total", Double.valueOf(data.getLen()) * Double.valueOf(data.getMomnumber()));
        }
        //切法id
        dataMap.put("cutting_id", data.getCuttingwayid());
        //切法明细
        Map<String, Object> cuttingdetailsMap = new HashMap();
        //余量
        cuttingdetailsMap.put("margin", null);
        if (StringUtils.isNotEmpty(data.getMomstockdemand())) {
            cuttingdetailsMap.put("margin", Double.valueOf(data.getMomstockdemand()));
        }
        //余料
        cuttingdetailsMap.put("surplus_material", null);
        if (StringUtils.isNotEmpty(data.getMomstocklength())) {
            cuttingdetailsMap.put("surplus_material", Double.valueOf(data.getMomstocklength()));
        }
        //明细详情
        List<Map<String, Object>> lengthList = new ArrayList<>();
        if (StringUtils.isNotEmpty(data.getMompipesection())) {
            String[] lengthes = data.getMompipesection().split(",");

            int i = 1;
            for (String length : lengthes) {
                Map<String, Object> lengthMap = new HashMap();
                lengthMap.put("长度" + i, Double.valueOf(length));
                lengthList.add(lengthMap);
                i++;
            }
        }
        cuttingdetailsMap.put("cutting_details", lengthList);
        dataMap.put("cutting_details", cuttingdetailsMap);

        List<Map<String, Object>> componentOrderMapList = new LinkedList<>();
        //按工单分组
        Map<String, List<ProductionPlan>> componentOrderGroupByMap = groupByList.stream().collect(Collectors.groupingBy
                (o -> o.getBatchcomponentorderid() + o.getProductionlineid() + o.getPlandate() + o.getMomclassesname() + o.getGroupno() + o.getSequenceno() + o.getRawmaterial()));
        //工单信息  List
        for (String componentorderid : componentOrderGroupByMap.keySet()) {
            taskOrderParam(componentOrderMapList, componentOrderGroupByMap, componentorderid);
        }
        componentOrderMapList.sort(
                Comparator.comparing((Map p) -> (String) p.get("plan_time"), Comparator.nullsLast(Collator.getInstance(Locale.CHINA)))
                        .thenComparing((Map p) -> (String) (p.get("group_no")), Comparator.nullsLast(Collator.getInstance(Locale.CHINA)))
                        .thenComparing((Map p) -> (String) (p.get("classes")), Comparator.nullsLast(Collator.getInstance(Locale.CHINA)))
        );

        dataMap.put("task_details", componentOrderMapList);
        dataList.add(dataMap);
    }

    private void taskOrderParam(List<Map<String, Object>> componentOrderMapList, Map<String, List<ProductionPlan>> componentOrderGroupByMap, String componentorderid) {
        List<ProductionPlan> componentOrderList = componentOrderGroupByMap.get(componentorderid);
        ProductionPlan componentOrder = componentOrderList.get(0);
        //工单
        Map<String, Object> componentOrderMap = new HashMap<>();
        //新增参数
        componentOrderMap.put("jglb", false);
        componentOrderMap.put("sfma", true);

        componentOrderMap.put("sfdj", componentOrderList.stream().filter(productionPlan -> "倒角".equals(productionPlan.getProcessname())).count() > 0);
        componentOrderMap.put("sfwg", componentOrderList.stream().filter(productionPlan -> "弯管".equals(productionPlan.getProcessname())).count() > 0);
        componentOrderMap.put("sfsk", componentOrderList.stream().filter(productionPlan -> "收口".equals(productionPlan.getProcessname())).count() > 0);
        componentOrderMap.put("sfdk", componentOrderList.stream().filter(productionPlan -> "DK".equals(productionPlan.getProcessname())).count() > 0);

        componentOrderMap.put("wlbm", componentOrder.getComponentdrawingnumber() + "A");
        //零件分批订单id
        componentOrderMap.put("task_id", componentOrder.getBatchcomponentorderid());
        //零件图号
        componentOrderMap.put("part_drawing_no", componentOrder.getComponentdrawingnumber());
        //落料长度
        componentOrderMap.put("length", null);
        if (StringUtils.isNotEmpty(componentOrder.getLen())) {
            componentOrderMap.put("length", Double.valueOf(componentOrder.getLen()));
        }
        //派工数量
        componentOrderMap.put("number", componentOrder.getDispatchnumber());
        //产线
        componentOrderMap.put("line", componentOrder.getProductionlineid());
        //计划时间
        componentOrderMap.put("plan_time", componentOrder.getPlandate());
        //班次
        componentOrderMap.put("classes", componentOrder.getMomclassesname());
        //分组号
        componentOrderMap.put("group_no", componentOrder.getGroupno());
        //顺序号
        componentOrderMap.put("sequence_no", componentOrder.getSequenceno());
        //工号
        componentOrderMap.put("part_no", componentOrder.getJobnumber());
        //部件图号
        componentOrderMap.put("component_no", componentOrder.getPartsdrawingnumber());
        //切法ID
        componentOrderMap.put("cutting_id", componentOrder.getCuttingwayid());
        //是否是原材料
        componentOrderMap.put("rawmaterial", componentOrder.getRawmaterial());
        List<Map<String, Object>> orderDetailList = new ArrayList<>();
        //循环List设置派工单明细信息
        for (ProductionPlan orderDetail : componentOrderList) {
            machiningParam(orderDetailList, orderDetail);
        }
        componentOrderMap.put("task_order", orderDetailList);

        boolean isExtended = "否".equals(componentOrder.getIsExtended()) ? true : false;
        componentOrderMap.put("sfmd", isExtended);
        componentOrderMap.put("sfdb", isExtended);
        componentOrderMapList.add(componentOrderMap);
    }

    private void machiningParam(List<Map<String, Object>> orderDetailList, ProductionPlan orderDetail) {
        Map<String, Object> orderDetailMap = new HashMap();
        orderDetailMap.put("order_id", orderDetail.getId());
        orderDetailMap.put("processes", orderDetail.getProcessname());
        List<Map<String, Object>> machiningMaps = new ArrayList<>();
        //根据不同工序设置machining
        String processname = orderDetail.getProcessname();
        String gybz = orderDetail.getGybz();
        if (StringUtils.isNotEmpty(processname)) {
            if (orderDetail.getProcessname().contains("切管")) {
                Map<String, Object> machiningMap = new HashMap();
                machiningMap.put("材质", orderDetail.getMrl());
                machiningMap.put("规格", orderDetail.getPlmguige());
                machiningMap.put("壁厚", null);
                if (StringUtils.isNotEmpty(orderDetail.getWallthick())) {
                    machiningMap.put("壁厚", Double.valueOf(orderDetail.getWallthick()));
                }
                machiningMaps.add(machiningMap);
            } else if (orderDetail.getProcessname().contains("倒角")) {

                /**
                 *
                 * 1，长管用DG3284，
                 * 2，短管正常零件图号的用DG3284,
                 * 3， 特殊零件图号TG和DG开头的图号我们就取对应的零件图号上的坡口形式，
                 * 4，无图的取DG2501
                 */
                String componentdrawingnumber = orderDetail.getComponentdrawingnumber();
                Map<String, Object> machiningMap = new HashMap();
                String momlinename = orderDetail.getMomlinename();
                String jxpkxs = "";
                if (momlinename.contains("长管") || (momlinename.contains("短管") && !componentdrawingnumber.equals("无图") && !(componentdrawingnumber.startsWith("TG") || componentdrawingnumber.startsWith("DG")))) {
                    jxpkxs = "DG3284";
                } else {
                    if (StringUtils.isNotBlank(componentdrawingnumber)) {
                        if (componentdrawingnumber.startsWith("TG") || componentdrawingnumber.startsWith("DG")) {
                            jxpkxs = componentdrawingnumber;
                        } else if(componentdrawingnumber.equals("无图")) {
                            jxpkxs = "DG2501";
                        }
                    }
                }
//                jxpkxs = StringUtils.isEmpty(momlinename) ? "暂无数据来源" : momlinename.contains("长管") ? "DG3284" : momlinename.contains("短管") ? "DG2501" : "/";
                machiningMap.put("集箱端坡口型式", jxpkxs);
                machiningMap.put("集箱端坡口角度", 45);

                machiningMap.put("V型台阶h2", "1mm");
                machiningMap.put("角度a", 17);
                machiningMaps.add(machiningMap);
            } else if (orderDetail.getProcessname().contains("弯管")) {

//                machiningMap.put("弯管半径", orderDetail.getBendRadius());
//                machiningMap.put("是否空间弯", false);
//                machiningMap.put("弯头数量", orderDetail.getBendNumber());
//                machiningMap.put("弯管参数ID", "暂无数据来源");
//                machiningMap.put("起弯点", "");

                setWgMachining(orderDetail, machiningMaps);
            } else if (orderDetail.getProcessname().contains("收口")) {


                Map<String, Object> machiningMap = new HashMap();
                machiningMap.put("工地端加工方式", "暂无数据来源");
                machiningMaps.add(machiningMap);
            } else if (orderDetail.getProcessname().contains("DK")) {
                Map<String, Object> machiningMap = new HashMap();
                machiningMap.put("内孔高度", (new BigDecimal(StringUtils.isNotEmpty(orderDetail.getDiameter()) ? orderDetail.getDiameter() : "0").subtract(new BigDecimal(StringUtils.isNotEmpty(orderDetail.getWallthick()) ? orderDetail.getWallthick() : "0").multiply(new BigDecimal("2")))).setScale(3));
                machiningMap.put("内孔长度L1", gybz);
                machiningMap.put("DK台阶h2", "1mm");
                machiningMap.put("外径角度a1", 12);
                machiningMap.put("内孔角度a2", gybz);
                machiningMap.put("DK值", "");

                machiningMap.put("工地端内壁DK", "暂无数据来源");
                machiningMap.put("集箱端内壁Dk", "暂无数据来源");
                machiningMaps.add(machiningMap);
            }
        }
        orderDetailMap.put("machining", machiningMaps);
        orderDetailList.add(orderDetailMap);
    }

    public void setWgMachining(ProductionPlan orderDetail, List<Map<String, Object>> machiningMaps) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLLJJPLWGJLB.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(getEntityFilter(Arrays.asList("MOMPARTPLANID", "MOMCOMPDRAWINGNO"), Arrays.asList(orderDetail.getPartplanorderid(), orderDetail.getComponentdrawingnumber())));
        if (entityDataList != null && !entityDataList.isEmpty()) {
            for (IEntityData entityData : entityDataList) {
                Map<String, Object> machiningMap = new HashMap<>();
                machiningMap.put("弯曲半径", entityData.getValue("MomCLR"));
                machiningMap.put("零件图号", entityData.getValue("MomCompDrawingNo"));
                machiningMap.put("弯数", entityData.getValue("MomBendNumber"));
                machiningMap.put("直管段", entityData.getValue("MomStraightLength"));
                machiningMap.put("转角", entityData.getValue("MomCorner"));
                machiningMap.put("曲角", entityData.getValue("MomCurvedAngle"));
                machiningMap.put("管外径", entityData.getValue("MomOuterDiameter"));
                machiningMap.put("尾料长", entityData.getValue("MomTailLength"));
                machiningMap.put("管长", entityData.getValue("MomPipeLength"));
                machiningMap.put("材质", entityData.getValue("MomPipeMaterial"));
                machiningMap.put("壁厚", entityData.getValue("MomWallThickness"));
                machiningMaps.add(machiningMap);
            }

        }
    }

    protected EntityFilter getEntityFilter(List<String> fields, List<String> values) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                String value = values.get(i);
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(0, field, ExpressCompareType.Equal, value, 0, ExpressRelationType.And, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(0, field, ExpressCompareType.Equal, value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected IStandardLcp getLcp(String nameSpace) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(nameSpace);
        return lcp;
    }

    public void executeRequest(List<Map<String, Object>> req) throws RuntimeException {
        Map<String, String> headers = createHeaders();
        HttpClientUtils.post(getUrlByCode(urlCode), headers, req);
    }

    public String getUrlByCode(String urlCode) {
        String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
        List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
        }, new IDbParameter[]{getBqlExecuter().makeInParam("code", urlCode)});
        if (resultList.size() == 1) {
            InterfaceConfig interfaceConfig = resultList.get(0);
            return interfaceConfig.getHost() + interfaceConfig.getUri();
        } else {
            throw new RuntimeException("通过urlCode[" + urlCode + "],查询第三方接口配置出错!");
        }
    }

    private Map<String, String> createHeaders() {
        Map<String, String> headers = new HashMap<>();
        long timestamp = new Date().getTime() / 1000L;
        String accessToken = SM3Utils2.encrypt(appKey + account + appSecret + timestamp);
        headers.put("Content-Type", "application/json");
        headers.put("X-App-Key", appKey);
        headers.put("X-Access-Token", accessToken);
        headers.put("X-Account", account);
        headers.put("X-Timestamp", String.valueOf(timestamp));
        headers.put("ClientId", ClientId);
        headers.put("OperationCode", OperationCode);
        return headers;
    }

    public Date getDate(int addDays) {
        LocalDate localDate = LocalDate.now();
        localDate = localDate.plusDays(addDays);
        ZoneId zoneId = ZoneId.systemDefault();
        Date date = Date.from(localDate.atStartOfDay().atZone(zoneId).toInstant());
        return date;
    }
}
