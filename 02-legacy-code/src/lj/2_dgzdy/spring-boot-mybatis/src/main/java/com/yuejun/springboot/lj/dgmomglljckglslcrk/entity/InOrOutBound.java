package com.yuejun.springboot.lj.dgmomglljckglslcrk.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/8/16$
 * @see
 */
@Data
public class InOrOutBound {
    private String id;
    private String momnumber;//单据编号
    private String momdocumenttype;//单据类型
    private String mommaterialname;//物料名称
    private String mommaterialcode;//物料编号
    private String momweldingmaterialgrade;//焊材牌号
    private String mominspectioncode;//检验编码
    private String momwarehouse;//出入库仓库
    private String momhandledby;//经手人
    private String momapplicant;//申请人
    private String momassignmentgroup;//所属班组
    private String momjobnumber;//工号
    private String momprocessname;//工序名称
    private String momcomponentdrawing;//部件图号
    private String momcomponentdrawname;//部件名称
    private String momdocumentstatus;//单据状态
    private String momdocumenttime;//单据时间
    private String momnotes;//备注
    private String momspecifications;//规格
    private String momperiodvalidity;//有效期
    private String momunit;//单位
    private BigDecimal momquantity;//出入库数量
    private String momgoodsallocation;//出入库货位
    private String momissuedby;//发放人
    private BigDecimal momborrowedandreturned;//借出已还回
    private BigDecimal momborrowedbutnotreturned;//借出未还回
    private List<InOrOutBoundDetail> details;
    private BigDecimal momlendtime;//借出时间
    private String momwarehousename;//出入库仓库名称
    private String momgoodsallocationname;//库区名称
    private String momreservoirareaname;//库区名称
    private String momborrowandlendunits;//借出入单位id
    private String momborrowandlendunitsname;//借出入单位名称
    private String mominoroutboundtime;//出入库时间
    private String momtranshipmenthw;//装运货位
    private String momtranshipmentkq;//转运库区
    private String momtranshipmenthwname;//装运货位名称
    private String momtranshipmentkqname;//转运库区名称
    private String momreportlossestype;//报损类型
    private String momreviewer;//审核人
    private BigDecimal canreturnstock;//实际发放量
    private String momscrapno;//报废编号
    private String momprocessnumber;//流程号
    private String momcompdrawno;//零件图号
    private String momweldedparts;//焊接部位
    private String momsteelsealnumber;//焊材钢印号
    private String momapplicantid;//申请人id
    private String taskId;//派工单id
    private String momClaimType;//出库类型
    private String momTransferCardNumber;//流转卡号
    private String momWps;//WPS
    private String momProcessNo;//工序序号
    private String momProcessContent;//工序内容
    private String momWeldNumber;//焊缝编号

    private String momWeldCount;//焊缝条数
    private String momWeldPass;//焊道
    private String momActualPreheatTemp;//实际预热温度
    private String momActualWeldingCurrent;//实际实施电流
    private String momActualWeldingVoltage;//实际实施电压
    private String momActualWeldingSpeed;//实际焊接速度
    private String momActualInterpassTemp;//实际层间温度
    private String momWeldSurfaceQuality;//焊缝表面质量

    private String momWelderId;//施焊人ids("逗号隔开")
    private String momWelderName;//施焊人名称("逗号隔开")
}
