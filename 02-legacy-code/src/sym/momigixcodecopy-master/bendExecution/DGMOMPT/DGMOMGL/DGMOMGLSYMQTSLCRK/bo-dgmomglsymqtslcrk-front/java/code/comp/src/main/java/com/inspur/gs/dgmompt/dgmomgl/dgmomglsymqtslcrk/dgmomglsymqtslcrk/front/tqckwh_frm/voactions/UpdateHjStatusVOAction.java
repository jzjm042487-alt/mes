package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.tqckwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

/**
 * 判断更新烘机状态
 */
public class UpdateHjStatusVOAction extends AbstractFSAction<VoidActionResult> {
    public static final String KCMX_CONSTANT = "90cd86d6-dcc5-4907-b058-4cd940443de7";

    private String id;

    public UpdateHjStatusVOAction(String id) {

        this.id = id;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        IStandardLcp kcmxLcp = iLcpFactory.createLcpByBEId(KCMX_CONSTANT);
        if (id == null || "".equals(id)) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "其他申领出入库id为空，请检查传参：", null,
                    ExceptionLevel.Warning, true);
        }
        IEntityData data = getLcp().retrieve(id).getData();
        for (IEntityData mxData : data.getChilds().get("LJSLCRKMX")) {
            String kcmxId = (String) mxData.getValue("MomBy9");
            if (kcmxId == null || "".equals(kcmxId)) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "其他申领出入库明细的MomBy9字段为空，明细id为：" + mxData.getID(), null,
                        ExceptionLevel.Warning, true);
            }
            String sql = pdHjStateSql(kcmxId);
            Object o = getBqlExecuter().executeScalar(sql);
            IEntityData kcmxData = kcmxLcp.retrieve(kcmxId).getData();
            //更新烘机状态
            if (o == null) {
                String ckId = (String)((AssociationInfo) kcmxData.getValue("MomWarehouseId")).getValue("MomWarehouseId");
                String kqId = (String)((AssociationInfo) kcmxData.getValue("MomReservoirAreaId")).getValue("MomReservoirAreaId");
                String sql1 = updateHJStatusSql(ckId, kqId);
                getBqlExecuter().executeBqlStatement(sql1);
            }
        }

    }

    private String updateHJStatusSql(String ckId, String kqId) {
        String username = CAFContext.current.getCurrentSession().getUserName();
        StringBuilder sb = new StringBuilder();
        sb.append(" update DGMOMPTDGMOMGLSYMHJGL\n" +
                "set MOMDRYINGMACHINESTATUS = '0',MOMCREATEEDIT_LASTCHANGEDON = sysdate,MOMCREATEEDIT_LASTCHANGEDBY = '" + username + "'\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMWAREHOUSEID = '" + ckId + "'\n" +
                "  and MOMRESERVOIRAREAID = '" + kqId + "' ");
        return sb.toString();
    }

    private String pdHjStateSql(String kcmxId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT distinct h.ID\n" +
                "FROM DGMOMPTDGMOMGLLJJCKGLKCMX k\n" +
                "left join DGMOMPTDGMOMGLSYMHJGL h on k.MOMWAREHOUSEID = h.MOMWAREHOUSEID and k.MOMRESERVOIRAREAID = h.MOMRESERVOIRAREAID\n" +
                "WHERE k.MOMDATASTATE = 0\n" +
                "  AND k.MOMPHYSICALLNVENTORY > 0\n" +
                "  AND (k.MOMWAREHOUSEID, k.MOMRESERVOIRAREAID) IN (\n" +
                "    SELECT MOMWAREHOUSEID, MOMRESERVOIRAREAID\n" +
                "    FROM DGMOMPTDGMOMGLLJJCKGLKCMX\n" +
                "    WHERE MOMDATASTATE = 0\n" +
                "      AND MOMPHYSICALLNVENTORY > 0\n" +
                "      AND ID = '" + kcmxId + "'\n" +
                ") ");
        return sb.toString();
    }
}
