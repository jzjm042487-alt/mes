package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: Inventory
 * @projectName code
 * @Description 库存开炉
 * @date 2024年04月09日 20:08
 */
@Data
public class BakingDetail {
    /**
     * 移库任务明细ID
     */
    private String ykrwmxId;

    /**
     * 烘焙库存信息
     */
    private List<Baking> bakings;

}
