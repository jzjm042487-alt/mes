package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import lombok.Data;

/**
 * @author guozy
 * @title: Component
 * @projectName code
 * @Description
 * @date 2023年09月05日 20:37
 */
@Data
public class Component {
    String sourceId;
    //零件清单ID
    String componentDrawingName;
    String componentDrawingNumber;

    public Component() {
    }

    public Component(String sourceId,String componentDrawingNumber, String componentDrawingName) {
        this.sourceId = sourceId;
        this.componentDrawingNumber = componentDrawingNumber;
        this.componentDrawingName = componentDrawingName;
    }
}
