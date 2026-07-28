package com.yuejun.dgwebservice.bean;

import lombok.Data;

import javax.xml.bind.annotation.*;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"FILE","BJGUID" })  // 子节点名称
@XmlRootElement(name = "Request")   // 当前节点名称
@Data
public class Request<T> {

    @XmlElement(name = "BJGUID")
    private String BJGUID;

    @XmlElement(name = "FILE")
    private List<FILE<T>> FILE;
}
