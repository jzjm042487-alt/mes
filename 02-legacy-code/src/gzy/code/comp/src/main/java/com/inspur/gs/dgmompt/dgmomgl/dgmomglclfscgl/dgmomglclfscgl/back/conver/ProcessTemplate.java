package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver;

import lombok.Data;

/**
 * @author guozy
 * @title: ProcessTemplate
 * @projectName code
 * @Description bql结果映射对象
 * @date 2023年06月16日 16:24
 */
@Data
public class ProcessTemplate {
    private String processId;
    private String xfjk;
    private String processParameterName;
    private String serialNumber;
    private String componentTypeName;
}
