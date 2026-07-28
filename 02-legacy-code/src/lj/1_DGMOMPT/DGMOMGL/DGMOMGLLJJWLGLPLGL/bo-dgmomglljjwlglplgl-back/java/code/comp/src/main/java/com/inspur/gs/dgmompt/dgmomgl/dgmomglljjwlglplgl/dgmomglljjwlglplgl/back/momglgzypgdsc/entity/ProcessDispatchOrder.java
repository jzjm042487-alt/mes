package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.momglgzypgdsc.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: BlDispatchOrder
 * @projectName code
 * @Description TODO
 * @date 2023年12月21日 19:00
 */
@Data
public class ProcessDispatchOrder {
    //质检点类型 H、W
    private String qcPointType;
    private String processSerialNumber;
    private String xfjk;
    private String processName;
    private String processContent;
    private String processNo;
}
