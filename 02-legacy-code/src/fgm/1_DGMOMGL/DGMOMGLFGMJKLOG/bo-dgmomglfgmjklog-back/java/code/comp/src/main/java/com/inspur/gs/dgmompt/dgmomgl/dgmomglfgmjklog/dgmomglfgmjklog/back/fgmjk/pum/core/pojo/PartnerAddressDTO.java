package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;
import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author: luodonglong
 * @date: 2021/11/24 21:25
 * @description: 往来单位地址RPC接口参数封装为类
 */
public class PartnerAddressDTO {

    /**
     *往来单位ID
     */
    @JSONField(name = "PARTNERID")
    private String partnerid;

    /**
     * ID
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 编码
     */
    @JSONField(name = "CODE")
    private String code;

    /**
     * 国家地区id
     */
    @JSONField(name = "COUNTRYORREGION")
    private String countryorregion;

    /**
     * 地址类型
     */
    @JSONField(name = "ADDRTYPE")
    private String addrtype;

    /**
     * 是否默认
     */
    @JSONField(name = "ISMAIN")
    private String ismain;

    /**
     * 详细地址
     */
    @JSONField(name = "STREETNO")
    private String streetno;

    /**
     * 联系电话
     */
    @JSONField(name = "CONTACTNUM")
    private String contactnum;

    /**
     * 备注
     */
    @JSONField(name = "REMARK")
    private String remark;

    /**
     *地址结构
     */
    @JSONField(name = "ADDRSTRUCT")
    private String ADDRSTRUCT;

    public String getADDRSTRUCT() {
        return ADDRSTRUCT;
    }

    public void setADDRSTRUCT(String ADDRSTRUCT) {
        this.ADDRSTRUCT = ADDRSTRUCT;
    }

    @Override
    public String toString() {
        return "PartnerAddressDTO{" +
                "partnerid='" + partnerid + '\'' +
                ", id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", countryorregion='" + countryorregion + '\'' +
                ", addrtype='" + addrtype + '\'' +
                ", ismain='" + ismain + '\'' +
                ", streetno='" + streetno + '\'' +
                ", contactnum='" + contactnum + '\'' +
                ", countryorregion='" + countryorregion + '\'' +
                ", remark='" + remark + '\'' +
                '}';
    }

    public String getPartnerid() {
        return partnerid;
    }

    public void setPartnerid(String partnerid) {
        this.partnerid = partnerid;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCountryorregion() {
        return countryorregion;
    }

    public void setCountryorregion(String countryorregion) {
        this.countryorregion = countryorregion;
    }

    public String getAddrtype() {
        return addrtype;
    }

    public void setAddrtype(String addrtype) {
        this.addrtype = addrtype;
    }

    public String getIsmain() {
        return ismain;
    }

    public void setIsmain(String ismain) {
        this.ismain = ismain;
    }

    public String getStreetno() {
        return streetno;
    }

    public void setStreetno(String streetno) {
        this.streetno = streetno;
    }

    public String getContactnum() {
        return contactnum;
    }

    public void setContactnum(String contactnum) {
        this.contactnum = contactnum;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
