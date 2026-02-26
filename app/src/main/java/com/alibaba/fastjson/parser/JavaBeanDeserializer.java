package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessable;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import kotlin.text.Typography;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    public final JavaBeanInfo beanInfo;
    protected final Class<?> clazz;
    private ConcurrentMap<String, Object> extraFieldDeserializers;
    private final FieldDeserializer[] fieldDeserializers;
    private transient long[] smartMatchHashArray;
    private transient int[] smartMatchHashArrayMapping;
    private final FieldDeserializer[] sortedFieldDeserializers;

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, cls, type, JavaBeanInfo.build(cls, cls.getModifiers(), type, false, true, true, true, parserConfig.propertyNamingStrategy));
    }

    private <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        Enum enumValueOf;
        String strScanStringValue;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        T t11 = (T) createInstance(defaultJSONParser, type);
        int length = this.sortedFieldDeserializers.length;
        int i11 = 0;
        while (i11 < length) {
            char c11 = i11 == length + (-1) ? ']' : ',';
            FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i11];
            FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
            Class<?> cls = fieldInfo.fieldClass;
            try {
                if (cls == Integer.TYPE) {
                    int iScanLongValue = (int) jSONLexer.scanLongValue();
                    if (fieldInfo.fieldAccess) {
                        fieldInfo.field.setInt(t11, iScanLongValue);
                    } else {
                        fieldDeserializer.setValue(t11, new Integer(iScanLongValue));
                    }
                    char c12 = jSONLexer.f14494ch;
                    if (c12 == ',') {
                        int i12 = jSONLexer.f14493bp + 1;
                        jSONLexer.f14493bp = i12;
                        jSONLexer.f14494ch = i12 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i12);
                        jSONLexer.token = 16;
                    } else if (c12 == ']') {
                        int i13 = jSONLexer.f14493bp + 1;
                        jSONLexer.f14493bp = i13;
                        jSONLexer.f14494ch = i13 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i13);
                        jSONLexer.token = 15;
                    } else {
                        jSONLexer.nextToken();
                    }
                } else if (cls == String.class) {
                    char c13 = jSONLexer.f14494ch;
                    if (c13 == '\"') {
                        strScanStringValue = jSONLexer.scanStringValue(Typography.quote);
                    } else {
                        if (c13 != 'n' || !jSONLexer.text.startsWith("null", jSONLexer.f14493bp)) {
                            throw new JSONException("not match string. feild : " + obj);
                        }
                        int i14 = jSONLexer.f14493bp + 4;
                        jSONLexer.f14493bp = i14;
                        jSONLexer.f14494ch = i14 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i14);
                        strScanStringValue = null;
                    }
                    if (fieldInfo.fieldAccess) {
                        fieldInfo.field.set(t11, strScanStringValue);
                    } else {
                        fieldDeserializer.setValue(t11, strScanStringValue);
                    }
                    char c14 = jSONLexer.f14494ch;
                    if (c14 == ',') {
                        int i15 = jSONLexer.f14493bp + 1;
                        jSONLexer.f14493bp = i15;
                        jSONLexer.f14494ch = i15 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i15);
                        jSONLexer.token = 16;
                    } else if (c14 == ']') {
                        int i16 = jSONLexer.f14493bp + 1;
                        jSONLexer.f14493bp = i16;
                        jSONLexer.f14494ch = i16 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i16);
                        jSONLexer.token = 15;
                    } else {
                        jSONLexer.nextToken();
                    }
                } else {
                    if (cls == Long.TYPE) {
                        long jScanLongValue = jSONLexer.scanLongValue();
                        if (fieldInfo.fieldAccess) {
                            fieldInfo.field.setLong(t11, jScanLongValue);
                        } else {
                            fieldDeserializer.setValue(t11, new Long(jScanLongValue));
                        }
                        char c15 = jSONLexer.f14494ch;
                        if (c15 == ',') {
                            int i17 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i17;
                            jSONLexer.f14494ch = i17 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i17);
                            jSONLexer.token = 16;
                        } else if (c15 == ']') {
                            int i18 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i18;
                            jSONLexer.f14494ch = i18 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i18);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else if (cls == Boolean.TYPE) {
                        boolean zScanBoolean = jSONLexer.scanBoolean();
                        if (fieldInfo.fieldAccess) {
                            fieldInfo.field.setBoolean(t11, zScanBoolean);
                        } else {
                            fieldDeserializer.setValue(t11, Boolean.valueOf(zScanBoolean));
                        }
                        char c16 = jSONLexer.f14494ch;
                        if (c16 == ',') {
                            int i19 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i19;
                            jSONLexer.f14494ch = i19 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i19);
                            jSONLexer.token = 16;
                        } else if (c16 == ']') {
                            int i21 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i21;
                            jSONLexer.f14494ch = i21 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i21);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else if (cls.isEnum()) {
                        char c17 = jSONLexer.f14494ch;
                        if (c17 == '\"') {
                            String strScanSymbol = jSONLexer.scanSymbol(defaultJSONParser.symbolTable);
                            enumValueOf = strScanSymbol == null ? null : Enum.valueOf(cls, strScanSymbol);
                        } else {
                            if (c17 < '0' || c17 > '9') {
                                throw new JSONException("illegal enum." + jSONLexer.info());
                            }
                            enumValueOf = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.config)).ordinalEnums[(int) jSONLexer.scanLongValue()];
                        }
                        fieldDeserializer.setValue(t11, enumValueOf);
                        char c18 = jSONLexer.f14494ch;
                        if (c18 == ',') {
                            int i22 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i22;
                            jSONLexer.f14494ch = i22 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i22);
                            jSONLexer.token = 16;
                        } else if (c18 == ']') {
                            int i23 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i23;
                            jSONLexer.f14494ch = i23 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i23);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else if (cls == Date.class && jSONLexer.f14494ch == '1') {
                        fieldDeserializer.setValue(t11, new Date(jSONLexer.scanLongValue()));
                        char c19 = jSONLexer.f14494ch;
                        if (c19 == ',') {
                            int i24 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i24;
                            jSONLexer.f14494ch = i24 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i24);
                            jSONLexer.token = 16;
                        } else if (c19 == ']') {
                            int i25 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i25;
                            jSONLexer.f14494ch = i25 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i25);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else {
                        char c21 = jSONLexer.f14494ch;
                        if (c21 == '[') {
                            int i26 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i26;
                            jSONLexer.f14494ch = i26 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i26);
                            jSONLexer.token = 14;
                        } else if (c21 == '{') {
                            int i27 = jSONLexer.f14493bp + 1;
                            jSONLexer.f14493bp = i27;
                            jSONLexer.f14494ch = i27 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i27);
                            jSONLexer.token = 12;
                        } else {
                            jSONLexer.nextToken();
                        }
                        fieldDeserializer.parseField(defaultJSONParser, t11, fieldInfo.fieldType, null);
                        if (c11 == ']') {
                            if (jSONLexer.token != 15) {
                                throw new JSONException("syntax error");
                            }
                        } else if (c11 == ',' && jSONLexer.token != 16) {
                            throw new JSONException("syntax error");
                        }
                    }
                    i11++;
                }
                i11++;
            } catch (IllegalAccessException e11) {
                throw new JSONException("set " + fieldInfo.name + "error", e11);
            }
        }
        if (jSONLexer.f14494ch != ',') {
            jSONLexer.nextToken();
            return t11;
        }
        int i28 = jSONLexer.f14493bp + 1;
        jSONLexer.f14493bp = i28;
        jSONLexer.f14494ch = i28 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i28);
        jSONLexer.token = 16;
        return t11;
    }

    private boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) throws SecurityException {
        boolean zStartsWith;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        FieldDeserializer fieldDeserializer = getFieldDeserializer(str);
        if (fieldDeserializer == null) {
            long jFnv_64_lower = TypeUtils.fnv_64_lower(str);
            if (this.smartMatchHashArray == null) {
                long[] jArr = new long[this.sortedFieldDeserializers.length];
                int i11 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i11 >= fieldDeserializerArr.length) {
                        break;
                    }
                    jArr[i11] = TypeUtils.fnv_64_lower(fieldDeserializerArr[i11].fieldInfo.name);
                    i11++;
                }
                Arrays.sort(jArr);
                this.smartMatchHashArray = jArr;
            }
            int iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, jFnv_64_lower);
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith("is");
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv_64_lower(str.substring(2)));
                }
            } else {
                zStartsWith = false;
            }
            if (iBinarySearch >= 0) {
                if (this.smartMatchHashArrayMapping == null) {
                    int[] iArr = new int[this.smartMatchHashArray.length];
                    Arrays.fill(iArr, -1);
                    int i12 = 0;
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                        if (i12 >= fieldDeserializerArr2.length) {
                            break;
                        }
                        int iBinarySearch2 = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv_64_lower(fieldDeserializerArr2[i12].fieldInfo.name));
                        if (iBinarySearch2 >= 0) {
                            iArr[iBinarySearch2] = i12;
                        }
                        i12++;
                    }
                    this.smartMatchHashArrayMapping = iArr;
                }
                int i13 = this.smartMatchHashArrayMapping[iBinarySearch];
                if (i13 != -1) {
                    fieldDeserializer = this.sortedFieldDeserializers[i13];
                    Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
                    if (zStartsWith && cls != Boolean.TYPE && cls != Boolean.class) {
                        fieldDeserializer = null;
                    }
                }
            }
        }
        int i14 = Feature.SupportNonPublicField.mask;
        if (fieldDeserializer == null && ((defaultJSONParser.lexer.features & i14) != 0 || (i14 & this.beanInfo.parserFeatures) != 0)) {
            if (this.extraFieldDeserializers == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> superclass = this.clazz; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    for (Field field : superclass.getDeclaredFields()) {
                        String name = field.getName();
                        if (getFieldDeserializer(name) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                concurrentHashMap.put(name, field);
                            }
                        }
                    }
                }
                this.extraFieldDeserializers = concurrentHashMap;
            }
            Object obj2 = this.extraFieldDeserializers.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    fieldDeserializer = (FieldDeserializer) obj2;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    DefaultFieldDeserializer defaultFieldDeserializer = new DefaultFieldDeserializer(defaultJSONParser.config, this.clazz, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0));
                    this.extraFieldDeserializers.put(str, defaultFieldDeserializer);
                    fieldDeserializer = defaultFieldDeserializer;
                }
            }
        }
        if (fieldDeserializer == null) {
            parseExtra(defaultJSONParser, obj, str);
            return false;
        }
        jSONLexer.nextTokenWithChar(':');
        fieldDeserializer.parseField(defaultJSONParser, obj, type, map);
        return true;
    }

    public Object createInstance(DefaultJSONParser defaultJSONParser, Type type) {
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject((defaultJSONParser.lexer.features & Feature.OrderedField.mask) != 0));
        }
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        Constructor<?> constructor = javaBeanInfo.defaultConstructor;
        if (constructor == null && javaBeanInfo.factoryMethod == null) {
            return null;
        }
        Method method = javaBeanInfo.factoryMethod;
        if (method != null && javaBeanInfo.defaultConstructorParameterSize > 0) {
            return null;
        }
        try {
            Object objNewInstance = javaBeanInfo.defaultConstructorParameterSize == 0 ? constructor != null ? constructor.newInstance(null) : method.invoke(null, null) : constructor.newInstance(defaultJSONParser.contex.object);
            if (defaultJSONParser != null && (defaultJSONParser.lexer.features & Feature.InitStringFieldAsEmpty.mask) != 0) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        fieldInfo.set(objNewInstance, "");
                    }
                }
            }
            return objNewInstance;
        } catch (Exception e11) {
            throw new JSONException("create instance error, class " + this.clazz.getName(), e11);
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, null);
    }

    public FieldDeserializer getFieldDeserializer(String str) {
        if (str == null) {
            return null;
        }
        int i11 = 0;
        if (!this.beanInfo.ordered) {
            int length = this.sortedFieldDeserializers.length - 1;
            while (i11 <= length) {
                int i12 = (i11 + length) >>> 1;
                int iCompareTo = this.sortedFieldDeserializers[i12].fieldInfo.name.compareTo(str);
                if (iCompareTo < 0) {
                    i11 = i12 + 1;
                } else {
                    if (iCompareTo <= 0) {
                        return this.sortedFieldDeserializers[i12];
                    }
                    length = i12 - 1;
                }
            }
            Map<String, FieldDeserializer> map = this.alterNameFieldDeserializers;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }
        while (true) {
            FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
            if (i11 >= fieldDeserializerArr.length) {
                return null;
            }
            FieldDeserializer fieldDeserializer = fieldDeserializerArr[i11];
            if (fieldDeserializer.fieldInfo.name.equalsIgnoreCase(str)) {
                return fieldDeserializer;
            }
            i11++;
        }
    }

    public FieldDeserializer getFieldDeserializerByHash(long j11) {
        int i11 = 0;
        while (true) {
            FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
            if (i11 >= fieldDeserializerArr.length) {
                return null;
            }
            FieldDeserializer fieldDeserializer = fieldDeserializerArr[i11];
            if (fieldDeserializer.fieldInfo.nameHashCode == j11) {
                return fieldDeserializer;
            }
            i11++;
        }
    }

    public JavaBeanDeserializer getSeeAlso(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, String str) {
        JSONType jSONType = javaBeanInfo.jsonType;
        if (jSONType == null) {
            return null;
        }
        for (Class<?> cls : jSONType.seeAlso()) {
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            if (deserializer instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                JavaBeanInfo javaBeanInfo2 = javaBeanDeserializer.beanInfo;
                if (javaBeanInfo2.typeName.equals(str)) {
                    return javaBeanDeserializer;
                }
                JavaBeanDeserializer seeAlso = getSeeAlso(parserConfig, javaBeanInfo2, str);
                if (seeAlso != null) {
                    return seeAlso;
                }
            }
        }
        return null;
    }

    public void parseExtra(DefaultJSONParser defaultJSONParser, Object obj, String str) {
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if ((jSONLexer.features & Feature.IgnoreNotMatch.mask) == 0) {
            throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + str);
        }
        jSONLexer.nextTokenWithChar(':');
        List<ExtraTypeProvider> list = defaultJSONParser.extraTypeProviders;
        Type extraType = null;
        if (list != null) {
            Iterator<ExtraTypeProvider> it = list.iterator();
            while (it.hasNext()) {
                extraType = it.next().getExtraType(obj, str);
            }
        }
        Object object = extraType == null ? defaultJSONParser.parse() : defaultJSONParser.parseObject(extraType);
        if (obj instanceof ExtraProcessable) {
            ((ExtraProcessable) obj).processExtra(str, object);
            return;
        }
        List<ExtraProcessor> list2 = defaultJSONParser.extraProcessors;
        if (list2 != null) {
            Iterator<ExtraProcessor> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().processExtra(obj, str, object);
            }
        }
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type, JavaBeanInfo javaBeanInfo) {
        this.clazz = cls;
        this.beanInfo = javaBeanInfo;
        FieldInfo[] fieldInfoArr = javaBeanInfo.sortedFields;
        this.sortedFieldDeserializers = new FieldDeserializer[fieldInfoArr.length];
        int length = fieldInfoArr.length;
        HashMap map = null;
        for (int i11 = 0; i11 < length; i11++) {
            FieldInfo fieldInfo = javaBeanInfo.sortedFields[i11];
            FieldDeserializer fieldDeserializerCreateFieldDeserializer = parserConfig.createFieldDeserializer(parserConfig, cls, fieldInfo);
            this.sortedFieldDeserializers[i11] = fieldDeserializerCreateFieldDeserializer;
            for (String str : fieldInfo.alternateNames) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, fieldDeserializerCreateFieldDeserializer);
            }
        }
        this.alterNameFieldDeserializers = map;
        FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
        this.fieldDeserializers = new FieldDeserializer[fieldInfoArr2.length];
        int length2 = fieldInfoArr2.length;
        for (int i12 = 0; i12 < length2; i12++) {
            this.fieldDeserializers[i12] = getFieldDeserializer(javaBeanInfo.fields[i12].name);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private <T> T deserialze(com.alibaba.fastjson.parser.DefaultJSONParser r44, java.lang.reflect.Type r45, java.lang.Object r46, java.lang.Object r47) {
        /*
            Method dump skipped, instructions count: 2014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JavaBeanDeserializer.deserialze(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        if (javaBeanInfo.creatorConstructor == null) {
            Object objCreateInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                FieldDeserializer fieldDeserializer = getFieldDeserializer(entry.getKey());
                if (fieldDeserializer != null) {
                    Object value = entry.getValue();
                    FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                    Method method = fieldInfo.method;
                    if (method != null) {
                        method.invoke(objCreateInstance, TypeUtils.cast(value, method.getGenericParameterTypes()[0], parserConfig));
                    } else {
                        fieldInfo.field.set(objCreateInstance, TypeUtils.cast(value, fieldInfo.fieldType, parserConfig));
                    }
                }
            }
            return objCreateInstance;
        }
        FieldInfo[] fieldInfoArr = javaBeanInfo.fields;
        int length = fieldInfoArr.length;
        Object[] objArr = new Object[length];
        for (int i11 = 0; i11 < length; i11++) {
            FieldInfo fieldInfo2 = fieldInfoArr[i11];
            Object objDefaultValue = map.get(fieldInfo2.name);
            if (objDefaultValue == null) {
                objDefaultValue = TypeUtils.defaultValue(fieldInfo2.fieldClass);
            }
            objArr[i11] = objDefaultValue;
        }
        Constructor<?> constructor = this.beanInfo.creatorConstructor;
        if (constructor == null) {
            return null;
        }
        try {
            return constructor.newInstance(objArr);
        } catch (Exception e11) {
            throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e11);
        }
    }
}
