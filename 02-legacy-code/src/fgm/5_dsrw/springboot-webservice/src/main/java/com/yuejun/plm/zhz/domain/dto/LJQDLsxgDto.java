package com.yuejun.plm.zhz.domain.dto;

import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMljqdLsxg;
import lombok.Data;

import java.util.List;

@Data
public class LJQDLsxgDto {
    private static final long serialVersionUID = 1L;

    private String ssbjguid;

    private String ssbjbb;

    private String bjth;

    private List<DgMomFgmPLMljqdLsxg> data;
}
