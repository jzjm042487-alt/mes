package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2024/9/26$
 * @see
 */
@Data
public class LldTopData {
    //工号
    private String momjobnumber;
    //部件图号
    private String mompartdrawingno;
    //部件名称
    private String mompartdrawingname;
    //零件图号
    private String momcomponentdrawingno;
    //制造标准
    private String mommanustandard;
    //导入人
    private String importer;
    //导入时间
    private String importtime;
    //弯曲半径
    private String mombendingradius;
    //材质
    private String mommaterial;
    //规格
    private String momspecification;
    //落料单id
    private String parentid;

    private String type;
    private List<LldDetailData> lldDetailData;
}
