package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.layout;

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
    String componentDrawingName;

    public Component() {
    }

    public Component(String sourceId, String componentDrawingName) {
        this.sourceId = sourceId;
        this.componentDrawingName = componentDrawingName;
    }
}
