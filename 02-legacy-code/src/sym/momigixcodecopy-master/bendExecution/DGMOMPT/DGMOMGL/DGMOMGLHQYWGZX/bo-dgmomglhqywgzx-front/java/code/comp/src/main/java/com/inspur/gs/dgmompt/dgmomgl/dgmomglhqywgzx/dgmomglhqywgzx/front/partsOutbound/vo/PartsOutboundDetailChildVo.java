package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author sym
 * @Date 2024:01:04 10:18:44
 **/
@Data
public class PartsOutboundDetailChildVo {
    //零件出入库明细id
    private String ID;
    //零件图号
    private String DRAWING;
    //零件名称
    private String COMPNAME;
    //材质
    private String MRL;
    //规格
    private String PLMGUIGE;
    //工艺路线
    private String ROUTELINE;
    //零件清单id
    private String MOMPARTLIST;
    //出库数量
    private BigDecimal MOMNUMBER;
    //可出库数量
    private BigDecimal RETURNABLEINVENTORYQUANTITY;
}
