package com.yuejun.plm.zhz.domain.dto;

import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMgyLG;
import lombok.Data;

import java.util.List;

@Data
public class GYLGDto {
    private static final long serialVersionUID = 1L;

    private String ssbjguiid;

    private String ssbjbb;

    private String bjth;

    /**
     * 工艺升版时间
     */
    private String ssgysbsj;


    private List<DgMomFgmPLMgyLG> data;
}
