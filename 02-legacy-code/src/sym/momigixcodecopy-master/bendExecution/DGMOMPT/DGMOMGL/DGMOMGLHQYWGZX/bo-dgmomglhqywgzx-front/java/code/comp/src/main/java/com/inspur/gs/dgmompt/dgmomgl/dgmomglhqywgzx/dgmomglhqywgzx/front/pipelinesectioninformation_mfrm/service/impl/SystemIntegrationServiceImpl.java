package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.vo.ResultFeedback;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.SystemIntegrationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.LcpUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo.GDHGYSJVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.DateConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.commons.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @Date 2023:10:23 17:43:25
 **/
@Service
public class SystemIntegrationServiceImpl extends BaseServiceImpl implements SystemIntegrationService {

    private static final String SLOTNUMBER_URL = "http://10.81.132.3:9292/com.dec.mfg.mdc.103.Slotnumber";
    private static final String UPDATE_HC_RESULT_SQL = "update DGMOMPTDGMOMGLSYMWTQDFK\n" +
            "set version = sysdate,\n" +
            "    processingTime=TO_DATE('%s', 'YYYY-MM-DD HH24:MI:SS'),\n" +
            "    handlingSuggestions='%s',\n" +
            "    ProcessingResults='%s',\n" +
            "    ChangeOrderNumber='%s',\n" +
            "    handlingNotes='%s',\n" +
            "    Department='%s',\n" +
            "    PersonResponsible='%s',\n" +
            "    ProcessingStatus='%s'\n" +
            "where MomProblemNumber = '%s'";

    private static final String GET_JCJH_ID_BY_UUID_SQL =
            "SELECT ID, " +
                    "       SUM(MOMPLANQUANTITY) OVER (PARTITION BY MOMBATNO) AS MOMPLANQUANTITY " +
                    "FROM DGMOMPTDGMOMGLLJSCZXJCBJH " +
                    "WHERE MOMDATASTATE = 0 " +
                    "  AND MOMBATNO = '%s'";

    private static final int SINGLE_MAX = 9;
    private static final int DOUBLE_MAX = 8;

    /**
     * 根据部件图号获取工号
     *
     * @param partPlanDrawing
     * @return
     */
    @Override
    public JSONObject queryJobNumberByPartDrawingNumber(String partPlanDrawing) {
        JSONObject res = new JSONObject();
        res.put("code", 200);
        res.put("content", "操作成功");
        res.put("error", null);
        res.put("exception", null);
        res.put("redirect", null);
        res.put("status", 200);
        res.put("type", null);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<String> refIds = Collections.singletonList(EntityIdEnum.SCGLMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = " SELECT " +
                    " MOMJOBNUMBER " +
                    " FROM " +
                    " DGMOMPTDGMOMGLCLFSCGL " +
                    " WHERE " +
                    " MOMPARTSDRAWINGNUMBER like '%" + partPlanDrawing.substring(0, partPlanDrawing.length() - 2) + "%' " +
                    " AND HASDELETED = '0'";
            List<JobNumberDto> result = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<JobNumberDto>() {
            });
            List<String> list = new ArrayList<>();
            result.forEach(e -> list.add(e.getMOMJOBNUMBER()));
            res.put("data", list);
        } catch (Exception e) {
            e.printStackTrace();
            res.put("error", e.getLocalizedMessage());
            res.put("code", 500);
            res.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return res;
    }

    /**
     * 根据部件图号查询部件的零件清单
     *
     * @param drawing
     * @return
     */
    @Override
    public JSONObject findComponentByPartDrawingNew(String drawing) {
        JSONObject res = new JSONObject();
        res.put("code", 200);
        res.put("msg", "操作成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String bbSql = getLatestBBSql(drawing);
            List<PartListDto> list = getBqlExecuter().executeSelectStatement(bbSql, new BaseConvertToList<PartListDto>() {
            });
            String SSBJBB = list.get(0).getSSBJBB();
            String mainSql = getMainSql(drawing, SSBJBB);
            List<PartListDto> result = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<PartListDto>() {
            });
            if (result == null || result.isEmpty()) {
                throw new Exception("没有找到零件清单");
            }
            //部件
            Map<String, Map> bjMap = new LinkedHashMap<>();
            //管屏
            Map<String, Map> gpMap = new LinkedHashMap<>();
            //管屏List
            List<PartListDto> gpList = new ArrayList<>();
            for (int i = 0; i < result.size(); i++) {
                if (!result.get(i).getSEQNO().contains("/") && !result.get(i).getSEQNO().contains("-") && !result.get(i).getSEQNO().equals("0")) {
                    gpList.add(result.get(i));
                }
            }
            for (int n = 0; n < gpList.size(); n++) {
                //RegionList
                Map<String, Map> RegionListMap = new LinkedHashMap<>();
                //管圈List
                List<PartListDto> gqList = new ArrayList<>();
                for (int i = 0; i < result.size(); i++) {
                    if (result.get(i).getSEQNO().contains("/") && result.get(i).getSEQNO().split("/")[0].equals(gpList.get(n).getSEQNO()) && !result.get(i).getSEQNO().contains("-")) {
                        gqList.add(result.get(i));
                    }
                }
                //管圈
                Map<String, Map> gqMap = new LinkedHashMap<>();
                //管圈
                for (int i = 0; i < gqList.size(); i++) {
                    Map<String, Map> gdMap = new LinkedHashMap<>();
                    String oneNo = gqList.get(i).getSEQNO();
                    for (PartListDto partListDto : result) {
                        Map<String, Object> infoMap = new LinkedHashMap<>();
                        String twoNo = partListDto.getSEQNO();
                        if (partListDto.getLJLB() != null && twoNo.indexOf("-") > 0 && !twoNo.equals(oneNo) && twoNo.substring(0, twoNo.indexOf("-")).equals(oneNo) && twoNo.chars().filter(e -> e == '-').count() == 1) {
                            infoMap.put("L", partListDto.getLEN());
                            infoMap.put("M", partListDto.getMRL());
                            infoMap.put("S", "φ" + partListDto.getDIAMETER() + "×" + partListDto.getWALLTHICK());
                            if (partListDto.getWALLTHICK() == null || partListDto.getDIAMETER() == null) {
                                infoMap.put("S", "");
                            }
                            infoMap.put("Region", new ArrayList());
                            gdMap.put(partListDto.getCOMPCODE(), infoMap);
                        }
                    }
                    if (gqList.get(i).getLJLB().contains("附件")) {
                        gqMap.put(gqList.get(i).getDRAWING() + "_acs" + "[" + gqList.get(i).getSEQNO() + "]", new LinkedHashMap<>());
                    } else {
                        gqMap.put(gqList.get(i).getDRAWING() + "[" + gqList.get(i).getSEQNO() + "]", gdMap);
                    }
                    RegionListMap.put("RegionList", gqMap);
                    gpMap.put(gpList.get(n).getDRAWING(), RegionListMap);
                }
            }
            bjMap.put(result.get(0).getDRAWING() + "-" + result.get(0).getMOMVERSION(), gpMap);
            res.put("data", bjMap);
        } catch (Exception e) {
            res.put("data", "");
            res.put("msg", e.getLocalizedMessage());
            res.put("code", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return res;
    }

    private String getMainSql(String drawing, String ssbjbb) {
        String sb = "  SELECT ID," +
                " SEQNO, " +
                " DRAWING, " +
                " COMPCODE, " +
                " LEN, " +
                " MRL, " +
                " WALLTHICK, " +
                " DIAMETER, " +
                " LJLB, " +
                " SSBJBB MOMVERSION, " +
                " UNWELDABLEAREA  " +
                "FROM " +
                " DGMOMPTDGFGMCOMPONENT  " +
                " WHERE  " +
                " SSBJGUID IN (  " +
                " SELECT  " +
                "  SSBJGUID   " +
                " FROM  " +
                "  DGMOMPTDGFGMCOMPONENT   " +
                " WHERE  " +
                "  DRAWING = '" + drawing + "'   " +
                "  AND SSBJBB = '" + ssbjbb + "'  " +
                " )   " +
                " AND (LJLB NOT LIKE '%连接管%'" +
                " AND LJLB NOT LIKE '%管件%' " +
                " OR SEQNO = '0'  )" +
                "ORDER BY  " +
                " ZJLXH ";
        return sb;
    }

    private String getLatestBBSql(String drawing) {
        String sb = " SELECT " +
                "  SSBJBB " +
                " FROM   " +
                "  DGMOMPTDGFGMCOMPONENT  " +
                " WHERE   " +
                "  DRAWING = '" + drawing + "' " +
//                "  AND ROWNUM = 1 " +
                " ORDER BY " +
                "  SSBJBB DESC ";
        return sb;
    }

    /**
     * 不可拼接区域回传,弯管信息回传
     *
     * @param jsonObject
     * @return
     */
    @Override
    public JSONObject returningNonSplicingAreas(JSONObject jsonObject) {
        JSONObject res = new JSONObject();
        res.put("code", 200);
        res.put("msg", "操作成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<String> refIds = Collections.singletonList(EntityIdEnum.LJQDMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            Set<String> strings = jsonObject.keySet();
            int count = 0;
            for (String bjKey : strings) {
                //部件key
                String s = bjKey.split("-")[0];
                String version = bjKey.split("-")[1];
                JSONObject bjData = jsonObject.getJSONObject(bjKey);
                String mainSql = getMainSql(s, version);
                //当前部件下的所有数据
                List<PartListDto> allData = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<PartListDto>() {
                });
                if (allData.size() == 0) {
                    res.put("msg", version + "版本部件下不存在相关数据，请核对！" + s + "  查询sql：" + mainSql);
                    res.put("code", 500);
                    return res;
                }
                //管屏keys
                Set<String> gpKeys = bjData.keySet();
                for (String gpKey : gpKeys) {
                    JSONObject gpData = bjData.getJSONObject(gpKey);
                    //当前管屏数据
                    List<PartListDto> collect = allData.stream().filter(e -> e.getDRAWING().equals(gpKey)).collect(Collectors.toList());
                    if (CollectionUtils.isEmpty(collect)) {
                        continue;
                    }
                    PartListDto gpInfo = allData.stream().filter(e -> e.getDRAWING().equals(gpKey)).collect(Collectors.toList()).get(0);
                    //内容区域
                    JSONObject regionData = gpData.getJSONObject("RegionList");
                    String getSeqNoSql = getSeqNo(s, version);
                    List<PartListDto> seqNoList = getBqlExecuter().executeSelectStatement(getSeqNoSql, refIds, new BaseConvertToList<PartListDto>() {
                    });
                    if (gpData.getJSONArray("List") == null) {
                        throw new Exception("未返回内外圈顺序！");
                    }
                    List<String> list = gpData.getJSONArray("List").toJavaList(String.class);
                    list = list.stream().map(e -> e.substring(e.indexOf("[") + 1, e.indexOf("]")))
                            .collect(Collectors.toList());
                    Collections.reverse(list);
                    for (int i = 0; i < list.size(); i++) {
                        for (PartListDto seqNo : seqNoList) {
                            if (list.get(i).equals(seqNo.getSEQNO())) {
                                String updateUDA5C = updateUDA8(seqNo.getID(), String.valueOf(i + 1));
                                getBqlExecuter().executeBqlStatement(updateUDA5C, refIds);
                            }
                        }
                    }
                    Set<String> gqKeys = regionData.keySet();
                    for (String gqKey : gqKeys) {
                        //管圈
                        List<PartListDto> partListDtos = allData.stream().filter(e -> e.getSEQNO().startsWith(gpInfo.getSEQNO()) && e.getSEQNO().contains("/")
                                && e.getSEQNO().equals(gqKey.split("\\[")[1].split("\\]")[0])
                                && !e.getSEQNO().contains("-") && e.getDRAWING().equals(gqKey.contains("acs") ? gqKey.split("_")[0] : gqKey.split("\\[")[0])).collect(Collectors.toList());
                        if (!CollectionUtils.isEmpty(partListDtos)) {
                            PartListDto gqInfo = partListDtos.get(0);
                            JSONObject gqData = regionData.getJSONObject(gqKey);
                            if (gqData == null || CollectionUtils.isEmpty(gqData)) {
                                continue;
                            }
                            Set<String> gdKeys = gqData.keySet();
                            for (String gdKey : gdKeys) {
                                JSONObject gdData = gqData.getJSONObject(gdKey);
                                if (gdData == null || gdData.size() == 0) {
                                    continue;
                                }
                                JSONArray region = gdData.getJSONArray("Region");
                                JSONArray bendRegion = gdData.getJSONArray("BendRegion");
                                if (region == null && bendRegion == null) {
                                    continue;
                                }
                                //长度
                                Object str = gdData.get("L");
                                List<PartListDto> gdList = allData.stream().filter(e -> e.getSEQNO().indexOf("-") > 0
                                        && e.getSEQNO().startsWith(gqInfo.getSEQNO())
                                        && e.getSEQNO().substring(0, e.getSEQNO().indexOf("-")).equals(gqInfo.getSEQNO())).collect(Collectors.toList());
                                if (CollectionUtils.isEmpty(gdList)) {
                                    continue;
                                }
                                String result = "";
                                for (int i = 0; i < region.size(); i++) {
                                    result = result + region.get(i).toString() + ",";
                                }
                                String updateSql = "";
                                for (PartListDto gdInfo : gdList) {
                                    if (gdInfo.getCOMPCODE().equals(gdKey)) {
                                        if (result.length() > 0 && bendRegion != null && bendRegion.size() > 0) {
                                            updateSql = " UPDATE DGMOMPTDGFGMCOMPONENT SET UNWELDABLEAREA = '" + result.substring(0, result.length() - 1) + "',BENDREGION = '" + bendRegion.toString().substring(1, bendRegion.toString().length() - 1) + "' WHERE ID = '" + gdInfo.getID() + "'";
                                        }
                                        if (result.length() > 0 && bendRegion.size() == 0) {
                                            updateSql = " UPDATE DGMOMPTDGFGMCOMPONENT SET UNWELDABLEAREA = '" + result.substring(0, result.length() - 1) + "' WHERE ID = '" + gdInfo.getID() + "'";
                                        }
                                        if (result.length() == 0 && bendRegion.size() > 0) {
                                            updateSql = " UPDATE DGMOMPTDGFGMCOMPONENT SET BENDREGION = '" + bendRegion.toString().substring(1, bendRegion.toString().length() - 1) + "' WHERE ID = '" + gdInfo.getID() + "'";
                                        }
                                        if (updateSql.length() != 0) {
                                            count = count + getBqlExecuter().executeBqlStatement(updateSql, refIds);
                                        }
                                        if (str != null && !"".equals(str)) {
                                            //原始长度
                                            String originalLength = countOriginalLength(str.toString(), bendRegion);
                                            String originalLengthSql = " UPDATE DGMOMPTDGFGMCOMPONENT SET LEN = '" + originalLength + "',UDA2C = '" + str + "' WHERE ID = '" + gdInfo.getID() + "'";
                                            getBqlExecuter().executeBqlStatement(originalLengthSql, refIds);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            tran.commit();
            res.put("data", "修改了" + count + "行");
        } catch (Throwable e) {
            //异常时数据回滚
            tran.rollback();
            res.put("msg", e.getLocalizedMessage());
            res.put("code", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return res;
    }

    /**
     * 查看下发集控任务json
     * extensionPlanId:接长计划id
     *
     * @param extensionPlanId
     * @return
     */
    @Override
    public JSONObject getAutomaticAssemblyWeldingLineJson(String extensionPlanId) {
        JSONObject res = new JSONObject();
        if (extensionPlanId == null) {
            res.put("data", null);
            res.put("status", 500);
            res.put("info", "接长计划id不能为空！");
            return res;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String getJCJHIDByUUIDSql = String.format(GET_JCJH_ID_BY_UUID_SQL, extensionPlanId);
            List<AutomaticAssemblyWeldingLine> jcjhList = getBqlExecuter().executeSelectStatement(getJCJHIDByUUIDSql, new BaseConvertToList<AutomaticAssemblyWeldingLine>() {
            });
            if (CollectionUtils.isEmpty(jcjhList)) {
                res.put("data", null);
                res.put("status", 500);
                res.put("info", "接长计划id不能为空！");
                return res;
            }
            String planId = jcjhList.get(0).getID();
            BigDecimal momplanquantity = jcjhList.get(0).getMOMPLANQUANTITY();
            String mainSql = getAutomaticAssemblyWeldingLineMainSql(planId);
            List<AutomaticAssemblyWeldingLine> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<AutomaticAssemblyWeldingLine>() {
            });
            String childSql = getAutomaticAssemblyWeldingLineChildSql(planId);
            List<ConnectionArray> childDataList = getBqlExecuter().executeSelectStatement(childSql, new BaseConvertToList<ConnectionArray>() {
            });
            if (CollectionUtils.isEmpty(mainDataList)) {
                res.put("data", null);
                res.put("status", 500);
                res.put("info", planId + "接长计划数据不存在！");
                return res;
            }
            AutomaticAssemblyWeldingLine mainData = mainDataList.get(0);
            String getljpfSql = getLJPFByJCBJHId(mainData.getMOMSPELLINGID());
            List<LJPFDto> ljpfList = getBqlExecuter().executeSelectStatement(getljpfSql, new BaseConvertToList<LJPFDto>() {
            });
            String formatResultsStr = "";
            if (!CollectionUtils.isEmpty(ljpfList)) {
                formatResultsStr = formatResults(ljpfList);
            }
            HashMap<String, Object> map = new HashMap<>();
            //接长计划ID（唯一标识）
            map.put("plan_id", extensionPlanId);
            //产线ID
            map.put("Line_id", mainData.getMOMPRODUCTIONLINESID());
            //生产任务分批ID（管圈）
            map.put("Taskid", mainData.getMOMBATCHPRODUCTIONORDERID());
            //工号
            map.put("Part_no", mainData.getJOBNUMBER());
            String getPartNumberByPljlbIdSql = getPartNumberByPljlbIdSql(planId);
            Object o = getBqlExecuter().executeScalar(getPartNumberByPljlbIdSql);
            //部件图号
            map.put("Part_drawing_no", o);
            map.put("planPartDrawingNo", mainData.getPARTSDRAWINGNUMBER());
            //零件图号
            map.put("DrawingNum", mainData.getCOMPONENTDRAWINGNUMBER());
            //长度
            map.put("Length", mainData.getMOMLENGTH());
            //管圈数量
            map.put("Num", momplanquantity);
            //计划开始日期
            map.put("Plan_start_date", mainData.getMOMPLANSTARTTIME());
            //计划结束日期
            map.put("Plan_end_date", mainData.getMOMPLANENDTIME());
            //计划班次
            map.put("classes", mainData.getMOMCLASSESNAME());
            //任务顺序
            map.put("WeldSequence", mainData.getSEQUENCENO());
            //开始时间
            map.put("StartTime", mainData.getBEGINDATE());
            //结束时间
            map.put("EndTime", mainData.getENDDATE());
            //派工单明细表ID
            map.put("order_id", mainData.getMOMDISPATCHINGDETAILORDERID());
            map.put("SplicingFun", formatResultsStr);
        /*    if (CollectionUtils.isEmpty(childDataList)) {
                List<Object> splicingList = new ArrayList();
                if (childDataList.get(0).getMOMISSTANDARDEND() != null && childDataList.get(0).getMOMISSTANDARDEND().equals("1") && childDataList.get(0).getMOMSERIALNUMBER().equals("1") ) {
                    for (int i = 0; i < childDataList.size(); i++) {
                        childDataList = childDataList.stream().sorted(Comparator.comparing(ConnectionArray::getMOMSERIALNUMBER).reversed()).collect(Collectors.toList());
                        ConnectionArray data = childDataList.get(i);
                        Map<String, Object> childMap = new HashMap<>();
                        //管段分批ID（拼接绑定）
                        childMap.put("Task_id", mainData.getMOMBATCHPRODUCTIONORDERID());
                        //管段号（1段、2段、3段）
                        if (i == childDataList.size() - 1) {
                            childMap.put("PipeSegNum", childDataList.get(0).getMOMSERIALNUMBER());
                        } else if (i == 0) {
                            childMap.put("PipeSegNum", childDataList.get(childDataList.size() - 1).getMOMSERIALNUMBER());
                        } else {
                            childMap.put("PipeSegNum", data.getMOMSERIALNUMBER());
                        }
                        //1段
                        if (childDataList.size() == 1) {
                            childMap.put("PipeSegNum", data.getMOMSERIALNUMBER());
                        } else if (childDataList.size() == 2 && i == childDataList.size() - 1) {
                            childMap.put("PipeSegNum", childDataList.get(0).getMOMSERIALNUMBER());
                        } else if (childDataList.size() == 3 && i == 0) {
                            childMap.put("PipeSegNum", childDataList.get(childDataList.size() - 1).getMOMSERIALNUMBER());
                        }
                        BigDecimal momlength = data.getMOMLENGTH();
                        //是否长管(0是1否0否1是)
                        childMap.put("isLong", momlength.intValue() > 1200 ? 1 : 0);
                        childMap.put("length", data.getMOMLENGTH());
                        //材质；
                        String momspecifications = data.getMOMSPECIFICATION();
                        if (momspecifications == null || momspecifications.equals("")) {
                            //材料壁厚(mm)
                            childMap.put("Wall_thickness", 0.0);
                            //外径(mm)
                            childMap.put("outside_diameter", 0.0);
                        } else {
                            if (momspecifications.contains("×")) {
                                momspecifications = momspecifications.replace("φ", "");
                                //材料直径(mm)
                                childMap.put("outside_diameter", new BigDecimal(momspecifications.split("×")[0] + "").doubleValue());
                                //外径(mm)
                                childMap.put("Wall_thickness", new BigDecimal(momspecifications.split("×")[1] + "").doubleValue());
                            }
                        }
                        //原材料材质
                        childMap.put("materia_quality", data.getMOMMATERIAL());
                        //1#坡口形式（0 不坡口，1U 型坡口，2V 型坡口，3V 型+内镗）
                        if (data.getMOMLEFTCHAMFER() != null && data.getMOMLEFTCHAMFER().contains("U")) {
                            childMap.put("broove_1", 1);
                        } else if (data.getMOMLEFTCHAMFER() != null && data.getMOMLEFTCHAMFER().contains("V")) {
                            childMap.put("broove_1", 2);
                        } else {
                            childMap.put("broove_1", 0);
                        }
                        //2#坡口形式（0 不坡口，1U 型坡口，2V 型坡口，3V 型+内镗）
                        if (data.getMOMRIGHTCHAMFER() != null && data.getMOMRIGHTCHAMFER().contains("U")) {
                            childMap.put("broove_2", 1);
                        } else if (data.getMOMRIGHTCHAMFER() != null && data.getMOMRIGHTCHAMFER().contains("V")) {
                            childMap.put("broove_2", 2);
                        } else {
                            childMap.put("broove_2", 0);
                        }
                        childMap.put("DK_1", "");
                        childMap.put("DK_2", "");
                        childMap.put("polish_1", "");
                        childMap.put("polish_2", "");
                        splicingList.add(childMap);
                    }
                } else {
                    for (int i = 0; i < childDataList.size(); i++) {
                        ConnectionArray data = childDataList.get(i);
                        Map<String, Object> childMap = new HashMap<>();
                        //管段分批ID（拼接绑定）
                        childMap.put("Task_id", mainData.getMOMBATCHPRODUCTIONORDERID());
                        childMap.put("PipeSegNum", data.getMOMSERIALNUMBER());
                        BigDecimal momlength = data.getMOMLENGTH();
                        //是否长管(0是1否0否1是)
                        childMap.put("isLong", momlength.intValue() > 1200 ? 1 : 0);
                        childMap.put("length", data.getMOMLENGTH());
                        //材质；
                        String momspecifications = data.getMOMSPECIFICATION();
                        if (momspecifications == null || momspecifications.equals("")) {
                            //材料壁厚(mm)
                            childMap.put("Wall_thickness", 0.0);
                            //外径(mm)
                            childMap.put("outside_diameter", 0.0);
                        } else {
                            if (momspecifications.contains("×")) {
                                momspecifications = momspecifications.replace("φ", "");
                                //材料直径(mm)
                                childMap.put("outside_diameter", new BigDecimal(momspecifications.split("×")[0] + "").doubleValue());
                                //外径(mm)
                                childMap.put("Wall_thickness", new BigDecimal(momspecifications.split("×")[1] + "").doubleValue());
                            }
                        }
                        //原材料材质
                        childMap.put("materia_quality", data.getMOMMATERIAL());
                        //1#坡口形式（0 不坡口，1U 型坡口，2V 型坡口，3V 型+内镗）
                        if (data.getMOMLEFTCHAMFER() != null && data.getMOMLEFTCHAMFER().contains("U")) {
                            childMap.put("broove_1", 1);
                        } else if (data.getMOMLEFTCHAMFER() != null && data.getMOMLEFTCHAMFER().contains("V")) {
                            childMap.put("broove_1", 2);
                        } else {
                            childMap.put("broove_1", 0);
                        }
                        //2#坡口形式（0 不坡口，1U 型坡口，2V 型坡口，3V 型+内镗）
                        if (data.getMOMRIGHTCHAMFER() != null && data.getMOMRIGHTCHAMFER().contains("U")) {
                            childMap.put("broove_2", 1);
                        } else if (data.getMOMRIGHTCHAMFER() != null && data.getMOMRIGHTCHAMFER().contains("V")) {
                            childMap.put("broove_2", 2);
                        } else {
                            childMap.put("broove_2", 0);
                        }
                        childMap.put("DK_1", "");
                        childMap.put("DK_2", "");
                        childMap.put("polish_1", "");
                        childMap.put("polish_2", "");
                        splicingList.add(childMap);
                    }
                }
                map.put("Splicing", splicingList);
            }*/
            if (!CollectionUtils.isEmpty(childDataList)) {
                List<Map<String, Object>> splicingList = new ArrayList<>();
                boolean isStandardBase =
                        "1".equals(childDataList.get(0).getMOMISSTANDARDEND()) &&
                                "1".equals(childDataList.get(0).getMOMSERIALNUMBER());
                int size = childDataList.size();
                List<ConnectionArray> orderedList = new ArrayList<>(childDataList);
                if (isStandardBase) {
                    if (size == 2 || size == 3) {
                        // 首尾互换
                        ConnectionArray first = orderedList.get(0);
                        ConnectionArray last = orderedList.get(size - 1);
                        orderedList.set(0, last);
                        orderedList.set(size - 1, first);
                    } else if (size >= 4) {
                        Collections.reverse(orderedList); // 倒序
                    }
                }
                for (int i = 0; i < orderedList.size(); i++) {
                    ConnectionArray data = orderedList.get(i);
                    Map<String, Object> childMap = new HashMap<>();
                    childMap.put("Task_id", mainData.getMOMBATCHPRODUCTIONORDERID());
                    childMap.put("PipeSegNum", String.valueOf(i + 1));
                    BigDecimal length = data.getMOMLENGTH();
                    childMap.put("isLong", length != null && length.intValue() > 1200 ? 1 : 0);
                    childMap.put("length", length);
                    // 材质拆解
                    String spec = data.getMOMSPECIFICATION();
                    if (spec != null && spec.contains("×")) {
                        spec = spec.replace("φ", "");
                        String[] parts = spec.split("×");
                        childMap.put("outside_diameter", new BigDecimal(parts[0]).doubleValue());
                        childMap.put("Wall_thickness", new BigDecimal(parts[1]).doubleValue());
                    } else {
                        childMap.put("outside_diameter", 0.0);
                        childMap.put("Wall_thickness", 0.0);
                    }
                    childMap.put("materia_quality", data.getMOMMATERIAL());
                    String left = data.getMOMLEFTCHAMFER();
                    String right = data.getMOMRIGHTCHAMFER();
                    childMap.put("broove_1", left != null && left.contains("U") ? 1 : left != null && left.contains("V") ? 2 : 0);
                    childMap.put("broove_2", right != null && right.contains("U") ? 1 : right != null && right.contains("V") ? 2 : 0);
                    childMap.put("DK_1", "");
                    childMap.put("DK_2", "");
                    childMap.put("polish_1", "");
                    childMap.put("polish_2", "");
                    splicingList.add(childMap);
                }
                map.put("Splicing", splicingList);
            }
            res.put("data", map);
            res.put("status", 200);
            res.put("info", "操作成功");
        } catch (Exception e) {
            res.put("info", e.getLocalizedMessage());
            res.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return res;
    }

    public String updateUDA8(String id, String xh) {
        return " UPDATE DGMOMPTDGFGMCOMPONENT SET UDA8 = '" + xh + "' WHERE ID = '" + id + "'  ";
    }

    public String getSeqNo(String s, String version) {
        String sb = " SELECT " +
                " ID, " +
                " SEQNO " +
                "FROM " +
                " DGMOMPTDGFGMCOMPONENT  " +
                "WHERE " +
                " SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + s + "' AND SSBJBB = '" + version + "' AND SEQNO = '0' )  " +
                "ORDER BY " +
                " SEQNO DESC ";
        return sb;
    }

    //计算原始长度
    private String countOriginalLength(String len, JSONArray bendRegion) {
        BigDecimal res = new BigDecimal(BigInteger.ZERO);
        if (bendRegion.size() > 0) {
            for (Object bendData : bendRegion) {
                //弯管角度
                String type = ((Map) bendData).get("Type").toString();
                if (type != null && type.equals("平面圆弧")) {
                    String bendingAngle = ((Map) bendData).get("Bending_angle").toString();
                    BigDecimal bigDecimal = new BigDecimal(bendingAngle);
                    BigDecimal count = bigDecimal.divide(new BigDecimal(90), 2, RoundingMode.HALF_UP).multiply(new BigDecimal(6));
                    res = res.add(count);
                }
            }
        }
        return new BigDecimal(len).subtract(res).setScale(2, RoundingMode.HALF_UP).toString();
    }

    /**
     * 自动组焊线任务 103
     *
     * @param extensionPlanIds
     * @return
     */
    @Override
    public JSONObject automaticAssemblyWeldingLine(List<String> extensionPlanIds) {
        JSONObject res = new JSONObject();
        if (extensionPlanIds.size() == 0) {
            res.put("data", null);
            res.put("status", 500);
            res.put("info", "接长计划id不能为空！");
            return res;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            List<Map<String, Object>> result = new ArrayList<>();
            List<String> successIds = new ArrayList<>();
            for (String uuid : extensionPlanIds) {
                String getJCJHIDByUUIDSql = String.format(GET_JCJH_ID_BY_UUID_SQL, uuid);
                List<AutomaticAssemblyWeldingLine> jcjhList = getBqlExecuter().executeSelectStatement(getJCJHIDByUUIDSql, new BaseConvertToList<AutomaticAssemblyWeldingLine>() {
                });
                if (CollectionUtils.isEmpty(jcjhList)) {
                    res.put("data", null);
                    res.put("status", 500);
                    res.put("info", "接长计划不存在！");
                    return res;
                }
                String extensionPlanId = jcjhList.get(0).getID();
                BigDecimal momplanquantity = jcjhList.get(0).getMOMPLANQUANTITY();
                String mainSql = getAutomaticAssemblyWeldingLineMainSql(extensionPlanId);
                List<AutomaticAssemblyWeldingLine> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<AutomaticAssemblyWeldingLine>() {
                });
                String childSql = getAutomaticAssemblyWeldingLineChildSql(extensionPlanId);
                List<ConnectionArray> childDataList = getBqlExecuter().executeSelectStatement(childSql, new BaseConvertToList<ConnectionArray>() {
                });
                if (CollectionUtils.isEmpty(mainDataList)) {
                    res.put("data", null);
                    res.put("status", 500);
                    res.put("info", extensionPlanId + "接长计划数据不存在！");
                    return res;
                }
                AutomaticAssemblyWeldingLine mainData = mainDataList.get(0);
                String getljpfSql = getLJPFByJCBJHId(mainData.getMOMSPELLINGID());
                List<LJPFDto> ljpfList = getBqlExecuter().executeSelectStatement(getljpfSql, new BaseConvertToList<LJPFDto>() {
                });
                String formatResultsStr = "";
                if (!CollectionUtils.isEmpty(ljpfList)) {
                    formatResultsStr = formatResults(ljpfList);
                }
                HashMap<String, Object> map = new HashMap<>();
                //接长计划ID（唯一标识）
                map.put("plan_id", uuid);
                //产线ID
                map.put("Line_id", mainData.getMOMPRODUCTIONLINESID());
                //生产任务分批ID（管圈）
                map.put("Taskid", mainData.getMOMBATCHPRODUCTIONORDERID());
                //工号
                map.put("Part_no", mainData.getJOBNUMBER());
                String getPartNumberByPljlbIdSql = getPartNumberByPljlbIdSql(extensionPlanId);
                Object o = getBqlExecuter().executeScalar(getPartNumberByPljlbIdSql);
                //部件图号
                map.put("Part_drawing_no", o);
                map.put("planPartDrawingNo", mainData.getPARTSDRAWINGNUMBER());
                //零件图号
                map.put("DrawingNum", mainData.getCOMPONENTDRAWINGNUMBER());
                //长度
                map.put("Length", mainData.getMOMLENGTH());
                //管圈数量
                map.put("Num", momplanquantity);
                //计划开始日期
                map.put("Plan_start_date", mainData.getMOMPLANSTARTTIME());
                //计划结束日期
                map.put("Plan_end_date", mainData.getMOMPLANENDTIME());
                //计划班次
                map.put("classes", mainData.getMOMCLASSESNAME());
                //任务顺序
                map.put("WeldSequence", mainData.getSEQUENCENO());
                //开始时间
                map.put("StartTime", mainData.getBEGINDATE());
                //结束时间
                map.put("EndTime", mainData.getENDDATE());
                //派工单明细表ID
                map.put("order_id", mainData.getMOMDISPATCHINGDETAILORDERID());
                map.put("SplicingFun", formatResultsStr);
                if (!CollectionUtils.isEmpty(childDataList)) {
                    List<Map<String, Object>> splicingList = new ArrayList<>();
                    boolean isStandardBase =
                            "1".equals(childDataList.get(0).getMOMISSTANDARDEND()) &&
                                    "1".equals(childDataList.get(0).getMOMSERIALNUMBER());
                    int size = childDataList.size();
                    List<ConnectionArray> orderedList = new ArrayList<>(childDataList);
                    if (isStandardBase) {
                        if (size == 2 || size == 3) {
                            // 首尾互换
                            ConnectionArray first = orderedList.get(0);
                            ConnectionArray last = orderedList.get(size - 1);
                            orderedList.set(0, last);
                            orderedList.set(size - 1, first);
                        } else if (size >= 4) {
                            Collections.reverse(orderedList); // 倒序
                        }
                    }
                    for (int i = 0; i < orderedList.size(); i++) {
                        ConnectionArray data = orderedList.get(i);
                        Map<String, Object> childMap = new HashMap<>();
                        childMap.put("Task_id", mainData.getMOMBATCHPRODUCTIONORDERID());
                        childMap.put("PipeSegNum", String.valueOf(i + 1));
                        BigDecimal length = data.getMOMLENGTH();
                        childMap.put("isLong", length != null && length.intValue() > 1200 ? 1 : 0);
                        childMap.put("length", length);
                        // 材质拆解
                        String spec = data.getMOMSPECIFICATION();
                        if (spec != null && spec.contains("×")) {
                            spec = spec.replace("φ", "");
                            String[] parts = spec.split("×");
                            childMap.put("outside_diameter", new BigDecimal(parts[0]).doubleValue());
                            childMap.put("Wall_thickness", new BigDecimal(parts[1]).doubleValue());
                        } else {
                            childMap.put("outside_diameter", 0.0);
                            childMap.put("Wall_thickness", 0.0);
                        }
                        childMap.put("materia_quality", data.getMOMMATERIAL());
                        String left = data.getMOMLEFTCHAMFER();
                        String right = data.getMOMRIGHTCHAMFER();
                        childMap.put("broove_1", left != null && left.contains("U") ? 1 : left != null && left.contains("V") ? 2 : 0);
                        childMap.put("broove_2", right != null && right.contains("U") ? 1 : right != null && right.contains("V") ? 2 : 0);
                        childMap.put("DK_1", "");
                        childMap.put("DK_2", "");
                        childMap.put("polish_1", "");
                        childMap.put("polish_2", "");
                        splicingList.add(childMap);
                    }
                    map.put("Splicing", splicingList);
                    result.add(map);
                    res.put("data", map);
                }
                String code = PostProductionPlanDJX(map);
                if ("100".equals(code)) {
                    successIds.add(extensionPlanId);
                } else {
                    res.put("status", 500);
                    res.put("info", "下发失败!" + code);
                    return res;
                }
            }
            res.put("data", successIds);
            res.put("status", 200);
            res.put("info", "操作成功");
        } catch (Exception e) {
            //异常时数据回滚
            e.printStackTrace();
            res.put("info", e.getLocalizedMessage());
            res.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return res;
    }

    /**
     * 根据接长班计划ID查询 接长计划表取拼法id，查拼法表取排料记录id，查排料记录表找部件号字段
     *
     * @param extensionPlanId
     * @return
     */
    private String getPartNumberByPljlbIdSql(String extensionPlanId) {
        String sb = " select\n" +
                "pl.MOMCOMPONENTDRAWINGNO\n" +
                "from DGMOMPTDGMOMGLLJSCZXJCBJH j\n" +
                "left join DGMOMPTDGMOMGLLXWLGLLJPFB p on j.MOMSPELLINGID = p.ID\n" +
                "left join DGMOMPTMOMGLLJWLGLPLJLB pl on pl.ID = p.MOMPLJLBID\n" +
                "where j.ID = '" + extensionPlanId + "' ";
        return sb;
    }

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }

    private String formatResults(List<LJPFDto> ljpfList) {
        String s = "";
        for (LJPFDto ljpfdto : ljpfList) {
            if (ljpfdto.getMOMORIENTATION() != null) {
                if (ljpfdto.getMOMISSTANDARDEND() != null && ljpfdto.getMOMISSTANDARDEND().equals("1")) {
                    if (ljpfdto.getMOMORIENTATION().contains("上") || ljpfdto.getMOMORIENTATION().contains("左")) {
                        s = s + ljpfdto.getMOMORIENTATION() + ljpfdto.getMOMLENGTH() + "+";
                    } else {
                        s = s + ljpfdto.getMOMLENGTH() + ljpfdto.getMOMORIENTATION() + "+";
                    }
                } else {
                    s = s + ljpfdto.getMOMLENGTH() + "+";
                }
            } else {
                s = s + ljpfdto.getMOMLENGTH() + "+";
            }
        }
        return s.substring(0, s.length() - 1);
    }

    private String getLJPFByJCBJHId(String extensionPlanId) {
        String sb = " SELECT DISTINCT " +
                " fb.ID, " +
                " mx.MOMLENGTH, " +
                " mx.MOMISSTANDARDEND, " +
                " mx.MOMORIENTATION," +
                " fb.MOMROOTNUMBER MOMNUMBER," +
                " TO_NUMBER(mx.MOMSERIALNUMBER) MOMSERIALNUMBER " +
                " FROM " +
                " DGMOMPTDGMOMGLLXWLGLLJPFB fb " +
                " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = fb.id  " +
                " WHERE " +
                " fb.MOMDATASTATE = 0  " +
                " AND fb.ID = '" + extensionPlanId + "'  " +
//                "ORDER BY " +
//                " instr('上,左,右,下',mx.MOMORIENTATION) " +
                "  ORDER BY TO_NUMBER(mx.MOMSERIALNUMBER) ASC ";
        return sb;
    }

    /**
     * 排料时更新不可拼接区域  （龙飞调用）
     * plMainId  排料记录主表ID
     * drawing  部件图号
     *
     * @param plMainId
     * @param partDrawing
     * @return
     */
    @Override
    public JSONObject updateNonSplicedAreas(String plMainId, String partDrawing) {
        JSONObject JS = new JSONObject();
        JS.put("info", "更新不可拼接区域数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<String> refIds = Arrays.asList(EntityIdEnum.LJQDMETAID.getMetaId(), EntityIdEnum.PLJLMETAID.getMetaId(), EntityIdEnum.SCGLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String getSSBJGUID = getToBeUpdatedSSBJGUIDByPlMainId(plMainId);
            //待更新的ssbjguid
            List<QueryNonSplicedAreasVo> SSBJList = getBqlExecuter().executeSelectStatement(getSSBJGUID, refIds, new BaseConvertToList<QueryNonSplicedAreasVo>() {
            });
            if (SSBJList.isEmpty()) {
                JS.put("info", "根据排料记录ID未查询到待更新的数据的SSBJJUID!");
                JS.put("status", 500);
                return JS;
            }
            String ssbjguid = SSBJList.get(0).getSSBJGUID();
//            String ssbjguid = "{AE4DA95F-9DF4-4864-A673-96D144F72C26}";
            String getYWHSql = getYWHNonSplicedAreasByPartDrawing(partDrawing);
            //已维护不可拼接区域的ssbjguid
            List<QueryNonSplicedAreasVo> result = getBqlExecuter().executeSelectStatement(getYWHSql, refIds, new BaseConvertToList<QueryNonSplicedAreasVo>() {
            });
            int count = 0;
            if (result.isEmpty()) {
                JS.put("info", "当前部件图号所有版本均未维护不可拼接区域，请设计后进行排料");
                JS.put("status", 500);
                return JS;
            }
            //只查出一条，只取一条记录  //查出多条记录--》随机取一条(取第一条)
            else {
                List<ComponentVo> componentVoYWHList = new ArrayList<>();
                outer:
                for (QueryNonSplicedAreasVo data : result) {
                    //已维护不可拼接区域的数据
                    String getYWHDetailSql = getDetailBySSBJGUID(data.getSSBJGUID());
                    componentVoYWHList = getBqlExecuter().executeSelectStatement(getYWHDetailSql, refIds, new BaseConvertToList<ComponentVo>() {
                    });
                    if (componentVoYWHList.size() > 0) {
                        break;
                    }
                }
                if (componentVoYWHList.isEmpty()) {
                    JS.put("info", "根据SBBJGUID查询零件清单实体数据为空");
                    JS.put("status", 500);
                    return JS;
                }
                String getDWHDetailSql = getDetailBySSBJGUID(ssbjguid);
                List<ComponentVo> componentVoDWHList = getBqlExecuter().executeSelectStatement(getDWHDetailSql, refIds, new BaseConvertToList<ComponentVo>() {
                });
                for (ComponentVo ywhData : componentVoYWHList) {
                    for (ComponentVo dwhData : componentVoDWHList) {
                        if (ywhData.getZJLXH().compareTo(dwhData.getZJLXH()) == 0 && dwhData.getUNWELDABLEAREA() == null) {
                            String updateSql = updateNonSplicedAreasById(dwhData.getID(), ywhData);
                            count += getBqlExecuter().executeBqlStatement(updateSql, refIds);
                        }
                    }
                }
            }
            tran.commit();
            JS.put("data", "");
            JS.put("info", "更新数据 " + count + " 条");
        } catch (Exception e) {
            tran.rollback();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 立库库存查询主页列表-----小东用
     *
     * @param lkMainDataVo
     * @return
     */
    @Override
    public JSONObject getLKMainDataList(LKMainDataVo lkMainDataVo) {
        Map<String, Object> map = getRequestParameters(lkMainDataVo);
        JSONObject resJson = new JSONObject();
        try {
            String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.103.bwPublicQueryAPI";
            String str = HttpRequest
                    .post(url)
                    .header("content-Type", "application/json")
                    .header("ClientId", "com.dec.mfg.mdc")
                    .header("OperationCode", "com.dec.mfg.mdc.103.bwPublicQueryAPI")
                    .body(JSONObject.toJSONString(map))
                    .execute()
                    .body();
            JSONObject data = JSON.parseObject(str);
            String code = data.getString("code");
            if ("100".equals(code)) {
                if (data.get("data") == null) {
                    throw new Exception("返回数据中没有data节点，返回数据如下：\n" + str);
                }
                JSONArray res = (JSONArray) data.get("data");
                if (CollectionUtils.isEmpty(res)) {
                    resJson.put("data", res);
                    resJson.put("total", 0);
                    resJson.put("materialNumber", null);
                    resJson.put("info", "查询成功");
                    resJson.put("code", 200);
                    return resJson;
                }
//                LogUtil.error("开始处理数据==========================" + JSON.toJSONString(res));
                List<LKMainDataVo> resList = handleData(res);
//                LogUtil.error("处理立库数据成功==========================" + JSON.toJSONString(resList));
                resList = filterData(lkMainDataVo, resList);
//                LogUtil.error("过滤立库数据成功==========================" + JSON.toJSONString(resList));
                if (resList.isEmpty()) {
                    resJson.put("data", resList);
                    resJson.put("materialNumber", null);
                    resJson.put("total", 0);
                    resJson.put("info", "查询成功");
                    resJson.put("code", 200);
                    return resJson;
                }
                int count = resList.size();
                int materialNumberSum = resList.stream()
                        .map(LKMainDataVo::getMaterial_number)
                        .filter(Objects::nonNull)
                        .mapToInt(Integer::intValue)
                        .sum();
                resJson.put("materialNumber", materialNumberSum);
                resList = resList.stream()
                        .skip((long) (lkMainDataVo.getCurrentPage() - 1) * lkMainDataVo.getPageSize())
                        .limit(lkMainDataVo.getPageSize())
                        .collect(Collectors.toList());
                resJson.put("data", resList);
                resJson.put("total", count);
                resJson.put("info", "请求接口成功");
                resJson.put("code", 200);
            } else {
                String msg = data.getString("mesg");
                throw new Exception(msg);
            }
        } catch (Exception e) {
            resJson.put("info", "请求接口失败！" + e.getLocalizedMessage());
            resJson.put("data", "");
            resJson.put("code", 500);
        }
        return resJson;
    }

    /**
     * 立库库存查询主页列表appId参数不同-----小东用
     *
     * @param lkMainDataVo
     * @return
     */
    @Override
    public JSONObject getLKMainDataListNew(LKMainDataVo lkMainDataVo) {
        Map<String, Object> map = new HashMap<>();
        map.put("api_id", lkMainDataVo.getAppId());
        Map<String, Object> childMap = new HashMap<>();
        childMap.put("WarehouseID", lkMainDataVo.getWarehouseID());
        childMap.put("splicing", lkMainDataVo.getSplicing());
        childMap.put("part_no", lkMainDataVo.getPart_no());
        childMap.put("part_drawing_no", lkMainDataVo.getPart_drawing_no());
        childMap.put("material_length", lkMainDataVo.getMaterial_length());
        childMap.put("material_quality", lkMainDataVo.getMaterial_quality());
        childMap.put("outside_diameter", lkMainDataVo.getOutside_diameter());
        childMap.put("wall_thickness", lkMainDataVo.getWall_thickness());
        map.put("parameter", childMap);
        JSONObject resJson = new JSONObject();
        try {
            String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.103.bwPublicQueryAPI";
            String str = HttpRequest
                    .post(url)
                    .header("content-Type", "application/json")
                    .header("ClientId", "com.dec.mfg.mdc")
                    .header("OperationCode", "com.dec.mfg.mdc.103.bwPublicQueryAPI")
                    .body(JSONObject.toJSONString(map))
                    .execute()
                    .body();
            JSONObject data = JSON.parseObject(str);
            String code = data.getString("code");
            if (code.equals("100")) {
                if (data.get("data") == null) {
//                    throw new Exception("返回数据中没有data节点，返回数据如下：\n" + str);
                    JSONArray array = new JSONArray();
                    resJson.put("data", array);
                    resJson.put("total", 0);
                    resJson.put("materialNumber", null);
                    resJson.put("info", "查询成功");
                    resJson.put("code", 200);
                    return resJson;
                }
                JSONArray res = (JSONArray) data.get("data");
                if (res.isEmpty()) {
                    resJson.put("data", res);
                    resJson.put("total", 0);
                    resJson.put("materialNumber", null);
                    resJson.put("info", "查询成功");
                    resJson.put("code", 200);
                    return resJson;
                }
                List<LKMainDataVo> resList = handleData(res);
                resList = filterData(lkMainDataVo, resList);
                if (resList.isEmpty()) {
                    resJson.put("data", resList);
                    resJson.put("materialNumber", null);
                    resJson.put("total", 0);
                    resJson.put("info", "查询成功");
                    resJson.put("code", 200);
                    return resJson;
                }
                int count = resList.size();
                resJson.put("materialNumber", resList.stream().mapToInt(LKMainDataVo::getMaterial_number).sum());
                resJson.put("data", resList);
                resJson.put("total", count);
                resJson.put("info", "请求接口成功");
                resJson.put("code", 200);
            } else {
                String msg = data.getString("mesg");
                throw new Exception(msg);
            }
        } catch (Exception e) {
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("data", "");
            resJson.put("code", 500);
        }
        return resJson;
    }

    /**
     * 立库库存查询主页列表appId,仓库ID参数不同-----小东用
     *
     * @param lkMainDataVo
     * @return
     */
    @Override
    public JSONObject getLKMainDataListTwo(LKMainDataVo lkMainDataVo) {
        Map<String, Object> map = new HashMap<>();
        map.put("api_id", lkMainDataVo.getAppId());
       /* Map<String, Object> childMap = new HashMap<>();
        childMap.put("WarehouseID", lkMainDataVo.getWarehouseID());
        map.put("parameter", childMap);*/
        JSONObject resJson = new JSONObject();
        try {
            String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.103.bwPublicQueryAPI";
            String str = HttpRequest
                    .post(url)
                    .header("content-Type", "application/json")
                    .header("ClientId", "com.dec.mfg.mdc")
                    .header("OperationCode", "com.dec.mfg.mdc.103.bwPublicQueryAPI")
                    .body(JSONObject.toJSONString(map))
                    .execute()
                    .body();
            JSONObject data = JSON.parseObject(str);
            String code = data.getString("code");
            if (code.equals("100")) {
                JSONObject res = (JSONObject) data.get("data");
                JSONObject o = (JSONObject) res.get("data");
                Object photoelectricSignal = o.get("photoelectricSignal");
                resJson.put("data", photoelectricSignal);
                resJson.put("info", "查询成功");
                resJson.put("code", 200);
            }
        } catch (Exception e) {
            resJson.put("info", "请求接口失败！" + e.getLocalizedMessage());
            resJson.put("data", "");
            resJson.put("code", 500);
        }
        return resJson;
    }

    /**
     * 获取年度生产指标
     *
     * @return
     */
    @Override
    public Result getAnnualProductionTargets() {
        Map<String, Object> resMap = new HashMap<>();
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            //总吨位
            String tonnageSql = getTonnageSql("0");
            //已完成吨位
            String tonnageSql1 = getTonnageSql("1");
            List<ResultVo> list = getBqlExecuter().executeSelectStatement(tonnageSql, new BaseConvertToList<ResultVo>() {
            });
            List<ResultVo> list1 = getBqlExecuter().executeSelectStatement(tonnageSql1, new BaseConvertToList<ResultVo>() {
            });
            BigDecimal totalWeight = list.stream().map(ResultVo::getMOMTOTALWEIGHT)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(2, RoundingMode.HALF_UP);
            BigDecimal completedWeight = list1.stream().map(ResultVo::getMOMTOTALWEIGHT)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(2, RoundingMode.HALF_UP);
            Map<String, Object> weightMap = new HashMap<>();
            weightMap.put("totalWeight", totalWeight);
            weightMap.put("completedWeight", completedWeight);
            if (totalWeight.compareTo(BigDecimal.ZERO) == 0 || completedWeight.compareTo(BigDecimal.ZERO) == 0) {
                weightMap.put("completePercent", BigDecimal.ZERO);
            } else {
                weightMap.put("completePercent", completedWeight.divide(totalWeight, 2, RoundingMode.HALF_UP));
            }
            resMap.put("tonnage", weightMap);
            String screensSql = getScreensSql("0");
            String screensSql1 = getScreensSql("1");
            List<ResultVo> resultVos = getBqlExecuter().executeSelectStatement(screensSql, new BaseConvertToList<ResultVo>() {
            });
            List<ResultVo> resultVos1 = getBqlExecuter().executeSelectStatement(screensSql1, new BaseConvertToList<ResultVo>() {
            });
            BigDecimal totalScreens = resultVos.stream().map(ResultVo::getSCREENS)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(2, RoundingMode.HALF_UP);
            BigDecimal completedScreens = resultVos1.stream().map(ResultVo::getSCREENS)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(2, RoundingMode.HALF_UP);
            Map<String, Object> screensMap = new HashMap<>();
            screensMap.put("totalScreens", totalScreens);
            screensMap.put("completedScreens", completedScreens);
            if (totalScreens.compareTo(BigDecimal.ZERO) == 0 || completedScreens.compareTo(BigDecimal.ZERO) == 0) {
                screensMap.put("completePercent", BigDecimal.ZERO);
            } else {
                screensMap.put("completePercent", completedScreens.divide(totalScreens, 2, RoundingMode.HALF_UP));
            }
            resMap.put("screens", screensMap);
            String partNumberSql = getPartNumberSql("0");
            String partNumberSql1 = getPartNumberSql("1");
            List<ResultVo> partList = getBqlExecuter().executeSelectStatement(partNumberSql, new BaseConvertToList<ResultVo>() {
            });
            List<ResultVo> partList1 = getBqlExecuter().executeSelectStatement(partNumberSql1, new BaseConvertToList<ResultVo>() {
            });
            BigDecimal totalParts = partList.stream().map(ResultVo::getPARTS)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(2, RoundingMode.HALF_UP);
            BigDecimal completedParts = partList1.stream().map(ResultVo::getPARTS)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(2, RoundingMode.HALF_UP);
            Map<String, Object> partSMap = new HashMap<>();
            partSMap.put("totalParts", totalParts);
            partSMap.put("completedParts", completedParts);
            if (totalParts.compareTo(BigDecimal.ZERO) == 0 || completedParts.compareTo(BigDecimal.ZERO) == 0) {
                partSMap.put("completePercent", BigDecimal.ZERO);
            } else {
                partSMap.put("completePercent", completedParts.divide(totalParts, 2, RoundingMode.HALF_UP));
            }
            resMap.put("parts", partSMap);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(e.getMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return Result.OK(resMap);
    }

    private String getPartNumberSql(String s) {
        String sb = " SELECT " +
                "    COUNT(1) PARTS " +
                " FROM DGMOMPTDGMOMGLCLFSCGL " +
                " WHERE HASDELETED = 0 " +
                "  AND MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56' " +
                "  AND MOMPLANYEAR = EXTRACT(YEAR FROM SYSDATE) " + (s.equals("0") ? "" : " AND MOMBY1 = '3'");
        return sb;
    }

    private String getScreensSql(String s) {
        String sb = " SELECT " +
                "    NVL(SUM(o.QTY),0) SCREENS " +
                " FROM DGMOMPTDGMOMGLCLFSCGL s " +
                "         LEFT JOIN  DGMOMPTCOMPONENTORDER o ON s.ID = o.PARTORDERPLANID " +
                " WHERE o.HASDELETED = 0 " +
                "  AND o.COMPONENTDRAWINGNAME LIKE '%管屏%' " +
                "  AND s.MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56' " +
                "  AND MOMPLANYEAR = EXTRACT(YEAR FROM SYSDATE) " + (s.equals("0") ? "" : " AND s.MOMBY1 = '3'");
        return sb;
    }

    private String getTonnageSql(String i) {
        String sb = " SELECT " +
                "   NVL(SUM(MOMTOTALWEIGHT),0)/1000 MOMTOTALWEIGHT " +
                " FROM DGMOMPTDGMOMGLCLFSCGL " +
                " WHERE HASDELETED = 0 " +
                "   AND MOMTOTALWEIGHT IS NOT NULL " +
                "   AND MOMPLANYEAR = EXTRACT(YEAR FROM SYSDATE) " +
                "   AND MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56' " + (i.equals("0") ? "" : "AND MOMBY1 = '3'") +
                " UNION ALL " +
                " SELECT " +
                "      NVL(SUM(SUMWEIGHT),0)/1000 MOMTOTALWEIGHT " +
                " FROM DGMOMPTDGFGMCOMPONENT " +
                " WHERE SSBJGUID IN ( " +
                "    SELECT " +
                "        SSBJID " +
                "    FROM DGMOMPTDGMOMGLCLFSCGL s " +
                "    WHERE HASDELETED = 0 " +
                "      AND MOMTOTALWEIGHT IS NULL " +
                "      AND MOMPLANYEAR = EXTRACT(YEAR FROM SYSDATE) " +
                "      AND SSBJID IS NOT NULL " +
                "      AND MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56' " + (i.equals("0") ? "" : "AND MOMBY1 = '3'") +
                ") AND SEQNO = '0' ";
        return sb;
    }

    /**
     * 月度已计划完成
     *
     * @return
     */
    @Override
    public Result getMonthlyPlannedCompletion() {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        Map<String, Object> resMap = new HashMap<>();
        try {
            //总吨位
            String bljhNumberSql = getBLJHNumberSql();
            List<ResultVo> res = getBqlExecuter().executeSelectStatement(bljhNumberSql, new BaseConvertToList<ResultVo>() {
            });
            if (CollectionUtils.isEmpty(res)) {
                return Result.OK("未查询到数据！");
            }
            ResultVo vo = res.get(0);
            Map<String, Object> map = new HashMap<>();
            map.put("plannedQuantity", vo.getTOTALNUMBER());
            map.put("completedNumber", vo.getCOMPLETENUMBER());
            if (vo.getTOTALNUMBER().compareTo(BigDecimal.ZERO) == 0 || vo.getCOMPLETENUMBER().compareTo(BigDecimal.ZERO) == 0) {
                map.put("completePercent", BigDecimal.ZERO);
            } else {
                map.put("completePercent", vo.getCOMPLETENUMBER().divide(vo.getTOTALNUMBER(), 2, RoundingMode.HALF_UP));
            }
            resMap.put("main", map);
            String partPlanNumberSql = getPartPlanNumberSql();
            List<ResultVo> planList = getBqlExecuter().executeSelectStatement(partPlanNumberSql, new BaseConvertToList<ResultVo>() {
            });
            String partPlanCompletedNumSql = getPartPlanCompletedNumSql();
            List<ResultVo> compList = getBqlExecuter().executeSelectStatement(partPlanCompletedNumSql, new BaseConvertToList<ResultVo>() {
            });
            List<Map<String, Object>> list = new ArrayList<>();
            if (!CollectionUtils.isEmpty(planList)) {
                planList.stream().forEach(e -> {
                    Map<String, Object> partMap = new HashMap<>();
                    partMap.put("partName", e.getMOMPARTSDRAWINGNAME());
                    partMap.put("partPlanNumber", e.getPARTPLANTOTALNUMER());
                    partMap.put("partPlanCompNumber", 0);
                    partMap.put("partPlanCompletePercent", 0.00);
                    if (!CollectionUtils.isEmpty(compList)) {
                        compList.stream().forEach(a -> {
                            if (a.getMOMPARTSDRAWINGNAME().equals(e.getMOMPARTSDRAWINGNAME())) {
                                partMap.put("partPlanCompNumber", a.getCOMPLETENUMBER());
                                if (a.getCOMPLETENUMBER().compareTo(BigDecimal.ZERO) == 0 || e.getPARTPLANTOTALNUMER().compareTo(BigDecimal.ZERO) == 0) {
                                    partMap.put("partPlanCompletePercent", BigDecimal.ZERO);
                                } else {
                                    partMap.put("partPlanCompletePercent", a.getCOMPLETENUMBER().divide(e.getPARTPLANTOTALNUMER(), 2, RoundingMode.HALF_UP));
                                }
                            }
                        });
                    }
                    list.add(partMap);
                });
            }
            resMap.put("child", list);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return Result.OK(resMap);
    }

    /**
     * 根据检验编码更新焊材有效期
     *
     * @return
     */
    @Override
    public Result updateWeldingMaterialsDate(List<UpdateWeldingMaterialsDate> list) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (list == null) {
            return Result.error("对象不能为空");
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            int count = 0;
            for (UpdateWeldingMaterialsDate data : list) {
                if (data.getInspectionCode() == null || "".equals(data.getInspectionCode())) {
                    return Result.error("检验编码不能为空");
                }
                if (data.getPeriodValidity() == null || "".equals(data.getPeriodValidity())) {
                    return Result.error("有效期");
                }
                String updateWeldingMaterialsDateSql = updateWeldingMaterialsDateSql(data.getInspectionCode(), data.getPeriodValidity());
                getBqlExecuter().executeBqlStatement(updateWeldingMaterialsDateSql);
                count += 1;
            }
            tran.commit();
            return Result.success("修改成功" + count + "条");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 更新任务状态
     *
     * @param updateTaskStatusDto
     * @return
     */
    @Override
    public JSONObject updateTaskStatus(UpdateTaskStatusDto updateTaskStatusDto) {
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("message", "修改状态成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //出库转跨
        IStandardLcp ckzkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.CKZKRWMETAID.getMetaId());
        //短管备料
        IStandardLcp dgblLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DGBLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (updateTaskStatusDto == null) {
            resJson.put("code", 500);
            resJson.put("message", "参数对象不能为空！");
            return resJson;
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //修改转跨任务表
            if (updateTaskStatusDto.getState() != null && updateTaskStatusDto.getState() == 0) {
                String sql = " select ID\n" +
                        " from DGMOMPTDGMOMGLHQYCKZKRW\n" +
                        " where MOMDATASTATE = 0\n" +
                        "  and MOMBLTASKID = '" + updateTaskStatusDto.getMomBLTaskId() + "'\n" +
                        "  and TASKID = '" + updateTaskStatusDto.getTaskID() + "' ";
                EntityFilter filter = new EntityFilter();
                FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(filterCondition);
                List<IEntityData> list = ckzkLcp.query(filter);
                if (list != null && list.size() > 0) {
                    for (IEntityData data : list) {
                        ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                        detail.getPropertyChanges().put("MomState", "1");
                        ckzkLcp.modify(detail);
                    }
                    ckzkLcp.save();
                }
            }
            //修改短管备料表
            if (updateTaskStatusDto.getState() != null && updateTaskStatusDto.getState() == 1) {
                EntityFilter filter = new EntityFilter();
                FilterCondition filterCondition = new FilterCondition(0, "MomBLTaskId", ExpressCompareType.Equal, updateTaskStatusDto.getMomBLTaskId(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(filterCondition);
                List<IEntityData> list = dgblLcp.query(filter);
                if (list != null && list.size() > 0) {
                    for (IEntityData data : list) {
                        ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                        detail.getPropertyChanges().put("MomTaskState", "1");
                        dgblLcp.modify(detail);
                    }
                    dgblLcp.save();
                }
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("code", 500);
            resJson.put("message", "修改失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据taskId更新光电信号 ----晓东走getLKMainDataListTwo接口获取光电信号，此接口弃用 2026-6-8
     *
     * @param updatePhotoelectricSignalVo
     * @return
     */
    @Override
    public JSONObject updatePhotoelectricSignal(UpdatePhotoelectricSignalVo updatePhotoelectricSignalVo) {
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("message", "更新成功");
       /* SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //出库转跨
        IStandardLcp ckzkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.CKZKRWMETAID.getMetaId());
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (updatePhotoelectricSignalVo == null) {
            resJson.put("code", 500);
            resJson.put("message", "参数对象不能为空！");
            return resJson;
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String sql = " UPDATE\n" +
                    "    DGMOMPTDGMOMGLHQYCKZKRW\n" +
                    "SET MOMPHOTOELECTRICSIGNAL  = '" + updatePhotoelectricSignalVo.getPhotoelectricSignal() + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "'\n" +
                    "where TASKID = '" + updatePhotoelectricSignalVo.getTaskId() + "' ";
            getBqlExecuter().executeBqlStatement(sql);
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("code", 500);
            resJson.put("message", "更新失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }*/
        return resJson;
    }

    /**
     * 接收短管备料任务
     *
     * @param dto
     * @return
     */
    @Override
    public Result<?> receiveDgBlTask(ReceiveDgBlTaskDto dto) {
        if (dto == null) {
            return Result.error("参数对象不能为空！");
        }
        if (StringConvertUtil.isEmpty(dto.getJcid())) {
            return Result.error("计划id不能为空!");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            ILcpFactory factory = SpringBeanUtils.getBean(ILcpFactory.class);
            IStandardLcp dgblLcp = factory.createLcpByBEId(EntityIdEnum.DGBLMETAID.getMetaId());
          /*  IStandardLcp dgblNewLcp = factory.createLcpByBEId(EntityIdEnum.DGBLNEWMETAID.getMetaId());
            // 保存新表记录
            for (ReceiveDgBlTaskMXDto data : childList) {
                IEntityData entity = dgblNewLcp.retrieveDefault();
                ModifyChangeDetail detail = new ModifyChangeDetail(entity.getID());
                detail.getPropertyChanges().put("WorkCenterID", dto.getWorkCenterID());
                detail.getPropertyChanges().put("InputRackid", String.valueOf(dto.getInputRackid()));
                detail.getPropertyChanges().put("TaskID", dto.getTaskID());
                detail.getPropertyChanges().put("jcid", dto.getJcid());
                detail.getPropertyChanges().put("partNo", data.getPart_no());
                detail.getPropertyChanges().put("partDrawingNo", data.getPart_drawing_no());
                detail.getPropertyChanges().put("componentNo", data.getComponent_no());
                detail.getPropertyChanges().put("materialLength", data.getMaterial_length());
                detail.getPropertyChanges().put("materialQuality", data.getMaterial_quality());
                detail.getPropertyChanges().put("outsideDiameter", data.getOutside_diameter());
                detail.getPropertyChanges().put("wallThickness", data.getWall_thickness());
                detail.getPropertyChanges().put("broove1", data.getBroove_1());
                detail.getPropertyChanges().put("broove2", data.getBroove_2());
                detail.getPropertyChanges().put("materialNumber", data.getMaterial_number());
                detail.getPropertyChanges().put("taskStatus", "0");
                dgblNewLcp.modify(detail);
            }
            dgblNewLcp.save();*/
            // 查询计划
            String sql = "SELECT ID, SUM(MOMPLANQUANTITY) OVER (PARTITION BY MOMBATNO) MOMPLANQUANTITY " +
                    "FROM DGMOMPTDGMOMGLLJSCZXJCBJH WHERE MOMDATASTATE = 0 AND MOMBATNO = '" + dto.getJcid() + "' ";
            List<AutomaticAssemblyWeldingLine> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<AutomaticAssemblyWeldingLine>() {
            });
            if (CollectionUtils.isEmpty(list)) {
                throw new Exception("本批次没找到接长计划！");
            }
            AutomaticAssemblyWeldingLine line = list.get(0);
            int planNumber = Optional.ofNullable(line.getMOMPLANQUANTITY()).orElse(BigDecimal.ZERO).intValue();
            String jcid = line.getID();
            //查询拼法
            List<ConnectionArray> childDataList = getBqlExecuter().executeSelectStatement(getAutomaticAssemblyWeldingLineChildSql(jcid), new BaseConvertToList<ConnectionArray>() {
            });
            if (CollectionUtils.isEmpty(childDataList)) {
                throw new Exception("未查询到拼法明细数据！");
            }
            //  排序
            List<ConnectionArray> sortedList = childDataList.stream()
                    .sorted(Comparator.comparing(ConnectionArray::getMOMSERIALNUMBER))
                    .collect(Collectors.toList());
            // 基准段反序判断
            boolean reverse = false;
            ConnectionArray first = sortedList.get(0);
            if ("1".equals(first.getMOMISSTANDARDEND()) && "1".equals(first.getMOMSERIALNUMBER())) {
                reverse = true;
            }
            if (reverse) {
                Collections.reverse(sortedList);
            }
            // 过滤长度
            List<ConnectionArray> collect = sortedList.stream()
                    .filter(e -> e.getMOMLENGTH().compareTo(new BigDecimal("1200")) <= 0)
                    .collect(Collectors.toList());
            if (CollectionUtils.isEmpty(collect)) {
                throw new Exception("无符合条件的拼法数据！");
            }
            // 计算规则 一种短管 ----除以9取余数      两种短管-----除以8取余数
            int maxPerPallet;
            if (collect.size() == 1) {
                maxPerPallet = 9;
            } else if (collect.size() == 2) {
                maxPerPallet = 8;
            } else {
                throw new Exception("暂不支持拼法数量：" + collect.size());
            }
            int quotient = planNumber / maxPerPallet;
            int remainder = planNumber % maxPerPallet;
            // 整托盘
            for (int pallet = 1; pallet <= quotient; pallet++) {
                for (int pipe = 1; pipe <= maxPerPallet; pipe++) {
                    for (ConnectionArray arr : collect) {
                        generateBLTask(pipe, pallet, arr, dto, dgblLcp);
                    }
                }
            }
            // 尾托盘
            if (remainder > 0) {
                for (int pipe = 1; pipe <= remainder; pipe++) {
                    for (ConnectionArray arr : collect) {
                        generateBLTask(pipe, quotient + 1, arr, dto, dgblLcp);
                    }
                }
            }
            dgblLcp.save();
            return Result.OK("接收成功!");
        });
    }

    private void generateBLTask(int pipe, int pallet, ConnectionArray arr, ReceiveDgBlTaskDto dto, IStandardLcp dgblLcp) {
        IEntityData dgData = dgblLcp.retrieveDefault();
        ModifyChangeDetail detail = new ModifyChangeDetail(dgData.getID());
        detail.getPropertyChanges().put("MomJobNumber", arr.getMOMJOBNUMBER());
        detail.getPropertyChanges().put("MomPartDrawingNumber", arr.getMOMPARTDRAWINGNO());
        detail.getPropertyChanges().put("MomLenth", arr.getMOMLENGTH());
        detail.getPropertyChanges().put("MomMaterial", arr.getMOMMATERIAL());
        detail.getPropertyChanges().put("MomSpecifications", arr.getMOMSPECIFICATION());
        detail.getPropertyChanges().put("MomLeftChamfer", arr.getMOMLEFTCHAMFER());
        detail.getPropertyChanges().put("MomRightChamfer", arr.getMOMRIGHTCHAMFER());
        detail.getPropertyChanges().put("MomTaskState", "0");
        detail.getPropertyChanges().put("MomJCID", dto.getJcid());
        detail.getPropertyChanges().put("MomPipeSegNum", pipe);
        detail.getPropertyChanges().put("MomBLTaskId", dto.getTaskID());
        detail.getPropertyChanges().put("MomPalletNo", pallet);
        detail.getPropertyChanges().put("MomProductionLineId", dto.getLineid());
        dgblLcp.modify(detail);
    }


    /**
     * 根据任务ID更新任务状态
     *
     * @param taskId
     * @return
     */
    @Override
    public JSONObject updateDgBlTaskStatus(String taskId, String taskStatus) {
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("message", "修改状态成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (taskId == null || "".equals(taskId)) {
            resJson.put("code", 500);
            resJson.put("message", "任务ID不能为空！");
            return resJson;
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String sql = "update\n" +
                    "    DGMOMPTDGMOMGLSYMDGBLNEW\n" +
                    "set MOMCREATEEDIT_CREATEDBY     = '" + userName + "',\n" +
                    "    MOMCREATEEDIT_CREATEDON     = sysdate,\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                    "    TASKSTATUS                  = '" + taskStatus + "'\n" +
                    "where TASKID = '" + taskId + "'";
            getBqlExecuter().executeBqlStatement(sql);
            tran.commit();
            //封装数据推送到集控
            String mainSql = " SELECT WORKCENTERID, \n" +
                    "       TASKID, \n" +
                    "       INPUTRACKID, \n" +
                    "       MATERIALNUMBER\n" +
                    "FROM DGMOMPTDGMOMGLSYMDGBLNEW\n" +
                    "WHERE TASKID = '" + taskId + "'  ";
            List<ReceiveDgBlTaskVo> mainList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<ReceiveDgBlTaskVo>() {
            });
            String childSql = "  SELECT MOMPIPESEGNUM,\n" +
                    "       MOMJOBNUMBER part_no,\n" +
                    "       MOMPARTDRAWINGNUMBER part_drawing_no,\n" +
                    "       MOMLENTH material_length,\n" +
                    "       MOMMATERIAL material_quality,\n" +
                    "       MOMLEFTCHAMFER broove_1,\n" +
                    "       MOMRIGHTCHAMFER broove_2,\n" +
                    "       TO_NUMBER(REGEXP_SUBSTR(MOMSPECIFICATIONS, 'φ([0-9.]+)', 1, 1, NULL, 1)) AS outside_diameter,\n" +
                    "       TO_NUMBER(REGEXP_SUBSTR(MOMSPECIFICATIONS, '×([0-9.]+)', 1, 1, NULL, 1)) AS wall_thickness" +
                    " FROM DGMOMPTDGMOMGLSYMDGBL\n" +
                    " WHERE MOMBLTASKID = '" + taskId + "' ORDER BY MOMPIPESEGNUM ASC ";
            List<ReceiveDgBlTaskMXDto> childDataList = getBqlExecuter().executeSelectStatement(childSql, new BaseConvertToList<ReceiveDgBlTaskMXDto>() {
            });
            Map<String, Object> map = new HashMap<>();
            if (mainList != null && mainList.size() > 0) {
                ReceiveDgBlTaskVo mainData = mainList.get(0);
                map.put("WorkCenterID", mainData.getWORKCENTERID());
                map.put("TaskID", mainData.getTASKID());
                map.put("InputRackid", Integer.valueOf(mainData.getINPUTRACKID()));
                map.put("Num", childDataList.size());
                List<Object> list = new ArrayList<>();
                for (ReceiveDgBlTaskMXDto vo : childDataList) {
                    Map<String, Object> childMap = new HashMap<>();
                    childMap.put("Sequence_Number", vo.getMOMPIPESEGNUM());
                    childMap.put("part_no", vo.getPart_no());
                    childMap.put("part_drawing_no", vo.getPart_drawing_no());
                    childMap.put("material_length ", vo.getMaterial_length());
                    childMap.put("component_no", vo.getComponent_no());
                    childMap.put("material_quality", vo.getMaterial_quality());
                    childMap.put("outside_diameter", vo.getOutside_diameter());
                    childMap.put("wall_thickness", vo.getWall_thickness());
                    childMap.put("broove_1", Integer.valueOf(vo.getBroove_1()));
                    childMap.put("broove_2", Integer.valueOf(vo.getBroove_2()));
                    list.add(childMap);
                }
                map.put("Workbin", list);
            }
            resJson.put("data", map);
            String str = HttpRequest
                    .post(SLOTNUMBER_URL)
                    .header("content-Type", "application/json")
                    .header("ClientId", "com.dec.mfg.mdc")
                    .header("OperationCode", "com.dec.mfg.mdc.103.Slotnumber")
                    .body(JSONObject.toJSONString(map))
                    .execute()
                    .body();
            JSONObject data = JSON.parseObject(str);
            String code = data.getString("code");
            if ("100".equals(code)) {
                resJson.put("message", "修改状态成功，下发集控成功");
            }
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("code", 500);
            resJson.put("message", "修改失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据工号、部件图号请求零件上料时间 103
     *
     * @param workNumber
     * @param componentDrawingNumber
     * @return
     */
    @Override
    public JSONObject requestLoadingTime(String workNumber, String componentDrawingNumber) {
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("data", null);
        resJson.put("message", "查询成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        if (StringUtils.isEmpty(workNumber) || StringUtils.isEmpty(componentDrawingNumber)) {
            resJson.put("code", 500);
            resJson.put("message", "参数不能为空！");
            return resJson;
        }
        try {
            String sql = " select\n" +
                    "   TO_CHAR(MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') MOMCREATEEDIT_CREATEDON \n" +
                    "from DGMOMPTDGMOMGLLJJJHGLSLJL\n" +
                    "where MOMDATASTATE = 0\n" +
                    "and MOMJOBNUMBER = '" + workNumber + "'\n" +
                    "and MOMPARTNO LIKE '%" + componentDrawingNumber + "%'\n" +
//                    "and WORKSHOPLD = '103'\n" +
                    "order by MOMCREATEEDIT_CREATEDON ASC\n" +
                    "FETCH FIRST 1 ROW ONLY ";
            Object o = getBqlExecuter().executeScalar(sql);
            Map<String, String> map = new HashMap<>();
            map.put("preparationandFeedingTime", o == null ? "" : o.toString());
            resJson.put("data", map);
        } catch (Throwable e) {
            resJson.put("code", 500);
            resJson.put("message", "查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据工号和部件图号请求BOM表 103
     *
     * @param workNumber
     * @param componentDrawingNumber
     * @return
     */
    @Override
    public JSONObject getBomByGhAndPartNumber(String workNumber, String componentDrawingNumber) {
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("data", null);
        resJson.put("message", "查询成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        if (StringUtils.isEmpty(workNumber) || StringUtils.isEmpty(componentDrawingNumber)) {
            resJson.put("code", 500);
            resJson.put("message", "参数不能为空！");
            return resJson;
        }
        try {
            String sql = " select SEQNO,\n" +
                    "       DRAWING,\n" +
                    "       mrl,\n" +
                    "       TO_NUMBER(GYSL)      COUNTS,\n" +
                    "       TO_NUMBER(SUMWEIGHT) WEIGHT,\n" +
                    "       ROUTELINE,\n" +
                    "       COMPNAME\n" +
                    "from DGMOMPTDGFGMCOMPONENT\n" +
                    "where SSBJGUID = (\n" +
                    "    select SSBJID\n" +
                    "    from DGMOMPTDGMOMGLCLFSCGL\n" +
                    "    where MOMJOBNUMBER = '" + workNumber + "'\n" +
                    "      and MOMPARTSDRAWINGNUMBER = '" + componentDrawingNumber + "'\n" +
                    "      and MOMWORKSHOPLD = '" + EntityIdEnum.WORK_SHOP_ID_103.getMetaId() + "'\n" +
                    ")\n" +
                    "  and SEQNO != '0'\n" +
                    "  and SEQNO NOT LIKE '%/%'\n" +
                    "order by ZJLXH ";
            List<ComponentFirst> ljList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ComponentFirst>() {
            });
            List<Object> list = new ArrayList<>();
            if (ljList != null && ljList.size() > 0) {
                ljList.stream().forEach(e -> {
                    Map<String, Object> map = new HashMap<>();
                    String getSubPartGroup = getSubPartGroupSql(e.getSEQNO(), workNumber, componentDrawingNumber);
                    List<ComponentVo103> List = getBqlExecuter().executeSelectStatement(getSubPartGroup, new BaseConvertToList<ComponentVo103>() {
                    });
                    map.put("partDrawingNumber", e.getDRAWING());
                    if (List == null || List.size() == 0) {
                        map.put("mrl", e.getMRL());
                        map.put("counts", e.getCOUNTS());
                        map.put("weight", e.getWEIGHT());
                        map.put("routeline", e.getROUTELINE());
                        map.put("compname", e.getCOMPNAME());
                    }
                    map.put("subPartGroup", List);
                    list.add(map);
                });
            }
            Map<String, Object> map = new HashMap<>();
            map.put("componentDrawingNumber", componentDrawingNumber);
            map.put("partGroup", list);
            resJson.put("data", map);
        } catch (Throwable e) {
            resJson.put("code", 500);
            resJson.put("message", "查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 查询对接线部件完工率 103
     *
     * @return
     */
    @Override
    public JSONObject getCompletionRateWiring() {
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("data", null);
        resJson.put("message", "查询成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
         /*   String sql = "WITH LatestPlan AS (\n" +
                    "    SELECT MOMEXTENSIONPLANID\n" +
                    "    FROM (\n" +
                    "             SELECT b.MOMEXTENSIONPLANID,\n" +
                    "                    ROW_NUMBER() OVER (\n" +
                    "                        PARTITION BY x.MOMLINEID\n" +
                    "                        ORDER BY NVL(b.MOMENDTIME, TO_DATE('2000-01-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS')) DESC\n" +
                    "                        ) AS rn\n" +
                    "             FROM DGMOMPTDGMOMGLSCZXBZBG b\n" +
                    "                      LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK x ON b.MOMHEADERCODE = x.MOMTUBECOILTOPCODE\n" +
                    "             WHERE b.MOMDATASTATE = 0\n" +
                    "               AND b.MOMHEADERCODE = b.MOMTAILCODE\n" +
//                    "               and b.MOMWORKSHOPID = 'ba78a506-8f9f-49d3-8632-e548746c7b56'\n" +
                    "               AND x.MOMLINEID IS NOT NULL\n" +
                    "         )\n" +
                    "    WHERE rn = 1 AND MOMEXTENSIONPLANID IS NOT NULL\n" +
                    "),\n" +
                    "     CalcBase AS (\n" +
                    "         SELECT\n" +
                    "             j.ID,\n" +
                    "             s.ID AS ORDERID,\n" +
                    "             s.MOMJOBNUMBER,\n" +
                    "             s.MOMPARTSDRAWINGNUMBER,\n" +
                    "             p.ID AS PLAN_ID,\n" +
                    "             p.MOMROOTNUMBER,\n" +
                    "             (COUNT(pm.ID) OVER (PARTITION BY p.ID) - 1) * p.MOMROOTNUMBER AS total,\n" +
                    "             ROW_NUMBER() OVER (PARTITION BY p.ID ORDER BY p.MOMROOTNUMBER) AS rn\n" +
                    "         FROM DGMOMPTDGMOMGLLJSCZXJCBJH j\n" +
                    "                  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON j.MOMPARTID = s.ID\n" +
                    "                  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB p ON s.ID = p.MOMPARTORDERPLANID\n" +
                    "                  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pm ON p.ID = pm.PARENTID AND pm.ID IS NOT NULL\n" +
                    "         WHERE j.ID IN (SELECT MOMEXTENSIONPLANID FROM LatestPlan)\n" +
                    "     ),\n" +
                    "     AggCalc AS (\n" +
                    "         SELECT\n" +
                    "             ID,\n" +
                    "             ORDERID,\n" +
                    "             MOMJOBNUMBER,\n" +
                    "             MOMPARTSDRAWINGNUMBER,\n" +
                    "             SUM(total) OVER (PARTITION BY ID, MOMJOBNUMBER, MOMPARTSDRAWINGNUMBER) AS PLANNUM,\n" +
                    "             ROW_NUMBER() OVER (PARTITION BY ID, MOMJOBNUMBER, MOMPARTSDRAWINGNUMBER ORDER BY total) AS rn2\n" +
                    "         FROM CalcBase\n" +
                    "         WHERE rn = 1\n" +
                    "     )\n" +
                    "         SELECT a.ID,\n" +
                    "                a.MOMJOBNUMBER,\n" +
                    "                a.MOMPARTSDRAWINGNUMBER,\n" +
                    "                a.PLANNUM,\n" +
                    "                (\n" +
                    "                    SELECT SUM(MOMCOMPLETEQUANTITY * MOMONEWELDJUNCTION)\n" +
                    "                    FROM DGMOMPTDGMOMGLLJSCZXJCBJH\n" +
                    "                    WHERE MOMPARTID = a.ORDERID\n" +
                    "                )                                                                                      AS REPORTEDNUM\n" +
                    "         FROM AggCalc a\n" +
                    "         WHERE a.rn2 = 1\n";*/
            String sql = "     SELECT MOMEXTENSIONPLANID MOMJOBNUMBER\n" +
                    "    FROM (\n" +
                    "             SELECT b.MOMEXTENSIONPLANID,\n" +
                    "                    x.MOMLINEID,\n" +
                    "                    ROW_NUMBER() OVER (\n" +
                    "                        PARTITION BY x.MOMLINEID\n" +
                    "                        ORDER BY NVL(x.MOMCREATEEDIT_CREATEDON,\n" +
                    "                                     TO_DATE('2000-01-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS')) DESC\n" +
                    "                        ) AS rn\n" +
                    "             FROM DGMOMPTDGMOMGLSCZXBZBG b\n" +
                    "                      LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK x ON b.MOMHEADERCODE = x.MOMTUBECOILTOPCODE\n" +
                    "             WHERE b.MOMDATASTATE = 0\n" +
                    "               AND b.MOMHEADERCODE = b.MOMTAILCODE\n" +
                    "               AND x.MOMLINEID IS NOT NULL\n" +
                    "         )\n" +
                    "    WHERE rn = 1\n" +
                    "      AND MOMEXTENSIONPLANID IS NOT NULL ";
            List<CompletionRateWiringVo> resList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CompletionRateWiringVo>() {
            });
            List<CompletionRateWiringVo> list = new ArrayList<>();
            for (CompletionRateWiringVo vo : resList) {
                String str = " SELECT res.MOMJOBNUMBER,\n" +
                        "       res.MOMPARTSDRAWINGNUMBER,\n" +
                        "       res.PLANNUM,\n" +
                        "       (SELECT SUM(MOMCOMPLETEQUANTITY * MOMONEWELDJUNCTION)\n" +
                        "        FROM DGMOMPTDGMOMGLLJSCZXJCBJH\n" +
                        "        WHERE MOMPARTID = res.ORDERID) AS REPORTEDNUM\n" +
                        "FROM (SELECT ID,\n" +
                        "             ORDERID,\n" +
                        "             PLAN_ID,\n" +
                        "             MOMJOBNUMBER,\n" +
                        "             MOMPARTSDRAWINGNUMBER,\n" +
                        "             SUM(total) OVER ( PARTITION BY ID,MOMJOBNUMBER, MOMPARTSDRAWINGNUMBER )                  plannum,\n" +
                        "             ROW_NUMBER() OVER ( PARTITION BY MOMJOBNUMBER, MOMPARTSDRAWINGNUMBER ORDER BY total ) AS rn\n" +
                        "      FROM (SELECT j.ID,\n" +
                        "                   s.ID                                                             AS ORDERID,\n" +
                        "                   s.MOMJOBNUMBER,\n" +
                        "                   s.MOMPARTSDRAWINGNUMBER,\n" +
                        "                   p.ID                                                             AS PLAN_ID,\n" +
                        "                   p.MOMROOTNUMBER,\n" +
                        "                   (COUNT(pm.ID) OVER ( PARTITION BY p.ID ) - 1) * p.MOMROOTNUMBER  AS total,\n" +
                        "                   ROW_NUMBER() OVER ( PARTITION BY p.ID ORDER BY p.MOMROOTNUMBER ) AS rn\n" +
                        "            FROM DGMOMPTDGMOMGLLJSCZXJCBJH j\n" +
                        "                     LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON j.MOMPARTID = s.ID\n" +
                        "                     LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB p ON s.ID = p.MOMPARTORDERPLANID\n" +
                        "                     LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pm ON p.ID = pm.PARENTID\n" +
                        "                AND pm.ID IS NOT NULL\n" +
                        "            WHERE j.ID = '" + vo.getMOMJOBNUMBER() + "'\n" +
                        "              AND j.MOMDATASTATE = 0\n" +
                        "              AND p.MOMDATASTATE = 0\n" +
                        "              AND pm.MOMDATASTATE = 0)\n" +
                        "      WHERE rn = 1) res\n" +
                        "where res.rn = 1 ";
                List<CompletionRateWiringVo> res = getBqlExecuter().executeSelectStatement(str, new BaseConvertToList<CompletionRateWiringVo>() {
                });
                list.addAll(res);
            }
            list.stream().forEach(e -> {
                BigDecimal reportedNum = e.getREPORTEDNUM();
                BigDecimal planNum = e.getPLANNUM();
                if (planNum != null && planNum.compareTo(BigDecimal.ZERO) != 0) {
                    BigDecimal completionRate = reportedNum.divide(planNum, 4, RoundingMode.HALF_UP);
                    e.setCompletionRate(completionRate.multiply(new BigDecimal(100)));
                } else {
                    e.setCompletionRate(BigDecimal.ZERO); // 避免除以 0，默认设置为 0
                }
            });
            resJson.put("data", list);
        } catch (Throwable e) {
            resJson.put("code", 500);
            resJson.put("message", "查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    @Override
    public JSONObject getGDHGYSJ(String workNumber, String componentDrawingNumber) {
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("data", null);
        resJson.put("message", "查询成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        if (StringUtils.isEmpty(workNumber) || StringUtils.isEmpty(componentDrawingNumber)) {
            resJson.put("code", 500);
            resJson.put("message", "参数不能为空！");
            return resJson;
        }
        try {
            String sql = " select WELDINGJOINTTOTALNUM fixedWeldingEdgesNumber,\n" +
                    "       BUTTJOINTNUM * 2 fixedWeldingChamfersNumber\n" +
                    "from DGMOMPTWORKSHOPSECTION\n" +
                    "where HASDELETED = 0\n" +
                    "  and PARTORDERPLANID IN (select ID\n" +
                    "                         from DGMOMPTDGMOMGLCLFSCGL\n" +
                    "                         where HASDELETED = 0\n" +
                    "                           and MOMJOBNUMBER = '" + workNumber + "'\n" +
                    "                           and MOMPARTSDRAWINGNUMBER = '" + componentDrawingNumber + "') ";
            List<GDHGYSJVo> resList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GDHGYSJVo>() {
            });
            resJson.put("data", CollectionUtils.isEmpty(resList) ? null : resList.get(0));
        } catch (Throwable e) {
            resJson.put("code", 500);
            resJson.put("message", "查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    @Override
    public Result<?> resultFeedback(ResultFeedback resultFeedback) {
        LogUtil.error(String.format("===============================回传入参：%s=======================", JSON.toJSONString(resultFeedback.toString())));
        if (ObjectUtil.isEmpty(resultFeedback)) {
            return Result.error("回传数据不能为空！");
        }
        if (resultFeedback.getProcessingTime() == null || resultFeedback.getProcessingTime().isEmpty()) {
            return Result.error("处理时间不能为空");
        }
        if (resultFeedback.getProblemNumber() == null || resultFeedback.getProblemNumber().isEmpty()) {
            return Result.error("问题单号不能为空");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            String sql = String.format(UPDATE_HC_RESULT_SQL,
                    resultFeedback.getProcessingTime(),
                    resultFeedback.getHandlingSuggestions(), resultFeedback.getProcessingResults(),
                    resultFeedback.getChangeOrderNumber(), resultFeedback.getHandlingNotes(),
                    resultFeedback.getDepartment(), resultFeedback.getPersonResponsible(),
                    resultFeedback.getHandlingSuggestions().equals("1") ? "2" : "1",
                    resultFeedback.getProblemNumber());
            getBqlExecuter().executeBqlStatement(sql);
            return Result.OK("数据回传成功");
        });
    }

    @Override
    public Map<String, Object> getMaterialSummary(MaterialSummaryInfo summaryInfo) throws Exception {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        if (ObjectUtil.isEmpty(summaryInfo) || summaryInfo.getWorkNumber() == null || summaryInfo.getComponentDrawingNumber() == null) {
            throw new Exception("查询参数不能为空！");
        }
        try {
            String sql = getMaterialSummarySql(summaryInfo);
            List<MaterialSummaryVo> resList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<MaterialSummaryVo>() {
            });
            if (CollectionUtils.isEmpty(resList)) {
                return Collections.emptyMap();
            }
            MaterialSummaryVo vo = resList.get(0);
            Map<String, Object> mainMap = new LinkedHashMap<>();
            mainMap.put("projectName", vo.getProjectName());
            mainMap.put("componentName", vo.getComponentName());
            mainMap.put("status", vo.getStatus());
            mainMap.put("totalweight", new BigDecimal(vo.getTotalweight()));
            List<Map<String, Object>> childList = resList.stream()
                    .map(item -> {
                        Map<String, Object> childMap = new HashMap<>(5);
                        childMap.put("materialName", item.getMaterialName());
                        childMap.put("materialSpecifications", item.getMaterialSpecifications());
                        childMap.put("materialGrade", item.getMaterialGrade());
                        childMap.put("unit", item.getUnit());
                        childMap.put("quantity", item.getQuantity());
                        return childMap;
                    })
                    .collect(Collectors.toList());
            mainMap.put("materialsSummaryTable", childList);
            return mainMap;
        } catch (Throwable e) {
            e.getLocalizedMessage();
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return new HashMap<>();
    }

    @Override
    public Result<?> argonArcWeldingReport(List<ArgonArcWeldingReportDto> list) {
//        LogUtil.error(String.format("=============================== 氩弧管板焊报工入参：%s=======================", JSON.toJSONString(list.toString())));
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("报工数据不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp lcp = LcpUtils.getLcp(EntityIdEnum.YHGBHBGJLMETAID.getMetaId());
            for (ArgonArcWeldingReportDto dto : list) {
                if (!existsDuplicate(dto)) {
                    IEntityData data = lcp.retrieveDefault();
                    ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                    HashMap<String, Object> changes = detail.getPropertyChanges();
                    changes.put("workNo", dto.getWorkNo());
                    changes.put("assemblyDrawingNo", dto.getAssemblyDrawingNo());
                    changes.put("partDrawingNo", dto.getPartDrawingNo());
                    changes.put("partName", dto.getPartName());
                    changes.put("equipmentName1", dto.getEquipmentName1());
                    changes.put("equipmentName2", dto.getEquipmentName2());
                    changes.put("weldingStartTime", DateConverter.parseDate(dto.getWeldingStartTime()));
                    changes.put("weldingEndTime", DateConverter.parseDate(dto.getWeldingEndTime()));
                    changes.put("actualWeldCount", dto.getActualWeldCount());
                    changes.put("currentVoltage", dto.getCurrentVoltage());
                    changes.put("weldingMaterial", dto.getWeldingMaterial());
                    changes.put("shift", dto.getShift());
                    changes.put("operator", dto.getOperator());
                    changes.put("actualWeldingTime", dto.getActualWeldingTime());
                    lcp.modify(detail);
                }
            }
            lcp.save();
            return Result.OK("数据接收成功");
        });
    }

    public boolean existsDuplicate(ArgonArcWeldingReportDto report) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(1) COUNT FROM DGMOMPTDGMOMGLSYMYHGBHBGJL WHERE 1=1 ");
        sql.append("AND workNo = '").append(report.getWorkNo()).append("' ");
        sql.append("AND assemblyDrawingNo = '").append(report.getAssemblyDrawingNo()).append("' ");
        sql.append("AND partDrawingNo = '").append(report.getPartDrawingNo()).append("' ");
        sql.append("AND partName = '").append(report.getPartName()).append("' ");
        sql.append("AND equipmentName1 = '").append(report.getEquipmentName1()).append("' ");
        sql.append("AND equipmentName2 = '").append(report.getEquipmentName2()).append("' ");
        sql.append("AND weldingStartTime = TO_DATE('").append(report.getWeldingStartTime()).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        sql.append("AND weldingEndTime = TO_DATE('").append(report.getWeldingEndTime()).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        sql.append("AND actualWeldCount = ").append(report.getActualWeldCount()).append(" ");
        sql.append("AND currentVoltage = '").append(report.getCurrentVoltage()).append("' ");
        sql.append("AND weldingMaterial = '").append(report.getWeldingMaterial()).append("' ");
        sql.append("AND shift = '").append(report.getShift()).append("' ");
        sql.append("AND operator = '").append(report.getOperator()).append("' ");
        sql.append("AND actualWeldingTime = '").append(report.getActualWeldingTime()).append("' ");
        Object count = getBqlExecuter().executeScalar(sql.toString());
        return count != null && Integer.valueOf(count.toString()) > 0;
    }

    public boolean existsSZKDuplicate(DeepHoleDrillReportDto dto) {

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(1) COUNT  FROM DGMOMPTDGMOMGLSYMSKZRWBGJL WHERE 1=1 ");
        sql.append("AND workNo = '").append(dto.getWorkNo()).append("' ");
        sql.append("AND assemblyDrawingNo = '").append(dto.getAssemblyDrawingNo()).append("' ");
        sql.append("AND partDrawingNo = '").append(dto.getPartDrawingNo()).append("' ");
        sql.append("AND partName = '").append(dto.getPartName()).append("' ");
        sql.append("AND drillingStartTime = TO_DATE('").append(dto.getDrillingStartTime()).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        sql.append("AND drillingEndTime = TO_DATE('").append(dto.getDrillingEndTime()).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        sql.append("AND actualDrillQty = ").append(dto.getActualDrillQty()).append(" ");
        sql.append("AND shift = '").append(dto.getShift()).append("' ");
        sql.append("AND operator = '").append(dto.getOperator()).append("' ");
        sql.append("AND actualProcessTime = ").append(dto.getActualProcessTime()).append(" ");
        Object count = getBqlExecuter().executeScalar(sql.toString());
        return count != null && Integer.valueOf(count.toString()) > 0;
    }


    @Override
    public Result<?> deepHoleDrillReport(List<DeepHoleDrillReportDto> list) {
//        LogUtil.error(String.format("===============================深孔钻任务报工入参：%s=======================", JSON.toJSONString(list.toString())));
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("报工数据不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp lcp = LcpUtils.getLcp(EntityIdEnum.SKZRWBGJLMETAID.getMetaId());
            for (DeepHoleDrillReportDto dto : list) {
                if (!existsSZKDuplicate(dto)) {
                    IEntityData data = lcp.retrieveDefault();
                    ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                    HashMap<String, Object> changes = detail.getPropertyChanges();
                    changes.put("workNo", dto.getWorkNo());
                    changes.put("assemblyDrawingNo", dto.getAssemblyDrawingNo());
                    changes.put("partDrawingNo", dto.getPartDrawingNo());
                    changes.put("partName", dto.getPartName());
                    changes.put("drillingStartTime", DateConverter.parseDate(dto.getDrillingStartTime()));
                    changes.put("drillingEndTime", DateConverter.parseDate(dto.getDrillingEndTime()));
                    changes.put("actualDrillQty", dto.getActualDrillQty());
                    changes.put("shift", dto.getShift());
                    changes.put("operator", dto.getOperator());
                    changes.put("actualProcessTime", dto.getActualProcessTime());
                    lcp.modify(detail);
                }
            }
            lcp.save();
            return Result.OK("数据接收成功");
        });
    }

    private String getMaterialSummarySql(MaterialSummaryInfo summaryInfo) {
        return "select scgl.MOMJOBNUMBER          jn,\n" +
                "       scgl.MOMPARTSDRAWINGNUMBER pd,\n" +
                "       scgl.SSBJID                id,\n" +
                "       scgl.MOMPROJECTNAME        projectName,\n" +
                "       scgl.MOMPARTSDRAWINGNAME   componentName,\n" +
                "       scgl.MOMTOTALWEIGHT        totalweight,\n" +
                "       case\n" +
                "           when scgl.MOMBY1 = 1 then '未开工'\n" +
                "           when scgl.MOMBY1 = 2 then '已开工'\n" +
                "           when scgl.MOMBY1 = 1 then '已完工'\n" +
                "           end as                 status,\n" +
                "       ms.MOMMRLNAME              materialName,\n" +
                "       ms.MOMMRLSPEC              materialSpecifications,\n" +
                "       ms.MOMMRLRAW               materialGrade,\n" +
                "       ms.MOMLON                  unit,\n" +
                "       ms.QUOTA                   quantity\n" +
                "from DGMOMPTDGMOMGLCLFSCGL scgl\n" +
                "         left join DGMOMPTDGMOMGLFGMMATERSUM ms on scgl.SSBJID = ms.SSBJGUID\n" +
                "where scgl.MOMJOBNUMBER = '" + summaryInfo.getWorkNumber() + "'\n" +
                "  and scgl.MOMPARTSDRAWINGNUMBER = '" + summaryInfo.getComponentDrawingNumber() + "'\n" +
                "  and scgl.HASDELETED = '0'\n" +
                "  and ms.MOMMRLNAME is not null\n" +
                "union all\n" +
                "select scgl.MOMJOBNUMBER          jn,\n" +
                "       scgl.MOMPARTSDRAWINGNUMBER pd,\n" +
                "       scgl.SSBJID                id,\n" +
                "       scgl.MOMPROJECTNAME        projectName,\n" +
                "       scgl.MOMPARTSDRAWINGNAME   componentName,\n" +
                "       scgl.MOMTOTALWEIGHT        totalweight,\n" +
                "       case\n" +
                "           when scgl.MOMBY1 = 1 then '未开工'\n" +
                "           when scgl.MOMBY1 = 2 then '已开工'\n" +
                "           when scgl.MOMBY1 = 1 then '已完工'\n" +
                "           end as                 status,\n" +
                "       ms.MATERIELNAME            materialName,\n" +
                "       ms.MATERIELSIZE            materialSpecifications,\n" +
                "       ms.CLPH                    materialGrade,\n" +
                "       ms.UNIT                    unit,\n" +
                "       ms.CONSUMPTIONQUOTA        quantity\n" +
                "from DGMOMPTDGMOMGLCLFSCGL scgl\n" +
                "         left join DGMOMPTDGMOMGLLJJNPLMCLHZB clhz on scgl.SSBJID = clhz.SSBJGUID\n" +
                "         left join DGMOMPTDGMOMGLNPLMCLHZMXB ms on clhz.ID = ms.PARENTID\n" +
                "where scgl.MOMJOBNUMBER = '" + summaryInfo.getWorkNumber() + "'\n" +
                "  and scgl.MOMPARTSDRAWINGNUMBER = '" + summaryInfo.getComponentDrawingNumber() + "'\n" +
                "  and scgl.HASDELETED = '0'\n" +
                "  and ms.MATERIELNAME is not null";
    }

    private String getSubPartGroupSql(String seqno, String workNumber, String componentDrawingNumber) {
        String sb = "  SELECT \n" +
                "       mrl,\n" +
                "       TO_NUMBER(GYSL)      COUNTS,\n" +
                "       TO_NUMBER(SUMWEIGHT) WEIGHT,\n" +
                "       ROUTELINE,\n" +
                "       COMPNAME\n" +
//                "       DRAWING\n" +
                "FROM DGMOMPTDGFGMCOMPONENT\n" +
                "WHERE SSBJGUID = (\n" +
                "    SELECT SSBJID\n" +
                "    FROM DGMOMPTDGMOMGLCLFSCGL\n" +
                "    WHERE MOMJOBNUMBER = '" + workNumber + "'\n" +
                "      AND MOMPARTSDRAWINGNUMBER = '" + componentDrawingNumber + "'\n" +
                "      AND MOMWORKSHOPLD = '" + EntityIdEnum.WORK_SHOP_ID_103.getMetaId() + "'\n" +
                ")\n" +
                "  AND REGEXP_LIKE(SEQNO, '^' || '" + seqno + "' || '/')\n" +
                "ORDER BY ZJLXH ";
        return sb;
    }

    /**
     * 接收出库转跨信息
     *
     * @param list
     * @return
     */
    @Override
    public JSONObject receiveOutboundTransferTasks(List<ReceiveOutboundTransferTaskDto> list) {
//        LogUtil.error(String.format("================接收出库转跨信息=================入参json如下：%s", JSON.toJSONString(list)));
        JSONObject resJson = new JSONObject();
        resJson.put("code", 100);
        resJson.put("message", "接收成功");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //出库转跨
        IStandardLcp ckzkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.CKZKRWMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (CollectionUtils.isEmpty(list)) {
            resJson.put("code", 500);
            resJson.put("message", "参数对象不能为空！");
            return resJson;
        }
        Integer taskID = list.get(0).getTaskID();
        String sql = "  SELECT COUNT(1) COUNT\n" +
                "FROM DGMOMPTDGMOMGLHQYCKZKRW\n" +
                "WHERE MOMDATASTATE = 0\n" +
                "  AND TASKID = '" + taskID + "' ";
        Object o = getBqlExecuter().executeScalar(sql);
        if (o != null && !"0".equals(o.toString())) {
            resJson.put("code", 500);
            resJson.put("message", "任务已经存在，请不要重复推送！");
            return resJson;
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (ReceiveOutboundTransferTaskDto data : list) {
                String momBLTaskId = data.getMomBLTaskId();
                IEntityData entityData = ckzkLcp.retrieveDefault();
                ModifyChangeDetail modifyChangeDetail = new ModifyChangeDetail(entityData.getID());
                modifyChangeDetail.getPropertyChanges().put("TaskID", data.getTaskID() == null ? "" : data.getTaskID().toString());
                modifyChangeDetail.getPropertyChanges().put("MomState", "0");
                modifyChangeDetail.getPropertyChanges().put("Stops", data.getStops() == null ? "" : data.getStops().toString());
                modifyChangeDetail.getPropertyChanges().put("PartNo", data.getPart_no() == null || "".equals(data.getPart_no()) ? "" : data.getPart_no());
                modifyChangeDetail.getPropertyChanges().put("PartDrawingNo", data.getPart_drawing_no() == null || "".equals(data.getPart_drawing_no()) ? "" : data.getPart_drawing_no());
                modifyChangeDetail.getPropertyChanges().put("MaterialQuality", data.getMaterial_quality() == null || "".equals(data.getMaterial_quality()) ? "" : data.getMaterial_quality());
                modifyChangeDetail.getPropertyChanges().put("OutsideDiameter", data.getOutside_diameter() == null ? BigDecimal.ZERO : new BigDecimal(data.getOutside_diameter().toString()));
                modifyChangeDetail.getPropertyChanges().put("WallThickness", data.getWall_thickness() == null ? BigDecimal.ZERO : new BigDecimal(data.getWall_thickness().toString()));
                modifyChangeDetail.getPropertyChanges().put("MaterialLength", data.getMaterial_length() == null ? BigDecimal.ZERO : new BigDecimal(data.getMaterial_length().toString()));
                modifyChangeDetail.getPropertyChanges().put("MaterialReallength", data.getMaterial_reallength() == null ? BigDecimal.ZERO : new BigDecimal(data.getMaterial_reallength().toString()));
                modifyChangeDetail.getPropertyChanges().put("Splicing", data.getSplicing() == null || "".equals(data.getSplicing()) ? "" : data.getSplicing());
                modifyChangeDetail.getPropertyChanges().put("broove1", data.getBroove_1() == null ? 0 : data.getBroove_1());
                modifyChangeDetail.getPropertyChanges().put("broove2", data.getBroove_2() == null ? 0 : data.getBroove_2());
                modifyChangeDetail.getPropertyChanges().put("jcid", data.getJcid());
                modifyChangeDetail.getPropertyChanges().put("MomBLTaskId", momBLTaskId);
                modifyChangeDetail.getPropertyChanges().put("MomMaterialName", data.getMaterialname());
                modifyChangeDetail.getPropertyChanges().put("Momzkid", data.getMomzkid());
                modifyChangeDetail.getPropertyChanges().put("MaterialNumber", data.getMaterial_number() == null ? BigDecimal.ZERO : new BigDecimal(data.getMaterial_number().toString()));
                modifyChangeDetail.getPropertyChanges().put("DemandQty", data.getDemandqty() == null ? BigDecimal.ZERO : new BigDecimal(data.getDemandqty().toString()));
                modifyChangeDetail.getPropertyChanges().put("ReturnQty", data.getReturnqty() == null ? BigDecimal.ZERO : new BigDecimal(data.getReturnqty().toString()));
                ckzkLcp.modify(modifyChangeDetail);
              /*  int flag = 0;
                if (momBLTaskId != null && !"".equals(momBLTaskId)) {
                    String sql = "  select ID\n" +
                            "from DGMOMPTDGMOMGLHQYCKZKRW\n" +
                            "where MOMDATASTATE = 0\n" +
                            "  and MOMBLTASKID = '" + momBLTaskId + "' ";
                    List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(sql);
                    if (dynamicResultRows != null && dynamicResultRows.size() > 0) {
                        flag = 1;
                    }
                }
                if (data.getJcid() != null && !"".equals(data.getJcid()) && flag == 0) {
                    String getJCJHIDByUUIDSql = " SELECT ID, " +
                            "       SUM(MOMPLANQUANTITY) OVER (PARTITION BY MOMBATNO) MOMPLANQUANTITY " +
                            " FROM DGMOMPTDGMOMGLLJSCZXJCBJH " +
                            " WHERE MOMDATASTATE = 0 " +
                            "  AND MOMBATNO = '" + data.getJcid() + "'";
                    List<AutomaticAssemblyWeldingLine> jcjhList = getBqlExecuter().executeSelectStatement(getJCJHIDByUUIDSql, new BaseConvertToList<AutomaticAssemblyWeldingLine>() {
                    });
                    if (jcjhList == null || jcjhList.size() == 0) {
                        resJson.put("data", null);
                        resJson.put("status", 500);
                        resJson.put("info", "本批次没找到接长计划！");
                        return resJson;
                    }
                    String jcid = jcjhList.get(0).getID();
                    String mainSql = getAutomaticAssemblyWeldingLineMainSql(jcid);
                    List<AutomaticAssemblyWeldingLine> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<AutomaticAssemblyWeldingLine>() {
                    });
                    String childSql = getAutomaticAssemblyWeldingLineChildSql(jcid);
                    List<ConnectionArray> childDataList = getBqlExecuter().executeSelectStatement(childSql, new BaseConvertToList<ConnectionArray>() {
                    });
                    if (mainDataList != null && mainDataList.size() != 0 && childDataList != null && childDataList.size() != 0) {
                        AutomaticAssemblyWeldingLine mainData = mainDataList.get(0);
                        List<ConnectionArray> collect = childDataList.stream().filter(e -> e.getMOMLENGTH().compareTo(new BigDecimal("1200")) <= 0).collect(Collectors.toList());
                        if (collect.size() == 1) {
                            ConnectionArray array = collect.get(0);
                            for (int i = 1; i < data.getMaterial_number() + 1; i++) {
                                IEntityData dgData = dgblLcp.retrieveDefault();
                                ModifyChangeDetail detail = new ModifyChangeDetail(dgData.getID());
                                detail.getPropertyChanges().put("MomJobNumber", mainData.getJOBNUMBER());
                                detail.getPropertyChanges().put("MomPartDrawingNumber", mainData.getPARTSDRAWINGNUMBER());
                                detail.getPropertyChanges().put("MomLenth", array.getMOMLENGTH());
                                detail.getPropertyChanges().put("MomMaterial", array.getMOMMATERIAL());
                                detail.getPropertyChanges().put("MomSpecifications", array.getMOMSPECIFICATION());
                                detail.getPropertyChanges().put("MomLeftChamfer", array.getMOMLEFTCHAMFER());
                                detail.getPropertyChanges().put("MomRightChamfer", array.getMOMRIGHTCHAMFER());
                                detail.getPropertyChanges().put("MomTaskState", "0");
                                detail.getPropertyChanges().put("MomJCID", data.getJcid());
                                detail.getPropertyChanges().put("MomPipeSegNum", i);
                                detail.getPropertyChanges().put("MomBLTaskId", data.getMomBLTaskId());
                                dgblLcp.modify(detail);
                            }
                        }
                        if (collect.size() == 2) {
                            collect = collect.stream()
                                    .sorted((p1, p2) -> Integer.compare(Integer.parseInt(p1.getMOMSERIALNUMBER()), Integer.parseInt(p2.getMOMSERIALNUMBER())))
                                    .collect(Collectors.toList());
                            int a = 0;
                            for (int i = 1; i < data.getMaterial_number() + 1; i++) {
                                for (ConnectionArray array : collect) {
                                    a++;
                                    IEntityData dgData = dgblLcp.retrieveDefault();
                                    ModifyChangeDetail detail = new ModifyChangeDetail(dgData.getID());
                                    detail.getPropertyChanges().put("MomJobNumber", mainData.getJOBNUMBER());
                                    detail.getPropertyChanges().put("MomPartDrawingNumber", mainData.getPARTSDRAWINGNUMBER());
                                    detail.getPropertyChanges().put("MomLenth", array.getMOMLENGTH());
                                    detail.getPropertyChanges().put("MomMaterial", array.getMOMMATERIAL());
                                    detail.getPropertyChanges().put("MomSpecifications", array.getMOMSPECIFICATION());
                                    detail.getPropertyChanges().put("MomLeftChamfer", array.getMOMLEFTCHAMFER());
                                    detail.getPropertyChanges().put("MomRightChamfer", array.getMOMRIGHTCHAMFER());
                                    detail.getPropertyChanges().put("MomTaskState", "0");
                                    detail.getPropertyChanges().put("MomJCID", data.getJcid());
                                    detail.getPropertyChanges().put("MomPipeSegNum", a);
                                    detail.getPropertyChanges().put("MomBLTaskId", data.getMomBLTaskId());
                                    dgblLcp.modify(detail);
                                }
                            }
                        }
                    }
                }*/
            }
            ckzkLcp.save();
            tran.commit();
            return resJson;
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("code", 500);
            resJson.put("message", "接收失败！" + e.getLocalizedMessage());
            return resJson;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String updateWeldingMaterialsDateSql(String inspectionCode, String periodValidity) {
        String sb = " UPDATE " +
                "    DGMOMPTDGMOMGLLJJCKGLKCMX " +
                "SET momPeriodValidity = TO_DATE('" + periodValidity + "', 'YYYY-MM-DD HH24:MI:SS'),MOMCREATEEDIT_LASTCHANGEDON = SYSDATE,MOMBY1 = NVL(MOMBY1, 0) + 1 " +
                "WHERE ID IN ( " +
                "    SELECT ID " +
                "    FROM DGMOMPTDGMOMGLLJJCKGLKCMX " +
                "    WHERE MOMDATASTATE = 0 " +
                "      AND MOMINSPECTIONCODE = '" + inspectionCode + "' " +
                ") ";
        return sb;
    }

    private String getPartPlanCompletedNumSql() {
        String sb = " SELECT res.MOMPARTSDRAWINGNAME, " +
                "       res.COMPLETENUMBER " +
                "FROM ( " +
                "         SELECT " +
                "                j.MOMCOMPLETEQUANTITY, " +
                "                s.MOMPARTSDRAWINGNAME, " +
                "                j.MOMONEWELDJUNCTION, " +
                "                SUM(j.MOMCOMPLETEQUANTITY * j.MOMONEWELDJUNCTION) " +
                "                    OVER (PARTITION BY s.MOMPARTSDRAWINGNAME)                                              COMPLETENUMBER, " +
                "                ROW_NUMBER() OVER (PARTITION BY s.MOMPARTSDRAWINGNAME ORDER BY j.MOMCOMPLETEQUANTITY DESC) rn " +
                "         FROM DGMOMPTDGMOMGLLJSCZXJCBJH j " +
                "                  left join DGMOMPTDGMOMGLCLFSCGL s on s.ID = j.MOMPARTID " +
                "         WHERE j.MOMDATASTATE = 0 " +
                "           AND s.HASDELETED = 0 " +
                "           AND s.MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56' " +
                "           AND s.MOMPLANYEAR = EXTRACT(YEAR FROM SYSDATE) " +
//                "           AND s.MOMPLANMONTHLY = '9' " +
                "           AND s.MOMPLANMONTHLY = EXTRACT(MONTH FROM SYSDATE) " +
                "     ) res " +
                "WHERE res.rn = 1 ";
        return sb;
    }

    private String getPartPlanNumberSql() {
        String sb = " SELECT b.MOMPARTSDRAWINGNAME, " +
                "       b.PARTPLANTOTALNUMER  " +
                "FROM ( " +
                "         SELECT res.MOMPARTSDRAWINGNAME, " +
                "                SUM(res.hks) OVER (PARTITION BY res.MOMPARTSDRAWINGNAME)                  PARTPLANTOTALNUMER, " +
                "                ROW_NUMBER() OVER (PARTITION BY res.MOMPARTSDRAWINGNAME ORDER BY res.hks) rn " +
                "         FROM ( " +
                "                  SELECT a.MOMPARTSDRAWINGNAME, " +
                "                         NVL(b.MOMROOTNUMBER, 0) * (COUNT(1) OVER (PARTITION BY b.ID ) - 1) hks, " +
                "                         ROW_NUMBER() OVER (PARTITION BY b.ID ORDER BY b.MOMROOTNUMBER)     rn " +
                "                  FROM DGMOMPTDGMOMGLLXWLGLLJPFB b " +
                "                           LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX c ON b.ID = c.PARENTID " +
                "                           LEFT JOIN DGMOMPTDGMOMGLCLFSCGL a ON a.ID = b.MOMPARTORDERPLANID " +
                "                  WHERE a.HASDELETED = 0 " +
                "                    AND b.MOMDATASTATE = 0 " +
                "                    AND a.MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56' " +
                "                    AND a.MOMPLANYEAR = EXTRACT(YEAR FROM SYSDATE) " +
//                "                    AND a.MOMPLANMONTHLY = '9' " +
                "                    AND a.MOMPLANMONTHLY = EXTRACT(MONTH FROM SYSDATE) " +
                "              ) res " +
                "         WHERE res.rn = 1 " +
                "     ) b " +
                "WHERE b.rn = 1 ";
        return sb;

    }

    private String getBLJHNumberSql() {
        String sb = " SELECT " +
                "       NVL(SUM(CASE WHEN SUBSTR(MOMPIPESECTION, LENGTH(MOMPIPESECTION), 1) = ',' " +
                "           THEN REGEXP_COUNT(MOMPIPESECTION, ',') * MOMNUMBER " +
                "           ELSE (REGEXP_COUNT(MOMPIPESECTION, ',') + 1) * MOMNUMBER " +
                "       END),0) TOTALNUMBER, " +
                "       NVL(SUM(CASE WHEN SUBSTR(MOMPIPESECTION, LENGTH(MOMPIPESECTION), 1) = ',' " +
                "                 THEN REGEXP_COUNT(MOMPIPESECTION, ',') * MOMBY2 " +
                "             ELSE (REGEXP_COUNT(MOMPIPESECTION, ',') + 1) * MOMBY2 " +
                "           END),0) COMPLETENUMBER " +
                "FROM DGMOMPTMOMGLLJWLGLPLJGQFB " +
                "WHERE MOMPLJLBID IN (SELECT DISTINCT b.MOMDISCHARGEID " +
                "                     FROM DGMOMPTDGMOMGLLJJJHGLBLJH b " +
                "                              LEFT JOIN DGMOMPTDGMOMGLCLFSCGL a ON a.ID = b.MOMPRODUCTIONORDERID " +
                "                     WHERE a.HASDELETED = 0 " +
                "                       AND a.MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56' " +
                "                       AND a.MOMPLANYEAR = EXTRACT(YEAR FROM SYSDATE) " +
//                "                       AND a.MOMPLANMONTHLY = '9' " +
                "                       AND a.MOMPLANMONTHLY = EXTRACT(MONTH FROM SYSDATE) " +
                "    ) " +
                "AND MOMDATASTATE = 0 ";
        return sb;
    }

    private List<LKMainDataVo> filterData(LKMainDataVo lkMainDataVo, List<LKMainDataVo> resList) {
        List<LKMainDataVo> filteredList = new ArrayList<>(resList);
        if (lkMainDataVo.getWarehouseID() != null && !"".equals(lkMainDataVo.getWarehouseID())) {
            filteredList = filteredList.stream()
                    .filter(e -> lkMainDataVo.getWarehouseID().equals(e.getWarehouseID()))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getPart_no() != null && !"".equals(lkMainDataVo.getPart_no())) {
            String partNo = lkMainDataVo.getPart_no();
            filteredList = filteredList.stream()
                    .filter(e -> e.getPart_no() != null && e.getPart_no().contains(partNo))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getPart_drawing_no() != null && !"".equals(lkMainDataVo.getPart_drawing_no())) {
            String partDrawingNo = lkMainDataVo.getPart_drawing_no();
            filteredList = filteredList.stream()
                    .filter(e -> e.getPart_drawing_no() != null && e.getPart_drawing_no().contains(partDrawingNo))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getComponent_no() != null && !"".equals(lkMainDataVo.getComponent_no())) {
            String componentNo = lkMainDataVo.getComponent_no();
            filteredList = filteredList.stream()
                    .filter(e -> e.getComponent_no() != null && e.getComponent_no().contains(componentNo))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getMaterial_quality() != null && !"".equals(lkMainDataVo.getMaterial_quality())) {
            String materialQuality = lkMainDataVo.getMaterial_quality();
            filteredList = filteredList.stream()
                    .filter(e -> e.getMaterial_quality() != null && e.getMaterial_quality().contains(materialQuality))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getOutside_diameter() != null && lkMainDataVo.getOutside_diameter().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal outsideDiameter = lkMainDataVo.getOutside_diameter();
            filteredList = filteredList.stream()
                    .filter(e -> e.getOutside_diameter() != null && e.getOutside_diameter().equals(outsideDiameter))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getWall_thickness() != null && lkMainDataVo.getWall_thickness().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal wallThickness = lkMainDataVo.getWall_thickness();
            filteredList = filteredList.stream()
                    .filter(e -> e.getWall_thickness() != null && e.getWall_thickness().equals(wallThickness))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getMaterial_length() != null && lkMainDataVo.getMaterial_length() > 0) {
            Integer materialLength = lkMainDataVo.getMaterial_length();
            filteredList = filteredList.stream()
                    .filter(e -> e.getMaterial_length() != null && e.getMaterial_length().equals(materialLength))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getMaterial_reallength() != null && lkMainDataVo.getMaterial_reallength() > 0) {
            Integer materialRealLength = lkMainDataVo.getMaterial_reallength();
            filteredList = filteredList.stream()
                    .filter(e -> e.getMaterial_reallength() != null && e.getMaterial_reallength().equals(materialRealLength))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getBroove_1() != null) {
            Integer broove1 = lkMainDataVo.getBroove_1();
            filteredList = filteredList.stream()
                    .filter(e -> broove1.equals(e.getBroove_1()))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getBroove_2() != null) {
            Integer broove2 = lkMainDataVo.getBroove_2();
            filteredList = filteredList.stream()
                    .filter(e -> broove2.equals(e.getBroove_2()))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getPipe_property() != null && !"".equals(lkMainDataVo.getPipe_property())) {
            String pipeProperty = lkMainDataVo.getPipe_property();
            filteredList = filteredList.stream()
                    .filter(e -> pipeProperty.equals(e.getPipe_property()))
                    .collect(Collectors.toList());
        }
        if (lkMainDataVo.getSplicing() != null && !"".equals(lkMainDataVo.getSplicing())) {
            String splicing = lkMainDataVo.getSplicing();
            if ("1".equals(splicing)) {
                filteredList = filteredList.stream()
                        .filter(e -> e.getSplicing() == null || "".equals(e.getSplicing()))
                        .collect(Collectors.toList());
            } else {
                filteredList = filteredList.stream()
                        .filter(e -> e.getSplicing() != null && e.getSplicing().contains(splicing))
                        .collect(Collectors.toList());
            }
        }
        return filteredList;
       /* if (lkMainDataVo.getWarehouseID() != null && !"".equals(lkMainDataVo.getWarehouseID())) {
            resList = resList.stream().filter(e -> e.getWarehouseID().equals(lkMainDataVo.getWarehouseID())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getPart_no() != null && !"".equals(lkMainDataVo.getPart_no())) {
            resList = resList.stream().filter(e -> e.getPart_no().contains(lkMainDataVo.getPart_no())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getPart_drawing_no() != null && !"".equals(lkMainDataVo.getPart_drawing_no())) {
            resList = resList.stream().filter(e -> e.getPart_drawing_no().contains(lkMainDataVo.getPart_drawing_no())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getComponent_no() != null && !"".equals(lkMainDataVo.getComponent_no())) {
            resList = resList.stream().filter(e -> e.getComponent_no().contains(lkMainDataVo.getComponent_no())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getMaterial_quality() != null && !"".equals(lkMainDataVo.getMaterial_quality())) {
            resList = resList.stream().filter(e -> e.getMaterial_quality().contains(lkMainDataVo.getMaterial_quality())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getOutside_diameter() != null && lkMainDataVo.getOutside_diameter().compareTo(BigDecimal.ZERO) > 0) {
            resList = resList.stream().filter(e -> e.getOutside_diameter().equals(lkMainDataVo.getOutside_diameter())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getWall_thickness() != null && lkMainDataVo.getWall_thickness().compareTo(BigDecimal.ZERO) > 0) {
            resList = resList.stream().filter(e -> e.getWall_thickness().equals(lkMainDataVo.getWall_thickness())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getMaterial_length() != null && lkMainDataVo.getMaterial_length() > 0) {
            resList = resList.stream().filter(e -> e.getMaterial_length().equals(lkMainDataVo.getMaterial_length())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getMaterial_reallength() != null && lkMainDataVo.getMaterial_reallength() > 0) {
            resList = resList.stream().filter(e -> e.getMaterial_reallength().equals(lkMainDataVo.getMaterial_reallength())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getBroove_1() != null) {
            resList = resList.stream().filter(e -> e.getBroove_1().equals(lkMainDataVo.getBroove_1())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getBroove_2() != null) {
            resList = resList.stream().filter(e -> e.getBroove_2().equals(lkMainDataVo.getBroove_2())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getPipe_property() != null) {
            resList = resList.stream().filter(e -> e.getPipe_property().equals(lkMainDataVo.getPipe_property())).collect(Collectors.toList());
        }
        if (lkMainDataVo.getSplicing() != null && !"".equals(lkMainDataVo.getSplicing())) {
            if ("1".equals(lkMainDataVo.getSplicing())) {
                resList = resList.stream().filter(e -> e.getSplicing() == null || "".equals(e.getSplicing())).collect(Collectors.toList());
            } else {
                resList = resList.stream().filter(e -> e.getSplicing().contains(lkMainDataVo.getSplicing())).collect(Collectors.toList());
            }
        }
        return resList;*/
    }

    private Map<String, Object> getRequestParameters(LKMainDataVo lkMainDataVo) {
        Map<String, Object> map = new HashMap<>();
        map.put("api_id", "1753012126183129090");
        Map<String, Object> childMap = new HashMap<>();
        childMap.put("WarehouseID", "");
        map.put("parameter", childMap);
        return map;
    }

    private List<LKMainDataVo> handleData(JSONArray res) {
        List<LKMainDataVo> resList = new ArrayList<>();
        for (int i = 0; i < res.size(); i++) {
            String warehouseID = ((JSONObject) res.get(i)).get("WarehouseID").toString();
            JSONArray racks = (JSONArray) ((JSONObject) res.get(i)).get("Racks");
            if (racks == null) {
                continue;
            }
            for (int j = 0; j < racks.size(); j++) {
                JSONObject object = (JSONObject) racks.get(j);
                LKMainDataVo lkMainDataVo = JSON.toJavaObject(object, LKMainDataVo.class);
                lkMainDataVo.setWarehouseID(warehouseID);
                resList.add(lkMainDataVo);
            }
        }
        return resList;
    }

    private String updateNonSplicedAreasById(String id, ComponentVo ywhData) {
        String sb = " UPDATE DGMOMPTDGFGMCOMPONENT  " +
                "  SET LEN = '" + ywhData.getLEN() + "', " +
                "  UDA2C = '" + ywhData.getUDA2C() + "', " +
                "  UNWELDABLEAREA = '" + ywhData.getUNWELDABLEAREA() + "', " +
                "  BENDREGION = '" + ywhData.getBENDREGION() + "'  " +
                "WHERE " +
                " ID = '" + id + "' ";
        return sb;
    }

    private String getDetailBySSBJGUID(String ssbjguid) {
        String sb = " SELECT " +
                " ID, " +
                " ZJLXH, " +
                " LEN, " +
                " UDA2C, " +
                " UNWELDABLEAREA, " +
                " BENDREGION  " +
                "FROM " +
                " DGMOMPTDGFGMCOMPONENT  " +
                "WHERE " +
                " SSBJGUID = '" + ssbjguid + "'  " +
                " AND ( BENDREGION IS NOT NULL OR UNWELDABLEAREA IS NOT NULL )  " +
                "ORDER BY " +
                " ZJLXH ";
        return sb;
    }

    public String getToBeUpdatedSSBJGUIDByPlMainId(String plMainId) {
        String sb = " SELECT " +
                " s.SSBJID  " +
                "FROM " +
                " DGMOMPTMOMGLLJWLGLPLJLB p " +
                " JOIN DGMOMPTDGMOMGLCLFSCGL s ON p.MOMPRODUCTIONORDERID = s.ID  " +
                "WHERE " +
                " s.HASDELETED = 0  " +
                " AND p.MOMDATASTATE = 0  " +
                " AND p.MOMPRODUCTIONORDERID = '" + plMainId + "' ";
        return sb;
    }

    public String getYWHNonSplicedAreasByPartDrawing(String partDrawing) {
        String sb = " SELECT " +
                " SSBJGUID  " +
                "FROM " +
                " DGMOMPTDGFGMCOMPONENT  " +
                "WHERE " +
                " SSBJGUID IN ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + partDrawing + "' )  " +
                " AND ( BENDREGION IS NOT NULL OR UNWELDABLEAREA IS NOT NULL )  " +
                "GROUP BY " +
                " SSBJGUID ";
        return sb;
    }

    //获取自动组焊线任务数据
    private String getAutomaticAssemblyWeldingLineMainSql(String extensionPlanId) {
        String sb = " SELECT " +
                " j.ID, " +
                " j.MOMBATCHPRODUCTIONORDERID, " +
                " j.MOMPRODUCTIONLINESID, " +
                " j.MOMDISPATCHINGDETAILORDERID, " +
                " j.MOMLENGTH, " +
                " j.MOMSPELLINGDETAIL, " +
                " j.MOMSPELLINGID, " +
                " TO_CHAR(j.MOMPLANSTARTTIME,'YYYY-MM-DD HH24:MI:SS') MOMPLANSTARTTIME, " +
                " TO_CHAR(j.MOMPLANENDTIME,'YYYY-MM-DD HH24:MI:SS') MOMPLANENDTIME, " +
                " j.MOMPLANQUANTITY, " +
                " o.JOBNUMBER, " +
                " o.PARTSDRAWINGNUMBER, " +
                " o.COMPONENTDRAWINGNUMBER, " +
                " b.BEGINDATE, " +
                " b.ENDDATE, " +
                " d.SEQUENCENO, " +
                " c.MOMCLASSESNAME " +
                " FROM DGMOMPTDGMOMGLLJSCZXJCBJH j " +
                " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b on j.MOMBATCHPRODUCTIONORDERID = b.ID " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o on j.MOMPRODUCTIONORDERID = o.ID " +
                " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL d on j.MOMDISPATCHLISTDETAILID = d.ID   " +
                " LEFT JOIN DGMOMPTDGYJYCLASSESMANAGE c on j.MOMCLASSESID = c.ID " +
                " WHERE  " +
                " j.MOMDATASTATE = 0 " +
                " AND o.HASDELETED = 0 " +
                " AND b.HASDELETED = 0 " +
                " AND j.ID = '" + extensionPlanId + "'";
        return sb;
    }

    //获取自动组焊线任务数据
    private String getAutomaticAssemblyWeldingLineChildSql(String extensionPlanId) {
        String sb = " SELECT   " +
                "  m.ID,  " +
                "  m.MOMSERIALNUMBER,  " +
                "  m.MOMLENGTH,  " +
                "  m.MOMSPECIFICATION,  " +
                "  m.MOMMATERIAL,  " +
                "  m.MOMLEFTCHAMFER,  " +
                "  m.MOMRIGHTCHAMFER,  " +
                "  p.MOMCOMPONENTDRAWINGNO,   " +
                "  p.MOMJOBNUMBER," +
                "  p.MOMPARTDRAWINGNO," +
                "  m.MOMISSTANDARDEND," +
                "  m.MOMORIENTATION  " +
                "  FROM  " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFBMX m  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB p ON m.PARENTID = p.ID   " +
                "  WHERE  " +
                "  p.ID = ( SELECT j.MOMSPELLINGID FROM DGMOMPTDGMOMGLLJSCZXJCBJH j WHERE j.MOMDATASTATE = 0 AND j.ID = '" + extensionPlanId + "' ) " +
                "  ORDER BY TO_NUMBER(m.MOMSERIALNUMBER) ASC ";
        return sb;
    }

    /**
     * 自动组焊线任务 103
     *
     * @param map
     * @throws UnsupportedEncodingException
     */
    public String PostProductionPlanDJX(Map<String, Object> map) throws UnsupportedEncodingException {
        String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.103.PostProductionPlanDJX";
        String str = HttpRequest
                .post(url)
                .header("content-Type", "application/json")
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.mdc.103.PostProductionPlanDJX")
                .body(JSONObject.toJSONString(map))
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        return code;
    }
}

