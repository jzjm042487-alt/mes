package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;



import java.math.BigDecimal;
import java.util.Date;

/**
 * @author LJ
 * @date 2023/7/4$
 * @see
 */
public class RollingPlan {
    private String momprojectname;
    private String momjobnumber;
    private String  layoutplandate;
    private String  layoutstatus;//排料状态
    private String mompartsdrawingnumber;
    private String productionworkshop;
    private String momfullset;
    private String mompartsdrawingname;
    private String id;
    private String pid;//排料记录表id

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    /**
     * 落料单导入（0或null：否   1：是）
     */
    private String blankingimport;
    /**
     * 原料批次
     */
    private String momrawbatch;
    /**
     * 导入状态（ 0：未导入，1：部分导入，2：已导入）
     */
    private String materialimportstatus;
    /**
     * 是否生成落料单订单(“0”：否 ，“1”：是)
     */
    private String hascreateblanking;
    /**
     * 总根数
     */
    private BigDecimal totalRootsNumber;
    /**
     * 导入根数
     */
    private BigDecimal importRootsNumber;
    /**
     * 筒身排料状态(0:筒身未排料，1:筒身部分排料，2:筒身已排料)
     */
    private String barrellayoutstatus;
    private String ssbjid;
    /**
     * 编制状态  0或null：未编制  1：编制中  2：已编制
     */
    private String compilationStatus;
    /**
     * 编制人
     */
    private String compiler;
    /**
     * 开始编制
     */
    private String startCompilationDate;
    /**
     * 结束编制
     */
    private String endCompilationDate;
    /**
     * 落料单生成订单报错信息
     */
    private String blankingErrMsg;
    /**
     * 落料单生成订单操作时间
     */
    private String momby18;
    private String momby19;
    /**
     * 当前编制版本号
     */
    private String momby6;
    /**
     * 生产版本号
     */
    private String momby16;
    /**
     * 是否有三维参数（0：否 ，1：是）
     */
    private String has3DParameters;
    /**
     * 是否解析（0：否 ，1：是）
     */
    private String hasParse;
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLayoutplandate() {
        return layoutplandate;
    }

    public void setLayoutplandate(String layoutplandate) {
        this.layoutplandate = layoutplandate;
    }

    public String getLayoutstatus() {
        return layoutstatus;
    }

    public void setLayoutstatus(String layoutstatus) {
        this.layoutstatus = layoutstatus;
    }

    public String getMomfullset() {
        return momfullset;
    }

    public void setMomfullset(String momfullset) {
        this.momfullset = momfullset;
    }


    public String getMomprojectname() {
        return momprojectname;
    }

    public void setMomprojectname(String momprojectname) {
        this.momprojectname = momprojectname;
    }

    public String getMomjobnumber() {
        return momjobnumber;
    }

    public void setMomjobnumber(String momjobnumber) {
        this.momjobnumber = momjobnumber;
    }


    public String getProductionworkshop() {
        return productionworkshop;
    }

    public void setProductionworkshop(String productionworkshop) {
        this.productionworkshop = productionworkshop;
    }

    public String getMompartsdrawingname() {
        return mompartsdrawingname;
    }

    public void setMompartsdrawingname(String mompartsdrawingname) {
        this.mompartsdrawingname = mompartsdrawingname;
    }



    public String getMompartsdrawingnumber() {
        return mompartsdrawingnumber;
    }

    public void setMompartsdrawingnumber(String mompartsdrawingnumber) {
        this.mompartsdrawingnumber = mompartsdrawingnumber;
    }

    public String getBlankingimport() {
        return blankingimport;
    }

    public void setBlankingimport(String blankingimport) {
        this.blankingimport = blankingimport;
    }

    public String getMomrawbatch() {
        return momrawbatch;
    }

    public void setMomrawbatch(String momrawbatch) {
        this.momrawbatch = momrawbatch;
    }

    public String getMaterialimportstatus() {
        return materialimportstatus;
    }

    public void setMaterialimportstatus(String materialimportstatus) {
        this.materialimportstatus = materialimportstatus;
    }

    public String getHascreateblanking() {
        return hascreateblanking;
    }

    public void setHascreateblanking(String hascreateblanking) {
        this.hascreateblanking = hascreateblanking;
    }

    public BigDecimal getTotalRootsNumber() {
        return totalRootsNumber;
    }

    public void setTotalRootsNumber(BigDecimal totalRootsNumber) {
        this.totalRootsNumber = totalRootsNumber;
    }

    public BigDecimal getImportRootsNumber() {
        return importRootsNumber;
    }

    public void setImportRootsNumber(BigDecimal importRootsNumber) {
        this.importRootsNumber = importRootsNumber;
    }

    public String getBarrellayoutstatus() {
        return barrellayoutstatus;
    }

    public void setBarrellayoutstatus(String barrellayoutstatus) {
        this.barrellayoutstatus = barrellayoutstatus;
    }

    public String getSsbjid() {
        return ssbjid;
    }

    public void setSsbjid(String ssbjid) {
        this.ssbjid = ssbjid;
    }

    public String getCompilationStatus() {
        return compilationStatus;
    }

    public void setCompilationStatus(String compilationStatus) {
        this.compilationStatus = compilationStatus;
    }

    public String getStartCompilationDate() {
        return startCompilationDate;
    }

    public void setStartCompilationDate(String startCompilationDate) {
        this.startCompilationDate = startCompilationDate;
    }

    public String getCompiler() {
        return compiler;
    }

    public void setCompiler(String compiler) {
        this.compiler = compiler;
    }

    public String getEndCompilationDate() {
        return endCompilationDate;
    }

    public void setEndCompilationDate(String endCompilationDate) {
        this.endCompilationDate = endCompilationDate;
    }

    public String getBlankingErrMsg() {
        return blankingErrMsg;
    }

    public void setBlankingErrMsg(String blankingErrMsg) {
        this.blankingErrMsg = blankingErrMsg;
    }

    public String getMomby18() {
        return momby18;
    }

    public void setMomby18(String momby18) {
        this.momby18 = momby18;
    }

    public String getMomby19() {
        return momby19;
    }

    public void setMomby19(String momby19) {
        this.momby19 = momby19;
    }

    public String getMomby6() {
        return momby6;
    }

    public void setMomby6(String momby6) {
        this.momby6 = momby6;
    }

    public String getMomby16() {
        return momby16;
    }

    public void setMomby16(String momby16) {
        this.momby16 = momby16;
    }

    public String getHas3DParameters() {
        return has3DParameters;
    }

    public void setHas3DParameters(String has3DParameters) {
        this.has3DParameters = has3DParameters;
    }

    public String getHasParse() {
        return hasParse;
    }

    public void setHasParse(String hasParse) {
        this.hasParse = hasParse;
    }
}
