package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/8/16$
 * @see
 */
@Data
public class InOrOutBoundDetail {
    private String id;
    private String parentid;
    private String mommaterialname;//物料名称
    private String mommaterialcode;//物料编号
    private String momweldingmaterialgrade;//牌号
    private String momspecifications;//规格
    private String mominspectioncode;//检验编码
    private String momunit;//单位
    private BigDecimal momavailablestock;//可用库存
    private BigDecimal momquantity;//出入库数量
    private String momisspecialuse;//是否专用
    private String momgoodsallocation;//出入库货位id
    private String momreservoirarea;//出入库库区id
    private String momperiodvalidity;//有效期
    private String momnotes;//备注
    private String momredrush;//红冲状态
    private String mominoroutboundtime;//出入库时间
    private String mommaterialid;//物料id
    private BigDecimal momborrowedandreturned;//借出已还回
    private BigDecimal hasreturned;
    private BigDecimal momborrowedbutnotreturned;//借出未还回
    private BigDecimal momlendtime;//借出时间
    private String momgoodsallocationname;//货位名称
    private String momreservoirareaname;//库区名称
    private  String momby1;
    private String redrusher;//红冲人
    private String redrushtime;//红冲时间
    private  BigDecimal momby10;//退库数量
    private BigDecimal canreturnstock;//可退库数量
    private BigDecimal qty;//退库数量
    private String momorderno;//单号
    private String momshiptime;//发运时间
    private BigDecimal r;
    private BigDecimal momdeductionsqty;//扣减数量
    private String momwarehousingtype;//入库类型
    private String momweldedparts;//焊接位置
    private String momtranshipmenthw;//装运货位
    private String momtranshipmentkq;//转运库区
    private String momtranshipmenthwname;//装运货位名称
    private String momtranshipmentkqname;//转运库区名称
    private String momcomponentdrawing;//部件图号
    private String momjobnumber;//工号
    private BigDecimal mombakingcount;//烘焙次数
    private String momoutboundid;//出库id
    private BigDecimal canreturnqty;
    private BigDecimal mominitialqty;//原始出库数量
    private String momPrinter;//打印人
    private String momPrintTime;//打印时间
}
