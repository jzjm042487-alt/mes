package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

/**
 * 103质量保证书查询材质规格
 *
 * @Title: GetMaterialVo.java
 * @Description:
 * @author: sym
 * @date: 2026/1/6 16:25
 */
@Data
public class GetMaterialVo {

    //工号---查询条件必传
    private String jobNumber;
    //部件图号 ----查询条件必传
    private String partNumber;
    //零件名称
    private String COMPNAME;
    //材质
    private String MOMMATERIAL;
    //规格
    private String MOMSPECIFICATION;
    //0：质量证明书材料 1：光谱分析报告
    private String momType;

}
