package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import java.util.HashMap;
import java.util.Map;

/**
 * @author guozy
 * @date 2023年10月10日 17:35
 */
public enum Wg {
    LEFT_POLISH("leftPolish", "左磨光","momleftpolish"),
    LEFT_CHAMFER("leftChamfer", "左倒角","momleftchamfer"),
    LEFT_INSIDE_BORING("leftInsideBoring", "左内镗","momleftinsideboring"),
    LEFT_WELD("leftWeld", "左焊口","momleftweld"),
    LEFT_NECKING("leftNecking", "左缩口","momleftnecking"),
    RIGHT_POLISH("rightPolish", "右磨光","momrightpolish"),
    RIGHT_CHAMFER("rightChamfer", "右倒角","momrightchamfer"),
    RIGHT_INSIDE_BORING("rightInsideBoring", "右内镗","momrightinsideboring"),
    RIGHT_WELD("rightWeld", "右焊口","momrightweld"),
    RIGHT_NECKING("rightNecking", "右缩口","momrightnecking"),
    JH("jh", "机焊","jh"),
    KZJ("kzj", "孔组件","kzj"),
    SY("sy", "手氩","sy"),
    WG("wg", "弯管","wg"),
    CPW("cpw", "成排弯","cpw"),
    ZDH("zdh", "自动焊","zdh");
    private String code;
    private String desc;
    private String otherCode;

    private static Map<String, String> desc2OtherCode = new HashMap<>();

    static {
        Wg[] values = Wg.values();
        for (Wg wg : values) {
            desc2OtherCode.put(wg.getDesc(), wg.getOtherCode());
        }
    }

    Wg(String code, String desc, String otherCode) {
        this.code = code;
        this.desc = desc;
        this.otherCode = otherCode;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public String getOtherCode() {
        return otherCode;
    }

    public static String getOtherCodeByDesc(String desc) {
        return desc2OtherCode.get(desc);
    }
}
