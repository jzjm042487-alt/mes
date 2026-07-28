package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * @author LJ
 * @date 2023/9/4$
 * @see
 */
@Data
public class RawMaterialVo {
    private String id;//原材料id
    private String mompljlbid;//排料主表id
    private String mommaterialquality;//材质
    private String momspecifications;//规格
    private String momlength;//长度
    private String momrootnumber;//数量
    private String momisuse;//0
    private String momoutsidediameter;//外径
    private String momwallthickness;//壁厚
    private String momisextended;//0
    private String partplanid;//部件订单id
}
