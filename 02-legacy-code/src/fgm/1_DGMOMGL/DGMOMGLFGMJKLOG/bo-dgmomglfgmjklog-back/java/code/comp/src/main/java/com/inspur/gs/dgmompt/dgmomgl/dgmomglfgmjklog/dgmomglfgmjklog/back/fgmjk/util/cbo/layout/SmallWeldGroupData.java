package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.layout;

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
    private List<Integer> flatSteelLengths;

    public SmallWeldGroupData() {
    }

    public SmallWeldGroupData(List<String> cboIds, List<Integer> flatSteelLengths) {
        this.cboIds = cboIds;
        this.flatSteelLengths = flatSteelLengths;
    }
}
