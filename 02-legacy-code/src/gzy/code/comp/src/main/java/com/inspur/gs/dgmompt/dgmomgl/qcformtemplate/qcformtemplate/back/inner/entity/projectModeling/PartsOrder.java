package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
public class PartsOrder {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String momJobNumber;
    private String momPartsDrawingNumber;
    private String momPartsDrawingName;
    private String momProjectName;
    private String MomWorkshopld;
}
