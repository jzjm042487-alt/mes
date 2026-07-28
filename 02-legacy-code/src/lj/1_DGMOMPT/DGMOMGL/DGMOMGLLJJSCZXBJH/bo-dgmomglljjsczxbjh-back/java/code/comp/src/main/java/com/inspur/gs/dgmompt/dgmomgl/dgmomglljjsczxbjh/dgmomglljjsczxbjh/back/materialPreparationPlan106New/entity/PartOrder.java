package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Data
public class PartOrder {
    /**
     * id
     */
    private String id;
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件号
     */
    private String momPartsDrawingNumber;
    /**
     * ssbjid
     */
    private String ssbjid;
    /**
     * 日期
     */
    private String partDate;
    private String momComponentDrawNo;//零件图号
    private String momComponentName;//零件名称
    private String momComponentNo;//零件序号
    private String momCuttingSize;//下料尺寸
    private String momMaterial;//材质
    private String momMatter;//物料
    private String momOutsideDiameter;//外径
    private String momWallThickness;//壁厚
    private Integer pageSize;
    private Integer currPage;
    private String momType;//类型(0:备料 1:机加)
    private String momXFStatus; //下发状态
    private String momProcedureName;//下料方式
    //工序短名
    private String momShortName;
    private String momCompCode;//零件编码
}
