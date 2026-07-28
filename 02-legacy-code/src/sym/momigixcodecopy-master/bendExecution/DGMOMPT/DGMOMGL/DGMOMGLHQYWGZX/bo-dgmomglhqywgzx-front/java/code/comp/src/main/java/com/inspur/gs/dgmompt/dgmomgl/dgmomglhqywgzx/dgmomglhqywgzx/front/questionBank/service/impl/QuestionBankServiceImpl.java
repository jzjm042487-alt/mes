package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.service.impl;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto.QuestionBankDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto.QuestionBankMXDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto.STRecordMXDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto.STRecordMainDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.service.IQuestionBankService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.vo.QuestionBankVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LcpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuestionBankServiceImpl extends BaseService implements IQuestionBankService {
    public static final String STJLMX_CODES_STR = "DGMOMGLSYMSTJLMXB";
    public static final String TK_ALL_SQL = "SELECT res.ID,\n" +
            "       res.topic,\n" +
            "       res.topicType,\n" +
            "       res.grade,\n" +
            "       res.knowledgePoints\n" +
            "FROM (SELECT tkb.*\n" +
            "      FROM DGMOMPTDGMOMGLSYMTKB tkb\n" +
            "               LEFT JOIN (SELECT tkMainId, COUNT(*) AS ATTEMPT_COUNT\n" +
            "                          FROM DGMOMPTDGMOMGLSYMSTJLMXB mx\n" +
            "                                   left join DGMOMPTDGMOMGLSYMSTJLB m on mx.PARENTID = m.ID\n" +
            "                          WHERE m.STUSER = '%s'\n" +
            "                          GROUP BY tkMainId) jl ON tkb.ID = jl.tkMainId\n" +
            "      WHERE tkb.MOMDATASTATE = 0\n" +
            "        and tkb.TOPICTYPE = '%s'\n" +
            "      ORDER BY NVL(jl.ATTEMPT_COUNT, 0) ASC, DBMS_RANDOM.VALUE) res\n" +
            "WHERE ROWNUM <= %s";

    public static final String TK_MAIN_SQL = "select tk.ID,\n" +
            "       tk.topic,\n" +
            "       tk.topicType,\n" +
            "       tk.grade,\n" +
            "       tk.knowledgePoints\n" +
            "from DGMOMPTDGMOMGLSYMSTJLMXB jlmx\n" +
            "         left join DGMOMPTDGMOMGLSYMTKB tk on tk.ID = jlmx.TKMAINID\n" +
            "where jlmx.MOMDATASTATE = 0\n" +
            "  and jlmx.PARENTID = '%s'";
    public static final String TK_MX_SQL = "select tkmx.ID,\n" +
            "       tkmx.MOMOPTION,\n" +
            "       tkmx.correctAnswer,\n" +
            "       tkmx.analysis,\n" +
            "       tkmx.PARENTID\n" +
            "from DGMOMPTDGMOMGLSYMTKMXB tkmx\n" +
            "where MOMDATASTATE = 0\n" +
            "  and tkmx.PARENTID in (%s)";
    public static final String TK_TKMX_ALL_SQL = "select\n" +
            "    tk.ID,\n" +
            "    tm.ID tkmxId,\n" +
            "    sm.PARENTID stJLId,\n" +
            "    sm.ID stJLMxId,\n" +
            "    tk.topic,\n" +
            "    tk.topicType,\n" +
            "    tk.grade,\n" +
            "    tk.knowledgePoints,\n" +
            "    tm.MOMOPTION,\n" +
            "    tm.CORRECTANSWER,\n" +
            "    tm.ANALYSIS,\n" +
            "    sm.bcChooseAnswer\n" +
            "from DGMOMPTDGMOMGLSYMSTJLMXB sm\n" +
            "         left join DGMOMPTDGMOMGLSYMSTJLB st on sm.PARENTID = st.ID\n" +
            "         left join DGMOMPTDGMOMGLSYMTKB tk on tk.ID = sm.TKMAINID\n" +
            "         left join DGMOMPTDGMOMGLSYMTKMXB tm on tm.PARENTID = tk.ID\n" +
            "where st.ID = '%s'";
    public static final List<String> STJLMX_CODES;

    static {
        List<String> nodeCodes = new ArrayList<>();
        nodeCodes.add(STJLMX_CODES_STR);
        STJLMX_CODES = Collections.unmodifiableList(nodeCodes);
    }

    @Override
    public Result<?> start(Map<String, Integer> typeCountMap) {
        return SessionUtils.executeMethodWithSW(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String userId = CAFContext.current.getCurrentSession().getUserId();
            String userName = CAFContext.current.getCurrentSession().getUserName();
            IStandardLcp stLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.STJLMETAID.getMetaId());
            // 设置默认题型数
            Map<String, Integer> actualMap = new HashMap<>();
            actualMap.put("0", 1);
            actualMap.put("1", 1);
            actualMap.put("2", 1);
            actualMap.put("3", 1);
            actualMap.put("4", 1);
            if (typeCountMap != null && !typeCountMap.isEmpty()) {
                actualMap.putAll(typeCountMap);
            }
            // 3. 收集所有题目
            List<QuestionBankDto> allQuestions = new ArrayList<>();
            for (Map.Entry<String, Integer> entry : actualMap.entrySet()) {
                String type = entry.getKey();
                Integer count = entry.getValue();
                List<QuestionBankDto> list = getBqlExecuter().executeSelectStatement(String.format(TK_ALL_SQL, userName, type, count), new BaseConvertToList<QuestionBankDto>() {
                });
                if (CollectionUtils.isEmpty(list) || count > list.size()) {
                    String key;
                    switch (type) {
                        case "0":
                            key = "单选";
                            break;
                        case "1":
                            key = "多选";
                            break;
                        case "2":
                            key = "判断";
                            break;
                        case "3":
                            key = "计算题";
                            break;
                        case "4":
                            key = "解答题";
                            break;
                        default:
                            key = "未知题型";
                            break;
                    }
                    throw new Exception(String.format("[%s]类型题目数量不够，请维护题库", key));
                }
                allQuestions.addAll(list);
            }
            List<String> ids = allQuestions.stream()
                    .map(QuestionBankDto::getId)
                    .collect(Collectors.toList());
            List<QuestionBankMXDto> list = getBqlExecuter().executeSelectStatement(String.format(TK_MX_SQL, StringConvertUtil.listConvertInString(ids)), new BaseConvertToList<QuestionBankMXDto>() {
            });
            Map<String, List<QuestionBankMXDto>> groupedMap = list.stream()
                    .collect(Collectors.groupingBy(QuestionBankMXDto::getPARENTID));
            //保存数据到刷题记录主子表
            IEntityData mainData = stLcp.retrieveDefault();
            ModifyChangeDetail detail = new ModifyChangeDetail(mainData.getID());
            detail.getPropertyChanges().put("taskStatus", "0");
            detail.getPropertyChanges().put("userId", userId);
            detail.getPropertyChanges().put("stUser", userName);
            detail.getPropertyChanges().put("startTime", new Date());
            for (QuestionBankDto allQuestion : allQuestions) {
                IEntityData childData = stLcp.retrieveDefaultChild(STJLMX_CODES, Collections.singletonList(mainData.getID()));
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                AssociationInfo tkAss = new AssociationInfo();
                tkAss.setValue("tkMainId", allQuestion.getId());
                childChange.getPropertyChanges().put("tkMainId", tkAss);
                detail.addChildChangeSet(STJLMX_CODES_STR, childChange);
                stLcp.modify(detail);
                allQuestion.setChildList(groupedMap.get(allQuestion.getId()));
                allQuestion.setStJLMxId(childData.getID());
                allQuestion.setStJLId(mainData.getID());
            }
            stLcp.save();
            return Result.OK(allQuestions, "保存成功");
        });
    }

    @Override
    public Result<?> getChildListByMainId(String mainId) {
        return SessionUtils.executeMethod(() -> {
            List<QuestionBankDto> list = getBqlExecuter().executeSelectStatement(String.format(TK_MAIN_SQL, mainId), new BaseConvertToList<QuestionBankDto>() {
            });
            return Result.OK(list, "查询成功");
        });
    }

    @Override
    public Result<?> getTKMXByTkId(String tkId) {
        return SessionUtils.executeMethod(() -> {
            List<QuestionBankMXDto> list = getBqlExecuter().executeSelectStatement(String.format(TK_MX_SQL, "'" + tkId + "'"), new BaseConvertToList<QuestionBankMXDto>() {
            });
            return Result.OK(list, "查询成功");
        });
    }

    @Override
    public Result<?> complete(STRecordMainDto data) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp stLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.STJLMETAID.getMetaId());
            ModifyChangeDetail detail = new ModifyChangeDetail(data.getId());
            detail.getPropertyChanges().put("taskStatus", data.getTaskStatus());
            detail.getPropertyChanges().put("endTime", new Date());
            List<STRecordMXDto> childList = data.getChildList();
            childList.forEach(child -> {
                ModifyChangeDetail childChange = new ModifyChangeDetail(child.getId());
                AssociationInfo tkAss = new AssociationInfo();
                tkAss.setValue("tkChildId", child.getTkChildId());
                childChange.getPropertyChanges().put("tkChildId", tkAss);
                childChange.getPropertyChanges().put("bcChooseAnswer", child.getBcChooseAnswer());
                childChange.getPropertyChanges().put("isCorrect", child.getIsCorrect());
                detail.addChildChangeSet(STJLMX_CODES_STR, childChange);
                stLcp.modify(detail);
            });
            stLcp.save();
            return Result.OK("保存成功");
        });
    }

    @Override
    public Result<?> encapsulationData(String mainId) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<QuestionBankVo> list = getBqlExecuter().executeSelectStatement(String.format(TK_TKMX_ALL_SQL, mainId), new BaseConvertToList<QuestionBankVo>() {
            });
            if (CollectionUtils.isEmpty(list)) {
                throw new RuntimeException("未查询到刷题记录明细数据，请检查参数id是否正确！");
            }
            Map<String, List<QuestionBankVo>> collect = list.stream().collect(Collectors.groupingBy(
                    dto -> dto.getID()
            ));
            List<QuestionBankDto> allQuestions = new ArrayList<>();
            for (String key : collect.keySet()) {
                QuestionBankDto bankVo = new QuestionBankDto();
                List<QuestionBankVo> questionBankVos = collect.get(key);
                QuestionBankVo vo = questionBankVos.get(0);
                bankVo.setId(vo.getID());
                bankVo.setGrade(vo.getGrade());
                bankVo.setTopic(vo.getTopic());
                bankVo.setStJLMxId(vo.getStJLMxId());
                bankVo.setStJLId(vo.getStJLId());
                bankVo.setKnowledgePoints(vo.getKnowledgePoint());
                bankVo.setTopicType(vo.getTopicType());
                bankVo.setBcChooseAnswer(vo.getBcChooseAnswer());
                List<QuestionBankMXDto> childList = new ArrayList<>();
                questionBankVos.stream().forEach(dto -> {
                    QuestionBankMXDto bankMXDto = new QuestionBankMXDto();
                    bankMXDto.setId(dto.getTkmxId());
                    bankMXDto.setAnalysis(dto.getANALYSIS());
                    bankMXDto.setCorrectAnswer(dto.getCORRECTANSWER());
                    bankMXDto.setMomOption(dto.getMOMOPTION());
                    childList.add(bankMXDto);
                });
                bankVo.setChildList(childList);
                allQuestions.add(bankVo);
            }
            return Result.OK(allQuestions, "查询成功");
        });
    }
}
