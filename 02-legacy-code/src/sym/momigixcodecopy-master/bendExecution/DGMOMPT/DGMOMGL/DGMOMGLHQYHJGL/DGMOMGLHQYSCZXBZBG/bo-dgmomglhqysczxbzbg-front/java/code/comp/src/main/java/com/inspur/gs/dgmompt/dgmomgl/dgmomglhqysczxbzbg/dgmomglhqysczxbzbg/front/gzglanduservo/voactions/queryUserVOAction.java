package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gzglanduservo.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.IFSManagerContext;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.springframework.util.CollectionUtils;

import java.util.*;

public class queryUserVOAction extends AbstractQueryAction {
    public queryUserVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //班组的beId
        IStandardLcp lcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
        //班组管理主表所有的数据
        List<IEntityData> mainDatas = lcp.query();
        if (CollectionUtils.isEmpty(mainDatas)) {
            return;
        }
        ArrayList<IEntityData> resList = new ArrayList<>();
        for (int i = 0; i < mainDatas.size(); i++) {
            //取到当前主表数据下的子表数据
            Iterator<IEntityData> aboutUsers = lcp.retrieve(String.valueOf(lcp.query().get(i).getValue("ID"))).getData().getChilds().get("AboutUsers").iterator();
            while (aboutUsers.hasNext()) {
                IEntityData aboutUser = aboutUsers.next();
                if (aboutUser.getValue("ParentID").equals(mainDatas.get(i).getValue("ID"))) {
                    //拼接主表班组名称+人员名称
                    String resName = mainDatas.get(i).getValue("MomTeamName") + "_" + ((AssociationInfo) (aboutUser.getValue("MomEmployeeID"))).getValue("MomEmployeeID_Name");
                    aboutUser.setValue("MomUserName", resName);
                    resList.add(aboutUser);
                }
            }
        }
        EntityFilter filter = getQueryContext().getFilter();
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(resList.size());//总页数
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        getQueryContext().getPageInfo().setPageCount(resList.size());//设置显示的行数
        HashMap<String, ArrayList<IEntityData>> resMap = new HashMap<>();
        resMap.put("queryresult", resList);
        setResult(resMap);
    }

    private String getBqlCondition() {
        String bqlStatement1 = "";
        EntityFilter filter = getQueryContext().getFilter();
        //处理筛选条件,对空进行优化。
        if (filter == null || filter.getFilterConditions() == null)
            return "";
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            if (filter.getFilterConditions().get(i).getFilterField().equals("BillCode"))//库存组织
                bqlStatement1 = bqlStatement1 + " and O.BillCode like '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
        }
        if (!"".equals(bqlStatement1))
            bqlStatement1 = "where " + bqlStatement1.substring(4);
        return bqlStatement1;
    }

    public List convert(List list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (Object data : list) {
            DynamicResultRow item = (DynamicResultRow) data;
            List columnValue = item.getValues();
            int index = 0;
            IEntityData engineRootData = getContext().getBffManager().createData();
            //EngineRootData engineRootData = (EngineRootData) this.getContext().createData();//类型从api的entity包获取View。
            setValue(engineRootData, columnValue, "ID", index++);//订单行ID
            setValue(engineRootData, columnValue, "BillCode", index++);//订单ID
            setDecimalValue(engineRootData, columnValue, "TotalSum", index++);//订单ID
            setValue(engineRootData, columnValue, "BillNote", index++);//订单ID
            setDateValue(engineRootData, columnValue, "BillDate", index++);//订单ID
            queryResultList.add(engineRootData);
        }
        return queryResultList;
    }

    private void setValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index).toString());
        else
            engineRootData.setValue(propertyName, "");
    }

    private void setBooleanValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index));
        else
            engineRootData.setValue(propertyName, "");
    }

    private void setDateValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, (Date) columnValue.get(index));
        else
            engineRootData.setValue(propertyName, "");
    }

    private void setDecimalValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index));
        else
            engineRootData.setValue(propertyName, 0);
    }
}
