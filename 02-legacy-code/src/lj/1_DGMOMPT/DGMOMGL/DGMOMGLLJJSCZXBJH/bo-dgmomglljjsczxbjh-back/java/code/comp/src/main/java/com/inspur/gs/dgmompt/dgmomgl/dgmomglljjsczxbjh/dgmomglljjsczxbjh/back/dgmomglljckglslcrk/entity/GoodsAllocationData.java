package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/8/22$
 * @see
 */
@Data
public class GoodsAllocationData {
    private String id;//货位id
    private String name;//货位
    private List<ReservoirAreaData> reservoirAreaData;
    private BigDecimal momphysicallnventory;//实物库存
    private String momperiodvalidity;//有效期
    private BigDecimal mombakingcount;//烘焙次数
    private String mominspectioncode;//检验编码
    private String momjobnumber;//工号
    private String mompartno; //部件图号
    private String momisspecialuse;//是否专用
}
