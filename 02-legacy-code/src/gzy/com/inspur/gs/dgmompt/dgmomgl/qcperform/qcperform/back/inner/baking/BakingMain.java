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
public class BakingMain {
    /**
     * 移库任务ID
     */
    private String ykrwId;

    /**
     * 仓库ID
     */
    private String wareHouseId;
    /**
     * 移库任务明细信息
     */
    private List<BakingDetail> bakingDetails;
}
