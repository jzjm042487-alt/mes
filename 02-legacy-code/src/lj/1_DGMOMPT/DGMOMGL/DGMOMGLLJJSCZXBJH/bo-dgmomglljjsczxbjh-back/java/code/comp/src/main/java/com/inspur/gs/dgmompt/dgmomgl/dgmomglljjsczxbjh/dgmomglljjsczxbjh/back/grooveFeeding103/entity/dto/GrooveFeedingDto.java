package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.entity.dto;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PublicEntity;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/16$
 * @see
 */
@Data
public class GrooveFeedingDto extends PublicEntity {
    //工号
    private String momJobNumber;
    //部件图号
    private String momPartDrawNo;
    //是否自动
    private String momAuto;
    //长度
    private BigDecimal momLength;
}
