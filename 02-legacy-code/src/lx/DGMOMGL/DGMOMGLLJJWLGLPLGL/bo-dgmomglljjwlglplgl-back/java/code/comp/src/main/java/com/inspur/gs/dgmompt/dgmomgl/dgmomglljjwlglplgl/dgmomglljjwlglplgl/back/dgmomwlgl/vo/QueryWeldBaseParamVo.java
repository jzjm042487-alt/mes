package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 查询焊接基础信息请求参数
 */
@Data
public class QueryWeldBaseParamVo {
    /** 派工单ID */
    private String dispatchOrderId;
    /** 焊接工艺 */
    private String momWps;
    /** 牌号 */
    private String momMark;
    /** 规格 */
    private String momSpecifications;
}
