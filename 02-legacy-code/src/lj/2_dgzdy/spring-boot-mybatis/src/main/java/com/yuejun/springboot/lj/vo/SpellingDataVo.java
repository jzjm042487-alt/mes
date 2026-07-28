package com.yuejun.springboot.lj.vo;

import com.yuejun.springboot.lj.entity.LKMainData;
import com.yuejun.springboot.lj.entity.SpellingDetail;

import java.util.List;

/**
 * @author LJ
 * @date 2024/7/24$
 * @see
 */
public class SpellingDataVo {
    private List<SpellingDetail> data;

    public List<SpellingDetail> getData() {
        return data;
    }

    public void setData(List<SpellingDetail> data) {
        this.data = data;
    }
}
