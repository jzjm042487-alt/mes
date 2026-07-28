package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.esb;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: Result
 * @projectName code
 * @Description TODO
 * @date 2024年01月30日 17:19
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class EsbResult {
    @JsonProperty(value = "TYPE")
    @LcpIgnore
    @TypeConversion(ignore = true)
    private String type;
}
