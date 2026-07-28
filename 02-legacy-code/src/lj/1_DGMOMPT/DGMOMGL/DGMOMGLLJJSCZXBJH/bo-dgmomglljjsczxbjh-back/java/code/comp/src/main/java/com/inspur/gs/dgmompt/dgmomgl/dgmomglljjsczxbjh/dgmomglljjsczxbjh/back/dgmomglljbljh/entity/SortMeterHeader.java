package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbljh.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/4/24$
 * @see
 */
@Data
public class SortMeterHeader {
    private String ID;
    private String MOMPIPESECTION;//管段
    private BigDecimal MOMNUMBER;//数量
    private String MOMSPECIFICATIONS;//材质规格
    private String MOMJOBNUMBER;//工号
    private String MOMPARTNO;//部件图号
    private String MOMCOMPNO;//零件图号
    private String MATERIALLENGTH;//原料长度
    private String MOMBY3;//顺序号
    private String status;//下发集控状态
    private BigDecimal compqty;//完成量
    private String userdata;//用户信息
    private String jkstatus;//集控状态
    private String momPurpose;//用途
    private String sort;
    private  String momLeftChamfer;
    private String momRightChamfer;
}
