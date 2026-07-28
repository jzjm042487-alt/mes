package com.yuejun.plm.lj.vo;

import com.yuejun.plm.lj.entity.Base;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXGZTEMP;

import java.util.List;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
public class ProcessToolingVo extends Base {
    private List<DGMOMPTDGMOMGLLJPLMGXGZTEMP> data;

    public List<DGMOMPTDGMOMGLLJPLMGXGZTEMP> getData() {
        return data;
    }

    public void setData(List<DGMOMPTDGMOMGLLJPLMGXGZTEMP> data) {
        this.data = data;
    }
}
