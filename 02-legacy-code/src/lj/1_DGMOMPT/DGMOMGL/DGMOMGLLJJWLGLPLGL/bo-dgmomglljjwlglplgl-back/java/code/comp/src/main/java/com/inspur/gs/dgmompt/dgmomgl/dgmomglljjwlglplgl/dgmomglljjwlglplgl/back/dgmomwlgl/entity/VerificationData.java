package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/8/5$
 * @see
 */
@Data
public class VerificationData {
    private String pljlbId; //排料记录表id
    private BigDecimal momLength;//长度
    private BigDecimal qty;//切法以及拼法合并数量
    private BigDecimal requireQty;//落料单数量
    private String momMaterial;//材质
    private String momSpecifications;//规格
    private String check;
}
