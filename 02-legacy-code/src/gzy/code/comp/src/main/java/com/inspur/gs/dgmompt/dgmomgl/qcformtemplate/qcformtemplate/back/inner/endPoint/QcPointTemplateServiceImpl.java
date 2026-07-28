package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis.FpisProcessVo;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.qcPointTemplate.QcPointTemplate;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.qcPointTemplate.QcPointTemplateDetail;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: QcPointTemplateServiceImpl
 * @date 2023年10月04日 10:32
 */
public class QcPointTemplateServiceImpl extends BaseService implements QcPointTemplateService {
    private String queryProcessByStandardTemplateId = "select MOMPROCESSID processId,MOMSERIALNUMBER serialNumber,MOMPROCESSCODE processCode,MOMPROCESSNAME processName,MOMQUALITYPOINT qcPointType from " + NameSpaceEnum.DGMOMGLLJBZGXMB + ".DGMOMGLLJBZGXMXB" + " where PARENTID = @standardProcessTemplateId and MOMDATASTATE = 0 and momlsabandon = 0 order by MOMSERIALNUMBER";
    @Override
    public QcPointTemplate queryQcPointTemplate(String id) {
        return beginBefSession(new CallBackReturn<QcPointTemplate>() {
            @Override
            public QcPointTemplate execute() {
                QcPointTemplate qcPointTemplate = getQcPointTemplate(id);
                if (qcPointTemplate != null) {
                    String processTemplateId = qcPointTemplate.getProcessTemplateId();
                    List<QcPointTemplateDetail> qcPointTemplateDetail = buildLatestDataIfNecessary(getQcPointTemplateDetailByQcPointTemplateId(qcPointTemplate.getId()), getFpisProcessVoList(processTemplateId));
                    qcPointTemplate.setQcPointTemplateDetail(qcPointTemplateDetail.stream().sorted(Comparator.comparing(QcPointTemplateDetail::getDataStatus)).collect(Collectors.toList()));
                }
                return qcPointTemplate;
            }
        });
    }

    /**
     * 质检点模版 新增/编辑
     * @param qcPointTemplate
     */
    @Override
    public void upsertQcPointTemplate(QcPointTemplate qcPointTemplate) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String id = qcPointTemplate.getId();
                if (StringUtils.isNotEmpty(id)) {
                    checkExistById(id,NameSpaceEnum.QC_POINT_TEMPLATE);
                }
                saveQcPointTemplate(qcPointTemplate);
                String deleteQcTemplateDetailSql = "delete from DGMOMPTQCTEMPLATEDETAIL where QCPOINTTEMPLATEID = '"+ id +"'";
                int i = sqlExecute(deleteQcTemplateDetailSql);
                List<QcPointTemplateDetail> qcPointTemplateDetail = qcPointTemplate.getQcPointTemplateDetail();
                if (!CollectionUtils.isEmpty(qcPointTemplateDetail)) {
                    for (QcPointTemplateDetail pointTemplateDetail : qcPointTemplateDetail) {
                        pointTemplateDetail.setQcPointTemplateId(qcPointTemplate.getId());
                        pointTemplateDetail.setId("");
                    }
                    batchSave(qcPointTemplateDetail,NameSpaceEnum.QC_POINT_TEMPLATE_DETAIL);
                }
            }
        });

    }

    public void saveQcPointTemplateDetail(QcPointTemplateDetail pointTemplateDetail) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.QC_POINT_TEMPLATE_DETAIL.getNameSpace());
        String id = pointTemplateDetail.getId();
        checkExistById(id, NameSpaceEnum.QC_POINT_TEMPLATE_DETAIL);
        IEntityData entityData = StringUtils.isEmpty(id) ? lcp.retrieveDefault() : lcp.retrieve(id).getData();
        pointTemplateDetail.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData,pointTemplateDetail);
        lcp.save();
    }

    public void saveQcPointTemplate(QcPointTemplate qcPointTemplate) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.QC_POINT_TEMPLATE.getNameSpace());
        String id = qcPointTemplate.getId();
        IEntityData entityData = StringUtils.isEmpty(id) ? lcp.retrieveDefault() : lcp.retrieve(id).getData();
        qcPointTemplate.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, qcPointTemplate);
        lcp.save();
    }


    public List<QcPointTemplateDetail> getQcPointTemplateDetailByQcPointTemplateId(String qcPointTemplateId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.QC_POINT_TEMPLATE_DETAIL.getNameSpace());
        List<IEntityData> entityDatas = lcp.query(getEntityFilter(Arrays.asList("qcPointTemplateId"), Arrays.asList(qcPointTemplateId)));
        BaseConverter<QcPointTemplateDetail> qcPointTemplateDetailBaseConverter = new BaseConverter<QcPointTemplateDetail>(){};
        List<QcPointTemplateDetail> qcPointTemplateDetails = qcPointTemplateDetailBaseConverter.convertList(entityDatas);
        return qcPointTemplateDetails;
    }

    public QcPointTemplate getQcPointTemplate(String id) {
        IStandardLcp qcPointTemplateLcp = getLcp(NameSpaceEnum.QC_POINT_TEMPLATE.getNameSpace());
        RespectiveRetrieveResult retrieve = qcPointTemplateLcp.retrieve(id);
        BaseConverter<QcPointTemplate> qcPointTemplateBaseConverter = new BaseConverter<QcPointTemplate>(){};
        IEntityData data = retrieve.getData();
        QcPointTemplate qcPointTemplate = qcPointTemplateBaseConverter.convert(data);
        return qcPointTemplate;
    }


    private List<QcPointTemplateDetail> buildLatestDataIfNecessary(List<QcPointTemplateDetail> resultData, List<FpisProcessVo> newData) {
        if (CollectionUtils.isEmpty(newData)) {
            if (!CollectionUtils.isEmpty(resultData)) {
                resultData.forEach(x->x.setDataStatus(2));
            }
            return resultData;
        }

        List<String> newDataProcessIds = newData.stream().map(FpisProcessVo::getProcessId).distinct().collect(Collectors.toList());
        List<String> oldDataProcessIds = resultData.stream().map(QcPointTemplateDetail::getProcessId).distinct().collect(Collectors.toList());
        resultData.stream().filter(o -> newDataProcessIds.contains(o.getProcessId())).forEach(x -> {
            x.setDataStatus(3);
        });
        resultData.stream().filter(o -> !newDataProcessIds.contains(o.getProcessId())).forEach(x -> {
            x.setDataStatus(2);
        });
        List<FpisProcessVo> addDatas = newData.stream().filter(n -> !oldDataProcessIds.contains(n.getProcessId())).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addDatas)) {
            addDatas.stream().forEach(x -> {
                QcPointTemplateDetail qptd = new QcPointTemplateDetail();
                BeanUtils.copyProperties(x,qptd);
                qptd.setDataStatus(1);
                resultData.add(qptd);
            });
        }
        return resultData;
    }

    public List<FpisProcessVo> getFpisProcessVoList(String processTemplateId) {
        String queryProcessByStandardTemplateId = "select MOMPROCESSID processId,MOMSERIALNUMBER serialNumber,MOMPROCESSCODE processCode,MOMPROCESSNAME processName,MOMQUALITYPOINT qcPointType from " + NameSpaceEnum.DGMOMGLLJBZGXMB + ".DGMOMGLLJBZGXMXB" + " where PARENTID = @standardProcessTemplateId   and (MOMDATASTATE is null or MOMDATASTATE = 0)  and (momlsabandon is null or momlsabandon = 0) order by MOMSERIALNUMBER";
        List<FpisProcessVo> fpisProcessVos = getBqlExecuter().executeSelectStatement(queryProcessByStandardTemplateId, Arrays.asList(NameSpaceEnum.DGMOMGLLJBZGXMB.getMetaId()), new BaseConvertToList<FpisProcessVo>() {
        }, getBqlExecuter().makeInParam("standardProcessTemplateId", processTemplateId));
        return fpisProcessVos;
    }
}
