package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;


public class QuerySteelAndUpDto {


    /**
     * 钢板编号(取样钢板才有数据)
     */
    private String plate_no = "";

    /**
     * 钢板长度
     */
    private String plate_length  = "0";

    /**
     * 钢板宽度
     */
    private String plate_width  = "0";

    /**
     * 钢板厚度
     */
    private String plate_thickness = "0";

    /**
     * 钢板材质
     */
    private String plate_texture = "";

    /**
     * 分配钢板张数（负数表示释放张数）
     */
    private Integer plate_Num;

    public QuerySteelAndUpDto() {
    }

    public QuerySteelAndUpDto( Integer plate_Num, String plate_no, String plate_length, String plate_width, String plate_thickness, String plate_texture) {
        this.plate_Num = plate_Num;
        this.plate_no = plate_no;
        this.plate_length = plate_length;
        this.plate_width = plate_width;
        this.plate_thickness = plate_thickness;
        this.plate_texture = plate_texture;
    }

    public Integer getPlate_Num() {
        return plate_Num;
    }

    public void setPlate_Num(Integer plate_Num) {
        this.plate_Num = plate_Num;
    }

    public String getPlate_no() {
        return plate_no;
    }

    public void setPlate_no(String plate_no) {
        if (plate_no != null){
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
        if (plate_thickness!=null && !plate_thickness.isEmpty()){
            this.plate_thickness = plate_thickness;
        }
    }

    public String getPlate_texture() {
        return plate_texture;
    }

    public void setPlate_texture(String plate_texture) {
        if (plate_texture!=null){
            this.plate_texture = plate_texture;
        }
    }
}
