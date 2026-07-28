package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: LayOutData
 * @projectName code
 * @Description 排料结果数据
 * @date 2023年09月05日 13:57
 */
@Data
public class LayOutData {
    /**
     * 主键
     */
    private String id;
    /**
     * 部件订单ID
     */
    private String partOrderPlanId;
    /**
     * 零件清单ID
     */
    private String momComponentId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;

    /**
     * 管子长度
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer requiredLength;
    /**
     * 需求数量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer requiredNum;

}
