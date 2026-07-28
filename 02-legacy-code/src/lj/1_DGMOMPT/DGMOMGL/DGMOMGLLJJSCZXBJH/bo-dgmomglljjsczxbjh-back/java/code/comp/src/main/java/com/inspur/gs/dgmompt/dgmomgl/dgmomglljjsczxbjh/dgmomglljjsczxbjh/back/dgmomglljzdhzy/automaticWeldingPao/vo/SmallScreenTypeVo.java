package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.vo;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.AutomaticWeldPaoDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.SmallScreenType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.WorkInProgress;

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
