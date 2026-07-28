package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljrkwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.checkerframework.checker.units.qual.C;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 过滤零件清单数据
 */
public class FilterPartsVOAction extends AbstractHelpAction {

    public FilterPartsVOAction() {

    }
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }
    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        List refEntityIDs = new ArrayList<>();
        //零件清单be的id
        refEntityIDs.add("e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
        //部件图号
        String drawing = (String) this.getContext().getVariableData().getValue("drawing");
        String bql = " SELECT SSBJGUID FROM DgFgmComponent.DgFgmComponent WHERE DRAWING = '"+drawing+"'";
        //SSBJGUID
        Object SSBJGUID = getBqlExecuter().executeScalar(bql, refEntityIDs);
        if (SSBJGUID != null) {
            EntityFilter filter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "SsbjGuid", ExpressCompareType.Equal, SSBJGUID.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(condition);
            lookupQueryParam.setFilter(filter);
        }
    }
}
