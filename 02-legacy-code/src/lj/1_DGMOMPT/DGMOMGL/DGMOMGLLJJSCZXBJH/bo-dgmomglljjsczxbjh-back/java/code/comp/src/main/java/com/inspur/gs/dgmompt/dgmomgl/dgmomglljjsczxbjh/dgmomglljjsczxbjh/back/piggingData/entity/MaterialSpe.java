package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/9/28$
 * @see
 */
@Data
public class MaterialSpe {
    private String momuuid;
    private String momPipeNominalDn;//管子公称内径
    private String momPipeNominalDw;//管子公称外径
    private String momPipeNominalThick;//管子公称壁厚
    private String momBendRadius;//弯管半径
    private String momThreadHeight;//螺纹高度
    private List<PiggingDetail> piggingDetails;
}
