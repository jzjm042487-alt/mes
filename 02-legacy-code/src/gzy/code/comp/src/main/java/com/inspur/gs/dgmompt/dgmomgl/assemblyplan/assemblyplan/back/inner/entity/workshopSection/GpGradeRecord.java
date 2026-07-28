package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: Hk
 * @projectName code
 * @Description TODO
 * @date 2023年12月28日 11:33
 */
@Data
public class GpGradeRecord {
    @TypeConversion(dataPropertyName = "ID")
    private String id;

    private String partsDrawingNumber;

    private String componentDrawingNumber;

    private String tubePanelLvId;

}
