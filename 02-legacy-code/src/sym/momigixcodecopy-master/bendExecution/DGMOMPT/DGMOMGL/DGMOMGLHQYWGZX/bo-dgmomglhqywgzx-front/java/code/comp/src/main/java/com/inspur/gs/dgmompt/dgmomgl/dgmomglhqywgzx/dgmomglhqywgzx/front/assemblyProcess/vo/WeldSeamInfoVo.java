package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class WeldSeamInfoVo {

    @JsonProperty("hfid")
    private String hfid;

    @JsonProperty("wjmc")
    private String wjmc;

    @JsonProperty("gxbm")
    private String gxbm;

    @JsonProperty("ssbjdh")
    private String ssbjdh;

    @JsonProperty("drawing")
    private String drawing;

    @JsonProperty("gxmc")
    private String gxmc;

    @JsonProperty("wpsNumber")
    private String wpsNumber;

    @JsonProperty("hflx")
    private String hflx;

    @JsonProperty("hfbm")
    private String hfbm;

    @JsonProperty("hjff")
    private String hjff;

    @JsonProperty("weldName")
    private String weldName;

    @JsonProperty("weldSpecifications")
    private String weldSpecifications;
}