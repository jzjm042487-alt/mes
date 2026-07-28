package com.yuejun.plm.lj.vo;

import com.yuejun.plm.lj.entity.Base;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXWLTEMP;

import java.util.List;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
public class MaterialConsumptionVo extends Base {
    private List<DGMOMPTDGMOMGLLJPLMGXWLTEMP> data;

    public List<DGMOMPTDGMOMGLLJPLMGXWLTEMP> getData() {
        return data;
    }

    public void setData(List<DGMOMPTDGMOMGLLJPLMGXWLTEMP> data) {
        this.data = data;
    }
}
