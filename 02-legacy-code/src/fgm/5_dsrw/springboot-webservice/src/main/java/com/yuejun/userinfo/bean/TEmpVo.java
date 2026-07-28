package com.yuejun.userinfo.bean;

import com.yuejun.orginfo.bean.TOrg;
import lombok.Data;

import java.util.List;

@Data
public class TEmpVo {
    private Long total;
    private List<TEmp> rows;
}
