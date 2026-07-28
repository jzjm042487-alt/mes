package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import lombok.Data;

import java.util.List;

/**
 * 待升版订单列表(分页)
 *
 * @author guozy
 * @date 2025年04月02日 15:59
 */
@Data
public class UpGradedOrderVo {
    /**
     * 分页参数
     */
    private Pagination pagination;
    /**
     * 待升版订单列表
     */
    private List<UpGradedOrder> upGradedOrderList;
}
