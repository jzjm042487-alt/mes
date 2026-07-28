package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljrktab_frm.voactions;

import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.common.CommonMethod;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.*;

/**
 * 零件入库列表
 */
public class QueryDataVOAction extends AbstractQueryAction {
    //子表过滤条件
    private String ljth;
    //单据状态
    private String djzt;

    public QueryDataVOAction(QueryContext context) {
        super(context);
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        List refEntityIDs = new ArrayList<>();
        //零件出入库be的id
        refEntityIDs.add("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8");
        //生产管理be的id
        refEntityIDs.add("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b");
        //仓库be的id
        refEntityIDs.add("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");
        //人员be的id   gspuser
        refEntityIDs.add("c31ae4d9-8ee1-43ec-a526-09720fb3f4c9");
        //零件清单be的id
        refEntityIDs.add("e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
        //货位be的id
        refEntityIDs.add("871e6a5f-ecb2-43e8-9972-5ec6cfd62e6a");
        //库区be的id
        refEntityIDs.add("e64dc412-7970-4a23-9b98-f7f30e63c036");
        String bqlStatement = " SELECT " +
                " mx.PARENTID ID, " +
                " mx.ID CHILDID, " +
                " lj.MOMCODE, " +
                " lj.MOMMANUFACTURERS, " +
                " lj.MOMWAREHOUSEID, " +
                " ck.MOMWAREHOUSENAME, " +
                " lj.MOMPRODUCTIONPLAN, " +
                " scgl.MOMJOBNUMBER, " +
                " scgl.MOMPARTSDRAWINGNUMBER, " +
                " scgl.MOMPARTSDRAWINGNAME, " +
                " lj.MOMDOCUMENTSTATE, " +
                " ljqd.COMPCODE, " +
                " ljqd.COMPNAME, " +
                " ljqd.DRAWING, " +
                " ljqd.MRL, " +
                " ljqd.PLMGUIGE, " +
                " ljqd.SINGLEWEIGHT, " +
                " ljqd.ROUTELINE, " +
                " kq.MOMRESERVOIRAREANAME, " +
                " hw.MOMGOODSALLOCATION, " +
                " mx.MOMNUMBER, " +
                " mx.MOMBOXNO, " +
                " mx.MOMLNOROUTBOUNDTIME, " +
                " lj.MOMHANDLEDBY, " +
                " u.NAME, " +
                " mx.MOMNOTES, " +
                " mx.MOMREDRUSH " +
                " FROM " +
                " DGMOMLJCRKSYM.DGMOMLJCRKMXSYM mx " +
                " LEFT JOIN DGMOMLJCRKSYM.DGMOMLJCRKSYM lj ON lj.ID = mx.PARENTID " +
                " LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX ck ON lj.MOMWAREHOUSEID = ck.ID " +
                " LEFT JOIN DGMOMGLCLFSCGL.DGMOMGLCLFSCGL scgl ON lj.MOMPRODUCTIONPLAN = scgl.ID " +
                " LEFT JOIN DgFgmComponent.DgFgmComponent ljqd ON mx.MOMPARTLIST = ljqd.ID " +
                " LEFT JOIN DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX kq on mx.MomReservoirArea = kq.ID " +
                " LEFT JOIN DGMOMGLLJJCKGLHWXX.DGMOMGLLJJCKGLHWXX hw on mx.MOMGOODSALLOCATION = hw.ID " +
                " LEFT JOIN GSPUSER.GSPUSER u ON u.ID = lj.MOMHANDLEDBY " +
                " WHERE 1=1 " +
                " AND mx.MOMDATASTATE = 0" +
                " AND lj.MOMDOCUMENTTYPE = '0' " +
                " AND mx.MOMNUMBER >0 ";
        String bqlStatement1 = "";
        EntityFilter filter = getQueryContext().getFilter();
        //处理筛选条件,对空进行优化。
        String defaultInfo = new CommonMethod().getDefaultInfo();
        if (!defaultInfo.isEmpty()) {
            bqlStatement1 = bqlStatement1 + " AND lj.MOMWAREHOUSEID IN (" + defaultInfo + ")";
        } else {
            bqlStatement1 = bqlStatement1 + " AND lj.MOMWAREHOUSEID = '" + defaultInfo + "'";
        }
        String str = "";
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            //入库编码
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomCode")) {
                bqlStatement1 = bqlStatement1 + " AND lj.MOMCODE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            //入库编码
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomPartDrawingNumber")) {
                bqlStatement1 = bqlStatement1 + " AND ljqd.DRAWING LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            //规格
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomSpecifications")) {
                bqlStatement1 = bqlStatement1 + " AND ljqd.PLMGUIGE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            //工号
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomProductionPlan_momJobNumber")) {
                bqlStatement1 = bqlStatement1 + " AND scgl.MOMJOBNUMBER LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            //部件图号
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomProductionPlan_momPartsDrawingNumber")) {
                bqlStatement1 = bqlStatement1 + " AND scgl.MOMPARTSDRAWINGNUMBER LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            //单据时间
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentTime") && filter.getFilterConditions().get(i).getCompare().name().equals("GreaterOrEqual")) {
                bqlStatement1 = bqlStatement1 + " AND lj.MOMDOCUMENTTIME >= TO_DATE ( '" + filter.getFilterConditions().get(i).getValue() + "', 'YYYY-MM-DD HH24:MI:SS')";
            }
            //单据时间
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentTime") && filter.getFilterConditions().get(i).getCompare().name().equals("LessOrEqual")) {
                bqlStatement1 = bqlStatement1 + " AND lj.MOMDOCUMENTTIME <= TO_DATE ( '" + filter.getFilterConditions().get(i).getValue() + "', 'YYYY-MM-DD HH24:MI:SS')";
            }
            //仓库名称
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomWarehouseId_MomWarehouseName")) {
                bqlStatement1 = bqlStatement1 + " AND lj.MOMWAREHOUSEID = '" + filter.getFilterConditions().get(i).getValue() + "'";
            }
            //经手人
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomHandledBy_Name")) {
                bqlStatement1 = bqlStatement1 + " AND lj.MOMHANDLEDBY = '" + filter.getFilterConditions().get(i).getValue() + "'";
            }
            //单据状态
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentState")) {
                if (filter.getFilterConditions().get(i).getValue().equals("2")) {
                    bqlStatement1 = bqlStatement1 + " AND mx.MOMREDRUSH = '1'";
                    djzt = filter.getFilterConditions().get(i).getValue();
                } else {
                    bqlStatement1 = bqlStatement1 + " AND mx.MOMREDRUSH = '0' AND lj.MOMDOCUMENTSTATE = '" + filter.getFilterConditions().get(i).getValue() + "'";
                }
            }
            //厂商
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomManufacturers")) {
                bqlStatement1 = bqlStatement1 + " AND lj.MOMMANUFACTURERS LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            //零件图号
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomProductionPlan_momPartsDrawingName")) {
                bqlStatement1 = bqlStatement1 + " AND mx.MOMPARTLIST = '" + filter.getFilterConditions().get(i).getValue() + "'";
            }
            //零件名称
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomPartName")) {
                str = str + " OR COMPNAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
        }
        if (str != ""){
            str = " AND (" + str.substring(3, str.length()) + ")";
        }
        bqlStatement1 = bqlStatement1 + str;
        int count = 0;
        //计算总条数
        String countBql = " SELECT " +
                " count( 1 ) COUNT  " +
                "FROM " +
                " DGMOMLJCRKSYM.DGMOMLJCRKMXSYM mx " +
                " LEFT JOIN DGMOMLJCRKSYM.DGMOMLJCRKSYM lj ON lj.ID = mx.PARENTID " +
                " LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX ck ON lj.MOMWAREHOUSEID = ck.ID " +
                " LEFT JOIN DGMOMGLCLFSCGL.DGMOMGLCLFSCGL scgl ON lj.MOMPRODUCTIONPLAN = scgl.ID " +
                " LEFT JOIN DgFgmComponent.DgFgmComponent ljqd ON mx.MOMPARTLIST = ljqd.ID " +
                " LEFT JOIN DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX kq ON mx.MomReservoirArea = kq.ID " +
                " LEFT JOIN DGMOMGLLJJCKGLHWXX.DGMOMGLLJJCKGLHWXX hw ON mx.MOMGOODSALLOCATION = hw.ID " +
                " LEFT JOIN GSPUSER.GSPUSER u ON u.ID = lj.MOMAPPLICANT " +
                " WHERE 1=1 " +
                " AND mx.MOMDATASTATE = 0" +
                " AND lj.MOMDOCUMENTTYPE = '0' " +
                " AND mx.MOMNUMBER >0 " + bqlStatement1;
        Object obj = getBqlExecuter().executeScalar(countBql, refEntityIDs);
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(count);//总页数
        bqlStatement = bqlStatement + bqlStatement1 + " ORDER BY lj.MOMDOCUMENTTIME DESC ";
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        List<DynamicResultRow> bqlResult = iBqlExecuter.executeSelectStatementInPagination(bqlStatement, refEntityIDs, getQueryContext().getPageInfo(), rowCount, revisedPageNumber);//执行bql分页取数语句
        ArrayList queryList = null;
        if (bqlResult.size() != 0) {
            queryList = (ArrayList) convert(bqlResult);//将查询结果转成相应的结构
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryresult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }
    }

    /**
     * 构造页面数据模型
     *
     * @param list
     * @return
     */
    public List convert(List list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (Object data : list) {
            DynamicResultRow item = (DynamicResultRow) data;
            List columnValue = item.getValues();
            int index = 0;
            IEntityData engineRootData = getContext().getBffManager().createData();
            //EngineRootData engineRootData = (EngineRootData) this.getContext().createData();//类型从api的entity包获取View。
            setValue(engineRootData, columnValue, "ID", index++);//订单行ID
            setValue(engineRootData, columnValue, "ChildId", index++);
            setValue(engineRootData, columnValue, "MomCode", index++);
            setValue(engineRootData, columnValue, "MomManufacturers", index++);
            //仓库字段赋值
            AssociationInfo ckAssociationInfo = new AssociationInfo();
            //仓库id
            if (columnValue.get(index) == null) {
                ckAssociationInfo.setValue("MomWarehouseId", "");
            } else {
                ckAssociationInfo.setValue("MomWarehouseId", columnValue.get(index).toString());
            }
            index++;
            //仓库名称
            if (columnValue.get(index) == null) {
                ckAssociationInfo.setValue("MomWarehouseId_MomWarehouseName", "");
            } else {
                ckAssociationInfo.setValue("MomWarehouseId_MomWarehouseName", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomWarehouseId", ckAssociationInfo);
            //生产管理字段赋值
            AssociationInfo scglAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan", columnValue.get(index).toString());
            }
            index++;
            //工号
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan_momJobNumber", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan_momJobNumber", columnValue.get(index).toString());
            }
            index++;
            //部件号
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingNumber", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingNumber", columnValue.get(index).toString());
            }
            index++;
            //部件名称
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingName", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingName", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomProductionPlan", scglAssociationInfo);
            //单据状态
            if (columnValue.get(columnValue.size() - 1) != null && columnValue.get(columnValue.size() - 1).equals("1")) {
                engineRootData.setValue("MomDocumentState", "2");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomDocumentState", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomPartNumber", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomPartNumber", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomPartName", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomPartName", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomPartDrawingNumber", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomPartDrawingNumber", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomMaterialQuality", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomMaterialQuality", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomSpecifications", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomSpecifications", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomWeight", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomWeight", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomProcessRoute", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomProcessRoute", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomReservoirArea", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomReservoirArea", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomGoodsAllocation", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomGoodsAllocation", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomNumber", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomNumber", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomBoxNo", "");
                index++;
            } else {
                setValue(engineRootData, columnValue, "MomBoxNo", index++);
            }
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomlnOrOutBoundTime", "");
                index++;
            } else {
                setDateValue(engineRootData, columnValue, "MomlnOrOutBoundTime", index++);
            }
        /*    //经手人字段赋值
            AssociationInfo ryAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                ryAssociationInfo.setValue("MomApplicant", "");
            } else {
                ryAssociationInfo.setValue("MomApplicant", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                ryAssociationInfo.setValue("MomApplicant_Name", "");
            } else {
                ryAssociationInfo.setValue("MomApplicant_Name", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomApplicant", ryAssociationInfo);*/
            //经手人字段赋值
            AssociationInfo ryAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                ryAssociationInfo.setValue("MomHandledBy", "");
            } else {
                ryAssociationInfo.setValue("MomHandledBy", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                ryAssociationInfo.setValue("MomHandledBy_Name", "");
            } else {
                ryAssociationInfo.setValue("MomHandledBy_Name", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomHandledBy", ryAssociationInfo);
            if (columnValue.get(index) == null) {
                engineRootData.setValue("MomNotes", "");
            } else {
                setValue(engineRootData, columnValue, "MomNotes", index++);
            }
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
