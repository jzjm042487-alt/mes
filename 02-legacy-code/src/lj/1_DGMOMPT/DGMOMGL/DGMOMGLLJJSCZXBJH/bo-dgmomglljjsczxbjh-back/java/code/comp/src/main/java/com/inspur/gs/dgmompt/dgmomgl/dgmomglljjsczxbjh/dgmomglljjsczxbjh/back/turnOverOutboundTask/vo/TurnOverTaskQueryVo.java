package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.vo;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.IsUse;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@Data
public class TurnOverTaskQueryVo {
    /**
     * 工号
     */
    @IsUse(value = 2)
    private String MOMJOBNUMBER;
    /**
     * 部件图号
     */
    @IsUse(value = 2)
    private String MOMPARTDRAWNO;
    /**
     * 长度
     */
    @IsUse(value = 1)
    private BigDecimal MOMLENGTH;
    /**
     * 接长形式
     */
    @IsUse(value = 1)
    private String MOMEXTENSIONFORM;
    /**
     * 工序
     */
    @IsUse(value = 1)
    private String MOMPROCESS;

    private Integer currentPage;//当前页

    private Integer pageSize;//展示数量
    private String status;
}
