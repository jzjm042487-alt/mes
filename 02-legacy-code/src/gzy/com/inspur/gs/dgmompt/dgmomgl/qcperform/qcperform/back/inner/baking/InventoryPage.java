package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: Inventory
 * @projectName code
 * @Description 库存
 * @date 2024年04月09日 20:08
 */
@Data
public class InventoryPage {
    /**
     * 库存列表
     */
    private List<Inventory> inventorys;
    /**
     * 分页参数
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private Pagination pagination;

}
