package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bgsplist_frm.voactions;

import com.inspur.edp.bff.spi.AbstractFSAction;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

public class getReportUrlVOAction extends AbstractFSAction<String> {

    private String formName;

    public getReportUrlVOAction(String formName) {

        this.formName = formName;
    }

    private IBqlExecuter bqlExecuter;

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
            bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        if (formName == null || "".equals(formName)) {
            throw new CAFRuntimeException("serviceUnitCode", "500", "表单名称不能为空！", null, ExceptionLevel.Warning, true);
        }
        String sql = "select REPORTURL\n" +
                "from DGMOMPTQCFORMTEMPLATE\n" +
                "where NAME = '" + formName + "'";
        Object o = getBqlExecuter().executeScalar(sql);
        if (o == null) {
            throw new CAFRuntimeException("serviceUnitCode", "500", String.format("根据表单名称【%s】未查询到报告地址！", formName), null, ExceptionLevel.Warning, true);
        }
        setResult(o.toString());
    }
}
