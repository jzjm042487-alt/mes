package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2024:01:09 10:00:12
 **/
@Data
public class CodeFormationChildVo {
    //零件分批id
    private String ID;
    //零件订单id
    private String COMPONENTORDERID;
    //数量
    private BigDecimal QTY;
    //零件图号
    private String DRAWING;
    //零件名称
    private String COMPNAME;
    //材质
    private String MRL;
    //规格
    private String PLMGUIGE;
    //长度
    private String LEN;
    //零件类别
    private String PLMNAME;
    //零件清单id
    private String COMPID;
    //编号
    private String MOMCODENUMBER;
    //单重
    private String SINGLEWEIGHT;
    //备注
    private String MOMNOTES;
    //编号编制明细id
    private String BHBZMXID;
    //部件号
    private String MOMPARTSDRAWINGNUMBER;
    //工号
    private String MOMJOBNUMBER;
}
