package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import lombok.Data;

@Data
public class MachiningBaseDataDTO {
    //基础数据ID
    private String Id;
    //零件图号
    private String Compdrawing;
    //零件名称
    private String Compname;
    //版本
    private String Version;
    //工序编码
    private String Processcode;
    //工序名称
    private String Processname;
    //文件名
    private String Filename;
    //文件类型后缀  .pdf/.doc/.txt/.docx
    private String Filesuffixtype;
    // Base64 字符串
    private String files;
}
