package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.vo;

/**
 * @author LJ
 * @date 2024/3/20$
 * @see
 */
public class AutomaticWeldSpellingVo {
    private String ID;//部件订单id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String SPECIFICATIONS;//规格材质
    private String STATUS;//状态
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String momYear;//年
    private String momMonth;//月

    public String getMomMonth() {
        return momMonth;
    }

    public void setMomMonth(String momMonth) {
        this.momMonth = momMonth;
    }

    public String getMomYear() {
        return momYear;
    }

    public void setMomYear(String momYear) {
        this.momYear = momYear;
    }
    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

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

    public String getSPECIFICATIONS() {
        return SPECIFICATIONS;
    }

    public void setSPECIFICATIONS(String SPECIFICATIONS) {
        this.SPECIFICATIONS = SPECIFICATIONS;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }
}
