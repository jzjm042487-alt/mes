package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.Child;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.TypeConversion;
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
    private String MomControlPoint;
    @TypeConversion(child = @Child(isChild = true,childName = "DgYjyProcessTime"))
    private ArrayList<ProcessTime> processTimes;
}
