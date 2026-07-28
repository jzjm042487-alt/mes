package com.yuejun.plm.lj.vo;

import com.yuejun.plm.lj.entity.Base;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGBXXTEMP;

import java.util.List;

/**
 * @author LJ
 * @date 2024/8/7$
 * @see
 */

public class WorkingStepsVo extends Base {
    private List<DGMOMPTDGMOMGLLJPLMGBXXTEMP> data;

    public List<DGMOMPTDGMOMGLLJPLMGBXXTEMP> getData() {
        return data;
    }

    public void setData(List<DGMOMPTDGMOMGLLJPLMGBXXTEMP> data) {
        this.data = data;
    }
}
