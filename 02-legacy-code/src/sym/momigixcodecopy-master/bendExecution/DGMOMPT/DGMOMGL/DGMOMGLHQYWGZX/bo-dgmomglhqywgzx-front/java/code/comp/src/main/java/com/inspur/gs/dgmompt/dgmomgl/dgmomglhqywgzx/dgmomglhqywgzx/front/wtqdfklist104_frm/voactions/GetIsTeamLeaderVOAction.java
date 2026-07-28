package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wtqdfklist104_frm.voactions;

import com.inspur.edp.bff.spi.AbstractFSAction;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

/**
 * 判断当前用户是否班组长
 */
public class GetIsTeamLeaderVOAction extends AbstractFSAction<Boolean> {

    public GetIsTeamLeaderVOAction() {

    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        this.bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return this.bqlExecuter;
    }

    public static final String IS_TEAM_LEADER_SQL = "select MOMISTEAMLEADER\n" +
            "from DGMOMPTABOUTUSERS\n" +
            "where MOMDATASTATE = 0\n" +
            "  and MOMEMPLOYEEID = '%s'";

    @Override
    public void execute() {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        Object o = getBqlExecuter().executeScalar(String.format(IS_TEAM_LEADER_SQL, userId));
        //是班主长
        if (o != null && "1".equals(o.toString())) {
            setResult(Boolean.TRUE);
        } else {
            setResult(Boolean.FALSE);
        }
    }
}
