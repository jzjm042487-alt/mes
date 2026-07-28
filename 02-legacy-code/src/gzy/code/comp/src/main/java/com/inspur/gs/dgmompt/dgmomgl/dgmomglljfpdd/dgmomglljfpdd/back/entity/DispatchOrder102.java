package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: DispatchOrder102
 * @projectName code
 * @Description TODO
 * @date 2024年01月02日 10:24
 */
@Data
public class DispatchOrder102 {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String batchComponentOrderId;
    @TypeConversion(association = @Association(propertyName = "materialId"))
    private String materialId;
    private String processName;
    private String jobNumber;
    private String partsDrawingNumber;
    private String componentDrawingNumber;
    private String MomWorkshopld;
}
