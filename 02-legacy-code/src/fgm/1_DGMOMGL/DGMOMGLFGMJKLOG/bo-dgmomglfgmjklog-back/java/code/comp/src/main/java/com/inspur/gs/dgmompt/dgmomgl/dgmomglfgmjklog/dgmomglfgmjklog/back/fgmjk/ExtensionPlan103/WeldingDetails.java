package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan103;

import java.util.List;

/**
 * 接口
 * 接口报工参数
 */
public class WeldingDetails {

    /**
     * 焊口顺序号
     */
    private Integer welding_order;

    /**
     * 焊接参数
     */
    private List<WeldingProcess> welding_process;

    public Integer getWelding_order() {
        return welding_order;
    }

    public void setWelding_order(Integer welding_order) {
        this.welding_order = welding_order;
    }

    public List<WeldingProcess> getWelding_process() {
        return welding_process;
    }

    public void setWelding_process(List<WeldingProcess> welding_process) {
        this.welding_process = welding_process;
    }
}











































