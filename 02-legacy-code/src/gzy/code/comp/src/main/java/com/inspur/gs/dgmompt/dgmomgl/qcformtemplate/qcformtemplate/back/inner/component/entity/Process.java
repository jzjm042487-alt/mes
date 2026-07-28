package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Child;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.ArrayList;

/**
 * @author guozy
 * @title: Process
 * @projectName code
 * @Description TODO
 * @date 2023年10月10日 19:35
 */
@Data
public class Process {
    private String MomProcessCode;
    private String MomProcessName;
    private String MomProcessContent;
    @TypeConversion(child = @Child(isChild = true,childName = "DgYjyProcessTime"))
    private ArrayList<ProcessTime> processTimes;
}
