package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/1/6$
 * @see
 */
@Data
public class ExtensionKitting {
     private String  id;//生产计划id
     private String  pId;//拼法id
     private String  momJobNumber;//工号
     private String  momPartsDrawingNumber;//部件图号
     private String  momComponentDrawingNo;//零件图号
     private BigDecimal  momBlankingLength;//长度
     private BigDecimal momRootNumber;//计划数量
     private BigDecimal  momMachineWeldingOutput;//已下发数
     private String  momMaterial;//材质
     private String  momSpecification;//规格
     private String  pipeSection;//接长管段
     private String  momExtensionForm;//接长形式
     private BigDecimal momQty;//需求数量
     private BigDecimal momInventoryQty;//库存数
     private BigDecimal momWeldingQty;//可焊接数
     private String momLeftChamfer;//左倒角
     private String momRightChamfer;//右倒角
     private BigDecimal momLength;//长度

}
