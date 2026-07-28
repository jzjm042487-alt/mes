package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @Date 2024:01:09 09:54:38
 **/
@Data
public class CodeFormationVo {
    //生产订单id
    private String ID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTSDRAWINGNUMBER;
    //部件名称
    private String MOMPARTSDRAWINGNAME;
    //生产状态 (1:未开工,2:已开工,3:已完工)
    private String PRODUCTIONSTATUS;
    //是否匹配 （0：是 1：否）
    private String MOMMATCHRORNOT;
    //编号范围
    private String MomNumberRange;
    //工厂名称
    private String factoryName;
    //车间ID
    private String cjId;
    //编号编制id
    private String BHID;
    private String PARENTID;
    private List<CodeFormationChildVo> childVoList;
}
