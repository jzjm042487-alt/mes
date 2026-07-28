package com.yuejun.plm.gzy.domain;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class Common {
    //所属部件guid
    @NotEmpty
    private String ssbjguid;
    //所属部件版本
    @NotEmpty
    private String ssbjbb;
    //部件图号
    @NotEmpty
    private String bjth;
}
