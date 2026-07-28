package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;

import java.util.Set;

public class SpeGroupVo {

    private  Integer id;
    /**
     * 材质
     */
    private String plateTexture;
    /**
     * 厚度集合
     */
    private Set<String>  plateThickness ;

    public SpeGroupVo() {
    }

    public SpeGroupVo(Integer id, String plateTexture, Set<String> plateThickness) {
        this.id = id;
        this.plateTexture = plateTexture;
        this.plateThickness = plateThickness;
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Set<String> getPlateThickness() {
        return plateThickness;
    }

    public void setPlateThickness(Set<String> plateThickness) {
        this.plateThickness = plateThickness;
    }

    public String getPlateTexture() {
        return plateTexture;
    }

    public void setPlateTexture(String plateTexture) {
        this.plateTexture = plateTexture;
    }
}
