package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.util.List;

/**
 * 零件拆分请求参数
 */
@Data
public class ComponentSplitVo {
    /**
     * 分批订单ID
     */
    private String batchComponentorderId;

    /**
     * 工艺文件号（单个）
     */
    private String momfilenumbers;

    /**
     * 编号数组（A、B、C、D等）
     */
    private List<String> materialCodes;
    /**
     * 零件订单id
     */
    private String componentOrderId;
}
