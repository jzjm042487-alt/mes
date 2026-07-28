package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.query;

import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2026/6/10$
 * @see
 */
@Data
public class MaterialQuery {
    /**
     * 所属部件GUID
     */
    private String ssbjguid;
    /**
     * 工序编码
     */
    private String gxbm;
    /**
     * WPS编号
     */
    private String wpsNumber;

    /**
     * 零件图号
     */
    private String compDrawNo;
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String partDrawNo;

    /**
     * 仓库id
     */
    private String momWarehouseId;

    /**
     * 仓库名称
     */
    private String momWareHouseName;

    /**
     * 派工单id
     */
    private String momDispatchOrderId;
}
