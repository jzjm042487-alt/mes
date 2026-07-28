package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan103;

/**
 * 接口
 * 接口报工参数
 * 焊接参数
 */
public class WeldingProcess {

    /**
     * 采集时间
     */
    private String gather_time;
    /**
     *  参数名称
     */
    private String parameter;
    /**
     * 采集值
     */
    private String parameter_values;

    public String getGather_time() {
        return gather_time;
    }

    public void setGather_time(String gather_time) {
        this.gather_time = gather_time;
    }

    public String getParameter() {
        return parameter;
    }

    public void setParameter(String parameter) {
        this.parameter = parameter;
    }

    public String getParameter_values() {
        return parameter_values;
    }

    public void setParameter_values(String parameter_values) {
        this.parameter_values = parameter_values;
    }
}
