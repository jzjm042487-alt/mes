package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 焊材信息
 */
@Data
public class WeldMaterialVo {

    /** 焊材名称 */
    private String momMaterialName;

    /** 焊材牌号 */
    private String momMark;

    /** 焊材规格 */
    private String momSpecifications;

    /** 数据状态 */
    private String momDataState;

    /** 焊接工艺规程 */
    private String momWps;

    /** 是否已报工 */
    private Integer hasData;
}
