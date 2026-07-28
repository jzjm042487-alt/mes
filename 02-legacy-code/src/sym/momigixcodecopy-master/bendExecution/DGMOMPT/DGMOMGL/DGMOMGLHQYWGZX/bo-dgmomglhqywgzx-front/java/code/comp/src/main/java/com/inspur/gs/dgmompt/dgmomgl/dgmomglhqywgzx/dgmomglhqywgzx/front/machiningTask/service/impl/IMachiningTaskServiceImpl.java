package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.constants.ApiPathConstants;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query.CompQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query.PlanListQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query.SelectCompQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.service.IMachiningTaskService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.LcpUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.Sm3Tools;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import io.iec.edp.caf.sysmanager.api.data.user.User;
import io.micrometer.core.instrument.util.StringUtils;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class IMachiningTaskServiceImpl extends BaseService implements IMachiningTaskService {

    @Override
    public IBqlExecuter getBqlExecuter() {
        IBqlExecuter executer = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        executer.getOptions().setOptionType(OptionType.ExecuteSql);
        return executer;
    }

    private static final int CODE_LENGTH = 6;

    private static final String APP_KEY = "mom_q7n3xk2b9fwt";
    private static final String APP_SECRET = "A9cF27bD84eK31pQf6R2tB9xD3qL7mWs";
    private static final String ACCOUNT = "wms";
    private static final String CLIENT_ID = "com.dec.mfg.mom";
    //===================================任务下发集控======================================
    private static final String PLAN_XFJK_CS_URL = "https://dg101jj-ead.35lz.com/scada/api/task/receive";
    private static final String PLAN_XFJK_ZS_URL = "http://10.81.201.80:9292/com.dec.mfg.scada.api.receive";
    private static final String OPERATION_CODE = "com.dec.mfg.scada.api.receive";

    //===================================同步本次部件、零件等全部信息【推送到立体库】======================================
    private static final String SYN_PARTINFO_TO_WMS_CS_URL = "";
    private static final String SYN_PARTINFO_TO_WMS_ZS_URL = "";

    //===================================同步人员信息======================================
    private static final String PLAN_SYNPERSON_CS_URL = "https://dg101jj-ead.35lz.com/scada/api/base/equ-user";
    private static final String PLAN_SYNPERSON_ZS_URL = "http://10.81.201.80:9292/com.dec.mfg.scada.api.equ_user";
    private static final String SYNPERSON_OPERATION_CODE = "com.dec.mfg.scada.api.equ_user";
    private static final int HTTP_TIMEOUT = 5000;


    public static final String LJK101_CK_ID = "832b735b-3fd5-455f-a72a-82ba9d7bc5b9";
    public static final String LJK101_KQ_ID = "";
    public static final String LJK101_HW_ID = "";
    public static final String DEFAULT_IN_CODE_RULE_ID = "6779189f-3cca-4a1c-b815-316424c9bc9d";
    public static final String DEFAULT_IN_FIELD = "MomCode";
    public static final String UPDATE_JJBGJLB_CH = "update\n" +
            "    DGMOMPTDGMOMGLSYMJJBGJLB\n" +
            "set MOMDATASTATE                = 1,\n" +
            "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
            "    MOMCREATEEDIT_LASTCHANGEDBY = '%s'\n" +
            "where MACHININGTASKID = '%s'";
    public static final String UPDATE_DISPATCHORDER_CH = "update DGMOMPTDISPATCHORDER\n" +
            "set HASDELETED                  = 1,\n" +
            "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
            "    MOMCREATEEDIT_LASTCHANGEDBY = '%s'\n" +
            "where ID = (select DISPATCHERORDERID\n" +
            "            from DGMOMPTDGMOMGLSYMJJJH101 j\n" +
            "            where j.ID = '%s')";

    @Override
    public Result<?> queryCompDrawing(CompDrawingDto compDrawingDto) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getCompDrawingSql(compDrawingDto);
            List<CompDrawingDto> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CompDrawingDto>() {
            });
            String countSql = getCompDrawingCountSql(compDrawingDto);
            Object o = getBqlExecuter().executeScalar(countSql);
            LogUtil.error(String.format("查询零件sql%s", CollectionUtils.isEmpty(list) ? "" : list.toString()));
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    @Override
    public Result<?> insertOrUpdate(MachiningTaskDto machiningTaskDto) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jjrwLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJRWMETAID.getMetaId());
            if (machiningTaskDto.getID() == null || machiningTaskDto.getID().isEmpty()) {
                IEntityData data = jjrwLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(data.getID());
                createMainChange(mainChange, machiningTaskDto);
                AssociationInfo info = new AssociationInfo();
                info.setValue("StandardProcessId", machiningTaskDto.getStandardProcessId());
                mainChange.getPropertyChanges().put("StandardProcessId", info);
                String sql = getBBMax(machiningTaskDto);
                Object o = getBqlExecuter().executeScalar(sql);
                mainChange.getPropertyChanges().put("MomTaskVersion", o == null ? "A" : VersionAutoUpgrader.upgradeLetterVersion(o.toString()));
                jjrwLcp.modify(mainChange);
            } else {
                ModifyChangeDetail mainChange = new ModifyChangeDetail(machiningTaskDto.getID());
                createMainChange(mainChange, machiningTaskDto);
                AssociationInfo info = new AssociationInfo();
                info.setValue("StandardProcessId", machiningTaskDto.getStandardProcessId());
                mainChange.getPropertyChanges().put("StandardProcessId", info);
                jjrwLcp.modify(mainChange);
            }
            jjrwLcp.save();
            return Result.OK("保存成功！");
        });
    }

    @Override
    public Result<?> delete(List<String> mainIds) {
        if (CollectionUtils.isEmpty(mainIds)) {
            return Result.error("请选择需要删除的数据！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jjrwLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJRWMETAID.getMetaId());
            for (String mainId : mainIds) {
                ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                detail.getPropertyChanges().put("MomDataState", true);
                jjrwLcp.modify(detail);
            }
            jjrwLcp.save();
            return Result.OK("删除成功！");
        });
    }

    @Override
    public Result<?> queryPlanList(PlanListQuery qo) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = queryPlanListSql(qo);
            List<QueryPlanVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryPlanVo>() {
            });
            String countSql = queryPlanListCountSql(qo);
            Object o = getBqlExecuter().executeScalar(countSql);
            LogUtil.error(String.format("查询机加任务列表sql%s", sql));
            return Result.OK(list, "列表查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    @Override
    public Result<?> selectComp(SelectCompQuery qo) {
        if (qo.getPartNumber() == null || qo.getPartNumber().isEmpty()) {
            return Result.error("部件号参数不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = selectCompSql(qo);
            List<SelectCompVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SelectCompVo>() {
            });
            LogUtil.error(String.format("计划编制选择零件sql%s", sql));
            return Result.OK(list, "列表查询成功！");
        });
    }

    @Override
    public Result<?> matchProcessByCompIds(List<String> compIds, String partNumber) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = matchProcessByCompIdsSql(compIds, partNumber);
            LogUtil.info(String.format("匹配工序sql: %s", sql));
            List<MatchProcessVo> originalList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<MatchProcessVo>() {
            });
            if (CollectionUtils.isEmpty(originalList)) {
                return Result.OK(originalList, "查询成功！");
            }
            // 1. 分组+处理（排序、设下一道工序编码、设文件号），最终收集所有处理后的对象
            List<MatchProcessVo> processedList = originalList.stream()
                    .collect(Collectors.groupingBy(MatchProcessVo::getDRAWING)) // 按图号分组
                    .values().stream()
                    .flatMap(processList -> {
                        // 2. 对分组内的工序排序（按工序号数字正序）
                        List<MatchProcessVo> sortedList = processList.stream()
                                .sorted(Comparator.comparing(
                                        MatchProcessVo::getMOMPROCEDURENUMBER,
                                        Comparator.comparingInt(Integer::valueOf)
                                ))
                                .collect(Collectors.toList());
                        int size = sortedList.size();
                        for (int i = 0; i < size; i++) {
                            MatchProcessVo current = sortedList.get(i);
                            if (i < size - 1) {
                                String nextCode = sortedList.get(i + 1).getMOMPROCEDURECODE();
                                current.setMOMNEXTPROCEDURECODE(nextCode != null ? nextCode : "");
                            } else {
                                current.setMOMNEXTPROCEDURECODE(null);
                            }
                        }
                        String drawingNo = sortedList.get(0).getDRAWING();
                        try {
                            String apiUrl = IpConfig.IsFormalEnvironment() ? ApiPathConstants.GET_FILE_NO_ZS_URL : ApiPathConstants.GET_FILE_NO_CS_URL;
                            String fullUrl = apiUrl + drawingNo;
                            String responseStr = SendHttpUtil.sendHttpGet(fullUrl, null, null, ApiPathConstants.DOC_SYSTEM_DATA_QUERY_PARAMS);
                            if (StringUtils.isEmpty(responseStr)) {
                                LogUtil.error(String.format("图号【%s】获取文件号：响应为空", drawingNo));
                                return sortedList.stream();
                            }
                            JSONObject responseJson = JSONObject.parseObject(responseStr);
                            if (Boolean.TRUE.equals(responseJson.getBoolean("success"))) {
                                JSONArray data = JSONObject.parseArray(responseJson.getString("data"));
                                for (Object dto : data) {
                                    JSONObject dtoJson = JSONObject.parseObject(dto.toString());
                                    String fullName = dtoJson.getString("name");
                                    if (fullName.length() < CODE_LENGTH) {
                                        LogUtil.error(String.format("图号【%s】的name字段长度不足：%s", drawingNo, fullName));
                                        continue;
                                    }
                                    String parsedDrawing = fullName.substring(0, fullName.length() - CODE_LENGTH);
                                    if (drawingNo.equals(parsedDrawing)) {
                                        String fileInfoId = dtoJson.getString("objOid");
                                        sortedList.forEach(vo -> vo.setFileInfoUrlId(fileInfoId));
                                        LogUtil.info(String.format("图号【%s】匹配文件号ID：%s", drawingNo, fileInfoId));
                                        break;
                                    }
                                }
                            } else {
                                LogUtil.error(String.format("图号【%s】获取文件号失败：%s", drawingNo, responseJson));
                            }
                        } catch (Exception e) {
                            LogUtil.error(String.format("图号【%s】获取文件号异常", drawingNo), e);
                        }
                        return sortedList.stream();
                    })
                    .collect(Collectors.toList());
            return Result.OK(processedList, "查询成功！");
        });
    }

    @Override
    public void getFileToYTHByFileId(Map<String, Object> param, HttpServletResponse response) {
        LogUtil.error(String.format("接收前端请求参数%s", param));
        String tempFilePath = null;
        try {
            String url = IpConfig.IsFormalEnvironment() ? ApiPathConstants.DOWNLOADFILE_ZS_URL : ApiPathConstants.DOWNLOADFILE_CS_URL;
            try (HttpResponse httpResponse = SendHttpUtil.sendHttpPostWithForm(url, param, null, null, ApiPathConstants.DOWNLOADFILE_QUERY_PARAMS)) {
                if (!httpResponse.isOk()) {
                    response.setStatus(httpResponse.getStatus());
                    return;
                }
                // 1. 获取文件名
                String disposition = httpResponse.header("Content-Disposition");
                String fileName = UUID.randomUUID() + ".pdf";
                if (StrUtil.isNotBlank(disposition) && disposition.contains("filename=")) {
                    fileName = disposition.substring(disposition.indexOf("filename=") + 9).replace("\"", "");
                }
                // 2. 落盘
                File tempDir = new File(System.getProperty("java.io.tmpdir"), "yth");
                if (!tempDir.exists()) {
                    tempDir.mkdirs();
                }
                File tempFile = new File(tempDir, fileName);
                tempFilePath = tempFile.getAbsolutePath();
                try (InputStream in = httpResponse.bodyStream();
                     FileOutputStream fos = new FileOutputStream(tempFile)) {
                    byte[] buffer = new byte[8192];
                    int len;
                    while ((len = in.read(buffer)) != -1) {
                        fos.write(buffer, 0, len);
                    }
                    fos.flush();
                }
                LogUtil.error("文件已保存到：" + tempFilePath);
                // 3. 等待保密系统处理
                Thread.sleep(1000);
                // 4. 从磁盘重新读取
                response.setContentType(Optional.ofNullable(httpResponse.header("Content-Type")).orElse("application/pdf"));
                String encodeFileName = URLEncoder.encode(fileName, "UTF-8").replace("+", "%20");
                response.setHeader("Content-Disposition", "inline; filename*=UTF-8''" + encodeFileName);
                response.setContentLengthLong(tempFile.length());
                try (FileInputStream fis = new FileInputStream(tempFile);
                     OutputStream out = response.getOutputStream()) {
                    byte[] buffer = new byte[8192];
                    int len;
                    while ((len = fis.read(buffer)) != -1) {
                        out.write(buffer, 0, len);
                    }
                    out.flush();
                }
            }
        } catch (Exception e) {
            LogUtil.error("文件下载失败", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        } finally {
            // 5. 删除临时文件
            if (StrUtil.isNotBlank(tempFilePath)) {
                try {
                    File file = new File(tempFilePath);
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Exception e) {
                    LogUtil.warn("删除临时文件失败：" + tempFilePath, e);
                }
            }
        }
    }

/*    @Override
    public void getFileToYTHByFileId(Map<String, Object> param, HttpServletResponse response) {
        LogUtil.error(String.format("接收前端请求参数%s", param));
        try {
            // 1. 确定请求URL（使用三元运算符简化）
            String url = IpConfig.IsFormalEnvironment() ? ApiPathConstants.DOWNLOADFILE_ZS_URL : ApiPathConstants.DOWNLOADFILE_CS_URL;
            try (HttpResponse httpResponse = SendHttpUtil.sendHttpPostWithForm(
                    url, param, null, null, ApiPathConstants.DOWNLOADFILE_QUERY_PARAMS);
                 // 3. 获取第三方输入流（自动关闭）
                 InputStream thirdPartyInputStream = httpResponse.bodyStream();
                 // 4. 获取响应输出流（自动关闭）
                 OutputStream responseOut = response.getOutputStream()) {
                // 5. 检查第三方接口响应状态
                if (!httpResponse.isOk()) {
                    LogUtil.error("第三方接口返回非成功状态码: " + httpResponse.getStatus());
                    response.setStatus(httpResponse.getStatus());
                    return;
                }
                // 6. 处理响应头信息
                String contentType = httpResponse.header("Content-Type");
                String disposition = httpResponse.header("Content-Disposition");
                // 设置内容类型
                response.setContentType(contentType != null ? contentType : "application/octet-stream");
                // 处理文件名和下载方式
                if (disposition != null && disposition.contains("filename=")) {
                    String originalFileName = disposition.split("filename=")[1].replace("\"", "");
                    String encodedFileName = URLEncoder.encode(originalFileName, "UTF-8");
                    response.setHeader("Content-Disposition", "attachment; filename=" + encodedFileName);
                }
                // 设置文件大小
                String contentLength = httpResponse.header("Content-Length");
                if (contentLength != null) {
                    try {
                        response.setContentLengthLong(Long.parseLong(contentLength));
                    } catch (NumberFormatException e) {
                        LogUtil.warn("解析Content-Length失败: " + contentLength, e);
                        // 解析失败不中断，继续执行
                    }
                }
                byte[] buffer = new byte[1024 * 1024];
                int bytesRead;
                while ((bytesRead = thirdPartyInputStream.read(buffer)) != -1) {
                    responseOut.write(buffer, 0, bytesRead);
                }
                // 最终刷新一次，确保所有数据发送完毕
                responseOut.flush();
            } catch (IOException e) {
                LogUtil.error("流处理异常", e);
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
        } catch (Exception e) {
            LogUtil.error("请求一体化失败！", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }

    }*/

    @Override
    public Result<?> planPreparation(List<MachiningPlanDto> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("参数对象不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jjjhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHMETAID.getMetaId());
            IStandardLcp disOrderLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            IStandardLcp scGlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.SCGLMETAID.getMetaId());
            for (MachiningPlanDto dto : list) {
                IEntityData jjData = jjjhLcp.retrieveDefault();
                ModifyChangeDetail jjChange = new ModifyChangeDetail(jjData.getID());
                saveJJPlanData(jjChange, dto);
                IEntityData disOrderData = disOrderLcp.retrieveDefault();
                ModifyChangeDetail disOrderChange = new ModifyChangeDetail(disOrderData.getID());
                saveDispatcherOrderData(disOrderChange, dto);
                jjChange.getPropertyChanges().put("dispatcherOrderId", disOrderData.getID());
                jjjhLcp.modify(jjChange);
                disOrderLcp.modify(disOrderChange);
                jjjhLcp.save();
            }
            Map<String, List<MachiningPlanDto>> collect = list.stream()
                    .collect(Collectors.groupingBy(e -> e.getProductionOrderId()));
            collect.forEach((k, v) -> {
                ModifyChangeDetail scChange = new ModifyChangeDetail(k);
                scChange.getPropertyChanges().put("planningStatus", "1");
                scGlLcp.modify(scChange);
            });
      /*      List<MachiningPlanDto> processList = list.stream().filter(e -> {
                if (!StringConvertUtil.isEmpty(e.getProcessSerialNumber()) && e.getProcessSerialNumber().equals("1")) {
                    return true;
                }
                return false;
            }).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(processList)) {
                //请求wms，推送数据到wms系统
                pushToWMS(processList);
            }*/
            jjjhLcp.save();
            disOrderLcp.save();
            scGlLcp.save();
            return Result.OK("计划编制成功！");
        });
    }

    @Override
    public Result<?> batchDelete(List<String> mainIds) {
        if (CollectionUtils.isEmpty(mainIds)) {
            return Result.error("请选择需要删除的数据！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jjjhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHMETAID.getMetaId());
            for (String mainId : mainIds) {
                ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                detail.getPropertyChanges().put("MomDataState", true);
                jjjhLcp.modify(detail);
            }
            jjjhLcp.save();
            return Result.OK("删除成功！");
        });
    }

    /**
     * 同步本次部件、零件等全部信息【推送到立体库】
     *
     * @param processList
     * @throws Exception
     */
    private void pushToWMS(List<MachiningPlanDto> processList) throws Exception {
        try {
            List<Object> list = new ArrayList<>();
            processList.forEach(vo -> {
                        Map<String, Object> map = new HashMap<>(40);
                        // 从 VO 对象中直接取值，封装到 Map
                        map.put("partId", vo.getCompId());
                        map.put("ProcessCode", vo.getProcessCode());
                        map.put("workNo", vo.getMomJobNumber());
                        map.put("projectName", vo.getProjectName());
                        map.put("assemblyDrawingNo", vo.getMomPartDrawingNumber());
                        map.put("assemblyName", vo.getMomPartName());
                        map.put("partDrawingNo", vo.getCompDrawing());
                        map.put("partName", vo.getCompName());
                        map.put("material", vo.getMaterialId());
                        map.put("specification", vo.getSpecifications());
                        map.put("outerDiameter", vo.getOuterDiameter().toString());
                        map.put("wallThickness", vo.getWallThickness().toString());
                        map.put("unitWeight", vo.getSingleWeight().toString());
                        map.put("quantity", vo.getMomNumber().toString());
                        map.put("smallSize", "");
                        map.put("taskSource", vo.getTaskSource());
                        list.add(map);
                    }
            );
//            long timestamp = new Date().getTime() / 1000L;
//            String accessToken = Sm3Tools.Sm3EncryptText(APP_KEY + APP_SECRET + timestamp);
//            LogUtil.error(String.format("集控接口请求参数：url={%s}, timestamp={%s}, accessToken={%s}", PLAN_XFJK_CS_URL, timestamp, accessToken));
            String responseStr = HttpRequest.post(SYN_PARTINFO_TO_WMS_CS_URL)
//                    .header("X-App-Key", APP_KEY)
//                    .header("X-Access-Token", accessToken)
//                    .header("X-Timestamp", String.valueOf(timestamp))
                    .body(JSONObject.toJSONString(list))
//                    .timeout(HTTP_TIMEOUT)
                    .execute()
                    .body();
            if (responseStr == null) {
                throw new Exception("wms系统响应为空");
            }
            JSONObject response = JSON.parseObject(responseStr);
            LogUtil.error("wms系统响应：{}", response);
            String code = response.getString("code");
            if (!"0".equals(code)) {
                throw new Exception(String.format("推送数据到wms系统失败：%s", response.toJSONString()));
            }
        } catch (Exception e) {
            throw new Exception(String.format("推送数据到wms系统异常：%s", e.getMessage()), e);
        }
    }

    @Override
    public Result<?> startWork(Map<String, String> map) {
        if (map == null) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jjjhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHMETAID.getMetaId());
            String jhId = map.get("Id");
            //任务类型（核电:1，常规:0）
            String rwlx = map.get("Tasksource");
            String userCode = map.get("userCODE");
            String qty = map.get("qty");
            HdStartWorkFlowResult nuclearFlow = null;
            if (jhId != null && rwlx != null && !"".equals(jhId) && !"".equals(rwlx)) {
                if (rwlx.equals("0")) {
                    ModifyChangeDetail detail = new ModifyChangeDetail(jhId);
                    detail.getPropertyChanges().put("productStatus", "1");
                    detail.getPropertyChanges().put("employeeCodes", userCode);
                    jjjhLcp.modify(detail);
                }
                //请求核电开工
                else {
                    if (StringConvertUtil.isEmpty(userCode)) {
                        throw new Exception("人员编号(userCODE)不能为空！");
                    }
                    if (StringConvertUtil.isEmpty(qty)) {
                        throw new Exception("开工数量(qty)不能为空！");
                    }
                    nuclearFlow = runNuclearStartWorkFlow(jhId, userCode, qty);
                }
            }
            jjjhLcp.save();
            if (nuclearFlow != null) {
                return Result.OK(nuclearFlow.data, nuclearFlow.message);
            }
            return Result.OK("开工成功！");
        });
    }

    private String updateHdProductStatusSql(String jhId, String userCode) {
        return " update DGMOMPTDGMOMGLSYMJJJH101\n" +
                "set productStatus               = '1',\n" +
                "    employeeCodes = '" + userCode + " ',\n" +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                "where MOMDATASTATE = 0\n" +
                "  and HDTASKID = '" + jhId + "' ";
    }

    /**
     * 核电开工完整流程：调外部接口 → 不可开工则抛异常（触发 SessionUtils.executeMethodWithSW 回滚）；可开工则更新101表并写拆解小号变更集。
     */
    private HdStartWorkFlowResult runNuclearStartWorkFlow(String hdTaskId, String userCode, String qty) throws Exception {
        HdStartWorkApiResult api = executeHdStartWorkRequest(hdTaskId, userCode, qty);
        if (!api.success) {
            String msg = StringConvertUtil.isEmpty(api.message) ? "核电mom返回信息为空，无法判断，不可开工！" : "核电mom响应信息：" + api.message;
            throw new Exception(msg);
        }
        int res = getBqlExecuter().executeBqlStatement(updateHdProductStatusSql(hdTaskId, userCode));
        if (res == 0) {
            throw new Exception("更新失败！");
        }
        String jhId = requireJjPlanIdByHdTaskId(hdTaskId);
        if (StringConvertUtil.isEmpty(jhId)) {
            throw new Exception("根据taskId未查询到常规mom计划Id，taskId/Id=" + hdTaskId);
        }
        appendCjxhForHdStartBatches(hdTaskId, userCode, api.dataArray);
        return new HdStartWorkFlowResult(api.message, api.dataArray);
    }

    /**
     * 仅负责 HTTP 调用与响应归一化（不持久化）。
     */
    private HdStartWorkApiResult executeHdStartWorkRequest(String taskId, String userCode, String qty) {
        String url = IpConfig.IsFormalEnvironment() ? ApiPathConstants.HD_TASK_START_WORK_ZS_URL : ApiPathConstants.HD_TASK_START_WORK_CS_URL;
        int openQty;
        try {
            openQty = Integer.parseInt(qty);
        } catch (Exception e) {
            throw new RuntimeException("开工数量(qty)必须为整数，qty=" + qty, e);
        }
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("taskID", taskId);
        requestBody.put("userCODE", userCode);
        requestBody.put("qty", openQty);
        return postHdMomRestAndParse(url, requestBody, "核电任务开工", "HD_TASK_START_WORK_*_URL");
    }

    /**
     * 核电任务完工：仅 taskID、userCODE；不可完工时 success=false，由调用方抛异常以触发事务回滚。
     */
    private HdStartWorkApiResult executeHdFinishWorkRequest(String taskId, String userCode) {
        String url = IpConfig.IsFormalEnvironment() ? ApiPathConstants.HD_TASK_FINISH_WORK_ZS_URL : ApiPathConstants.HD_TASK_FINISH_WORK_CS_URL;
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("taskID", taskId);
        requestBody.put("userCODE", userCode);
        return postHdMomRestAndParse(url, requestBody, "核电任务完工", "HD_TASK_FINISH_WORK_*_URL");
    }

    /**
     * 核电 MOM REST：单对象请求体历史兼容（包装为单元素 JSON 数组后 POST）。 -------- 开工，完工，拆解小号都是单对象请求
     */
    private HdStartWorkApiResult postHdMomRestAndParse(String url, Map<String, Object> requestBody, String sceneLabel, String urlConfigHint) {
//        List<Map<String, Object>> one = new ArrayList<>(1);
//        one.add(requestBody);
        return postHdMomRestWithRawJson(url, JSON.toJSONString(requestBody), sceneLabel, urlConfigHint);
    }

    /**
     * 核电 MOM REST：请求体已是最终 JSON 字符串（例如报工批量数组 [{taskID,batch,batchQTY,userCODE},...]）。
     */
    private HdStartWorkApiResult postHdMomRestWithRawJson(String url, String rawJsonBody, String sceneLabel, String urlConfigHint) {
        if (StringConvertUtil.isEmpty(url)) {
            throw new RuntimeException(sceneLabel + "接口地址未配置（请补全 ApiPathConstants 中 " + urlConfigHint + "）");
        }
        String operationCode = ApiPathConstants.extractOperationCodeFromUrl(url);
        Map<String, String> headers = ApiPathConstants.getEsbRequestHeaders(operationCode);
        HttpRequest httpRequest = HttpRequest.post(url);
        if (!headers.isEmpty()) {
            headers.forEach(httpRequest::header);
        }
        LogUtil.error(String.format("请求核电MOM开工接口，url={%s}, body={%s}, headers={%s}", url, rawJsonBody, headers));
        String responseStr = httpRequest.body(rawJsonBody).execute().body();
        LogUtil.error(String.format("核电MOM开工接口响应：{%s}", responseStr));
        return parseHdMomRestResponseString(responseStr, sceneLabel);
    }

    private HdStartWorkApiResult parseHdMomRestResponseString(String responseStr, String sceneLabel) {
        if (responseStr == null || responseStr.trim().isEmpty()) {
            throw new RuntimeException(sceneLabel + "接口响应为空");
        }
        JSONObject response = JSON.parseObject(responseStr);
        JSONArray dataArray = normalizeHdStartWorkDataArray(response);
        Integer code = null;
        try {
            if (response.get("code") != null) {
                code = Integer.valueOf(response.get("code").toString());
            }
        } catch (Exception ignored) {
        }
        if (code != null && code != 0 && code != 200) {
            String msg = response.getString("msg");
            if (StringConvertUtil.isEmpty(msg)) {
                msg = response.getString("message");
            }
            throw new RuntimeException(sceneLabel + "接口调用失败，code=" + code + ", msg=" + msg);
        }
        boolean success = response.getBooleanValue("success");
        String message = response.getString("message");
        if (StringConvertUtil.isEmpty(message)) {
            message = response.getString("msg");
        }
        return new HdStartWorkApiResult(success, message, dataArray);
    }

    private static JSONArray normalizeHdStartWorkDataArray(JSONObject response) {
        Object dataObj = response.get("data");
        if (dataObj instanceof JSONArray) {
            return (JSONArray) dataObj;
        }
        if (dataObj instanceof JSONObject) {
            JSONArray arr = new JSONArray();
            arr.add(dataObj);
            return arr;
        }
        if (dataObj == null) {
            if (!response.containsKey("batch") && !response.containsKey("batchQTY") && !response.containsKey("batchQty")) {
                return new JSONArray();
            }
            JSONObject wrapper = new JSONObject();
            wrapper.put("batch", response.getString("batch"));
            Object bqtyObj = response.get("batchQTY");
            if (bqtyObj == null) {
                bqtyObj = response.get("batchQty");
            }
            wrapper.put("batchQTY", bqtyObj);
            wrapper.put("type", response.getString("type"));
            JSONArray arr = new JSONArray();
            arr.add(wrapper);
            return arr;
        }
        return new JSONArray();
    }

    /**
     * 将核电开工返回的分批列表写入拆解小号表（变更集 + save）。
     */
    private void appendCjxhForHdStartBatches(String hdTaskId, String userCode, JSONArray dataArray) throws Exception {
        IStandardLcp cjxhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHXHCJMETAID.getMetaId());
        if (dataArray == null || dataArray.isEmpty()) {
            cjxhLcp.save();
            return;
        }
        for (int i = 0; i < dataArray.size(); i++) {
            JSONObject item = dataArray.getJSONObject(i);
            if (item == null) {
                continue;
            }
            String batch = item.getString("batch");
            Object batchQTYObj = item.get("batchQTY");
//            if (StringConvertUtil.isEmpty(batch) || batchQTYObj == null) {
//                throw new Exception("核电开工返回分批信息字段不完整：batch/batchQTY不能为空");
//            }
            BigDecimal batchQTY = BigDecimal.ZERO;
            if (batchQTYObj != null) {
                try {
                    String qtyStr = batchQTYObj.toString().trim();
                    if (!qtyStr.isEmpty()) {
                        batchQTY = new BigDecimal(qtyStr);
                    }
                } catch (Exception e) {
                    LogUtil.error("batchQTY解析失败，已默认0，原始值={}", batchQTYObj);
                }
            }
            IEntityData mianData = cjxhLcp.retrieveDefault();
            ModifyChangeDetail detail = new ModifyChangeDetail(mianData.getID());
            HashMap<String, Object> changes = detail.getPropertyChanges();
            changes.put("machiningTaskId", createAssociation("MachiningTaskId", hdTaskId));
            changes.put("Employeeld", userCode);
            changes.put("EmployeeNames", userCode);
            changes.put("Trumpet", batch);
            changes.put("EmployeeCodes", userCode);
            changes.put("Qty", batchQTY);
            cjxhLcp.modify(detail);
        }
        cjxhLcp.save();
    }

    private static final class HdStartWorkApiResult {
        final boolean success;
        final String message;
        final JSONArray dataArray;

        HdStartWorkApiResult(boolean success, String message, JSONArray dataArray) {
            this.success = success;
            this.message = message;
            this.dataArray = dataArray == null ? new JSONArray() : dataArray;
        }
    }

    /**
     * 核电开工已成功落库后的返回体（供接口层组装 Result）；失败路径不构造本对象，直接抛异常
     */
    private static final class HdStartWorkFlowResult {
        final String message;
        final JSONArray data;

        HdStartWorkFlowResult(String message, JSONArray data) {
            this.message = message;
            this.data = data == null ? new JSONArray() : data;
        }
    }

    @Override
    public Result<?> disassembleTrumpet(List<Map<String, String>> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp cjxhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHXHCJMETAID.getMetaId());
            List<Map<String, String>> nuclearRows = new ArrayList<>();
            List<Map<String, String>> conventionalRows = new ArrayList<>();
            for (Map<String, String> map : list) {
                //0:常规 1：核电
                String tasksource = map.get("Tasksource");
                if (StringConvertUtil.isEmpty(tasksource)) {
                    throw new Exception("任务类型不能为空！");
                }
                if ("1".equals(tasksource)) {
                    nuclearRows.add(map);
                } else if ("0".equals(tasksource)) {
                    conventionalRows.add(map);
                } else {
                    throw new Exception("未知任务类型数据，Tasksource=" + tasksource);
                }
            }
            for (Map<String, String> map : conventionalRows) {
                validateAndPersistConventionalTrumpetRow(cjxhLcp, map);
                map.put("Handlestatus", "已完成");
            }
            if (!nuclearRows.isEmpty()) {
                processNuclearDisassembleTrumpetBatch(cjxhLcp, nuclearRows);
                for (Map<String, String> map : nuclearRows) {
                    map.put("Handlestatus", "已完成");
                }
            }
            cjxhLcp.save();
            return Result.OK("拆解小号成功！！", list);
        });
    }

    private static final String HD_TRUMPET_GROUP_SEP = "\u0001";

    /**
     * 核电小号拆解：按 taskID（核电任务ID）+ userCODE 分组，一次请求 batchs；返回 data 与行按 batch 匹配后写入 ncrCode/ncrId。
     */
    private void processNuclearDisassembleTrumpetBatch(IStandardLcp cjxhLcp, List<Map<String, String>> nuclearRows) throws Exception {
        Map<String, List<Map<String, String>>> byTaskAndUser = new LinkedHashMap<>();
        for (Map<String, String> map : nuclearRows) {
            validateNuclearTrumpetRow(map);
            String hdTaskId = map.get("Machiningtaskld").trim();
            String userCODE = map.get("userCODE").trim();
            String groupKey = hdTaskId + HD_TRUMPET_GROUP_SEP + userCODE;
            byTaskAndUser.computeIfAbsent(groupKey, k -> new ArrayList<>()).add(map);
        }
        for (Map.Entry<String, List<Map<String, String>>> entry : byTaskAndUser.entrySet()) {
            int sep = entry.getKey().indexOf(HD_TRUMPET_GROUP_SEP);
            String hdTaskId = entry.getKey().substring(0, sep);
            String userCODE = entry.getKey().substring(sep + HD_TRUMPET_GROUP_SEP.length());
            List<Map<String, String>> group = entry.getValue();
            assertNoDuplicateTrumpetInGroup(group);
            List<Map<String, Object>> batchs = new ArrayList<>();
            for (Map<String, String> map : group) {
                Map<String, Object> item = new HashMap<>();
                String type = map.get("type");
                item.put("type", StringConvertUtil.isEmpty(type) ? "1" : type.trim());
                item.put("batch", map.get("Trumpet").trim());
                int batchQty;
                try {
                    batchQty = Integer.parseInt(map.get("Qty").trim());
                } catch (Exception e) {
                    throw new Exception("核电拆解分批数量(Qty)须为整数", e);
                }
                item.put("batchQTY", batchQty);
                batchs.add(item);
            }
            String planEntityId = requireJjPlanIdByHdTaskId(hdTaskId);
            HdStartWorkApiResult api = executeHdCreateTaskBatchRequest(hdTaskId, userCODE, batchs);
            if (!api.success) {
                throw new Exception(StringConvertUtil.isEmpty(api.message) ? "核电NCR小号拆解接口返回失败" : api.message);
            }
            Map<String, JSONObject> ncrByBatch = indexNcrResponseByBatch(api.dataArray);
            for (Map<String, String> map : group) {
                String batch = map.get("Trumpet").trim();
                JSONObject ncr = ncrByBatch.get(batch);
                if (ncr == null) {
                    throw new Exception("核电返回缺少与该小号(分批号)对应的NCR信息，batch=" + batch);
                }
                persistNuclearCjxhRow(cjxhLcp, map, planEntityId, ncr);
            }
        }
    }

    private void assertNoDuplicateTrumpetInGroup(List<Map<String, String>> group) throws Exception {
        Set<String> seen = new HashSet<>();
        for (Map<String, String> map : group) {
            String t = map.get("Trumpet").trim();
            if (!seen.add(t)) {
                throw new Exception("同一任务同一操作人下小号(分批号)重复：" + t + "，请合并为一行或分次提交");
            }
        }
    }

    private Map<String, JSONObject> indexNcrResponseByBatch(JSONArray dataArray) {
        Map<String, JSONObject> map = new HashMap<>();
        if (dataArray == null) {
            return map;
        }
        for (int i = 0; i < dataArray.size(); i++) {
            JSONObject o = dataArray.getJSONObject(i);
            if (o == null) {
                continue;
            }
            String batch = o.getString("batch");
            if (!StringConvertUtil.isEmpty(batch)) {
                map.put(batch, o);
            }
        }
        return map;
    }

    private void persistNuclearCjxhRow(IStandardLcp cjxhLcp, Map<String, String> row, String planEntityId, JSONObject ncrItem) throws Exception {
        IEntityData mianData = cjxhLcp.retrieveDefault();
        ModifyChangeDetail detail = new ModifyChangeDetail(mianData.getID());
        HashMap<String, Object> changes = detail.getPropertyChanges();
        changes.put("machiningTaskId", createAssociation("MachiningTaskId", planEntityId));
        changes.put("Employeeld", row.get("Employeeld"));
        changes.put("EmployeeNames", row.get("Employeenames"));
        changes.put("Trumpet", row.get("Trumpet"));
        changes.put("EmployeeCodes", row.get("userCODE"));
        changes.put("Qty", new BigDecimal(row.get("Qty")));
        String ncrCode = ncrItem.getString("ncrCode");
        String ncrId = ncrItem.getString("ncrId");
        if (StringConvertUtil.isEmpty(ncrCode) || StringConvertUtil.isEmpty(ncrId)) {
            throw new Exception("核电返回NCR信息不完整，小号=" + row.get("Trumpet"));
        }
        changes.put("ncrCode", ncrCode);
        changes.put("ncrId", ncrId);
        cjxhLcp.modify(detail);
    }

    private HdStartWorkApiResult executeHdCreateTaskBatchRequest(String taskId, String userCode, List<Map<String, Object>> batchs) {
        String url = IpConfig.IsFormalEnvironment()
                ? ApiPathConstants.HD_TASK_CREATE_TASK_BATCH_ZS_URL
                : ApiPathConstants.HD_TASK_CREATE_TASK_BATCH_CS_URL;
        Map<String, Object> body = new HashMap<>();
        body.put("taskID", taskId);
        body.put("userCODE", userCode);
        body.put("batchs", batchs);
        return postHdMomRestAndParse(url, body, "核电NCR小号拆解(createTaskBatch)", "HD_TASK_CREATE_TASK_BATCH_*_URL");
    }

    private void validateNuclearTrumpetRow(Map<String, String> map) throws Exception {
        String taskId = map.get("Machiningtaskld");
        String userId = map.get("Employeeld");
        String userCode = map.get("userCODE");
        String userNames = map.get("Employeenames");
        String trumpet = map.get("Trumpet");
        String qty = map.get("Qty");
        if (StringConvertUtil.isEmpty(taskId)) {
            throw new Exception("任务ID不能为空！");
        }
        if (StringConvertUtil.isEmpty(trumpet)) {
            throw new Exception("小号(分批号)不能为空！");
        }
        if (StringConvertUtil.isEmpty(qty)) {
            throw new Exception("数量不能为空！");
        }
        if (StringConvertUtil.isEmpty(userNames)) {
            throw new Exception("人员不能为空！");
        }
        if (StringConvertUtil.isEmpty(userCode)) {
            throw new Exception("人员编码(userCODE)不能为空！");
        }
        if (StringConvertUtil.isEmpty(userId)) {
            throw new Exception("人员ID(Employeeld)不能为空！");
        }
    }

    private void validateAndPersistConventionalTrumpetRow(IStandardLcp cjxhLcp, Map<String, String> map) throws Exception {
        String taskId = map.get("Machiningtaskld");
        String userId = map.get("Employeeld");
        String userCode = map.get("userCODE");
        String userNames = map.get("Employeenames");
        String trumpet = map.get("Trumpet");
        String qty = map.get("Qty");
        if (StringConvertUtil.isEmpty(taskId)) {
            throw new Exception("任务ID不能为空！");
        }
        if (StringConvertUtil.isEmpty(trumpet)) {
            throw new Exception("小号不能为空！");
        }
        if (StringConvertUtil.isEmpty(qty)) {
            throw new Exception("数量不能为空！");
        }
        if (StringConvertUtil.isEmpty(userNames)) {
            throw new Exception("人员不能为空！");
        }
        if (StringConvertUtil.isEmpty(userCode)) {
            throw new Exception("人员编码不能为空！");
        }
        if (StringConvertUtil.isEmpty(userId)) {
            throw new Exception("人员ID不能为空！");
        }
        IEntityData mianData = cjxhLcp.retrieveDefault();
        ModifyChangeDetail detail = new ModifyChangeDetail(mianData.getID());
        HashMap<String, Object> changes = detail.getPropertyChanges();
        changes.put("machiningTaskId", createAssociation("MachiningTaskId", taskId));
        changes.put("Employeeld", userId);
        changes.put("EmployeeNames", userNames);
        changes.put("Trumpet", trumpet);
        changes.put("EmployeeCodes", userCode);
        changes.put("Qty", new BigDecimal(qty));
        cjxhLcp.modify(detail);
    }

    @Override
    public Result<?> taskComplete(Map<String, String> map) {
        if (map == null) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jjjhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHMETAID.getMetaId());
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String jhId = map.get("Id");
            //任务类型（核电:1，常规:0）
            String rwlx = map.get("Tasksource");
            String userCode = map.get("userCODE");
            if (StringConvertUtil.isEmpty(jhId) || StringConvertUtil.isEmpty(rwlx)) {
                throw new Exception("计划id或者任务类型参数为空！");
            }
            if (rwlx.equals("1")) {
                // 核电：入参 Id 为 hdTaskId；先调核电 MOM 完工接口，不可完工则抛异常回滚事务
                if (StringConvertUtil.isEmpty(userCode)) {
                    throw new Exception("人员编号(userCODE)不能为空！");
                }
                String hdTaskId = jhId;
                HdStartWorkApiResult api = executeHdFinishWorkRequest(hdTaskId, userCode);
                if (!api.success) {
                    String msg = StringConvertUtil.isEmpty(api.message) ? "不可完工" : api.message;
                    throw new Exception(msg);
                }
                int rows = getBqlExecuter().executeBqlStatement(updatePlanTaskProductStatus(hdTaskId, userCode));
                if (rows == 0) {
                    throw new Exception("完工状态更新失败！");
                }
                syncJjhPlanCompleteByHdTaskId(jjjhLcp, hdTaskId, userCode);
                jjjhLcp.save();
                map.put("status", "已处理");
                String okMsg = StringConvertUtil.isEmpty(api.message) ? "任务完工请求成功！" : api.message;
                return Result.OK(api.dataArray, okMsg);
            }
            // 常规：Id 为机加计划表主键（DGMOMPTDGMOMGLSYMJJJH101.ID），变更集必须用主键而非核电任务ID
            RespectiveRetrieveResult retrieve = jjjhLcp.retrieve(jhId);
            if (retrieve == null || retrieve.getData() == null) {
                throw new Exception("此任务id不存在！");
            }
            applyJjhPlanCompleteChangeSet(jjjhLcp, jhId, userCode);
            map.put("status", "已处理");
            jjjhLcp.save();
            return Result.OK(map, "任务完工请求成功！");
        });
    }

    /**
     * 核电完工：入参为 HDTASKID，必须先解析出机加计划主键 ID，再下变更集（不能用 hdTaskId 当 LCP 主键）。
     */
    private void syncJjhPlanCompleteByHdTaskId(IStandardLcp jjjhLcp, String hdTaskId, String userCode) throws Exception {
        String planEntityId = requireJjPlanIdByHdTaskId(hdTaskId);
        applyJjhPlanCompleteChangeSet(jjjhLcp, planEntityId, userCode);
    }

    /**
     * 根据核电任务ID（HDTASKID）查询机加计划主键，查不到则抛错（避免静默跳过导致事件链不完整）
     */
    private String requireJjPlanIdByHdTaskId(String hdTaskId) throws Exception {
        Object planIdObj = getBqlExecuter().executeScalar(queryJjPlanIdByHdTaskIdSql(hdTaskId));
        if (planIdObj == null || StringConvertUtil.isEmpty(planIdObj.toString())) {
            throw new Exception("未根据核电任务ID查询到机加计划主键，HDTASKID=" + hdTaskId);
        }
        return planIdObj.toString();
    }

    /**
     * 机加计划完工：productStatus=2；人员编号非空时写入 employeeCodes
     */
    private void applyJjhPlanCompleteChangeSet(IStandardLcp jjjhLcp, String planEntityId, String userCode) {
        ModifyChangeDetail change = new ModifyChangeDetail(planEntityId);
        change.getPropertyChanges().put("productStatus", "2");
        if (!StringConvertUtil.isEmpty(userCode)) {
            change.getPropertyChanges().put("employeeCodes", userCode);
        }
        jjjhLcp.modify(change);
    }

    private String queryJjPlanIdByHdTaskIdSql(String hdTaskId) {
        return "SELECT ID\n" +
                "  FROM DGMOMPTDGMOMGLSYMJJJH101\n" +
                " WHERE MOMDATASTATE = 0\n" +
                "   AND HDTASKID = '" + hdTaskId + "'";
    }

    private String updatePlanTaskProductStatus(String jhId, String userCode) {
        return " update DGMOMPTDGMOMGLSYMJJJH101\n" +
                "set productStatus               = '2',\n" +
                "    employeeCodes = '" + userCode + "',\n" +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                "where MOMDATASTATE = 0\n" +
                "  and HDTASKID = '" + jhId + "' ";
    }

    @Override
    public Result<?> taskReportForWork(List<Map<String, Object>> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jjjhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHMETAID.getMetaId());
            IStandardLcp bgLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHBGJLMETAID.getMetaId());
            IStandardLcp disOrderLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());

            List<ReportWorkLine> lines = new ArrayList<>(list.size());
            for (Map<String, Object> map : list) {
                lines.add(parseReportWorkLine(map));
            }

            // 同一任务多行（多人）时按任务聚合本批次报工数量，再与计划数量校验，避免逐行累加读到未落库的 finishNum
            Map<String, BigDecimal> batchSumByGroup = new HashMap<>();
            for (ReportWorkLine line : lines) {
                String gk = reportWorkGroupKey(line);
                batchSumByGroup.merge(gk, line.reportWorkNum, BigDecimal::add);
            }

            Map<String, ReportWorkPlanContext> contextByGroup = new HashMap<>();
            for (Map.Entry<String, BigDecimal> e : batchSumByGroup.entrySet()) {
                String gk = e.getKey();
                BigDecimal batchSum = e.getValue();
                //0：常规 1：核电
                String taskSource = gk.substring(0, gk.indexOf('|'));
                String logicalTaskId = gk.substring(gk.indexOf('|') + 1);

                if ("0".equals(taskSource)) {
                    RespectiveRetrieveResult retrieve = jjjhLcp.retrieve(logicalTaskId);
                    if (retrieve == null || retrieve.getData() == null) {
                        throw new Exception("此任务id不存在！机加计划ID=" + logicalTaskId);
                    }
                    contextByGroup.put(gk, buildReportWorkPlanContext(retrieve.getData(), logicalTaskId, batchSum));
                } else if ("1".equals(taskSource)) {
                    String planEntityId = requireJjPlanIdByHdTaskId(logicalTaskId);
                    RespectiveRetrieveResult retrieve = jjjhLcp.retrieve(planEntityId);
                    if (retrieve == null || retrieve.getData() == null) {
                        throw new Exception("根据核电任务ID未找到机加计划，HDTASKID=" + logicalTaskId);
                    }
                    contextByGroup.put(gk, buildReportWorkPlanContext(retrieve.getData(), planEntityId, batchSum));
                } else {
                    throw new Exception("不支持的任务类型Tasksource=" + taskSource);
                }
            }
            // 核电：本请求内所有核电行组装为 JSON 数组，一次性调核电 MOM 报工接口（不可报工则抛异常回滚）
            List<Map<String, Object>> hdReportItems = new ArrayList<>();
            for (ReportWorkLine line : lines) {
                if (!"1".equals(line.taskSource)) {
                    continue;
                }
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("taskID", line.machiningTaskIdRaw);
                item.put("batch", line.batch);
                item.put("batchQTY", line.batchQtyStr);
                item.put("userCODE", line.hdUserCode);
                hdReportItems.add(item);
            }
            if (!hdReportItems.isEmpty()) {
                HdStartWorkApiResult api = executeHdReportWorkBatchRequest(hdReportItems);
                if (!api.success) {
                    String msg = StringConvertUtil.isEmpty(api.message) ? "核电报工接口未返回提示信息！" : api.message;
                    throw new Exception(msg);
                }
            }
            for (Map.Entry<String, BigDecimal> e : batchSumByGroup.entrySet()) {
                String gk = e.getKey();
                BigDecimal batchSum = e.getValue();
                ReportWorkPlanContext ctx = contextByGroup.get(gk);
                BigDecimal newFinish = ctx.finishNumBefore.add(batchSum);
                if (ctx.qty.compareTo(newFinish) < 0) {
                    throw new Exception("本批次累计报工数量将超过计划数量！计划ID=" + ctx.planEntityId);
                }
                ModifyChangeDetail jjChange = new ModifyChangeDetail(ctx.planEntityId);
                jjChange.getPropertyChanges().put("productStatus", "3");
                jjChange.getPropertyChanges().put("finishNum", newFinish);
                jjjhLcp.modify(jjChange);
                if (!StringConvertUtil.isEmpty(ctx.dispatcherOrderId)) {
                    ModifyChangeDetail disChange = new ModifyChangeDetail(ctx.dispatcherOrderId);
                    if (ctx.qty.compareTo(newFinish) == 0) {
                        disChange.getPropertyChanges().put("productionStatus", "2");
                    } else {
                        disChange.getPropertyChanges().put("productionStatus", "1");
                    }
                    disChange.getPropertyChanges().put("finishedNum", newFinish);
                    disOrderLcp.modify(disChange);
                }
            }
            for (ReportWorkLine line : lines) {
                String planEntityId = contextByGroup.get(reportWorkGroupKey(line)).planEntityId;
                insertJjReportWorkBgRecord(bgLcp, line, planEntityId);
            }
            jjjhLcp.save();
            bgLcp.save();
            disOrderLcp.save();
            return Result.OK("任务报工成功！！");
        });
    }

    /**
     * 核电任务报工：请求体为 JSON 数组 [{taskID,batch,batchQTY,userCODE},...]，与核电 MOM 批量报工约定一致。
     */
    private HdStartWorkApiResult executeHdReportWorkBatchRequest(List<Map<String, Object>> items) {
        if (items == null || items.isEmpty()) {
            throw new RuntimeException("核电报工批量参数为空");
        }
        String url = IpConfig.IsFormalEnvironment() ? ApiPathConstants.HD_TASK_REPORT_WORK_ZS_URL : ApiPathConstants.HD_TASK_REPORT_WORK_CS_URL;
        return postHdMomRestWithRawJson(url, JSON.toJSONString(items), "核电任务报工", "HD_TASK_REPORT_WORK_*_URL");
    }

    private static String reportWorkGroupKey(ReportWorkLine line) {
        return line.taskSource + "|" + line.machiningTaskIdRaw;
    }

    private ReportWorkPlanContext buildReportWorkPlanContext(IEntityData data, String planEntityId, BigDecimal batchSum) throws Exception {
        if (Objects.isNull(data.getValue("qty"))) {
            throw new Exception("计划数量不能为空！计划ID=" + planEntityId);
        }
        BigDecimal qty = new BigDecimal(data.getValue("qty").toString());
        BigDecimal finishNum = data.getValue("finishNum") == null ? BigDecimal.ZERO : new BigDecimal(data.getValue("finishNum").toString());
        if (finishNum.add(batchSum).compareTo(qty) > 0) {
            throw new Exception("本批次累计报工数量将超过计划数量！计划ID=" + planEntityId);
        }
        String dispatcherOrderId = extractDispatcherOrderIdString(data);
        return new ReportWorkPlanContext(planEntityId, qty, finishNum, dispatcherOrderId);
    }

    private static String extractDispatcherOrderIdString(IEntityData data) {
        Object v = data.getValue("dispatcherOrderId");
        if (v == null) {
            return null;
        }
        if (v instanceof String) {
            return (String) v;
        }
        if (v instanceof AssociationInfo) {
            AssociationInfo a = (AssociationInfo) v;
            Object inner = a.getValue("dispatcherOrderId");
            return inner == null ? null : inner.toString();
        }
        return v.toString();
    }

    private void insertJjReportWorkBgRecord(IStandardLcp bgLcp, ReportWorkLine line, String planEntityId) throws Exception {
        IEntityData bgData = bgLcp.retrieveDefault();
        ModifyChangeDetail bgChange = new ModifyChangeDetail(bgData.getID());
        bgChange.getPropertyChanges().put("MachiningTaskId", createAssociation("MachiningTaskId", planEntityId));
        bgChange.getPropertyChanges().put("equipmentId", createAssociation("equipmentId", line.equipmentId));
        bgChange.getPropertyChanges().put("EquipmentName", line.equipmentname);
        bgChange.getPropertyChanges().put("MomJobNumber", line.momJobNumber);
        bgChange.getPropertyChanges().put("MomPartDrawingNumber", line.momPartDrawingNumber);
        bgChange.getPropertyChanges().put("compDrawing", line.compDrawing);
        bgChange.getPropertyChanges().put("processCode", line.processCode);
        bgChange.getPropertyChanges().put("processName", line.processName);
        bgChange.getPropertyChanges().put("reportWorkUser", line.reportWorkUser);
        bgChange.getPropertyChanges().put("reportWorkUserId", line.reportworkuserid);
        bgChange.getPropertyChanges().put("reportWorkTime", DateConverter.parseDate(line.reportWorkTime));
        bgChange.getPropertyChanges().put("reportWorkNum", line.reportWorkNum);
        bgChange.getPropertyChanges().put("trumpet", line.trumpet);
        bgChange.getPropertyChanges().put("returnStatus", "");
        bgLcp.modify(bgChange);
    }

    private ReportWorkLine parseReportWorkLine(Map<String, Object> map) throws Exception {
        String taskSource = MapFieldExtractor.getRequiredStringField(map, "Tasksource");
        String machiningTaskId = MapFieldExtractor.getRequiredStringField(map, "Machiningtaskid");
        String userCODE = MapFieldExtractor.getRequiredStringField(map, "userCODE");
        String reportWorkUser = MapFieldExtractor.getOptionalStringField(map, "Reportworkuser");
        String reportworkuserid = MapFieldExtractor.getOptionalStringField(map, "Reportworkuserid");
        String equipmentId = MapFieldExtractor.getOptionalStringField(map, "Equipmentid");
        String equipmentname = MapFieldExtractor.getOptionalStringField(map, "Equipmentname");
        String momJobNumber = MapFieldExtractor.getOptionalStringField(map, "Momjobnumber");
        String momPartDrawingNumber = MapFieldExtractor.getOptionalStringField(map, "Mompartdrawingnumber");
        String compDrawing = MapFieldExtractor.getOptionalStringField(map, "Compdrawing");
        String processCode = MapFieldExtractor.getOptionalStringField(map, "Processcode");
        String processName = MapFieldExtractor.getOptionalStringField(map, "Processname");
        String reportWorkTime = MapFieldExtractor.getRequiredStringField(map, "Reportworktime");
        BigDecimal reportWorkNum = MapFieldExtractor.getRequiredFloatField(map, "Reportworknum");
        String trumpet = MapFieldExtractor.getOptionalStringField(map, "Trumpet");

        if (StringConvertUtil.isEmpty(machiningTaskId)) {
            throw new Exception("任务ID不能为空！");
        }
        if (StringConvertUtil.isEmpty(userCODE)) {
            throw new Exception("人员编码不能为空！");
        }
      /*  if (StringConvertUtil.isEmpty(reportWorkUser)) {
            throw new Exception("报工人不能为空！");
        }
        if (StringConvertUtil.isEmpty(equipmentId)) {
            throw new Exception("设备ID不能为空！");
        }
        if (StringConvertUtil.isEmpty(momJobNumber)) {
            throw new Exception("工号不能为空！");
        }
        if (StringConvertUtil.isEmpty(momPartDrawingNumber)) {
            throw new Exception("部件号不能为空！");
        }
        if (StringConvertUtil.isEmpty(compDrawing)) {
            throw new Exception("零件图号不能为空！");
        }
        if (StringConvertUtil.isEmpty(processCode)) {
            throw new Exception("工序编码不能为空！");
        }
        if (StringConvertUtil.isEmpty(processName)) {
            throw new Exception("工序名称不能为空");
        }
        if (StringConvertUtil.isEmpty(reportWorkTime)) {
            throw new Exception("报工时间不能为空");
        }*/
        if (reportWorkNum.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("报工数量不能小于或等于0！");
        }

        ReportWorkLine line = new ReportWorkLine();
        line.taskSource = taskSource.trim();
        line.machiningTaskIdRaw = machiningTaskId.trim();
        line.reportWorkUser = reportWorkUser;
        line.reportworkuserid = reportworkuserid;
        line.equipmentId = equipmentId;
        line.equipmentname = equipmentname;
        line.momJobNumber = momJobNumber;
        line.momPartDrawingNumber = momPartDrawingNumber;
        line.compDrawing = compDrawing;
        line.processCode = processCode;
        line.processName = processName;
        line.reportWorkTime = reportWorkTime;
        line.reportWorkNum = reportWorkNum;
        line.trumpet = trumpet;

        if ("1".equals(line.taskSource)) {
            line.batch = (String) map.get("batch");
            Object batchQtyObj = map.get("batchQTY");
//            line.batch = requireMapValueAsNonEmptyString(map, "batch", "核电报工分批号");
           /* if (batchQtyObj == null || batchQtyObj.toString().trim().isEmpty()) {
                batchQtyObj = map.get("batchQty");
            }
            if (batchQtyObj == null || batchQtyObj.toString().trim().isEmpty()) {
                throw new Exception("核电报工分批数量不能为空（字段 batchQTY 或 batchQty）");
            }*/
            line.batchQtyStr = (String) batchQtyObj;
            line.hdUserCode = userCODE;
        } else if (!"0".equals(line.taskSource)) {
            throw new Exception("不支持的任务类型Tasksource=" + line.taskSource + "（核电:1，常规:0）");
        }
        return line;
    }

    private static String requireMapValueAsNonEmptyString(Map<String, Object> map, String field, String label) throws Exception {
        Object v = map.get(field);
        if (v == null || v.toString().trim().isEmpty()) {
            throw new Exception(label + "不能为空（字段 " + field + "）");
        }
        return v.toString().trim();
    }

    private static final class ReportWorkLine {
        String taskSource;
        /**
         * 常规：机加计划主键；核电：核电任务ID（HDTASKID）
         */
        String machiningTaskIdRaw;
        BigDecimal reportWorkNum;
        String reportWorkUser;
        String reportworkuserid;
        String equipmentId;
        String equipmentname;
        String momJobNumber;
        String momPartDrawingNumber;
        String compDrawing;
        String processCode;
        String processName;
        String reportWorkTime;
        String trumpet;
        String batch;
        String batchQtyStr;
        String hdUserCode;
    }

    private static final class ReportWorkPlanContext {
        final String planEntityId;
        final BigDecimal qty;
        final BigDecimal finishNumBefore;
        final String dispatcherOrderId;

        ReportWorkPlanContext(String planEntityId, BigDecimal qty, BigDecimal finishNumBefore, String dispatcherOrderId) {
            this.planEntityId = planEntityId;
            this.qty = qty;
            this.finishNumBefore = finishNumBefore;
            this.dispatcherOrderId = dispatcherOrderId;
        }
    }

    @Override
    public Result<?> machiningTasksIssuing(List<MachiningTasksIssuingVo> jhIdList) {
        if (CollectionUtils.isEmpty(jhIdList)) {
            LogUtil.error("任务下发失败：未选择任何需要下发的任务");
            return Result.error("请选择需要下发的任务！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            modifyTaskStatus(jhIdList);
            callControlApi(jhIdList);
            return Result.OK("任务下发成功！");
        });
    }

    @Override
    public Result<?> synPersonInfo() {
        return SessionUtils.executeMethod(() -> {
            String sql = "SELECT u.ID,\n" +
                    "       u.CODE,\n" +
                    "       u.NAME_CHS Name\n" +
                    "FROM GSPOWNERASSGROUP g\n" +
                    "         left join GSPUSER u on u.ID = g.OWNERID\n" +
                    "  WHERE u.ID IS NOT NULL  AND  g.GROUPID = '6c043ba4-d1c4-0105-f159-790852889d41'\n";
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<User> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<User>() {
            });
            if (CollectionUtils.isEmpty(result)) {
                throw new Exception("人员查询为空，未请求集控接口！");
            }
            List<Map<String, Object>> resList = new ArrayList<>();
            Map<String, Object> map = new HashMap<>();
            map.put("Class", "person");
            List<Map<String, String>> list = new ArrayList<>();
            for (User user : result) {
                Map<String, String> personMap = new HashMap<>();
                personMap.put("Id", user.getId());
                personMap.put("Code", user.getCode());
                personMap.put("Name", user.getName());
                personMap.put("Type", null);
                personMap.put("Area", null);
                personMap.put("Status", "0");
                personMap.put("Remark", null);
                list.add(personMap);
            }
            map.put("Data", list);
            resList.add(map);
            synSBRYControlApi(resList);
            return Result.OK("同步人员信息成功！");
        });
    }

    @Override
    public Result<?> basicDataRetrieval(List<MachiningBaseDataDTO> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("回传参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jcsjLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJRWMETAID.getMetaId());
            for (MachiningBaseDataDTO dto : list) {
                if (jcsjLcp.retrieve(dto.getId()) == null || jcsjLcp.retrieve(dto.getId()).getData() == null) {
                    throw new Exception(String.format("根据基础数据ID未查询到数据，ID为：【%s】", dto.getId()));
                }
                String fileId = uploadFileToRemote(dto);
                ModifyChangeDetail detail = new ModifyChangeDetail(dto.getId());
                detail.getPropertyChanges().put("compDrawing", dto.getCompdrawing());
                detail.getPropertyChanges().put("compName", dto.getCompname());
                detail.getPropertyChanges().put("ProcessCode", dto.getProcesscode());
                detail.getPropertyChanges().put("ProcessName", dto.getProcessname());
//                detail.getPropertyChanges().put("SimplifiedDiagramURLId", fileId);
                detail.getPropertyChanges().put("AttachmentID", fileId);
                detail.getPropertyChanges().put("AttachmentName", dto.getFilename());
                detail.getPropertyChanges().put("AttachmentSuffixType", dto.getFilesuffixtype());
                jcsjLcp.modify(detail);
            }
            jcsjLcp.save();
            return Result.OK("基础数据回传成功！");
        });
    }

    @Override
    public Result<?> compQuery(CompQuery query) {
        if (query == null || StringConvertUtil.isEmpty(query.getAssemblyDrawingNo())) {
            return Result.error("部件图号不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = compQuerySql(query);
            if (!StringConvertUtil.isEmpty(query.getPartCategory())) {
                sql += " AND partCategory LIKE '%" + query.getPartCategory() + "%' ";
            }
            if (!StringConvertUtil.isEmpty(query.getPartDrawingNo())) {
                sql += " AND partDrawingNo LIKE '%" + query.getPartDrawingNo() + "%' ";
            }
            List<CompReturnVo> resList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CompReturnVo>() {
            });
            return Result.OK(resList, "零件查询成功！");
        });
    }

    @Override
    public Result<?> materialRK(List<ReceiveMaterialsForStorage> materialsForStorageList) {
        if (CollectionUtils.isEmpty(materialsForStorageList)) {
            return Result.error("接收参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp ljcrkLcp = LcpUtils.getLcp(EntityIdEnum.LJCRKMETAID.getMetaId());
            IStandardLcp BBLcp = LcpUtils.getLcp(EntityIdEnum.BBMETAID.getMetaId());
            CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            Map<String, List<ReceiveMaterialsForStorage>> groupMap = materialsForStorageList.stream()
                    .collect(Collectors.groupingBy(
                            item -> item.getWorkNo() + "_" + item.getAssemblyDrawingNo(),
                            Collectors.toList() // 分组后的值为同组的列表
                    ));
            for (String key : groupMap.keySet()) {
                List<ReceiveMaterialsForStorage> childList = groupMap.get(key);
                IEntityData mainDate = ljcrkLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainDate.getID());
                String momCode = codeRuleBEAssignService.generate(EntityIdEnum.LJCRKMETAID.getMetaId(), DEFAULT_IN_FIELD, mainDate, DEFAULT_IN_CODE_RULE_ID);
                mainChange.getPropertyChanges().put(DEFAULT_IN_FIELD, momCode);
                mainChange.getPropertyChanges().put("MomManufacturers", "");
                mainChange.getPropertyChanges().put("MomDocumentType", "0");
                mainChange.getPropertyChanges().put("MomDocumentState", "0");
                mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                AssociationInfo ckAss = new AssociationInfo();
                ckAss.setValue("MomWarehouseId", LJK101_CK_ID);
                mainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
                AssociationInfo employeeAss = new AssociationInfo();
                employeeAss.setValue("MomHandledBy", "");
                mainChange.getPropertyChanges().put("MomHandledBy", employeeAss);
                AssociationInfo scglAss = new AssociationInfo();
                Object o = getBqlExecuter().executeScalar(queryProductionPlan(childList.get(0)));
                scglAss.setValue("MomProductionPlan", o == null ? "" : o.toString());
                mainChange.getPropertyChanges().put("MomProductionPlan", scglAss);
                mainChange.getPropertyChanges().put("MomNotes", "");
                BigDecimal sum = childList.stream().map(ReceiveMaterialsForStorage::getQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
                mainChange.getPropertyChanges().put("MomTotalNumber", sum);
                AssociationInfo bzAss = new AssociationInfo();
                bzAss.setValue("MomTeamId", "");
                mainChange.getPropertyChanges().put("MomTeamId", bzAss);
                mainChange.getPropertyChanges().put("MomJobNumber", childList.get(0).getWorkNo());
                mainChange.getPropertyChanges().put("MomPartDrawingNo", childList.get(0).getAssemblyDrawingNo());
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMLJCRKMXSYM");
                ArrayList<String> list = new ArrayList<>();
                list.add(mainDate.getID());
                for (ReceiveMaterialsForStorage data : childList) {
                    IEntityData childData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    AssociationInfo ljqdAss = new AssociationInfo();
                    String queryPartListSql = queryPartList(data.getAssemblyDrawingNo(), data.getPartDrawingNo());
                    Object compId = getBqlExecuter().executeScalar(queryPartListSql);
                    if (compId == null) {
                        throw new Exception(String.format("根据部件图号【%s】，零件图号【%s】未查询到零件ID", data.getAssemblyDrawingNo(), data.getPartDrawingNo()));
                    }
                    ljqdAss.setValue("MomPartList", compId.toString());
                    childChange.getPropertyChanges().put("MomPartList", ljqdAss);
                    childChange.getPropertyChanges().put("MomCurrentInventory", data.getQuantity());
                    childChange.getPropertyChanges().put("MomNumber", data.getQuantity());
                    AssociationInfo hwAss = new AssociationInfo();
                    hwAss.setValue("MomGoodsAllocation", LJK101_HW_ID);
                    childChange.getPropertyChanges().put("MomGoodsAllocation", hwAss);
                    AssociationInfo kqAss = new AssociationInfo();
                    kqAss.setValue("MomReservoirArea", LJK101_KQ_ID);
                    childChange.getPropertyChanges().put("MomReservoirArea", kqAss);
                    childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                    childChange.getPropertyChanges().put("MomMaterialCode", null);
                    String sql = getMomMaterialIdSql(compId.toString());
                    Object momMaterialId = getBqlExecuter().executeScalar(sql);
                    childChange.getPropertyChanges().put("MomMaterialId", momMaterialId == null ? "" : momMaterialId.toString());
                    childChange.getPropertyChanges().put("MomBJGUID", "");
                    String queryBBDataSql = queryBBDataSql(LJK101_CK_ID, o.toString(), compId.toString(), LJK101_KQ_ID,
                            LJK101_HW_ID, null);
                    List<DynamicResultRow> BBDatas = getBqlExecuter().executeSelectStatement(queryBBDataSql);
                    if (!CollectionUtil.isEmpty(BBDatas)) {
                        DynamicResultRow dynamicResultRow = BBDatas.get(0);
                        Object ID = dynamicResultRow.get("ID");
                        Object CurrentInventory = dynamicResultRow.get("CurrentInventory");
                        ModifyChangeDetail BBMainChange = new ModifyChangeDetail(ID.toString());
                        BBMainChange.getPropertyChanges().put("CurrentInventory", data.getQuantity().add(new BigDecimal(CurrentInventory.toString())));
                        BBLcp.modify(BBMainChange);
                        childChange.getPropertyChanges().put("MomBBID", ID);
                    } else {
                        IEntityData newBBData = BBLcp.retrieveDefault();
                        ModifyChangeDetail BBMainChange = new ModifyChangeDetail(newBBData.getID());
                        BBMainChange.getPropertyChanges().put("MomWarehouseId", createAssociation("MomWarehouseId", LJK101_CK_ID));
                        BBMainChange.getPropertyChanges().put("MomProductionPlan", createAssociation("MomProductionPlan", o.toString()));
                        BBMainChange.getPropertyChanges().put("MomPartList", createAssociation("MomPartList", compId.toString()));
                        BBMainChange.getPropertyChanges().put("MomReservoirArea", createAssociation("MomReservoirArea", LJK101_KQ_ID));
                        BBMainChange.getPropertyChanges().put("MomGoodsAllocation", createAssociation("MomGoodsAllocation", LJK101_HW_ID));
                        BBMainChange.getPropertyChanges().put("MomJobNumber", childList.get(0).getWorkNo());
                        BBMainChange.getPropertyChanges().put("MomPartDrawingNo", childList.get(0).getAssemblyDrawingNo());
                        BBMainChange.getPropertyChanges().put("MomBJGUID", null);
                        BBMainChange.getPropertyChanges().put("MomMaterialId", momMaterialId);
                        BBMainChange.getPropertyChanges().put("MomMaterialCode", null);
                        //当前库存
                        BBMainChange.getPropertyChanges().put("CurrentInventory", data.getQuantity());
                        BBLcp.modify(BBMainChange);
                        childChange.getPropertyChanges().put("MomBBID", newBBData.getID());
                    }
                    mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                    ljcrkLcp.modify(mainChange);
                    BBLcp.save();
                }
                ljcrkLcp.save();
            }
            return Result.OK("零件入库成功！");
        });
    }

    @Override
    public Result<?> ncrReceive(List<NcrReceive> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("接收参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp lcp = LcpUtils.getLcp(EntityIdEnum.NCRJGJSMETAID.getMetaId());
            for (NcrReceive ncrReceive : list) {
                IEntityData data = lcp.retrieveDefault();
                ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                HashMap<String, Object> changes = detail.getPropertyChanges();
                changes.put("taskID", ncrReceive.getTaskID());
                changes.put("batch", ncrReceive.getBatch());
                changes.put("ncrCode", ncrReceive.getNcrCode());
                changes.put("ncrId", ncrReceive.getNcrId());
                changes.put("handMsg", ncrReceive.getHandMsg());
                lcp.modify(detail);
            }
            lcp.save();
            return Result.OK("接收成功！");
        });
    }

    @Override
    public Result<?> receiveHdTask(List<ReceiveHdTask> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("接收参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp lcp = LcpUtils.getLcp(EntityIdEnum.JJJHMETAID.getMetaId());
            for (ReceiveHdTask task : list) {
                IEntityData data = lcp.retrieveDefault();
                ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                HashMap<String, Object> changes = detail.getPropertyChanges();
                changes.put("hdTaskId", task.getTaskID());
                //1:核电 0：常规
                changes.put("TaskSource", "1");
                changes.put("planStatus", "2");
                changes.put("MomJobNumber", task.getMomJobNumber());
                changes.put("compCode", task.getMomPartCode());
                changes.put("compId", createAssociation("compId", task.getMomPartId()));
                changes.put("MomPartDrawingNumber", task.getMomPartsDrawingNumber());
                changes.put("momPartsDrawingName", task.getMomPartsDrawingName());
                changes.put("compDrawing", task.getMomPartDrawingNumber());
                changes.put("compName", task.getMomPartName());
                changes.put("materialId", task.getTexture());
                changes.put("specifications", task.getSpecific());
                changes.put("outerDiameter", task.getOuterDiameter() == null || task.getOuterDiameter().equals("") ? BigDecimal.ZERO : new BigDecimal(task.getOuterDiameter()));
                changes.put("wallThickness", task.getWallThickness() == null || task.getWallThickness().equals("") ? BigDecimal.ZERO : new BigDecimal(task.getWallThickness()));
                changes.put("zjHours", task.getQuasiHours());
                changes.put("djHours", task.getSingleHours());
                changes.put("hjHours", task.getTotalHours());
                changes.put("processSerialNumber", task.getOpNumber());
                changes.put("processCode", task.getOpCODE());
                changes.put("processName", task.getOpName());
                changes.put("drawingPreviewId", task.getDrawingID());
                changes.put("fileInfoUrlId", task.getDrawingID());
                changes.put("qty", task.getQty());
                changes.put("employeeCodes", task.getUsercode());
                lcp.modify(detail);
            }
            lcp.save();
            List<MachiningTasksIssuingVo> voList = convert(list);
            LogUtil.error(String.format("转换后请求集控计划下发数据%s", JSON.toJSONString(voList)));
            callControlApi(voList);
            return Result.OK("接收成功！");
        });
    }

    @Override
    public Result<?> hdPlanWithdrawal(List<Map<String, String>> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("接收参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            List<MachiningTasksIssuingVo> targetList = new ArrayList<>();
            for (Map<String, String> task : list) {
                MachiningTasksIssuingVo vo = new MachiningTasksIssuingVo();
                String taskID = task.get("taskID");
                String userCode = task.get("userCODE");
                String sql = " UPDATE\n" +
                        "    DGMOMPTDGMOMGLSYMJJJH101\n" +
                        "SET MOMCREATEEDIT_LASTCHANGEDBY = '" + userCode + "',\n" +
                        "    MOMCREATEEDIT_LASTCHANGEDON = SYSDATE,\n" +
                        "    MOMDATASTATE                = 1\n" +
                        "WHERE HDTASKID = '" + taskID + "' ";
                int i = getBqlExecuter().executeBqlStatement(sql);
                vo.setTaskId(taskID);
                vo.setUserCode(userCode);
                targetList.add(vo);
            }
//            callControlApi(targetList);
            return Result.OK("接收成功！");
        });
    }

    @Override
    public Result<?> synchronizedUpstreamProcesses(List<SynchronizedUpstreamProcessesDto> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("接收参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            LogUtil.error(String.format("接收前置工序数据%s", JSON.toJSONString(list)));
            IStandardLcp lcp = LcpUtils.getLcp(EntityIdEnum.QZGXTBMETAID.getMetaId());
            for (SynchronizedUpstreamProcessesDto task : list) {
                IEntityData data = lcp.retrieveDefault();
                ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                HashMap<String, Object> changes = detail.getPropertyChanges();
                changes.put("taskID", task.getTaskID());
                changes.put("momJobNumber", task.getMomJobNumber());
                changes.put("momPartsDrawingName", task.getMomPartsDrawingName());
                changes.put("momPartsDrawingNumber", task.getMomPartsDrawingNumber());
                changes.put("momPartDrawingNumber", task.getMomPartDrawingNumber());
                changes.put("momPartName", task.getMomPartName());
                changes.put("Texture", task.getTexture());
                changes.put("Specific", task.getSpecific());
                changes.put("OuterDiameter", task.getOuterDiameter());
                changes.put("WallThickness", task.getWallThickness());
                changes.put("SingleWeight", task.getSingleWeight());
                changes.put("batch", task.getBatch());
                changes.put("batchQTY", task.getBatchQTY());
                changes.put("PartsNum", task.getPartsNum());
                changes.put("NextProcessId", task.getNextProcessId());
                lcp.modify(detail);
            }
            lcp.save();
            return Result.OK("接收成功！");
        });
    }


    public List<MachiningTasksIssuingVo> convert(List<ReceiveHdTask> sourceList) {

        List<MachiningTasksIssuingVo> targetList = new ArrayList<>();
        for (ReceiveHdTask src : sourceList) {
            MachiningTasksIssuingVo vo = new MachiningTasksIssuingVo();
            // 基础字段
            vo.setTaskId(src.getTaskID());
            vo.setTaskType(src.getTakeType());
            vo.setProcessCode(src.getMomJobNumber());
            vo.setCompCode(src.getMomPartsDrawingNumber());
            vo.setPartsNum(src.getMomPartCode());
            vo.setPartsCode(src.getMomPartDrawingNumber());
            vo.setPartsName(src.getMomPartName());
            vo.setTexture(src.getTexture());
            vo.setSpecific(src.getSpecific());
            vo.setPartsId(src.getMomPartId());
            // String → BigDecimal
            vo.setOuterDiameter(parseBigDecimal(src.getOuterDiameter()));
            vo.setWallThickness(parseBigDecimal(src.getWallThickness()));
            // 数量
            vo.setQuality(src.getQty());
            // 工序
            vo.setProcessId(src.getOpCODE());
            vo.setProcessName(src.getOpName());
            vo.setProcessNumber(parseBigDecimal(src.getOpNumber()));
            // 工时
            vo.setQuasiHours(src.getQuasiHours());
            vo.setSingleHours(src.getSingleHours());
            vo.setTotalHours(src.getTotalHours());
            // 程序 & 图纸
            vo.setProcessProgramId(src.getProgramID());
            vo.setPaperId(src.getDrawingID());
            // 人员
            vo.setPersonId(src.getUsercode());
            vo.setIssuedStatus("0");
            vo.setMomDataStatus(false);
            targetList.add(vo);
        }
        return targetList;
    }

    private BigDecimal parseBigDecimal(String value) {

        if (value == null || value.trim().isEmpty()) {
            return BigDecimal.ZERO;
        }

        try {
            return new BigDecimal(value);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    private String getMomMaterialIdSql(String momPartList) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT MOMCOMPONENTID " +
                " FROM DGMOMPTDGFGMBOM " +
                " WHERE MOMDATASTATE = 0 " +
                "  AND MOMCOMPONENTGID = '" + momPartList + "' ");
        return sb.toString();
    }

    private String queryBBDataSql(String momWarehouseId, String momProductionPlan, String momPartList, String momReservoirArea, String momGoodsAllocation, String momBoxNo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID, " +
                "       CURRENTINVENTORY,MomManufacturers,MomUserInfo,MomBorrowInfo " +
                "FROM DGMOMPTDGMOMGLSYMLJCRKBB " +
                "WHERE MOMWAREHOUSEID = '" + momWarehouseId + "' " +
                "  AND MOMRESERVOIRAREA = '" + momReservoirArea + "' " +
                "  AND MOMGOODSALLOCATION = '" + momGoodsAllocation + "' " +
                "  AND MOMPRODUCTIONPLAN = '" + momProductionPlan + "' " +
                "  AND MOMPARTLIST = '" + momPartList + "' ");
        if (momBoxNo == null) {
            sb.append(" AND MOMBOXNO IS NULL ");
        } else {
            sb.append(" AND MOMBOXNO = '" + momBoxNo + "' ");
        }
        return sb.toString();
    }

    private String queryPartList(String assemblyDrawingNo, String partDrawingNo) {
        return "select\n" +
                "    ID\n" +
                "FROM DGMOMPTDGFGMCOMPONENT\n" +
                "WHERE SSBJGUID = (SELECT SSBJGUID\n" +
                "                  FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                  WHERE DRAWING = '" + assemblyDrawingNo + "'\n" +
                "                    AND SSBJBB =\n" +
                "                        (SELECT MAX(SSBJBB) FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + assemblyDrawingNo + "')\n" +
                "                      FETCH FIRST 1 ROW ONLY)\n" +
                "  AND SEQNO != '0'\n" +
                "  AND DRAWING = '" + partDrawingNo + "'";
    }

    private String queryProductionPlan(ReceiveMaterialsForStorage data) {
        return "select\n" +
                "    ID\n" +
                "from DGMOMPTDGMOMGLCLFSCGL\n" +
                "where HASDELETED = 0\n" +
                "  and MOMJOBNUMBER = '" + data.getWorkNo() + "'\n" +
                "  and MOMPARTSDRAWINGNUMBER = '" + data.getAssemblyDrawingNo() + "' ";
    }

    private String compQuerySql(CompQuery query) {
        return "with part_data as (select DRAWING  assemblyDrawingNo,\n" +
                "                          COMPNAME assemblyName,\n" +
                "                          SSBJGUID\n" +
                "                   FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                   WHERE SSBJGUID = (SELECT SSBJGUID\n" +
                "                                     FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                     WHERE DRAWING = '" + query.getAssemblyDrawingNo() + "'\n" +
                "                                       AND SSBJBB =\n" +
                "                                           (SELECT MAX(SSBJBB) FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + query.getAssemblyDrawingNo() + "')\n" +
                "                                         FETCH FIRST 1 ROW ONLY)\n" +
                "                     AND SEQNO = '0'),\n" +
                "     qzgx_datas as (select ''                   materialId,\n" +
                "                           ''                   assemblyDrawingNo,\n" +
                "                           momPartsDrawingName  assemblyName,\n" +
                "                           momPartDrawingNumber partDrawingNo,\n" +
                "                           momPartName          partName,\n" +
                "                           ''                   partCategory,\n" +
                "                           ''                   processSeq,\n" +
                "                           NextProcessId        processCode,\n" +
                "                           Texture              material,\n" +
                "                           Specific             specification,\n" +
                "                           OuterDiameter        outerDiameter,\n" +
                "                           WallThickness        wallThickness,\n" +
                "                           batch                smallSize,\n" +
                "                           SINGLEWEIGHT         unitWeight,\n" +
                "                           to_number(batchQTY)  quantity,\n" +
                "                           '1'                  taskSource\n" +
                "                    from DGMOMPTDGMOMGLSYMQZGXTB\n" +
                "                    where MOMDATASTATE = 0\n" +
                "                      and momPartsDrawingNumber = '" + query.getAssemblyDrawingNo() + "'),\n" +
                "     cg_mom_datas as (SELECT d.MOMCOMPONENTID              materialId,\n" +
                "                             p.assemblyDrawingNo,\n" +
                "                             p.assemblyName,\n" +
                "                             q.DRAWING                     partDrawingNo,\n" +
                "                             q.COMPNAME                    partName,\n" +
                "                             q.LJLB                        partCategory,\n" +
                "                             TO_CHAR(a.MOMPROCEDURENUMBER) processSeq,\n" +
                "                             a.MOMPROCEDURECODE            processCode,\n" +
                "                             q.MRL                         material,\n" +
                "                             q.PLMGUIGE                    specification,\n" +
                "                             q.DIAMETER                    outerDiameter,\n" +
                "                             q.WALLTHICK                   wallThickness,\n" +
                "                             ''  as                        smallSize,\n" +
                "                             q.SINGLEWEIGHT                unitWeight,\n" +
                "                             to_number(q.QTY)              quantity,\n" +
                "                             '0' as                        taskSource\n" +
                "                      FROM DGMOMPTDGFGMCOMPONENT q\n" +
                "                               LEFT JOIN DGMOMPTDGFGMPROCESSROUTE b ON b.MOMCOMPONENTGID = q.id\n" +
                "                               LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX a ON a.PARENTID = b.id and a.MOMPROCEDURENUMBER = 1\n" +
                "                               LEFT JOIN DGMOMPTDGFGMBOM d ON q.ID = d.MOMCOMPONENTGID\n" +
                "                               left join part_data p on p.SSBJGUID = q.SSBJGUID\n" +
                "                      WHERE q.SSBJGUID = (SELECT SSBJGUID\n" +
                "                                          FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                          WHERE DRAWING = '" + query.getAssemblyDrawingNo() + "'\n" +
                "                                            AND SSBJBB =\n" +
                "                                                (SELECT MAX(SSBJBB) FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + query.getAssemblyDrawingNo() + "')\n" +
                "                                              FETCH FIRST 1 ROW ONLY)\n" +
                "                        AND q.SEQNO != '0'),\n" +
                "     connect_datas as (select *\n" +
                "                       from cg_mom_datas\n" +
                "                       union all\n" +
                "                       select *\n" +
                "                       from qzgx_datas)\n" +
                "select materialId,\n" +
                "       assemblyDrawingNo,\n" +
                "       assemblyName,\n" +
                "       partDrawingNo,\n" +
                "       partName,\n" +
                "       partCategory,\n" +
                "       processSeq,\n" +
                "       processCode,\n" +
                "       material,\n" +
                "       specification,\n" +
                "       outerDiameter,\n" +
                "       wallThickness,\n" +
                "       smallSize,\n" +
                "       unitWeight,\n" +
                "       quantity,\n" +
                "       taskSource\n" +
                "from connect_datas\n" +
                "where 1 = 1";
    }

    /**
     * 上传文件
     */
    public String uploadFileToRemote(MachiningBaseDataDTO dto) throws IOException {
        String url = "http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload";
        byte[] fileBytes = Base64.getDecoder().decode(dto.getFiles());
        // 构造临时文件
        File temp = FileUtil.createTempFile("upload-", dto.getFilename(), null, true);
        File file = FileUtil.writeBytes(fileBytes, temp);
        String result = HttpRequest.post(url)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
                .header("X-ECC-Current-Tenant", "921184")
                .header("Accept-Language", "zh-CHS")
                .form("files", file)
//                .timeout(20000)
                .execute()
                .body();
        return result.replace("\"", "");
    }

    private void synSBRYControlApi(List<Map<String, Object>> resList) throws Exception {
        try {
            long timestamp = new Date().getTime() / 1000L;
            String accessToken = Sm3Tools.Sm3EncryptText(APP_KEY + APP_SECRET + timestamp);
            LogUtil.error(String.format("集控接口请求参数：url={%s}, timestamp={%s}, accessToken={%s},人员信息={%s}", PLAN_SYNPERSON_ZS_URL, timestamp, accessToken, JSONObject.toJSONString(resList)));
            String responseStr = HttpRequest.post(PLAN_SYNPERSON_ZS_URL)
//            String responseStr = HttpRequest.post("http://30986959.r10.cpolar.top/scada/api/base/equ-user")
                    .header("X-App-Key", APP_KEY)
                    .header("X-Access-Token", accessToken)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .header("ClientId", CLIENT_ID)
                    .header("OperationCode", SYNPERSON_OPERATION_CODE)
                    .body(JSONObject.toJSONString(resList))
//                    .timeout(HTTP_TIMEOUT)
                    .execute()
                    .body();
            if (responseStr == null) {
                throw new Exception("集控接口响应为空");
            }
            JSONObject response = JSON.parseObject(responseStr);
            LogUtil.error(String.format("集控接口响应：{}", response));
            String code = response.getString("code");
            if (!"0".equals(code)) {
                throw new Exception(String.format("同步人员接口调用失败：%s", response.toJSONString()));
            }
        } catch (Exception e) {
            throw new Exception(String.format("同步人员接口调用异常：%s", e.getMessage()), e);
        }
    }

    private void synControlApi(Map<String, Object> map) throws Exception {
        try {
            long timestamp = new Date().getTime() / 1000L;
            String accessToken = Sm3Tools.Sm3EncryptText(APP_KEY + APP_SECRET + timestamp);
            LogUtil.error(String.format("集控接口请求参数：url={%s}, timestamp={%s}, accessToken={%s}", PLAN_SYNPERSON_CS_URL, timestamp, accessToken));
            String responseStr = HttpRequest.post(PLAN_SYNPERSON_CS_URL)
                    .header("X-App-Key", APP_KEY)
//                    .header("X-Account", ACCOUNT)
                    .header("X-Access-Token", accessToken)
                    .header("X-Timestamp", String.valueOf(timestamp))
//                    .header("ClientId", CLIENT_ID)
//                    .header("OperationCode", SYNPERSON_OPERATION_CODE)
                    .body(JSONObject.toJSONString(map))
                    .timeout(HTTP_TIMEOUT)
                    .execute()
                    .body();
            if (responseStr == null) {
                throw new Exception("集控接口响应为空");
            }
            JSONObject response = JSON.parseObject(responseStr);
            LogUtil.error("集控接口响应：{}", response);
            String code = response.getString("code");
            if (!"200".equals(code)) {
                throw new Exception(String.format("集控接口调用失败：%s", response.toJSONString()));
            }
        } catch (Exception e) {
            throw new Exception(String.format("集控接口调用异常：%s", e.getMessage()), e);
        }
    }


    private void modifyTaskStatus(List<MachiningTasksIssuingVo> jhIdList) throws Exception {
        IStandardLcp jjjhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.JJJHMETAID.getMetaId());
        String userName = CAFContext.current.getCurrentSession().getUserName();
        for (MachiningTasksIssuingVo dto : jhIdList) {
            String taskId = dto.getTaskId();
            validateTaskDto(dto);
            RespectiveRetrieveResult retrieve = jjjhLcp.retrieve(taskId);
            if (retrieve == null || retrieve.getData() == null) {
                throw new Exception(String.format("任务查询失败：taskId=%s 不存在或数据异常", taskId));
            }
            IEntityData data = retrieve.getData();
            ModifyChangeDetail detail = new ModifyChangeDetail(taskId);
            //删除，走撤回操作
            if (dto.getMomDataStatus()) {
                System.out.println("撤回！");
                detail.getPropertyChanges().put("MomDataState", true);
                getBqlExecuter().executeBqlStatement(String.format(UPDATE_JJBGJLB_CH, userName, taskId));
                getBqlExecuter().executeBqlStatement(String.format(UPDATE_DISPATCHORDER_CH, userName, taskId));
            } else {
                BigDecimal issuedQty = parseBigDecimal(data.getValue("MomNumber"), taskId, "已下发数量");
                BigDecimal totalQty = parseBigDecimal(data.getValue("qty"), taskId, "总数量");
                BigDecimal currentIssueQty = dto.getQuality();
                BigDecimal availableQty = totalQty.subtract(issuedQty);
                if (currentIssueQty.compareTo(availableQty) > 0) {
                    throw new Exception(
                            String.format("零件编码【%s】，零件图号【%s】，零件名称【%s】已超过实际可下发数量！已下发：%s，总数量：%s，本次下发：%s",
                                    dto.getPartsNum(), dto.getPartsCode(), dto.getPartsName(),
                                    issuedQty, totalQty, currentIssueQty)
                    );
                }
                BigDecimal remainingQty = availableQty.subtract(currentIssueQty);
                if (remainingQty.compareTo(BigDecimal.ZERO) == 0) {
                    detail.getPropertyChanges().put("planStatus", "2");
                } else {
                    detail.getPropertyChanges().put("planStatus", "1");
                }
                detail.getPropertyChanges().put("MomNumber", issuedQty.add(currentIssueQty));
            }
            jjjhLcp.modify(detail);
        }
        jjjhLcp.save();
        LogUtil.error("任务状态修改完成：共 {} 个任务", jhIdList.size());
    }

    /**
     * 调用集控接口
     */
    private void callControlApi(List<MachiningTasksIssuingVo> jhIdList) throws Exception {

        try {
            List<Object> list = new ArrayList<>();
            jhIdList.forEach(vo -> {
                        Map<String, Object> map = new HashMap<>(40);
                        map.put("TaskId", vo.getTaskId());
                        map.put("ProductId", vo.getProductId());
                        map.put("ProcessCode", vo.getProcessCode());
                        map.put("CompCode", vo.getCompCode());
                        map.put("TaskType", vo.getTaskType());
                        map.put("PartsCode", vo.getPartsCode());
                        map.put("PartsName", vo.getPartsName());
                        map.put("PartsNum", vo.getPartsNum());
                        map.put("PartsId", vo.getPartsId());
                        map.put("MaterialId", vo.getMaterialId());
                        map.put("Texture", vo.getTexture());
                        map.put("Specific", vo.getSpecific());
                        map.put("OuterDiameter", vo.getOuterDiameter() == null ? 0F : vo.getOuterDiameter().floatValue());
                        map.put("WallThickness", vo.getWallThickness() == null ? 0F : vo.getWallThickness().floatValue());
                        map.put("Trumpet", vo.getTrumpet() == null);
                        map.put("SingleWeight", vo.getSingleWeight() == null ? 0F : vo.getSingleWeight().floatValue());
                        map.put("WeightUnit", vo.getWeightUnit());
                        map.put("Quality", vo.getQuality() == null ? 0 : vo.getQuality().intValue());
                        map.put("ProcessNumber", vo.getProcessNumber() == null ? 0 : vo.getProcessNumber().intValue());
                        map.put("ProcessId", vo.getProcessId());
                        map.put("ProcessName", vo.getProcessName());
                        map.put("ProcessDetail", vo.getProcessDetail());
                        map.put("NextProcessId", vo.getNextProcessId());
                        map.put("QuasiHours", vo.getQuasiHours());
                        map.put("SingleHours", vo.getSingleHours());
                        map.put("TotalHours", vo.getTotalHours());
                        map.put("DeviceId", vo.getDeviceId());
                        map.put("TeamId", vo.getTeamId());
                        map.put("PersonId", vo.getPersonId());
                        map.put("ProcessArea", vo.getProcessArea());
                        map.put("ProcessProgramId", vo.getProcessProgramId() == null ? "" : vo.getProcessProgramId());
                        map.put("PaperId", vo.getPaperId() == null ? "" : vo.getPaperId());
                        map.put("IssuedStatus", vo.getIssuedStatus());
                        map.put("MomDataStatus", vo.getMomDataStatus());
                        map.put("userCode", vo.getUserCode());
                        list.add(map);
                    }
            );
            String jsonString = JSON.toJSONString(list, SerializerFeature.WriteMapNullValue);
            LogUtil.error(String.format("转换后请求集控计划下发数据%s", jsonString));
            long timestamp = new Date().getTime() / 1000L;
            String accessToken = Sm3Tools.Sm3EncryptText(APP_KEY + APP_SECRET + timestamp);
            LogUtil.error(String.format("集控接口请求参数：url={%s}, timestamp={%s}, accessToken={%s}", PLAN_XFJK_ZS_URL, timestamp, accessToken));
            String responseStr = HttpRequest.post(PLAN_XFJK_ZS_URL)
//            String responseStr = HttpRequest.post("http://67f2a884.r18.vip.cpolar.cn/scada/api/task/receive")
                    .header("X-App-Key", APP_KEY)
                    .header("X-Access-Token", accessToken)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .header("ClientId", CLIENT_ID)
                    .header("OperationCode", OPERATION_CODE)
                    .body(JSONObject.toJSONString(list))
//                    .timeout(HTTP_TIMEOUT)
                    .execute()
                    .body();
            if (responseStr == null) {
                throw new Exception("集控接口响应为空");
            }
            JSONObject response = JSON.parseObject(responseStr);
            LogUtil.error(String.format("集控接口响应：{%s}", response));
            String code = response.getString("code");
            if (!"0".equals(code)) {
                throw new Exception(String.format("集控接口调用失败：%s", response.toJSONString()));
            }
        } catch (Exception e) {
            throw new Exception(String.format("集控接口调用异常：%s", e.getMessage()), e);
        }
    }

    /**
     * 辅助方法：校验DTO必填字段
     */
    private void validateTaskDto(MachiningTasksIssuingVo dto) throws Exception {
        if (dto.getTaskId() == null) {
            throw new Exception("任务ID不能为空");
        }
        if (dto.getQuality() == null || dto.getQuality().compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception(String.format("零件编码【%s】的下发数量必须大于0", dto.getPartsNum()));
        }
        if (dto.getPartsNum() == null) {
            throw new Exception(String.format("taskId=%s 的零件编码不能为空", dto.getTaskId()));
        }
    }

    private BigDecimal parseBigDecimal(Object value, String taskId, String fieldName) throws Exception {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(value.toString().trim());
        } catch (NumberFormatException e) {
            throw new Exception(String.format("taskId=%s 的%s格式错误：%s", taskId, fieldName, value));
        }
    }

    private String machiningTasksIssuingSql(String ids) {
        return "select j.ID                   TaskId,\n" +
                "       j.PRODUCTIONORDERID    ProductId,\n" +
                "       j.MOMJOBNUMBER         ProcessCode,\n" +
                "       j.MOMPARTDRAWINGNUMBER CompCode,\n" +
                "       j.TASKSOURCE           TaskType,\n" +
                "       j.COMPDRAWING          PartsCode,\n" +
                "       j.COMPCODE             PartsNum,\n" +
                "       j.COMPNAME             PartsName,\n" +
                "       j.COMPID               PartsId,\n" +
                "       j.WLID                 MaterialId,\n" +
                "       j.MATERIALID           Texture,\n" +
                "       j.SPECIFICATIONS       Specific,\n" +
                "       j.OUTERDIAMETER        OuterDiameter,\n" +
                "       j.WALLTHICKNESS        WallThickness,\n" +
                "       j.TRUMPET              Trumpet,\n" +
                "       j.SINGLEWEIGHT         SingleWeight,\n" +
                "       j.QTY                  Quality,\n" +
                "       j.PROCESSCODE          ProcessId,\n" +
                "       TO_NUMBER(j.PROCESSSERIALNUMBER)  ProcessNumber,\n" +
                "       j.PROCESSNAME          ProcessName,\n" +
                "       j.PROCESSCONTENT       ProcessDetail,\n" +
                "       j.NEXTPROCESSCODE      NextProcessId,\n" +
                "       j.ZJHOURS              QuasiHours,\n" +
                "       j.DJHOURS              SingleHours,\n" +
                "       j.HJHOURS              TotalHours,\n" +
                "       j.EQUIPMENTID          DeviceId,\n" +
                "       j.TEAMID               TeamId,\n" +
                "       j.EMPLOYEEID           PersonId,\n" +
                "       j.PROCESSINGAREA       ProcessArea,\n" +
                "       j.BASEID               ProcessId,\n" +
                "       j.FILEINFOURLID        PaperId,\n" +
                "       '0'  as                IssuedStatus,\n" +
                "       'kg' as                WeightUnit\n" +
                "from DGMOMPTDGMOMGLSYMJJJH101 j\n" +
                "where j.ID in (" + ids + ")";
    }

    private void saveDispatcherOrderData(ModifyChangeDetail disOrderChange, MachiningPlanDto dto) {
        HashMap<String, Object> propertyChanges = disOrderChange.getPropertyChanges();
        propertyChanges.put("baseTotalManHour", dto.getHjHours());
        propertyChanges.put("beginDate", new Date());
        propertyChanges.put("componentDrawingName", dto.getCompName());
        propertyChanges.put("componentDrawingNumber", dto.getCompDrawing());
        propertyChanges.put("componentGid", dto.getCompId());
        propertyChanges.put("endDate", DateConverter.parseDate(dto.getPlanCompleteTime()));
        propertyChanges.put("jobNumber", dto.getMomJobNumber());
        propertyChanges.put("materialId", createAssociation("materialId", dto.getWlId()));
        propertyChanges.put("MomWorkshopld", dto.getWorkShopId());
        propertyChanges.put("partOrderPlanId", dto.getProductionOrderId());
        propertyChanges.put("partsDrawingName", dto.getMomPartName());
        propertyChanges.put("partsDrawingNumber", dto.getMomPartDrawingNumber());
        propertyChanges.put("processContent", dto.getProcessContent());
        propertyChanges.put("processName", dto.getProcessName());
        propertyChanges.put("processNo", dto.getProcessCode());
        propertyChanges.put("processSerialNumber", dto.getProcessSerialNumber());
        propertyChanges.put("productionStatus", "0");
        propertyChanges.put("projectName", dto.getProjectName());
        propertyChanges.put("qty", dto.getMomNumber().intValue());
        propertyChanges.put("quasiManHour", new BigDecimal(dto.getZjHours() == null ? "0" : dto.getZjHours()));
        propertyChanges.put("routingDetailId", dto.getGyLineMxId());
        propertyChanges.put("singleManHour", new BigDecimal(dto.getDjHours() == null ? "0" : dto.getDjHours()));
        propertyChanges.put("qcPointType", dto.getQcPointTYPE() == null ? null : (dto.getQcPointTYPE().equals("H") ? "0" : (dto.getQcPointTYPE().equals("W") ? "1" : "9")));
        propertyChanges.put("sdzjhour", new BigDecimal(dto.getSdZjHours() == null ? "0" : dto.getSdZjHours()));
        propertyChanges.put("sddjhour", new BigDecimal(dto.getSdDjHours() == null ? "0" : dto.getSdDjHours()));
        propertyChanges.put("sdhjhour", new BigDecimal(dto.getSdHjHours() == null ? "0" : dto.getSdHjHours()));

    }

    /**
     * 保存机加计划表数据
     *
     * @param jjChange
     * @param dto
     */
    private void saveJJPlanData(ModifyChangeDetail jjChange, MachiningPlanDto dto) {
        HashMap<String, Object> propertyChanges = jjChange.getPropertyChanges();
        propertyChanges.put("ProductionOrderId", createAssociation("ProductionOrderId", dto.getProductionOrderId()));
        propertyChanges.put("MomJobNumber", dto.getMomJobNumber());
        propertyChanges.put("MomPartDrawingNumber", dto.getMomPartDrawingNumber());
        propertyChanges.put("TaskSource", dto.getTaskSource());
        propertyChanges.put("compDrawing", dto.getCompDrawing());
        propertyChanges.put("compName", dto.getCompName());
        propertyChanges.put("compCode", dto.getCompCode());
        propertyChanges.put("compId", createAssociation("compId", dto.getCompId()));
        propertyChanges.put("wlId", dto.getWlId());
        propertyChanges.put("materialId", dto.getMaterialId());
        propertyChanges.put("specifications", dto.getSpecifications());
        propertyChanges.put("outerDiameter", dto.getOuterDiameter() == null ? BigDecimal.ZERO : dto.getOuterDiameter());
        propertyChanges.put("wallThickness", dto.getWallThickness() == null ? BigDecimal.ZERO : dto.getWallThickness());
        propertyChanges.put("trumpet", dto.getTrumpet());
        propertyChanges.put("singleWeight", dto.getSingleWeight() == null ? BigDecimal.ZERO : dto.getSingleWeight());
        propertyChanges.put("qty", dto.getMomNumber() == null ? BigDecimal.ZERO : dto.getMomNumber());
        propertyChanges.put("processSerialNumber", dto.getProcessSerialNumber());
        propertyChanges.put("processCode", dto.getProcessCode());
        propertyChanges.put("nextProcessCode", dto.getNextProcessCode());
        propertyChanges.put("processName", dto.getProcessName());
        propertyChanges.put("processContent", dto.getProcessContent());
        propertyChanges.put("zjHours", dto.getZjHours());
        propertyChanges.put("djHours", dto.getDjHours());
        propertyChanges.put("hjHours", dto.getHjHours());
        propertyChanges.put("equipmentId", createAssociation("equipmentId", dto.getEquipmentId()));
        propertyChanges.put("teamId", createAssociation("teamId", dto.getTeamId()));
        propertyChanges.put("employeeId", dto.getEmployeeId());
        propertyChanges.put("employeeNames", dto.getEmployeeNames());
        propertyChanges.put("employeeCodes", dto.getEmployeeCodes());
        propertyChanges.put("ssbjguid", dto.getSsbjguid());
        propertyChanges.put("processingArea", dto.getProcessingArea());
        propertyChanges.put("baseId", createAssociation("baseId", dto.getBaseId()));
        propertyChanges.put("planStatus", dto.getPlanStatus());
        propertyChanges.put("drawingPreviewId", dto.getDrawingPreviewId());
        propertyChanges.put("planCompleteTime", DateConverter.parseDate(dto.getPlanCompleteTime()));
        propertyChanges.put("planStartTime", new Date());
        propertyChanges.put("fileInfoUrlId", dto.getFileInfoUrlId());
    }

    private String matchProcessByCompIdsSql(List<String> compIds, String partNumber) {
        return " SELECT SUBSTR(c.ssbjdh, 1, INSTR(c.ssbjdh, '/') - 1) partNumber,\n" +
                "       c.ID," +
                "       a.ID GYLXMXID,\n" +
                "       c.COMPNAME,\n" +
                "       c.DRAWING,\n" +
                "       TO_CHAR(\n" +
                "               (substr(nvl(a.SDDJ, '00:00'), 0, instr(nvl(a.SDDJ, '00:00'), ':') - 1)) * 60 +\n" +
                "               (substr(nvl(a.SDDJ, '00:00'), instr(nvl(a.SDDJ, '00:00'), ':') + 1, 2)))        SDDJ,\n" +
                "       TO_CHAR(\n" +
                "               (substr(nvl(a.SDHJ, '00:00'), 0, instr(nvl(a.SDHJ, '00:00'), ':') - 1)) * 60 +\n" +
                "               (substr(nvl(a.SDHJ, '00:00'), instr(nvl(a.SDHJ, '00:00'), ':') + 1, 2)))        SDHJ,\n" +
                "       TO_CHAR(\n" +
                "               (substr(nvl(a.SDZJ, '00:00'), 0, instr(nvl(a.SDZJ, '00:00'), ':') - 1)) * 60 +\n" +
                "               (substr(nvl(a.SDZJ, '00:00'), instr(nvl(a.SDZJ, '00:00'), ':') + 1, 2)))        SDZJ,\n" +
                "       a.MOMPROCEDURECODE,\n" +
                "       a.MOMPROCEDURENAME,    " +
                "       a.MOMPROCEDURECONTENT,\n" +
                "       TO_CHAR(a.MOMPROCEDURENUMBER) MOMPROCEDURENUMBER,\n" +
                "       a.MOMQUALITYPOINT,\n" +
                "       c.MRL,\n" +
                "       c.PLMGUIGE,\n" +
                "       c.WALLTHICK,\n" +
                "       c.DIAMETER,\n" +
                "       c.SINGLEWEIGHT," +
                "       c.QTY,\n" +
                "       TO_CHAR((substr(nvl(a.MOMZJMANHOUR, '00:00'), 0, instr(nvl(a.MOMZJMANHOUR, '00:00'), ':') - 1)) * 60 +\n" +
                "       (substr(nvl(a.MOMZJMANHOUR, '00:00'), instr(nvl(a.MOMZJMANHOUR, '00:00'), ':') + 1, 2))) ZJGS,\n" +
                "       TO_CHAR((substr(nvl(a.MOMHJMANHOUR, '00:00'), 0, instr(nvl(a.MOMHJMANHOUR, '00:00'), ':') - 1)) * 60 +\n" +
                "       (substr(nvl(a.MOMHJMANHOUR, '00:00'), instr(nvl(a.MOMHJMANHOUR, '00:00'), ':') + 1, 2))) HJGS,\n" +
                "       TO_CHAR((substr(nvl(a.MOMDJMANHOUR, '00:00'), 0, instr(nvl(a.MOMDJMANHOUR, '00:00'), ':') - 1)) * 60 +\n" +
                "       (substr(nvl(a.MOMDJMANHOUR, '00:00'), instr(nvl(a.MOMDJMANHOUR, '00:00'), ':') + 1, 2))) DJGS,\n" +
                "       D.MOMCOMPONENTID                              WLID,\n" +
                "       j.ID                                          CXID,\n" +
                "       j.MOMPROGRAMNUMBER,\n" +
                "       j.AttachmentID,\n" +
                "       j.AttachmentName,\n" +
                "       j.AttachmentSuffixType\n" +
                " FROM DGMOMPTDGFGMPROCESSROUTEMX a\n" +
                "         LEFT JOIN DGMOMPTDGFGMPROCESSROUTE b ON a.PARENTID = b.id\n" +
                "         LEFT JOIN DGMOMPTDGFGMCOMPONENT c ON b.MOMCOMPONENTGID = c.id\n" +
                "         LEFT JOIN DGMOMPTDGFGMBOM D ON C.ID = D.MOMCOMPONENTGID\n" +
                "         LEFT JOIN (select ID,\n" +
                "                           COMPDRAWING,\n" +
                "                           COMPNAME,\n" +
                "                           MomProgramNumber,\n" +
                "                           AttachmentID,\n" +
                "                           AttachmentName,\n" +
                "                           AttachmentSuffixType\n" +
                "                    from (select ID,\n" +
                "                                 COMPDRAWING,\n" +
                "                                 COMPNAME,\n" +
                "                                 MomProgramNumber,\n" +
                "                                 AttachmentID,\n" +
                "                                 AttachmentName,\n" +
                "                                 AttachmentSuffixType,\n" +
                "                                 row_number() over (partition by COMPNAME,COMPDRAWING order by MOMTASKVERSION desc) rn\n" +
                "                          from DGMOMPTDGMOMGLSYMJJRW101\n" +
                "                          where MOMDATASTATE = 0)\n" +
                "                    where rn = 1) j on j.COMPNAME = c.COMPNAME and j.COMPDRAWING = c.DRAWING \n" +
                " WHERE c.SSBJGUID = (SELECT SSBJGUID\n" +
                "                    FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                    WHERE DRAWING = '" + partNumber + "'\n" +
                "                    ORDER BY SSBJBB DESC FETCH FIRST 1 ROW ONLY)\n" +
                "  AND c.SEQNO != '0'\n" +
                "  and c.ID IN (" + StringConvertUtil.listConvertInString(compIds) + ")\n" +
                " ORDER BY c.id ";
    }

    private String selectCompSql(SelectCompQuery qo) {
        String str = "";
        if (qo.getCompNumber() != null && !qo.getCompNumber().isEmpty()) {
            str += "  and DRAWING LIKE '%" + qo.getCompNumber() + "%' ";
        }
        if (qo.getRouteLine() != null && !qo.getRouteLine().isEmpty()) {
            str += "  and ROUTELINE LIKE '%" + qo.getRouteLine() + "%' ";
        }
        return " SELECT q.ID, " +
                "       q.DRAWING, " +
                "       q.COMPNAME, " +
                "       q.COMPCODE, " +
                "       q.ROUTELINE, " +
                "       q.QTY,\n" +
                "       route.MOMFILENUMBERS,\n" +
                "       route.CARDNAMEHZ\n" +
                "  FROM DGMOMPTDGFGMCOMPONENT q " +
                "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTE route ON q.id = route.MOMCOMPONENTGID\n" +
                "WHERE q.SSBJGUID = (SELECT SSBJGUID\n" +
                "                  FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                  WHERE DRAWING = '" + qo.getPartNumber() + "'\n" +
                "                    AND SSBJBB = (SELECT MAX(SSBJBB) FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + qo.getPartNumber() + "')\n" +
                "                      FETCH FIRST 1 ROW ONLY)\n" +
                "  AND q.SEQNO != '0' " +
//                "  AND LJLB IN ('大管接头','锻件耳板','产品端盖','锻件大管接头','锻件短','管接头') " +
                str +
                " ";

    }

    private String queryPlanListCountSql(PlanListQuery qo) {
        String filter = queryPlanListFilter(qo);
        String selectColumns = "  COUNT(1) COUNT ";
        String fromWhere = " from DGMOMPTDGMOMGLCLFSCGL\n" +
                "  where HASDELETED = '0'\n" +
                "  and MOMWORKSHOPLD in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6', 'afcd26b9-4103-485f-8c31-12ea8964feed')\n" + filter;
        return SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
    }

    private String queryPlanListSql(PlanListQuery qo) {
        String filter = queryPlanListFilter(qo);
        String selectColumns = "   ID,\n" +
                "       MOMJOBNUMBER,\n" +
                "       MOMPARTSDRAWINGNUMBER,\n" +
                "       MOMPARTSDRAWINGNAME,\n" +
                "       MOMPLANMONTHLY,\n" +
                "       MOMPLANYEAR,\n" +
                "       MOMPROJECTPLAN,\n" +
                "       MOMPROJECTNAME,\n" +
                "       SSBJID,\n" +
                "       MOMWORKSHOPLD, \n" +
                "       NVL(PLANNINGSTATUS,'0')  PLANNINGSTATUS ";
        String fromWhere = " from DGMOMPTDGMOMGLCLFSCGL\n" +
                " where HASDELETED = '0'" +
                " and MOMWORKSHOPLD in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6', 'afcd26b9-4103-485f-8c31-12ea8964feed') " + filter;
        return SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", qo.getPageNum(), qo.getPageSize());
    }

    private String queryPlanListFilter(PlanListQuery qo) {
        StringBuilder sb = new StringBuilder();
        if (qo.getJobNumber() != null && !qo.getJobNumber().isEmpty()) {
            sb.append(" and MOMJOBNUMBER like '%" + qo.getJobNumber() + "%'");
        }
        if (qo.getPartDrawingNumber() != null && !qo.getPartDrawingNumber().isEmpty()) {
            sb.append(" and MOMPARTSDRAWINGNUMBER like '%" + qo.getPartDrawingNumber() + "%'");
        }
        if (qo.getPlanMonth() != null && !qo.getPlanMonth().isEmpty()) {
            sb.append(" and MOMPLANMONTHLY = '" + qo.getPlanMonth() + "'");
        }
        if (qo.getPlanYear() != null && !qo.getPlanYear().isEmpty()) {
            sb.append(" and MOMPLANYEAR = '" + qo.getPlanYear() + "'");
        }
        if (qo.getPlanningStatus() != null && !qo.getPlanningStatus().isEmpty()) {
            sb.append(" and PLANNINGSTATUS = '" + qo.getPlanningStatus() + "'");
        }
        return sb.toString();
    }

    private String getBBMax(MachiningTaskDto machiningTaskDto) {
        return "select MAX(MOMTASKVERSION)\n" +
                "from DGMOMPTDGMOMGLSYMJJRW101\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMPROGRAMNUMBER = '" + machiningTaskDto.getMomProgramNumber() + "'\n" +
                "  and COMPDRAWING = '" + machiningTaskDto.getCompDrawing() + "'";
    }

    private ModifyChangeDetail createMainChange(ModifyChangeDetail mainChange, MachiningTaskDto dto) {

        Map<String, Object> changes = mainChange.getPropertyChanges();
        Map<String, Object> propertyMap = new HashMap<String, Object>() {{
            put("MomProgramNumber", dto.getMomProgramNumber());
            put("WorkshopId", dto.getWorkshopId());
            put("MomDeviceType", dto.getMomDeviceType());
            put("ProcessingEquipment", dto.getProcessingEquipment());
            put("MaterialGrade", dto.getMaterialGrade());
            put("RoughMaterialTypes", dto.getRoughMaterialTypes());
            put("RoughMaterialSize", dto.getRoughMaterialSize());
            put("knife", dto.getKnife());
            put("workwear", dto.getWorkwear());
            put("compDrawing", dto.getCompDrawing());
            put("compName", dto.getCompName());
            put("AttachmentID", dto.getAttachmentID());
            put("AttachmentName", dto.getAttachmentName());
            put("AttachmentSuffixType", dto.getAttachmentSuffixType());
            put("SimplifiedDiagramURLId", dto.getSimplifiedDiagramURLId());
            put("MomTaskStatus", dto.getMomTaskStatus());
            put("ProcessCode", dto.getProcessCode());
            put("ProcessName", dto.getProcessName());
            put("ProcessContent", dto.getProcessContent());
            put("MomNumber", dto.getMomNumber());
            put("MomNotes", dto.getMomNotes());
        }};
        propertyMap.forEach(changes::put);
        return mainChange;
    }

    private String getCompDrawingSql(CompDrawingDto compDrawingDto) {
        StringBuilder sb = new StringBuilder();
        if (compDrawingDto.getCompName() != null && !compDrawingDto.getCompName().isEmpty()) {
            sb.append(" and COMPNAME LIKE '%" + compDrawingDto.getCompName() + "%'");
        }
        if (compDrawingDto.getCompDrawing() != null && !compDrawingDto.getCompDrawing().isEmpty()) {
            sb.append(" and DRAWING LIKE '%" + compDrawingDto.getCompDrawing() + "%'");
        }
        String selectColumns = "  distinct DRAWING compDrawing,\n" +
                "                COMPNAME compName";
        String fromWhere = " from DGMOMPTDGFGMCOMPONENT " +
                " where 1 = 1\n" + sb;
        return SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", compDrawingDto.getPageNum(), compDrawingDto.getPageSize());
    }

    private String getCompDrawingCountSql(CompDrawingDto compDrawingDto) {
        StringBuilder sb = new StringBuilder();
        if (compDrawingDto.getCompName() != null && !compDrawingDto.getCompName().isEmpty()) {
            sb.append(" and COMPNAME LIKE '%" + compDrawingDto.getCompName() + "%'");
        }
        if (compDrawingDto.getCompDrawing() != null && !compDrawingDto.getCompDrawing().isEmpty()) {
            sb.append(" and DRAWING LIKE '%" + compDrawingDto.getCompDrawing() + "%'");
        }
        String selectColumns = "  COUNT(1) COUNT ";
        String fromWhere = " from DGMOMPTDGFGMCOMPONENT " +
                " where 1 = 1\n" + sb;
        return SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
    }
}
