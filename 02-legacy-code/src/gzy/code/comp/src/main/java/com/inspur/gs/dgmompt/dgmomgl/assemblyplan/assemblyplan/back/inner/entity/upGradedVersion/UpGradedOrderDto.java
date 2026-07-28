package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import lombok.Data;

/**
 * 待升版订单列表(分页)参数
 *
 * @author guozy
 * @date 2025年04月02日 15:59
 */
@Data
public class UpGradedOrderDto {
    /**
     * 分页参数
     */
    private Pagination pagination;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
}
