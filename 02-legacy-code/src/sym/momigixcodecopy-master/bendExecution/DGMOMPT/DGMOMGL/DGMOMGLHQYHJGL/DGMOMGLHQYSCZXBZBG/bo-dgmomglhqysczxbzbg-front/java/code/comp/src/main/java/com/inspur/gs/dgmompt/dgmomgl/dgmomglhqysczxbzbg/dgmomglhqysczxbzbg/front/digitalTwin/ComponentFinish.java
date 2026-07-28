package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.digitalTwin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: UnitFinish
 * @projectName code
 * @Description TODO
 * @date 2023年09月30日 14:33
 *{
 * "line_id":"",
 * "yearmonth":"2023-01",
 * "plan":1000,
 * "real":800,
 * "type":"长管"
 * }
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComponentFinish {

    /**
     * ":"长管1线ID",
     */
    private String line_id;

    /**
     * ":"2023-01",
     */
    private String yearmonth;

    /**
     * ":1000,
     */
    private Integer plan;

    /**
     * ":800,
     */
    private Integer real;

    /**
     * ":14管子类型（长管接头、短管接头、大管接头）
     */
    private String type;

}
