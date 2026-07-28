package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author guozy
 * @title: 弯管计划
 * @projectName code
 * @Description {"Bending_point":"225","Length":"141","Bending_angle":"45"},{"Bending_point":"634","Length":"189","Bending_angle":"60.1"},{"Bending_point":"1074","Length":"143","Bending_angle":"45.6"}
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowContent {
   @JSONField(name = "Bending_point")
   private String Bending_point;

   @JSONField(name = "Length")
   private String Length;

   @JSONField(name = "Bending_angle")
   private String Bending_angle;

   @JSONField(name = "Type")
   private String Type;

}
