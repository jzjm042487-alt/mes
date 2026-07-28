package com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.service;

import com.alibaba.fastjson.JSON;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.entry.ComponentOrderTree;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.entry.ResultTree;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: ComponentOrderServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年09月19日 19:28
 */
public class ComponentOrderServiceImpl {
    private String componentOrderDpBql = "select id id,COMPONENTDRAWINGNUMBER label,PARTSDRAWINGNUMBER partsDrawingNumber,JOBNUMBER jobNumber,COMPONENTTYPE componentType from componentOrder.componentOrder where JOBNUMBER = @jobNumber and PARTSDRAWINGNUMBER = @partsDrawingNumber and COMPONENTPGID = @componentPgid and HASDELETED = 0 and COMPONENTDRAWINGNUMBER like '%-0' order by COMPONENTDRAWINGNUMBER";
    private String componentOrderCdpKzjBql = "select id id,TO_CHAR(TUBELENGTH) label,COMPONENTTYPE componentType,MOMBY10 bigScreenForm,holeAssembly holeAssembly from componentOrder.componentOrder where COMPONENTORDERPID = @componentOrderId and COMPONENTTYPE in ('1','3') order by COMPONENTTYPE";
    private String componentOrderWgBql = "select id id,TO_CHAR(TUBELENGTH) label,COMPONENTTYPE componentType from componentOrder.componentOrder where COMPONENTORDERPID = @componentOrderId and COMPONENTTYPE in ('7')  order by COMPONENTTYPE";
    //小屏
    private String componentOrderXpBql = "select id id,to_char(TUBENUM) label,COMPONENTTYPE componentType from componentOrder.componentOrder where COMPONENTORDERPID = @componentOrderId and COMPONENTTYPE in ('2')  order by COMPONENTTYPE";
    private String componentOrderPfBql = "select id id,MOMBY10 label,COMPONENTTYPE componentType from componentOrder.componentOrder where COMPONENTORDERPID = @componentOrderId and COMPONENTTYPE in ('6')  order by COMPONENTTYPE";
    private List<String> componentOrderAndGcMetaDataId = Arrays.asList("92a86773-bfc3-403b-91c3-e15b83cb448f","1db7e42b-c6c4-4ea8-8c1d-120f11009e6e");
    private List<String> componentOrderMetaDataId = Arrays.asList("92a86773-bfc3-403b-91c3-e15b83cb448f");
    public final static ComponentOrderServiceImpl instance = new ComponentOrderServiceImpl();
    private ComponentOrderServiceImpl(){}
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }
    public static ComponentOrderServiceImpl getInstance() {
        return instance;
    }

    public String getComponentOrderTree(String partDrawingNumber,String jobNumber) {
        String componentOrderTopBql = "select co.id id,co.PARTSDRAWINGNUMBER label,co.PARTSDRAWINGNUMBER partsDrawingNumber,co.JOBNUMBER jobNumber,co.componentGid componentGid,co.COMPONENTTYPE componentType from componentOrder.componentOrder co,GCJMSYMGCGL.GCJMSYMGCGL gc where co.MOMWORKSHOPLD = gc.id and gc.MOMFACTORYSHORTNAME = '103' and co.LEVELCODE = 1 and co.HASDELETED = 0 and gc.MOMDATASTATE = 0 ";
        List<IDbParameter> params = new ArrayList<>();
        if (StringUtils.isNotEmpty(jobNumber)) {
            componentOrderTopBql += " and co.JOBNUMBER like @jobNumber ";
            params.add(getBqlExecuter().makeInParam("jobNumber", "%" + jobNumber + "%"));
            //,
        }
        if (StringUtils.isNotEmpty(partDrawingNumber)) {
            componentOrderTopBql += " and co.PARTSDRAWINGNUMBER like @partsDrawingNumber ";
            params.add(getBqlExecuter().makeInParam("partsDrawingNumber", "%" + partDrawingNumber + "%"));
        }
        componentOrderTopBql += " ORDER BY co.COMPONENTDRAWINGNUMBER ASC ";
        List<ComponentOrderTree> tops =  getBqlExecuter().executeSelectStatement(componentOrderTopBql,componentOrderAndGcMetaDataId,new BaseConvertToList<ComponentOrderTree>(){},params.stream().toArray(IDbParameter[]::new));
        for (ComponentOrderTree top : tops) {
            top.setQueryType(1);

            top.setLabel(top.getLabel() + " (部件)");
            String jn = top.getJobNumber();
            String pdn = top.getPartsDrawingNumber();
            String componentpGid = top.getComponentGid();
            List<ComponentOrderTree> dps = getBqlExecuter().executeSelectStatement(componentOrderDpBql,componentOrderMetaDataId,new BaseConvertToList<ComponentOrderTree>(){},new IDbParameter[]{bqlExecuter.makeInParam("jobNumber",jn),bqlExecuter.makeInParam("partsDrawingNumber",pdn),bqlExecuter.makeInParam("componentPgid",componentpGid)});
            top.setChildren(dps);
            for (ComponentOrderTree dp : dps) {
                dp.setQueryType(2);

                dp.setLabel(dp.getLabel() + " (大屏)");
                String dpComponentpGid = dp.getId();
                //次大屏、孔组件
                List<ComponentOrderTree> cdpAndKzjs = getBqlExecuter().executeSelectStatement(componentOrderCdpKzjBql,componentOrderMetaDataId,new BaseConvertToList<ComponentOrderTree>(){},new IDbParameter[]{bqlExecuter.makeInParam("componentOrderId",dpComponentpGid)});
                List<ComponentOrderTree> cdpAndKzjsResult = new ArrayList<>();
                Map<String, List<ComponentOrderTree>> componentType2List = cdpAndKzjs.stream().collect(Collectors.groupingBy(ComponentOrderTree::getComponentType));
                for (String key : componentType2List.keySet()) {
                    List<ComponentOrderTree> componentOrderTrees = componentType2List.get(key);
                    for (int i = 0; i < componentOrderTrees.size(); i++) {
                        List<ComponentOrderTree> xpAndKzjs = new ArrayList<>();
                        ComponentOrderTree cdpOrKzj = componentOrderTrees.get(i);
                        String componentType = cdpOrKzj.getComponentType();
                        String l = "1".equals(componentType) ? "次大屏" : "孔组件";
                        String id = cdpOrKzj.getId();
                        if ("1".equals(componentType)) {
                            cdpOrKzj.setQueryType(2);
                            //次大屏
                            cdpOrKzj.setLabel(cdpOrKzj.getLabel() + " " + l + (i+1) + " " + cdpOrKzj.getBigScreenForm());
                            //小屏
                            List<ComponentOrderTree> xps = getBqlExecuter().executeSelectStatement(componentOrderXpBql,componentOrderMetaDataId,new BaseConvertToList<ComponentOrderTree>(){},new IDbParameter[]{bqlExecuter.makeInParam("componentOrderId", id)});
                            for (int p = 0; p < xps.size(); p++) {
                                ComponentOrderTree xp = xps.get(p);
                                xp.setQueryType(2);
                                xp.setLabel("小屏" + (p+1) + " (" + xp.getLabel() + ")");
                            }
                            //拼法
                            List<ComponentOrderTree> pfs = getBqlExecuter().executeSelectStatement(componentOrderPfBql,componentOrderMetaDataId,new BaseConvertToList<ComponentOrderTree>(){},new IDbParameter[]{bqlExecuter.makeInParam("componentOrderId", id)});
                            pfs.stream().forEach(cot -> cot.setQueryType(2));
                            xpAndKzjs.addAll(xps);
                            xpAndKzjs.addAll(pfs);
                        } else if ("3".equals(componentType)) {
                            cdpOrKzj.setQueryType(4);
                            //孔组件
                            cdpOrKzj.setLabel(cdpOrKzj.getHoleAssembly() + "("+ (l + (i+1)) +")");
                            List<ComponentOrderTree> wgs = getBqlExecuter().executeSelectStatement(componentOrderWgBql,componentOrderMetaDataId,new BaseConvertToList<ComponentOrderTree>(){},new IDbParameter[]{bqlExecuter.makeInParam("componentOrderId", id)});
                            for (int x = 0; x < wgs.size(); x++) {
                                ComponentOrderTree wg = wgs.get(x);
                                wg.setQueryType(4);
                                wg.setLabel(wg.getLabel() + " 弯管" + (x+1));
                            }
                            xpAndKzjs.addAll(wgs);
                        }
                        cdpOrKzj.setChildren(xpAndKzjs);
                    }
                    cdpAndKzjsResult.addAll(componentOrderTrees);
                }
                dp.setChildren(cdpAndKzjsResult);
                //挖孔->弯管
                /*ComponentOrderTree componentOrderWg = new ComponentOrderTree();
                componentOrderWg.setId(dpComponentpGid);
                componentOrderWg.setLabel("弯管");
                componentOrderWg.setQueryType(3);
                componentOrderWg.setPartsDrawingNumber(dp.getLabel());
                componentOrderWg.setComponentType("7");
                cdpAndKzjsResult.add(componentOrderWg);*/
            }
        }
        ResultTree resultData = new ResultTree();
        resultData.setData(tops);
        return JSON.toJSONString(resultData);
    }
}
