package com.yuejun.plm.lj.vo;

import com.yuejun.plm.lj.entity.Base;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXHFTEMP;

import java.util.List;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
public class ProcessWeldSeamVo extends Base {
    private List<DGMOMPTDGMOMGLLJPLMGXHFTEMP> data;

    public List<DGMOMPTDGMOMGLLJPLMGXHFTEMP> getData() {
        return data;
    }

    public void setData(List<DGMOMPTDGMOMGLLJPLMGXHFTEMP> data) {
        this.data = data;
    }
}
