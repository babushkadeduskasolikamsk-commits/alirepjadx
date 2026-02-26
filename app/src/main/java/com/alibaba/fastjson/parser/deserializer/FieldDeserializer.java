package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class FieldDeserializer {
    public final Class<?> clazz;
    protected long[] enumNameHashCodes;
    protected Enum[] enums;
    public final FieldInfo fieldInfo;

    public FieldDeserializer(Class<?> cls, FieldInfo fieldInfo, int i11) {
        this.clazz = cls;
        this.fieldInfo = fieldInfo;
        if (fieldInfo == null) {
            return;
        }
        Class<?> cls2 = fieldInfo.fieldClass;
        if (cls2.isEnum()) {
            Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
            int length = enumArr.length;
            long[] jArr = new long[length];
            this.enumNameHashCodes = new long[enumArr.length];
            for (int i12 = 0; i12 < enumArr.length; i12++) {
                long jCharAt = -3750763034362895579L;
                for (int i13 = 0; i13 < enumArr[i12].name().length(); i13++) {
                    jCharAt = (jCharAt ^ r2.charAt(i13)) * 1099511628211L;
                }
                jArr[i12] = jCharAt;
                this.enumNameHashCodes[i12] = jCharAt;
            }
            Arrays.sort(this.enumNameHashCodes);
            this.enums = new Enum[enumArr.length];
            for (int i14 = 0; i14 < this.enumNameHashCodes.length; i14++) {
                int i15 = 0;
                while (true) {
                    if (i15 >= length) {
                        break;
                    }
                    if (this.enumNameHashCodes[i14] == jArr[i15]) {
                        this.enums[i14] = enumArr[i15];
                        break;
                    }
                    i15++;
                }
            }
        }
    }

    public Enum getEnumByHashCode(long j11) {
        int iBinarySearch;
        if (this.enums != null && (iBinarySearch = Arrays.binarySearch(this.enumNameHashCodes, j11)) >= 0) {
            return this.enums[iBinarySearch];
        }
        return null;
    }

    public abstract void parseField(DefaultJSONParser defaultJSONParser, Object obj, Type type, Map<String, Object> map);

    public void setValue(Object obj, int i11) throws IllegalAccessException, IllegalArgumentException {
        this.fieldInfo.field.setInt(obj, i11);
    }

    public void setValue(Object obj, long j11) throws IllegalAccessException, IllegalArgumentException {
        this.fieldInfo.field.setLong(obj, j11);
    }

    public void setValue(Object obj, float f11) throws IllegalAccessException, IllegalArgumentException {
        this.fieldInfo.field.setFloat(obj, f11);
    }

    public void setValue(Object obj, double d11) throws IllegalAccessException, IllegalArgumentException {
        this.fieldInfo.field.setDouble(obj, d11);
    }

    public void setValue(Object obj, Object obj2) {
        if (obj2 == null && this.fieldInfo.fieldClass.isPrimitive()) {
            return;
        }
        FieldInfo fieldInfo = this.fieldInfo;
        Field field = fieldInfo.field;
        Method method = fieldInfo.method;
        try {
            if (fieldInfo.fieldAccess) {
                if (fieldInfo.getOnly) {
                    if (Map.class.isAssignableFrom(fieldInfo.fieldClass)) {
                        Map map = (Map) field.get(obj);
                        if (map != null) {
                            map.putAll((Map) obj2);
                            return;
                        }
                        return;
                    }
                    Collection collection = (Collection) field.get(obj);
                    if (collection != null) {
                        collection.addAll((Collection) obj2);
                        return;
                    }
                    return;
                }
                field.set(obj, obj2);
                return;
            }
            if (fieldInfo.getOnly) {
                if (Map.class.isAssignableFrom(fieldInfo.fieldClass)) {
                    Map map2 = (Map) method.invoke(obj, null);
                    if (map2 != null) {
                        map2.putAll((Map) obj2);
                        return;
                    }
                    return;
                }
                Collection collection2 = (Collection) method.invoke(obj, null);
                if (collection2 != null) {
                    collection2.addAll((Collection) obj2);
                    return;
                }
                return;
            }
            method.invoke(obj, obj2);
        } catch (Exception e11) {
            throw new JSONException("set property error, " + this.fieldInfo.name, e11);
        }
    }
}
