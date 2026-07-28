package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.esb;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.TypeConversion;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: QtData
 * @projectName code
 * @Description TODO
 * @date 2024年01月30日 16:37
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class QtData extends EsbResult {
    private String id;
    @JsonProperty(value = "nodname")
    private String momInfoType;
    @JsonProperty(value = "nodecompletiontime")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date momFinishDate;
    private String partOrderPlanId;
}
