package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description 部件工序负荷
 * @date 2023年11月13日 19:27
 */
@Data
public class PartsProcessLoadConfig {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * '班次-0: 一班,1: 两班,2: 三班,'
     */
    private String Classes;
    /**
     * 班组数量
     */
    @TypeConversion(target = BigDecimal.class,source = Integer.class)
    private BigDecimal ClassesNumber;
    /**
     * 每班时间
     */
    private BigDecimal ClassesTime;
    /**
     * 设备台数
     */
    @TypeConversion(target = BigDecimal.class,source = Integer.class)
    private BigDecimal NumberOfDevices;
    /**
     * 工序名称-0: 机焊,1: 手氩,2: 机弯单R,3: 机弯双R,4: 手弯,5: 装配
     */
    private String ProcessName;
    /**
     * '工序类型-0: 人工工序,1: 设备工序,'
     */
    private String ProcessType;

    public BigDecimal getLoadTime() {
        String processType = getProcessType();
        boolean artificialProcess = "0".equals(processType);
        //工序可用时间维护 --》人工工序：班次数量*单班时间*班组数量，设备工序：设备台数*班次数量*每班时间）
        return getClassesTime()
                .multiply("0".equals(getClasses()) ? BigDecimal.ONE : "1".equals(getClasses()) ? new BigDecimal("2") : "3".equals(getClasses()) ? new BigDecimal("3") : BigDecimal.ONE)
                .multiply(artificialProcess ? getClassesNumber() : getNumberOfDevices())
                .setScale(1, RoundingMode.DOWN);
    }

    public String getLocalProcessName() {
        //-0: 机焊,1: 手氩,2: 机弯单R,3: 机弯双R,4: 手弯,5: 装配
        String localProcessName =  "0".equals(getProcessName()) ? "机焊" : "1".equals(getProcessName()) ? "手氩" : "2".equals(getProcessName()) ? "机弯单R" : "3".equals(getProcessName()) ? "机弯双R" : "4".equals(getProcessName()) ? "手弯" : "5".equals(getProcessName()) ? "装配" : "";
        if (StringUtils.isBlank(localProcessName)) {
            throw new RuntimeException("可用时间维护配置的工序值有误.ProcessName{"+ getProcessName() +"}");
        }
        return localProcessName;
    }
}
