package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Weld104DispatchQcDetailSubVo {
    /**
     * 工序序号
     */
    private String processSerialnumber;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序编码
     */
    private String processNo;
    /**
     * 派工单id
     */
    private String dispatchOrderId;

}
