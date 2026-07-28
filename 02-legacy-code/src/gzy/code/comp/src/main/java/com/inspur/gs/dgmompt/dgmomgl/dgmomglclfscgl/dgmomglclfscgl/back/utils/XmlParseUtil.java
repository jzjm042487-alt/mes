package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.utils;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import java.io.StringReader;

public class XmlParseUtil {
    /**
     * 解析XMl内容，转换为POJO类
     *
     * @param xml 解析的xml字符串
     * @return 解析完成的对象
     */
    public static <T> T convertXmlStrToObject(T t,Class c,String xml) {
        StringReader sr = null;
        try {
            JAXBContext context = JAXBContext.newInstance(t.getClass(),c);
            // 进行将Xml转成对象的核心接口
            Unmarshaller unmarshaller = context.createUnmarshaller();
            sr = new StringReader(xml);
            t = (T) unmarshaller.unmarshal(sr);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (sr != null) {
                sr.close();
            }
        }
        return t;
    }
}
