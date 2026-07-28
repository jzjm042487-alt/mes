package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

@Data
public class MaterialSummaryVo {
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTSDRAWINGNUMBER;
    //ssbjguid
    private String SSBJID;
    //项目名称
    private String projectName;
    //材料名称
    private String componentName;
    //总重
    private String totalweight;
    //状态
    private String status;
    //材料名称
    private String materialName;
    //材料规格
    private String materialSpecifications;
    //材料牌号
    private String materialGrade;
    //单位
    private String unit;
    //消耗定额
    private String quantity;
}
