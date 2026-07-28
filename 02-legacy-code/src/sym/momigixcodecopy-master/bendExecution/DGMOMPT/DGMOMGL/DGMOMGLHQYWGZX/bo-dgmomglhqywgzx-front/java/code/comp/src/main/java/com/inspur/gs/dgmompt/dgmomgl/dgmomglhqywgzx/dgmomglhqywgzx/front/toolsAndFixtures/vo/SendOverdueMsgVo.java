package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

/**
 * @Title: SendOverdueMsgVo.java
 * @Description:
 * @author: sym
 * @date: 2025/12/29 11:01
 */
@Data
public class SendOverdueMsgVo {
    //出入库明细id
    private String MXID;
    //工具名称
    private String MOMMATERIALNAME;
    //工具编码
    private String MOMMATERIALCODE;
    //申请人
    private String MOMAPPLICANT;
    //申请人id
    private String MOMAPPLICANTID;
    //经手人
    private String HANDLEDBY;
    //经手人id
    private String HANDLEDBYID;
    //单据时间
    private String MOMDOCUMENTTIME;
}
