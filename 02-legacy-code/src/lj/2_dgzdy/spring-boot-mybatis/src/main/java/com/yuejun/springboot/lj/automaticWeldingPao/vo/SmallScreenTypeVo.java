package com.yuejun.springboot.lj.automaticWeldingPao.vo;

import com.yuejun.springboot.lj.automaticWeldingPao.entity.AutomaticWeldPaoDetail;
import com.yuejun.springboot.lj.automaticWeldingPao.entity.SmallScreenType;
import com.yuejun.springboot.lj.automaticWeldingPao.entity.WorkInProgress;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2024/3/21$
 * @see
 */

public class SmallScreenTypeVo {
    private AutomaticWeldPaoDetail detail;
    private List<SmallScreenType> smallScreenTypes;
    private List<String> userIds;
    private List<WorkInProgress> workInProgresses;

    public AutomaticWeldPaoDetail getDetail() {
        return detail;
    }

    public void setDetail(AutomaticWeldPaoDetail detail) {
        this.detail = detail;
    }

    public List<SmallScreenType> getSmallScreenTypes() {
        return smallScreenTypes;
    }

    public void setSmallScreenTypes(List<SmallScreenType> smallScreenTypes) {
        this.smallScreenTypes = smallScreenTypes;
    }

    public List<String> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<String> userIds) {
        this.userIds = userIds;
    }

    public List<WorkInProgress> getWorkInProgresses() {
        return workInProgresses;
    }

    public void setWorkInProgresses(List<WorkInProgress> workInProgresses) {
        this.workInProgresses = workInProgresses;
    }
}
