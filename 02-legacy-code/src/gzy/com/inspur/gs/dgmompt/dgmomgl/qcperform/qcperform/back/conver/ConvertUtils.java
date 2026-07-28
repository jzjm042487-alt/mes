package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.ReflectionUtils;
import sun.reflect.generics.reflectiveObjects.ParameterizedTypeImpl;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static io.iec.edp.caf.commons.utils.InvokeService.createInstance;

/**
 * @author guozy
 * @title: ConvertUtils
 * @projectName bql-utils
 * @Description 转换工具
 * @date 2023年07月21日 17:30
 */
public class ConvertUtils {
    private static Logger logger = LoggerFactory.getLogger(ConvertUtils.class);
    private static final String DATE_FORMATTER = "yyyy-MM-dd";
    private static final String DATE_TIME_FORMATTER = "yyyy-MM-dd HH:mm:ss";

    public static Map<Field, TypeConversion> getEntityProperties(Class entityClass) {
        Map<Field, TypeConversion> fieldName2Annotation = new HashMap<>();
        // 暂只处理一个父类
        Class superclass = entityClass.getSuperclass();
        if (superclass != null) {
            extractedFieldNameAndAnnotation(superclass, fieldName2Annotation);
        }
        extractedFieldNameAndAnnotation(entityClass, fieldName2Annotation);
        if (fieldName2Annotation.isEmpty()) {
            throw new RuntimeException("实体没有属性!");
        }
        return fieldName2Annotation;
    }

    private static void extractedFieldNameAndAnnotation(Class entityClass, Map<Field, TypeConversion> fieldName2Annotation) {
        Field[] declaredFields = entityClass.getDeclaredFields();
        for (int i = 0; i < declaredFields.length; i++) {
            Field declaredField = declaredFields[i];
            TypeConversion declaredAnnotation = declaredField.getDeclaredAnnotation(TypeConversion.class);
            fieldName2Annotation.put(declaredField, declaredAnnotation);
        }
    }

    public static void setPropertyValue(Map<Field, TypeConversion> fieldName2Annotation, Object instance, IEntityData data) {
        //todo 完善类型转换
        fieldName2Annotation.forEach((field, annotation) -> {
            String property = field.getName();
            Object o = null;
            if (!Objects.isNull(annotation)) {
                if (annotation.ignore()) {
                    return;
                }
                if (annotation.child().isChild()) {
                    String childName = annotation.child().childName();
                    if (StringUtils.isNotEmpty(childName)) {
                        HashMap<String, IEntityDataCollection> childs = data.getChilds();
                        if (Objects.isNull(childs)) {
                            return;
                        }
                        o = getChildValue(field, childs, childName);
                    }
                } else {
                    if (StringUtils.isNotEmpty(annotation.dataPropertyName())) {
                        o = doGetObject(field, data, annotation.dataPropertyName(), annotation);
                    } else {
                        o = doGetObject(field, data, property, annotation);
                    }
                }
            } else {
                o = data.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(property));
            }
            invokeSetter(instance, annotation, property, o);
        });
    }

    private static Object doGetObject(Field field, IEntityData data, String property, TypeConversion annotation) {
        Association association = annotation.association();
        if (association != null && association.associationBe()) {
            AssociationInfo ai = (AssociationInfo) data.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(property));
            if (association.isInstance()) {
                return getAssociationInstanceValue(field, ai, property);
            } else {
                String associationPropertyName = association.propertyName();
                if (StringUtils.isNotEmpty(associationPropertyName)) {
                    return ai.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(property));
                } else {
                    return ai.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(property));
                }
            }
        } else {
            return data.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(property));
        }
    }


    private static Object getAssociationInstanceValue(Field field, AssociationInfo associationInfo, String property) {
        Class instanceClassType = (Class) field.getGenericType();
        Map<Field, TypeConversion> fieldName2Annotation = getEntityProperties(instanceClassType);
        Object associationInstance = createInstance(instanceClassType);
        setAssociationInstance(fieldName2Annotation, associationInstance, associationInfo, property);
        return associationInstance;
    }

    private static void setAssociationInstance(Map<Field, TypeConversion> fieldName2Annotation, Object associationInstance, AssociationInfo associationInfo, String associationPreProperty) {
        //todo 完善类型转换
        fieldName2Annotation.forEach((field, annotation) -> {
            String property = field.getName();
            Object o = null;
            String associationPropertyName = property.equals("id") ? associationPreProperty : associationPreProperty + "_" + property;
            if (!Objects.isNull(annotation)) {
                if (annotation.ignore()) {
                    return;
                }
                if (annotation.association().associationBe()) {
                    AssociationInfo annotationValue = (AssociationInfo) associationInfo.getValue(associationPropertyName);
                    o = annotationValue.getValue(annotation.association().propertyName());
                }
            } else {
                o = associationInfo.getValue(associationPropertyName);
            }
            invokeSetter(associationInstance, annotation, property, o);
        });
    }

    private static Object getChildValue(Field field, HashMap<String, IEntityDataCollection> childs, String childName) {
        List result = null;
        Class childClassType = (Class) ((ParameterizedTypeImpl) field.getGenericType()).getActualTypeArguments()[0];
        Map<Field, TypeConversion> childFieldName2Annotation = getEntityProperties(childClassType);
        IEntityDataCollection iEntityDataCollection = childs.get(childName);
        if (iEntityDataCollection.size() != 0) {
            result = new ArrayList();
            for (IEntityData iEntityData : iEntityDataCollection) {
                Object childInstance = createInstance(childClassType);
                setPropertyValue(childFieldName2Annotation, childInstance, iEntityData);
                result.add(childInstance);
            }
        }
        return result;
    }

    public static void setPropertyValue(Map<Field, TypeConversion> fieldName2Annotation, Object instance, DynamicResultRow dynamicResultRow) {
        //todo 完善类型转换
        fieldName2Annotation.forEach((field, annotation) -> {
            String property = field.getName();
            if (annotation != null && annotation.ignore()) return;
            boolean asB = annotation != null && StringUtils.isNotBlank(annotation.dataPropertyName());
            Object o = dynamicResultRow.get(asB ? annotation.dataPropertyName() : property);
            invokeSetter(instance, annotation, property, o);
        });
    }

    private static void invokeSetter(Object instance, TypeConversion annotation, String property, Object o) {
        if (null != o) {
            if (o instanceof String && StringUtils.isEmpty((String) o)) {
                return;
            }
            if (null != annotation) {
                o = convertToTargetValue(annotation, property, o);
            }
            superInstance(instance, property);
            Class<?> aClass = instance.getClass();
            try {
                ReflectionUtils.invokeMethod(aClass.getDeclaredMethod(LcpEntityDataUtils.getMethodName(property, LcpEntityDataUtils.SETTER), aClass.getDeclaredField(property).getType()), instance, o);
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        }
    }

    @Nullable
    private static Object superInstance(Object instance, String property) {
        try {
            instance.getClass().getDeclaredField(property);
        } catch (NoSuchFieldException e) {
            instance = createInstance(instance.getClass().getSuperclass());
        }
        return instance;
    }

    @Nullable
    private static Object convertToTargetValue(TypeConversion annotation, String property, Object o) {
        Class source = annotation.source();
        Class target = annotation.target();
        //默认值 Class.class == 默认值 Class.class
        if (source == target) {
            return o;
        }
        if (source.isInstance(o)) {
            if (target.isAssignableFrom(Integer.class)) {
                o = parseInteger(property, o, source);
            } else if (target.isAssignableFrom(Double.class)) {
                o = parseDouble(property, o, source);
            } else if (target.isAssignableFrom(Float.class)) {
                o = parseFloat(property, o, source);
            } else if (target.isAssignableFrom(String.class)) {
                o = parseString(annotation, property, o, source);
            } else if (target.isAssignableFrom(BigDecimal.class)) {
                o = parseBigDecimal(annotation, property, o, source);
            } else if (target.isAssignableFrom(Date.class)) {
                o = parseDate(annotation, property, o, source);
            }
        }
        return o;
    }

    private static Object parseDate(TypeConversion annotation, String property, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.lang.String")) {
            String d = (String) o;
            if (StringUtils.isNotEmpty(d)) {
                ConversionRule conversionRule = annotation.conversionRule();
                String regular = conversionRule.type().equals("date") && StringUtils.isNotEmpty(conversionRule.regular())
                        ? conversionRule.regular() : DATE_FORMATTER;
                try {
                    if (regular.equals(DATE_FORMATTER)) {
                        LocalDate parse = LocalDate.parse(d, DateTimeFormatter.ofPattern(regular));
                        o = Date.from(parse.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
                    } else if (regular.equals(DATE_TIME_FORMATTER)) {
                        o = Date.from(LocalDateTime.parse(d, DateTimeFormatter.ofPattern(regular)).atZone(ZoneId.systemDefault()).toInstant());
                    }
                } catch (Exception e) {
                    try {
                        logger.error("日期格式: {} ,转换异常; 参数为: {}", regular, d, e);
                        LocalDate parse = LocalDate.parse(d, DateTimeFormatter.ofPattern(DATE_FORMATTER));
                        o = Date.from(parse.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
                    } catch (Exception e2) {
                        logger.error("日期格式: {} ,转换异常; 参数为: {}", regular, d, e2);
                        o = Date.from(LocalDateTime.parse(d, DateTimeFormatter.ofPattern(DATE_TIME_FORMATTER)).atZone(ZoneId.systemDefault()).toInstant());
                    }
                }
            }
        } else if (name.equals("java.sql.Timestamp")) {
            Timestamp timestamp = (Timestamp) o;
            o = new Date(timestamp.getTime());
        } else {
            //异常处理
            System.out.println("属性：" + property + " 类型转换异常.");
        }
        return o;
    }

    private static Object parseBigDecimal(TypeConversion annotation, String property, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.lang.String")) {
            String c = (String) o;
            if (StringUtils.isNotEmpty(c)) {
                ConversionRule conversionRule = annotation.conversionRule();
                if (conversionRule.type().equals("string")) {
                    String regular = conversionRule.regular();
                    String[] split = regular.split("/");
                    String s = split[0];
                    String t = split[1];
                    c = c.replaceAll(s, t);
                }
                o = new BigDecimal(c);
            }
        } else if (name.equals("java.lang.Double")) {
            o = new BigDecimal((Double) o);
        } else if (name.equals("java.lang.Float")) {
            o = new BigDecimal((Float) o);
        } else if (name.equals("java.lang.Integer")) {
            o = new BigDecimal((Integer) o);
        } else {
            //异常处理
            System.out.println("属性：" + property + " 类型转换异常.");
        }
        return o;
    }

    private static Object parseString(TypeConversion annotation, String property, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.util.Date")) {
            ConversionRule conversionRule = annotation.conversionRule();
            Date d = (Date) o;
            String regular = conversionRule.type().equals("date") && StringUtils.isNotEmpty(conversionRule.regular())
                    ? conversionRule.regular() : "yyyy-MM-dd";
            o = LocalDateTime.ofInstant(d.toInstant(), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(regular));

        } else if (name.equals("java.sql.Timestamp")) {
            ConversionRule conversionRule = annotation.conversionRule();
            Date d = (Date) o;
            String regular = conversionRule.type().equals("date") && StringUtils.isNotEmpty(conversionRule.regular())
                    ? conversionRule.regular() : "yyyy-MM-dd";
            o = LocalDateTime.ofInstant(d.toInstant(), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(regular));
        } else if (name.equals("java.math.BigDecimal")) {
            o = o.toString();
        } else if (name.equals("java.lang.Double")) {
            o = String.valueOf((Double) o);
        } else if (name.equals("java.lang.Float")) {
            o = String.valueOf((Float) o);
        } else if (name.equals("java.lang.Integer")) {
            o = String.valueOf((Integer) o);
        } else {
            //异常处理
            System.out.println("属性：" + property + " 类型转换异常.");
        }
        return o;
    }

    private static Object parseFloat(String property, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.math.BigDecimal")) {
            BigDecimal b = (BigDecimal) o;
            o = b.setScale(3, RoundingMode.HALF_DOWN).floatValue();
        } else if (name.equals("java.lang.Double") || name.equals("java.lang.Integer")) {
            o = (Float) o;
        } else if (name.equals("java.lang.String")) {
            o = Float.parseFloat((String) o);
        } else {
            //异常处理
            System.out.println("属性：" + property + " 类型转换异常.");
        }
        return o;
    }

    private static Object parseDouble(String property, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.math.BigDecimal")) {
            BigDecimal b = (BigDecimal) o;
            o = b.setScale(3, RoundingMode.HALF_DOWN).doubleValue();
        } else if (name.equals("java.lang.Float") || name.equals("java.lang.Integer")) {
            o = (Double) o;
        } else if (name.equals("java.lang.String")) {
            o = Double.parseDouble((String) o);
        } else {
            //异常处理
            System.out.println("属性：" + property + " 类型转换异常.");
        }
        return o;
    }

    private static Object parseInteger(String property, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.math.BigDecimal")) {
            BigDecimal b = (BigDecimal) o;
            o = b.intValue();
        } else if (name.equals("java.lang.Double") || name.equals("java.lang.Float")) {
            o = (Integer) o;
        } else if (name.equals("java.lang.String")) {
            try {
                o = Integer.parseInt((String) o);
            } catch (Exception e) {
                o = new BigDecimal((String) o).intValue();
            }
        } else {
            //异常处理
            System.out.println("属性：" + property + " 类型转换异常.");
        }
        return o;
    }
}
