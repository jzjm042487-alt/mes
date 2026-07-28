package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Title: WeldingMaterialApplicationQuery.java
 * @Description: 焊材申请单查询对象
 * @author: sym
 * @date: 2026/6/3 16:46
 */
@Data
public class WeldingMaterialApplicationQuery {
    //单据时间，默认当前年月日
    @JsonProperty("momDocumentTime")
    private String momDocumentTime;

    //申领人，默认当前登录人
    @JsonProperty("userName")
    private String userName;

    //工号
    @JsonProperty("jobNumber")
    private String jobNumber;

    //流程号
    @JsonProperty("processNumber")
    private String processNumber;

    //工序编码
    @JsonProperty("processCode")
    private String processCode;

    //部件号
    @JsonProperty("partNumber")
    private String partNumber;

    //ssbjguid
    @JsonProperty("ssbjguid")
    private String ssbjguid;

    //零件号
    @JsonProperty("componentNumber")
    private String componentNumber;
}
