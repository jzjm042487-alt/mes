package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wtqdfklist104_frm.voactions;

import com.inspur.edp.bff.spi.AbstractFSAction;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.Arrays;

/**
 * 判断当前用户是否有权限操作删除按钮 （班组长或者此数据为自己创建的）
 */
public class HavePermissionVOAction extends AbstractFSAction<Boolean> {

    private String[] ids;

    public HavePermissionVOAction(String[] ids) {

        this.ids = ids;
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

    public static final String IS_HAVEQX_SQL = "select\n" +
            "    count(1) \n" +
            "from DGMOMPTDGMOMGLSYMWTQDFK104\n" +
            "where MOMDATASTATE = 0\n" +
            "  and ID in (%s)\n" +
            "  and MOMCREATEEDIT_CREATEDBY = '%s'";

    @Override
    public void execute() {
        if (ids == null || ids.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "500", "请选择需要删除的数据！", null, ExceptionLevel.Warning, true);
        }
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        Object o = getBqlExecuter().executeScalar(String.format(IS_TEAM_LEADER_SQL, userId));
        //是班主长
        if (o != null && "1".equals(o.toString())) {
            setResult(Boolean.TRUE);
        } else {
            String s = StringConvertUtil.listConvertInString(Arrays.asList(ids));
            Object res = getBqlExecuter().executeScalar(String.format(IS_HAVEQX_SQL, s, userName));
            int count = Integer.parseInt(res.toString());
            if (res != null && count == ids.length) {
                setResult(Boolean.TRUE);
            } else {
                setResult(Boolean.FALSE);
            }
        }
    }
}
