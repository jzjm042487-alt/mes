package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.service.impl;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.entity.WeldQcTaskEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.service.AttachmentWeldService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.vo.ComponentVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.vo.PartInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.constants.ApiPathConstants;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.query.ComponentQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import io.iec.edp.caf.boot.context.CAFContext;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Title: AttachmentWeldServiceImpl.java
 * @Description:
 * @author: sym
 * @date: 2026/4/22 15:29
 */
@Service
public class AttachmentWeldServiceImpl extends BaseService implements AttachmentWeldService {

    @Override
    public IBqlExecuter getBqlExecuter() {
        IBqlExecuter bqlExecuter = super.getBqlExecuter();
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    public static final String BATCHREVOKE_SQL = "   delete\n" +
            "from DGMOMPTWELDQCTASK\n" +
            "where ID in (%s)";

    @Override
    public Result<?> queryPart(ComponentQuery query) {
        if (query == null || query.getPageNum() == null || query.getPageSize() == null) {
            return Result.error("分页信息不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = queryPartSql(query);
            List<PartInfoVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<PartInfoVo>() {
            });

            String partCountSql = queryPartCountSql(query);
            Object o = getBqlExecuter().executeScalar(partCountSql);
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    private String queryPartCountSql(ComponentQuery query) {
        String s = buildPartFilterConditions(query);
        String selectColumns = "   COUNT(1) COUNT \n";
        String fromWhere = " FROM DGMOMPTDGMOMGLCLFSCGL\n" +
                "WHERE HASDELETED = 0\n" + s;
        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }

    private String queryPartSql(ComponentQuery query) {
        String s = buildPartFilterConditions(query);
        String selectColumns = "    ID,\n" +
                "    MOMJOBNUMBER jobNumber,\n" +
                "    MOMPARTSDRAWINGNUMBER partDrawingNumber,\n" +
                "    MOMWORKSHOPLD momWorkShopId,\n" +
                "    MOMPROJECTNAME momProjectName,\n" +
                "    MOMPARTSDRAWINGNAME momPartsDrawingName\n";
        String fromWhere = " FROM DGMOMPTDGMOMGLCLFSCGL\n" +
                "where HASDELETED = 0\n" + s;
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", query.getPageNum(), query.getPageSize());
        return sql;
    }

    private String buildPartFilterConditions(ComponentQuery query) {
        String factoryId = new CommonMethods().getDefaultFactoryId();
        StringBuilder filter = new StringBuilder();
        if (isNotBlank(query.getJobNumber())) {
            filter.append(" AND MOMJOBNUMBER LIKE '%").append(escapeSql(query.getJobNumber())).append("%' ");
        }
        if (isNotBlank(query.getPartDrawingNum())) {
            filter.append(" AND MOMPARTSDRAWINGNUMBER LIKE '%").append(escapeSql(query.getPartDrawingNum())).append("%' ");
        }
        if (isNotBlank(factoryId)) {
            filter.append(" AND MOMWORKSHOPLD in (" + factoryId + ") ");
        }
        return filter.toString();
    }

    @Override
    public Result<?> queryComponent(ComponentQuery query) {
        if (query == null || StringConvertUtil.isEmpty(query.getPartDrawingNum())) {
            return Result.error("查询参数部件图号不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = queryComponentSql(query);
            List<ComponentVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ComponentVo>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    private String queryComponentSql(ComponentQuery query) {
        return " select q.ID,\n" +
                "       NVL(q.PLMNAME, q.COMPNAME) compName,\n" +
                "       q.DRAWING,\n" +
                "       q.QTY,\n" +
                "       q.MRL,\n" +
                "       case when q.DIAMETER is null  then q.PLMGUIGE\n" +
                "            else q.WALLTHICK end as WALLTHICK,\n" +
                "       q.DIAMETER,\n" +
                "       q.SEQNO\n" +
                "from DGMOMPTDGFGMCOMPONENT q\n" +
                "where q.SEQNO !='0' AND  q.SSBJGUID = (SELECT SSBJGUID\n" +
                "                  FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                  WHERE DRAWING = '" + query.getPartDrawingNum() + "'\n" +
                "                  ORDER BY SSBJBB DESC\n" +
                "                      FETCH FIRST 1 ROW ONLY)\n" +
                "order by q.ZJLXH ";
    }


    @Override
    public Result<?> save(List<WeldQcTaskEntity> list) {
        if (CollectionUtil.isEmpty(list)) {
            return Result.error("保存数据不能为空");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp qcTaskLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.QCTASKMETAID.getMetaId());
            for (WeldQcTaskEntity task : list) {
                String mainId = isNotBlank(task.getId()) ? task.getId() : qcTaskLcp.retrieveDefault().getID();
                ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                HashMap<String, Object> changes = detail.getPropertyChanges();
                changes.put("taskStatus", task.getTaskStatus());
                changes.put("flawNode", task.getFlawNode());
                changes.put("flawType", task.getFlawType());
                changes.put("jobNumber", task.getJobNumber());
                changes.put("partDrawingNumber", task.getPartDrawingNumber());
                changes.put("baseMetalId", task.getBaseMetalId());
                changes.put("sonMetalId", task.getSonMetalId());
                changes.put("baseMetal", task.getBaseMetal());
                changes.put("baseMetalDiameter", task.getBaseMetalDiameter());
                changes.put("baseMetalThickness", task.getBaseMetalThickness());
                changes.put("sonMetal", task.getSonMetal());
                changes.put("sonMetalDiameter", task.getSonMetalDiameter());
                changes.put("sonMetalThickness", task.getSonMetalThickness());
                changes.put("groove", task.getGroove());
                changes.put("weldingMethod", task.getWeldingMethod());
                changes.put("qcStandardId", task.getQcStandardId());
                changes.put("qcStandardName", task.getQcStandardName());
                changes.put("samplingProportion", task.getSamplingProportion() == null ? 0 : task.getSamplingProportion().intValue());
                changes.put("currentWorker", task.getCurrentWorker());
                changes.put("weldTypeName", task.getWeldTypeName());
                changes.put("weldTypeId", task.getWeldTypeId());
                changes.put("weldCode", task.getWeldCode());
                changes.put("weldTotalNum", task.getWeldTotalNum() == null ? 0 : task.getWeldTotalNum().intValue());
                changes.put("momWorkshopId", task.getMomWorkshopId());
                changes.put("qcTaskType", task.getQcTaskType());
                changes.put("pDrawingNumber", task.getPDrawingNumber());
                changes.put("sDrawinglNumber", task.getSDrawinglNumber());
                changes.put("pDrawingName", task.getPDrawingName());
                changes.put("sDrawingName", task.getSDrawingName());
                changes.put("qcPointTypeName", task.getQcPointTypeName());
                changes.put("partDrawingName", task.getPartDrawingName());
                changes.put("projectName", task.getProjectName());
                changes.put("partOrderId", task.getPartOrderId());
                changes.put("assemblyBatchNo", task.getAssemblyBatchNo());
                changes.put("componentNum", task.getComponentNum() == null ? 0 : task.getComponentNum().intValue());
                changes.put("pComponentNum", task.getPComponentNum() == null ? 0 : task.getPComponentNum().intValue());
                changes.put("sComponentNum", task.getSComponentNum() == null ? 0 : task.getSComponentNum().intValue());
                changes.put("hfxs", task.getHfxs());
                changes.put("componentDrawingNumber", task.getComponentDrawingNumber());
                changes.put("weldPicId", task.getWeldPicId());
                changes.put("remark", task.getRemark());
                qcTaskLcp.modify(detail);
            }
            qcTaskLcp.save();
            return Result.OK("保存成功！");
        });
    }

    private String receiveSurfaceEntrustment(List<Map<String, Object>> requestList) throws Exception {
        String jsonString = JSON.toJSONString(requestList, SerializerFeature.WriteMapNullValue);
        LogUtil.error(String.format("请求数据json对象%s", jsonString));
        String responseStr = HttpRequest.post(ApiPathConstants.BMWT_ADD_102_URL)
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.wqis.api.receiveSurfaceEntrustment")
                .header("Content-Type", "application/json")
                .body(JSON.toJSONString(requestList))
                .execute()
                .body();
        LogUtil.error(String.format("调用表面委托新增接口响应：{%s}", responseStr));
        if (responseStr == null || responseStr.isEmpty()) {
            throw new Exception("调用表面委托新增：响应信息为空！");
        }
        JSONObject responseJson = JSON.parseObject(responseStr);
        Integer code = responseJson.getInteger("code");
        String message = responseJson.getString("msg");
//        Boolean data = responseJson.getBoolean("data");
        JSONArray data = responseJson.getJSONArray("data");
        if (code == null || code != 200) {
            throw new Exception(String.format("调用表面委托新增接口失败，code：%s，message：%s", code, message));
        }
        if (message != null && !message.trim().isEmpty()) {
            LogUtil.error(String.format("表面委托新增返回信息：{%s}", message));
        }
        return Optional.ofNullable(data)
                .filter(arr -> !arr.isEmpty())
                .map(arr -> arr.getJSONObject(0))
                .map(obj -> obj.getString("id"))
                .orElse("");
    }

    @Override
    public Result<?> queryDetail(ComponentQuery query) {
        if (query == null || StringConvertUtil.isEmpty(query.getPartOrderId())) {
            return Result.error("部件订单id不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = queryDetailSql(query);
            if (isNotBlank(query.getDelegateIssue())) {
                sql += " AND q.delegateIssue = '" + query.getDelegateIssue() + "' ";
            }
            List<WeldQcTaskEntity> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeldQcTaskEntity>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }


    private String queryDetailSql(ComponentQuery query) {
        return " SELECT\n" +
                "q.id,\n" +
                "q.taskStatus,\n" +
                "q.flawNode,\n" +
                "q.flawType,\n" +
                "q.currentWorker,\n" +
                "q.jobNumber,\n" +
                "q.partDrawingNumber,\n" +
                "q.baseMetalId,\n" +
                "q.sonMetalId,\n" +
                "q.baseMetal,\n" +
                "q.baseMetalDiameter,\n" +
                "q.baseMetalThickness,\n" +
                "q.sonMetal,\n" +
                "q.sonMetalDiameter,\n" +
                "q.sonMetalThickness,\n" +
                "q.groove,\n" +
                "q.weldingMethod,\n" +
                "q.qcStandardId,\n" +
                "q.qcStandardName,\n" +
                "q.samplingProportion,\n" +
                "q.weldTypeName,\n" +
                "q.weldTypeId,\n" +
                "q.weldCode,\n" +
                "q.weldTotalNum,\n" +
                "q.momWorkshopId,\n" +
                "q.qcTaskType,\n" +
                "q.pDrawingNumber,\n" +
                "q.sDrawinglNumber,\n" +
                "q.pDrawingName,\n" +
                "q.sDrawingName,\n" +
                "q.qcPointTypeName,\n" +
                "q.partDrawingName,\n" +
                "q.projectName,\n" +
                "q.partOrderId,\n" +
                "q.assemblyBatchNo,\n" +
                "q.componentNum,\n" +
                "q.pComponentNum,\n" +
                "q.sComponentNum,\n" +
                "q.delegateIssue,\n" +
                "q.hfxs,\n" +
                "q.remark,\n" +
                "q.weldPdfFileId,\n" +
                "q.entrustId,\n" +
                "q.weldPicId,\n" +
                "j.MOMDIAGRAM diagram,\n" +
                "j.MOMDIAGRAMNAME diagramName,\n" +
                "j.MOMDIAGRAMCODE diagramCode,\n" +
                "q.componentDrawingNumber\n" +
                "FROM DGMOMPTWELDQCTASK q \n" +
                "     LEFT JOIN  DGMOMPTDGMOMGLLJTSJT  j ON j.id = q.weldPicId \n" +
                "WHERE\n" +
                "    q.PARTORDERID = '" + query.getPartOrderId() + "'\n" +
                "    AND q.QCTASKTYPE = '9' ";
    }


    @Override
    public Result<?> batchRevoke(List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return Result.error("请选择需要撤回的数据");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            String s = String.format(BATCHREVOKE_SQL, StringConvertUtil.listConvertInString(ids));
            int i = getBqlExecuter().executeBqlStatement(s);
            if (i == 0) {
                throw new Exception("撤回失败，数据不存在或已被删除，请刷新再试！");
            }
            return Result.OK("撤回成功！");
        });
    }

    @Override
    public Result<?> uploadPDFToSZXT(Attachment attachment, String taskIdsJson) {
        if (attachment == null || StringConvertUtil.isEmpty(taskIdsJson)) {
            return Result.error("请上传PDF文件！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp qcTaskLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.QCTASKMETAID.getMetaId());
            List<String> taskIds = JSON.parseArray(taskIdsJson, String.class);
            InputStream inputStream = attachment.getDataHandler().getInputStream();
            String fileName = attachment.getContentDisposition().getParameter("filename");
            fileName = new String(fileName.getBytes("ISO-8859-1"), "UTF-8");
            String fileId = uploadToSZXT(inputStream, fileName);
            for (String taskId : taskIds) {
                ModifyChangeDetail detail = new ModifyChangeDetail(taskId);
                detail.getPropertyChanges().put("weldPdfFileId", fileId);
                qcTaskLcp.modify(detail);
            }
            qcTaskLcp.save();
            return Result.OK(fileId);
        });
    }

    private String uploadToSZXT(InputStream inputStream, String fileName) throws Exception {
        String suffix = ".pdf";
        if (StrUtil.isNotBlank(fileName) && fileName.contains(".")) {
            suffix = fileName.substring(fileName.lastIndexOf("."));
        }
        File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);
        try {
            FileUtil.writeFromStream(inputStream, tempFile);
            Map<String, String> header = new HashMap<>();
            header.put("ClientId", "com.dec.mfg.mom");
            header.put("OperationCode", "com.dec.mfg.wqis.api.uploadSingleFileAndReturnId");
            header.put("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f");
            header.put("X-ECC-Current-Tenant", "921184");
            LogUtil.error(String.format("数字系统pdf上传接口请求参数，url={%s}, body={%s}, headers={%s}", ApiPathConstants.UPLOAD_PDF_TO_SZXT_102_URL, fileName, header));
            String responseStr = HttpRequest.post(ApiPathConstants.UPLOAD_PDF_TO_SZXT_102_URL)
                    .addHeaders(header)
                    .form("multipartFile", tempFile)
                    .execute()
                    .body();
            LogUtil.error(String.format("数字系统pdf上传接口响应结果，{%s}", responseStr));
            JSONObject jsonObject = JSON.parseObject(responseStr);
            Integer code = jsonObject.getInteger("code");
            if (code != 200) {
                throw new Exception("上传文件到数字系统失败，接口响应：" + responseStr);
            }
            String data = jsonObject.getString("data");
            if (isNotBlank(data)) {
                return data;
            }else {
                throw new Exception("未返回文件号，接口响应：" + responseStr);
            }
        } finally {
            FileUtil.del(tempFile);
        }
    }

    @Override
    public Result<?> surfaceEntrustment(List<WeldQcTaskEntity> list) {
        if (CollectionUtil.isEmpty(list)) {
            return Result.error("保存数据不能为空");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp qcTaskLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.QCTASKMETAID.getMetaId());
            Map<String, List<WeldQcTaskEntity>> groupMap = list.stream()
                    .collect(Collectors.groupingBy(item ->
                            item.getJobNumber() + "_" + item.getPartDrawingName() + "_" + item.getPartDrawingNumber() + "_"
                                    + Optional.ofNullable(item.getGroove()).orElse("") + "_"
                                    // 探伤部位 = 焊缝类型名称
                                    + Optional.ofNullable(item.getWeldTypeName()).orElse("") + "_"
                                    + Optional.ofNullable(item.getQcStandardName()).orElse("") + "_"
                                    + Optional.ofNullable(item.getWeldingMethod()).orElse("") + "_"
                                    + Optional.ofNullable(item.getRemark()).orElse("") + "_"
                                    + Optional.ofNullable(item.getFlawType()).orElse("")
                    ));
            List<Map<String, Object>> requestList = new ArrayList<>();
            for (List<WeldQcTaskEntity> groupList : groupMap.values()) {
                WeldQcTaskEntity first = groupList.get(0);
                Map<String, Object> mainMap = new HashMap<>();
                mainMap.put("jobNo", first.getJobNumber());
                // 部件名称
                mainMap.put("partName", first.getPartDrawingName());
                // 部件图号
                mainMap.put("figureNumber", first.getPartDrawingNumber());
                // 委托单位（自己赋值）
                mainMap.put("entrustingUnit", "自贡管子检查站");
                // 坡口形式
                mainMap.put("grooveType", first.getGroove());
                // 探伤部位 = 焊缝类型名称
                mainMap.put("detectionPart", first.getWeldTypeName());
                // 验收标准
                mainMap.put("acceptStandard", first.getQcStandardName());
                // 焊接方法
                mainMap.put("weldingMethod", first.getWeldingMethod());
                //pdfId
                mainMap.put("pdfId", first.getWeldPdfFileId());
                // 创建人
                mainMap.put("creatorName", CAFContext.current.getCurrentSession().getUserName());
                // 表面质量
//                mainMap.put("surfaceState", "");
                // 探伤方法
                mainMap.put("detectionMethod", first.getFlawType());
                // 备注
                mainMap.put("remarkText", first.getRemark());
                List<Map<String, Object>> detailList = new ArrayList<>();
                for (WeldQcTaskEntity detail : groupList) {
                    Map<String, Object> detailMap = new HashMap<>();
                    // MOM探伤任务id
                    detailMap.put("momId", detail.getId());
                    // 零件图号
                    detailMap.put("partFigureNumber", detail.getComponentDrawingNumber());
                    // 母材材质
                    detailMap.put("material", detail.getBaseMetal());
                    // 母材规格
                    detailMap.put("specification", Optional.ofNullable(detail.getBaseMetalDiameter()).orElse("") + "×" + Optional.ofNullable(detail.getBaseMetalThickness()).orElse(""));
                    // 母材名称
                    detailMap.put("componentName", detail.getPDrawingName());
                    // 母材图号
                    detailMap.put("componentFigureNumber", detail.getPDrawingNumber());
                    // 子材材质
                    detailMap.put("subMaterial", detail.getSonMetal());
                    //简图id
                    detailMap.put("weldPicId", detail.getWeldPicId());
                    //简图base64编码
                    detailMap.put("diagram", detail.getDiagram());
                    // 子材规格
                    String subSpecification;
                    if (detail.getSonMetalDiameter() != null) {
                        subSpecification = "φ" + detail.getSonMetalDiameter() + "×" + Optional.ofNullable(detail.getSonMetalThickness()).orElse("");
                    } else {
                        subSpecification = Optional.ofNullable(detail.getSonMetalThickness()).map(Object::toString).orElse("");
                    }
                    detailMap.put("subSpecification", subSpecification);
                    // 检测焊缝数量
                    BigDecimal detectionNumber = BigDecimal.ZERO;
                    if (detail.getWeldTotalNum() != null
                            && detail.getSamplingProportion() != null) {
                        detectionNumber = detail.getWeldTotalNum()
                                .multiply(detail.getSamplingProportion())
                                .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP);
                    }
                    detailMap.put("detectionNumber", detectionNumber.toString());
                    // 检测比例
                    detailMap.put("surfaceDetectionRatio", detail.getSamplingProportion() == null ? "0" : detail.getSamplingProportion().toString());
                    // 总屏数
                    detailMap.put("screenCount", detail.getComponentNum() == null ? "0" : detail.getComponentNum().toString());
                    // 焊缝总数
                    detailMap.put("totalQuantity", detail.getWeldTotalNum() == null ? "0" : detail.getWeldTotalNum().toString());
                    // 附件数量
                    detailMap.put("attachmentQuantity", "");
                    // 每屏附件数量
                    detailMap.put("attachmentPerScreen",
                            detail.getSComponentNum() != null && detail.getComponentNum() != null
                                    ? detail.getSComponentNum()
                                    .subtract(detail.getComponentNum())
                                    .setScale(2, RoundingMode.HALF_UP)
                                    .toString()
                                    : "");
                    // 子材图号
                    detailMap.put("subPartFigureNumber", detail.getSDrawinglNumber());
                    // 子材名称
                    detailMap.put("subPartName", detail.getSDrawingName());
                    // 检测方法
                    detailMap.put("detectionMethod", detail.getFlawType());
                    // 探伤节点
                    detailMap.put("detectionOccasion", detail.getFlawNode());
                    detailList.add(detailMap);
                }
                mainMap.put("detailList", detailList);
                requestList.add(mainMap);
            }
            String s = receiveSurfaceEntrustment(requestList);
            for (WeldQcTaskEntity task : list) {
                String mainId = isNotBlank(task.getId()) ? task.getId() : qcTaskLcp.retrieveDefault().getID();
                ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                HashMap<String, Object> changes = detail.getPropertyChanges();
                //委托下发状态 0：未下发  1：已下发
                changes.put("delegateIssue", "1");
                //委托单ID
                changes.put("entrustId", s);
                qcTaskLcp.modify(detail);
            }
            qcTaskLcp.save();
            String jsonString = JSON.toJSONString(requestList, SerializerFeature.WriteMapNullValue);
            return Result.OK(jsonString);
        });
    }
}
