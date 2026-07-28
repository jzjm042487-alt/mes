package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.vo;

import lombok.Data;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
@Data
public class Query {
    private String jobNumber;//工号
    private String partsDrawingNumber;//部件图号
    private String processName;//工序
    private String momProcessName;//工步
    private String[] times;
}
