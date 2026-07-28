package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.net.URI;

public class ApiPathConstants {

    public static final String CLIENTID = "com.dec.mfg.mom";
    public static final String HD_AUTHORIZATION = "Bearer e9f91596-ad00-bad2-7974-6b56e4a37229";
    public static final String HD_CURRENT_TENANT = "921184";
    //一体化请求文件号地址  -------正式环境

    public static final String GET_FILE_NO_ZS_URL = "http://10.81.201.80:9292/com.dec.rnd.nplm.rest.queryDocSystemDataByFileName?fileName=";
    //一体化请求文件号地址  -----测试环境
    public static final String GET_FILE_NO_CS_URL = "http://10.81.132.3:9292/com.dec.rnd.nplm.rest.queryDocSystemDataByFileName?fileName=";
    //根据文件号请求一体化下载文件---正式环境
    public static final String DOWNLOADFILE_ZS_URL = "http://10.81.201.80:9292/com.dec.rnd.nplm.rest.getPDFDocumentOnSign";
    //根据文件号请求一体化下载文件---测式环境
    public static final String DOWNLOADFILE_CS_URL = "http://10.81.201.3:9292/com.dec.rnd.nplm.rest.getPDFDocumentOnSign";
    public static final Map<String, String> DOC_SYSTEM_DATA_QUERY_PARAMS;
    public static final Map<String, String> DOWNLOADFILE_QUERY_PARAMS;

    static {
        Map<String, String> params = new HashMap<>();
        params.put("ClientId", "com.dec.mfg.mom");
        params.put("OperationCode", "com.dec.rnd.nplm.rest.queryDocSystemDataByFileName");

        // 创建不可修改的Map，防止后续被修改
        DOC_SYSTEM_DATA_QUERY_PARAMS = Collections.unmodifiableMap(params);
        Map<String, String> header = new HashMap<>();
        header.put("ClientId", "com.dec.mfg.mom");
        header.put("OperationCode", "com.dec.rnd.nplm.rest.getPDFDocumentOnSign");

        // 创建不可修改的Map，防止后续被修改
        DOWNLOADFILE_QUERY_PARAMS = Collections.unmodifiableMap(header);
    }

    //================================================================101机加计划与核电接口交互api================================================================
    /**
     * 核电任务开工接口地址（正式环境）
     */
    public static final String HD_TASK_START_WORK_ZS_URL = "http://10.81.201.80:9292/com.dec.mfg.hdmom.rest.workStart";

    /**
     * 核电任务开工接口地址（测试环境）
     */
    public static final String HD_TASK_START_WORK_CS_URL = "http://10.81.132.3:9292/com.dec.mfg.hdmom.rest.workStart";

    /**
     * 核电任务完工接口地址（正式环境）
     */
    public static final String HD_TASK_FINISH_WORK_ZS_URL = "http://10.81.201.80:9292/com.dec.mfg.hdmom.rest.workFinish";

    /**
     * 核电任务完工接口地址（测试环境，与开工同主机；path 为 com.dec.mfg.hdmom.rest.workFinish）
     */
    public static final String HD_TASK_FINISH_WORK_CS_URL = "http://10.81.132.3:9292/com.dec.mfg.hdmom.rest.workFinish";

    /**
     * 核电任务报工接口地址（正式环境）
     */
    public static final String HD_TASK_REPORT_WORK_ZS_URL = "http://10.81.201.80:9292/com.dec.mfg.hdmom.rest.reportWorkDG";

    /**
     * 核电任务报工接口地址（测试环境）
     */
    public static final String HD_TASK_REPORT_WORK_CS_URL = "http://10.81.132.3:9292/com.dec.mfg.hdmom.rest.reportWorkDG";

    /**
     * 核电 NCR 小号拆解 createTaskBatch（正式环境）
     */
    public static final String HD_TASK_CREATE_TASK_BATCH_ZS_URL = "http://10.81.201.80:9292/com.dec.mfg.hdmom.rest.createTaskBatch";

    /**
     * 核电 NCR 小号拆解 createTaskBatch（测试环境）
     */
    public static final String HD_TASK_CREATE_TASK_BATCH_CS_URL = "http://10.81.132.3:9292/com.dec.mfg.hdmom.rest.createTaskBatch";


    //================================================================零件库中台与立库系统接口交互api================================================================

    /**
     * 推送转送单收货数据到wms做入库地址
     */
    public static final String PUSH_COMP_INFO_TO_WMS_URL = "http://10.81.132.9:9292/com.dec.mfg.ljk_201.api.AddReceivingBillFromMom";

    /**
     * 201查询立库系统零件库存
     */
    public static final String GET_WMS_COMP_KC_URL = "http://10.81.132.9:9292/com.dec.mfg.ljk_201.api.GetInventoryToMom";
    /**
     * 201推送零件申领数据到wms
     */
    public static final String PUSH_SL_DATA_TO_WMS_URL = "http://10.81.132.9:9292/com.dec.mfg.ljk_201.api.OutShippingOrderFromMom";


    //================================================================附件焊缝101================================================================

    /**
     * 102表面委托新增接口
     */
    public static final String BMWT_ADD_102_URL = "http://10.81.201.80:9292/com.dec.mfg.wqis.api.receiveSurfaceEntrustment";
    /**
     * 102数字系统pdf上传
     */
    public static final String UPLOAD_PDF_TO_SZXT_102_URL = "http://10.81.132.3:9292/com.dec.mfg.wqis.api.uploadSingleFileAndReturnId";



    /**
     * 从接口URL中提取OperationCode。
     * 约定：OperationCode是URL path最后一段（不包含查询参数），例如：
     * http://10.81.201.80:9292/com.dec.mfg.hdmom.rest.workStart
     * -> com.dec.mfg.hdmom.rest.workStart
     */
    public static String extractOperationCodeFromUrl(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("url不能为空");
        }
        try {
            URI uri = URI.create(url);
            String path = uri.getPath();
            if (path == null || path.trim().isEmpty()) {
                throw new IllegalArgumentException("url path为空，无法提取OperationCode: " + url);
            }
            int lastSlashIndex = path.lastIndexOf('/');
            if (lastSlashIndex < 0 || lastSlashIndex == path.length() - 1) {
                throw new IllegalArgumentException("url格式不正确，无法提取OperationCode: " + url);
            }
            return path.substring(lastSlashIndex + 1);
        } catch (Exception e) {
            throw new IllegalArgumentException("url解析失败，无法提取OperationCode: " + url, e);
        }
    }

    /**
     * 构建通用ESB请求头：固定ClientId + 动态OperationCode
     *
     * @param operationCode esb映射的OperationCode（动态）
     */
    public static Map<String, String> getEsbRequestHeaders(String operationCode) {
        if (operationCode == null || operationCode.trim().isEmpty()) {
            throw new IllegalArgumentException("operationCode不能为空");
        }
        Map<String, String> header = new HashMap<>();
        header.put("ClientId", CLIENTID);
        header.put("OperationCode", operationCode);
        header.put("Authorization", HD_AUTHORIZATION);
        header.put("X-ECC-Current-Tenant", HD_CURRENT_TENANT);
        return Collections.unmodifiableMap(header);
    }
}