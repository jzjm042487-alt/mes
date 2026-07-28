package com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.entry;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: ComponentOrderTree
 * @projectName code
 * @Description TODO
 * @date 2023年09月19日 19:17
 */
@Data
public class ComponentOrderTree {
    private String id;
    private String label;
    private String jobNumber;
    private String partsDrawingNumber;
    private String componentGid;
    private String componentType;
    private String bigScreenForm;
    private String holeAssembly;
    //1:部件 2:零件 3:部件弯管,4::孔组件弯管
    private Integer queryType;
    private List<ComponentOrderTree> children;
}
