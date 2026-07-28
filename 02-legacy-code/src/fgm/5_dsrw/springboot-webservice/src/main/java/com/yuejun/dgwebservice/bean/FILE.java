package com.yuejun.dgwebservice.bean;

import lombok.Data;

import javax.xml.bind.annotation.*;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ROW")
@XmlType(name = "FILE")
@Data
public class FILE<T> {
    @XmlAnyElement(lax = true)
    private List<T> ROW;
    @XmlElement(name = "FILEGUID")
    private String FILEGUID;
    @XmlElement(name = "FILEID")
    private String FILEID;
    @XmlElement(name = "CODE")
    private String CODE;
    @XmlElement(name = "CAPPREVISION")
    private String CAPPREVISION;
    @XmlElement(name = "SSLJGUID")
    private String SSLJGUID;
    @XmlElement(name = "SSLJDH")
    private String SSLJDH;
    @XmlElement(name = "SSLJBB")
    private String SSLJBB;
    @XmlElement(name = "SSBJGUID")
    private String SSBJGUID;
    @XmlElement(name = "SSBJDH")
    private String SSBJDH;
    @XmlElement(name = "SSBJBB")
    private String SSBJBB;
}
