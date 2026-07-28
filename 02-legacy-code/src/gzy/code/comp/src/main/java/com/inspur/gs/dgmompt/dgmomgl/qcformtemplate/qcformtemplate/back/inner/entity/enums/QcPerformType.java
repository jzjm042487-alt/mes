package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.enums;

import java.util.HashMap;
import java.util.Map;

/**
 * 质检执行任务类型1:检查,2:探伤,3:生产,4:缺陷,5:评片)
 *
 * @author guozy
 * @date 2022年10月21日 9:50
 */
public enum QcPerformType {
    JC("1", "检查"),
    TS("2", "探伤"),
    SC("3", "生产"),
    QX("4", "缺陷"),
    PP("5", "评片"),
    XJ("6", "巡检");
    public String type;
    public String desc;
    private static Map<String, String> statusDesc = new HashMap<>();

    static {
        QcPerformType[] values = QcPerformType.values();
        for (QcPerformType qcTaskType : values) {
            statusDesc.put(qcTaskType.type, qcTaskType.desc);
        }
    }

    QcPerformType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static String validGetStatus(String status) throws Exception {
        if (!statusDesc.containsKey(status)) {
            throw new RuntimeException("QcPerformType类型验证不通过.");
        }
        return status;
    }

    public static String validGetDesc(String status) throws Exception {
        if (!statusDesc.containsKey(status)) {
            throw new RuntimeException("QcPerformType类型验证不通过.");
        }
        return statusDesc.get(status);
    }
}
