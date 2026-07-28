package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo;




import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.ExtensionData;

import java.util.List;

/**
 * @author LJ
 * @date 2023/10/5$
 * @see
 */
public class SaveVo {
    private List<ExtensionData> extensionDatas;
    private String inventoryVerification;
    private String isUsed;
    private String momIsPKSL;

    public String getMomIsPKSL() {
        return momIsPKSL;
    }

    public void setMomIsPKSL(String momIsPKSL) {
        this.momIsPKSL = momIsPKSL;
    }

    public String getIsUsed() {
        return isUsed;
    }

    public void setIsUsed(String isUsed) {
        this.isUsed = isUsed;
    }

    public String getInventoryVerification() {
        return inventoryVerification;
    }

    public void setInventoryVerification(String inventoryVerification) {
        this.inventoryVerification = inventoryVerification;
    }
    public List<ExtensionData> getExtensionDatas() {
        return extensionDatas;
    }

    public void setExtensionDatas(List<ExtensionData> extensionDatas) {
        this.extensionDatas = extensionDatas;
    }


}
