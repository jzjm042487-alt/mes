package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan;


import java.util.List;

/**
 * 保存106排料结果请求对象（父子孙三层结构）
 * 父：排料记录表(PLB)
 * 子：排料记录主表列表(ZB)
 * 孙：排料记录明细表列表(MXB)
 */
public class SavePlJlRequest {

    /**
     * 排料记录表信息（父）
     */
    private PlJlbInfo PLJLBINFO;

    /**
     * 排料记录主表列表（子）
     */
    private List<PlJlzbInfo> PLJLZBLIST;

    public PlJlbInfo getPLJLBINFO() {
        return PLJLBINFO;
    }

    public void setPLJLBINFO(PlJlbInfo PLJLBINFO) {
        this.PLJLBINFO = PLJLBINFO;
    }

    public List<PlJlzbInfo> getPLJLZBLIST() {
        return PLJLZBLIST;
    }

    public void setPLJLZBLIST(List<PlJlzbInfo> PLJLZBLIST) {
        this.PLJLZBLIST = PLJLZBLIST;
    }

    /**
     * 排料记录表信息（父表）
     */
    public static class PlJlbInfo {
        /**
         * 材质
         */
        private String MOMMATERIAL;

        /**
         * 规格
         */
        private String MOMSPECIFICATION;

        /**
         * 文件名称1
         */
        private String WJMC1;

        /**
         * 文件ID1
         */
        private String WJID1;

        /**
         * 文件名称2
         */
        private String WJMC2;

        /**
         * 文件ID2
         */
        private String WJID2;

        /**
         * 原材料信息（长宽高）
         */
        private String YCLXX;

        /**
         * 原材料编号
         */
        private String YCLBH;

        /**
         * 原材料数量
         */
        private String YCLSL;

        public String getMOMMATERIAL() {
            return MOMMATERIAL;
        }

        public void setMOMMATERIAL(String MOMMATERIAL) {
            this.MOMMATERIAL = MOMMATERIAL;
        }

        public String getMOMSPECIFICATION() {
            return MOMSPECIFICATION;
        }

        public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
            this.MOMSPECIFICATION = MOMSPECIFICATION;
        }

        public String getWJMC1() {
            return WJMC1;
        }

        public void setWJMC1(String WJMC1) {
            this.WJMC1 = WJMC1;
        }

        public String getWJID1() {
            return WJID1;
        }

        public void setWJID1(String WJID1) {
            this.WJID1 = WJID1;
        }

        public String getWJMC2() {
            return WJMC2;
        }

        public void setWJMC2(String WJMC2) {
            this.WJMC2 = WJMC2;
        }

        public String getWJID2() {
            return WJID2;
        }

        public void setWJID2(String WJID2) {
            this.WJID2 = WJID2;
        }

        public String getYCLXX() {
            return YCLXX;
        }

        public void setYCLXX(String YCLXX) {
            this.YCLXX = YCLXX;
        }

        public String getYCLBH() {
            return YCLBH;
        }

        public void setYCLBH(String YCLBH) {
            this.YCLBH = YCLBH;
        }

        public String getYCLSL() {
            return YCLSL;
        }

        public void setYCLSL(String YCLSL) {
            this.YCLSL = YCLSL;
        }
    }

    /**
     * 排料记录主表信息（子表）
     */
    public static class PlJlzbInfo {
        /**
         * 备料计划ID
         */
        private String BLJHID;

        /**
         * 工号
         */
        private String MOMJOBNUMBER;

        /**
         * 项目名称
         */
        private String MOMPROJECTNAME;

        /**
         * 零件名称
         */
        private String MOMCOMPDRAWNAME;

        /**
         * 零件图号
         */
        private String MOMCOMPDRAWNO;

        /**
         * 材质
         */
        private String MOMMATERIAL;

        /**
         * 规格
         */
        private String MOMSPECIFICATION;

        /**
         * 单重
         */
        private String MOMWEIGHT;

        /**
         * 备料计划总数量
         */
        private String MOMBLQTY;

        /**
         * 本次排料计划数量
         */
        private String MOMPLQTY;

        /**
         * 排料方式：0-整体，1-分体
         */
        private String PLFS;

        /**
         * 排料比例
         */
        private String PLBL;

        /**
         * 排料记录明细列表（孙表）
         */
        private List<PlJlmxbInfo> PLJLMXBLIST;

        public String getBLJHID() {
            return BLJHID;
        }

        public void setBLJHID(String BLJHID) {
            this.BLJHID = BLJHID;
        }

        public String getMOMJOBNUMBER() {
            return MOMJOBNUMBER;
        }

        public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
            this.MOMJOBNUMBER = MOMJOBNUMBER;
        }

        public String getMOMPROJECTNAME() {
            return MOMPROJECTNAME;
        }

        public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
            this.MOMPROJECTNAME = MOMPROJECTNAME;
        }

        public String getMOMCOMPDRAWNAME() {
            return MOMCOMPDRAWNAME;
        }

        public void setMOMCOMPDRAWNAME(String MOMCOMPDRAWNAME) {
            this.MOMCOMPDRAWNAME = MOMCOMPDRAWNAME;
        }

        public String getMOMCOMPDRAWNO() {
            return MOMCOMPDRAWNO;
        }

        public void setMOMCOMPDRAWNO(String MOMCOMPDRAWNO) {
            this.MOMCOMPDRAWNO = MOMCOMPDRAWNO;
        }

        public String getMOMMATERIAL() {
            return MOMMATERIAL;
        }

        public void setMOMMATERIAL(String MOMMATERIAL) {
            this.MOMMATERIAL = MOMMATERIAL;
        }

        public String getMOMSPECIFICATION() {
            return MOMSPECIFICATION;
        }

        public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
            this.MOMSPECIFICATION = MOMSPECIFICATION;
        }

        public String getMOMWEIGHT() {
            return MOMWEIGHT;
        }

        public void setMOMWEIGHT(String MOMWEIGHT) {
            this.MOMWEIGHT = MOMWEIGHT;
        }

        public String getMOMBLQTY() {
            return MOMBLQTY;
        }

        public void setMOMBLQTY(String MOMBLQTY) {
            this.MOMBLQTY = MOMBLQTY;
        }

        public String getMOMPLQTY() {
            return MOMPLQTY;
        }

        public void setMOMPLQTY(String MOMPLQTY) {
            this.MOMPLQTY = MOMPLQTY;
        }

        public String getPLFS() {
            return PLFS;
        }

        public void setPLFS(String PLFS) {
            this.PLFS = PLFS;
        }

        public String getPLBL() {
            return PLBL;
        }

        public void setPLBL(String PLBL) {
            this.PLBL = PLBL;
        }

        public List<PlJlmxbInfo> getPLJLMXBLIST() {
            return PLJLMXBLIST;
        }

        public void setPLJLMXBLIST(List<PlJlmxbInfo> PLJLMXBLIST) {
            this.PLJLMXBLIST = PLJLMXBLIST;
        }
    }

    /**
     * 排料记录明细表信息（孙表）
     */
    public static class PlJlmxbInfo {


        /**
         * 排料序号
         */
        private String PLXH;

        /**
         * 本次实际排料数量
         */
        private String BCSJPLQTY;

        /**
         * 工号
         */
        private String MOMJOBNUMBER;

        /**
         * 项目名称
         */
        private String MOMPROJECTNAME;

        /**
         * 零件名称
         */
        private String MOMCOMPDRAWNAME;

        /**
         * 零件图号
         */
        private String MOMCOMPDRAWNO;

        /**
         * 材质
         */
        private String MOMMATERIAL;

        /**
         * 规格
         */
        private String MOMSPECIFICATION;

        /**
         * 单重
         */
        private String MOMWEIGHT;

        /**
         * 备料计划总数量
         */
        private String MOMBLQTY;

        /**
         * 本次排料计划数量
         */
        private String MOMPLQTY;

        /**
         * 排料方式：0-整体，1-分体
         */
        private String PLFS;

        /**
         * 排料比例
         */
        private String PLBL;

        /**
         * 分拼号
         */
        private String MOMBY5;





        public String getPLXH() {
            return PLXH;
        }

        public void setPLXH(String PLXH) {
            this.PLXH = PLXH;
        }

        public String getBCSJPLQTY() {
            return BCSJPLQTY;
        }

        public void setBCSJPLQTY(String BCSJPLQTY) {
            this.BCSJPLQTY = BCSJPLQTY;
        }

        public String getMOMJOBNUMBER() {
            return MOMJOBNUMBER;
        }

        public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
            this.MOMJOBNUMBER = MOMJOBNUMBER;
        }

        public String getMOMPROJECTNAME() {
            return MOMPROJECTNAME;
        }

        public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
            this.MOMPROJECTNAME = MOMPROJECTNAME;
        }

        public String getMOMCOMPDRAWNAME() {
            return MOMCOMPDRAWNAME;
        }

        public void setMOMCOMPDRAWNAME(String MOMCOMPDRAWNAME) {
            this.MOMCOMPDRAWNAME = MOMCOMPDRAWNAME;
        }

        public String getMOMCOMPDRAWNO() {
            return MOMCOMPDRAWNO;
        }

        public void setMOMCOMPDRAWNO(String MOMCOMPDRAWNO) {
            this.MOMCOMPDRAWNO = MOMCOMPDRAWNO;
        }

        public String getMOMMATERIAL() {
            return MOMMATERIAL;
        }

        public void setMOMMATERIAL(String MOMMATERIAL) {
            this.MOMMATERIAL = MOMMATERIAL;
        }

        public String getMOMSPECIFICATION() {
            return MOMSPECIFICATION;
        }

        public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
            this.MOMSPECIFICATION = MOMSPECIFICATION;
        }

        public String getMOMWEIGHT() {
            return MOMWEIGHT;
        }

        public void setMOMWEIGHT(String MOMWEIGHT) {
            this.MOMWEIGHT = MOMWEIGHT;
        }

        public String getMOMBLQTY() {
            return MOMBLQTY;
        }

        public void setMOMBLQTY(String MOMBLQTY) {
            this.MOMBLQTY = MOMBLQTY;
        }

        public String getMOMPLQTY() {
            return MOMPLQTY;
        }

        public void setMOMPLQTY(String MOMPLQTY) {
            this.MOMPLQTY = MOMPLQTY;
        }

        public String getPLFS() {
            return PLFS;
        }

        public void setPLFS(String PLFS) {
            this.PLFS = PLFS;
        }

        public String getPLBL() {
            return PLBL;
        }

        public void setPLBL(String PLBL) {
            this.PLBL = PLBL;
        }

        public String getMOMBY5() {
            return MOMBY5;
        }

        public void setMOMBY5(String MOMBY5) {
            this.MOMBY5 = MOMBY5;
        }
    }
}
