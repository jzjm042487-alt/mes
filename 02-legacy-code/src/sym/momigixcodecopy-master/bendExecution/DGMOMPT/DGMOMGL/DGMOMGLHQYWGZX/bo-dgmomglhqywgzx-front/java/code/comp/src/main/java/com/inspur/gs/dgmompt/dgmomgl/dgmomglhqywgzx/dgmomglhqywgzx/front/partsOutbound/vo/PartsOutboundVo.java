package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.TypeConversion;
import lombok.Data;

import java.util.Date;

/**
 * @Author sym
 * @Date 2024:01:03 16:21:44
 **/
@Data
public class PartsOutboundVo {
    //ID
    private String ID;
    //出库单据编号
    private String MOMOUTCODE;
    //单据时间
    @TypeConversion(source = Date.class ,target = String.class,conversionRule = @ConversionRule(type = "date",regular = "yyyy-MM-dd HH:mm:ss"))
    private String MOMDOCUMENTTIME;
    //工号
    private String MOMJOBNUMBER;
    //部件图号
    private String MOMPARTSDRAWINGNUMBER;
    //单据状态
    private String MOMDOCUMENTSTATE;
    //申请人
    private String NAME_CHS;
    //班组
    private String MOMTEAMNAME;
}
