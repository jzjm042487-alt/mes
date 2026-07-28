package com.yuejun.springboot.lj.manualElbow.vo;

import com.yuejun.springboot.lj.manualElbow.entity.ManualElbowSpelling;

import java.util.List;

/**
 * @author LJ
 * @date 2024/6/3$
 * @see
 */
public class SaveSpellingVo {
    /**
     * 手弯拼法信息
     */
    private List<ManualElbowSpelling> spellings;

    public List<ManualElbowSpelling> getSpellings() {
        return spellings;
    }

    public void setSpellings(List<ManualElbowSpelling> spellings) {
        this.spellings = spellings;
    }
}
