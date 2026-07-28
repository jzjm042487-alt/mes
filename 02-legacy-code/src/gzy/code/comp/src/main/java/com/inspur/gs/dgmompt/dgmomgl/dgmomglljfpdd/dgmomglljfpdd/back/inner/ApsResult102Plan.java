package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import lombok.Data;

import java.util.List;

/**
 * 102-aps排料结果
 */
@Data
public class ApsResult102Plan {
    private List<ApsResult102> shiftPlan;
    private List<ApsResult102NeedPlan> needPlan;
}
