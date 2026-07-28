package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.message;

import io.iec.edp.caf.message.api.CAFMessage;
import io.iec.edp.caf.message.api.GspMessage;
import io.iec.edp.caf.message.api.IMsgContentBuilder;
import io.iec.edp.caf.message.api.msgcontent.MessageContent;
import io.iec.edp.caf.message.api.receiver.MessageReceiver;

public class MessageContentBuilder implements IMsgContentBuilder {
    @Override
    public MessageContent build(GspMessage message) {
        MsgContent msgContent=new MsgContent();
//            .....
//        //根据传入发送消息实体构造SmsMsgContent
//            .....
//            ........
        return msgContent;
    }
    @Override
    public MessageContent build(CAFMessage message) {
        MsgContent msgContent=new MsgContent();
//        CAFUserMapper a = new CAFUserMapper();
//        MessageReceiver a = MessageReceiver();
//            .....
//        //根据传入发送消息实体构造SmsMsgContent
//            .....
//            ........
        return msgContent;
    }
}
