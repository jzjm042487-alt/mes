package com.yuejun.springboot.lj.vo;

import com.yuejun.springboot.lj.entity.HoleAssemblyDetail;

import java.util.List;

/**
 * @author LJ
 * @date 2023/10/20$
 * @see
 */
public class SaveHoleAssemblyVo {
    private List<HoleAssemblyDetail> holeAssemblyDetails;

    public List<HoleAssemblyDetail> getHoleAssemblyDetails() {
        return holeAssemblyDetails;
    }

    public void setHoleAssemblyDetails(List<HoleAssemblyDetail> holeAssemblyDetails) {
        this.holeAssemblyDetails = holeAssemblyDetails;
    }
}
