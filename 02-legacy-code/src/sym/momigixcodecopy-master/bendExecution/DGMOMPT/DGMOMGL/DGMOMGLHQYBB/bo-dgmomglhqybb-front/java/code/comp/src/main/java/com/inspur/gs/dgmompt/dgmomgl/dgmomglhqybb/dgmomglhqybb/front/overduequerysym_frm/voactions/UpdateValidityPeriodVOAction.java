package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.overduequerysym_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.SneakyThrows;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 更新相同数据的有效期
 */
public class UpdateValidityPeriodVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] datas;

    public UpdateValidityPeriodVOAction(Object[] datas) {

        this.datas = datas;
    }

    @SneakyThrows
    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp kcmxLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        if (datas.length>0){
            List<Object> lists = Arrays.asList(datas);
            for (Object data : lists) {
                String ckId = ((LinkedHashMap) data).get("ckid").toString();
                String kqId = ((LinkedHashMap) data).get("kqid").toString();
                String hwId = ((LinkedHashMap) data).get("hwid").toString();
                String wlId = ((LinkedHashMap) data).get("wlid").toString();
                String verificationCode = ((LinkedHashMap) data).get("verificationCode").toString();
                String ValidityPeriod = ((LinkedHashMap) data).get("ValidityPeriod").toString();
                String id = ((LinkedHashMap) data).get("mainId").toString();
                EntityFilter entityFilter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.IsNot, id, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition1 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition2 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, kqId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition3 = new FilterCondition(0, "MomGoodsAllocationId", ExpressCompareType.Equal, hwId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition4 = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, wlId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition5 = new FilterCondition(0, "MomInspectionCode", ExpressCompareType.Equal, verificationCode, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                entityFilter.addFilterCondition(condition);
                entityFilter.addFilterCondition(condition1);
                entityFilter.addFilterCondition(condition2);
                entityFilter.addFilterCondition(condition3);
                entityFilter.addFilterCondition(condition4);
                entityFilter.addFilterCondition(condition5);
                List<IEntityData> list = kcmxLcp.query(entityFilter);
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                if (list.size() > 0) {
                    //更新有效期
                    for (IEntityData data1 : list){
                        ModifyChangeDetail detail = new ModifyChangeDetail(data1.getID());
                        detail.getPropertyChanges().put("MomPeriodValidity",dateFormat.parse(ValidityPeriod));
//                        detail.getPropertyChanges().put("MomOverdueIdentification","1");
                        kcmxLcp.modify(detail);
                    }
                    kcmxLcp.save();
                }
            }
        }

    }
}
