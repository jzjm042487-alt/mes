package com.yuejun.springboot.fgmjk.AssemblyPlan;


import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/4/18$
 * @see
 */

public class ExtensionForm {

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 部件图号
     */
    private String MOMPARTSDRAWINGNUMBER;

    /**
     * 零件图号
     */
    private String MOMCOMPONENTDRAWINGNO;

    /**
     * 长度
     */
    private BigDecimal MOMLENGTH;
    /**
     * 接长形式
     */
    private String FORM;

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getFORM() {
        return FORM;
    }

    public void setFORM(String FORM) {
        this.FORM = FORM;
    }
}
