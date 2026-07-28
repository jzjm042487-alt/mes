package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.vo;




import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.AutomaticWeldSpellingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.SmallScreenType;

import java.util.List;

/**
 * @author LJ
 * @date 2024/3/21$
 * @see
 */
public class SmallScreenTypeVo {
    private AutomaticWeldSpellingDetail detail;
    private List<SmallScreenType> smallScreenTypes;
    private List<String> userIds;

    public AutomaticWeldSpellingDetail getDetail() {
        return detail;
    }

    public void setDetail(AutomaticWeldSpellingDetail detail) {
        this.detail = detail;
    }

    public List<String> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<String> userIds) {
        this.userIds = userIds;
    }

    public List<SmallScreenType> getSmallScreenTypes() {
        return smallScreenTypes;
    }

    public void setSmallScreenTypes(List<SmallScreenType> smallScreenTypes) {
        this.smallScreenTypes = smallScreenTypes;
    }
}
