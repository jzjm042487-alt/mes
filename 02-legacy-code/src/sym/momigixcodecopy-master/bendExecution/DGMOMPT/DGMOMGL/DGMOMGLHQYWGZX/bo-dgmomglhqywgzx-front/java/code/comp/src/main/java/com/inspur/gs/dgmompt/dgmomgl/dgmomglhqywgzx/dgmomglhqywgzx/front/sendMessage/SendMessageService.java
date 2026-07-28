package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.sendMessage;

import com.inspur.edp.wf.runtime.api.RuntimeExecutionService;
import com.inspur.edp.wf.runtime.entity.CommentImpl;
import com.inspur.edp.wf.runtime.entity.WorkItemLog;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.HashMap;
import java.util.List;

/**
 * @Author sym
 * @name SendMessageService
 * @title null.java
 * @Date 2025:04:02 11:15:47
 **/
public class SendMessageService implements ISendMessageService{
    @Override
    public void sendMessage(String dataId, String procInstId,String beId) {
        SendMessageCommonMethods commonMethods = new SendMessageCommonMethods();
        List<String> phones = commonMethods.getCurrentActivityInfoPhones(procInstId);
        commonMethods.sendMessageToZYDFByPhones(phones,null,null);
    }

    /**
     * 开始启动后根据上下文触发发送消息
     * @param wfContext
     */
    @Override
    public void getProcessContext(HashMap<String, Object> wfContext) {
//        WorkflowContext workflowContext = ContextUtil.getWorkflowContext();
        String dataId =  (String) wfContext.get("dataId");
        String procInstId = (String) wfContext.get("procInstId");
        String currentActivityName = (String) wfContext.get("currentActivityName");
        String currentParticipantId = (String) wfContext.get("currentParticipantId");
        String currentParticipantName = (String) wfContext.get("currentParticipantName");
    }

    @Override
    public void getSPProcessContext(HashMap<String, Object> wfContext) {
        String dataId =  (String) wfContext.get("dataId");
        String procInstId = (String) wfContext.get("procInstId");
        String activityDefinitionId = (String) wfContext.get("activityDefinitionId");
        String currentActivityName = (String) wfContext.get("currentActivityName");
        String currentParticipantId = (String) wfContext.get("currentParticipantId");
        String currentParticipantName = (String) wfContext.get("currentParticipantName");
        RuntimeExecutionService service = SpringBeanUtils.getBean(RuntimeExecutionService.class);
        List<CommentImpl> commentsByProcInstId = service.getCommentsByProcInstId(procInstId);
        List<WorkItemLog> workItemLogs = service.getWorkItemLogs(procInstId, activityDefinitionId);
        SendMessageCommonMethods commonMethods = new SendMessageCommonMethods();
        List<String> phones = commonMethods.getCurrentActivityInfoPhones(procInstId);
        for (String currentActivityInfoPhone : phones) {

        }


    }
}
