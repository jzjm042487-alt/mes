package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/8/18$
 * @see
 */
@Data
public class MaterialMessage {
    private String id;
    private String did;//代用主表id
    private String mommaterialname;//物料名称
    private String mommaterialcode;//物料编号
    private String momweldingmaterialgrade;//牌号
    private String momspecifications;//规格
    private String momunit;//单位
    private String momperiodvalidity;//有效期
    private String mominspectioncode;//检验编码
    private BigDecimal momquantity;//出入库数量
    private String momoverduetime;//超期时间
    private String momisspecialuse;//是否专用
    private String momjobnumber;//工号
    private BigDecimal momavailablestock;//可用库存
    private String momreservoirareaid;//库区id
    private String momgoodsallocationid;//货位id
    private String momgoodsallocation;//货位名称
    private String momreservoirareaname;//库区名称
    private String momtranshipmenthw;//装运货位
    private String momtranshipmentkq;//转运库区
    private String momtranshipmenthwname;//装运货位名称
    private String momtranshipmentkqname;//转运库区名称
    private BigDecimal mombakingcount;//烘焙次数
    private List<Alternative> alternativeList;
    private String momdistributionqtymax;//最大发放量
    private String mompartno; //部件图号
    private BigDecimal momphysicallnventory;//实物库存
    private String vendor;//生产商
    private String batno;//批号
    private String qcno;//检验标号
    private String saporderno;//sap单号
    private String suppliername;//供应商
    private String weldvalidity;//焊材有效期
    private String substituteStatus;//组合代用状态(0:否 1:是)


}
