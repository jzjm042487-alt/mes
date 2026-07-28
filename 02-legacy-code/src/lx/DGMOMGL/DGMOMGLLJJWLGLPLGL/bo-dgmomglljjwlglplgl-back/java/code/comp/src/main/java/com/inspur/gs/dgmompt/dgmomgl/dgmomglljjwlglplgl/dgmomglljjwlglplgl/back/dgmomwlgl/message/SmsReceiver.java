package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.message;

import com.inspur.edp.svc.message.platform.api.ICommonMessageService;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.message.api.CAFMessage;
import io.iec.edp.caf.message.api.receiver.MessageReceiver;

import java.util.ArrayList;
import java.util.List;

public class SmsReceiver extends MessageReceiver {
    SmsReceiver a = new SmsReceiver();


    public static void main(String args[]){
        ICommonMessageService commonMessageService = SpringBeanUtils.getBean(ICommonMessageService.class);
        //发送邮件、云加、GS消息等
        CAFMessage message = new CAFMessage();
        //设置发送者(参数为用户的id)
        message.setSender("ed1d057a-434b-4989-a38d-a049230a7c98");
        //设置接受者列表(参数为用户的id)
        List list = new ArrayList();
        list.add("ed1d057a-434b-4989-a38d-a049230a7c98");
        message.setReceivers(list);
        //邮箱发送时，设置抄送接收者
        //message.setCcReceivers(list);
        //邮箱发送时,设置密送接收者
        //message.setBccReceivers(list)
        //设置发送的业务消息配置编号（业务消息配置功能菜单中定义的编号XXXXXXXX）
        message.setSendType("OutSouringNoticing");
        //设置消息内容
        message.setMsgText("请尽快更改密码");
        //设置消息主题
        message.setSubject("通知：请修改权限密码！");
        //发送消息
        commonMessageService.sendMessage(message);
    }

}
