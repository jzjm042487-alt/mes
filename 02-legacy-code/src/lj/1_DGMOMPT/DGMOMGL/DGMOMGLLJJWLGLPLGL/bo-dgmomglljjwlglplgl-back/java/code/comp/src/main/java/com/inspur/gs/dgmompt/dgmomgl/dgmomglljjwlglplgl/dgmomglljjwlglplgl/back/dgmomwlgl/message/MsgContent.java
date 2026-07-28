package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.message;

import io.iec.edp.caf.message.api.msgcontent.MessageContent;
import lombok.Data;

@Data
public class MsgContent extends MessageContent {
    /**模板编号*/
    private String templateCode;
    /**板中的变量替换JSON串*/
    private String templateParam;
}
