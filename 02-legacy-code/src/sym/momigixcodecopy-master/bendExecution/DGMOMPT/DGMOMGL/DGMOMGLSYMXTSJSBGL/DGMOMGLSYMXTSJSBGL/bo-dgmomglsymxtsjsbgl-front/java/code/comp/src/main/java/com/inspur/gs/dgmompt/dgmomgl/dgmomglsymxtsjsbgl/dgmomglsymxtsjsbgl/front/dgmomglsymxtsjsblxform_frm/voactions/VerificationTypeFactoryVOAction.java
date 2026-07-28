package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.dgmomglsymxtsjsblxform_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DbParameter;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class VerificationTypeFactoryVOAction extends AbstractFSAction<Object> {
    IBqlExecuter bqlExecuter = getBqlExecuter();

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    private String id;
    private String momCategoryName;
    private String momFactory;

    public VerificationTypeFactoryVOAction(String id, String momCategoryName, String momFactory) {
        this.id = id;
        this.momCategoryName = momCategoryName;
        this.momFactory = momFactory;
    }

    @Override
    public void execute() {
        Object queryRes = queryData();
        //新增
        if (id == null) {
            Object res = queryData();
            //表示相同的工厂下没有相同的设备类型
            if (res == null) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "工厂下存在相同的设备类型！", null,
                        ExceptionLevel.Warning, true);
            }
        }
        //修改
        else {
            Object res = queryData();
            //id相同表示是同一条数据
            if (id.equals(res)) {
                //直接保存
            } else {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "工厂下存在相同的设备类型！", null,
                        ExceptionLevel.Warning, true);
            }
        }


    }

    public Object queryData() {
        List<String> entityIds = new ArrayList<String>();
        //BE实体id====多表联查需要添加相应的be实体id   设备类型
        entityIds.add("0ac86a66-2a62-4f96-b8ca-7bca3674a07b");
        //GCJMSYMCQGL为be实体编号
        String bql = "SELECT DGMOMGLSYMXTSJSBLX.ID FROM DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX WHERE 1=1 ";
        if (momCategoryName != null) {
            bql += " and DGMOMGLSYMXTSJSBLX.MOMCATEGORYNAME = @MOMCATEGORYNAME ";
        }
        if (momFactory != null) {
            bql += " and DGMOMGLSYMXTSJSBLX.MOMFACTORY = @MOMFACTORY ";
        }
        Map<String, Object> bqlParams = new LinkedHashMap<>();
        bqlParams.put("MOMCATEGORYNAME", momCategoryName);
        bqlParams.put("MOMFACTORY", momFactory);
        IDbParameter[] params = new DbParameter[bqlParams.size()];
        int paramCount = 0;
        for (Map.Entry<String, Object> bqlParam : bqlParams.entrySet()) {
            params[paramCount++] = bqlExecuter.makeInParam(bqlParam.getKey(), bqlParam.getValue());
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteBql);
        Object res = bqlExecuter.executeScalar(bql, entityIds, params);
        return res;
    }
}
