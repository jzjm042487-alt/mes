package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlawData {
    /**
     * 属性名
     */
    private String property;
    /**
     * 值
     */
    private String value;
}
