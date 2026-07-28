package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.keyprocessmanhqyvo.voactions;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.FilterCondition;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.keyprocessmanhqyvo.KeyProcessManHqyVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo.PartsOutboundDetailChildVo;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.*;
import java.util.stream.Collectors;

public class QueryDataVOAction extends AbstractQueryAction {

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        return this.bqlExecuter;
    }

    public QueryDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String sql = getDataSql();
        List<KeyProcessManHqyVo> dataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<KeyProcessManHqyVo>() {
        });
        ArrayList queryList = null;
        queryList = (ArrayList) convert(dataList);//将查询结果转成相应的结构
        HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
        resultMap.put("queryResult", queryList);
        setResult(resultMap);//将结果集放到相应的上下文中
    }

    public List convert(List<KeyProcessManHqyVo> list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        if (list.size() != 0) {
            Map<String, List<KeyProcessManHqyVo>> collect = list.stream().collect(Collectors.groupingBy(e -> e.getMOMJOBNUMBER() + e.getMOMPARTSDRAWINGNUMBER() + e.getCOMPONENTDRAWINGNUMBER() + e.getMOMCODENUMBER()));
            Set<String> strings = collect.keySet();
            for (String key : strings) {
                List<KeyProcessManHqyVo> keyProcessManHqyVos = collect.get(key);
                IEntityData engineRootData = getContext().getBffManager().createData();
                KeyProcessManHqyVo keyProcessManHqyVo = keyProcessManHqyVos.get(0);
                engineRootData.setValue("jobNumber", keyProcessManHqyVo.getMOMJOBNUMBER());
                engineRootData.setValue("PartDrawNumber", keyProcessManHqyVo.getMOMPARTSDRAWINGNUMBER());
                engineRootData.setValue("CompDrawNumber", keyProcessManHqyVo.getCOMPONENTDRAWINGNUMBER());
                engineRootData.setValue("ProcessNumber", keyProcessManHqyVo.getMOMCODENUMBER());
                engineRootData.setValue("WorkCenter", keyProcessManHqyVo.getMOMPLANTNAME());
                engineRootData.setValue("Specifications", keyProcessManHqyVo.getPLMGUIGE());
                engineRootData.setValue("Weight", keyProcessManHqyVo.getSUMWEIGHT());
                engineRootData.setValue("MaterialQuality", keyProcessManHqyVo.getMRL());
                engineRootData.setValue("Len", keyProcessManHqyVo.getLEN());
                for (KeyProcessManHqyVo data : keyProcessManHqyVos) {
                    if (data.getMOMPROCESSNAME().equals("下料") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("CuttingMaterials", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("坡口加工") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("BevelingProcessing", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("拼焊") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("SplicingWelding", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("孔划线") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("DrawHoleLines", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("划余量线") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("DrawMarginLines", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("钻镗孔") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("DrillBorHoles", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("环焊") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("CircumferentialWeld", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("装耳板") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("InstallEarPlates", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("装大管") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("InstallLargePipes", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("装小管") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("InstallSmallPipes", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("装附件") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("InstallAccessories", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("装水压端盖") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("InstallWaterPressureCover", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("热处理") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("HeatTreatment", data.getMOMENDTIME());
                    }
                    if (data.getMOMPROCESSNAME().equals("水压实验") && data.getGROUPCOUNT().compareTo(data.getCOMPLETECOUNT()) == 0) {
                        engineRootData.setValue("WaterPressureTest", data.getMOMENDTIME());
                    }
                }
                queryResultList.add(engineRootData);
            }

        }
        return queryResultList;
    }

    private String getDataSql() {
        String filterConditions = getFilterCondition();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " a.BATCHID, " +
                " a.MOMJOBNUMBER, " +
                " a.MOMPARTSDRAWINGNUMBER, " +
                " a.COMPONENTDRAWINGNUMBER, " +
                " a.MOMCODENUMBER, " +
                " a.MOMPLANTNAME, " +
                " a.MOMPROCESSNAME, " +
                " a.PRODUCTIONSTATUS, " +
                " TO_CHAR(a.MOMENDTIME,'YYYY-MM-DD HH24:MI:SS') MOMENDTIME, " +
                " a.MRL, " +
                " a.PLMGUIGE, " +
                " a.SUMWEIGHT, " +
                " a.LEN, " +
                " a.COMPLETECOUNT, " +
                " a.GROUPCOUNT " +
                " FROM " +
                " (SELECT " +
                " c.ID BATCHID, " +
                " d.ID, " +
                " s.MOMJOBNUMBER, " +
                " s.MOMPARTSDRAWINGNUMBER, " +
                " o.COMPONENTDRAWINGNUMBER, " +
                " b.MOMCODENUMBER, " +
                " q.MOMPLANTNAME, " +
                " NVL(gx.MOMPROCESSNAME,'未分组工序') MOMPROCESSNAME, " +
                " (CASE  " +
                " WHEN d.PRODUCTIONSTATUS = 2 THEN " +
                "  g.MOMENDTIME " +
                " END) MOMENDTIME, " +
                " NVL(d.PRODUCTIONSTATUS,'0') PRODUCTIONSTATUS, " +
                " f.MRL, " +
                " f.PLMGUIGE, " +
                " f.SUMWEIGHT, " +
                " f.LEN, " +
                " COUNT(CASE  " +
                " WHEN d.PRODUCTIONSTATUS = 2 THEN 1 " +
                " END) OVER ( PARTITION BY c.ID,s.MOMJOBNUMBER,s.MOMPARTSDRAWINGNUMBER,o.COMPONENTDRAWINGNUMBER, " +
                " b.MOMCODENUMBER,gx.MOMPROCESSNAME) COMPLETECOUNT, " +
                " COUNT(1) OVER ( PARTITION BY c.ID,s.MOMJOBNUMBER,s.MOMPARTSDRAWINGNUMBER,o.COMPONENTDRAWINGNUMBER, " +
                " b.MOMCODENUMBER,gx.MOMPROCESSNAME) GROUPCOUNT, " +
                " ROW_NUMBER () OVER ( PARTITION BY c.ID,s.MOMJOBNUMBER,s.MOMPARTSDRAWINGNUMBER,o.COMPONENTDRAWINGNUMBER, " +
                " b.MOMCODENUMBER,gx.MOMPROCESSNAME ORDER BY g.MOMENDTIME DESC) rn  " +
                " FROM " +
                " DGMOMPTCOMPONENTBATCHORDER c  " +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT f ON c.COMPONENTGID = f.ID " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON c.COMPONENTORDERID = o.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON c.PARTORDERPLANID = s.ID  " +
                " LEFT JOIN DGMOMPTGCJMSYMCQGL q ON s.FACTORYAREA = q.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX b ON c.ID = b.MOMCOMPONENTBATCHID  " +
                " LEFT JOIN DGMOMPTDISPATCHORDER d ON d.BATCHCOMPONENTORDERID = c.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG g ON g.MOMPARTORDER = c.ID " +
                " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.MOMPROCESSNAME = d.PROCESSNAME AND pr.MOMPROCESSCODE = d.PROCESSNO " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gm ON gm.MOMPROCESSID = pr.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL gx ON gm.PARENTID = gx.ID " +
                " WHERE " +
                " c.HASDELETED = 0 AND b.MOMCODENUMBER IS NOT NULL " +
                " AND o.HASDELETED = 0  " +
                " AND s.HASDELETED = 0  " + filterConditions +
                "  ) a " +
                " WHERE a.rn = 1 ");
        return sb.toString();
    }

    private String getFilterCondition() {
        EntityFilter filter = getQueryContext().getFilter();
        ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
        if (filterConditions == null || filterConditions.size() == 0) {
            /*throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请至少输入两个查询条件！", null,
                    ExceptionLevel.Warning, true);*/
        }
        StringBuilder sb = new StringBuilder();
        for (FilterCondition condition : filterConditions) {
            if (condition.getFilterField().equals("jobNumber")) {
                sb.append(" AND  s.MOMJOBNUMBER LIKE '%" + condition.getValue() + "%'  ");
            }
            if (condition.getFilterField().equals("PartDrawNumber")) {
                sb.append(" AND  s.MOMPARTSDRAWINGNUMBER LIKE '%" + condition.getValue() + "%' ");
            }
            if (condition.getFilterField().equals("CompDrawNumber")) {
                sb.append(" AND  o.COMPONENTDRAWINGNUMBER LIKE '%" + condition.getValue() + "%' ");
            }
            if (condition.getFilterField().equals("ProcessNumber")) {
                sb.append(" AND b.MOMCODENUMBER LIKE '%" + condition.getValue() + "%' ");
            }
        }
        return sb.toString();
    }
}
