package com.yuejun.orginfo.bean;

import lombok.Data;

import java.util.List;

@Data
public class TOrgVo {
    private Long total;
    private List<TOrg> rows;
}
