package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.google.common.base.CharMatcher;
import com.google.common.collect.Lists;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.changeset.IChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.ExpressCompareType;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.enums.DataStatus;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.enums.QcPerformType;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.enums.QcTaskStatus;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect.FlawDetectModelVo;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect.PartTypeAndFacStandard;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect.QcFlawDetectTask;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect.User;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling.*;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.utils.HttpClientResult;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.utils.HttpClientUtils;
import com.zaxxer.hikari.HikariDataSource;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author guozy
 * @title: ProjectModelingServiceImpl
 * @date 2023年10月04日 10:32
 */
public class ProjectModelingServiceImpl extends BaseService implements ProjectModelingService {
    private final Pattern P = Pattern.compile(
            "^\\s*([A-Za-z]+)?(\\d+)\\s*(?:-\\s*([A-Za-z]+)?(\\d+))?\\s*$");
    private Logger logger = LoggerFactory.getLogger(ProjectModelingServiceImpl.class);
    private final String PRODUCTION_FINISH_STATUS = "YWG";
    private final String FACTORY_SHORT_NAME = "103";
    private String samplingRatioBql = "select cj.id id,cj.MOMPROCESSNAME processName,cj.MOMPROCESSCODE processCode,cj.MOMSAMPLINGRATIO samplingRatio from DGMOMGLLXCJBL.DGMOMGLLXCJBL cj,GCJMSYMGCGL.GCJMSYMGCGL gc where cj.MOMFACTORYID = gc.id and cj.MOMSAMPLINGRATIO is not null and gc.MOMFACTORYSHORTNAME = @factoryShortName and (cj.MOMDATASTATE = '0' or cj.MOMDATASTATE is null) and cj.MOMPROCESSCODE = @processCode and cj.MOMPROCESSNAME = @processName";
    private List<String> dgFgmPartTypeMetaConfigId = Arrays.asList("28b75b3e-cfcc-4524-9c86-0589cb694ead");
    private List<String> hasHydraulicValue = Arrays.asList("0", "1");
    private List<String> nodeDesc = Arrays.asList("beforeHtDesc", "afterHt1Desc", "afterHt2Desc", "afterHt3Desc", "afterHt4Desc", "afterHt5Desc", "afterWpDesc");
    private String SEPARATOR = "-";
    private String updateWeldQcTaskBql = "update " + NameSpaceEnum.WeldQcTask + "." + NameSpaceEnum.WeldQcTask + " qt set flawProcessCode = @flawProcessCode,flawProcessId = @flawProcessId,flawProcessName = @flawProcessName,dispatchOrderId = @dispatchOrderId,qcStandardId = @qcStandardId,qcStandardName = @qcStandardName,samplingProportion = @samplingProportion where qt.PARTORDERID = @partOrderId and qt.WELDID = @weldId and qt.flawNode = @flawNode and qt.flawType = @flawType";
    private String updateWeldDetailSyncStatusBql = "update " + NameSpaceEnum.DGMOMGLLXHFB + "." + "DGMOMGLLXHFMXB mm " + " set mm.QCSYNCWELD = '1' where mm.id in (select hfmx.id from " + NameSpaceEnum.DGMOMGLLXHFB + "." + NameSpaceEnum.DGMOMGLLXHFB + " hf," + NameSpaceEnum.DGMOMGLLXHFB + "." + "DGMOMGLLXHFMXB hfmx " + " where hf.id = hfmx.PARENTID and hf.MOMPARTORDERPLANID = @partOrderId and hf.id = @weldId and hfmx.MOMBY7 is null and (hfmx.MOMDATASTATE is null or hfmx.MOMDATASTATE = '0'))";

    private String updateWeldDetailSyncDeletedStatusBql = "update " + NameSpaceEnum.DGMOMGLLXHFB + "." + "DGMOMGLLXHFMXB mm " + " set mm.QCSYNCWELD = '1',mm.MOMBY7 = 'deletedButUnSync' where mm.id in (select hfmx.id from " + NameSpaceEnum.DGMOMGLLXHFB + "." + NameSpaceEnum.DGMOMGLLXHFB + " hf," + NameSpaceEnum.DGMOMGLLXHFB + "." + "DGMOMGLLXHFMXB hfmx " + " where hf.id = hfmx.PARENTID and hf.MOMPARTORDERPLANID = @partOrderId and hf.id = @weldId and hfmx.MOMBY7 is null and (hfmx.MOMDATASTATE is not null and hfmx.MOMDATASTATE = '1'))";
    private String dgYjyStandardProcessNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.DgYjyStandardProcess";
    private String getPartTypeIdBql = "select py.id partTypeId, py.momPartType partTypeName from DGMOMPTDGFGMPARTTYPE py, DGMOMPTDGYJYPARTMATE pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = '%s' and py.MomDataType = '%s' and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0)";
    private String getcodeNumbersql = "select distinct bm.MOMCODENUMBER seqNumber from DGMOMPTCOMPONENTORDER co,DGMOMPTCOMPONENTBATCHORDER cbo,DGMOMPTDGMOMGLHQYSCZXBHBZMX bm where (bm.MOMDATASTATE = '0' or bm.MOMDATASTATE is null) and cbo.id = bm.MOMCOMPONENTBATCHID and co.id = cbo.COMPONENTORDERID and co.PARTORDERPLANID = '%s' and co.COMPONENTDRAWINGNUMBER = '%s' and co.levelCode = '2' and co.HASDELETED = '0' and cbo.HASDELETED = '0'";

    private String getPartTypeIdWorkshopBql = "select py.id partTypeId, py.momPartType partTypeName from DGMOMPTDGFGMPARTTYPE py, DGMOMPTDGYJYPARTMATE pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = '%s' and py.MomDataType = '%s' and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0) and py.MOMWORKSHOP = '%s'";
    private String queryQcTaskHfBql = "select hf.id weldId,hf.momby1 pDrawingNumber,hf.MOMWELDTYPEID weldTypeId,fwt.MOMWELDTYPENAME weldTypeName,hf.MOMPARENTCOMPONENTID baseMetalId,hf.MOMPARENTMATERIAL baseMetal,hf.MOMPARENTOUTSIDEDIAMETER baseMetalDiameter,hf.MOMPARENTWALLTHICKNESS baseMetalThickness,hf.MOMGROOVETYPE groove,hf.MOMWELDINGMETHOD weldingMethod,hf.MOMWELDCODINGRANGE weldCodes,hf.MOMWELDINGNUMBER weldTotalNum,hf.MOMSUBCOMPONENTID sonMetalId,hf.MOMSUBMATERIAL sonMetal,hf.MOMSUBOUTSIDEDIAMETER sonMetalDiameter,hf.MOMSUBWALLTHICKNESS sonMetalThickness,hfmx.MOMWELDCODE weldCode,hfmx.id weldDetailId,hfmx.QCSYNCWELD qcSyncWeld,hfmx.MomProcessNo processSeqNumber,hfmx.MOMDATASTATE hasDeleted " +
            " from " + NameSpaceEnum.DGMOMGLLXHFB + "." + NameSpaceEnum.DGMOMGLLXHFB + " hf," + NameSpaceEnum.DGMOMGLLXHFB + "." + "DGMOMGLLXHFMXB hfmx," + NameSpaceEnum.DgMomFgmWeldType + "." + NameSpaceEnum.DgMomFgmWeldType + " fwt where hf.id = hfmx.PARENTID and hf.MOMWELDTYPEID = fwt.id and hf.MOMPARTORDERPLANID = @partOrderId and (((hfmx.qcSyncWeld IS NULL OR hfmx.qcSyncWeld = '0') and (hfmx.MOMDATASTATE = '0' or hfmx.MOMDATASTATE is null) and (hf.MOMDATASTATE = '0' or hf.MOMDATASTATE is null) ) OR (hfmx.qcSyncWeld = '1' AND hfmx.MomDataState = 1 AND hfmx.MomBy7 IS NULL)) ";

    private String queryQcTaskHfBql2 = "select hf.id weldId,hf.MOMWELDTYPEID weldTypeId,fwt.MOMWELDTYPENAME weldTypeName,hf.MOMPARENTCOMPONENTID baseMetalId,hf.MOMPARENTMATERIAL baseMetal,hf.MOMPARENTOUTSIDEDIAMETER baseMetalDiameter,hf.MOMPARENTWALLTHICKNESS baseMetalThickness,hf.MOMGROOVETYPE groove,hf.MOMWELDINGMETHOD weldingMethod,hf.MOMWELDCODINGRANGE weldCodes,hf.MOMWELDINGNUMBER weldTotalNum,hf.MOMSUBCOMPONENTID sonMetalId,hf.MOMSUBMATERIAL sonMetal,hf.MOMSUBOUTSIDEDIAMETER sonMetalDiameter,hf.MOMSUBWALLTHICKNESS sonMetalThickness,hfmx.MOMWELDCODE weldCode,hfmx.id weldDetailId,hfmx.QCSYNCWELD qcSyncWeld,hfmx.MOMDATASTATE hasDeleted " +
            " from " + NameSpaceEnum.DGMOMGLLXHFB + "." + NameSpaceEnum.DGMOMGLLXHFB + " hf," + NameSpaceEnum.DGMOMGLLXHFB + "." + "DGMOMGLLXHFMXB hfmx," + NameSpaceEnum.DgMomFgmWeldType + "." + NameSpaceEnum.DgMomFgmWeldType + " fwt where hf.id = hfmx.PARENTID and hf.MOMWELDTYPEID = fwt.id and hf.MOMPARTORDERPLANID = @partOrderId and hf.ID = @weldId and (hfmx.QCSYNCWELD is null or hfmx.QCSYNCWELD = '0') ";
    private String getQueryQcTaskHfBql3 = "select hf.id weldId,hf.MOMWELDTYPEID weldTypeId,fwt.MOMWELDTYPENAME weldTypeName,hf.MOMPARENTCOMPONENTID  baseMetalId,hf.MOMPARENTMATERIAL baseMetal,hf.MOMPARENTOUTSIDEDIAMETER baseMetalDiameter,hf.MOMPARENTWALLTHICKNESS   baseMetalThickness,hf.MOMGROOVETYPE groove,hf.MOMWELDINGMETHOD weldingMethod,hf.MOMWELDCODINGRANGE weldCodes,hf.MOMWELDINGNUMBER weldTotalNum,hf.MOMSUBCOMPONENTID sonMetalId,hf.MOMSUBMATERIAL sonMetal,hf.MOMSUBOUTSIDEDIAMETER sonMetalDiameter,hf.MOMSUBWALLTHICKNESS sonMetalThickness,hfmx.MOMWELDCODE weldCode,hfmx.id weldDetailId,hfmx.QCSYNCWELD qcSyncWeld,hfmx.MOMDATASTATE hasDeleted from DGMOMPTDGMOMGLLXHFB hf, DGMOMPTDGMOMGLLXHFMXB hfmx, DGMOMPTDGMOMFGMWELDTYPE fwt where hf.id = hfmx.PARENTID and hf.MOMWELDTYPEID = fwt.id and hf.MOMPARTORDERPLANID = '%s' and (hfmx.QCSYNCWELD is null or hfmx.QCSYNCWELD = '0')";
    private String deleteWeldQcTask = "delete from WeldQcTask.WeldQcTask where DISPATCHORDERID in (@doIds) and taskStatus = '11' and qcTaskType in (@qcTaskTypes)";

    private String deleteWeldQcTaskByDispatchOrderId = "delete from WeldQcTask.WeldQcTask where DISPATCHORDERID in (@doIds)";
    private String deleteProjectModeling = "delete from " + NameSpaceEnum.QcProjectModel + "." + NameSpaceEnum.QcProjectModel + " where id = @id";
    private String deleteQpmQptQt = "delete from " + NameSpaceEnum.QpmQptQt + "." + NameSpaceEnum.QpmQptQt + " where qcProjectModelId = @qcProjectModelId";
    private String deleteQpmDoQt = "delete from " + NameSpaceEnum.QpmDoQt + "." + NameSpaceEnum.QpmDoQt + " where qcProjectModelId = @qcProjectModelId";

    private String updateDispatchQc = "update " + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " set inspectionStandardsId = @inspectionStandardsId,FIRSTQCTEMPLATEID = @firstQcTemplateId,MUTUALQCTEMPLATEID = @mutualQcTemplateId,SELFQCTEMPLATEID = @selfQcTemplateId,SPECIALQCTEMPLATEID = @specialQcTemplateId,SPOTQCTEMPLATEID = @spotQcTemplateId where id in (@dispatchId) ";
    private String updateDispatchQcToNull = "update " + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " set FIRSTQCTEMPLATEID = '',MUTUALQCTEMPLATEID = '',SELFQCTEMPLATEID = '',SPECIALQCTEMPLATEID = '',SPOTQCTEMPLATEID = '' where id in (@dispatchIds) ";

    private String updatePartOrderQcProjectModel = "update " + NameSpaceEnum.DGMOMGLCLFSCGL + "." + NameSpaceEnum.DGMOMGLCLFSCGL + " set hasModelRelation = '1',QCPROJECTMODELID = @qcProjectModelId where id = @partOrderId ";

    //    private String queryDispatchOrderByPartOrderId = "select PROCESSNAME processName,QCPOINTTYPE qcPointType,PROCESSNO processCode,BATCHNO batchNo,COMPONENTDRAWINGNUMBER componentDrawingNumber,PROCESSSERIALNUMBER serialNumber,id dispatchOrderId  from " + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " where PARTORDERPLANID = @partOrderId and (HASDELETED = 0 or HASDELETED is null)  and PROCESSNAME is not null  and PROCESSNO is not null and QCPOINTTYPE is not null and QCPOINTTYPE != '9' ";
    private String queryDispatchOrderByPartOrderId = "select do.PROCESSNAME processName,do.QCPOINTTYPE qcPointType,do.PROCESSNO processCode,do.BATCHNO batchNo,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.PROCESSSERIALNUMBER    serialNumber,bzmx.MOMCODENUMBER    codeNumber,do.id                     dispatchOrderId from DGMOMPTDISPATCHORDER do left join DGMOMPTDGMOMGLHQYSCZXBHBZMX bzmx on do.BATCHCOMPONENTORDERID = bzmx.MOMCOMPONENTBATCHID and (bzmx.MOMDATASTATE is null or bzmx.MOMDATASTATE = '0') where PARTORDERPLANID = '217e6b14-2b93-4404-be4d-f608a7effaad'  and (HASDELETED = 0 or HASDELETED is null) and PROCESSNAME is not null and PROCESSNO is not null and QCPOINTTYPE is not null and QCPOINTTYPE != '9' ";

    private String queryFpisDetailByProcesstemplateId = "select distinct sp.MOMPROCESSNAME processName,sp.MOMPROCESSCODE processCode,sp.MOMCONTROLPOINT qcPointType,fpd.SERIALNUMBER serialNumber,fpd.QCSTANDARDID qcStandardId  from Fpis.Fpis fp,FpisDetail.FpisDetail fpd," + NameSpaceEnum.DgYjyStandardProcess + "." + NameSpaceEnum.DgYjyStandardProcess + " sp where fp.ID = fpd.FPISID and fpd.PROCESSID = sp.ID and fpd.PROCESSTEMPLATEID in (@processTemplateIds) and (sp.MOMDATASTATE = '0' or sp.MOMDATASTATE is null) and fp.FACSTANDARDID = @facStandardId";

    private String queryPointTemplateDetailByQcPointTemplateId = "select distinct sp.MOMPROCESSNAME processName,sp.MOMPROCESSCODE processCode,sp.MOMCONTROLPOINT qcPointType,qtd.SPOTQCTEMPLATEID spotQcTemplateId,qtd.SPECIALQCTEMPLATEID specialQcTemplateId,qtd.MUTUALQCTEMPLATEID mutualQcTemplateId,qtd.SELFQCTEMPLATEID selfQcTemplateId,qtd.FIRSTQCTEMPLATEID firstQcTemplateId   from QcTemplateDetail.QcTemplateDetail qtd , " + NameSpaceEnum.DgYjyStandardProcess + "." + NameSpaceEnum.DgYjyStandardProcess + " sp where qtd.PROCESSID = sp.ID and qtd.QCPOINTTEMPLATEID in (@qcPointTemplateIds) and (sp.MOMDATASTATE = '0' or sp.MOMDATASTATE is null)";
    private String querySamplingProportion = "select distinct pw.MOMWELDPROCESSES weldProcessId,pw.MOMORDERNUMBER sortNo,tswh.MOMFLAWDETECTIONRATIO tsSamplingProportion,tswh.MOMFLAWDETECTIONPROCEDURE flawProcessId,tswh.MOMTSMETHOD flawTypeId,fm.MOMTSMETHOD flawTypeName,tswh.MOMTSNODE flawNodeId,gn.MOMTSNODE flawNodeName,tsgz.MOMDEFAULTSAMPLINGRATIO tsmxSamplingProportion from " + NameSpaceEnum.DgYjyPartAndWeld + "." + NameSpaceEnum.DgYjyPartAndWeld + " pw left join " + NameSpaceEnum.DGMOMSampRatioWjTswh + "." + NameSpaceEnum.DGMOMSampRatioWjTswh + " tswh on pw.id = tswh.MOMPARTANDWELD left join " + NameSpaceEnum.DGMOMSamRatiTsgz + "." + NameSpaceEnum.DGMOMSamRatiTsgz + " tsgz on tswh.ID = tsgz.MOMSAMPRATIOWJTSWH left join DgMomFgmTSmethod.DgMomFgmTSmethod fm on tswh.MOMTSMETHOD = fm.ID left join DgMomFgmTSnode.DgMomFgmTSnode gn on tswh.MOMTSNODE = gn.ID where 1=1  and (pw.MOMDATASTATE is null or pw.MOMDATASTATE = 0) and (pw.MOMSTATE is null or pw.MOMSTATE = 0) and (tswh.MOMDATASTATE is null or tswh.MOMDATASTATE = 0) and (tsgz.MOMDATASTATE is null or tsgz.MOMDATASTATE = 0)" +
            "  and pw.MOMPARTTYPE = @partTypeId and pw.MOMWELDTYPE = @weldTypeId " +
            "  and tswh.NOWATERPRESSURE = @hasHydraulic " +
            "  and (tsgz.MOMWELDINGMETHOD is null or tsgz.MOMWELDINGMETHOD = @weldingMethod)" +
            "  and (tsgz.MOMGROOVEFORM is null or tsgz.MOMGROOVEFORM = @groove)" +
            "  and (tsgz.MomBaseMaterialName1 is null or tsgz.MomBaseMaterialName1 = @baseMetal)" +
            "  and (tsgz.MomBaseMaterialName2 is null or tsgz.MomBaseMaterialName2 = @sonMetal)" +
            "  and (tsgz.MOMDIAMETERLOWERLIMIT1 is null or tsgz.MOMDIAMETERLOWERLIMIT1 >= @baseMetalDiameter)" +
            "  and (tsgz.MOMDIAMETERUPPERLIMIT1 is null or tsgz.MOMDIAMETERUPPERLIMIT1 <= @baseMetalDiameter)" +
            "  and (tsgz.MOMDIAMETERLOWERLIMIT2 is null or tsgz.MOMDIAMETERLOWERLIMIT2 >= @sonMetalDiameter)" +
            "  and (tsgz.MOMDIAMETERUPPERLIMIT2 is null or tsgz.MOMDIAMETERUPPERLIMIT2 <= @sonMetalDiameter)" +
            " order by pw.MOMORDERNUMBER ";

    private String queryQcStandardBql = "select d.QCSTANDARDID standardId,d.QCSTANDARDNAME standardName from " + NameSpaceEnum.FPIS + "." + NameSpaceEnum.FPIS + " f,FpisDetail.FpisDetail d where f.id = d.FPISID " +
            " and f.FACSTANDARDID = @facStandardId" +
            " and f.PARTTYPEID = @partTypeId" +
            " and d.PROCESSID = @procedureId";

    @Override
    public List<ComponentGroupVo> queryComponentGroup(ComponentGroupParam componentGroupParam) {

        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String partOrderId = componentGroupParam.getPartOrderId();
                PartsOrder partsOrder = getById(partOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                });
                if (Objects.nonNull(partsOrder)) {
                    String momWorkshopld = partsOrder.getMomWorkshopld();

                    IEntityData gcgl = getById(momWorkshopld, NameSpaceEnum.GCJMSYMGCGL);
                    //102车间ID
                    if (Objects.nonNull(gcgl) && "102".equals((String) gcgl.getValue("MomFactoryShortName"))) {
                        String momJobNumber = partsOrder.getMomJobNumber();
                        String momPartsDrawingNumber = partsOrder.getMomPartsDrawingNumber();
                        String s = "update DGMOMPTDISPATCHORDER set QCPOINTTYPE = 1 where JOBNUMBER = '%s' and PARTSDRAWINGNUMBER = '%s' and PROCESSNO in ('S822011300', 'S821101300', 'S822011200', 'S821101200', 'S211011400', 'S211011302', 'S211011300', 'S211011200')";
                        String s1 = "update DGMOMPTDISPATCHORDER set QCPOINTTYPE = 0 where JOBNUMBER = '%s' and PARTSDRAWINGNUMBER = '%s' and PROCESSNO in ('S822251445', 'S822011350', 'S822251345', 'S822011340', 'S822401310', 'S822251245', 'S822011250', 'S822011240', 'S822401210', 'S822011220', 'S672151300', 'S672151200', 'S511011301', 'S511011300', 'S511011200', 'S811051302', 'S822801300', 'S811051300', 'S929011300', 'S929011200', 'S519001100')";
                        sqlExecute(String.format(s, momJobNumber, momPartsDrawingNumber));
                        sqlExecute(String.format(s1, momJobNumber, momPartsDrawingNumber));
                    }
                }
            }
        });

        return beginBefSession(new CallBackReturn<List<ComponentGroupVo>>() {
            @Override
            public List<ComponentGroupVo> execute() {
                String partOrderId = componentGroupParam.getPartOrderId();
                List<ComponentGroupVo> componentGroupVos = new ArrayList<>();
                String facStandardId = componentGroupParam.getFacStandardId();
                if (StringUtils.isEmpty(partOrderId)) {
                    throw new RuntimeException("partOrderId参数为空!");
                }
                List<ProcessTemplateAndQcPointTemplateId> ptqptIds = componentGroupParam.getPtqptIds();
                if (ptqptIds.isEmpty()) {
                    throw new RuntimeException("ptqptIds参数为空!");
                }
                List<String> processTemplateIds = ptqptIds.stream().map(ProcessTemplateAndQcPointTemplateId::getProcessTemplateId).collect(Collectors.toList());
                List<String> qcPointTemplateIds = ptqptIds.stream().map(ProcessTemplateAndQcPointTemplateId::getQcPointTemplateId).collect(Collectors.toList());
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
                //根据partOrderId查询派工单  派工单ID 工序编码 工序名称 质检点 工序序号
                String queryDispatchOrderByPartOrderId = "select do.PROCESSNAME processName,do.QCPOINTTYPE qcPointType,do.PROCESSNO processCode,do.BATCHNO batchNo,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.PROCESSSERIALNUMBER    serialNumber,bzmx.MOMCODENUMBER    codeNumber,do.id                     dispatchOrderId from DGMOMPTDISPATCHORDER do left join DGMOMPTDGMOMGLHQYSCZXBHBZMX bzmx on do.BATCHCOMPONENTORDERID = bzmx.MOMCOMPONENTBATCHID and (bzmx.MOMDATASTATE is null or bzmx.MOMDATASTATE = '0') where PARTORDERPLANID = '" + partOrderId + "'  and (HASDELETED = 0 or HASDELETED is null) and PROCESSNAME is not null and PROCESSNO is not null and QCPOINTTYPE is not null and QCPOINTTYPE != '9' ";
                List<QpmDoQtVo> dispatchOrders = sqlQuery(queryDispatchOrderByPartOrderId, new BaseConvertToList<QpmDoQtVo>() {
                });
                if (CollectionUtils.isEmpty(dispatchOrders)) {
                    throw new RuntimeException("派工单还未下发!");
                }

                dispatchOrders.stream().forEach(x -> {
                    if ("#1".equals(x.getBatchNo())) {
                        x.setBatchNo("1#");
                    }
                    if (StringUtils.isBlank(x.getBatchNo())) {
                        x.setBatchNo("1#");
                    }
                });
                //根据工序模板ID 查询制造标准关联那里 所有工序及工序绑定的检验标准   工序编码 工序名称 质检点  检验标准
                List<QpmDoQtVo> fpisDetails = getBqlExecuter().executeSelectStatement(queryFpisDetailByProcesstemplateId
                        , Arrays.asList(NameSpaceEnum.FPIS.getMetaId(), NameSpaceEnum.FPIS_DETAIL.getMetaId(), NameSpaceEnum.DgYjyStandardProcess.getMetaId())
                        , new BaseConvertToList<QpmDoQtVo>() {
                        }
                        , getBqlExecuter().makeInParam("processTemplateIds", processTemplateIds)
                        , getBqlExecuter().makeInParam("facStandardId", facStandardId)
                );

                //根据质检点模板ID 查其下所有工序及工序绑定的质检表单  工序编码 工序名称 质检点  各种质检表单ID
                List<QpmDoQtVo> qcPointTemplateDetails = getBqlExecuter().executeSelectStatement(queryPointTemplateDetailByQcPointTemplateId
                        , Arrays.asList(NameSpaceEnum.QC_POINT_TEMPLATE_DETAIL.getMetaId(), NameSpaceEnum.DgYjyStandardProcess.getMetaId())
                        , new BaseConvertToList<QpmDoQtVo>() {
                        }
                        , getBqlExecuter().makeInParam("qcPointTemplateIds", qcPointTemplateIds)
                );

                // Map<String, List<QpmDoQtVo>> componentGroup2List = dispatchOrders.stream().collect(Collectors.groupingBy(d -> d.getComponentDrawingNumber() + " " + d.getBatchNo()));
                Map<String, List<QpmDoQtVo>> componentGroup2List = handleQpmDoQtVos(dispatchOrders);
                // dispatchIds 不同批次号,逗号隔开, 批次号 1# - 100# , 流程号 - 连接
                componentGroup2List.forEach((k, v) -> {
                    ComponentGroupVo componentGroupVo = new ComponentGroupVo();
                    componentGroupVo.setComponentNameAndBatchNo(k);
                    componentGroupVo.setQpmDoQts(setQpmDoQtsIfMatch(v, fpisDetails, qcPointTemplateDetails));
                    componentGroupVos.add(componentGroupVo);
                });
                return componentGroupVos.stream().sorted(Comparator.comparing(ComponentGroupVo::getComponentNameAndBatchNo)).collect(Collectors.toList());
            }
        });
    }

    @Override
    public List<QcTaskDto> querySynchronizedWeldModel(WeldModelParam weldModelParam) {
        checkWeldModelParam(weldModelParam);
        return beginBefSession(new CallBackReturn<List<QcTaskDto>>() {
            @Override
            public List<QcTaskDto> execute() {
                //常规焊缝同步(非备料)
                Boolean isConventionalWeld = weldModelParam.getIsConventionalWeld();
                Boolean fixedWelding = weldModelParam.getFixedWelding();
                OptionType optionType = getBqlExecuter().getOptions().getOptionType();
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
                //查询 已同步的焊缝 + 未同步的焊缝
                List<QcTaskDto> qcTaskDtos = new ArrayList<>();
                //查询 已同步过得焊缝
                String partOrderName = weldModelParam.getPartOrderName();
                String partOrderId = weldModelParam.getPartOrderId();
                String hasHydraulic = weldModelParam.getHasHydraulic();
                PartType partType = new PartType();
                checkWeldModelParam(partOrderName, partOrderId, hasHydraulic, partType);
                String partTypeId = partType.getPartTypeId();
                String facStandardId = getFacStandardIdByPartOrderId(partOrderId);
                if (StringUtils.isEmpty(facStandardId)) {
                    throw new RuntimeException("通过partOrderId[" + partOrderId + "],查询不到制造标准!");
                }
                Set<String> allColumnNames = new HashSet<>();
                if (!isConventionalWeld && !fixedWelding) {
                    queryAndSetSynchronizedData(qcTaskDtos, partOrderId, allColumnNames);
                }
                List<QcTaskHf> qcTaskHfs = isConventionalWeld ? queryConventionalQcTaskHf(partOrderId, "", true) : queryQcTaskHf(partOrderId, fixedWelding);
                //未同步的焊缝
                syncAndUnSyncHandle(qcTaskDtos, qcTaskHfs, isConventionalWeld);
                //匹配未同步的焊缝抽检比例、工序
                setProceduresProportionsForNewWeldDetail(qcTaskDtos, partTypeId, hasHydraulic, allColumnNames, facStandardId);
                if (qcTaskDtos.isEmpty()) {
                    throw new RuntimeException("未查询到焊缝任务.");
                }
                boolean allProceduresProportionEmpty = qcTaskDtos.stream().allMatch(qcTaskDto -> CollectionUtils.isEmpty(qcTaskDto.getProceduresProportions()));
                if (allProceduresProportionEmpty) {
                    throw new RuntimeException("查询到所有焊缝任务未匹配到抽检比例.");
                }
                //匹配派工单、检验标准
                boolean anyMatchDispatchId = setDispatchIdAndStandardId(qcTaskDtos.stream().filter(q -> q.getDataStatus() == 2 || q.getDataStatus() == 1).collect(Collectors.toList()), facStandardId, partTypeId, partOrderId);
                if (!anyMatchDispatchId && qcTaskDtos.stream().filter(q -> q.getDataStatus() == 1).count() == 0) {
                    throw new RuntimeException("同步的焊缝的抽检比例配置,全未匹配到派工单;请检查派工单是否生成.");
                }

                //动态列：columnName 固定属性(交叉比较补填)  固定排序(columnName)
                dynamicColumnSorting(qcTaskDtos, allColumnNames);
                getBqlExecuter().getOptions().setOptionType(optionType);
                return qcTaskDtos.stream()
                        .sorted(Comparator.comparing((QcTaskDto dto) -> parseProcessSeq(dto.getProcessSeqNumber()), Comparator.nullsLast(Comparator.naturalOrder())).thenComparing(
                                dto -> parseWeldCodeRange(dto.getWeldCodes()),
                                Comparator.nullsLast(Comparator.comparingInt((int[] arr) -> arr[0])
                                        .thenComparingInt(arr -> arr[1]))
                        ))
                        .collect(Collectors.toList());
            }
        });
    }

    @Override
    public void synchronizedWeldModel104(String partsOrderPlanId) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                PartsOrder partsOrder = getById(partsOrderPlanId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                });
                if (partsOrder == null) {
                    throw new RuntimeException("通过部件订单id[" + partsOrderPlanId + "],查询不到部件订单数据.");
                }

                List<WeldModelingConfig104> weldModelingConfig104s = getManyByEntityFilter(
                        NameSpaceEnum.WeldModelingConfig,
                        getEntityFilter(Arrays.asList("partsOrderId"), Arrays.asList(partsOrderPlanId)),
                        new BaseConverter<WeldModelingConfig104>() {
                        }
                );
                if (CollectionUtils.isEmpty(weldModelingConfig104s)) {
                    throw new RuntimeException("通过部件订单id[" + partsOrderPlanId + "],查询不到焊缝配置数据.");
                }
                String delSourceWeldQcTaskSql = "delete from DGMOMPTWELDQCTASK where PARTORDERID = '" + partsOrderPlanId + "' and QCTASKTYPE = '1'";
                int i = sqlExecute(delSourceWeldQcTaskSql);
                logger.error("删除了条{}原任务数据.", i);
                List<PartsFlawTypeStandard> partsFlawTypeStandards = getManyByEntityFilter(
                        NameSpaceEnum.PartsFdStandard,
                        getEntityFilter(Arrays.asList("partsOrderId"), Arrays.asList(partsOrderPlanId)),
                        new BaseConverter<PartsFlawTypeStandard>() {
                        }
                );
                if (CollectionUtils.isEmpty(partsFlawTypeStandards)) {
                    throw new RuntimeException("还未配置检验标准.");
                }
                Map<String, String> flawType2StandardCode = partsFlawTypeStandards.stream().collect(Collectors.toMap(PartsFlawTypeStandard::getFlawType, PartsFlawTypeStandard::getStandardCode));
                for (WeldModelingConfig104 config : weldModelingConfig104s) {
                    String afterHt1DescJson = config.getAfterHt1DescJson();
                    String afterHt2DescJson = config.getAfterHt2DescJson();
                    String afterHt3DescJson = config.getAfterHt3DescJson();
                    String afterHt4DescJson = config.getAfterHt4DescJson();
                    String afterHt5DescJson = config.getAfterHt5DescJson();
                    String beforeHtDescJson = config.getBeforeHtDescJson();
                    String afterWpDescJson = config.getAfterWpDescJson();
                    if (StringUtils.isAllBlank(afterHt1DescJson
                            , afterHt2DescJson
                            , afterHt3DescJson
                            , afterHt4DescJson
                            , afterHt5DescJson
                            , beforeHtDescJson
                            , afterWpDescJson)) {
                        continue;
                    }
                    List<QcTask> toDbTasks = new ArrayList<>();
                    if (StringUtils.isNotBlank(afterHt1DescJson)) {
                        toDbTasks.addAll(createQcTaskByWeldModelConfig(afterHt1DescJson, config.getAfterHt1Desc(), "第一次热处理后"));
                    }

                    if (StringUtils.isNotBlank(afterHt2DescJson)) {
                        toDbTasks.addAll(createQcTaskByWeldModelConfig(afterHt2DescJson, config.getAfterHt2Desc(), "第二次热处理后"));
                    }

                    if (StringUtils.isNotBlank(afterHt3DescJson)) {
                        toDbTasks.addAll(createQcTaskByWeldModelConfig(afterHt3DescJson, config.getAfterHt3Desc(), "第三次热处理后"));
                    }

                    if (StringUtils.isNotBlank(afterHt4DescJson)) {
                        toDbTasks.addAll(createQcTaskByWeldModelConfig(afterHt4DescJson, config.getAfterHt4Desc(), "第四次热处理后"));
                    }

                    if (StringUtils.isNotBlank(afterHt5DescJson)) {
                        toDbTasks.addAll(createQcTaskByWeldModelConfig(afterHt5DescJson, config.getAfterHt5Desc(), "第五次热处理后"));
                    }
                    if (StringUtils.isNotBlank(beforeHtDescJson)) {
                        toDbTasks.addAll(createQcTaskByWeldModelConfig(beforeHtDescJson, config.getBeforeHtDesc(), "热处理前"));
                    }

                    if (StringUtils.isNotBlank(afterWpDescJson)) {
                        toDbTasks.addAll(createQcTaskByWeldModelConfig(afterWpDescJson, config.getAfterWpDesc(), "水压后"));
                    }

                    config.setPropertyQcTask(toDbTasks);

                    toDbTasks.forEach(toDbTask -> {
                        toDbTask.setJobNumber(partsOrder.getMomJobNumber());
                        toDbTask.setPartDrawingNumber(partsOrder.getMomPartsDrawingNumber());
                        toDbTask.setPartDrawingName(partsOrder.getMomPartsDrawingName());
                        toDbTask.setPartOrderId(partsOrder.getId());
                        toDbTask.setProjectName(partsOrder.getMomProjectName());
                        toDbTask.setMomWorkshopId(partsOrder.getMomWorkshopld());
                        toDbTask.setQcStandardName(flawType2StandardCode.get(toDbTask.getFlawType()));
                    });

                    if (CollectionUtils.isEmpty(toDbTasks)) {
                        continue;
                    }
                    batchSave(toDbTasks, NameSpaceEnum.WeldQcTask);
                }
                String sqlUpdateScglStatus = "update DGMOMPTDGMOMGLCLFSCGL set FINISHWELDTS = '1' where id = '" + partsOrderPlanId + "'";
                sqlExecute(sqlUpdateScglStatus);
            }
        });
    }

    @Override
    public List<PartsFlawTypeStandard> queryWeldModel104FlawTypeStandard(String partsOrderPlanId) {
        return beginBefSession(new CallBackReturn<List<PartsFlawTypeStandard>>() {
            @Override
            public List<PartsFlawTypeStandard> execute() {
                List<PartsFlawTypeStandard> partsFlawTypeStandards = getManyByEntityFilter(
                        NameSpaceEnum.PartsFdStandard,
                        getEntityFilter(Arrays.asList("partsOrderId"), Arrays.asList(partsOrderPlanId)),
                        new BaseConverter<PartsFlawTypeStandard>() {
                        }
                );

                if (!CollectionUtils.isEmpty(partsFlawTypeStandards)) {
                    return partsFlawTypeStandards;
                }

                List<WeldModelingConfig104> weldModelingConfig104s = getManyByEntityFilter(
                        NameSpaceEnum.WeldModelingConfig,
                        getEntityFilter(Arrays.asList("partsOrderId"), Arrays.asList(partsOrderPlanId)),
                        new BaseConverter<WeldModelingConfig104>() {
                        }
                );
                if (!CollectionUtils.isEmpty(weldModelingConfig104s)) {
                    partsFlawTypeStandards = new ArrayList<>();
                    Set<String> allFlawTypes = weldModelingConfig104s.stream()
                            .filter(Objects::nonNull)
                            .flatMap(config -> Stream.of(
                                    config.getAfterHt1Desc(),
                                    config.getAfterHt2Desc(),
                                    config.getAfterHt3Desc(),
                                    config.getAfterHt4Desc(),
                                    config.getAfterHt5Desc(),
                                    config.getBeforeHtDesc(),
                                    config.getAfterWpDesc()
                            ))
                            .filter(StringUtils::isNotBlank) // 2. 过滤掉 null 属性和空白符
                            .map(DetectionItem::parseLineBoth)
                            .filter(Objects::nonNull) // 3. 防止 parseLine 返回 null 导致下一步报错
                            .flatMap(Collection::stream) // 4. 扁平化 List<DetectionItem>
                            .map(DetectionItem::getName) // 5. 提取名称
                            .filter(StringUtils::isNotBlank) // 可选：确保名字不为空
                            .collect(Collectors.toSet());
                    for (String flawType : allFlawTypes) {
                        PartsFlawTypeStandard partsFlawTypeStandard = new PartsFlawTypeStandard();
                        partsFlawTypeStandard.setFlawType(flawType);
                        partsFlawTypeStandard.setPartsOrderId(partsOrderPlanId);
                        partsFlawTypeStandards.add(partsFlawTypeStandard);
                    }
                }


                return partsFlawTypeStandards;
            }
        });
    }

    @Override
    public void saveFlawTypeStandard(List<PartsFlawTypeStandard> partsFlawTypeStandards) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<PartsFlawTypeStandard> allPartsFlawTypeStandards = new ArrayList<>();
                if (!partsFlawTypeStandards.isEmpty()) {
                    PartsFlawTypeStandard partsFlawTypeStandard = partsFlawTypeStandards.get(0);
                    String partsOrderId = partsFlawTypeStandard.getPartsOrderId();
                    PartsOrder partsOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                    });
                    List<PartsOrder> allPlanOrders = getAllPlanOrdersByJobNumber(partsOrder.getMomJobNumber());
                    String ids = allPlanOrders.stream().map(x -> "'" + x.getId() + "'").collect(Collectors.joining(","));
                    String delSql = "delete from DGMOMPTPARTSFDSTANDARD where PARTSORDERID in (%s)";
                    sqlExecute(String.format(delSql, ids));
                    for (PartsOrder allPlanOrder : allPlanOrders) {
                        for (PartsFlawTypeStandard flawTypeStandard : partsFlawTypeStandards) {
                            PartsFlawTypeStandard pfys = new PartsFlawTypeStandard();
                            BeanUtils.copyProperties(flawTypeStandard, pfys);
                            pfys.setPartsOrderId(allPlanOrder.getId());
                            allPartsFlawTypeStandards.add(pfys);
                        }
                    }
                    batchSave(allPartsFlawTypeStandards, NameSpaceEnum.PartsFdStandard);
                    /* else {
                        String sql = "update  DGMOMPTPartsFdStandard set flawType = '%s',standardCode = '%s' where partsOrderId = '%s' AND flawType = '%s'";
                        for (PartsOrder allPlanOrder : allPlanOrders) {
                            for (PartsFlawTypeStandard flawTypeStandard : partsFlawTypeStandards) {
                                sqlExecute(String.format(sql, flawTypeStandard.getFlawType(), flawTypeStandard.getStandardCode(), allPlanOrder.getId(), flawTypeStandard.getFlawType()));
                            }
                        }
                    }*/
                }

            }
        });
    }

    @Override
    public List<Weld104DispatchQcVo> queryWeld104DispatchQcVo(Weld104DispatchQcQo weld104DispatchQcQo) {
        return beginBefSession(new CallBackReturn<List<Weld104DispatchQcVo>>() {
            @Override
            public List<Weld104DispatchQcVo> execute() {
                String sql = "select do.PLANSTATUS104 planStatus,wc.BEFOREHTDESC beforeHtDesc,wc.AFTERHT1DESC afterHt1Desc,wc.AFTERHT2DESC afterHt2Desc,wc.AFTERHT3DESC afterHt3Desc,wc.AFTERHT4DESC afterHt4Desc,wc.AFTERHT5DESC afterHt5Desc,wc.AFTERWPDESC afterWpDesc,do.ROUTINGDETAILID routingDetailId,mx.MOMFILENUMBERS momFileNumbers, do.PROCESSSERIALNUMBER processSerialnumber, do.id dispatchOrderId, do.WELDNO weldNo, do.COMPONENTDRAWINGNUMBER componentDrawingNumber, do.COMPONENTDRAWINGNAME componentDrawingName, do.PROCESSNAME processName, do.PROCESSNO processNo,PARTORDERPLANID partOrderPlanId,wc.id weldModelConfigId from DGMOMPTDISPATCHORDER do, DGMOMPTDGFGMPROCESSROUTEMX mx, DGMOMPTWELDMODELINGCONFIG wc where do.ROUTINGDETAILID = mx.id and do.WELDNO is not null and do.ROUTINGDETAILID is not null and do.PARTORDERPLANID = wc.PARTSORDERID and do.WELDNO = wc.WELDNO and do.HASDELETED = '0'";

                String weldNo = weld104DispatchQcQo.getWeldNo();
                String projectName = weld104DispatchQcQo.getProjectName();
                String jobNumber = weld104DispatchQcQo.getJobNumber();
                String partDrawingName = weld104DispatchQcQo.getPartDrawingName();
                String componentDrawingName = weld104DispatchQcQo.getComponentDrawingName();
                String componentDrawingNumber = weld104DispatchQcQo.getComponentDrawingNumber();
                String partDrawingNumber = weld104DispatchQcQo.getPartDrawingNumber();
                if (StringUtils.isAllBlank(jobNumber, partDrawingNumber)) {
                    throw new RuntimeException("请输入工号、部件图号.");
                }
                if (StringUtils.isNotBlank(weldNo)) {
                    sql += " and do.WELDNO = '" + weldNo + "' ";
                }
                if (StringUtils.isNotBlank(projectName)) {
                    sql += " and do.PROJECTNAME = '" + projectName + "' ";
                }
                if (StringUtils.isNotBlank(jobNumber)) {
                    sql += " and do.JOBNUMBER = '" + jobNumber + "' ";
                }
                if (StringUtils.isNotBlank(partDrawingName)) {
                    sql += " and do.PARTSDRAWINGNAME = '" + partDrawingName + "' ";
                }
                if (StringUtils.isNotBlank(componentDrawingName)) {
                    sql += " and do.COMPONENTDRAWINGNAME = '" + componentDrawingName + "' ";
                }
                if (StringUtils.isNotBlank(componentDrawingNumber)) {
                    sql += " and do.componentDrawingNumber = '" + componentDrawingNumber + "' ";
                }
                if (StringUtils.isNotBlank(partDrawingNumber)) {
                    sql += " and do.PARTSDRAWINGNUMBER = '" + partDrawingNumber + "' ";
                }

                List<Weld104DispatchQcVo> weld104DispatchQcVos = sqlQuery(sql, new BaseConvertToList<Weld104DispatchQcVo>() {
                });

                if (!CollectionUtils.isEmpty(weld104DispatchQcVos)) {
                    for (Weld104DispatchQcVo weld104DispatchQcVo : weld104DispatchQcVos) {
                        String beforeHtDesc = weld104DispatchQcVo.getBeforeHtDesc();
                        String afterHt1Desc = weld104DispatchQcVo.getAfterHt1Desc();
                        String afterHt2Desc = weld104DispatchQcVo.getAfterHt2Desc();
                        String afterHt3Desc = weld104DispatchQcVo.getAfterHt3Desc();
                        String afterHt4Desc = weld104DispatchQcVo.getAfterHt4Desc();
                        String afterHt5Desc = weld104DispatchQcVo.getAfterHt5Desc();
                        String afterWpDesc = weld104DispatchQcVo.getAfterWpDesc();
                        if (StringUtils.isAllEmpty(beforeHtDesc, afterHt1Desc, afterHt2Desc, afterHt3Desc, afterHt4Desc, afterHt5Desc, afterWpDesc)) {
                            logger.error("请确认104探伤委托比例是否配置,焊缝编码:{}.", weld104DispatchQcVo.getWeldNo());
                            continue;
                        }
                        String partOrderPlanId = weld104DispatchQcVo.getPartOrderPlanId();
                        String processSerialnumber = weld104DispatchQcVo.getProcessSerialnumber();
                        String drawingNumber = weld104DispatchQcVo.getComponentDrawingNumber();
                        String routingDetailId = weld104DispatchQcVo.getRoutingDetailId();
                        String doSql = "select PROCESSNO processNo,PROCESSSERIALNUMBER processSerialnumber,PROCESSNAME processName,id dispatchOrderId from DGMOMPTDISPATCHORDER where PARTORDERPLANID = '" + partOrderPlanId + "' and COMPONENTDRAWINGNUMBER = '" + drawingNumber + "' and MOMGZ like '%探伤%' and to_number(nvl(PROCESSSERIALNUMBER,0)) > '" + processSerialnumber + "' order by PROCESSSERIALNUMBER";

                        List<Weld104DispatchQcDetailSubVo> weld104DispatchQcDetailSubVos = buildSubDispatchOrders(doSql);
                        if (weld104DispatchQcDetailSubVos.isEmpty()) {
                            continue;
                        }
                        if (StringUtils.isNotBlank(beforeHtDesc)) {
                            buildDetails(weld104DispatchQcVo, beforeHtDesc, "热处理前", weld104DispatchQcDetailSubVos);
                        }
                        if (StringUtils.isNotBlank(afterHt1Desc)) {
                            buildDetails(weld104DispatchQcVo, afterHt1Desc, "第一次热处理后", weld104DispatchQcDetailSubVos);
                        }
                        if (StringUtils.isNotBlank(afterHt2Desc)) {
                            buildDetails(weld104DispatchQcVo, afterHt2Desc, "第二次热处理后", weld104DispatchQcDetailSubVos);
                        }
                        if (StringUtils.isNotBlank(afterHt3Desc)) {
                            buildDetails(weld104DispatchQcVo, afterHt3Desc, "第三次热处理后", weld104DispatchQcDetailSubVos);
                        }
                        if (StringUtils.isNotBlank(afterHt4Desc)) {
                            buildDetails(weld104DispatchQcVo, afterHt4Desc, "第四次热处理后", weld104DispatchQcDetailSubVos);
                        }
                        if (StringUtils.isNotBlank(afterHt5Desc)) {
                            buildDetails(weld104DispatchQcVo, afterHt5Desc, "第五次热处理后", weld104DispatchQcDetailSubVos);
                        }
                        if (StringUtils.isNotBlank(afterWpDesc)) {
                            buildDetails(weld104DispatchQcVo, afterWpDesc, "水压后", weld104DispatchQcDetailSubVos);
                        }
                    }
                }
                return weld104DispatchQcVos;
            }
        });
    }

    @Override
    public void saveWeld104DispatchQc(List<Weld104DispatchQcDto> weld104DispatchQcDtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (weld104DispatchQcDtos.stream().anyMatch(x -> StringUtils.isAnyEmpty(x.getDispatchOrderId(), x.getWeldModelConfigId(), x.getPartOrderPlanId()) || CollectionUtils.isEmpty(x.getSubDispatchOrders()))) {
                    throw new RuntimeException("参数异常.");
                }
                List<QcTask> allQcTasks = new ArrayList<>();
                Weld104DispatchQcDto wdd = weld104DispatchQcDtos.get(0);
                String partOrderPlanId = wdd.getPartOrderPlanId();

                WeldTaskPlan104 weldTaskPlan104 = new WeldTaskPlan104();
                weldTaskPlan104.setPlanDate(new Date());
                weldTaskPlan104.setPlanPerson(getUserNamesByIds(Arrays.asList(CAFContext.current.getUserId())));
                weldTaskPlan104.setPartsOrderId(partOrderPlanId);
                save(weldTaskPlan104, NameSpaceEnum.WeldTaskPlan104);

                PartsOrder partsOrder = getById(partOrderPlanId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                });
                if (partsOrder == null) {
                    throw new RuntimeException("通过部件订单id[" + partOrderPlanId + "],查询无部件订单数据.");
                }

                for (Weld104DispatchQcDto weld104DispatchQcDto : weld104DispatchQcDtos) {
                    List<Weld104DispatchQcDetailSubDto> subDispatchOrders = weld104DispatchQcDto.getSubDispatchOrders();
                    if (CollectionUtils.isEmpty(subDispatchOrders)) {
                        throw new RuntimeException("参数异常.");
                    }
                    String dispatchOrderId = weld104DispatchQcDto.getDispatchOrderId();
                    String weldModelConfigId = weld104DispatchQcDto.getWeldModelConfigId();
                    WeldModelingConfig104 weldModelingConfig104 = getById(weldModelConfigId, NameSpaceEnum.WeldModelingConfig, new BaseConverter<WeldModelingConfig104>() {
                    });
                    if (Objects.isNull(weldModelingConfig104)) {
                        throw new RuntimeException("通过探伤比例配置id[" + weldModelConfigId + "],查无焊缝建模比例配置信息,请先确认是否已配置.");
                    }

                    List<QcTask> qcTasks = buildQcTask(subDispatchOrders);
                    weldModelingConfig104.setPropertyQcTask(qcTasks);
                    qcTasks.forEach(x -> {
                        x.setJobNumber(partsOrder.getMomJobNumber());
                        x.setProjectName(partsOrder.getMomProjectName());
                        x.setPartDrawingNumber(partsOrder.getMomPartsDrawingNumber());
                        x.setPartDrawingName(partsOrder.getMomPartsDrawingName());
                        x.setMomWorkshopId(partsOrder.getMomWorkshopld());
                        x.setPartOrderId(partsOrder.getId());
                        x.setWeldPlanId104(weldTaskPlan104.getId());
                    });
                    allQcTasks.addAll(qcTasks);

                    String updispatchordersql = "UPDATE DGMOMPTDISPATCHORDER d set d.PLANSTATUS104 = '1' where d.id = '" + dispatchOrderId + "'";
                    int i = sqlExecute(updispatchordersql);
                    logger.error("更新派工单数：{}", i);
                }

                logger.error("待生成任务数量：{}", allQcTasks.size());

                List<QcTask> toDbQcTasks = new ArrayList<>();
                for (QcTask qcTask : allQcTasks) {
                    String weldDetailId = qcTask.getWeldDetailId();
                    String flawNode = qcTask.getFlawNode();
                    String flawType = qcTask.getFlawType();
                    String dispatchOrderId = qcTask.getDispatchOrderId();
                    String partOrderId = qcTask.getPartOrderId();
                    List<IEntityData> weldQcTasksFromDb = getManyByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("weldDetailId", "flawNode", "flawType", "dispatchOrderId", "partOrderId"), Arrays.asList(weldDetailId, flawNode, flawType, dispatchOrderId, partOrderId)));
                    if (!CollectionUtils.isEmpty(weldQcTasksFromDb)) {
                        logger.error("该部件订单id:{},派工单id:{},焊缝明细id:{},探伤节点:{},探伤方式:{},已生成质检任务.", partOrderId, dispatchOrderId, weldDetailId, flawNode, flawType);
                        continue;
                    }
                    toDbQcTasks.add(qcTask);
                }

                batchSave(toDbQcTasks, NameSpaceEnum.WeldQcTask);
                logger.error("实际生成任务数量：{}", toDbQcTasks.size());
            }
        });
    }

    private List<QcTask> buildQcTask(List<Weld104DispatchQcDetailSubDto> subDispatchOrders) {
        List<QcTask> r = new ArrayList<>();
        for (Weld104DispatchQcDetailSubDto subDispatchOrder : subDispatchOrders) {
            QcTask qcTask = new QcTask();
            qcTask.setFlawType(subDispatchOrder.getFlawType());
            qcTask.setFlawNode(subDispatchOrder.getFlawNode());
            qcTask.setDispatchOrderId(subDispatchOrder.getDispatchOrderId());
            qcTask.setSamplingProportion(subDispatchOrder.getSamplingProportion());
            r.add(qcTask);
        }
        return r;
    }

    public void buildDetails(Weld104DispatchQcVo weld104DispatchQcVo, String percentDesc, String nodeName, List<Weld104DispatchQcDetailSubVo> weld104DispatchQcDetailSubVos) {
        List<DetectionItem> detectionItems = DetectionItem.parseLine(percentDesc);
        List<Weld104DispatchQcDetailVo> weld104DispatchQcDetailVos = new ArrayList<>();
        for (DetectionItem detectionItem : detectionItems) {
            String name = detectionItem.getName();
            int percent = detectionItem.getPercent();
            if (percent > 0) {
                Weld104DispatchQcDetailVo wdqdv = new Weld104DispatchQcDetailVo();
                wdqdv.setFlawNode(nodeName);
                wdqdv.setFlawType(name);
                wdqdv.setSamplingProportion(percent);
                if (!weld104DispatchQcDetailSubVos.isEmpty()) {
                    wdqdv.setSubDispatchOrders(weld104DispatchQcDetailSubVos.stream()
                            .sorted(Comparator
                                    // 1️⃣ 包含 name 的排在前面
                                    .comparing((Weld104DispatchQcDetailSubVo vo) -> !vo.getProcessName().contains(name))
                                    // 2️⃣ 如果都包含或都不包含，则按 processSerialnumber 升序排序
                                    .thenComparing(vo -> vo.getProcessSerialnumber() == null ? Integer.MAX_VALUE : Integer.parseInt(vo.getProcessSerialnumber()))
                            )
                            .collect(Collectors.toList()));
                }
                weld104DispatchQcDetailVos.add(wdqdv);
            }
        }
        List<Weld104DispatchQcDetailVo> weldNodeTypes = weld104DispatchQcVo.getWeldNodeTypes();
        if (CollectionUtils.isEmpty(weldNodeTypes)) {
            weldNodeTypes = new ArrayList<>();
        }
        weldNodeTypes.addAll(weld104DispatchQcDetailVos);
        weld104DispatchQcVo.setWeldNodeTypes(weldNodeTypes);
    }

    private List<Weld104DispatchQcDetailSubVo> buildSubDispatchOrders(String sql) {
        List<Weld104DispatchQcDetailSubVo> weld104DispatchQcDetailSubVos = sqlQuery(sql, new BaseConvertToList<Weld104DispatchQcDetailSubVo>() {
        });
        return weld104DispatchQcDetailSubVos;
    }

    // 解析 processSeqNumber: "11#" -> 11
    private static Integer parseProcessSeq(String seq) {
        if (seq == null || seq.isEmpty()) return Integer.MAX_VALUE;
        return Arrays.stream(seq.split(","))
                .map(s -> s.replaceAll("[^0-9]", ""))
                .filter(s -> !s.isEmpty())
                .mapToInt(Integer::parseInt)
                .min()
                .orElse(Integer.MAX_VALUE);
    }

    // 焊缝号: "K1-K2" -> [1,2], "K5" -> [5,5]
    private static int[] parseWeldCodeRange(String code) {
        if (code == null || code.isEmpty()) return new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        String[] parts = code.split("-");
        int start = Integer.parseInt(parts[0].replaceAll("[^0-9]", ""));
        int end = (parts.length > 1) ? Integer.parseInt(parts[1].replaceAll("[^0-9]", "")) : start;
        return new int[]{start, end};
    }

    @Override
    public Boolean alreadyModeled(String partsOrderId, String qcTaskType) {
        return beginBefSession(new CallBackReturn<Boolean>() {
            @Override
            public Boolean execute() {
                String sql = "select count(*) as total from DGMOMPTWELDQCTASK o where o.PARTORDERID = '" + partsOrderId + "' and o.QCTASKTYPE = '" + qcTaskType + "'";
                Object o = sqlQuery(sql);
                return Objects.nonNull(o) && new BigDecimal(o.toString()).intValue() > 0;
            }
        });
    }

    public List<QcTaskHf> queryConventionalQcTaskHf(String partOrderId, String weldId, boolean query) {
        IEntityData orderIEntityData = getOrderIEntityData(partOrderId);
        String workShopShortName = getWorkShopShortName(partOrderId);
        String partsDrawingNumber = (String) orderIEntityData.getValue("momPartsDrawingNumber");
        String maxBbSql = "select max(SSBJBB) maxBb from DGMOMPTSYNCWELDING where LJQDTH = '" + partsDrawingNumber + "'";
        Object o = sqlQuery(maxBbSql);
        if (Objects.isNull(o)) {
            throw new RuntimeException("未查询到常规焊缝任务.");
        }
        String maxBb = (String) o;
        String sql = "SELECT dhfmx.BASEMETAL1NAME pDrawingName,dhfmx.BASEMETAL2NAME sDrawingName,dhfmx.ID weldId,dhfmx.WPSNUMBER weldingMethod, wt.id weldTypeId, dhfmx.hflx weldTypeName, dhfmx.hfbm weldCode, dhfmx.hfbm weldCodes, to_number(dhfmx.WELDINGNUMBER)  weldTotalNum, dhfmx.BASEMETAL1GRADE baseMetal, comp1.DIAMETER baseMetalDiameter, comp1.WALLTHICK baseMetalThickness,dhfmx.BASEMETAL2GRADES sonMetal, comp2.DIAMETER sonMetalDiameter, comp2.WALLTHICK sonMetalThickness,dhfmx.PARENTDRAWING2 sDrawingNumber,%s FROM DGMOMPTSYNCWELDING dhf LEFT JOIN DGMOMPTSYNCWELDINGDETAIL dhfmx ON dhfmx.idoftheprimarytable = dhf.id left join DGMOMPTDGFGMCOMPONENT comp1 on dhf.SSBJGUID = comp1.SSBJGUID and dhfmx.WELDBASEMETAL1 = comp1.SEQNO left join DGMOMPTDGFGMCOMPONENT comp2 on dhf.SSBJGUID = comp2.SSBJGUID and dhfmx.WELDBASEMETAL2 = comp2.SEQNO left join DGMOMPTDGMOMFGMWELDTYPE wt on dhfmx.hflx = wt.MOMWELDTYPENAME WHERE dhf.SSBJBB = '" + maxBb + "' and dhf.LJQDTH = '" + partsDrawingNumber + "' and wt.MOMDATASTATE = '0' and (comp1.ISDELETE = '0' or comp1.ISDELETE is null) and (comp2.ISDELETE = '0' or comp2.ISDELETE is null) and dhfmx.MATERIAL1SPEC is not null  ";
        if (StringUtils.isNotBlank(weldId)) {
            sql += " and dhfmx.id = '" + weldId + "' ";
        }
        if ("101".equals(workShopShortName) || "201".equals(workShopShortName)) {
            sql += " and dhfmx.hflx <> '环缝' ";
            sql += " and dhfmx.hflx <> '焊缝类型' ";
            sql += " and dhfmx.hflx <> '端盖环缝' ";
            sql += " and dhfmx.GXTYPE in ('非标准焊接工序','标准焊接工序') ";
        }
        sql += " order by dhfmx.hfbm, dhfmx.WELDBASEMETAL1, dhfmx.WELDBASEMETAL2 ";
        List<QcTaskHf> qcTaskHfs = sqlQuery(String.format(sql, query ? "dhfmx.PARTCADCODE pDrawingNumber" : "dhfmx.PARENTDRAWING1 pDrawingNumber"), new BaseConvertToList<QcTaskHf>() {
        });
        if (qcTaskHfs.isEmpty()) {
            throw new RuntimeException("未查询到常规焊缝任务.");
        }
        for (QcTaskHf qcTaskHf : qcTaskHfs) {
            String wi = qcTaskHf.getWeldId();
            IEntityData syncWeldDetailEd = getById(wi, NameSpaceEnum.SyncWeldingDetail);
            Object oMaterial1spec = syncWeldDetailEd.getValue("material1spec");
            Object oMaterial2spec = syncWeldDetailEd.getValue("material2spec");
            if (Objects.nonNull(oMaterial1spec)) {
                String material1spec = (String) oMaterial1spec;
                parseAndSetBaseMetal(qcTaskHf, material1spec, true);
            }
            if (Objects.nonNull(oMaterial2spec)) {
                String material2spec = (String) oMaterial2spec;
                parseAndSetBaseMetal(qcTaskHf, material2spec, false);
            }
            /*String material1spec = (String)syncWeldDetailEd.getValue("material1spec");
            String material2spec = (String)syncWeldDetailEd.getValue("material2spec");*/


            String pDrawingNumber = qcTaskHf.getPDrawingNumber();
            List<WeldSeqNumber> weldSeqNumbers = sqlQuery(String.format(getcodeNumbersql, partOrderId, pDrawingNumber), new BaseConvertToList<WeldSeqNumber>() {
            });
            String pn = weldSeqNumbers.stream().map(WeldSeqNumber::getSeqNumber).collect(Collectors.joining(","));
            qcTaskHf.setProcessSeqNumber(pn);
            qcTaskHf.setAssemblyBatchNo(pn);
        }
        return qcTaskHfs;
    }

    @Override
    public void synchronizedSaveWeldModel(SyncSaveQcTaskDto syncSaveQcTaskDto) {
        CompletableFuture future = CompletableFuture.supplyAsync(() -> {
            try {
                syncTransaction(new CallBack() {
                    @Override
                    public void execute() {
                        //常规焊缝同步(非备料)
                        Boolean isConventionalWeld = syncSaveQcTaskDto.getIsConventionalWeld();
                        Boolean fixedWelding = syncSaveQcTaskDto.getFixedWelding();
                        String partOrderId = syncSaveQcTaskDto.getPartOrderId();
                        String hasHydraulic = syncSaveQcTaskDto.getHasHydraulic();
                        List<QcTaskDto> qcTaskData = syncSaveQcTaskDto.getQcTaskData();
                        checkExistById(partOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                        String workShopShortName = getWorkShopShortName(partOrderId);
                        if (StringUtils.isEmpty(hasHydraulic) || ("0".equals(hasHydraulic) && "1".equals(hasHydraulic))) {
                            throw new RuntimeException("参数hasHydraulic有误!");
                        }
                        if (CollectionUtils.isEmpty(qcTaskData)) {
                            throw new RuntimeException("参数qcTaskData有误!");
                        }
                        for (QcTaskDto qcTaskDatum : qcTaskData) {
                            checkQcTaskDtoParam(qcTaskDatum);
                            List<DynamicColumnFlawData> flawDatas = qcTaskDatum.getFlawDatas();
                            if (CollectionUtils.isEmpty(flawDatas)) {
                                throw new RuntimeException("参数flawDatas为空!");
                            }
                            String weldId = qcTaskDatum.getWeldId();
                            String sqlTotal = "select count(hfmx.id) total from DGMOMPTDGMOMGLLXHFB hf, DGMOMPTDGMOMGLLXHFMXB hfmx where hf.id = hfmx.PARENTID and hf.id = '" + weldId + "' and (hfmx.QCSYNCWELD = '1')";
                            if (sqlExecuteCount(sqlTotal) > 0) {
                                continue;
                            }
                            //焊缝已删除,则删除质检任务
                            if (isConventionalWeld) {
                                deleteAllQcTask(partOrderId, weldId);
                            } else {
                                deleteQcTask(partOrderId, weldId);
                            }
                            //动态列转换
                            List<ProceduresProportion> proceduresProportions = buildProceduresProportion(flawDatas);
                            //补充工序名称、检验标准名称
                            setNameByIdForProceduresProportion(proceduresProportions);
                            //新增、更新探伤任务
                            handleQcTask(isConventionalWeld, fixedWelding, workShopShortName, partOrderId, proceduresProportions, qcTaskDatum);

                            //更新焊缝明细表同步状态状态
                            if (!isConventionalWeld || !fixedWelding) {
                                updateWeldDetail(partOrderId, weldId);
                            }
                        }
                        if (!isConventionalWeld && !fixedWelding) {
                            //更新部件订单
                            updatePartPlanOrder(partOrderId, hasHydraulic);
                        }

                    }
                });
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return true;
        }).whenComplete((v, e) -> {
            if (e == null) {
                logger.info(v.toString());
            } else {
                logger.error("焊缝质检任务生成异常: " + e.getMessage());
            }
        });

    }

    public void deleteAllQcTask(String partOrderId, String weldId) {
        String sql = "delete from DGMOMPTWELDQCTASK o  where o.PARTORDERID = '" + partOrderId + "' and o.QCTASKTYPE = '8' and o.WELDID = '" + weldId + "'";
        int i = sqlExecute(sql);
        logger.error("删除已有探伤任务数：{}", i);
    }

    public void deleteAllQcTask(String partOrderId) {
        String sql = "delete from DGMOMPTWELDQCTASK o  where o.PARTORDERID = '" + partOrderId + "' and o.QCTASKTYPE = '9' ";
        int i = sqlExecute(sql);
        logger.error("删除已有探伤任务数：{}", i);
    }

    public void deleteAllQcTask103(String partOrderId) {
        String sql = "delete from DGMOMPTWELDQCTASK o  where o.TASKSTATUS = '2' and o.PARTORDERID = '" + partOrderId + "' and o.QCTASKTYPE = '9' ";
        int i = sqlExecute(sql);
        logger.error("删除已有探伤任务数：{}", i);
    }

    @Override
    public void generateWeldTask(List<CreateWeldTask> createWeldTasks) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                logger.error("104焊缝质检任务生成开始");

                for (CreateWeldTask createWeldTask : createWeldTasks) {
                    String weldDetailId = createWeldTask.getWeldDetailId();

                    WeldModelingConfig104 weldModelingConfig104 = getOneByEntityFilter(NameSpaceEnum.WeldModelingConfig, getEntityFilter(Arrays.asList("weldDetailId"), Arrays.asList(weldDetailId)), new BaseConverter<WeldModelingConfig104>() {
                    });
                    if (Objects.isNull(weldModelingConfig104)) {
                        throw new RuntimeException("通过焊缝工序id[" + weldDetailId + "],查无焊缝建模比例配置信息,请先确认是否已配置.");
                    }

                    String weldNodeName = createWeldTask.getWeldNodeName();
                    String samplingProportion = createWeldTask.getSamplingProportion();
                    if (StringUtils.isAnyBlank(weldDetailId, weldNodeName, samplingProportion)) {
                        throw new RuntimeException("参数异常：探伤节点、比例描述、焊缝工序id不能为空.");
                    }
                    if (samplingProportion.contains(",")) {
                        throw new RuntimeException("参数异常,比例描述:" + samplingProportion);
                    }
                    if (!nodeDesc.contains(weldNodeName)) {
                        throw new RuntimeException("参数异常：探伤节点[" + weldNodeName + "]有误,正确参数：" + nodeDesc.stream().collect(Collectors.joining(",")));
                    }


                    List<DetectionItem> detectionItems = DetectionItem.parseLine(samplingProportion);
                    if (CollectionUtils.isEmpty(detectionItems)) {
                        throw new RuntimeException("参数异常,比例描述:" + samplingProportion);
                    }

                    List<QcTask> qcTasks = new ArrayList<>();
                    for (DetectionItem detectionItem : detectionItems) {
                        String name = detectionItem.getName();
                        int percent = detectionItem.getPercent();
                        IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momRemark", "momDataState"), Arrays.asList(name, "0")));
                        oneByEntityFilter = oneByEntityFilter == null ? getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momTsMethod", "momDataState"), Arrays.asList(name, "0"))) : oneByEntityFilter;
                        if (oneByEntityFilter == null) {
                            throw new RuntimeException("请先确认探伤方式维护是否已添加:" + name);
                        }
                        String momTsMethod = (String) oneByEntityFilter.getValue("momTsMethod");
                        if (percent > 0) {
                            String realNodeName = "";
                            String remark = "";
                            switch (weldNodeName) {
                                case "beforeHtDesc":
                                    realNodeName = "热处理前";
                                    break;
                                case "afterHt1Desc":
                                    realNodeName = "热处理后";
                                    remark = "1";
                                    break;
                                case "afterHt2Desc":
                                    realNodeName = "热处理后";
                                    remark = "2";
                                    break;
                                case "afterHt3Desc":
                                    realNodeName = "热处理后";
                                    remark = "3";
                                    break;
                                case "afterHt4Desc":
                                    realNodeName = "热处理后";
                                    remark = "4";
                                    break;
                                case "afterHt5Desc":
                                    realNodeName = "热处理后";
                                    remark = "5";
                                    break;
                                case "afterWpDesc":
                                    realNodeName = "水压后";
                                    break;
                                default:
                                    break;
                            }

                            List<IEntityData> weldQcTasksFromDb = getManyByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("weldDetailId", "flawNode", "flawType", "remark"), Arrays.asList(weldDetailId, realNodeName, momTsMethod, remark)));
                            if (!CollectionUtils.isEmpty(weldQcTasksFromDb)) {
                                logger.error("该焊缝明细id:{},探伤节点:{},探伤方式:{},已生成质检任务.", weldDetailId, realNodeName, momTsMethod);
                                continue;
                            }

                            QcTask qt = new QcTask();
                            qt.setFlawNode(realNodeName);
                            qt.setFlawType(momTsMethod);
                            qt.setSamplingProportion(percent);
                            qcTasks.add(qt);
                        }
                    }

                    if (CollectionUtils.isEmpty(qcTasks)) {
                        logger.error("通过焊缝id[" + weldDetailId + "],焊缝建模比例配置全为0,或者都已已生成.");
                        return;
                    }
                    weldModelingConfig104.setPropertyQcTask(qcTasks);
                    PartsOrder partsOrder = getById(weldModelingConfig104.getPartsOrderId(), NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                    });
                    if (partsOrder == null) {
                        throw new RuntimeException("通过部件订单id[" + weldModelingConfig104.getPartsOrderId() + "],查询无部件订单数据.");
                    }
                    qcTasks.forEach(x -> {
                        x.setJobNumber(partsOrder.getMomJobNumber());
                        x.setProjectName(partsOrder.getMomProjectName());
                        x.setPartDrawingNumber(partsOrder.getMomPartsDrawingNumber());
                        x.setPartDrawingName(partsOrder.getMomPartsDrawingName());
                        x.setMomWorkshopId(partsOrder.getMomWorkshopld());
                        x.setPartOrderId(partsOrder.getId());
                    });
                    batchSave(qcTasks, NameSpaceEnum.WeldQcTask);
                }

                logger.error("104焊缝质检任务生成结束");
            }
        });
    }

    @Override
    public void planGenerateWeldTask(List<CreateWeldTaskPlan> createWeldTaskPlans) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                logger.error("104焊缝质检任务生成计划开始");

                for (CreateWeldTaskPlan createWeldTask : createWeldTaskPlans) {
                    String weldDetailId = createWeldTask.getWeldDetailId();
                    String dispatchOrderId = createWeldTask.getDispatchOrderId();
                    WeldModelingConfig104 weldModelingConfig104 = getOneByEntityFilter(NameSpaceEnum.WeldModelingConfig, getEntityFilter(Arrays.asList("weldDetailId"), Arrays.asList(weldDetailId)), new BaseConverter<WeldModelingConfig104>() {
                    });
                    if (Objects.isNull(weldModelingConfig104)) {
                        throw new RuntimeException("通过焊缝工序id[" + weldDetailId + "],查无焊缝建模比例配置信息,请先确认是否已配置.");
                    }
                    List<CreateWeldTask> weldTasks = createWeldTask.getWeldTasks();
                    if (CollectionUtils.isEmpty(weldTasks)) {
                        weldTasks = buildWeldTasksNodeByDesc(weldModelingConfig104);
                    }
                    for (CreateWeldTask weldTask : weldTasks) {
                        String weldNodeName = weldTask.getWeldNodeName();
                        String samplingProportion = weldTask.getSamplingProportion();
                        if (StringUtils.isAnyBlank(weldDetailId, weldNodeName, samplingProportion)) {
                            throw new RuntimeException("参数异常：探伤节点、比例描述、焊缝工序id不能为空.");
                        }
                        if (samplingProportion.contains(",")) {
                            throw new RuntimeException("参数异常,比例描述:" + samplingProportion);
                        }
                        if (!nodeDesc.contains(weldNodeName)) {
                            throw new RuntimeException("参数异常：探伤节点[" + weldNodeName + "]有误,正确参数：" + nodeDesc.stream().collect(Collectors.joining(",")));
                        }

                        List<DetectionItem> detectionItems = DetectionItem.parseLine(samplingProportion);
                        if (CollectionUtils.isEmpty(detectionItems)) {
                            throw new RuntimeException("参数异常,比例描述:" + samplingProportion);
                        }

                        WeldTaskPlan104 weldTaskPlan104 = new WeldTaskPlan104();
                        weldTaskPlan104.setPlanDate(new Date());
                        weldTaskPlan104.setPlanPerson(getUserNamesByIds(Arrays.asList(CAFContext.current.getUserId())));
                        weldTaskPlan104.setPartsOrderId(weldModelingConfig104.getPartsOrderId());
                        save(weldTaskPlan104, NameSpaceEnum.WeldTaskPlan104);

                        List<QcTask> qcTasks = new ArrayList<>();
                        for (DetectionItem detectionItem : detectionItems) {
                            String name = detectionItem.getName();
                            int percent = detectionItem.getPercent();
                            IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momRemark", "momDataState"), Arrays.asList(name, "0")));
                            oneByEntityFilter = oneByEntityFilter == null ? getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momTsMethod", "momDataState"), Arrays.asList(name, "0"))) : oneByEntityFilter;
                            if (oneByEntityFilter == null) {
                                throw new RuntimeException("请先确认探伤方式维护是否已添加:" + name);
                            }
                            String momTsMethod = (String) oneByEntityFilter.getValue("momTsMethod");
                            if (percent > 0) {
                                String realNodeName = "";
                                String remark = "";
                                switch (weldNodeName) {
                                    case "beforeHtDesc":
                                        realNodeName = "热处理前";
                                        break;
                                    case "afterHt1Desc":
                                        realNodeName = "第一次热处理后";
                                        remark = "1";
                                        break;
                                    case "afterHt2Desc":
                                        realNodeName = "第二次热处理后";
                                        remark = "2";
                                        break;
                                    case "afterHt3Desc":
                                        realNodeName = "第三次热处理后";
                                        remark = "3";
                                        break;
                                    case "afterHt4Desc":
                                        realNodeName = "第四次热处理后";
                                        remark = "4";
                                        break;
                                    case "afterHt5Desc":
                                        realNodeName = "第五次热处理后";
                                        remark = "5";
                                        break;
                                    case "afterWpDesc":
                                        realNodeName = "水压后";
                                        break;
                                    default:
                                        break;
                                }

                                List<IEntityData> weldQcTasksFromDb = getManyByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("weldDetailId", "flawNode", "flawType", "remark"), Arrays.asList(weldDetailId, realNodeName, momTsMethod, remark)));
                                if (!CollectionUtils.isEmpty(weldQcTasksFromDb)) {
                                    logger.error("该焊缝明细id:{},探伤节点:{},探伤方式:{},已生成质检任务.", weldDetailId, realNodeName, momTsMethod);
                                    continue;
                                }

                                QcTask qt = new QcTask();
                                qt.setFlawNode(realNodeName);
                                qt.setFlawType(momTsMethod);
                                qt.setSamplingProportion(percent);
                                qcTasks.add(qt);
                            }
                        }

                        if (CollectionUtils.isEmpty(qcTasks)) {
                            logger.error("通过焊缝id[" + weldDetailId + "],焊缝建模比例配置全为0,或者都已已生成.");
                            continue;
                        }
                        weldModelingConfig104.setPropertyQcTask(qcTasks);
                        PartsOrder partsOrder = getById(weldModelingConfig104.getPartsOrderId(), NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                        });
                        if (partsOrder == null) {
                            throw new RuntimeException("通过部件订单id[" + weldModelingConfig104.getPartsOrderId() + "],查询无部件订单数据.");
                        }
                        qcTasks.forEach(x -> {
                            x.setJobNumber(partsOrder.getMomJobNumber());
                            x.setProjectName(partsOrder.getMomProjectName());
                            x.setPartDrawingNumber(partsOrder.getMomPartsDrawingNumber());
                            x.setPartDrawingName(partsOrder.getMomPartsDrawingName());
                            x.setMomWorkshopId(partsOrder.getMomWorkshopld());
                            x.setPartOrderId(partsOrder.getId());
                            x.setWeldPlanId104(weldTaskPlan104.getId());
                        });
                        batchSave(qcTasks, NameSpaceEnum.WeldQcTask);
                    }
                }
                logger.error("104焊缝质检任务生成计划结束");
            }
        });
    }

    private List<CreateWeldTask> buildWeldTasksNodeByDesc(WeldModelingConfig104 weldModelingConfig104) {
        List<CreateWeldTask> weldTasks = new ArrayList<>();
        String weldNo = weldModelingConfig104.getWeldNo();
        String beforeHtDesc = weldModelingConfig104.getBeforeHtDesc();
        String afterHt1Desc = weldModelingConfig104.getAfterHt1Desc();
        String afterHt2Desc = weldModelingConfig104.getAfterHt2Desc();
        String afterHt3Desc = weldModelingConfig104.getAfterHt3Desc();
        String afterHt4Desc = weldModelingConfig104.getAfterHt4Desc();
        String afterHt5Desc = weldModelingConfig104.getAfterHt5Desc();
        String afterWpDesc = weldModelingConfig104.getAfterWpDesc();
        if (StringUtils.isAllBlank(beforeHtDesc, afterHt1Desc, afterHt2Desc, afterHt3Desc, afterHt4Desc, afterHt5Desc, afterWpDesc)) {
            throw new RuntimeException("生成计划任务失败,请确认焊缝编码:" + weldNo + ",是否已配置抽检比例.");
        }
        if (StringUtils.isNotBlank(beforeHtDesc)) {
            CreateWeldTask createWeldTask = new CreateWeldTask();
            createWeldTask.setWeldNodeName("beforeHtDesc");
            createWeldTask.setSamplingProportion(beforeHtDesc);
            weldTasks.add(createWeldTask);
        }
        if (StringUtils.isNotBlank(afterHt1Desc)) {
            CreateWeldTask createWeldTask = new CreateWeldTask();
            createWeldTask.setWeldNodeName("afterHt1Desc");
            createWeldTask.setSamplingProportion(afterHt1Desc);
            weldTasks.add(createWeldTask);
        }
        if (StringUtils.isNotBlank(afterHt2Desc)) {
            CreateWeldTask createWeldTask = new CreateWeldTask();
            createWeldTask.setWeldNodeName("afterHt2Desc");
            createWeldTask.setSamplingProportion(afterHt2Desc);
            weldTasks.add(createWeldTask);
        }
        if (StringUtils.isNotBlank(afterHt3Desc)) {
            CreateWeldTask createWeldTask = new CreateWeldTask();
            createWeldTask.setWeldNodeName("afterHt3Desc");
            createWeldTask.setSamplingProportion(afterHt3Desc);
            weldTasks.add(createWeldTask);
        }
        if (StringUtils.isNotBlank(afterHt4Desc)) {
            CreateWeldTask createWeldTask = new CreateWeldTask();
            createWeldTask.setWeldNodeName("afterHt4Desc");
            createWeldTask.setSamplingProportion(afterHt4Desc);
            weldTasks.add(createWeldTask);
        }
        if (StringUtils.isNotBlank(afterHt5Desc)) {
            CreateWeldTask createWeldTask = new CreateWeldTask();
            createWeldTask.setWeldNodeName("afterHt5Desc");
            createWeldTask.setSamplingProportion(afterHt5Desc);
            weldTasks.add(createWeldTask);
        }
        if (StringUtils.isNotBlank(afterWpDesc)) {
            CreateWeldTask createWeldTask = new CreateWeldTask();
            createWeldTask.setWeldNodeName("afterWpDesc");
            createWeldTask.setSamplingProportion(afterWpDesc);
            weldTasks.add(createWeldTask);
        }
        return weldTasks;
    }

    @Override
    public synchronized void asyncSaveWeldModel(SyncSaveQcTaskDto syncSaveQcTaskDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                logger.error("asyncSaveWeldModel begin.param:{}", syncSaveQcTaskDto);
                String hasHydraulic = syncSaveQcTaskDto.getHasHydraulic();
                String partOrderId = syncSaveQcTaskDto.getPartOrderId();
                if (StringUtils.isBlank(partOrderId)) {
                    throw new RuntimeException("partOrderId为空!");
                }
                checkExistById(partOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);

                List<QcTaskHf> qcTaskHfs = sqlQuery(String.format(getQueryQcTaskHfBql3, partOrderId), new BaseConvertToList<QcTaskHf>() {
                });
                if (CollectionUtils.isEmpty(qcTaskHfs)) {
                    throw new RuntimeException("查询焊缝条数为空,partOrderId:" + partOrderId);
                }
                logger.error("焊缝条数:{}", qcTaskHfs.size());

                String delOldQcDataSql = "delete from DGMOMPTWELDQCTASK where PARTORDERID = '" + partOrderId + "' and QCTASKTYPE in ('1','7') and TASKSTATUS in ('0','1','2')";
                int delOldQcDataCount = sqlExecute(delOldQcDataSql);
                logger.error("删除旧qc数据：{}", delOldQcDataCount);

                QcTask qcBase = setPartOrderData(partOrderId);
                PartType partType = new PartType();
                queryPartType(partType, qcBase.getPartDrawingName(), getWorkShopId(partOrderId));
//                String facStandardId = getFacStandardIdByPartOrderId(partOrderId);
                String facStandardId = syncSaveQcTaskDto.getFacStandardId();
                List<QcTask> qcTasks = buildWithQuerySamplingConfig(partOrderId, qcTaskHfs, partType.getPartTypeId(), hasHydraulic, facStandardId);
                if (CollectionUtils.isEmpty(qcTasks)) {
                    logger.error("焊缝抽检比例为空.");
                    throw new RuntimeException("焊缝抽检比例为空!");
                }
                for (QcTask qcTask : qcTasks) {
                    qcTask.setQcTaskType("1");
                    qcTask.setTaskStatus(QcTaskStatus.SCWWG.status);
                    qcTask.setPartOrderId(partOrderId);
                    qcTask.setJobNumber(qcBase.getJobNumber());
                    qcTask.setPartDrawingNumber(qcBase.getPartDrawingNumber());
                    qcTask.setPartDrawingName(qcBase.getPartDrawingName());
                    qcTask.setProjectName(qcBase.getProjectName());
                    qcTask.setMomWorkshopId(qcBase.getMomWorkshopId());
                }
                List<String> weldIds = qcTasks.stream().map(QcTask::getWeldId).distinct().collect(Collectors.toList());
                for (String weldId : weldIds) {
                    //焊缝已删除,则删除质检任务
                    deleteQcTask(partOrderId, weldId);
                    //更新焊缝明细表同步状态状态
                    updateWeldDetail(partOrderId, weldId);
                }
                setQcFormTemplate(qcTasks, partType);
                doSaveQcTasks(qcTasks);

                //更新部件订单
                updatePartPlanOrder(partOrderId, hasHydraulic);
                logger.error("asyncSaveWeldModel end.");

                logger.error("asyncSaveWeldModel FlawDetect begin.");
                List<FlawDetectModelVo> flawDetectModelVos = new ArrayList<>();
                setFlawDetectModel(flawDetectModelVos, partOrderId, facStandardId);
                if (!CollectionUtils.isEmpty(flawDetectModelVos)) {
                    handleSynchronizedFlawDetectModel(flawDetectModelVos);
                }
                logger.error("asyncSaveWeldModel FlawDetect end.");
            }
        });
    }


    @Override
    public List<QcTaskDto> queryUnsynchronizedWeldModel(WeldModelParam weldModelParam) {
        return beginBefSession(new CallBackReturn<List<QcTaskDto>>() {
            @Override
            public List<QcTaskDto> execute() {
                return null;
            }
        });
    }

    @Override
    public List<QcTask103Vo> query103OtherWeldModel(WeldModelParam weldModelParam) {
        return beginBefSession(new CallBackReturn<List<QcTask103Vo>>() {
            @Override
            public List<QcTask103Vo> execute() {
                String partOrderId = weldModelParam.getPartOrderId();
                checkExistById(partOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                String processSql = "select do.COMPONENTDRAWINGNUMBER componentDrawingNumber, do.PROCESSNO processNo,do.id dispatchOrderId, b.MOMSSBJGUID momSsbjGuid,b.MOMLEVELCODE momLevelCode from DGMOMPTDISPATCHORDER do, DGMOMPTCOMPONENTORDER co, DGMOMPTCOMPONENTBATCHORDER cbo, DGMOMPTDGFGMCOMPONENT c, DGMOMPTDGFGMBOM b where do.BATCHCOMPONENTORDERID = cbo.id and cbo.COMPONENTORDERID = co.id and co.COMPONENTGID = c.id and c.id = b.MOMCOMPONENTGID and do.HASDELETED = '0' and do.PARTORDERPLANID = '" + partOrderId + "' and do.PROCESSNO in ('M211011314','M132301311','M132301310') and do.COMPONENTDRAWINGNAME like '管屏'";
                List<QcTask103VoDb> qcTask103VoDbs = sqlQuery(processSql, new BaseConvertToList<QcTask103VoDb>() {
                });

                List<QcTask103Vo> qcTask103Vos = new ArrayList<>();
                if (!qcTask103VoDbs.isEmpty()) {
                    Map<String, QcTask103VoMrl> levelCode2BaseMrl = new HashMap<>();
                    Map<String, QcTask103VoMrl> levelCode2SubMrl = new HashMap<>();
                    String momSsbjGuid = qcTask103VoDbs.get(0).getMomSsbjGuid();

                    String sql = "select distinct MOMISBENDING packageNo,MOMCOMPONENTDRAWINGNO componentDrawingNumber from DGMOMPTDGMOMGLLXLLDZDH where MOMISBENDING is not null  and MOMDATASTATE = '0' and MOMPARTORDERPLANID = '" + partOrderId + "'";
                    List<QcTask103Vo> bendings = sqlQuery(sql, new BaseConvertToList<QcTask103Vo>() {
                    });
                    Map<String, String> drawing2Bending = bendings.stream()
                            .collect(Collectors.toMap(
                                    QcTask103Vo::getComponentDrawingNumber,
                                    QcTask103Vo::getPackageNo,
                                    (existingValue, newValue) -> existingValue
                            ));
                    List<String> levelCodes = qcTask103VoDbs.stream().map(QcTask103VoDb::getMomLevelCode).distinct().collect(Collectors.toList());
                    for (String levelCode : levelCodes) {
                        String mrlSql = "select  c.MRL baseMetal,c.DIAMETER baseMetalDiameter,c.WALLTHICK baseMetalThickness from DGMOMPTDGFGMCOMPONENT c,DGMOMPTDGFGMBOM b where c.id = b.MOMCOMPONENTGID and b.MOMSSBJGUID = '" + momSsbjGuid + "' and b.MOMLEVELCODE like '" + levelCode + "%' and COMPNAME in ('管子','内螺纹管','钢管') and MRL is not null and ROWNUM = 1";
                        String subMrlSql = "select  c.MRL sonMetal,c.DIAMETER sonMetalDiameter,c.WALLTHICK sonMetalThickness from DGMOMPTDGFGMCOMPONENT c,DGMOMPTDGFGMBOM b where c.id = b.MOMCOMPONENTGID and b.MOMSSBJGUID = '" + momSsbjGuid + "' and b.MOMLEVELCODE like '" + levelCode + "%' and COMPNAME in ('扁钢') and MRL is not null and ROWNUM = 1";
                        List<QcTask103VoMrl> qcTask103VoMrls = sqlQuery(mrlSql, new BaseConvertToList<QcTask103VoMrl>() {
                        });
                        List<QcTask103VoMrl> qcTask103VoSubMrls = sqlQuery(subMrlSql, new BaseConvertToList<QcTask103VoMrl>() {
                        });
                        if (!qcTask103VoMrls.isEmpty()) {
                            levelCode2BaseMrl.put(levelCode, qcTask103VoMrls.get(0));
                        }
                        if (!qcTask103VoSubMrls.isEmpty()) {
                            levelCode2SubMrl.put(levelCode, qcTask103VoSubMrls.get(0));
                        }
                    }

                    for (QcTask103VoDb qcTask103VoDb : qcTask103VoDbs) {
                        String componentDrawingNumber = qcTask103VoDb.getComponentDrawingNumber();
                        QcTask103Vo qcTask103Vo = new QcTask103Vo();
                        qcTask103Vo.setDispatchOrderId(qcTask103VoDb.getDispatchOrderId());
                        qcTask103Vo.setComponentDrawingNumber(componentDrawingNumber);
                        qcTask103Vo.setTypeByProcessNo(qcTask103VoDb.getProcessNo());
                        qcTask103Vo.setBaseMrlMsg(qcTask103VoDb.getMomLevelCode(), levelCode2BaseMrl);

                        if ("2".equals(qcTask103Vo.getType())) {
                            qcTask103Vo.setSubMrlMsg(qcTask103VoDb.getMomLevelCode(), levelCode2SubMrl);
                        } else {
                            String s = drawing2Bending.get(componentDrawingNumber);
                            if (StringUtils.isNotBlank(s)) {
                                qcTask103Vo.setPackageNo(s.replaceAll("[^\\d]", ""));
                            }
                        }
                        qcTask103Vos.add(qcTask103Vo);
                    }
                }
                return qcTask103Vos;
            }
        });
    }

    @Override
    public void save103OtherWeldModel(List<QcTask103Dto> qcTask103Dtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {

                List<QcTask> qcTasksToDd = new ArrayList<>();
                if (CollectionUtils.isEmpty(qcTask103Dtos)) {
                    throw new RuntimeException("参数异常.");
                }
                String doId = qcTask103Dtos.get(0).getDispatchOrderId();
                DispatchOrder order = getDispatchOrderById(doId);
                if (Objects.nonNull(order)) {
                    deleteAllQcTask103(order.getPartOrderPlanId());
                }
                for (QcTask103Dto qcTask103Dto : qcTask103Dtos) {
                    String dispatchOrderId = qcTask103Dto.getDispatchOrderId();
                    DispatchOrder dispatchOrder = getDispatchOrderById(dispatchOrderId);
                    if (Objects.nonNull(dispatchOrder)) {
                        QcTask baseQcTask = new QcTask();
                        baseQcTask.setDispatchOrderId(dispatchOrderId);
                        baseQcTask.setJobNumber(dispatchOrder.getJobNumber());
                        baseQcTask.setPartDrawingName(dispatchOrder.getPartsDrawingName());
                        baseQcTask.setPartDrawingNumber(dispatchOrder.getPartsDrawingNumber());
                        baseQcTask.setPDrawingName(dispatchOrder.getComponentDrawingName());
                        baseQcTask.setPDrawingNumber(dispatchOrder.getComponentDrawingNumber());
                        baseQcTask.setProjectName(dispatchOrder.getProjectName());
                        baseQcTask.setMomWorkshopId(dispatchOrder.getMomWorkshopld());
                        baseQcTask.setPartOrderId(dispatchOrder.getPartOrderPlanId());
                        baseQcTask.setQcStandardId(qcTask103Dto.getQcStandardId());
                        baseQcTask.setQcStandardName(qcTask103Dto.getQcStandardName());
                        baseQcTask.setPackageNo(qcTask103Dto.getPackageNo());
                        baseQcTask.setTaskStatus("2");
                        baseQcTask.setComponentDrawingNumber(dispatchOrder.getComponentDrawingNumber());
                        String type = qcTask103Dto.getType();
                        // 1:成排弯曲面探伤   2：绕焊区域探伤  :3：火工弯探伤
                        if ("1".equals(type)) {
                            baseQcTask.setWeldTypeName("成排弯曲面探伤");
                        } else if ("2".equals(type)) {
                            baseQcTask.setWeldTypeName("绕焊区域探伤");
                        } else if ("3".equals(type)) {
                            baseQcTask.setWeldTypeName("火工弯探伤");
                        }
                        baseQcTask.setQcTaskType("9");
                        baseQcTask.setBaseMetal(qcTask103Dto.getBaseMetal());
                        baseQcTask.setBaseMetalDiameter(qcTask103Dto.getBaseMetalDiameter());
                        baseQcTask.setBaseMetalThickness(qcTask103Dto.getBaseMetalThickness());
                        baseQcTask.setSonMetal(qcTask103Dto.getSonMetal());
                        baseQcTask.setSonMetalDiameter(qcTask103Dto.getSonMetalDiameter());
                        baseQcTask.setSonMetalThickness(qcTask103Dto.getSonMetalThickness());

                        String flawNode = qcTask103Dto.getFlawNode();
                        String flawType = qcTask103Dto.getFlawType();
                        Integer samplingProportion = qcTask103Dto.getSamplingProportion();
                        String flawNode02 = qcTask103Dto.getFlawNode02();
                        String flawType02 = qcTask103Dto.getFlawType02();
                        Integer samplingProportion02 = qcTask103Dto.getSamplingProportion02();

                        if (StringUtils.isNotBlank(flawNode) && StringUtils.isNotBlank(flawType) && samplingProportion != null && samplingProportion > 0) {
                            buildQcTask103(qcTasksToDd, baseQcTask, flawNode, flawType, samplingProportion);
                        }

                        if (StringUtils.isNotBlank(flawNode02) && StringUtils.isNotBlank(flawType02) && samplingProportion02 != null && samplingProportion02 > 0) {
                            buildQcTask103(qcTasksToDd, baseQcTask, flawNode02, flawType02, samplingProportion02);
                        }

                    }

                }
                batchSave(qcTasksToDd, NameSpaceEnum.WeldQcTask);
            }
        });
    }

    private void buildQcTask103(List<QcTask> qcTasksToDd, QcTask baseQcTask, String flawNode, String flawType, Integer samplingProportion) {
        QcTask qcTask = new QcTask();
        BeanUtils.copyProperties(baseQcTask, qcTask);
        qcTask.setFlawType(flawType);
        qcTask.setFlawNode(flawNode);
        qcTask.setSamplingProportion(samplingProportion);
        qcTasksToDd.add(qcTask);
    }

    @Override
    public QcProjectModel queryQcPointTemplate(String id) {
        return beginBefSession(new CallBackReturn<QcProjectModel>() {
            @Override
            public QcProjectModel execute() {
                QcProjectModel qcProjectModel = getQcProjectModelById(id);
                qcProjectModel.setQpmQptQts(getQpmQptQtsByQcProjectModelId(id));
                qcProjectModel.setComponentGroups(getComponentGroupsByQcProjectModelId(id));
                return qcProjectModel;
            }
        });
    }

    @Override
    public List<QcTask> unconventionalByPartsOrderId(String partsOrderId) {
        return beginBefSession(new CallBackReturn<List<QcTask>>() {
            @Override
            public List<QcTask> execute() {
                return getManyByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("partOrderId", "qcTaskType"), Arrays.asList(partsOrderId, "9")), new BaseConverter<QcTask>() {
                });
            }
        });
    }

    @Override
    public List<QcTaskRepair> repairByPartsOrderId(String partsOrderId) {
        return beginBefSession(new CallBackReturn<List<QcTaskRepair>>() {
            @Override
            public List<QcTaskRepair> execute() {
                PartsOrder partsOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                });
                if (Objects.isNull(partsOrder)) {
                    return new ArrayList<>();
                }
                String sql = "select wq.ASSEMBLYBATCHNO assemblyBatchNo,ts.MOMDIAGRAMNAME groove,wq.id,wq.projectName, wq.jobNumber, wq.partDrawingNumber, wq.partDrawingName, wq.baseMetal, wq.baseMetalDiameter, wq.baseMetalThickness, wq.sonMetal, wq.sonMetalDiameter, wq.sonMetalThickness, wq.weldingMethod, wq.qcStandardId, wq.qcStandardName, to_number(wq.samplingProportion) samplingProportion, wq.weldTypeName, wq.weldTypeId, wq.weldTotalNum, wq.pDrawingNumber, wq.sDrawinglNumber, wq.pDrawingName, wq.sDrawingName, wq.partOrderId, wq.momWorkshopId, qa.DETECTIONMETHOD flawType, qa.WELDSEAMNO weldCode from DGMOMPTWELDQCREPAIR qa left join DGMOMPTWELDQCTASK wq on qa.WELDQCTASKID = wq.id left join DGMOMPTDGMOMGLLJTSJT ts on wq.GROOVEPICID = ts.ID and (ts.MOMDATASTATE is null or ts.MOMDATASTATE = '0') where wq.PARTORDERID = '" + partsOrderId + "' and qa.modelStatus = '0' and qa.WELDSEAMNO is not null and qa.DETECTIONMETHOD is not null ";
//                String sql = "select qa.id,qa.DETECTIONMETHOD flawType, qa.WELDSEAMNO weldCode from DGMOMPTWELDQCREPAIR qa where qa.JOBNUMBER = '" + partsOrder.getMomJobNumber() + "' and qa.PARTDRAWINGNO = '" + partsOrder.getMomPartsDrawingNumber() + "' and qa.modelStatus = '0' and qa.WELDSEAMNO is not null and qa.DETECTIONMETHOD is not null";
                List<QcTaskRepair> qcTasks = sqlQuery(sql, new BaseConvertToList<QcTaskRepair>() {
                });
                return qcTasks.stream().flatMap(x -> {
                    return Arrays.stream(x.getFlawType().replaceAll(" ", "").split(","))
                            .map(flawType -> {
                                QcTaskRepair n = new QcTaskRepair();
                                BeanUtils.copyProperties(x, n);
                                n.setFlawType(flawType);
                                return n;
                            });
                }).collect(Collectors.toList());
            }
        });
    }

    @Override
    public void repairCreateWeldQcTask(List<QcTask> qcTasks) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (CollectionUtils.isEmpty(qcTasks) || qcTasks.stream().anyMatch(x -> StringUtils.isAnyBlank(x.getJobNumber()
                        , x.getPartDrawingNumber()
                        , x.getFlawType()
                        , x.getFlawNode()
                        , x.getProjectName()
                        , x.getMomWorkshopId()
                        , x.getQcStandardName()
                        , x.getQcStandardId()
                        , x.getPartOrderId()
                        , x.getBaseMetal()
                        , x.getSonMetal()
                        , x.getWeldingMethod()
                        , x.getWeldTypeId()
                        , x.getWeldTypeName()
                ))) {
                    throw new RuntimeException("参数有误,部分参数为空!");
                }
                String sql = "update DGMOMPTWELDQCREPAIR set modelStatus = '1' where id in (" + qcTasks.stream().map(x -> "'" + x.getId() + "'").collect(Collectors.joining(",")) + ")";
                sqlExecute(sql);

                qcTasks.forEach(x -> {
                    x.setId("");
                    x.setRemark("返修");
                    x.setQcTaskType("7");
                    x.setTaskStatus("2");
                });
                batchSave(qcTasks, NameSpaceEnum.WeldQcTask);
            }
        });
    }

    @Override
    public List<QcTask> unconventionalByPartsOrderId(String partsOrderId, String unconventionalTemplateId) {

        return beginBefSession(new CallBackReturn<List<QcTask>>() {
            @Override
            public List<QcTask> execute() {
                checkExistById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                String sql = "select UnWeldTemsms.MomWeldNum AS weldTotalNum,UnWeldTemsms.MomWoodMaterialWJ AS baseMetalDiameter,UnWeldTemsms.MomWoodMaterialBH AS baseMetalThickness,UnWeldTemsms.MomSonMaterialWJ AS sonMetalDiameter,UnWeldTemsms.MomSonMaterialBH AS sonMetalThickness,UnWeldTemsms.MomBreakagePattern AS groove,UnWeldTemsms.MomWeldingMethod AS weldingMethod,UnWeldTemsms.MomInspectionper AS samplingProportion,DgMomFgmWeldType.MomWeldTypeName AS weldTypeName,DGMOMGLHQYCZGL.MomMaterialQuality AS baseMetal,DGMOMGLHQYCZGL1.MomMaterialQuality AS sonMetal,DgMomFgmTSnode.MomTsNode AS flawNode,DgMomFgmTSmethod.MomTsMethod AS flawType from DGMOMPTUnWeldTemsms UnWeldTemsms,DGMOMPTDgMomFgmWeldType DgMomFgmWeldType,DGMOMPTDGMOMGLHQYCZGL DGMOMGLHQYCZGL,DGMOMPTDGMOMGLHQYCZGL DGMOMGLHQYCZGL1,DGMOMPTDgMomFgmTSnode DgMomFgmTSnode,DGMOMPTDgMomFgmTSmethod DgMomFgmTSmethod where UnWeldTemsms.ParentID = '" + unconventionalTemplateId + "' and  UnWeldTemsms.MomWeldType = DgMomFgmWeldType.ID and  UnWeldTemsms.MomWoodMaterial = DGMOMGLHQYCZGL.ID and  UnWeldTemsms.MomSonMaterial = DGMOMGLHQYCZGL1.ID and  UnWeldTemsms.MomInspectionNode = DgMomFgmTSnode.ID and UnWeldTemsms.MomInspectionType = DgMomFgmTSmethod.ID and UnWeldTemsms.MomDataState = '0' and UnWeldTemsms.MomInspectionper is not null ";
                List<UnConventionalQcTask> unConventionalQcTasks = sqlQuery(sql, new BaseConvertToList<UnConventionalQcTask>() {
                });
                List<QcTask> qcTasks = new ArrayList<>();
                for (UnConventionalQcTask unConventionalQcTask : unConventionalQcTasks) {
                    QcTask qcTask = setPartOrderData(partsOrderId);
                    BeanUtils.copyProperties(unConventionalQcTask, qcTask, "samplingProportion");
                    qcTask.setSamplingProportion(new BigDecimal(unConventionalQcTask.getSamplingProportion()).intValue());
                    qcTasks.add(qcTask);
                }
                return qcTasks;
            }
        });
    }

    @Override
    public List<WeldSeqNumber> querySeqNumberByWeldId(String weldId) {
        return beginBefSession(new CallBackReturn<List<WeldSeqNumber>>() {
            @Override
            public List<WeldSeqNumber> execute() {
                String sql = "select MOMWELDCODE weldCodes,MomProcessNo seqNumber from DGMOMPTDGMOMGLLXHFMXB where MOMPROCESSNO is not null and PARENTID = '" + weldId + "' order by MomProcessNo,MOMWELDCODE";
                List<WeldSeqNumber> weldSeqNumbers = sqlQuery(sql, new BaseConvertToList<WeldSeqNumber>() {
                });
                weldSeqNumbers.forEach(x -> x.setWeldCodes(StringUtils.isBlank(x.getWeldCodes()) ? "" : "H" + x.getWeldCodes()));
                /*Map<String, List<WeldSeqNumber>> groupBySeqNumber = weldSeqNumbers.stream().collect(Collectors.groupingBy(WeldSeqNumber::getSeqNumber));
                groupBySeqNumber.forEach((k, v) -> {
                    List<WeldSeqNumber> collect = v.stream().sorted(Comparator.comparing(WeldSeqNumber::getWeldCodes)).collect(Collectors.toList());
                    WeldSeqNumber weldSeqNumber = new WeldSeqNumber();
                    weldSeqNumber.setSeqNumber(k);
                    weldSeqNumber.setWeldTotalNum(v.size());
                    weldSeqNumber.setWeldCodes(collect.get(0).getWeldCodes() + "-" + collect.get(collect.size() - 1).getWeldCodes());
                    result.add(weldSeqNumber);
                });*/
                return weldSeqNumbers;
            }
        });
    }

    @Override
    public void unconventionalWeldSave(String partsOrderId, List<QcTask> qcTasks) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (CollectionUtils.isEmpty(qcTasks)) {
                    throw new RuntimeException("qcTasks 参数为空!");
                }
                checkExistById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                deleteAllQcTask(partsOrderId);
                qcTasks.forEach(x -> {
                    x.setQcTaskType("9");
                    x.setId(null);
                });
                batchSave(qcTasks, NameSpaceEnum.WeldQcTask);
            }
        });
    }

    @Override
    public void upsertProjectModeling(QcProjectModel qcProjectModel) {
        String partOrderId = qcProjectModel.getPartOrderId();
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String cookies = request.getHeader("Cookie");
        CompletableFuture future = CompletableFuture.supplyAsync(() -> {
            try {
                syncTransaction(new CallBack() {
                    @Override
                    public void execute() {
                        String id = qcProjectModel.getId();
                        checkExistById(id, NameSpaceEnum.QcProjectModel);
                        if (StringUtils.isNotEmpty(id)) {
                            //更新原派工单绑定的质检信息
                            updateDispatchQcByQcProjectModelId(id);
                            //删除全部
                            deleteQcProjectModelAndRelation(id);
                            qcProjectModel.setId("");
                            qcProjectModel.getQpmQptQts().forEach(qpmQptQt -> qpmQptQt.setId(""));
                            qcProjectModel.getComponentGroups().forEach(componentGroup -> componentGroup.getQpmDoQts().forEach(qpmDoQt -> qpmDoQt.setId("")));
                            //删除已生成的质检任务
                            ArrayList<String> dispatchOrderIds = new ArrayList<>(getDispatchOrderIds(qcProjectModel));
                            if (!dispatchOrderIds.isEmpty()) {
                                List<List<String>> partitionIds = Lists.partition(dispatchOrderIds, 999);
                                for (List<String> ids : partitionIds) {
                                    getBqlExecuter().executeBqlStatement(deleteWeldQcTask, Arrays.asList(NameSpaceEnum.WeldQcTask.getMetaId())
                                            , getBqlExecuter().makeInParam("doIds", ids)
                                            , getBqlExecuter().makeInParam("qcTaskTypes", Arrays.asList(QcTaskTypeRecord.NORMAL.status, QcTaskTypeRecord.SELF.status, QcTaskTypeRecord.FIRST.status, QcTaskTypeRecord.SAMPLING.status, QcTaskTypeRecord.MUTUAL.status))
                                    );
                                }
                            }
                        }

                        //新增
                        saveProjectModelAndRelation(qcProjectModel);
                        //更新派工单 质检模板信息
                        updateDispatchQcByComponentGroups(qcProjectModel.getComponentGroups());
                        //更新qcProjectModel ID 到 生产订单
                        updatePartOrderQcProjectModel(partOrderId, qcProjectModel.getId());
                        generateQcTask(qcProjectModel);
                        String delRepeatQcTask = "UPDATE DGMOMPTWELDQCTASK t SET t.TASKSTATUS = '11' WHERE t.QCTASKTYPE in ('2','3','4','5','6') AND t.PARTORDERID = '" + partOrderId + "' AND t.ROWID NOT IN ( SELECT MIN(tt.ROWID) FROM DGMOMPTWELDQCTASK tt WHERE tt.QCTASKTYPE in ('2','3','4','5','6') AND tt.PARTORDERID = '" + partOrderId + "' GROUP BY tt.qcformtemplateid,  tt.qcstandardid, tt.DISPATCHORDERID, tt.QCTASKTYPE, tt.assemblybatchno)";
                        int i = sqlExecute(delRepeatQcTask);
                        logger.error("删除重复质检任务数：{}", i);

                        sendTaskToOtherSys(partOrderId);
                    }
                });

                syncTransaction(new CallBack() {
                    @Override
                    public void execute() {
                        String workShopShortName = getWorkShopShortName(partOrderId);
                        if ("102".equals(workShopShortName)) {
                            String sqlOnlyDispatcherOrderId = "select do.id from DGMOMPTDISPATCHORDER do left join DGMOMPTGCJMSYMGCGL gcgl on do.MOMWORKSHOPLD = gcgl.id where  gcgl.MOMFACTORYSHORTNAME = '102' and  do.PARTORDERPLANID = '" + partOrderId + "' and do.PROCESSNO = 'S20231101003' and ROWNUM = 1";
                            Object o = sqlQuery(sqlOnlyDispatcherOrderId);
                            if (Objects.isNull(o)) {
                                logger.error("项目建模,通过部件订单ID:{},派工单工序编码:{},查询出派工单id为空.", partOrderId, "S20231101003");
                            } else {
                                ElbowSamplingDto elbowSamplingDto = new ElbowSamplingDto();
                                elbowSamplingDto.setReportType(0);
                                elbowSamplingDto.setDispatchOrderId(o.toString());
                                requestElbowSampling(Arrays.asList(elbowSamplingDto), cookies, false);
                            }
                        }
                        if ("103".equals(workShopShortName)) {
                            String sql = "SELECT DISTINCT MOMPARTORDERPLANID partsPlanOrderId,MOMBENDINGRADIUS bendingRadius,MOMMATERIAL mrl,MOMSPECIFICATION spec FROM DGMOMPTDGMOMGLLXLLDWG WHERE MOMPARTORDERPLANID = '" + partOrderId + "' AND MOMDATASTATE = '0' and MOMBENDINGRADIUS is not null  and MOMMATERIAL is not null  and MOMSPECIFICATION is not null ";
                            List<ElbowSamplingDtoWg103> elbowSamplingDtoWg103s = sqlQuery(sql, new BaseConvertToList<ElbowSamplingDtoWg103>() {
                            });
                            if (!elbowSamplingDtoWg103s.isEmpty()) {
                                List<ElbowSamplingDto> elbowSamplingDtos = new ArrayList<>();
                                elbowSamplingDtoWg103s.stream().forEach(x -> {
                                    ElbowSamplingDto elbowSamplingDto = new ElbowSamplingDto();
                                    elbowSamplingDto.setMrl(x.getMrl());
                                    elbowSamplingDto.setBendingRadius(x.getBendingRadius());
                                    elbowSamplingDto.setSpec(x.getSpec());
                                    elbowSamplingDto.setPartsPlanOrderId(x.getPartsPlanOrderId());
                                    elbowSamplingDto.setReportType(1);
                                    elbowSamplingDto.setReportingQty(1);
                                    elbowSamplingDtos.add(elbowSamplingDto);
                                });
                                requestElbowSampling(elbowSamplingDtos, cookies, true);
                            }
                        }
                    }
                });
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return true;
        }).whenComplete((v, e) -> {
            if (e == null) {
                logger.info(v.toString());
            } else {
                logger.error("普通质检任务生成异常: " + e.getMessage());
            }
        });


    }

    @Override
    public void revocationByQcTaskType(String partsOrderId, String qcTaskType) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String delSql = "delete from DGMOMPTWELDQCTASK where PARTORDERID = '%s' and QCTASKTYPE = '%s' and (DELEGATEISSUE is null or DELEGATEISSUE = '0')";
                int i = sqlExecute(String.format(delSql, partsOrderId, qcTaskType));
                logger.error("删除数量：{}", i);
                if (qcTaskType.equals(QcTaskTypeRecord.WELD.status)) {
                    String weldRevocationSql = "update DGMOMPTDGMOMGLLXHFMXB set QCSYNCWELD = '0' where PARENTID in (select id from DGMOMPTDGMOMGLLXHFB where MOMPARTORDERPLANID = '%s')";
                    int ii = sqlExecute(String.format(weldRevocationSql, partsOrderId));
                    logger.error("删除数量：{}", ii);
                }
            }
        });
    }

    public void sendTaskToOtherSys(String partOrderId) {
        logger.error("部件订单id:{},开始查询...", partOrderId);
        PartsOrder partsOrder = getById(partOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
        });
        PartType pt = new PartType();
        queryPartType(pt, partsOrder.getMomPartsDrawingName(), partsOrder.getMomWorkshopld());
        String partTypeName = pt.getPartTypeName();
        String sql = "select wq.JOBNUMBER jobNumber,wq.PROJECTNAME projectName,wq.PARTDRAWINGNUMBER partDrawingNumber,wq.PARTDRAWINGNAME partDrawingName,wq.ASSEMBLYBATCHNO batchNo,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.COMPONENTDRAWINGNAME componentDrawingName,wq.QCSTANDARDID qcStandardld,wq.QCSTANDARDNAME qcStandardName,wq.QCFORMTEMPLATENAME qcFormTemplateName,wq.QCFORMTEMPLATEID inspectTemlateld,do.PROCESSCONTENT processContent,wq.id taskId from DGMOMPTWELDQCTASK wq,DGMOMPTDISPATCHORDER do where wq.DISPATCHORDERID = do.id and do.HASDELETED = '0' and QCTASKTYPE in ('2', '3', '4', '5', '6') and QCFORMTEMPLATENAME in ('103管端尺寸检测记录', '102管端检查', '101集箱完工检查记录', '102管件完工检查记录', '102反面完工检查', '102正面完工检查', '103水冷壁完工检查记录', '102涂装质量检验报告','101涂装质量检查报告', '103涂装质量检验报告') and wq.PARTORDERID = '" + partOrderId + "'";
        List<QcTaskPo> qcTaskPos = sqlQuery(sql, new BaseConvertToList<QcTaskPo>() {
        });

        if (!qcTaskPos.isEmpty()) {
            qcTaskPos.stream().forEach(x -> x.setPartTypeName(partTypeName));
        } else {
            logger.error("发送失败,查无质检数据...");
            return;
        }
        String code = "com.dec.other.zjjc.api.createTask";
        InterfaceConfig interfaceConfig = getOneByEntityFilter(NameSpaceEnum.InterfaceConfig, getEntityFilter(Arrays.asList("code"), Arrays.asList(code)), new BaseConverter<InterfaceConfig>() {
        });
        if (interfaceConfig == null) {
            logger.error("发送失败,查无接口配置,code:{}.", code);
            return;
        }
        try {
            HttpClientResult httpClientResult = HttpClientUtils.doPost(interfaceConfig.getHost() + interfaceConfig.getUri(), createHeaders("com.dec.mfg.mom", code), qcTaskPos);
            logger.error("响应结果:{}", httpClientResult);
        } catch (Exception e) {
            logger.error("发送失败,错误信息:{}.", e.getMessage());
        }
    }

    public String getServerRealIp() {
        HikariDataSource hikariDataSource = SpringBeanUtils.getBean(HikariDataSource.class);
        String jdbcUrl = hikariDataSource.getJdbcUrl();
        String realIp = jdbcUrl.substring(jdbcUrl.indexOf("//") + 2, jdbcUrl.lastIndexOf(":"));
        return realIp;
    }

    public Map<String, String> createHeaders(String clientId, String operationCode) {
        Map<String, String> headers = new HashMap<>();
        headers.put("ClientId", clientId);
        headers.put("OperationCode", operationCode);
        return headers;
    }

    public void requestElbowSampling(List<ElbowSamplingDto> elbowSamplingDtos, String cookie, boolean is103) {
        if (!CollectionUtils.isEmpty(elbowSamplingDtos)) {
            String serverRealIp = getServerRealIp();
            CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                try {
                    for (ElbowSamplingDto elbowSamplingDto : elbowSamplingDtos) {
                        if (elbowSamplingDto != null) {
                            doRequestElbowSampling(elbowSamplingDto, cookie, serverRealIp.equals("192.168.132.31") ? "10.81.132.33" : serverRealIp, is103);
                        }
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                return true;
            }).whenComplete((v, e) -> {
                if (e == null) {
                    logger.info(v.toString());
                } else {
                    logger.error("弯管检查-创建异常: " + e.getMessage());
                }
            });
        }
    }

    public void doRequestElbowSampling(ElbowSamplingDto elbowSamplingDto, String cookie, String serverRealIp, boolean is103) {
        String baseUrl = "http://" + serverRealIp + ":5200/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/create";
        String baseUrl103 = "http://" + serverRealIp + ":5200/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/create/103";
        Map<String, String> headers = new HashMap<>();
        headers.put("Cookie", cookie);
        HttpClientUtils.post(is103 ? baseUrl103 : baseUrl, headers, elbowSamplingDto);
    }

    @Override
    public String createWeldQcTask(WeldQcTaskDto weldQcTaskDto) {
        return beginBefSessionWithTransaction(new CallBackReturn<String>() {
            @Override
            public String execute() {
                Boolean normal = weldQcTaskDto.getNormal();
                String qcTaskType = weldQcTaskDto.getQcTaskType();
                String qcFormTemplateId = weldQcTaskDto.getQcFormTemplateId();
                String dispatchOrderId = weldQcTaskDto.getDispatchOrderId();
                String qcStandardId = weldQcTaskDto.getQcStandardId();
                String actualStandardId = weldQcTaskDto.getActualStandardId();
                String actualStandardName = weldQcTaskDto.getActualStandardName();

                if (StringUtils.isAnyBlank(qcTaskType, qcFormTemplateId, dispatchOrderId, qcStandardId) && !normal) {
                    throw new RuntimeException("参数有误!");
                }
                checkExistById(qcFormTemplateId, NameSpaceEnum.QcFormTemplate);
                QcFormTemplate qcFormTemplate = getById(qcFormTemplateId, NameSpaceEnum.QcFormTemplate, new BaseConverter<QcFormTemplate>() {
                });
                //"2":"普通质检",  "3":"自检",  "4":"首检", "5": "抽检",  "6": "互检"
                QcTaskTypeRecord qcTaskTypeRecord = QcTaskTypeRecord.valueOfStatus(qcTaskType);
                QcTask qcTask = null;
                if (!normal) {
                    checkExistById(dispatchOrderId, NameSpaceEnum.dispatchOrder);
                    checkExistById(qcStandardId, NameSpaceEnum.DGMOMGLYJYZZJY);

                    QcTask qcTaskFromDb = getOneByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("dispatchOrderId", "qcFormTemplateId", "qcStandardId", "qcTaskType"), Arrays.asList(dispatchOrderId, qcFormTemplateId, qcStandardId, qcTaskTypeRecord.status)), new BaseConverter<QcTask>() {
                    });
                    if (qcTaskFromDb != null) {
                        return qcTaskFromDb.getId();
                    }
                    DispatchOrder dispatchOrder = getDispatchOrderById(dispatchOrderId);
                    dispatchOrder.setInspectionStandardsId(qcStandardId);

                    String qcTaskStatus = dispatchOrder.getQcTaskStatus();
                    if ("2".equals(qcTaskStatus)) {
                        throw new RuntimeException("当前状态为已检查完成!");
                    }
                    dispatchOrder.setQcTaskStatus("1");
                    switch (qcTaskTypeRecord) {
                        case FIRST:
                            dispatchOrder.setFirstQcTemplateId(qcFormTemplateId);
                            break;
                        case SELF:
                            dispatchOrder.setSelfQcTemplateId(qcFormTemplateId);
                            break;
                        case MUTUAL:
                            dispatchOrder.setMutualQcTemplateId(qcFormTemplateId);
                            break;
                        case NORMAL:
                            dispatchOrder.setQcFormId(qcFormTemplateId);
                            break;
                        case SAMPLING:
                            dispatchOrder.setSpotQcTemplateId(qcFormTemplateId);
                            break;
                        default:
                            break;
                    }
                    QcStandard qcStandard = getById(qcStandardId, NameSpaceEnum.DGMOMGLYJYZZJY, new BaseConverter<QcStandard>() {
                    });
                    qcTask = getQcTask(dispatchOrder, qcStandard, qcFormTemplate, qcTaskTypeRecord);
                    qcTask.setActualStandardId(actualStandardId);
                    qcTask.setActualStandardName(actualStandardName);

                    save(dispatchOrder, NameSpaceEnum.dispatchOrder);
                } else {

                    DispatchOrder dispatchOrder = getDispatchOrderById(dispatchOrderId);
                    QcStandard qcStandard = getById(qcStandardId, NameSpaceEnum.DGMOMGLYJYZZJY, new BaseConverter<QcStandard>() {
                    });

                    qcTask = getQcTask(dispatchOrder, qcStandard, qcFormTemplate, qcTaskTypeRecord);
                    qcTask.setJobNumber(StringUtils.isBlank(qcTask.getJobNumber()) ? weldQcTaskDto.getJobNumber() : qcTask.getJobNumber());
                    qcTask.setPartDrawingNumber(StringUtils.isBlank(qcTask.getPartDrawingNumber()) ? weldQcTaskDto.getPartsDrawingNumber() : qcTask.getPartDrawingNumber());
                    qcTask.setActualStandardId(actualStandardId);
                    qcTask.setActualStandardName(actualStandardName);
                    qcTask.setMomWorkshopId(StringUtils.isBlank(qcTask.getMomWorkshopId()) ? getWorkShopIdByShortName(weldQcTaskDto.getWorkShopName()) : qcTask.getMomWorkshopId());


                }
                save(qcTask, NameSpaceEnum.WeldQcTask);
                return qcTask.getId();
            }
        });
    }

    @Override
    public void dispatchOrderEdit(List<DispatchOrderEdit> dispatchOrderEdits) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (DispatchOrderEdit dispatchOrderEdit : dispatchOrderEdits) {
                    String id = dispatchOrderEdit.getId();
                    if (StringUtils.isBlank(id)) {
                        throw new RuntimeException("id不能为空!");
                    }
                    checkExistById(id, NameSpaceEnum.dispatchOrder);

                    DispatchOrderEdit dispatchOrderFromDb = getById(id, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrderEdit>() {
                    });

                    String productionStatus = dispatchOrderFromDb.getProductionStatus();
                    String productionStatusReq = dispatchOrderEdit.getProductionStatus();
                    if (StringUtils.isBlank(productionStatusReq)) {
                        switch (productionStatus) {
                            case "WKG":
                                productionStatus = "0";
                                break;
                            case "YKG":
                                productionStatus = "1";
                                break;
                            case "YWG":
                                productionStatus = "2";
                                break;
                            case "YZT":
                                productionStatus = "3";
                                break;
                            case "GB":
                                productionStatus = "4";
                                break;
                            case "JS":
                                productionStatus = "5";
                                break;
                            default:
                                break;
                        }
                        dispatchOrderEdit.setProductionStatus(productionStatus);
                    }
                    save(dispatchOrderEdit, NameSpaceEnum.dispatchOrder);

                    DoEditLog doEditLog = new DoEditLog();
                    doEditLog.setDispatchOrderId(id);
                    doEditLog.setAfterEdit(JSON.toJSONString(dispatchOrderEdit));
                    doEditLog.setBeforeEdit(JSON.toJSONString(dispatchOrderFromDb));
                    save(doEditLog, NameSpaceEnum.DoEditLog);
                }
            }
        });
    }

    public void generateQcTask(QcProjectModel qcProjectModel) {
        logger.error("generateQcTask begin...");
        List<QcTask> qcTasks = new ArrayList<>();
        Set<String> dispatchOrderIds = getDispatchOrderIds(qcProjectModel);
        if (CollectionUtils.isEmpty(dispatchOrderIds)) {
            return;
        }
        logger.error("派工单数量：" + dispatchOrderIds.size());
        for (String dispatchOrderId : dispatchOrderIds) {
            DispatchOrder dispatchOrder = getDispatchOrderById(dispatchOrderId);
            if (dispatchOrder == null) {
                getBqlExecuter().executeBqlStatement(deleteWeldQcTaskByDispatchOrderId, Arrays.asList(NameSpaceEnum.WeldQcTask.getMetaId())
                        , getBqlExecuter().makeInParam("doIds", Arrays.asList(dispatchOrderId))
                );
                continue;
            }
            String inspectionStandardsId = dispatchOrder.getInspectionStandardsId();
            if (StringUtils.isBlank(inspectionStandardsId)) {
                continue;
            }
            QcStandard qcStandard = getById(inspectionStandardsId, NameSpaceEnum.DGMOMGLYJYZZJY, new BaseConverter<QcStandard>() {
            });
            if (Objects.isNull(qcStandard)) {
                continue;
            }
            //生成质检
            qcTaskGenerate(dispatchOrder, qcStandard, qcTasks);
            logger.error("当前已创建质检任务数量:{}", qcTasks.size());
        }
        logger.error("准备保存,总数量:{}", qcTasks.size());
        if (!qcTasks.isEmpty()) {
            batchSave(qcTasks, NameSpaceEnum.WeldQcTask);
        }
        logger.error("保存成功,总数量:{}", qcTasks.size());
        logger.error("generateQcTask end...");
    }

    @Override
    public List<FlawDetectModelVo> queryFlawDetectModel(String partsOrderPlanId) {
        return beginBefSession(new CallBackReturn<List<FlawDetectModelVo>>() {
            @Override
            public List<FlawDetectModelVo> execute() {
                String flawDetectWeldQcTaskSql = "select w.TASKSTATUS taskStatus,w.id weldQcTaskId, w.PARTORDERID partsOrderPlanId, w.WELDTYPENAME weldTypeName,w.WELDTYPEID weldTypeId,w.PDRAWINGNUMBER baseComponentDrawingNumber,w.SDRAWINGLNUMBER subComponentDrawingNumber,w.BASEMETAL baseMaterial,w.SONMETAL subMaterial,w.BASEMETALDIAMETER baseExternalDiameter,w.SONMETALDIAMETER subExternalDiameter,w.BASEMETALTHICKNESS baseWallThickness,w.SONMETALTHICKNESS subWallThickness,w.WELDTOTALNUM weldNum,w.FLAWNODE flawDetectNodeName,w.FLAWTYPE flawDetectModeName,w.FLAWPROCESSCODE flawDetectProcessCode,w.FLAWPROCESSID flawDetectProcessId,w.QCSTANDARDID qcStandardsId,w.QCSTANDARDNAME qcStandardsName,w.SAMPLINGPROPORTION samplingRatio from DGMOMPTWELDQCTASK w where w.PARTORDERID = '" + partsOrderPlanId + "' and w.QCTASKTYPE = '" + QcTaskTypeRecord.FLAW_DETECT.status + "'";
                List<FlawDetectModelVo> flawDetectModelVos = sqlQuery(flawDetectWeldQcTaskSql, new BaseConvertToList<FlawDetectModelVo>() {
                });
                if (!CollectionUtils.isEmpty(flawDetectModelVos)) {
                    flawDetectModelVos.forEach(x -> {
                        String taskStatus = x.getTaskStatus();
                        if (QcTaskStatus.LRWG.equals(taskStatus) || QcTaskStatus.PPWG.equals(taskStatus)) {
                            x.setModifiable(1);
                        }
                    });
                    return flawDetectModelVos;
                }

                setFlawDetectModel(flawDetectModelVos, partsOrderPlanId);
                return flawDetectModelVos;
            }
        });
    }

    public void setFlawDetectModel(List<FlawDetectModelVo> flawDetectModelVos, String partsOrderPlanId) {
        String partTypeAndFacStandardSql = "select distinct p.id partsTypeId,p.MOMPARTTYPE partsTypeName,p.MOMWORKSHOP workshopId,pm.FACSTANDARDID facStandardId,pm.FACSTANDARDNAME facStandardName,scgl.SSBJID ssbjId from DGMOMPTDGFGMPARTTYPE p,DGMOMPTDGYJYPARTMATE s, DGMOMPTDGMOMGLCLFSCGL scgl,DGMOMPTQCPROJECTMODEL pm where (p.MOMDATASTATE is null or p.MOMDATASTATE = '0') and (s.MOMDATASTATE is null or s.MOMDATASTATE = '0') and p.id = s.PARENTID and p.MOMDATATYPE = '质量' and s.MOMPARTNAME = scgl.MOMPARTSDRAWINGNAME and p.MOMWORKSHOP = scgl.MOMWORKSHOPLD and scgl.qcProjectModelID = pm.id and scgl.id = '" + partsOrderPlanId + "'";
        List<PartTypeAndFacStandard> partTypeAndFacStandards = sqlQuery(partTypeAndFacStandardSql, new BaseConvertToList<PartTypeAndFacStandard>() {
        });
        if (CollectionUtils.isEmpty(partTypeAndFacStandards)) {
            throw new RuntimeException("通过部件订单ID[" + partsOrderPlanId + "],查询不到部件质量类型或制造标准.");
        }
        PartTypeAndFacStandard partTypeAndFacStandard = partTypeAndFacStandards.get(0);
        String partsTypeId = partTypeAndFacStandard.getPartsTypeId();
        String baseSql = "select fd.weldType weldTypeId,fd.MATCHINGRULES matchingRules,fd.flawDetectNode flawDetectNodeId,tsn.MOMTSNODE flawDetectNodeName,fd.flawDetectMode flawDetectModeId,tsm.MOMTSMETHOD flawDetectModeName,fd.processCode flawDetectProcessId,sp.MOMPROCESSNAME flawDetectProcessCode,fd.samplingRatio samplingRatio,wd.MOMWELDTYPENAME weldTypeName,c.DRAWING baseComponentDrawingNumber,c.MRL baseMaterial,c.DIAMETER baseExternalDiameter,c.WALLTHICK baseWallThickness ,c.QTY qty,bom.MOMLEVELCODE levelCode from DGMOMPTDGFGMCOMPONENT c, DGMOMPTFLAWDETECTCONFIG fd,DGMOMPTDGMOMFGMWELDTYPE wd,DGMOMPTDGYJYSTANDARDPROCESS sp,DGMOMPTDGMOMFGMTSMETHOD tsm,DGMOMPTDGMOMFGMTSNODE tsn, DGMOMPTDGYJYPARTCATEGORY pc,DGMOMPTDGFGMBOM bom where fd.FACSTANDARDS like '%" + partTypeAndFacStandard.getFacStandardId() + "%' and fd.partsType = '" + partsTypeId + "' and fd.workshopId = '" + partTypeAndFacStandard.getWorkshopId() + "' and c.SSBJGUID = '" + partTypeAndFacStandard.getSsbjId() + "' and c.id = bom.MOMCOMPONENTGID and fd.weldtype = wd.id and fd.flawDetectNode = tsn.id and fd.flawDetectMode = tsm.id and fd.processCode = sp.id and fd.baseMaterial = pc.id and pc.MOMCOMPONENTTYPENAME = nvl(c.LJLB,c.PLMNAME) and pc.MOMFACTORY = fd.workshopId and (tsm.MOMDATASTATE = '0' or tsm.MOMDATASTATE is null) and (tsn.MOMDATASTATE = '0' or tsn.MOMDATASTATE is null) and (pc.MOMDATASTATE = '0' or pc.MOMDATASTATE is null) and (sp.MOMDATASTATE = '0' or sp.MOMDATASTATE is null) and (wd.MOMDATASTATE = '0' or wd.MOMDATASTATE is null)";
        String subSql = "select fd.weldType weldTypeId,fd.MATCHINGRULES matchingRules,fd.flawDetectNode flawDetectNodeId,tsn.MOMTSNODE flawDetectNodeName,fd.flawDetectMode flawDetectModeId,tsm.MOMTSMETHOD flawDetectModeName,fd.processCode flawDetectProcessId,sp.MOMPROCESSNAME flawDetectProcessCode,fd.samplingRatio samplingRatio,wd.MOMWELDTYPENAME weldTypeName,c.DRAWING subComponentDrawingNumber,c.MRL subMaterial,c.DIAMETER subExternalDiameter,c.WALLTHICK subWallThickness,c.QTY qty,bom.MOMLEVELCODE levelCode from DGMOMPTDGFGMCOMPONENT c, DGMOMPTFLAWDETECTCONFIG fd,DGMOMPTDGMOMFGMWELDTYPE wd,DGMOMPTDGYJYSTANDARDPROCESS sp,DGMOMPTDGMOMFGMTSMETHOD tsm,DGMOMPTDGMOMFGMTSNODE tsn, DGMOMPTDGYJYPARTCATEGORY pc,DGMOMPTDGFGMBOM bom where fd.FACSTANDARDS like '%" + partTypeAndFacStandard.getFacStandardId() + "%' and fd.partsType = '" + partsTypeId + "' and fd.workshopId = '" + partTypeAndFacStandard.getWorkshopId() + "' and c.SSBJGUID = '" + partTypeAndFacStandard.getSsbjId() + "' and c.id = bom.MOMCOMPONENTGID and fd.weldtype = wd.id and fd.flawDetectNode = tsn.id and fd.flawDetectMode = tsm.id and fd.processCode = sp.id and fd.SUBMATERIAL = pc.id and pc.MOMCOMPONENTTYPENAME = nvl(c.LJLB,c.PLMNAME) and pc.MOMFACTORY = fd.workshopId and (tsm.MOMDATASTATE = '0' or tsm.MOMDATASTATE is null) and (tsn.MOMDATASTATE = '0' or tsn.MOMDATASTATE is null) and (pc.MOMDATASTATE = '0' or pc.MOMDATASTATE is null) and (sp.MOMDATASTATE = '0' or sp.MOMDATASTATE is null) and (wd.MOMDATASTATE = '0' or wd.MOMDATASTATE is null)";
        List<FlawDetectModelVo> baseFlawDetectModelVos = sqlQuery(baseSql, new BaseConvertToList<FlawDetectModelVo>() {
        });
        List<FlawDetectModelVo> subFlawDetectModelVos = sqlQuery(subSql, new BaseConvertToList<FlawDetectModelVo>() {
        });

        if (CollectionUtils.isEmpty(baseFlawDetectModelVos)
                || CollectionUtils.isEmpty(subFlawDetectModelVos)
                || baseFlawDetectModelVos.stream().anyMatch(x -> x.getSamplingRatio() == null || StringUtils.isAnyBlank(x.getLevelCode(), x.getWeldTypeId(), x.getBaseComponentDrawingNumber(), x.getFlawDetectModeId(), x.getFlawDetectNodeId(), x.getFlawDetectProcessId()))
                || subFlawDetectModelVos.stream().anyMatch(x -> x.getSamplingRatio() == null || StringUtils.isAnyBlank(x.getLevelCode(), x.getWeldTypeId(), x.getSubComponentDrawingNumber(), x.getFlawDetectModeId(), x.getFlawDetectNodeId(), x.getFlawDetectProcessId()))
        ) {
            throw new RuntimeException("未查询到非常规探伤数据.");
        }

        for (FlawDetectModelVo baseFlawDetectModelVo : baseFlawDetectModelVos) {
            List<FlawDetectModelVo> fdmvs = new ArrayList<>();
            baseFlawDetectModelVo.setPartsOrderPlanId(partsOrderPlanId);
            baseFlawDetectModelVo.setPartsTypeId(partsTypeId);
            List<FlawDetectModelVo> matchingSubFlawDetectModelVos = getMatchingFlawDetectModels(subFlawDetectModelVos, baseFlawDetectModelVo);
            if (matchingSubFlawDetectModelVos.isEmpty()) {
                continue;
            }
            handleMatchingFlawDetectModel(fdmvs, baseFlawDetectModelVo, matchingSubFlawDetectModelVos);
            setQcStandard(fdmvs, partTypeAndFacStandard);
            flawDetectModelVos.addAll(fdmvs);
        }
    }

    public void setFlawDetectModel(List<FlawDetectModelVo> flawDetectModelVos, String partsOrderPlanId, String facStandardId) {
        String partTypeAndFacStandardSql = "select distinct p.id partsTypeId,p.MOMPARTTYPE partsTypeName,p.MOMWORKSHOP workshopId,scgl.SSBJID ssbjId from DGMOMPTDGFGMPARTTYPE p,DGMOMPTDGYJYPARTMATE s, DGMOMPTDGMOMGLCLFSCGL scgl where (p.MOMDATASTATE is null or p.MOMDATASTATE = '0') and (s.MOMDATASTATE is null or s.MOMDATASTATE = '0') and p.id = s.PARENTID and p.MOMDATATYPE = '质量' and s.MOMPARTNAME = scgl.MOMPARTSDRAWINGNAME and p.MOMWORKSHOP = scgl.MOMWORKSHOPLD and scgl.id = '" + partsOrderPlanId + "'";
        List<PartTypeAndFacStandard> partTypeAndFacStandards = sqlQuery(partTypeAndFacStandardSql, new BaseConvertToList<PartTypeAndFacStandard>() {
        });
        if (CollectionUtils.isEmpty(partTypeAndFacStandards)) {
            throw new RuntimeException("通过部件订单ID[" + partsOrderPlanId + "],查询不到部件质量类型或制造标准.");
        }
        PartTypeAndFacStandard partTypeAndFacStandard = partTypeAndFacStandards.get(0);
        String partsTypeId = partTypeAndFacStandard.getPartsTypeId();
        String baseSql = "select fd.weldType weldTypeId,fd.MATCHINGRULES matchingRules,fd.flawDetectNode flawDetectNodeId,tsn.MOMTSNODE flawDetectNodeName,fd.flawDetectMode flawDetectModeId,tsm.MOMTSMETHOD flawDetectModeName,fd.processCode flawDetectProcessId,sp.MOMPROCESSNAME flawDetectProcessCode,fd.samplingRatio samplingRatio,wd.MOMWELDTYPENAME weldTypeName,c.DRAWING baseComponentDrawingNumber,c.MRL baseMaterial,c.DIAMETER baseExternalDiameter,c.WALLTHICK baseWallThickness ,c.QTY qty,bom.MOMLEVELCODE levelCode from DGMOMPTDGFGMCOMPONENT c, DGMOMPTFLAWDETECTCONFIG fd,DGMOMPTDGMOMFGMWELDTYPE wd,DGMOMPTDGYJYSTANDARDPROCESS sp,DGMOMPTDGMOMFGMTSMETHOD tsm,DGMOMPTDGMOMFGMTSNODE tsn, DGMOMPTDGYJYPARTCATEGORY pc,DGMOMPTDGFGMBOM bom where fd.FACSTANDARDS like '%" + facStandardId + "%' and fd.partsType = '" + partsTypeId + "' and fd.workshopId = '" + partTypeAndFacStandard.getWorkshopId() + "' and c.SSBJGUID = '" + partTypeAndFacStandard.getSsbjId() + "' and c.id = bom.MOMCOMPONENTGID and fd.weldtype = wd.id and fd.flawDetectNode = tsn.id and fd.flawDetectMode = tsm.id and fd.processCode = sp.id and fd.baseMaterial = pc.id and pc.MOMCOMPONENTTYPENAME = nvl(c.LJLB,c.PLMNAME) and pc.MOMFACTORY = fd.workshopId and (tsm.MOMDATASTATE = '0' or tsm.MOMDATASTATE is null) and (tsn.MOMDATASTATE = '0' or tsn.MOMDATASTATE is null) and (pc.MOMDATASTATE = '0' or pc.MOMDATASTATE is null) and (sp.MOMDATASTATE = '0' or sp.MOMDATASTATE is null) and (wd.MOMDATASTATE = '0' or wd.MOMDATASTATE is null)";
        String subSql = "select fd.weldType weldTypeId,fd.MATCHINGRULES matchingRules,fd.flawDetectNode flawDetectNodeId,tsn.MOMTSNODE flawDetectNodeName,fd.flawDetectMode flawDetectModeId,tsm.MOMTSMETHOD flawDetectModeName,fd.processCode flawDetectProcessId,sp.MOMPROCESSNAME flawDetectProcessCode,fd.samplingRatio samplingRatio,wd.MOMWELDTYPENAME weldTypeName,c.DRAWING subComponentDrawingNumber,c.MRL subMaterial,c.DIAMETER subExternalDiameter,c.WALLTHICK subWallThickness,c.QTY qty,bom.MOMLEVELCODE levelCode from DGMOMPTDGFGMCOMPONENT c, DGMOMPTFLAWDETECTCONFIG fd,DGMOMPTDGMOMFGMWELDTYPE wd,DGMOMPTDGYJYSTANDARDPROCESS sp,DGMOMPTDGMOMFGMTSMETHOD tsm,DGMOMPTDGMOMFGMTSNODE tsn, DGMOMPTDGYJYPARTCATEGORY pc,DGMOMPTDGFGMBOM bom where fd.FACSTANDARDS like '%" + facStandardId + "%' and fd.partsType = '" + partsTypeId + "' and fd.workshopId = '" + partTypeAndFacStandard.getWorkshopId() + "' and c.SSBJGUID = '" + partTypeAndFacStandard.getSsbjId() + "' and c.id = bom.MOMCOMPONENTGID and fd.weldtype = wd.id and fd.flawDetectNode = tsn.id and fd.flawDetectMode = tsm.id and fd.processCode = sp.id and fd.SUBMATERIAL = pc.id and pc.MOMCOMPONENTTYPENAME = nvl(c.LJLB,c.PLMNAME) and pc.MOMFACTORY = fd.workshopId and (tsm.MOMDATASTATE = '0' or tsm.MOMDATASTATE is null) and (tsn.MOMDATASTATE = '0' or tsn.MOMDATASTATE is null) and (pc.MOMDATASTATE = '0' or pc.MOMDATASTATE is null) and (sp.MOMDATASTATE = '0' or sp.MOMDATASTATE is null) and (wd.MOMDATASTATE = '0' or wd.MOMDATASTATE is null)";
        List<FlawDetectModelVo> baseFlawDetectModelVos = sqlQuery(baseSql, new BaseConvertToList<FlawDetectModelVo>() {
        });
        List<FlawDetectModelVo> subFlawDetectModelVos = sqlQuery(subSql, new BaseConvertToList<FlawDetectModelVo>() {
        });

        if (CollectionUtils.isEmpty(baseFlawDetectModelVos)
                || CollectionUtils.isEmpty(subFlawDetectModelVos)
                || baseFlawDetectModelVos.stream().anyMatch(x -> x.getSamplingRatio() == null || StringUtils.isAnyBlank(x.getLevelCode(), x.getWeldTypeId(), x.getBaseComponentDrawingNumber(), x.getFlawDetectModeId(), x.getFlawDetectNodeId(), x.getFlawDetectProcessId()))
                || subFlawDetectModelVos.stream().anyMatch(x -> x.getSamplingRatio() == null || StringUtils.isAnyBlank(x.getLevelCode(), x.getWeldTypeId(), x.getSubComponentDrawingNumber(), x.getFlawDetectModeId(), x.getFlawDetectNodeId(), x.getFlawDetectProcessId()))
        ) {
            return;
        }

        for (FlawDetectModelVo baseFlawDetectModelVo : baseFlawDetectModelVos) {
            List<FlawDetectModelVo> fdmvs = new ArrayList<>();
            baseFlawDetectModelVo.setPartsOrderPlanId(partsOrderPlanId);
            baseFlawDetectModelVo.setPartsTypeId(partsTypeId);
            List<FlawDetectModelVo> matchingSubFlawDetectModelVos = getMatchingFlawDetectModels(subFlawDetectModelVos, baseFlawDetectModelVo);
            handleMatchingFlawDetectModel(fdmvs, baseFlawDetectModelVo, matchingSubFlawDetectModelVos);
            setQcStandard(fdmvs, partTypeAndFacStandard);
            flawDetectModelVos.addAll(fdmvs);
        }
    }

    @Override
    public void synchronizedFlawDetectModel(List<FlawDetectModelVo> flawDetectModelVos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                handleSynchronizedFlawDetectModel(flawDetectModelVos);
            }
        });
    }

    public void handleSynchronizedFlawDetectModel(List<FlawDetectModelVo> flawDetectModelVos) {
        if (flawDetectModelVos.stream().anyMatch(x -> StringUtils.isAnyBlank(x.getFlawDetectNodeName(), x.getFlawDetectModeName()
                        , x.getFlawDetectProcessId(), x.getWeldTypeId(), x.getBaseComponentDrawingNumber()
                        , x.getQcStandardsId(), x.getFlawDetectProcessId(), x.getPartsOrderPlanId()
                ) || x.getSamplingRatio() == null || x.getSamplingRatio() < 0 || x.getSamplingRatio() > 100
                        || x.getWeldNum() == null || x.getWeldNum() < 0
        )) {
            throw new RuntimeException("参数异常.");
        }
        List<QcFlawDetectTask> qcFlawDetectTasks = new ArrayList<>();
        String userId = CAFContext.current.getUserId();
        String userName = getUserNamesByIds(Arrays.asList(userId));
        IEntityData partsOrderPlan = getById(flawDetectModelVos.get(0).getPartsOrderPlanId(), NameSpaceEnum.DGMOMGLCLFSCGL);
        for (FlawDetectModelVo flawDetectModelVo : flawDetectModelVos) {
            String weldQcTaskId = flawDetectModelVo.getWeldQcTaskId();
            boolean alreadySync = StringUtils.isNotBlank(weldQcTaskId);
            if (alreadySync) {
                checkExistById(weldQcTaskId, NameSpaceEnum.WeldQcTask);
            }
            QcFlawDetectTask qcFlawDetectTask = alreadySync ? getById(weldQcTaskId, NameSpaceEnum.WeldQcTask, new BaseConverter<QcFlawDetectTask>() {
            }) : new QcFlawDetectTask();
            buildQcFlawDetect(userId, userName, flawDetectModelVo, qcFlawDetectTask);
            if (!alreadySync) {
                setBasePartsOrderPlanData(partsOrderPlan, qcFlawDetectTask);
                setQcFormTemplate(flawDetectModelVo, qcFlawDetectTask);
            }
            qcFlawDetectTasks.add(qcFlawDetectTask);
        }
        batchSave(qcFlawDetectTasks, NameSpaceEnum.WeldQcTask);
    }

    private void setBasePartsOrderPlanData(IEntityData partsOrderPlan, QcFlawDetectTask qcFlawDetectTask) {
        qcFlawDetectTask.setJobNumber((String) partsOrderPlan.getValue("momJobNumber"));
        qcFlawDetectTask.setPartDrawingName((String) partsOrderPlan.getValue("momPartsDrawingName"));
        qcFlawDetectTask.setPartDrawingNumber((String) partsOrderPlan.getValue("momPartsDrawingNumber"));
        qcFlawDetectTask.setProjectName((String) partsOrderPlan.getValue("momProjectName"));
        qcFlawDetectTask.setMomWorkshopId((String) partsOrderPlan.getValue("MomWorkshopld"));
    }

    public void setQcFormTemplate(FlawDetectModelVo flawDetectModelVo, QcFlawDetectTask qcFlawDetectTask) {
        String partsTypeId = flawDetectModelVo.getPartsTypeId();
        String flawDetectModeName = flawDetectModelVo.getFlawDetectModeName();
        IEntityData qcFormTemplate = getOneByEntityFilter(NameSpaceEnum.QcFormTemplate, getEntityFilter(Arrays.asList("hasDisable", "partTypeId", "flawDetecTypeName"), Arrays.asList("0", partsTypeId, flawDetectModeName)));
        if (qcFormTemplate == null) {
            throw new RuntimeException("通过部件类型id[" + partsTypeId + "],探伤方式[" + flawDetectModeName + "],查询不到质检表单模版.");
        }
        qcFlawDetectTask.setQcFormTemplateId(qcFormTemplate.getID());
        qcFlawDetectTask.setQcFormTemplateName((String) qcFormTemplate.getValue("name"));
    }

    private void buildQcFlawDetect(String userId, String userName, FlawDetectModelVo flawDetectModelVo, QcFlawDetectTask qcFlawDetectTask) {
        qcFlawDetectTask.setRemark(flawDetectModelVo.getRemark());
        qcFlawDetectTask.setFlawNode(flawDetectModelVo.getFlawDetectNodeName());
        qcFlawDetectTask.setFlawType(flawDetectModelVo.getFlawDetectModeName());
        qcFlawDetectTask.setBaseMetal(flawDetectModelVo.getBaseMaterial());
        qcFlawDetectTask.setBaseMetalDiameter(flawDetectModelVo.getBaseExternalDiameter());
        qcFlawDetectTask.setBaseMetalThickness(flawDetectModelVo.getBaseWallThickness());
        qcFlawDetectTask.setSonMetal(flawDetectModelVo.getSubMaterial());
        qcFlawDetectTask.setSonMetalDiameter(flawDetectModelVo.getSubExternalDiameter());
        qcFlawDetectTask.setSonMetalThickness(flawDetectModelVo.getSubWallThickness());
        qcFlawDetectTask.setPDrawingNumber(flawDetectModelVo.getBaseComponentDrawingNumber());
        qcFlawDetectTask.setComponentDrawingNumber(flawDetectModelVo.getBaseComponentDrawingNumber());
        qcFlawDetectTask.setSDrawinglNumber(flawDetectModelVo.getSubComponentDrawingNumber());
        qcFlawDetectTask.setDeclaranter(userName);
        qcFlawDetectTask.setDeclaranterId(userId);
        qcFlawDetectTask.setDeclarantTime(new Date());
        qcFlawDetectTask.setDispatchTime(new Date());
        qcFlawDetectTask.setDispatchWorker(userName);
        qcFlawDetectTask.setCurrentWorker(userName);
        qcFlawDetectTask.setTaskStatus(QcTaskStatus.YPG.status);

        qcFlawDetectTask.setWeldTotalNum(flawDetectModelVo.getWeldNum());
        qcFlawDetectTask.setWeldTypeId(flawDetectModelVo.getWeldTypeId());
        qcFlawDetectTask.setWeldTypeName(flawDetectModelVo.getWeldTypeName());
        qcFlawDetectTask.setFlawProcessId(flawDetectModelVo.getFlawDetectProcessId());
        qcFlawDetectTask.setFlawProcessCode(flawDetectModelVo.getFlawDetectProcessCode());
        qcFlawDetectTask.setQcStandardId(flawDetectModelVo.getQcStandardsId());
        qcFlawDetectTask.setQcStandardName(flawDetectModelVo.getQcStandardsName());
        qcFlawDetectTask.setSamplingProportion(flawDetectModelVo.getSamplingRatio());
        qcFlawDetectTask.setQcTaskType(QcTaskTypeRecord.FLAW_DETECT.status);
        qcFlawDetectTask.setPartOrderId(flawDetectModelVo.getPartsOrderPlanId());
        qcFlawDetectTask.setGroovePicId(flawDetectModelVo.getGroovePicId());
        qcFlawDetectTask.setWeldPicId(flawDetectModelVo.getWeldPicId());
    }

    public String getUserNamesByIds(List<String> userIds) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.GspUser.getNameSpace());
        List<IEntityData> iEntityDataList = lcp.query(getEntityFilterIn("ID", userIds));
        BaseConverter<User> userBaseConverter = new BaseConverter<User>() {
        };
        List<User> users = userBaseConverter.convertList(iEntityDataList);
        return users.isEmpty() ? "" : users.stream().map(User::getName).distinct().collect(Collectors.joining(","));
    }

    private void handleMatchingFlawDetectModel(List<FlawDetectModelVo> flawDetectModelVos, FlawDetectModelVo baseFlawDetectModelVo, List<FlawDetectModelVo> matchingSubFlawDetectModelVos) {
        for (FlawDetectModelVo matchingSubFlawDetectModelVo : matchingSubFlawDetectModelVos) {
            FlawDetectModelVo result = new FlawDetectModelVo();
            baseFlawDetectModelVo.setSubMaterial(matchingSubFlawDetectModelVo.getSubMaterial());
            baseFlawDetectModelVo.setSubExternalDiameter(matchingSubFlawDetectModelVo.getSubExternalDiameter());
            baseFlawDetectModelVo.setSubComponentDrawingNumber(matchingSubFlawDetectModelVo.getSubComponentDrawingNumber());
            baseFlawDetectModelVo.setSubWallThickness(matchingSubFlawDetectModelVo.getSubWallThickness());
            baseFlawDetectModelVo.setWeldNum(matchingSubFlawDetectModelVo.getQty() == null ? baseFlawDetectModelVo.getQty() : matchingSubFlawDetectModelVo.getQty());
            BeanUtils.copyProperties(baseFlawDetectModelVo, result);
            flawDetectModelVos.add(result);
        }
    }

    private List<FlawDetectModelVo> getMatchingFlawDetectModels(List<FlawDetectModelVo> subFlawDetectModelVos, FlawDetectModelVo baseFlawDetectModelVo) {
        //匹配规则 (1:全匹配,2:本级匹配,3:子级匹配)
        String matchingRules = baseFlawDetectModelVo.getMatchingRules();
        List<FlawDetectModelVo> matchingSubFlawDetectModelVos = new ArrayList<>();
        if ("1".equals(matchingRules)) {
            matchingSubFlawDetectModelVos = subFlawDetectModelVos;
        } else if ("2".equals(matchingRules)) {
            matchingSubFlawDetectModelVos = subFlawDetectModelVos.stream().filter(x -> x.getLevelCode().length() == baseFlawDetectModelVo.getLevelCode().length()).collect(Collectors.toList());
        } else if ("3".equals(matchingRules)) {
            matchingSubFlawDetectModelVos = subFlawDetectModelVos.stream().filter(x -> x.getLevelCode().substring(0, x.getLevelCode().length() - 4).equals(baseFlawDetectModelVo.getLevelCode())).collect(Collectors.toList());
        }
        return matchingSubFlawDetectModelVos;
    }

    public void setQcStandard(List<FlawDetectModelVo> flawDetectModelVos, PartTypeAndFacStandard partTypeAndFacStandard) {
        String sql = "select distinct fd.QCSTANDARDID id,fd.QCSTANDARDNAME name from DGMOMPTFPIS f,DGMOMPTFPISDETAIL fd where f.id = fd.FPISID and f.PARTTYPEID = '" + partTypeAndFacStandard.getPartsTypeId() + "' and f.FACSTANDARDID = '" + partTypeAndFacStandard.getFacStandardId() + "' and fd.PROCESSID = '%s'";
        for (FlawDetectModelVo flawDetectModelVo : flawDetectModelVos) {
            String flawDetectProcessId = flawDetectModelVo.getFlawDetectProcessId();
            List<QcStandard> qcStandards = sqlQuery(String.format(sql, flawDetectProcessId), new BaseConvertToList<QcStandard>() {
            });
            if (!CollectionUtils.isEmpty(qcStandards)) {
                QcStandard qcStandard = qcStandards.get(0);
                flawDetectModelVo.setQcStandardsId(qcStandard.getId());
                flawDetectModelVo.setQcStandardsName(qcStandard.getName());
            }
        }
    }

    @NotNull
    private Set<String> getDispatchOrderIds(QcProjectModel qcProjectModel) {
        Set<String> dispatchOrderIds = new HashSet<>();
        List<ComponentGroup> componentGroups = qcProjectModel.getComponentGroups();
        for (ComponentGroup componentGroup : componentGroups) {
            List<QpmDoQt> qpmDoQts = componentGroup.getQpmDoQts();
            for (QpmDoQt qpmDoQt : qpmDoQts) {
                String dispatchOrderId = qpmDoQt.getDispatchOrderId();
                String[] ids = dispatchOrderId.split(",");
                for (String id : ids) {
                    dispatchOrderIds.add(id);
                }
            }
        }
        return dispatchOrderIds;
    }


    @Override
    public PartType queryPartTypeByDrawingName(String partDrawingName) {
        return beginBefSession(new CallBackReturn<PartType>() {
            @Override
            public PartType execute() {
                PartType partType = new PartType();
                checkExistById(partDrawingName, NameSpaceEnum.DGMOMGLCLFSCGL);
                IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
                IEntityData data = lcp.retrieve(partDrawingName).getData();
                String momworkshopld = (String) data.getValue("MomWorkshopld");
                String momPartsDrawingName = (String) data.getValue("momPartsDrawingName");
                queryPartType(partType, momPartsDrawingName, momworkshopld);
                return partType;
            }
        });
    }

    private void dynamicColumnSorting(List<QcTaskDto> qcTaskDtos, Set<String> allColumnNames) {
        for (QcTaskDto qcTaskDto : qcTaskDtos) {
            List<ProceduresProportion> proceduresProportions = qcTaskDto.getProceduresProportions();
            if (CollectionUtils.isEmpty(proceduresProportions)) {
                continue;
            }
            if (allColumnNames.size() != proceduresProportions.size()) {
                Set<String> currentColumnNames = proceduresProportions.stream().map(ProceduresProportion::getColumnName).collect(Collectors.toSet());
                List<String> newColumnNames = allColumnNames.stream().filter(s -> !currentColumnNames.contains(s)).collect(Collectors.toList());
                newColumnNames.stream().forEach(n -> proceduresProportions.add(new ProceduresProportion(n)));
            }
            qcTaskDto.setProceduresProportions(proceduresProportions.stream().sorted(Comparator.comparing(ProceduresProportion::getColumnName)).collect(Collectors.toList()));
        }
    }

    public String getWorkShopId(String partPlanOrderId) {
        checkExistById(partPlanOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        IEntityData data = lcp.retrieve(partPlanOrderId).getData();
        String momworkshopld = (String) data.getValue("MomWorkshopld");
        return momworkshopld;
    }

    public String getWorkShopIdByShortName(String workShopShortName) {
        IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.GCJMSYMGCGL, getEntityFilter(Arrays.asList("MomFactoryShortName", "MomDataState"), Arrays.asList(workShopShortName, "0")));
        return oneByEntityFilter.getID();
    }

    public String getWorkShopShortName(String partPlanOrderId) {
        checkExistById(partPlanOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        IEntityData data = lcp.retrieve(partPlanOrderId).getData();
        String momworkshopld = (String) data.getValue("MomWorkshopld");
        IEntityData byId = getById(momworkshopld, NameSpaceEnum.GCJMSYMGCGL);
        return (String) byId.getValue("MomFactoryShortName");
    }

    public IEntityData getOrderIEntityData(String partPlanOrderId) {
        checkExistById(partPlanOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        IEntityData data = lcp.retrieve(partPlanOrderId).getData();
        return data;
    }

    public String getFacStandardIdByPartOrderId(String partOrderId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        RespectiveRetrieveResult retrieve = lcp.retrieve(partOrderId);
        IEntityData data = retrieve.getData();
        if (data != null) {
            if (data.getValue("qcProjectModelID") != null) {
                AssociationInfo qcProjectModelAssociationInfo = (AssociationInfo) data.getValue("qcProjectModelID");
                Object qcProjectModelID_facStandardId = qcProjectModelAssociationInfo.getValue("qcProjectModelID_facStandardId");
                if (qcProjectModelID_facStandardId != null) {
                    return (String) qcProjectModelID_facStandardId;
                }
            }
        }
        return "";
    }

    public void setProceduresProportionsForNewWeldDetail(List<QcTaskDto> qcTaskDtos, String partTypeId, String hasHydraulic
            , Set<String> columnNames, String facStandardId) {
        if ("0".equals(hasHydraulic)) {
            hasHydraulic = "1";
        } else {
            hasHydraulic = "0";
        }
        String mrlSql = "select distinct MOMMATERIALQUALITY from DGMOMPTDGMOMGLHQYCZGL where MOMDATASTATE = '0' and (MOMMATERIALQUALITY = '%s' or MOMYTHMATERIAL = '%s')  and ROWNUM = 1";
        String baseSamplingProportionsSql = "select distinct pw.MOMWELDPROCESSES weldProcessId, pw.MOMORDERNUMBER sortNo,tswh.STANDARDID standardId,tswh.STANDARDNAME standardName, tswh.MOMFLAWDETECTIONRATIO tsSamplingProportion, tswh.MOMFLAWDETECTIONPROCEDURE flawProcessId, tswh.MOMTSMETHOD flawTypeId, fm.MOMTSMETHOD flawTypeName, tswh.MOMTSNODE flawNodeId, gn.MOMTSNODE flawNodeName, tsgz.MOMDEFAULTSAMPLINGRATIO tsmxSamplingProportion from DGMOMPTDGYJYPARTANDWELD pw left join DGMOMPTDGMOMSAMPRATIOWJTSWH tswh on pw.id = tswh.MOMPARTANDWELD left join DGMOMPTDGMOMSAMRATITSGZ tsgz on tswh.ID = tsgz.MOMSAMPRATIOWJTSWH  and (tsgz.MOMDATASTATE is null or tsgz.MOMDATASTATE = 0) and (tsgz.MomBaseMaterialName1 is null or  REPLACE(tsgz.MomBaseMaterialName1, ' ', '')  = '%s') and (tsgz.MomBaseMaterialName2 is null or REPLACE(tsgz.MomBaseMaterialName2, ' ', '') = '%s') and (tsgz.MOMDIAMETERLOWERLIMIT1 is null or to_number(tsgz.MOMDIAMETERLOWERLIMIT1) <= '%s') and (tsgz.MOMDIAMETERUPPERLIMIT1 is null or to_number(tsgz.MOMDIAMETERUPPERLIMIT1) >= '%s') and (tsgz.MOMDIAMETERLOWERLIMIT2 is null or to_number(tsgz.MOMDIAMETERLOWERLIMIT2) <= '%s') and (tsgz.MOMDIAMETERUPPERLIMIT2 is null or to_number(tsgz.MOMDIAMETERUPPERLIMIT2) >= '%s') and (tsgz.BASETHICKNESSMIN1 is null or to_number(tsgz.BASETHICKNESSMIN1) <= '%s') and (tsgz.SUBTHICKNESSMAX1 is null or to_number(tsgz.SUBTHICKNESSMAX1) >= '%s') and (tsgz.BASETHICKNESSMIN2 is null or to_number(tsgz.BASETHICKNESSMIN2) <= '%s') and (tsgz.SUBTHICKNESSMAX2 is null or to_number(tsgz.SUBTHICKNESSMAX2) >= '%s') AND tsgz.MOMDEFAULTSAMPLINGRATIO is not null left join DGMOMPTDGMOMFGMTSMETHOD fm on tswh.MOMTSMETHOD = fm.ID left join DGMOMPTDGMOMFGMTSNODE gn on tswh.MOMTSNODE = gn.ID where 1 = 1 and (pw.MOMDATASTATE is null or pw.MOMDATASTATE = 0) and (pw.MOMSTATE is null or pw.MOMSTATE = 0) and (tswh.MOMDATASTATE is null or tswh.MOMDATASTATE = 0) and pw.MOMPARTTYPE = '" + partTypeId + "' and tswh.NOWATERPRESSURE = '" + hasHydraulic + "'  and pw.MOMWELDTYPE = '%s'  and (tsgz.MOMWELDINGMETHOD is null or tsgz.MOMWELDINGMETHOD = '%s') and (tsgz.MOMGROOVEFORM is null or tsgz.MOMGROOVEFORM = '%s') ";
        for (QcTaskDto qcTaskDto : qcTaskDtos) {
            //部件类型ID、焊缝类型D、是否免水压、母材1材质、母材2材质、母材1外径、母材2外径、坡口、焊接方法
            String weldTypeId = qcTaskDto.getWeldTypeId();
            String baseMetal = StringUtils.isNotBlank(qcTaskDto.getBaseMetal()) ? qcTaskDto.getBaseMetal() : "";
            String sonMetal = StringUtils.isNotBlank(qcTaskDto.getSonMetal()) ? qcTaskDto.getSonMetal() : "";
            if (StringUtils.isNotBlank(baseMetal)) {
                Object o = sqlQuery(String.format(mrlSql, baseMetal, baseMetal));
                if (Objects.nonNull(o)) {
                    baseMetal = o.toString();
                }
            }
            if (StringUtils.isNotBlank(sonMetal)) {
                Object o = sqlQuery(String.format(mrlSql, sonMetal, sonMetal));
                if (Objects.nonNull(o)) {
                    sonMetal = o.toString();
                }
            }

            String baseMetalDiameter = qcTaskDto.getBaseMetalDiameter();
            String sonMetalDiameter = qcTaskDto.getSonMetalDiameter();
            String baseMetalThickness = qcTaskDto.getBaseMetalThickness();
            String sonMetalThickness = qcTaskDto.getSonMetalThickness();
            String groove = qcTaskDto.getGroove();
            String weldingMethod = qcTaskDto.getWeldingMethod();
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<SyncSamplingProportion> syncSamplingProportions = getBqlExecuter().executeSelectStatement(String.format(baseSamplingProportionsSql
                    , baseMetal
                    , sonMetal
                    , StringUtils.isBlank(baseMetalDiameter) ? "0" : baseMetalDiameter
                    , StringUtils.isBlank(baseMetalDiameter) ? "0" : baseMetalDiameter
                    , StringUtils.isBlank(sonMetalDiameter) ? "0" : sonMetalDiameter
                    , StringUtils.isBlank(sonMetalDiameter) ? "0" : sonMetalDiameter
                    , StringUtils.isBlank(baseMetalThickness) ? "0" : baseMetalThickness
                    , StringUtils.isBlank(baseMetalThickness) ? "0" : baseMetalThickness
                    , StringUtils.isBlank(sonMetalThickness) ? "0" : sonMetalThickness
                    , StringUtils.isBlank(sonMetalThickness) ? "0" : sonMetalThickness
                    , weldTypeId
                    , weldingMethod
                    , groove
            ) + "  and pw.FACSTANDARDID like '%" + facStandardId + "%' AND (tsgz.MOMDEFAULTSAMPLINGRATIO > 0 or tswh.MOMFLAWDETECTIONRATIO > 0) order by pw.MOMORDERNUMber ", new BaseConvertToList<SyncSamplingProportion>() {
            });

            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
            /*
                    List<SyncSamplingProportion> syncSamplingProportions = getBqlExecuter().executeSelectStatement(querySamplingProportion, Arrays.asList(NameSpaceEnum.DgYjyPartAndWeld.getMetaId()
                            , NameSpaceEnum.DGMOMSampRatioWjTswh.getMetaId()
                            , NameSpaceEnum.DGMOMSamRatiTsgz.getMetaId()
                            , NameSpaceEnum.DgMomFgmTSmethod.getMetaId()
                            , NameSpaceEnum.DgMomFgmTSnode.getMetaId()
                    ),
                    new BaseConvertToList<SyncSamplingProportion>() {
                    }, new IDbParameter[]{
                            getBqlExecuter().makeInParam("partTypeId", partTypeId),
                            getBqlExecuter().makeInParam("weldTypeId", weldTypeId),
                            getBqlExecuter().makeInParam("hasHydraulic", hasHydraulic),
                            getBqlExecuter().makeInParam("baseMetal", StringUtils.isNotEmpty(baseMetal) ? baseMetal : ""),
                            getBqlExecuter().makeInParam("sonMetal", StringUtils.isNotEmpty(sonMetal) ? sonMetal : ""),
                            getBqlExecuter().makeInParam("baseMetalDiameter", StringUtils.isNotEmpty(baseMetalDiameter) ? baseMetalDiameter : ""),
                            getBqlExecuter().makeInParam("sonMetalDiameter", StringUtils.isNotEmpty(sonMetalDiameter) ? sonMetalDiameter : ""),
                            getBqlExecuter().makeInParam("groove", StringUtils.isNotEmpty(groove) ? groove : ""),
                            getBqlExecuter().makeInParam("weldingMethod", StringUtils.isNotEmpty(weldingMethod) ? weldingMethod : ""),
                    });*/
            buildProceduresProportionUnSync(qcTaskDto, syncSamplingProportions, columnNames);
        }
    }


    public List<QcTask> buildWithQuerySamplingConfig(String partOrderId, List<QcTaskHf> qcTaskHfs
            , String partTypeId, String hasHydraulic, String facStandardId) {
        List<QcTask> qcTasks = new ArrayList<>();
        if ("0".equals(hasHydraulic)) {
            hasHydraulic = "1";
        } else {
            hasHydraulic = "0";
        }
        String baseSamplingProportionsSql = "select distinct pw.MOMWELDPROCESSES weldProcessId, pw.MOMORDERNUMBER sortNo, tswh.STANDARDID standardId,tswh.STANDARDNAME standardName,tswh.MOMFLAWDETECTIONRATIO tsSamplingProportion, tswh.MOMFLAWDETECTIONPROCEDURE flawProcessId, tswh.MOMTSMETHOD flawTypeId, fm.MOMTSMETHOD flawTypeName, tswh.MOMTSNODE flawNodeId, gn.MOMTSNODE flawNodeName, tsgz.MOMDEFAULTSAMPLINGRATIO tsmxSamplingProportion from DGMOMPTDGYJYPARTANDWELD pw left join DGMOMPTDGMOMSAMPRATIOWJTSWH tswh on pw.id = tswh.MOMPARTANDWELD left join DGMOMPTDGMOMSAMRATITSGZ tsgz on tswh.ID = tsgz.MOMSAMPRATIOWJTSWH  and (tsgz.MOMDATASTATE is null or tsgz.MOMDATASTATE = 0) and (tsgz.MomBaseMaterialName1 is null or tsgz.MomBaseMaterialName1 = '%s') and (tsgz.MomBaseMaterialName2 is null or tsgz.MomBaseMaterialName2 = '%s') and (tsgz.MOMDIAMETERLOWERLIMIT1 is null or tsgz.MOMDIAMETERLOWERLIMIT1 >= '%s') and (tsgz.MOMDIAMETERUPPERLIMIT1 is null or tsgz.MOMDIAMETERUPPERLIMIT1 <= '%s') and (tsgz.MOMDIAMETERLOWERLIMIT2 is null or tsgz.MOMDIAMETERLOWERLIMIT2 >= '%s') and (tsgz.MOMDIAMETERUPPERLIMIT2 is null or tsgz.MOMDIAMETERUPPERLIMIT2 <= '%s') and (tsgz.BASETHICKNESSMIN1 is null or tsgz.BASETHICKNESSMIN1 >= '%s') and (tsgz.SUBTHICKNESSMAX1 is null or tsgz.SUBTHICKNESSMAX1 <= '%s') and (tsgz.BASETHICKNESSMIN2 is null or tsgz.BASETHICKNESSMIN2 >= '%s') and (tsgz.SUBTHICKNESSMAX2 is null or tsgz.SUBTHICKNESSMAX2 <= '%s') left join DGMOMPTDGMOMFGMTSMETHOD fm on tswh.MOMTSMETHOD = fm.ID left join DGMOMPTDGMOMFGMTSNODE gn on tswh.MOMTSNODE = gn.ID where 1 = 1 and (pw.MOMDATASTATE is null or pw.MOMDATASTATE = 0) and (pw.MOMSTATE is null or pw.MOMSTATE = 0) and (tswh.MOMDATASTATE is null or tswh.MOMDATASTATE = 0) and pw.MOMPARTTYPE = '" + partTypeId + "' and tswh.NOWATERPRESSURE = '" + hasHydraulic + "'  and pw.MOMWELDTYPE = '%s'  and (tsgz.MOMWELDINGMETHOD is null or tsgz.MOMWELDINGMETHOD = '%s') and (tsgz.MOMGROOVEFORM is null or tsgz.MOMGROOVEFORM = '%s') and tswh.MOMFLAWDETECTIONPROCEDURE is not null  and ((tswh.MOMFLAWDETECTIONRATIO is not null and  tswh.MOMFLAWDETECTIONRATIO > 0) or  (tsgz.MOMDEFAULTSAMPLINGRATIO is not null and  tsgz.MOMDEFAULTSAMPLINGRATIO > 0)) ";
        for (QcTaskHf qcTaskDto : qcTaskHfs) {
            //部件类型ID、焊缝类型D、是否免水压、母材1材质、母材2材质、母材1外径、母材2外径、坡口、焊接方法
            String weldTypeId = qcTaskDto.getWeldTypeId();
            String baseMetal = qcTaskDto.getBaseMetal();
            String sonMetal = qcTaskDto.getSonMetal();
            String baseMetalDiameter = qcTaskDto.getBaseMetalDiameter();
            String sonMetalDiameter = qcTaskDto.getSonMetalDiameter();
            String baseMetalThickness = qcTaskDto.getBaseMetalThickness();
            String sonMetalThickness = qcTaskDto.getSonMetalThickness();
            String groove = qcTaskDto.getGroove();
            String weldingMethod = qcTaskDto.getWeldingMethod();
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<SyncSamplingProportion> syncSamplingProportions = getBqlExecuter().executeSelectStatement(String.format(baseSamplingProportionsSql
                    , baseMetal
                    , sonMetal
                    , StringUtils.isBlank(baseMetalDiameter) ? "0" : baseMetalDiameter
                    , StringUtils.isBlank(baseMetalDiameter) ? "0" : baseMetalDiameter
                    , StringUtils.isBlank(sonMetalDiameter) ? "0" : sonMetalDiameter
                    , StringUtils.isBlank(sonMetalDiameter) ? "0" : sonMetalDiameter
                    , StringUtils.isBlank(baseMetalThickness) ? "0" : baseMetalThickness
                    , StringUtils.isBlank(baseMetalThickness) ? "0" : baseMetalThickness
                    , StringUtils.isBlank(sonMetalThickness) ? "0" : sonMetalThickness
                    , StringUtils.isBlank(sonMetalThickness) ? "0" : sonMetalThickness
                    , weldTypeId
                    , weldingMethod
                    , groove
            ) + "  and pw.FACSTANDARDID like '%" + facStandardId + "%' order by pw.MOMORDERNUMber ", new BaseConvertToList<SyncSamplingProportion>() {
            });
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);

            for (SyncSamplingProportion syncSamplingProportion : syncSamplingProportions) {
                QcTask qcTask = new QcTask();
                BeanUtils.copyProperties(qcTaskDto, qcTask);
                String flawProcessId = syncSamplingProportion.getFlawProcessId();
                String weldProcessId = syncSamplingProportion.getWeldProcessId();
                String flawNodeName = syncSamplingProportion.getFlawNodeName();
                String flawTypeName = syncSamplingProportion.getFlawTypeName();
                qcTask.setQcStandardId(syncSamplingProportion.getStandardId());
                qcTask.setQcStandardName(syncSamplingProportion.getStandardName());
                qcTask.setFlawType(flawTypeName);
                qcTask.setFlawNode(flawNodeName);
                if (!StringUtils.isEmpty(flawProcessId)) {
                    Process flawProcess = getProcess(flawProcessId);
                    qcTask.setFlawProcessId(flawProcessId);
                    qcTask.setFlawProcessName(flawProcess.getMomProcessName());
                    qcTask.setFlawProcessCode(flawProcess.getMomProcessCode());
                }

                if (!StringUtils.isEmpty(weldProcessId)) {
                    Process weldProcess = getProcess(weldProcessId);
                    qcTask.setWeldProcessId(weldProcessId);
                    qcTask.setWeldProcessName(weldProcess.getMomProcessName());
                }

                String tsmxSamplingProportion = syncSamplingProportion.getTsmxSamplingProportion();
                String tsSamplingProportion = syncSamplingProportion.getTsSamplingProportion();
                String finalSamplingProportion = !StringUtils.isEmpty(tsmxSamplingProportion) ? tsmxSamplingProportion : !StringUtils.isEmpty(tsSamplingProportion) ? tsSamplingProportion : "0";

                if (finalSamplingProportion.contains("%")) {
                    finalSamplingProportion = finalSamplingProportion.replaceAll("%", "");
                }
                if (StringUtils.isBlank(qcTask.getQcStandardId())) {
                    List<DynamicResultRow> standardData = getStandardData(facStandardId, partTypeId, flawProcessId);
                    if (CollectionUtils.isEmpty(standardData)) {
                        throw new RuntimeException("查询不到检验标准数据,检查制造标准关联中是否有绑定.facStandardId:[" + facStandardId + "], partTypeId:[" + partTypeId + "], flawProcessId:[" + flawProcessId + "]");
                    }
                    if (!CollectionUtils.isEmpty(standardData)) {
                        DynamicResultRow data = standardData.get(0);
                        String standardId = (String) data.get("standardId");
                        String standardName = (String) data.get("standardName");
                        qcTask.setQcStandardId(standardId);
                        qcTask.setQcStandardName(standardName);
                    }
                }
                String dispatchId = getDispatchId(partOrderId, qcTask.getFlawProcessCode(), qcTask.getFlawProcessName());
                qcTask.setDispatchOrderId(dispatchId);
                qcTask.setSamplingProportion(Integer.parseInt(finalSamplingProportion));
                qcTasks.add(qcTask);
            }
        }
        return qcTasks;
    }

    private void buildProceduresProportionUnSync(QcTaskDto qcTaskDto, List<SyncSamplingProportion> syncSamplingProportions
            , Set<String> columnNames) {
        if (!syncSamplingProportions.isEmpty()) {
            List<ProceduresProportion> proceduresProportions = new ArrayList<>();
            for (SyncSamplingProportion syncSamplingProportion : syncSamplingProportions) {
                String standardId = syncSamplingProportion.getStandardId();
                String standardName = syncSamplingProportion.getStandardName();
                String flawNodeName = syncSamplingProportion.getFlawNodeName();
                String flawTypeName = syncSamplingProportion.getFlawTypeName();
                if (StringUtils.isEmpty(flawNodeName) || StringUtils.isEmpty(flawTypeName)) {
                    logger.error("抽检比例配置的探伤节点或者探伤方式为空!");
                    continue;
                }
                ProceduresProportion proceduresProportion = new ProceduresProportion();
                proceduresProportion.setColumnName(flawNodeName + SEPARATOR + flawTypeName);
                columnNames.add(proceduresProportion.getColumnName());
                String flawProcessId = syncSamplingProportion.getFlawProcessId();
                String weldProcessId = syncSamplingProportion.getWeldProcessId();
                if (!StringUtils.isEmpty(flawProcessId)) {
                    Process flawProcess = getProcess(flawProcessId);
                    proceduresProportion.setProcedureId(flawProcessId);
                    proceduresProportion.setProcedureName(flawProcess.getMomProcessName());
                    proceduresProportion.setProcedureCode(flawProcess.getMomProcessCode());
                }
                if (!StringUtils.isEmpty(weldProcessId)) {
                    Process weldProcess = getProcess(weldProcessId);
                    qcTaskDto.setWeldProcessId(weldProcessId);
                    qcTaskDto.setWeldProcessName(weldProcess.getMomProcessName());
                }

                String tsmxSamplingProportion = syncSamplingProportion.getTsmxSamplingProportion();
                String tsSamplingProportion = syncSamplingProportion.getTsSamplingProportion();
                String finalSamplingProportion = !StringUtils.isEmpty(tsmxSamplingProportion) ? tsmxSamplingProportion : !StringUtils.isEmpty(tsSamplingProportion) ? tsSamplingProportion : "0";

                if (finalSamplingProportion.contains("%")) {
                    finalSamplingProportion = finalSamplingProportion.replaceAll("%", "");
                }
                proceduresProportion.setProcedureSamplingProportion(Integer.parseInt(finalSamplingProportion));

                String flawNodeId = syncSamplingProportion.getFlawNodeId();
                String flawTypeId = syncSamplingProportion.getFlawTypeId();
                proceduresProportion.setStandardId(standardId);
                proceduresProportion.setStandardName(standardName);
                qcTaskDto.setSortNo(syncSamplingProportion.getSortNo());
                proceduresProportions.add(proceduresProportion);
            }
            qcTaskDto.setProceduresProportions(proceduresProportions);
        }
    }

    public Boolean setDispatchIdAndStandardId(List<QcTaskDto> qcTaskDtos, String facStandardId, String partTypeId, String partOrderId) {
        Boolean anyMatchDispatchId = false;
        for (QcTaskDto qcTaskDto : qcTaskDtos) {
            List<ProceduresProportion> proceduresProportions = qcTaskDto.getProceduresProportions();
            if (!CollectionUtils.isEmpty(proceduresProportions)) {
                for (ProceduresProportion proceduresProportion : proceduresProportions) {
                    setStandardData(facStandardId, partTypeId, proceduresProportion);
                    setDispatchData(partOrderId, proceduresProportion);
                    if (StringUtils.isNotEmpty(proceduresProportion.getDispatchId())) {
                        anyMatchDispatchId = true;
                    }
                }
            }
        }
        return anyMatchDispatchId;
    }

    public void setDispatchData(String partOrderId, ProceduresProportion proceduresProportion) {
        //入 参，部件TD 工序编码、工序名称---》派工单表
        String procedureCode = proceduresProportion.getProcedureCode();
        String procedureName = proceduresProportion.getProcedureName();
        if (StringUtils.isNotEmpty(procedureCode) && StringUtils.isNotEmpty(procedureName)) {
            String dispatchId = getDispatchId(partOrderId, procedureCode, procedureName);
            logger.error("查询派工单ID参数：partOrderId:{},procedureCode:{},procedureName:{};结果值：{}", partOrderId, procedureCode, procedureName, dispatchId);
            proceduresProportion.setDispatchId(dispatchId);
        }
    }

    public String getDispatchId(String partOrderId, String procedureCode, String procedureName) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.dispatchOrder.getNameSpace());
        List<IEntityData> dispatchEntityData = lcp.query(getEntityFilter(Arrays.asList("partOrderPlanId", "processNo", "processName"), Arrays.asList(partOrderId, procedureCode, procedureName)));
        String dispatchId = (CollectionUtils.isEmpty(dispatchEntityData)) ? "" : dispatchEntityData.get(0).getID();
        return dispatchId;
    }

    public void setStandardData(String facStandardId, String partTypeId, ProceduresProportion proceduresProportion) {
        //入参: 部件类型ID、工序ID 制造标准ID--》制造标准关联
        String procedureId = proceduresProportion.getProcedureId();
        if (StringUtils.isEmpty(procedureId)) {
            return;
        }
        if (StringUtils.isBlank(proceduresProportion.getStandardId())) {
            List<DynamicResultRow> standardData = getStandardData(facStandardId, partTypeId, procedureId);
            logger.error("查询检验标准参数：facStandardId:{},partTypeId:{},procedureId:{}.", facStandardId, partTypeId, procedureId);
            if (!CollectionUtils.isEmpty(standardData)) {
                DynamicResultRow data = standardData.get(0);
                String standardId = (String) data.get("standardId");
                String standardName = (String) data.get("standardName");
                proceduresProportion.setStandardId(standardId);
                proceduresProportion.setStandardName(standardName);
                logger.error("已查询出检验标准:standardId:{},standardName:{}", standardId, standardName);
            }
        }
    }

    public List<DynamicResultRow> getStandardData(String facStandardId, String partTypeId, String procedureId) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<DynamicResultRow> standardData = getBqlExecuter().executeSelectStatement(queryQcStandardBql, Arrays.asList(NameSpaceEnum.FPIS.getMetaId(), NameSpaceEnum.FPIS_DETAIL.getMetaId())
                , new IDbParameter[]{
                        getBqlExecuter().makeInParam("procedureId", procedureId),
                        getBqlExecuter().makeInParam("facStandardId", facStandardId),
                        getBqlExecuter().makeInParam("partTypeId", partTypeId),
                }
        );
        getBqlExecuter().getOptions().setOptionType(optionType);
        return standardData;
    }

    public Process getProcess(String processId) {
        String sql = "select id,MOMPROCESSCODE  MomProcessCode,MOMPROCESSNAME MomProcessName from DGMOMPTDgYjyStandardProcess where id = '" + processId + "'";

        List<Process> processes = sqlQuery(sql, new BaseConvertToList<Process>() {
        });
        return processes.isEmpty() ? new Process() : processes.get(0);

    }

    private void syncAndUnSyncHandle(List<QcTaskDto> qcTaskDtos, List<QcTaskHf> qcTaskHfs, Boolean isConventionalWeld) {
        if (qcTaskHfs.isEmpty()) {
            logger.error("同步的新焊缝任务为空!");
            return;
        }
        Set<String> weldDetailIds = qcTaskDtos.stream().map(QcTaskDto::getWeldId).collect(Collectors.toSet());
        Map<String, List<QcTaskHf>> weldTypeGroup = qcTaskHfs.stream().collect(Collectors.groupingBy(QcTaskHf::getWeldId));
        weldTypeGroup.forEach((k, v) -> {
            boolean allDeleted = v.stream().allMatch(qth -> DataStatus.DELETED.equals(qth.getHasDeleted()));
            if (weldDetailIds.contains(k)) {
                if (allDeleted) {
                    qcTaskDtos.removeIf(qcTaskDto -> k.equals(qcTaskDto.getWeldId()));
                }
            } else {
                if (!allDeleted) {
                    addNewQcTaskDto(qcTaskDtos, v, isConventionalWeld);
                }
            }
        });
/*

        if (qcTaskDtos.isEmpty()) {
            weldTypeGroup.forEach((k, v) -> {
                QcTaskHf qcTaskHf = v.get(0);
//                qcTaskHf.setWeldDetailId(qcTaskHfs.stream().map(QcTaskHf::getWeldDetailId).collect(Collectors.joining(",")));
                addNewQcTaskDto(qcTaskDtos, v.get(0));
            });
        } else {
            weldTypeGroup.forEach((k, v) -> {
                List<QcTaskHf> deletedWeldDetails = v.stream().filter(qth -> DataStatus.DELETED.equals(qth.getHasDeleted())).collect(Collectors.toList());
                List<QcTaskHf> weldDetails = v.stream().filter(qth -> StringUtils.isEmpty(qth.getHasDeleted()) || !DataStatus.DELETED.equals(qth.getHasDeleted())).collect(Collectors.toList());
                if (!weldDetailIds.contains(k)) {
                    QcTaskHf qcTaskHf = v.get(0);
                    addNewQcTaskDto(qcTaskDtos, qcTaskHf);
                }


                QcTaskHf qcTaskHf = v.get(0);
                String weldDetailId = qcTaskHf.getWeldDetailId();
                QcTaskDto qcTaskDto = weldDetailId2QcTaskDto.get(weldDetailId);
                if (DataStatus.DELETED.equals(qcTaskHf.getHasDeleted())) {
                    if (qcTaskDto != null) {
                        logger.error("待删除的旧焊缝,焊缝编号：" + qcTaskHf.getWeldCode());
                        qcTaskDto.setDataStatus(3);
                    }
                }
                if (qcTaskDto == null) {
                    addNewQcTaskDto(qcTaskDtos, qcTaskHf);
                } else {
                    logger.error("旧焊缝,焊缝编号：" + qcTaskHf.getWeldCode());
                    qcTaskDto.setDataStatus(1);
                }
            });
        }*/
    }

    public void addNewQcTaskDto(List<QcTaskDto> qcTaskDtos, List<QcTaskHf> qcTaskHfs, Boolean isConventionalWeld) {
        QcTaskDto qcTaskDto = new QcTaskDto();
        QcTaskHf qcTaskHf = qcTaskHfs.get(0);
        BeanUtils.copyProperties(qcTaskHf, qcTaskDto);
        if (!isConventionalWeld) {
            List<QcTaskHf> taskHfsSort = qcTaskHfs.stream().sorted(Comparator.comparing(QcTaskHf::getWeldCode)).collect(Collectors.toList());
            qcTaskDto.setWeldCodes(taskHfsSort.get(0).getWeldCode() + "-" + taskHfsSort.get(taskHfsSort.size() - 1).getWeldCode());
            qcTaskDto.setWeldTotalNum(qcTaskHfs.stream().collect(Collectors.groupingBy(QcTaskHf::getWeldCode)).size());
        }
        qcTaskDto.setDataStatus(2);
        qcTaskDtos.add(qcTaskDto);
    }

    public List<QcTaskHf> queryQcTaskHf(String partOrderId, boolean fixedWelding) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<QcTaskHf> qcTaskHfs = getBqlExecuter().executeSelectStatement(fixedWelding ? queryQcTaskHfBql + " and hf.momby1 is not null " : queryQcTaskHfBql, Arrays.asList(NameSpaceEnum.DGMOMGLLXHFB.getMetaId(), NameSpaceEnum.DgMomFgmWeldType.getMetaId())
                , new BaseConvertToList<QcTaskHf>() {
                }, getBqlExecuter().makeInParam("partOrderId", partOrderId));
        if (qcTaskHfs.isEmpty()) {
            logger.error("未查询到未同步或同步过并且已删除的焊缝,参数partOrderId: " + partOrderId);
        } else {
            boolean emptyWeldId = qcTaskHfs.stream().allMatch(qt -> StringUtils.isEmpty(qt.getWeldId()));
            emptyWeldTypeCheck(partOrderId, emptyWeldId);
        }
        getBqlExecuter().getOptions().setOptionType(optionType);
        return qcTaskHfs;
    }

    private List<ProceduresProportion> buildProceduresProportion(List<QcTask> qts, Set<String> columnNames) {
        List<ProceduresProportion> proportionList = new ArrayList<>();
        Map<String, List<QcTask>> flawNodeAndFlawTypeGroup = qts.stream().collect(Collectors.groupingBy(qcTask -> qcTask.getFlawNode() + SEPARATOR + qcTask.getFlawType()));
        flawNodeAndFlawTypeGroup.forEach((k, v) -> {
            ProceduresProportion proceduresProportion = new ProceduresProportion();
            proceduresProportion.setColumnName(k);
            columnNames.add(proceduresProportion.getColumnName());
            QcTask qcTask = v.get(0);
            proceduresProportion.setProcedureId(qcTask.getFlawProcessId());
            proceduresProportion.setProcedureName(qcTask.getFlawProcessName());
            proceduresProportion.setProcedureCode(qcTask.getFlawProcessCode());
            proceduresProportion.setStandardId(qcTask.getQcStandardId());
            proceduresProportion.setStandardName(qcTask.getQcStandardName());
            proceduresProportion.setProcedureSamplingProportion(qcTask.getSamplingProportion());
            proceduresProportion.setProcedureEdit(QcTaskStatus.SCWWG.equals(qcTask.getTaskStatus()));
            proportionList.add(proceduresProportion);
        });
        return proportionList;
    }

    public List<QcTask> queryQcTasks(List<String> fields, List<String> values) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(getEntityFilter(fields, values));
        BaseConverter<QcTask> qcTaskBaseConverter = new BaseConverter<QcTask>() {
        };
        List<QcTask> qcTasks = qcTaskBaseConverter.convertList(entityDataList);
        return qcTasks;
    }

    public void queryAndSetSynchronizedData(List<QcTaskDto> qcTaskDtos, String partOrderId, Set<String> columnNames) {
        List<QcTask> qcTasks = queryQcTasks(Arrays.asList("partOrderId", "qcTaskType"), Arrays.asList(partOrderId, "1"));
        if (!qcTasks.isEmpty()) {
            boolean emptyWeldId = qcTasks.stream().allMatch(qt -> StringUtils.isEmpty(qt.getWeldId()));
            emptyWeldTypeCheck(partOrderId, emptyWeldId);
            Map<String, List<QcTask>> weldId2QcTasks = qcTasks.stream().collect(Collectors.groupingBy(QcTask::getWeldId));
            for (String weldId : weldId2QcTasks.keySet()) {
                QcTaskDto qcTaskDto = new QcTaskDto();
                List<QcTask> qts = weldId2QcTasks.get(weldId);
                //基于焊缝类型维护
                QcTask qcTask = qts.get(0);
                BeanUtils.copyProperties(qcTask, qcTaskDto);
                qcTaskDto.setProcessSeqNumber(qcTask.getAssemblyBatchNo());
                List<ProceduresProportion> proceduresProportions = buildProceduresProportion(qts, columnNames);
                qcTaskDto.setWeldCodes(qts.stream().collect(Collectors.groupingBy(QcTask::getWeldCodes)).keySet().stream().collect(Collectors.joining(",")));
                qcTaskDto.setWeldTotalNum(qts.stream().collect(Collectors.groupingBy(QcTask::getWeldCode)).size());
                qcTaskDto.setProceduresProportions(proceduresProportions);
                qcTaskDto.setDataStatus(1);
                qcTaskDtos.add(qcTaskDto);
            }
        } else {
            logger.error("原焊缝探伤任务为空!");
        }
    }

    private void emptyWeldTypeCheck(String partOrderId, boolean emptyWeldTypeId) {
        if (emptyWeldTypeId) {
            throw new RuntimeException(String.format("通过部件ID[%s],查询出探伤任务或焊缝数据的焊缝任务ID为空!", partOrderId));
        }
    }

    public void checkWeldModelParam(String partOrderName, String partOrderId, String hasHydraulic, PartType partType) {
        if (StringUtils.isEmpty(hasHydraulic) || !hasHydraulicValue.contains(hasHydraulic)) {
            throw new RuntimeException("hasHydraulic参数有误.");
        }
        checkExistById(partOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
        queryPartType(partType, partOrderName, getWorkShopId(partOrderId));
        String partTypeId = partType.getPartTypeId();
        if (StringUtils.isEmpty(partTypeId)) {
            throw new RuntimeException("通过部件名称[" + partOrderName + "],查询不到部件质量类型.");
        }
    }


    private void checkQcTaskDtoParam(QcTaskDto qcTaskDatum) {
        if (StringUtils.isEmpty(qcTaskDatum.getWeldId())
                || StringUtils.isEmpty(qcTaskDatum.getWeldTypeName())
                || StringUtils.isEmpty(qcTaskDatum.getWeldProcessId())
                || StringUtils.isEmpty(qcTaskDatum.getWeldProcessName())
        ) {
            throw new RuntimeException("参数有误!");
        }
    }

    public void updateWeldDetail(String partOrderId, String weldId) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);

        int updateWeldDetailSyncStatusCount = getBqlExecuter().executeBqlStatement(updateWeldDetailSyncStatusBql, Arrays.asList(NameSpaceEnum.DGMOMGLLXHFB.getMetaId())
                , new IDbParameter[]{
                        getBqlExecuter().makeInParam("weldId", weldId),
                        getBqlExecuter().makeInParam("partOrderId", partOrderId)
                });
        int updateWeldDetailSyncDeletedStatusCount = getBqlExecuter().executeBqlStatement(updateWeldDetailSyncDeletedStatusBql, Arrays.asList(NameSpaceEnum.DGMOMGLLXHFB.getMetaId())
                , new IDbParameter[]{
                        getBqlExecuter().makeInParam("weldId", weldId),
                        getBqlExecuter().makeInParam("partOrderId", partOrderId)
                });
        logger.error("更新焊缝表同步状态;partOrderId:{},weldId:{}", partOrderId, weldId);
        logger.error("更新,{}条.", updateWeldDetailSyncStatusCount);
        logger.error("删除,{}条.", updateWeldDetailSyncDeletedStatusCount);
        getBqlExecuter().getOptions().setOptionType(optionType);
    }

    public void handleQcTask(Boolean isConventionalWeld, Boolean fixedWelding, String workShopShortName
            , String partOrderId, List<ProceduresProportion> proceduresProportions, QcTaskDto qcTaskDatum) {
        String weldId = qcTaskDatum.getWeldId();
        List<QcTask> qcTasks = new ArrayList<>();
        List<QcTaskHf> qcTaskHfs = isConventionalWeld ? queryConventionalQcTaskHf(partOrderId, weldId, false) : queryQcTaskHf(partOrderId, weldId, fixedWelding);
        if (qcTaskHfs.isEmpty()) {
            throw new RuntimeException("查无焊缝,部件id:{" + partOrderId + "},焊缝id:{" + weldId + "}");
        }
        if (isConventionalWeld) {
            logger.error("conventionalWeld before count:{}", qcTaskHfs.size());
            qcTaskHfs = buildConventionalWeld(qcTaskHfs, workShopShortName);
            logger.error("conventionalWeld end count:{}", qcTaskHfs.size());
        } else if (!isConventionalWeld && "101".equals(workShopShortName)) {
            qcTaskHfs.forEach(x -> {
                x.setWeldCode("H" + x.getWeldCode());
                x.setWeldTotalNum(1);
            });
        }
        QcTask qc = setPartOrderData(partOrderId);
        for (ProceduresProportion proceduresProportion : proceduresProportions) {
            String columnName = proceduresProportion.getColumnName();
            String dispatchId = proceduresProportion.getDispatchId();
            String procedureCode = proceduresProportion.getProcedureCode();
            String procedureName = proceduresProportion.getProcedureName();
            String procedureId = proceduresProportion.getProcedureId();
            String standardId = proceduresProportion.getStandardId();
            String[] flawNodeFlawType = columnName.split(SEPARATOR);
            if (flawNodeFlawType.length != 2) {
                throw new RuntimeException("columnName[" + columnName + "]有误!");
            }
            String flawNode = flawNodeFlawType[0];
            String flawType = flawNodeFlawType[1];
            if (/*StringUtils.isEmpty(procedureId) ||*/
                    StringUtils.isEmpty(dispatchId) ||
                            StringUtils.isEmpty(standardId)) {
                logger.error("探伤信息或派工单信息或检验标准信息配置为空,删除旧探伤质检任务.");
                /*if (!isConventionalWeld) {
                    deleteWeldQcTask(flawNode, flawType, partOrderId, weldId);
                }*/
//                continue;
            }
            Integer procedureSamplingProportion = proceduresProportion.getProcedureSamplingProportion();
            if (procedureSamplingProportion != null && procedureSamplingProportion > 0) {
                dispatchId = getDispatchId(partOrderId, procedureCode, procedureName);
                proceduresProportion.setDispatchId(dispatchId);
                if (!isConventionalWeld) {
                    updateQcTaskByPartAndWeldTypeId(partOrderId, weldId, proceduresProportion, dispatchId, procedureCode, procedureName, procedureId, standardId, flawNode, flawType);
                }
                buildQcTasks(isConventionalWeld, fixedWelding, qcTaskDatum, partOrderId, qcTasks, qcTaskHfs, qc, proceduresProportion, flawNode, flawType);
            }
        }

        IEntityData partsOrderPlan = getById(partOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
        qcTasks.forEach(x -> {
            x.setGroovePicId(qcTaskDatum.getGroovePicId());
            x.setWeldPicId(qcTaskDatum.getWeldPicId());
            x.setMomWorkshopId((String) partsOrderPlan.getValue("MomWorkshopld"));
            x.setWeldingMethod(StringUtils.isBlank(x.getWeldingMethod()) ? qcTaskDatum.getWeldingMethod() : x.getWeldingMethod());
        });
        PartType partType = new PartType();
        queryPartType(partType, qc.getPartDrawingName(), getWorkShopId(partOrderId));
        setQcFormTemplate(qcTasks, partType);
        doSaveQcTasks(qcTasks);
    }


    private List<String> expandToList(String s) {
        List<String> out = new ArrayList<>();
        if (s == null || s.trim().isEmpty()) {
            return out; // null 或空字符串返回空列表
        }
        Matcher m = P.matcher(s.trim());
        if (!m.matches()) {
            throw new IllegalArgumentException("格式不正确，示例：K229-230 或 K185");
        }

        String leftPrefix = m.group(1) != null ? m.group(1) : "";
        String leftNumStr = m.group(2);
        String rightPrefix = m.group(3);
        String rightNumStr = m.group(4);

        if (rightNumStr == null) {
            // 单个编号
            out.add(leftPrefix + leftNumStr);
            return out;
        }

        if (rightPrefix == null) rightPrefix = leftPrefix;
        if (!leftPrefix.equals(rightPrefix)) {
            throw new IllegalArgumentException("两端前缀不一致：" + leftPrefix + " vs " + rightPrefix);
        }

        int start = Integer.parseInt(leftNumStr);
        int end = Integer.parseInt(rightNumStr);
        int width = Math.max(leftNumStr.length(), rightNumStr.length()); // 保留位数

        if (start <= end) {
            for (int i = start; i <= end; i++) {
                out.add(leftPrefix + String.format("%0" + width + "d", i));
            }
        } else {
            for (int i = start; i >= end; i--) {
                out.add(leftPrefix + String.format("%0" + width + "d", i));
            }
        }
        return out;
    }

    private List<QcTaskHf> buildConventionalWeld(List<QcTaskHf> qcTaskHfs, String workShopShortName) {
        List<QcTaskHf> result = new ArrayList<>();
        for (QcTaskHf qcTaskHf : qcTaskHfs) {
            String weldCodes = qcTaskHf.getWeldCodes();
            String processSeqNumber = qcTaskHf.getProcessSeqNumber();
            String[] processSeqNumbers = processSeqNumber.split(",");
            if (StringUtils.isNotBlank(processSeqNumber)) {
                for (int i = 0; i < processSeqNumbers.length; i++) {
                    String psn = processSeqNumbers[i];
                    QcTaskHf newQth = new QcTaskHf();
                    BeanUtils.copyProperties(qcTaskHf, newQth);
                    newQth.setWeldCode(weldCodes);
                    newQth.setAssemblyBatchNo(psn);
                    result.add(newQth);
                }
            } else {
                QcTaskHf newQth = new QcTaskHf();
                BeanUtils.copyProperties(qcTaskHf, newQth);
                newQth.setWeldCode(weldCodes);
                result.add(newQth);
            }
            /*List<String> weldCodeList = expandToList(weldCodes);
            for (String wc : weldCodeList) {
                if (StringUtils.isNotBlank(processSeqNumber)) {
                    for (int i = 0; i < processSeqNumbers.length; i++) {
                        String psn = processSeqNumbers[i];
                        QcTaskHf newQth = new QcTaskHf();
                        BeanUtils.copyProperties(qcTaskHf, newQth);
                        newQth.setWeldCode(wc);
                        newQth.setAssemblyBatchNo(psn);
                        result.add(newQth);
                    }
                } else {
                    QcTaskHf newQth = new QcTaskHf();
                    BeanUtils.copyProperties(qcTaskHf, newQth);
                    newQth.setWeldCode(wc);
                    result.add(newQth);
                }
            }*/
        }
        return result;
    }

    public void setQcFormTemplate(List<QcTask> qcTasks, PartType partType) {
        Map<String, List<QcTask>> flawTypeGroup = qcTasks.stream().collect(Collectors.groupingBy(QcTask::getFlawType));
        flawTypeGroup.forEach((k, v) -> {
            setQcTaskQcFormData(partType, k, v);
        });
    }

    public void setQcTaskQcFormData(PartType partType, String k, List<QcTask> v) {
        String partTypeId = partType.getPartTypeId();
        List<QcFormTemplate> qcFormTemplate = getManyByEntityFilter(NameSpaceEnum.QcFormTemplate, getEntityFilterWithCompare(Arrays.asList("partTypeId", "flawDetecTypeName", "performType"), Arrays.asList(partTypeId, k, QcPerformType.TS.type), Arrays.asList(ExpressCompareType.Like, ExpressCompareType.Equal, ExpressCompareType.Equal)), new BaseConverter<QcFormTemplate>() {
        });
        if (CollectionUtils.isEmpty(qcFormTemplate)) {
            throw new RuntimeException(String.format("还未配置质检表单模版;部件类型:%s,探伤类型:%s,模版类型:%s", partType.getPartTypeName(), k, QcPerformType.TS.desc));
        }
        String qcFormTemplateIds = qcFormTemplate.stream().map(QcFormTemplate::getId).collect(Collectors.joining(","));
        String qcFormTemplateNames = qcFormTemplate.stream().map(QcFormTemplate::getName).collect(Collectors.joining(","));
        for (QcTask qcTask : v) {
            qcTask.setQcFormTemplateId(qcFormTemplateIds);
            qcTask.setQcFormTemplateName(qcFormTemplateNames);
        }
    }

    public List<QcFormTemplate> getQcFormTemplate(String partTypeId, String flawType) {

        return null;
    }


    public void deleteWeldQcTask(String flawNode, String flawType, String partOrderId, String weldId) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        if (StringUtils.isNotEmpty(weldId)) {
            String deleteWeldQcTaskBql = "delete from " + NameSpaceEnum.WeldQcTask + "." + NameSpaceEnum.WeldQcTask + " where PARTORDERID = @partOrderId and WELDID = @weldId and flawNode = @flawNode and FLAWTYPE = @flawType";
            int i = getBqlExecuter().executeBqlStatement(deleteWeldQcTaskBql, Arrays.asList(NameSpaceEnum.WeldQcTask.getMetaId()), new IDbParameter[]{
                    getBqlExecuter().makeInParam("flawNode", StringUtils.isNotEmpty(flawNode) ? flawNode : ""),
                    getBqlExecuter().makeInParam("flawType", StringUtils.isNotEmpty(flawType) ? flawType : ""),
                    getBqlExecuter().makeInParam("partOrderId", StringUtils.isNotEmpty(partOrderId) ? partOrderId : ""),
                    getBqlExecuter().makeInParam("weldId", weldId),
            });
            logger.error("删除探伤质检任务数: {}", i);
        }
        getBqlExecuter().getOptions().setOptionType(optionType);
    }

    public void buildQcTasks(Boolean isConventionalWeld, Boolean fixedWelding, QcTaskDto qcTaskDatum, String partOrderId, List<QcTask> qcTasks, List<QcTaskHf> qcTaskHfs, QcTask qc, ProceduresProportion proceduresProportion, String flawNode, String flawType) {
        for (QcTaskHf qcTaskHf : qcTaskHfs) {
            QcTask qcTask = new QcTask();
            BeanUtils.copyProperties(qcTaskHf, qcTask);
            qcTask.setSDrawinglNumber(qcTaskHf.getSDrawingNumber());
            qcTask.setWeldProcessId(qcTaskDatum.getWeldProcessId());
            qcTask.setWeldProcessName(qcTaskDatum.getWeldProcessName());

            String baseMetalDiameter = qcTaskDatum.getBaseMetalDiameter();
            String baseMetalThickness = qcTaskDatum.getBaseMetalThickness();
            String sonMetalDiameter = qcTaskDatum.getSonMetalDiameter();
            String sonMetalThickness = qcTaskDatum.getSonMetalThickness();
            String weldCode = qcTaskDatum.getWeldCode();
            String weldCodes = qcTaskDatum.getWeldCodes();
            if (isConventionalWeld) {
                qcTask.setBaseMetalDiameter(baseMetalDiameter);
                qcTask.setBaseMetalThickness(baseMetalThickness);
                qcTask.setSonMetalDiameter(sonMetalDiameter);
                qcTask.setSonMetalThickness(sonMetalThickness);
                qcTask.setWeldCode(weldCode);
                qcTask.setWeldCodes(weldCodes);
            }

            qcTask.setFlawNode(flawNode);
            qcTask.setFlawType(flawType);
            qcTask.setQcTaskType(isConventionalWeld || fixedWelding ? "8" : "1");
            qcTask.setTaskStatus(QcTaskStatus.SCWWG.status);
            qcTask.setPartOrderId(partOrderId);
            qcTask.setJobNumber(qc.getJobNumber());
            qcTask.setPartDrawingNumber(qc.getPartDrawingNumber());
            qcTask.setPartDrawingName(qc.getPartDrawingName());
            qcTask.setProjectName(qc.getProjectName());
            setQcTaskFlawData(proceduresProportion, qcTask);
            qcTasks.add(qcTask);
        }
    }

    public void updateQcTaskByPartAndWeldTypeId(String partOrderId, String weldId, ProceduresProportion proceduresProportion, String dispatchId, String procedureCode, String procedureName, String procedureId, String standardId, String flawNode, String flawType) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        if (StringUtils.isNotEmpty(weldId)) {
            int updateWeldQcTaskCount = getBqlExecuter().executeBqlStatement(updateWeldQcTaskBql, Arrays.asList(NameSpaceEnum.WeldQcTask.getMetaId()), new IDbParameter[]{
                    getBqlExecuter().makeInParam("flawNode", StringUtils.isNotEmpty(flawNode) ? flawNode : ""),
                    getBqlExecuter().makeInParam("flawType", StringUtils.isNotEmpty(flawType) ? flawType : ""),
                    getBqlExecuter().makeInParam("flawProcessCode", StringUtils.isNotEmpty(procedureCode) ? procedureCode : ""),
                    getBqlExecuter().makeInParam("flawProcessId", StringUtils.isNotEmpty(procedureId) ? procedureId : ""),
                    getBqlExecuter().makeInParam("flawProcessName", StringUtils.isNotEmpty(procedureName) ? procedureName : ""),
                    getBqlExecuter().makeInParam("dispatchOrderId", StringUtils.isNotEmpty(dispatchId) ? dispatchId : ""),
                    getBqlExecuter().makeInParam("qcStandardId", StringUtils.isNotEmpty(standardId) ? standardId : ""),
                    getBqlExecuter().makeInParam("qcStandardName", StringUtils.isNotEmpty(proceduresProportion.getStandardName()) ? proceduresProportion.getStandardName() : ""),
                    getBqlExecuter().makeInParam("samplingProportion", proceduresProportion.getProcedureSamplingProportion() != null ? proceduresProportion.getProcedureSamplingProportion() : 0),
                    getBqlExecuter().makeInParam("partOrderId", StringUtils.isNotEmpty(partOrderId) ? partOrderId : ""),
                    getBqlExecuter().makeInParam("weldId", StringUtils.isNotEmpty(weldId) ? weldId : ""),
            });
            logger.error("同步焊缝,更新质检焊缝任务.数量:{}", updateWeldQcTaskCount);
        }
        getBqlExecuter().getOptions().setOptionType(optionType);
    }

    public void doSaveQcTasks(List<QcTask> qcTasks) {
        logger.error("同步后,生成探伤质检任务数：{}", qcTasks.size());
        if (!qcTasks.isEmpty()) {
            IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
            ArrayList<IChangeDetail> iChangeDetails = new ArrayList<>();
            long s = System.currentTimeMillis();
            for (QcTask qcTask : qcTasks) {
                qcTask.setId(lcp.retrieveDefault().getID());
                String assemblyBatchNo = qcTask.getAssemblyBatchNo();
                if (StringUtils.isBlank(assemblyBatchNo)) {
                    qcTask.setAssemblyBatchNo(getWeldSeqNumberByWeldDetailId(qcTask.getWeldDetailId()));
                }
                String dispatchOrderId = qcTask.getDispatchOrderId();
                if (StringUtils.isNotBlank(dispatchOrderId)) {
                    setYpgStatusForQcTask(getDispatchOrderById(dispatchOrderId), qcTask);
                }
                ModifyChangeDetail iChangeDetail = new ModifyChangeDetail(qcTask.getId());
                LcpEntityDataUtils.generateByBe(iChangeDetail.getPropertyChanges(), qcTask);
                iChangeDetails.add(iChangeDetail);
            }
            lcp.modify(iChangeDetails);
            lcp.save();
            long e = System.currentTimeMillis();
            logger.error("新增探伤任务耗时: " + (e - s) + "毫秒.");
        }
    }

    private String getWeldSeqNumberByWeldDetailId(String weldDetailId) {
        if (StringUtils.isNotBlank(weldDetailId)) {
            String sql = "select MomProcessNo seqNumber from DGMOMPTDGMOMGLLXHFMXB where MOMPROCESSNO is not null and id = '" + weldDetailId + "'";
            List<WeldSeqNumber> weldSeqNumbers = sqlQuery(sql, new BaseConvertToList<WeldSeqNumber>() {
            });
            return weldSeqNumbers.stream().findAny().map(WeldSeqNumber::getSeqNumber).orElse("");
        }
        return "";
    }

    public List<QcTaskHf> queryQcTaskHf(String partOrderId, String weldId, Boolean fixedWelding) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        if (optionType.equals(OptionType.ExecuteBql)) {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        }
        String sql = "select hf.id weldId,hf.MOMWELDTYPEID weldTypeId,fwt.MOMWELDTYPENAME         weldTypeName,hf.MOMPARENTCOMPONENTID     baseMetalId,hf.MOMPARENTMATERIAL        baseMetal,hf.MOMPARENTOUTSIDEDIAMETER baseMetalDiameter,hf.MOMPARENTWALLTHICKNESS   baseMetalThickness,hf.MOMGROOVETYPE groove,hf.MOMWELDINGMETHOD         weldingMethod,hf.MOMWELDCODINGRANGE       weldCodes,hf.MOMWELDINGNUMBER         weldTotalNum,hf.MOMSUBCOMPONENTID        sonMetalId,hf.MOMSUBMATERIAL sonMetal,hf.MOMSUBOUTSIDEDIAMETER    sonMetalDiameter,hf.MOMSUBWALLTHICKNESS      sonMetalThickness,hfmx.MOMWELDCODE weldCode,hfmx.id          weldDetailId,hfmx.QCSYNCWELD  qcSyncWeld,hfmx.MOMDATASTATE hasDeleted,%s,p.COMPNAME pDrawingName,s.DRAWING sDrawingNumber,s.COMPNAME sDrawingName from  DGMOMPTDGMOMGLLXHFB hf left join  DGMOMPTDGMOMGLLXHFMXB hfmx on hf.id = hfmx.PARENTID left join  DGMOMPTDGMOMFGMWELDTYPE fwt on hf.MOMWELDTYPEID = fwt.id left join  DGMOMPTDGFGMCOMPONENT p on hf.MOMPARENTCOMPONENTID = p.id left join  DGMOMPTDGFGMCOMPONENT s on hf.MOMSUBCOMPONENTID = s.id where hf.id = hfmx.PARENTID and hf.MOMWELDTYPEID = fwt.id and hf.MOMPARTORDERPLANID = '" + partOrderId + "' and hf.ID = '" + weldId + "' and (hfmx.QCSYNCWELD is null or hfmx.QCSYNCWELD = '0')";
        List<QcTaskHf> qcTaskHfs = getBqlExecuter().executeSelectStatement(fixedWelding ? String.format(sql, " hf.MOMBY1 ") + " and hf.momby1 is not null " : String.format(sql, "p.DRAWING pDrawingNumber"), new BaseConvertToList<QcTaskHf>() {
        });
        getBqlExecuter().getOptions().setOptionType(optionType);
        return qcTaskHfs;
    }

    public QcTask setPartOrderData(String partOrderId) {
        QcTask qc = new QcTask();
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        IEntityData data = lcp.retrieve(partOrderId).getData();
        String momPartsDrawingName = (String) data.getValue("momPartsDrawingName");
        String momProjectName = (String) data.getValue("momProjectName");
        String momJobNumber = (String) data.getValue("momJobNumber");
        String momPartsDrawingNumber = (String) data.getValue("momPartsDrawingNumber");
        qc.setPartOrderId(partOrderId);
        qc.setJobNumber(momJobNumber);
        qc.setPartDrawingNumber(momPartsDrawingNumber);
        qc.setPartDrawingName(momPartsDrawingName);
        qc.setProjectName(momProjectName);
        qc.setMomWorkshopId((String) data.getValue("MomWorkshopld"));
        return qc;
    }

    private void setQcTaskFlawData(ProceduresProportion proceduresProportion, QcTask qcTask) {
        qcTask.setFlawProcessCode(proceduresProportion.getProcedureCode());
        qcTask.setFlawProcessId(proceduresProportion.getProcedureId());
        qcTask.setFlawProcessName(proceduresProportion.getProcedureName());
        qcTask.setDispatchOrderId(proceduresProportion.getDispatchId());
        qcTask.setQcStandardId(proceduresProportion.getStandardId());
        qcTask.setQcStandardName(proceduresProportion.getStandardName());
        qcTask.setSamplingProportion(proceduresProportion.getProcedureSamplingProportion());
    }

    public QcTask getQcTask(String weldId, String weldDetailId, String flawNode, String flawType) {
        List<IEntityData> query = getQcTaskEntityData(weldId, weldDetailId, flawNode, flawType);
        if (CollectionUtils.isEmpty(query) || query.size() != 1) {
            throw new RuntimeException(String.format("查询已同步探伤任务时出错,参数weldId:{%s},weldDetailId:{%s},flawNode:{%s},flawType:{%s}", weldId, weldDetailId, flawNode, flawType));
        }
        BaseConverter<QcTask> qcTaskBaseConverter = new BaseConverter<QcTask>() {
        };
        return qcTaskBaseConverter.convert(query.get(0));
    }

    public List<IEntityData> getQcTaskEntityData(String weldId, String weldDetailId, String flawNode, String flawType) {
        List<IEntityData> query = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace())
                .query(getEntityFilter(Arrays.asList("weldId", "weldDetailId", "flawNode", "flawType"), Arrays.asList(weldId, weldDetailId, flawNode, flawType)));
        return query;
    }

    public void setNameByIdForProceduresProportion(List<ProceduresProportion> proceduresProportions) {
        for (ProceduresProportion proceduresProportion : proceduresProportions) {
            String procedureId = proceduresProportion.getProcedureId();
            String standardId = proceduresProportion.getStandardId();
            if (StringUtils.isNotEmpty(procedureId)) {
                Process process = getProcess(procedureId);
                proceduresProportion.setProcedureName(process.getMomProcessName());
                proceduresProportion.setProcedureCode(process.getMomProcessCode());
            }
            if (StringUtils.isNotEmpty(standardId) && !"null".equals(standardId)) {
                checkExistById(standardId, NameSpaceEnum.DGMOMGLYJYZZJY);
                IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLYJYZZJY.getNameSpace());
                String standardName = (String) lcp.retrieve(standardId).getData().getValue("MomLevelName");
                proceduresProportion.setStandardName(standardName);
            }
        }
    }

    private List<ProceduresProportion> buildProceduresProportion(List<DynamicColumnFlawData> dynamicColumnFlawDatas) {
        List<ProceduresProportion> proceduresProportions = new ArrayList<>();
        Map<String, List<FlawData>> flawNodeFlawType2FlawDatas = new HashMap<>();

        for (DynamicColumnFlawData flawData : dynamicColumnFlawDatas) {
            String procedureDetail = flawData.getProcedureDetail();
            String value = flawData.getValue();
            if (StringUtils.isEmpty(procedureDetail)) {
                throw new RuntimeException("参数procedureDetail为空!");
            }
            //procedureDetail":"热处理前-RT-procedureId
            logger.error("参数procedureDetail: " + procedureDetail);
            String[] procedureDetailSplit = procedureDetail.split(SEPARATOR);
            if (procedureDetailSplit.length != 3) {
                throw new RuntimeException("参数procedureDetail异常!");
            }
            String flawNode = procedureDetailSplit[0];
            String flawType = procedureDetailSplit[1];
            String property = procedureDetailSplit[2];
            String flawNodeFlawType = flawNode + SEPARATOR + flawType;

            if (flawNodeFlawType2FlawDatas.containsKey(flawNodeFlawType)) {
                List<FlawData> flawDatas = flawNodeFlawType2FlawDatas.get(flawNodeFlawType);
                flawDatas.add(new FlawData(property, value));
            } else {
                List<FlawData> flawDatas = new ArrayList<>();
                flawDatas.add(new FlawData(property, value));
                flawNodeFlawType2FlawDatas.put(flawNodeFlawType, flawDatas);
            }
        }

        for (String key : flawNodeFlawType2FlawDatas.keySet()) {
            ProceduresProportion proceduresProportion = new ProceduresProportion();
            proceduresProportion.setColumnName(key);
            List<FlawData> flawData = flawNodeFlawType2FlawDatas.get(key);
            for (FlawData flawDatum : flawData) {
                setProceduresProportionByProcedureDetail(proceduresProportion, flawDatum.getProperty(), flawDatum.getValue());
            }
            proceduresProportions.add(proceduresProportion);
        }
        return proceduresProportions;
    }

    private void setProceduresProportionByProcedureDetail(ProceduresProportion proceduresProportion, String property, String value) {
        Class<? extends ProceduresProportion> aClass = proceduresProportion.getClass();
        try {
            logger.error("设置ProceduresProportion动态值,property：{};value:{}", property, value);
            if (property.equals("procedureSamplingProportion")) {
                Method declaredMethod = aClass.getDeclaredMethod("set" + property.substring(0, 1).toUpperCase() + property.substring(1), Integer.class);
                declaredMethod.invoke(proceduresProportion, StringUtils.isEmpty(value) ? 0 : Integer.parseInt(value));
            } else {
                Method declaredMethod = aClass.getDeclaredMethod("set" + property.substring(0, 1).toUpperCase() + property.substring(1), String.class);
                declaredMethod.invoke(proceduresProportion, value);
            }
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteQcTask(String partOrderId, String weldId) {
        String deleteQcTaskWhenWeldSync = "delete from DGMOMPTWELDQCTASK qt where qt.WELDID = '" + weldId + "' and qt.PARTORDERID = '" + partOrderId + "' and qt.WELDDETAILID in (select hfmx.id from DGMOMPTDGMOMGLLXHFB hf, DGMOMPTDGMOMGLLXHFMXB hfmx where hf.id = hfmx.PARENTID and hf.MOMPARTORDERPLANID = '" + partOrderId + "' and hf.id = '" + weldId + "' and hfmx.MOMBY7 is null and hfmx.MOMDATASTATE is not null and hfmx.MOMDATASTATE = '1')";
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        int i = getBqlExecuter().executeBqlStatement(deleteQcTaskWhenWeldSync);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        logger.error("已删除焊缝同步;partOrderId:{},weldDetailId:{}", partOrderId, weldId);
        logger.error("删除探伤质检任务,{}条.", i);
    }

    public void deleteQcTaskById(String id) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
        lcp.delete(id);
        lcp.save();
    }

    public void deleteQcTaskByIds(List<String> ids) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
        lcp.delete(ids);
        lcp.save();
    }

    public QcTask getQcTask(String id) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
        RespectiveRetrieveResult retrieve = lcp.retrieve(id);
        BaseConverter<QcTask> qcTaskBaseConverter = new BaseConverter<QcTask>() {
        };
        QcTask qcTask = qcTaskBaseConverter.convert(retrieve.getData());
        return qcTask;
    }

    public List<QcTask> getQcTaskByWeldDetailId(String weldDetailId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
        List<IEntityData> entityData = lcp.query(getEntityFilter(Arrays.asList("weldDetailId"), Arrays.asList(weldDetailId)));
        BaseConverter<QcTask> qcTaskBaseConverter = new BaseConverter<QcTask>() {
        };
        return qcTaskBaseConverter.convertList(entityData);
    }

    public void updatePartPlanOrder(String partOrderId, String hasHydraulic) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        ModifyChangeDetail modifyChangeDetail = new ModifyChangeDetail(partOrderId);
        modifyChangeDetail.setItem("hasHydraulic", hasHydraulic);
        modifyChangeDetail.setItem("hasModelRelation", "2");
        lcp.modify(modifyChangeDetail);
        lcp.save();
    }


    /*public void queryPartType(PartType partType, String partDrawingName, String workShopId) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdWorkshopBql, partDrawingName, "质量", workShopId));
        if (!CollectionUtils.isEmpty(resultRows)) {
            DynamicResultRow resultRow = resultRows.size() == 1 ? resultRows.get(0) : resultRows.get(1);
            partType.setPartTypeId((String) resultRow.get("partTypeId"));
            partType.setPartTypeName((String) resultRow.get("partTypeName"));
        } else {
            String workShopId201 = getWorkShopIdByShortName("201");
            if (workShopId201.equals(workShopId)) {
                resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdWorkshopBql, partDrawingName, "质量", getWorkShopIdByShortName("101")));
                if (CollectionUtils.isEmpty(resultRows)) {
                    resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdWorkshopBql, partDrawingName, "质量", getWorkShopIdByShortName("104")));
                }
                if (!CollectionUtils.isEmpty(resultRows)) {
                    DynamicResultRow resultRow = resultRows.size() == 1 ? resultRows.get(0) : resultRows.get(1);
                    partType.setPartTypeId((String) resultRow.get("partTypeId"));
                    partType.setPartTypeName((String) resultRow.get("partTypeName"));
                }
            }
        }
        getBqlExecuter().getOptions().setOptionType(optionType);
    }*/


    public void queryPartType(PartType partType, String partDrawingName, String workShopId) {
        OptionType originalOptionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<DynamicResultRow> resultRows = executePartTypeQuery(partDrawingName, workShopId);
        if (CollectionUtils.isEmpty(resultRows) && resultRows.size() < 1 && getWorkShopIdByShortName("201").equals(workShopId)) {
            resultRows = executePartTypeQuery(partDrawingName, getWorkShopIdByShortName("101"));
            if (CollectionUtils.isEmpty(resultRows) && resultRows.size() < 1) {
                resultRows = executePartTypeQuery(partDrawingName, getWorkShopIdByShortName("104"));
            }
        }
        populatePartType(partType, resultRows);
        getBqlExecuter().getOptions().setOptionType(originalOptionType);

    }


    public List<DynamicResultRow> executePartTypeQuery(String partDrawingName, String workShopId) {
        String bql = String.format(getPartTypeIdWorkshopBql, partDrawingName, "质量", workShopId);
        return getBqlExecuter().executeSelectStatement(bql);
    }

    private void populatePartType(PartType partType, List<DynamicResultRow> resultRows) {
        if (CollectionUtils.isEmpty(resultRows)) {
            return;
        }
        int targetIndex = resultRows.size() > 1 ? 1 : 0;
        DynamicResultRow resultRow = resultRows.get(targetIndex);
        partType.setPartTypeId((String) resultRow.get("partTypeId"));
        partType.setPartTypeName((String) resultRow.get("partTypeName"));
    }


    public void queryPartType(PartType partType, String partDrawingName) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdBql, partDrawingName, "质量"));
        if (!CollectionUtils.isEmpty(resultRows)) {
            //todo 临时改下
            DynamicResultRow resultRow = resultRows.size() == 1 ? resultRows.get(0) : resultRows.get(1);
            partType.setPartTypeId((String) resultRow.get("partTypeId"));
            partType.setPartTypeName((String) resultRow.get("partTypeName"));
        }
        getBqlExecuter().getOptions().setOptionType(optionType);
    }


    public void updateDispatchQcByQcProjectModelId(String qcProjectModelId) {
        List<QpmDoQt> qpmDoQts = getQpmDoQtsByQcProjectModelId(qcProjectModelId);
        if (!CollectionUtils.isEmpty(qpmDoQts)) {
            List<String> dispatchOrderIds = qpmDoQts.stream().map(QpmDoQt::getDispatchOrderId).collect(Collectors.toList());
            if (!dispatchOrderIds.isEmpty()) {
                List<List<String>> partitionIds = Lists.partition(dispatchOrderIds, 999);
                for (List<String> ids : partitionIds) {
                    int dispatchIds = getBqlExecuter().executeBqlStatement(updateDispatchQcToNull, Arrays.asList(NameSpaceEnum.dispatchOrder.getMetaId()), getBqlExecuter().makeInParam("dispatchIds", ids));
                }
            }
        }
    }

    private void checkWeldModelParam(WeldModelParam weldModelParam) {
        if (weldModelParam == null || StringUtils.isEmpty(weldModelParam.getPartOrderId()) || StringUtils.isEmpty(weldModelParam.getHasHydraulic())) {
            throw new RuntimeException("参数不能为空!");
        }
    }

    public void updatePartOrderQcProjectModel(String partOrderId, String qcProjectModelId) {
        if (StringUtils.isEmpty(partOrderId)) {
            throw new RuntimeException("partOrderId为空!");
        }
        getBqlExecuter().executeBqlStatement(updatePartOrderQcProjectModel, Arrays.asList(NameSpaceEnum.DGMOMGLCLFSCGL.getMetaId()), new IDbParameter[]{
                getBqlExecuter().makeInParam("qcProjectModelId", qcProjectModelId),
                getBqlExecuter().makeInParam("partOrderId", partOrderId),
        });
    }

    public List<ComponentGroup> getComponentGroupsByQcProjectModelId(String qcProjectModelId) {
        List<ComponentGroup> componentGroups = new ArrayList<>();
        List<QpmDoQt> qpmDoQts = getQpmDoQtsByQcProjectModelId(qcProjectModelId);
        if (CollectionUtils.isEmpty(qpmDoQts)) {
            return componentGroups;
        }

        Map<String, List<QpmDoQt>> componentGroup2QpmDoQts = qpmDoQts.stream().filter(x -> StringUtils.isNotBlank(x.getComponentDrawingNumber())).collect(Collectors.groupingBy(qpmDoQt -> qpmDoQt.getComponentDrawingNumber() + " " + qpmDoQt.getBatchNo()));

        componentGroup2QpmDoQts.forEach((k, v) -> {
            ComponentGroup componentGroup = new ComponentGroup();
            componentGroup.setComponentNameAndBatchNo(k);
            componentGroup.setQpmDoQts(v.stream().sorted(Comparator.comparing(q -> Integer.parseInt(StringUtils.isEmpty(q.getSerialNumber()) ? "9999" : q.getSerialNumber()))).sorted(Comparator.comparing(QpmDoQt::getHasMatch)).collect(Collectors.toList()));
            componentGroups.add(componentGroup);
        });
        return componentGroups.stream().sorted(Comparator.comparing(ComponentGroup::getComponentNameAndBatchNo)).collect(Collectors.toList());
    }

    public List<QpmDoQt> getQpmDoQtsByQcProjectModelId(String qcProjectModelId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.QpmDoQt.getNameSpace());
        List<IEntityData> entityDatas = lcp.query(getEntityFilter(Arrays.asList("qcProjectModelId"), Arrays.asList(qcProjectModelId)));
        BaseConverter<QpmDoQt> qpmDoQtBaseConverter = new BaseConverter<QpmDoQt>() {
        };
        List<QpmDoQt> qpmDoQts = qpmDoQtBaseConverter.convertList(entityDatas);
        return qpmDoQts;
    }

    public List<QpmQptQt> getQpmQptQtsByQcProjectModelId(String qcProjectModelId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.QpmQptQt.getNameSpace());
        List<IEntityData> entityDatas = lcp.query(getEntityFilter(Arrays.asList("qcProjectModelId"), Arrays.asList(qcProjectModelId)));
        BaseConverter<QpmQptQt> qpmQptQtBaseConverter = new BaseConverter<QpmQptQt>() {
        };
        List<QpmQptQt> qpmQptQts = qpmQptQtBaseConverter.convertList(entityDatas);
        return qpmQptQts;
    }

    public QcProjectModel getQcProjectModelById(String id) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.QcProjectModel.getNameSpace());
        checkExistById(id, NameSpaceEnum.QcProjectModel);
        RespectiveRetrieveResult retrieve = lcp.retrieve(id);
        IEntityData data = retrieve.getData();
        BaseConverter<QcProjectModel> projectModelBaseConverter = new BaseConverter<QcProjectModel>() {
        };
        QcProjectModel qcProjectModel = projectModelBaseConverter.convert(data);
        return qcProjectModel;
    }


    public void updateDispatchQcByComponentGroups(List<ComponentGroup> componentGroups) {
        for (ComponentGroup componentGroup : componentGroups) {
            List<QpmDoQt> qpmDoQts = componentGroup.getQpmDoQts();
            updateDispatchQc(qpmDoQts);
        }
    }

    public void updateDispatchQc(List<QpmDoQt> qpmDoQts) {
        for (QpmDoQt qpmDoQt : qpmDoQts) {
            String dispatchOrderIds = qpmDoQt.getDispatchOrderId();
            String firstQcTemplateId = qpmDoQt.getFirstQcTemplateId();
            String specialQcTemplateId = qpmDoQt.getSpecialQcTemplateId();
            String mutualQcTemplateId = qpmDoQt.getMutualQcTemplateId();
            String spotQcTemplateId = qpmDoQt.getSpotQcTemplateId();
            String selfQcTemplateId = qpmDoQt.getSelfQcTemplateId();
            String qcStandardId = qpmDoQt.getQcStandardId();
            if (StringUtils.isNotBlank(dispatchOrderIds)
                    && StringUtils.isNotEmpty(qcStandardId)
            ) {

                List<List<String>> partitionIds = Lists.partition(Stream.of(dispatchOrderIds.split(",")).collect(Collectors.toList()), 999);
                for (List<String> doIds : partitionIds) {
                    getBqlExecuter().executeBqlStatement(updateDispatchQc, Arrays.asList(NameSpaceEnum.dispatchOrder.getMetaId()), new IDbParameter[]{
                            getBqlExecuter().makeInParam("firstQcTemplateId", StringUtils.isEmpty(firstQcTemplateId) ? "" : firstQcTemplateId),
                            getBqlExecuter().makeInParam("specialQcTemplateId", StringUtils.isEmpty(specialQcTemplateId) ? "" : specialQcTemplateId),
                            getBqlExecuter().makeInParam("mutualQcTemplateId", StringUtils.isEmpty(mutualQcTemplateId) ? "" : mutualQcTemplateId),
                            getBqlExecuter().makeInParam("spotQcTemplateId", StringUtils.isEmpty(spotQcTemplateId) ? "" : spotQcTemplateId),
                            getBqlExecuter().makeInParam("selfQcTemplateId", StringUtils.isEmpty(selfQcTemplateId) ? "" : selfQcTemplateId),
                            getBqlExecuter().makeInParam("inspectionStandardsId", StringUtils.isEmpty(qcStandardId) ? "" : qcStandardId),
                            getBqlExecuter().makeInParam("dispatchId", doIds)
                    });
                }
            }
        }

    }

    public void saveProjectModelAndRelation(QcProjectModel qcProjectModel) {
        qcProjectModel.setQcTemplateNames(getQcTemplateNamesByParam(qcProjectModel));
        saveProjectModeling(qcProjectModel);
        saveQpmQptQts(qcProjectModel.getQpmQptQts(), qcProjectModel.getId());
        saveQpmDoQtByComponentGroups(qcProjectModel.getComponentGroups(), qcProjectModel.getId());
    }

    public void saveQpmDoQtByComponentGroups(List<ComponentGroup> componentGroups, String projectModelingId) {
        if (CollectionUtils.isEmpty(componentGroups)) {
            throw new RuntimeException("componentGroups不能为空!");
        }
        for (ComponentGroup componentGroup : componentGroups) {
            List<QpmDoQt> qpmDoQts = componentGroup.getQpmDoQts();
            if (CollectionUtils.isEmpty(qpmDoQts)) {
                throw new RuntimeException("qpmDoQts不能为空!");
            }
            for (QpmDoQt qpmDoQt : qpmDoQts) {
                String dispatchOrderId = qpmDoQt.getDispatchOrderId();
                if (StringUtils.isEmpty(dispatchOrderId)) {
                    throw new RuntimeException("dispatchOrderId不能为空!");
                }
                /*String[] split = dispatchOrderId.split(",");
                qpmDoQt.setDispatchOrderId(split[0]);
                qpmDoQt.setQcProjectModelId(projectModelingId);
                saveQpmDoQt(qpmDoQt);*/
            }
        }
    }

    public void saveQpmDoQt(QpmDoQt qpmDoQt) {
        String id = qpmDoQt.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.QpmDoQt.getNameSpace());
        IEntityData entityData = StringUtils.isNotEmpty(id) ? lcp.retrieve(id).getData() : lcp.retrieveDefault();
        qpmDoQt.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, qpmDoQt);
        lcp.save();
    }


    public void saveQpmQptQts(List<QpmQptQt> qpmQptQts, String projectModelingId) {
        for (QpmQptQt qpmQptQt : qpmQptQts) {
            qpmQptQt.setQcProjectModelId(projectModelingId);
            saveQpmQptQt(qpmQptQt);
        }
    }

    public void saveQpmQptQt(QpmQptQt qpmQptQt) {
        String id = qpmQptQt.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.QpmQptQt.getNameSpace());
        IEntityData entityData = StringUtils.isNotEmpty(id) ? lcp.retrieve(id).getData() : lcp.retrieveDefault();
        qpmQptQt.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, qpmQptQt);
        lcp.save();
    }

    private String getQcTemplateNamesByParam(QcProjectModel qcProjectModel) {
        List<QpmQptQt> qpmQptQts = qcProjectModel.getQpmQptQts();
        if (CollectionUtils.isEmpty(qpmQptQts)) {
            throw new RuntimeException("参数qpmQptQts不能为空!");
        }
        if (qpmQptQts.stream().filter(qpmQptQt -> StringUtils.isEmpty(qpmQptQt.getQcTemplateName())).count() > 0) {
            throw new RuntimeException("质检点模板名称不能为空!");
        }
        List<String> qcTemplateNames = qpmQptQts.stream().map(QpmQptQt::getQcTemplateName).collect(Collectors.toList());
        return String.join(",", qcTemplateNames);
    }

    public void saveProjectModeling(QcProjectModel qcProjectModel) {
        String id = qcProjectModel.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.QcProjectModel.getNameSpace());
        IEntityData entityData = StringUtils.isNotEmpty(id) ? lcp.retrieve(id).getData() : lcp.retrieveDefault();
        qcProjectModel.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, qcProjectModel);
        lcp.save();
    }

    public void deleteQcProjectModelAndRelation(String id) {
        getBqlExecuter().executeBqlStatement(deleteProjectModeling, Arrays.asList(NameSpaceEnum.QcProjectModel.getMetaId()), getBqlExecuter().makeInParam("id", id));
        getBqlExecuter().executeBqlStatement(deleteQpmQptQt, Arrays.asList(NameSpaceEnum.QpmQptQt.getMetaId()), getBqlExecuter().makeInParam("qcProjectModelId", id));
        getBqlExecuter().executeBqlStatement(deleteQpmDoQt, Arrays.asList(NameSpaceEnum.QpmDoQt.getMetaId()), getBqlExecuter().makeInParam("qcProjectModelId", id));
    }


    private List<QpmDoQtVo> setQpmDoQtsIfMatch(List<QpmDoQtVo> v, List<QpmDoQtVo> fpisDetails, List<QpmDoQtVo> qcPointTemplateDetails) {
        List<QpmDoQtVo> qpmDoQtVos = new ArrayList<>();
        Map<String, String> mapForQcStandardId = fpisDetails.stream().collect(Collectors.toMap(f -> f.getProcessCode() + "," + (StringUtils.isEmpty(f.getQcPointType()) ? "" : /*f.getQcPointType()*/""), s -> StringUtils.isEmpty(s.getQcStandardId()) ? "" : s.getQcStandardId(), (key1, key2) -> key2));
        Map<String, QpmDoQtVo> mapForQcPointTemplateDetail = qcPointTemplateDetails.stream().collect(Collectors.toMap(f -> f.getProcessCode() + "," + (StringUtils.isEmpty(f.getQcPointType()) ? "" : /*f.getQcPointType()*/""), s -> s, (key1, key2) -> key2));
        v.forEach(qpmDoQtVo -> {
            String processCode = qpmDoQtVo.getProcessCode();
            String processName = qpmDoQtVo.getProcessName();
            String qcPointType = qpmDoQtVo.getQcPointType();
            String key = processCode + "," + (StringUtils.isEmpty(qcPointType) ? "" : /*qcPointType*/"");
            qpmDoQtVo.setQcStandardId(mapForQcStandardId.get(key));
            setBindingQcFormTemplateId(key, qpmDoQtVo, mapForQcPointTemplateDetail);
            qpmDoQtVo.setHasMatch(mapForQcStandardId.containsKey(key) && mapForQcPointTemplateDetail.containsKey(key) ? "1" : "0");
            qpmDoQtVo.setCodeNumber(qpmDoQtVo.getCodeNumber());
            qpmDoQtVos.add(qpmDoQtVo);
        });
        return qpmDoQtVos.stream().sorted(Comparator.comparing(q -> Integer.parseInt(StringUtils.isEmpty(q.getSerialNumber()) ? "9999" : q.getSerialNumber()))).sorted(Comparator.comparing(QpmDoQtVo::getHasMatch)).collect(Collectors.toList());
    }

    private void setBindingQcFormTemplateId(String key, QpmDoQtVo qpmDoQtVo, Map<String, QpmDoQtVo> mapForQcPointTemplateDetail) {
        QpmDoQtVo qcPointTemplateDetail = mapForQcPointTemplateDetail.get(key);
        if (qcPointTemplateDetail != null) {
            qpmDoQtVo.setSelfQcTemplateId(qcPointTemplateDetail.getSelfQcTemplateId());
            qpmDoQtVo.setMutualQcTemplateId(qcPointTemplateDetail.getMutualQcTemplateId());
            qpmDoQtVo.setFirstQcTemplateId(qcPointTemplateDetail.getFirstQcTemplateId());
            qpmDoQtVo.setSpotQcTemplateId(qcPointTemplateDetail.getSpotQcTemplateId());
            qpmDoQtVo.setSpecialQcTemplateId(qcPointTemplateDetail.getSpecialQcTemplateId());
        }
    }

    public void qcTaskGenerate(DispatchOrder dispatchOrder, QcStandard qcStandard, List<QcTask> qcTasks) {
        String specialQcTemplateId = dispatchOrder.getSpecialQcTemplateId();
        String firstQcTemplateId = dispatchOrder.getFirstQcTemplateId();
        String selfQcTemplateId = dispatchOrder.getSelfQcTemplateId();
        String mutualQcTemplateId = dispatchOrder.getMutualQcTemplateId();
        String spotQcTemplateId = dispatchOrder.getSpotQcTemplateId();
        //专检
        if (StringUtils.isNotBlank(specialQcTemplateId)) {
            doQcTaskGenerate(dispatchOrder, qcStandard, qcTasks, specialQcTemplateId, QcTaskTypeRecord.NORMAL);
        }
        //自检
        if (StringUtils.isNotBlank(selfQcTemplateId)) {
            doQcTaskGenerate(dispatchOrder, qcStandard, qcTasks, selfQcTemplateId, QcTaskTypeRecord.SELF);
        }
        //首检
        if (StringUtils.isNotBlank(firstQcTemplateId)) {
            doQcTaskGenerate(dispatchOrder, qcStandard, qcTasks, firstQcTemplateId, QcTaskTypeRecord.FIRST);
        }
        //抽检
        if (StringUtils.isNotBlank(spotQcTemplateId)) {
            doQcTaskGenerate(dispatchOrder, qcStandard, qcTasks, spotQcTemplateId, QcTaskTypeRecord.SAMPLING);
        }
        //互检
        if (StringUtils.isNotBlank(mutualQcTemplateId)) {
            doQcTaskGenerate(dispatchOrder, qcStandard, qcTasks, mutualQcTemplateId, QcTaskTypeRecord.MUTUAL);
        }
    }

    public void doQcTaskGenerate(DispatchOrder dispatchOrder, QcStandard qcStandard, List<QcTask> qcTasks, String qcTemplateId, QcTaskTypeRecord qcTaskTypeRecord) {
        QcFormTemplate qcFormTemplate = getById(qcTemplateId, NameSpaceEnum.QcFormTemplate, new BaseConverter<QcFormTemplate>() {
        });
        if (Objects.isNull(qcFormTemplate) /*|| !PRODUCTION_FINISH_STATUS.equals(dispatchOrder.getProductionStatus())*/) {
            logger.error("未生成质检任务,派工单状态-{},质检表单-{}.", dispatchOrder.getProductionStatus(), qcFormTemplate == null ? "空" : qcFormTemplate.getName());
        }
        QcTask qcTaskFromDb = getOneByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("dispatchOrderId", "qcFormTemplateId", "qcStandardId", "qcTaskType"), Arrays.asList(dispatchOrder.getId(), qcTemplateId, qcStandard.getId(), qcTaskTypeRecord.status)), new BaseConverter<QcTask>() {
        });
        if (!Objects.isNull(qcTaskFromDb)) {
            if (StringUtils.isBlank(qcTaskFromDb.getAssemblyBatchNo())) {
                handleAssemblyBatchNoByDispatchOrderId(dispatchOrder.getId(), qcTaskFromDb);
                qcTasks.add(qcTaskFromDb);
            } else {
                logger.error("该生成质检任务已存在,已忽略生成,派工单ID：{},质检表单ID：{},检验标准ID：{}", dispatchOrder.getId(), qcTemplateId, qcStandard.getId());
            }
        } else {
            qcTasks.add(getQcTask(dispatchOrder, qcStandard, qcFormTemplate, qcTaskTypeRecord));
        }
    }

    @NotNull
    public QcTask getQcTask(DispatchOrder dispatchOrder, QcStandard qcStandard, QcFormTemplate specialQcFormTemplate, QcTaskTypeRecord qcTaskTypeRecord) {
        QcTask qcTask = buildQcTask(dispatchOrder, specialQcFormTemplate.getId(), qcTaskTypeRecord);
        if (qcStandard != null) {
            qcTask.setQcStandardName(qcStandard.getName());
            qcTask.setQcStandardId(qcStandard.getId());
        }
        qcTask.setQcFormTemplateName(specialQcFormTemplate.getName());
        return qcTask;
    }

    @NotNull
    public DispatchOrder getDispatchOrderById(String dispatchOrderId) {
        DispatchOrder dispatchOrder = getById(dispatchOrderId, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrder>() {
        });
        return dispatchOrder;
    }

    public QcTask buildQcTask(DispatchOrder dispatchOrder, String templateId, QcTaskTypeRecord qcTaskTypeRecord) {
        QcTask qcTask = new QcTask();
        qcTask.setReportTime(new Date());
        qcTask.setQcFormTemplateId(templateId);
        qcTask.setQcTaskType(qcTaskTypeRecord.status);
        qcTask.setTaskStatus(QcTaskStatus.YPG.status);
        if (dispatchOrder != null) {
            String dispatchOrderId = dispatchOrder.getId();
            qcTask.setDispatchOrderId(dispatchOrderId);
            qcTask.setJobNumber(dispatchOrder.getJobNumber());
            qcTask.setPartDrawingName(dispatchOrder.getPartsDrawingName());
            qcTask.setPartDrawingNumber(dispatchOrder.getPartsDrawingNumber());
            qcTask.setPDrawingName(dispatchOrder.getComponentDrawingName());
            qcTask.setPDrawingNumber(dispatchOrder.getComponentDrawingNumber());
            qcTask.setProjectName(dispatchOrder.getProjectName());
            qcTask.setQcPointTypeName("0".equals(dispatchOrder.getQcPointType()) ? "H" : "1".equals(dispatchOrder.getQcPointType()) ? "W" : "未知");
            qcTask.setQcStandardId(dispatchOrder.getInspectionStandardsId());
            qcTask.setMomWorkshopId(dispatchOrder.getMomWorkshopld());
            qcTask.setPartOrderId(dispatchOrder.getPartOrderPlanId());
            qcTask.setAssemblyBatchNo(dispatchOrder.getBatchNo());
            setYpgStatusForQcTask(dispatchOrder, qcTask);
            handleAssemblyBatchNoByDispatchOrderId(dispatchOrderId, qcTask);
            logger.error("buildQcTask end,dispatchOrderId:{}", dispatchOrderId);
        }
        return qcTask;
    }

    public void handleAssemblyBatchNoByDispatchOrderId(String dispatchOrderId, QcTask qcTask) {
        String shortName = getWorkShopNameByDispatchOrderId(dispatchOrderId);
        if (shortName.contains("101") || shortName.contains("201")) {
            qcTask.setTaskStatus(QcTaskStatus.YPG.status);
            qcTask.setAssemblyBatchNo(get101AssemblyBatchNoByDispatchOrderId(dispatchOrderId));
        } else if (shortName.contains("102")) {
            qcTask.setAssemblyBatchNo(get102AssemblyBatchNoByDispatchOrderId(dispatchOrderId));
        }
        if (shortName.contains("103")) {
            qcTask.setTaskStatus(QcTaskStatus.YPG.status);
        }
        if (shortName.contains("104")) {
            qcTask.setTaskStatus(QcTaskStatus.YPG.status);
        }
        if (shortName.contains("106")) {
            qcTask.setTaskStatus(QcTaskStatus.YPG.status);
        }
    }

    private void setYpgStatusForQcTask(DispatchOrder dispatchOrder, QcTask qcTask) {
        if (dispatchOrder != null && qcTask != null && ("YWG".equals(dispatchOrder.getProductionStatus()) || "2".equals(dispatchOrder.getProductionStatus()))) {
            qcTask.setTaskStatus(QcTaskStatus.YPG.status);
        }
    }

    public String getWorkShopNameByDispatchOrderId(String dispatchOrderId) {
        String sql = "Select distinct  gc.MOMFACTORYSHORTNAME from DGMOMPTDISPATCHORDER do ,DGMOMPTGCJMSYMGCGL gc where do.id = '" + dispatchOrderId + "' and do.MOMWORKSHOPLD = gc.id";
        Object o = sqlQuery(sql);
        String w = Objects.isNull(o) ? "" : o.toString();
        return w;
    }

    public String get101AssemblyBatchNoByDispatchOrderId(String dispatchOrderId) {
        String sql = "select distinct bzmx.MOMCODENUMBER codeNumber from DGMOMPTCOMPONENTBATCHORDER cbo,DGMOMPTDISPATCHORDER do,DGMOMPTDGMOMGLHQYSCZXBHBZMX bzmx where do.ID = '" + dispatchOrderId + "' and cbo.id = do.BATCHCOMPONENTORDERID and cbo.id = bzmx.MOMCOMPONENTBATCHID and (bzmx.MOMDATASTATE is null or bzmx.MOMDATASTATE = '0')";
        Object o = sqlQuery(sql);
        return Objects.isNull(o) ? "" : o.toString();
    }

    public String get102AssemblyBatchNoByDispatchOrderId(String dispatchOrderId) {
        String sql = "select distinct xbk.MOMBATCHNO batchno from DGMOMPTDISPATCHORDER mdo,DGMOMPTDGMOMGLLJEJKGLXBK xbk where mdo.ID = '" + dispatchOrderId + "' and mdo.BATCHCOMPONENTORDERID = xbk.MOMBATCHPRODUCTIONORDERID and (xbk.MOMDATASTATE is null or xbk.MOMDATASTATE = '0') and xbk.MOMMATERIALFORM = '2'";
        Object o = sqlQuery(sql);
        return Objects.isNull(o) ? "" : o.toString();
    }

    private Map<String, List<QpmDoQtVo>> handleQpmDoQtVos(List<QpmDoQtVo> list) {
        // 按 componentDrawingNumber 分组，并且 batchNo 用 - 隔开作为新的键
        Map<String, List<QpmDoQtVo>> grouped = list.stream()
                .collect(Collectors.groupingBy(QpmDoQtVo::getComponentDrawingNumber));
        // 处理每个分组的 batchNo，将它们用 - 隔开并去重，同时处理 dispatchOrderId 和 codeNumber 的去重
        Map<String, List<QpmDoQtVo>> result = grouped.entrySet().stream()
                .map(entry -> {
                    String componentDrawingNumber = entry.getKey();
                    List<QpmDoQtVo> group = entry.getValue();
                    List<QpmDoQtVo> newGroup = new ArrayList<>();
                    // 获取 batchNo 去重并用 - 隔开
                    List<Integer> batchNos = group.stream()
                            .map(x -> Integer.parseInt(CharMatcher.inRange('0', '9').retainFrom(x.getBatchNo())))
                            .distinct()
                            .sorted(Comparator.comparing(Integer::intValue))
                            .collect(Collectors.toList());

                    // 创建新的分组键：componentDrawingNumber + batchNos
                    String showBatchNos = "";
                    if (batchNos.size() == 1) {
                        showBatchNos = "1#";
                    } else {
                        showBatchNos = batchNos.get(0) + "#~" + batchNos.get(batchNos.size() - 1) + "#";
                    }
                    String newKey = componentDrawingNumber + "  " + showBatchNos;


                    Map<String, List<QpmDoQtVo>> processCodeGrouped = group.stream().collect(Collectors.groupingBy(QpmDoQtVo::getProcessCode));

                    processCodeGrouped.forEach((k, v) -> {
                        QpmDoQtVo qpmDoQtVo = new QpmDoQtVo();
                        QpmDoQtVo source = v.get(0);
                        BeanUtils.copyProperties(source, qpmDoQtVo);
                        qpmDoQtVo.setDispatchOrderId(v.stream().map(QpmDoQtVo::getDispatchOrderId).distinct().collect(Collectors.joining(",")));
                        qpmDoQtVo.setCodeNumber(v.stream().map(QpmDoQtVo::getCodeNumber).distinct().collect(Collectors.joining(",")));
                        newGroup.add(qpmDoQtVo);
                    });
                    /*

                    // 获取 dispatchOrderId 去重并用逗号连接
                    Set<String> uniqueDispatchOrderIds = group.stream()
                            .filter(x->x.getComponentDrawingNumber().equals(componentDrawingNumber))
                            .map(QpmDoQtVo::getDispatchOrderId)
                            .collect(Collectors.toSet());

                    // 获取 codeNumber 去重并用 "-" 隔开
                    Set<String> uniqueCodeNumbers = group.stream()
                            .filter(x->x.getComponentDrawingNumber().equals(componentDrawingNumber))
                            .map(QpmDoQtVo::getCodeNumber)
                            .collect(Collectors.toSet());




                    // 为每个 QpmDoQtVo 对象更新 dispatchOrderId 和 codeNumber 字段
                    group.forEach(vo -> {
                        // 更新 dispatchOrderId 和 codeNumber，其他字段不变
                        vo.setDispatchOrderId(String.join(",", uniqueDispatchOrderIds));
                        vo.setCodeNumber(String.join("-", uniqueCodeNumbers));
                        vo.setBatchNo("");
                    });*/

                    return new AbstractMap.SimpleEntry<>(newKey, newGroup.stream().distinct().collect(Collectors.toList()));
                })
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        return result;
    }

    public void parseAndSetBaseMetal(QcTaskHf target, String input, boolean base) {
        if (target == null) return;
        if (input == null) input = "";
        String sourceInput = input;
        input = input.trim();

        // "/" 或空  → 清空两个字段
        if (input.equals("/") || input.isEmpty()) {
            target.setBaseMetalDiameter(null);
            target.setBaseMetalThickness(null);
            return;
        }

        // 去掉前缀 Φ / φ / δ
        input = input.replaceAll("^[ΦφδRr]", "").trim();

        String diameter = null;
        String thickness = null;

        // 有 "×"（乘号）
        if (input.contains("×")) {
            String[] arr = input.split("×");
            if (arr.length == 2) {
                diameter = arr[0].trim();
                thickness = arr[1].trim();
            }
        } else {
            // 单值：δ68 → diameter = "68"
//            diameter = input.trim();
            thickness = extractNumber(input);
        }
        if (base) {
            target.setBaseMetalDiameter(diameter);
            target.setBaseMetalThickness(thickness);
        } else {
            target.setSonMetalDiameter(diameter);
            target.setSonMetalThickness(thickness);
        }
    }

    public static String extractNumber(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        // 匹配整数或小数
        Pattern pattern = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher matcher = pattern.matcher(input);

        // 如果找到了就返回匹配到的数字字符串
        if (matcher.find()) {
            return matcher.group();
        }

        return ""; // 没找到数字则返回空
    }


    private List<QcTask> parse104WeldModel(String samplingProportion, String weldNodeName) {
        List<DetectionItem> detectionItems = DetectionItem.parseLine(samplingProportion);
        if (CollectionUtils.isEmpty(detectionItems)) {
            throw new RuntimeException("参数异常,比例描述:" + samplingProportion);
        }

        List<QcTask> qcTasks = new ArrayList<>();
        for (DetectionItem detectionItem : detectionItems) {
            String name = detectionItem.getName();
            int percent = detectionItem.getPercent();
            IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momRemark", "momDataState"), Arrays.asList(name, "0")));
            oneByEntityFilter = oneByEntityFilter == null ? getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momTsMethod", "momDataState"), Arrays.asList(name, "0"))) : oneByEntityFilter;
            if (oneByEntityFilter == null) {
                throw new RuntimeException("请先确认探伤方式维护是否已添加:" + name);
            }
            String momTsMethod = (String) oneByEntityFilter.getValue("momTsMethod");
            if (percent > 0) {
                String realNodeName = "";
                switch (weldNodeName) {
                    case "beforeHtDesc":
                        realNodeName = "热处理前";
                        break;
                    case "afterHt1Desc":
                        realNodeName = "第一次热处理后";
                        break;
                    case "afterHt2Desc":
                        realNodeName = "第二次热处理后";
                        break;
                    case "afterHt3Desc":
                        realNodeName = "第三次热处理后";
                        break;
                    case "afterHt4Desc":
                        realNodeName = "第四次热处理后";
                        break;
                    case "afterHt5Desc":
                        realNodeName = "第五次热处理后";
                        break;
                    case "afterWpDesc":
                        realNodeName = "水压后";
                        break;
                    default:
                        break;
                }
                QcTask qt = new QcTask();
                qt.setFlawNode(realNodeName);
                qt.setFlawType(momTsMethod);
                qt.setSamplingProportion(percent);
                qcTasks.add(qt);
            }
        }
        return qcTasks;
    }


    private List<QcTask> extractAndParseQcTasks(WeldModelingConfig104 config) {
        List<QcTask> allParsedTasks = new ArrayList<>();
        String weldDetailId = config.getWeldDetailId();
        List<DescPair> pairs = Arrays.asList(
                new DescPair(config.getAfterHt1Desc(), "afterHt1Desc"),
                new DescPair(config.getAfterHt2Desc(), "afterHt2Desc"),
                new DescPair(config.getAfterHt3Desc(), "afterHt3Desc"),
                new DescPair(config.getAfterHt4Desc(), "afterHt4Desc"),
                new DescPair(config.getAfterHt5Desc(), "afterHt5Desc"),
                new DescPair(config.getBeforeHtDesc(), "beforeHtDesc"),
                new DescPair(config.getAfterWpDesc(), "afterWpDesc")
        );
        for (DescPair pair : pairs) {
            if (StringUtils.isNotBlank(pair.getDesc())) {
                List<QcTask> tasks = parse104WeldModel(pair.getDesc(), pair.getTypeName());
                if (!CollectionUtils.isEmpty(tasks)) {
                    allParsedTasks.addAll(tasks);
                }
            }
        }
        if (!allParsedTasks.isEmpty()) {
            config.setPropertyQcTask(allParsedTasks);
        }
        return allParsedTasks;
    }

    public List<QcTask> createQcTaskByWeldModelConfig(String afterHt2DescJson, String samplingProportion, String flawNode) {
        Map<String, List<String>> resultMap = JSON.parseObject(
                afterHt2DescJson,
                new TypeReference<Map<String, List<String>>>() {
                }
        );

        List<DetectionItem> detectionItems = DetectionItem.parseLine(samplingProportion);
        if (CollectionUtils.isEmpty(detectionItems)) {
            throw new RuntimeException("参数异常,比例描述:" + samplingProportion);
        }
        List<QcTask> toDbTasks = new ArrayList<>();

        resultMap.forEach((flawType, dispatchOrderIds) -> {
            List<DetectionItem> dis = detectionItems.stream().filter(x -> x.getName().equals(flawType)).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(dis)) {
                DetectionItem detectionItem = dis.get(0);
                if (detectionItem.getPercent() > 0) {
                    List<DispatchOrderWeld> allDos = getByIds(dispatchOrderIds, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrderWeld>() {
                    });
                    List<String> dispatchOrderIdsToTask = allDos.stream().filter(x -> StringUtils.isNotBlank(x.getMomGz()) && x.getMomGz().contains("探伤") && "0".equals(x.getQcPointType())).map(DispatchOrderWeld::getId).distinct().collect(Collectors.toList());
                    for (String dispatchOrderId : dispatchOrderIdsToTask) {
                        QcTask toDbTask = new QcTask();
                        toDbTask.setFlawType(flawType);
                        toDbTask.setDispatchOrderId(dispatchOrderId);
                        toDbTask.setFlawNode(flawNode);
                        toDbTask.setSamplingProportion(detectionItem.getPercent());
                        toDbTasks.add(toDbTask);
                    }
                }
            }
        });
        return toDbTasks;
    }


    public List<PartsOrder> getAllPlanOrdersByJobNumber(String momJobNumber) {
        String allPlanOrderByJnSql = "select distinct s.id,s.momJobNumber,s.momPartsDrawingNumber,s.momPartsDrawingName,s.momProjectName from DGMOMPTDGMOMGLCLFSCGL s where s.MOMJOBNUMBER = '" + momJobNumber + "' and s.HASDELETED = '0'";
        List<PartsOrder> allPlanOrders = sqlQuery(allPlanOrderByJnSql, new BaseConvertToList<PartsOrder>() {
        });
        return allPlanOrders;
    }
}
