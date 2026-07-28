package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
public class Weld104DispatchQcDetailVo {
    /**
     * 探伤节点
     */
    private String flawNode;
    /**
     * 探伤方式
     */
    private String flawType;

    /**
     * 抽检比例
     */
    private Integer samplingProportion;
    /**
     * 节点下的派工单
     */
    @TypeConversion(ignore = true)
    private List<Weld104DispatchQcDetailSubVo> subDispatchOrders;
}
