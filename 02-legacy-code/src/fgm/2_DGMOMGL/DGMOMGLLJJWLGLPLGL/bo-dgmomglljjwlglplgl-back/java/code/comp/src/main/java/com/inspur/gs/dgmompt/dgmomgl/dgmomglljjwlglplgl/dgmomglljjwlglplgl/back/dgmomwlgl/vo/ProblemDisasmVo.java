package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;
import java.util.List;

/**
 * 问题分解表
 */
@Data
public class ProblemDisasmVo {
    /**
     * id
     */
    private String id;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 外径
     */
    private String momoutsidediameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 问题json
     */
    private String momproblemjson;
    /**
     * 结果json
     */
    private String momresultjson;
    /**
     * 原材料数据列表（用于重排时更新材料数据）
     */
    private List<MaterialsDischargerVo> materialsDischarger;
}
