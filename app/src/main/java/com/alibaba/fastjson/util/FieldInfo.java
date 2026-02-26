package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.annotation.JSONField;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes.dex */
public class FieldInfo implements Comparable<FieldInfo> {
    public final String[] alternateNames;
    public final Class<?> declaringClass;
    public final Field field;
    public final boolean fieldAccess;
    private final JSONField fieldAnnotation;
    public final Class<?> fieldClass;
    public final boolean fieldTransient;
    public final Type fieldType;
    public final String format;
    public final boolean getOnly;
    public final boolean isEnum;
    public final Method method;
    private final JSONField methodAnnotation;
    public final String name;
    public final long nameHashCode;
    private int ordinal;
    public final int serialzeFeatures;

    public FieldInfo(String str, Class<?> cls, Class<?> cls2, Type type, Field field, int i11, int i12) {
        this.name = str;
        this.declaringClass = cls;
        this.fieldClass = cls2;
        this.fieldType = type;
        this.method = null;
        this.field = field;
        this.ordinal = i11;
        this.serialzeFeatures = i12;
        this.isEnum = cls2.isEnum() && !JSONAware.class.isAssignableFrom(cls2);
        this.fieldAnnotation = null;
        this.methodAnnotation = null;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.fieldAccess = true;
            this.fieldTransient = Modifier.isTransient(modifiers);
        } else {
            this.fieldAccess = false;
            this.fieldTransient = false;
        }
        this.getOnly = false;
        long jCharAt = -3750763034362895579L;
        for (int i13 = 0; i13 < str.length(); i13++) {
            jCharAt = (jCharAt ^ str.charAt(i13)) * 1099511628211L;
        }
        this.nameHashCode = jCharAt;
        this.format = null;
        this.alternateNames = new String[0];
    }

    public static Type getFieldType(Class<?> cls, Type type, Type type2) {
        TypeVariable<Class<? super Object>>[] typeParameters;
        ParameterizedType parameterizedType;
        if (cls != null && type != null) {
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                Type fieldType = getFieldType(cls, type, genericComponentType);
                return genericComponentType != fieldType ? Array.newInstance(TypeUtils.getClass(fieldType), 0).getClass() : type2;
            }
            if (TypeUtils.isGenericParamType(type)) {
                if (type2 instanceof TypeVariable) {
                    ParameterizedType parameterizedType2 = (ParameterizedType) TypeUtils.getGenericParamType(type);
                    Class<?> cls2 = TypeUtils.getClass(parameterizedType2);
                    TypeVariable typeVariable = (TypeVariable) type2;
                    for (int i11 = 0; i11 < cls2.getTypeParameters().length; i11++) {
                        if (cls2.getTypeParameters()[i11].getName().equals(typeVariable.getName())) {
                            return parameterizedType2.getActualTypeArguments()[i11];
                        }
                    }
                }
                if (type2 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType3 = (ParameterizedType) type2;
                    Type[] actualTypeArguments = parameterizedType3.getActualTypeArguments();
                    Type[] actualTypeArguments2 = null;
                    if (type instanceof ParameterizedType) {
                        parameterizedType = (ParameterizedType) type;
                        typeParameters = cls.getTypeParameters();
                    } else if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                        parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
                        typeParameters = cls.getSuperclass().getTypeParameters();
                    } else {
                        typeParameters = null;
                        parameterizedType = null;
                    }
                    boolean z11 = false;
                    for (int i12 = 0; i12 < actualTypeArguments.length && parameterizedType != null; i12++) {
                        Type type3 = actualTypeArguments[i12];
                        if (type3 instanceof TypeVariable) {
                            TypeVariable typeVariable2 = (TypeVariable) type3;
                            for (int i13 = 0; i13 < typeParameters.length; i13++) {
                                if (typeParameters[i13].getName().equals(typeVariable2.getName())) {
                                    if (actualTypeArguments2 == null) {
                                        actualTypeArguments2 = parameterizedType.getActualTypeArguments();
                                    }
                                    actualTypeArguments[i12] = actualTypeArguments2[i13];
                                    z11 = true;
                                }
                            }
                        }
                    }
                    if (z11) {
                        return new ParameterizedTypeImpl(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType());
                    }
                }
            }
        }
        return type2;
    }

    public boolean equals(FieldInfo fieldInfo) {
        return fieldInfo == this || compareTo(fieldInfo) == 0;
    }

    public Object get(Object obj) throws IllegalAccessException, InvocationTargetException {
        return this.fieldAccess ? this.field.get(obj) : this.method.invoke(obj, null);
    }

    public JSONField getAnnotation() {
        JSONField jSONField = this.fieldAnnotation;
        return jSONField != null ? jSONField : this.methodAnnotation;
    }

    public void set(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method method = this.method;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.field.set(obj, obj2);
        }
    }

    public String toString() {
        return this.name;
    }

    @Override // java.lang.Comparable
    public int compareTo(FieldInfo fieldInfo) {
        int i11 = this.ordinal;
        int i12 = fieldInfo.ordinal;
        if (i11 < i12) {
            return -1;
        }
        if (i11 > i12) {
            return 1;
        }
        return this.name.compareTo(fieldInfo.name);
    }

    public FieldInfo(String str, Method method, Field field, Class<?> cls, Type type, int i11, int i12, JSONField jSONField, JSONField jSONField2, boolean z11) {
        String str2;
        Type genericType;
        Class<?> returnType;
        this.name = str;
        this.method = method;
        this.field = field;
        this.ordinal = i11;
        this.methodAnnotation = jSONField;
        this.fieldAnnotation = jSONField2;
        this.serialzeFeatures = i12;
        JSONField annotation = getAnnotation();
        boolean z12 = false;
        Type type2 = null;
        if (annotation != null) {
            str2 = annotation.format();
            str2 = str2.trim().length() == 0 ? null : str2;
            this.alternateNames = annotation.alternateNames();
        } else {
            this.alternateNames = new String[0];
            str2 = null;
        }
        this.format = str2;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.fieldAccess = method == null || ((modifiers & 1) != 0 && method.getReturnType() == field.getType());
            this.fieldTransient = (modifiers & 128) != 0;
        } else {
            this.fieldAccess = false;
            this.fieldTransient = false;
        }
        long jCharAt = -3750763034362895579L;
        for (int i13 = 0; i13 < str.length(); i13++) {
            jCharAt = (jCharAt ^ str.charAt(i13)) * 1099511628211L;
        }
        this.nameHashCode = jCharAt;
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1) {
                returnType = parameterTypes[0];
                genericType = (returnType == Class.class || returnType == String.class || returnType.isPrimitive() || !z11) ? returnType : method.getGenericParameterTypes()[0];
                this.getOnly = false;
            } else {
                returnType = method.getReturnType();
                genericType = (returnType != Class.class && z11) ? method.getGenericReturnType() : returnType;
                this.getOnly = true;
            }
            this.declaringClass = method.getDeclaringClass();
        } else {
            Class<?> type3 = field.getType();
            genericType = (type3.isPrimitive() || type3 == String.class || type3.isEnum() || !z11) ? type3 : field.getGenericType();
            this.declaringClass = field.getDeclaringClass();
            this.getOnly = Modifier.isFinal(field.getModifiers());
            returnType = type3;
        }
        if (cls != null && returnType == Object.class && (genericType instanceof TypeVariable)) {
            TypeVariable typeVariable = (TypeVariable) genericType;
            Type[] actualTypeArguments = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments() : null;
            for (Class<?> superclass = cls; superclass != null && superclass != Object.class && superclass != this.declaringClass; superclass = superclass.getSuperclass()) {
                Type genericSuperclass = superclass.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    Type[] actualTypeArguments2 = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                    TypeUtils.getArgument(actualTypeArguments2, superclass.getTypeParameters(), actualTypeArguments);
                    actualTypeArguments = actualTypeArguments2;
                }
            }
            if (actualTypeArguments != null) {
                TypeVariable<Class<?>>[] typeParameters = this.declaringClass.getTypeParameters();
                int i14 = 0;
                while (true) {
                    if (i14 >= typeParameters.length) {
                        break;
                    }
                    if (typeVariable.equals(typeParameters[i14])) {
                        type2 = actualTypeArguments[i14];
                        break;
                    }
                    i14++;
                }
            }
            if (type2 != null) {
                this.fieldClass = TypeUtils.getClass(type2);
                this.fieldType = type2;
                if (returnType.isEnum() && !JSONAware.class.isAssignableFrom(returnType)) {
                    z12 = true;
                }
                this.isEnum = z12;
                return;
            }
        }
        if (!(genericType instanceof Class)) {
            Type fieldType = getFieldType(cls, type == null ? cls : type, genericType);
            if (fieldType != genericType && ((fieldType instanceof ParameterizedType) || (fieldType instanceof Class))) {
                returnType = TypeUtils.getClass(fieldType);
            }
            genericType = fieldType;
        }
        this.fieldType = genericType;
        this.fieldClass = returnType;
        if (!returnType.isArray() && returnType.isEnum() && !JSONAware.class.isAssignableFrom(returnType)) {
            z12 = true;
        }
        this.isEnum = z12;
    }
}
