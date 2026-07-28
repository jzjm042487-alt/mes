package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: SmallWeldGroupData
 * @projectName code
 * @Description 小屏分组后数据
 * @date 2023年09月06日 12:11
 */
@Data
public class SmallWeldGroupData {
    private List<String> cboIds;
    private List<String> lens;
    private List<Integer> qtys;
    private List<Integer> flatSteelLengths;
    private List<Boolean> leftFlatSteels;
    private List<Boolean> rightFlatSteels;
    public SmallWeldGroupData() {
    }

    public SmallWeldGroupData(List<String> cboIds, List<Integer> flatSteelLengths,List<Boolean> leftFlatSteels,List<Boolean> rightFlatSteels,List<Integer> qtys,List<String> lens) {
        this.cboIds = cboIds;
        this.flatSteelLengths = flatSteelLengths;
        this.leftFlatSteels = leftFlatSteels;
        this.rightFlatSteels = rightFlatSteels;
        this.lens = lens;
        this.qtys = qtys;
    }
}
