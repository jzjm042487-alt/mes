package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: AssemblyComponent
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyComponent {
    /**
     * ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 零件图号
     */
    private String componentDrawingNo;
    /**
     * 是否弯管
     */
    private String hasBend = "0";
    /**
     * 是否匹配
     */
    private String hasMatch = "0";
    /**
     * 需求量(消耗量)
     */
    @TypeConversion(source = String.class,target = Integer.class)
    private Integer consumptionQty;
    /**
     * 线边库条码
     */
    private String xbkQrCode;
    /**
     * 线边库IDs
     */
    private String xbkIds;
    /**
     * 物料ID
     */
    private String componentGid;
    /**
     * 装配计划工序ID
     */
    private String assemblyProcessId;

}
