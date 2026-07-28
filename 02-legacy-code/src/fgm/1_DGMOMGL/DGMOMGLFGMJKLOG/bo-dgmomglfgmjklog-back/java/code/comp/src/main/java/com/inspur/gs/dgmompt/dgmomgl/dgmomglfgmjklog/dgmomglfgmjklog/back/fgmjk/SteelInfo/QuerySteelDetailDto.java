package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;


public class QuerySteelDetailDto {

    /**
     * 钢板id(自定义)
     */
    private Integer id;
    /**
     * 钢板可以占用数量
     */
    private Integer useNumber;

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
     * 钢板材质
     */
    private String plate_texture;

    public QuerySteelDetailDto() {
    }

    public QuerySteelDetailDto(Integer id, Integer useNumber, String plate_no, String plate_length, String plate_width, String plate_thickness, String plate_texture) {
        this.id = id;
        this.useNumber = useNumber;
        this.plate_no = plate_no;
        this.plate_length = plate_length;
        this.plate_width = plate_width;
        this.plate_thickness = plate_thickness;
        this.plate_texture = plate_texture;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUseNumber() {
        return useNumber;
    }

    public void setUseNumber(Integer useNumber) {
        this.useNumber = useNumber;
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
        this.plate_length = plate_length;
    }

    public String getPlate_width() {
        return plate_width;
    }

    public void setPlate_width(String plate_width) {
        this.plate_width = plate_width;
    }

    public String getPlate_thickness() {
        return plate_thickness;
    }

    public void setPlate_thickness(String plate_thickness) {
        this.plate_thickness = plate_thickness;
    }

    public String getPlate_texture() {
        return plate_texture;
    }

    public void setPlate_texture(String plate_texture) {
        this.plate_texture = plate_texture;
    }
}
