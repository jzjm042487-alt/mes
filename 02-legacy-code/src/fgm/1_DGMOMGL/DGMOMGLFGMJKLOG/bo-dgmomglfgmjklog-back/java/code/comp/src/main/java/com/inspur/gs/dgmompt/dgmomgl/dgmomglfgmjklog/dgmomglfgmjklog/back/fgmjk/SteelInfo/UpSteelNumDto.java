package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;


public class UpSteelNumDto {

    /**
     * 自定义id，用于识别唯一钢板
     */
    private Integer zdyID;

    /**
     * 单号
     */
    private String task_no = "";

    /**
     * 钢板编号(取样钢板才有数据)
     */
    private String plate_no = "";

    /**
     * 钢板长度
     */
    private String plate_length;

    /**
     * 钢板宽度
     */
    private String plate_width;

    /**
     * 钢板厚度
     */
    private String plate_thickness;

    /**
     * 分配钢板张数（负数表示释放张数）
     */
    private Integer plate_Num;

    /**
     * 钢板材质
     */
    private String plate_texture;

    /**
     * 取样口1离钢板南边的距离
     */
    private String sampling_gap1 ="0";

    /**
     * 取样口1检测长度(南北向)
     */
    private String sampling_length1 = "0";

    /**
     * 取样口1检测宽度(深度)
     */
    private String sampling_width1 = "0";

    /**
     * 取样口1位置（0=无取样，1=东，2=西）
     */
    private String sampling_position1 = "0";

    /**
     * 取样口2离钢板南边的距离
     */
    private String sampling_gap2 = "0";

    /**
     * 取样口2检测长度(南北向)
     */
    private String sampling_length2 = "0";

    /**
     * 取样口2检测宽度(深度)
     */
    private String sampling_width2 = "0";

    /**
     * 取样口2位置（0=无取样，1=东，2=西）
     */
    private String sampling_position2 = "0";

    /**
     * CAD文件
     */
    private String file_cad = "";


    public Integer getZdyID() {
        return zdyID;
    }

    public void setZdyID(Integer zdyID) {
        this.zdyID = zdyID;
    }

    public String getTask_no() {
        return task_no;
    }

    public void setTask_no(String task_no) {
        if(task_no != null){
            this.task_no = task_no;
        }
    }

    public String getPlate_no() {
        return plate_no;
    }

    public void setPlate_no(String plate_no) {
        if(plate_no != null){
            this.plate_no = plate_no;
        }
    }

    public String getPlate_length() {
        return plate_length;
    }

    public void setPlate_length(String plate_length) {
        if(plate_length!=null){
            this.plate_length = plate_length;
        }
    }

    public String getPlate_width() {
        return plate_width;
    }

    public void setPlate_width(String plate_width) {
        if(plate_width!=null){
            this.plate_width = plate_width;
        }
    }

    public String getPlate_thickness() {
        return plate_thickness;
    }

    public void setPlate_thickness(String plate_thickness) {
        if(plate_thickness!=null){
            this.plate_thickness = plate_thickness;
        }
    }

    public Integer getPlate_Num() {
        return plate_Num;
    }

    public void setPlate_Num(Integer plate_Num) {
        if(plate_Num != null){
            this.plate_Num = plate_Num;
        }
    }

    public String getPlate_texture() {
        return plate_texture;
    }

    public void setPlate_texture(String plate_texture) {
        if(plate_texture!=null){
            this.plate_texture = plate_texture;
        }
    }

    public String getSampling_gap1() {
        return sampling_gap1;
    }

    public void setSampling_gap1(String sampling_gap1) {
        if(sampling_gap1 != null){
            this.sampling_gap1 = sampling_gap1;
        }
    }

    public String getSampling_length1() {
        return sampling_length1;
    }

    public void setSampling_length1(String sampling_length1) {
        if(sampling_length1 != null){
            this.sampling_length1 = sampling_length1;
        }
    }

    public String getSampling_width1() {
        return sampling_width1;
    }

    public void setSampling_width1(String sampling_width1) {
        if(sampling_width1 != null){
            this.sampling_width1 = sampling_width1;
        }
    }

    public String getSampling_position1() {
        return sampling_position1;
    }

    public void setSampling_position1(String sampling_position1) {
        if(sampling_position1 != null){
            this.sampling_position1 = sampling_position1;
        }
    }

    public String getSampling_gap2() {
        return sampling_gap2;
    }

    public void setSampling_gap2(String sampling_gap2) {
        if(sampling_gap2 != null){
            this.sampling_gap2 = sampling_gap2;
        }
    }

    public String getSampling_length2() {
        return sampling_length2;
    }

    public void setSampling_length2(String sampling_length2) {
        if(sampling_length2 != null){
            this.sampling_length2 = sampling_length2;
        }
    }

    public String getSampling_width2() {
        return sampling_width2;
    }

    public void setSampling_width2(String sampling_width2) {
        if(sampling_width2 != null){
            this.sampling_width2 = sampling_width2;
        }
    }

    public String getSampling_position2() {
        return sampling_position2;
    }

    public void setSampling_position2(String sampling_position2) {
        if(sampling_position2 != null){
            this.sampling_position2 = sampling_position2;
        }
    }

    public String getFile_cad() {
        return file_cad;
    }

    public void setFile_cad(String file_cad) {
        if(file_cad != null){
            this.file_cad = file_cad;
        }

    }

    public UpSteelNumDto() {
    }

    public UpSteelNumDto(String task_no, String plate_no, String plate_length, String plate_width, String plate_thickness, Integer plate_Num, String plate_texture, String sampling_gap1, String sampling_length1, String sampling_width1, String sampling_position1, String sampling_gap2, String sampling_length2, String sampling_width2, String sampling_position2, String file_cad) {
        this.task_no = task_no;
        this.plate_no = plate_no;
        this.plate_length = plate_length;
        this.plate_width = plate_width;
        this.plate_thickness = plate_thickness;
        this.plate_Num = plate_Num;
        this.plate_texture = plate_texture;
        this.sampling_gap1 = sampling_gap1;
        this.sampling_length1 = sampling_length1;
        this.sampling_width1 = sampling_width1;
        this.sampling_position1 = sampling_position1;
        this.sampling_gap2 = sampling_gap2;
        this.sampling_length2 = sampling_length2;
        this.sampling_width2 = sampling_width2;
        this.sampling_position2 = sampling_position2;
        this.file_cad = file_cad;
    }
}
