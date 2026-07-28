package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2023:12:26 14:35:57
 **/
@Data
public class ConnectionArray {
    //管段分批ID（拼接绑定） Task_id
    private String ID;
    //管段号（1段、2段、3段）PipeSegNum
    private String MOMSERIALNUMBER;
    //长度 length
    private BigDecimal MOMLENGTH;
    //规格
    private String MOMSPECIFICATION;
    //材质
    private String MOMMATERIAL;
    //左倒角
    private String MOMLEFTCHAMFER;
    //右倒角
    private String MOMRIGHTCHAMFER;
    //零件图号 DrawingNum
    private String MOMCOMPONENTDRAWINGNO;
    //基准段
    private String MOMISSTANDARDEND;
    //定向
    private String MOMORIENTATION;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTDRAWINGNO;

}
