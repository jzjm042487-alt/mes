package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Association;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.PropertyType;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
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
 */
public class ConvertUtils {
    private static Logger logger = LoggerFactory.getLogger(ConvertUtils.class);
    private static final String DATE_FORMATTER = "yyyy-MM-dd";
    private static final String DATE_TIME_FORMATTER = "yyyy-MM-dd HH:mm:ss";

    public static Map<Field, TypeConversion> getEntityProperties(Class entityClass) {
        Map<Field, TypeConversion> fieldName2Annotation = new HashMap<>();
        // 暂只处理一个父类
        Class superclass = entityClass.getSuperclass();
        if (Objects.nonNull(superclass)) {
            extractedFieldNameAndAnnotation(superclass, fieldName2Annotation);
        }
        extractedFieldNameAndAnnotation(entityClass, fieldName2Annotation);
        if (fieldName2Annotation.isEmpty()) {
            throw new RuntimeException(entityClass.getName() + ":实体没有属性!");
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
        BeanWrapper wrapper = new BeanWrapperImpl(instance);
        fieldName2Annotation.forEach((field, annotation) -> {
            String property = field.getName();
            Object o = null;
            if (Objects.nonNull(annotation)) {
                Query query = annotation.query();
                if (query.ignore()) {
                    return;
                }
                Association association = query.association();
                String realName = StringUtils.isBlank(query.sourceName()) ? property : query.sourceName();
                if (association.associationBe()) {
                    realName = StringUtils.isBlank(association.sourceName()) ? realName : association.sourceName();
                    PropertyType propertyType = association.propertyType();
                    switch (propertyType) {
                        case PRIMITIVE:
                            AssociationInfo annotationValue = (AssociationInfo) data.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(realName));
                            if (Objects.nonNull(annotationValue)) {
                                o = annotationValue.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(realName));
                            }
                            break;
                        case ENTITY:
                            AssociationInfo ai = (AssociationInfo) data.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(realName));
                            o = getAssociationInstanceValue(field, ai, realName);
                            break;
                        case COLLECTION:
                            HashMap<String, IEntityDataCollection> childs = data.getChilds();
                            if (Objects.isNull(childs)) {
                                return;
                            }
                            o = getChildValue(field, childs, realName);
                            break;
                        default:
                            break;
                    }
                } else {
                    o = data.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(realName));
                }
            } else {
                o = data.getValue(LcpEntityDataUtils.upperCaseIfIdProperty(property));
            }
            invokeSetter(wrapper, annotation, property, o);
        });
    }

    private static Object getAssociationInstanceValue(Field field, AssociationInfo associationInfo, String property) {
        Class instanceClassType = (Class) field.getGenericType();
        Map<Field, TypeConversion> fieldName2Annotation = getEntityProperties(instanceClassType);
        Object associationInstance = createInstance(instanceClassType);
        setAssociationInstance(fieldName2Annotation, associationInstance, associationInfo, property);
        return associationInstance;
    }

    private static void setAssociationInstance(Map<Field, TypeConversion> fieldName2Annotation
            , Object associationInstance, AssociationInfo associationInfo, String associationPreProperty) {
        BeanWrapper wrapper = new BeanWrapperImpl(associationInstance);
        fieldName2Annotation.forEach((field, annotation) -> {
            String property = field.getName();
            String realName = getRealName(annotation, property);
            realName = getAssociationPropertyName(associationPreProperty, realName);
            Object o = null;
            if (Objects.nonNull(annotation)) {
                Query query = annotation.query();
                if (query.ignore()) {
                    return;
                }
                Association association = query.association();
                //就关联一层,igix暂不支持多层级关联
                if (association.associationBe()) {
                    // todo test
                    logger.info("associationPreProperty:{};associationPropertyName:{};association.sourceName:{}", property, realName, association.sourceName());
                    AssociationInfo annotationValue = (AssociationInfo) associationInfo.getValue(realName);
                    o = annotationValue.getValue(StringUtils.isBlank(association.sourceName()) ? realName : association.sourceName());
                } else {
                    o = associationInfo.getValue(realName);
                }
            } else {
                o = associationInfo.getValue(realName);
            }
            invokeSetter(wrapper, annotation, property, o);
        });
    }

    private static String getAssociationPropertyName(String associationPreProperty, String realName) {
        return realName.equals("id") ? associationPreProperty : associationPreProperty + "_" + realName;
    }

    private static String getRealName(TypeConversion annotation, String property) {
        if (Objects.nonNull(annotation)) {
            Query query = annotation.query();
            String sn = query.sourceName();
            return StringUtils.isBlank(sn) ? property : sn;
        }
        return property;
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

    public static void invokeSetter(BeanWrapper wrapper, TypeConversion annotation, String property, Object o) {
        //todo 完善类型装换
        if (null != o) {
            if (o instanceof String && StringUtils.isEmpty((String) o)) {
                return;
            }
            if (null != annotation) {
                o = convertToTargetValue(annotation, property, o);
            }
            wrapper.setPropertyValue(property, o);
            /*superInstance(instance, property);
            Class<?> aClass = instance.getClass();
            try {
                ReflectionUtils.invokeMethod(aClass.getDeclaredMethod(LcpEntityDataUtils.getMethodName(property, LcpEntityDataUtils.SETTER), aClass.getDeclaredField(property).getType()), instance, o);
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }*/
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
        Query query = annotation.query();
        Class source = query.source();
        Class target = query.target();
        if (source == target || o.getClass().equals(target)) {
            return o;
        }
        if (source.isInstance(o) || (o.getClass().getSuperclass().isAssignableFrom(source) && source.getSuperclass().isAssignableFrom(o.getClass()))) {
            if (target.isAssignableFrom(Integer.class)) {
                o = parseInteger(o, source);
            } else if (target.isAssignableFrom(Double.class)) {
                o = parseDouble(o, source);
            } else if (target.isAssignableFrom(Float.class)) {
                o = parseFloat(o, source);
            } else if (target.isAssignableFrom(String.class)) {
                o = parseString(annotation, o, source);
            } else if (target.isAssignableFrom(BigDecimal.class)) {
                o = parseBigDecimal(o, source);
            } else if (target.isAssignableFrom(Date.class)) {
                o = parseDate(property, o, source);
            }
        }
        return o;
    }

    private static Object parseDate(String property, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.lang.String")) {
            String d = (String) o;
            if (StringUtils.isNotEmpty(d)) {
                try {
                    o = Date.from(LocalDateTime.parse(d, DateTimeFormatter.ofPattern(DATE_TIME_FORMATTER)).atZone(ZoneId.systemDefault()).toInstant());
                } catch (Exception e) {
                    try {
                        logger.error("日期格式: {} ,转换异常; 参数为: {}", DATE_TIME_FORMATTER, d, e);
                        LocalDate parse = LocalDate.parse(d, DateTimeFormatter.ofPattern(DATE_FORMATTER));
                        o = Date.from(parse.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
                    } catch (Exception e2) {
                        new RuntimeException("属性：" + property + " 值：" + d + ",类型转换异常.");
                    }
                }
            }
        } else if (name.equals("java.sql.Timestamp")) {
            Timestamp timestamp = (Timestamp) o;
            o = new Date(timestamp.getTime());
        }
        return o;
    }

    private static Object parseBigDecimal(Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.lang.String")) {
            String c = (String) o;
            o = new BigDecimal(c);
        } else if (name.equals("java.lang.Double")) {
            o = new BigDecimal((Double) o);
        } else if (name.equals("java.lang.Float")) {
            o = new BigDecimal((Float) o);
        } else if (name.equals("java.lang.Integer")) {
            o = new BigDecimal((Integer) o);
        }
        return o;
    }

    private static Object parseString(TypeConversion annotation, Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.util.Date")) {
            String regular = annotation.query().association().regular();
            Date d = (Date) o;
            o = LocalDateTime.ofInstant(d.toInstant(), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(StringUtils.isBlank(regular) ? DATE_TIME_FORMATTER : regular));
        } if (name.equals("java.sql.Timestamp")) {
            String regular = annotation.query().association().regular();
            Timestamp d = (Timestamp) o;
            return d.toLocalDateTime().format(DateTimeFormatter.ofPattern(regular));
        } else if (name.equals("java.math.BigDecimal")) {
            o = o.toString();
        } else {
            o = String.valueOf(o);
        }
        return o;
    }

    private static Object parseFloat(Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.math.BigDecimal")) {
            BigDecimal b = (BigDecimal) o;
            o = b.setScale(3, RoundingMode.HALF_DOWN).floatValue();
        } else if (name.equals("java.lang.Double") || name.equals("java.lang.Integer")) {
            o = (Float) o;
        } else if (name.equals("java.lang.String")) {
            o = Float.parseFloat((String) o);
        }
        return o;
    }

    private static Object parseDouble(Object o, Class source) {
        String name = source.getName();
        if (name.equals("java.math.BigDecimal")) {
            BigDecimal b = (BigDecimal) o;
            o = b.setScale(3, RoundingMode.HALF_DOWN).doubleValue();
        } else if (name.equals("java.lang.Float") || name.equals("java.lang.Integer")) {
            o = (Double) o;
        } else if (name.equals("java.lang.String")) {
            o = Double.parseDouble((String) o);
        }
        return o;
    }

    private static Object parseInteger(Object o, Class source) {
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
        }
        return o;
    }

    public static List<Map<String, Object>> getAllValue(List<DynamicResultRow> drrs) {
        List<Map<String, Object>> propertyName2Value = new ArrayList<>();
        drrs.forEach(dynamicResultRow -> {
            Map<String, Object> m = new HashMap<>();
            List<String> columnNames = dynamicResultRow.get_columnNames();
            for (String columnName : columnNames) {
                m.put(columnName, dynamicResultRow.get(columnName));
            }
            propertyName2Value.add(m);
        });
        return propertyName2Value;
    }
}
