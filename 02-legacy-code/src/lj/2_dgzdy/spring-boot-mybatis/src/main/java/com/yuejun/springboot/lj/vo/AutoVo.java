package com.yuejun.springboot.lj.vo;

import com.yuejun.springboot.lj.entity.AutomaticWelding;

import java.util.List;

/**
 * @author LJ
 * @date 2023/9/20$
 * @see
 */

public class AutoVo {
    private List<AutomaticWelding> automaticWeldings;

    public List<AutomaticWelding> getAutomaticWeldings() {
        return automaticWeldings;
    }

    public void setAutomaticWeldings(List<AutomaticWelding> automaticWeldings) {
        this.automaticWeldings = automaticWeldings;
    }
}
