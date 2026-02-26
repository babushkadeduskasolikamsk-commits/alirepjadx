package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class JavaBeanSerializer implements ObjectSerializer {
    protected int features;
    private final FieldSerializer[] getters;
    private final FieldSerializer[] sortedGetters;
    protected final String typeKey;
    protected final String typeName;
    private static final char[] true_chars = {'t', 'r', 'u', 'e'};
    private static final char[] false_chars = {'f', 'a', 'l', 's', 'e'};

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (PropertyNamingStrategy) null);
    }

    private static Map<String, String> map(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bf A[Catch: all -> 0x05df, Exception -> 0x05e4, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x05e4, all -> 0x05df, blocks: (B:103:0x015d, B:111:0x018f, B:127:0x01bf, B:143:0x0226), top: B:439:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0258 A[Catch: all -> 0x0091, Exception -> 0x0095, TryCatch #6 {Exception -> 0x0095, all -> 0x0091, blocks: (B:39:0x0081, B:41:0x0089, B:43:0x008d, B:48:0x0099, B:49:0x009d, B:51:0x00a8, B:53:0x00b1, B:54:0x00b7, B:56:0x00c2, B:59:0x00c9, B:61:0x00d0, B:63:0x00d4, B:76:0x00fd, B:78:0x0101, B:79:0x0105, B:81:0x010b, B:85:0x011b, B:87:0x0124, B:91:0x012e, B:96:0x013b, B:100:0x0145, B:101:0x015a, B:106:0x0179, B:108:0x017d, B:113:0x0193, B:117:0x019c, B:118:0x01a0, B:120:0x01a6, B:133:0x01d7, B:148:0x0231, B:155:0x024e, B:156:0x0252, B:158:0x0258, B:171:0x028a, B:178:0x02a3, B:179:0x02aa, B:181:0x02b0, B:188:0x02cb, B:191:0x02d4, B:193:0x02db, B:194:0x02e0, B:195:0x02e6, B:197:0x02ec, B:174:0x0295, B:176:0x029c, B:151:0x023e, B:153:0x0245, B:137:0x01ed, B:139:0x0201, B:140:0x0212, B:65:0x00d8, B:67:0x00de, B:71:0x00e7, B:73:0x00ee, B:74:0x00f6, B:70:0x00e3), top: B:437:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b0 A[Catch: all -> 0x0091, Exception -> 0x0095, LOOP:4: B:179:0x02aa->B:181:0x02b0, LOOP_END, TryCatch #6 {Exception -> 0x0095, all -> 0x0091, blocks: (B:39:0x0081, B:41:0x0089, B:43:0x008d, B:48:0x0099, B:49:0x009d, B:51:0x00a8, B:53:0x00b1, B:54:0x00b7, B:56:0x00c2, B:59:0x00c9, B:61:0x00d0, B:63:0x00d4, B:76:0x00fd, B:78:0x0101, B:79:0x0105, B:81:0x010b, B:85:0x011b, B:87:0x0124, B:91:0x012e, B:96:0x013b, B:100:0x0145, B:101:0x015a, B:106:0x0179, B:108:0x017d, B:113:0x0193, B:117:0x019c, B:118:0x01a0, B:120:0x01a6, B:133:0x01d7, B:148:0x0231, B:155:0x024e, B:156:0x0252, B:158:0x0258, B:171:0x028a, B:178:0x02a3, B:179:0x02aa, B:181:0x02b0, B:188:0x02cb, B:191:0x02d4, B:193:0x02db, B:194:0x02e0, B:195:0x02e6, B:197:0x02ec, B:174:0x0295, B:176:0x029c, B:151:0x023e, B:153:0x0245, B:137:0x01ed, B:139:0x0201, B:140:0x0212, B:65:0x00d8, B:67:0x00de, B:71:0x00e7, B:73:0x00ee, B:74:0x00f6, B:70:0x00e3), top: B:437:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0507 A[Catch: all -> 0x034a, Exception -> 0x034f, TryCatch #7 {Exception -> 0x034f, all -> 0x034a, blocks: (B:395:0x05c3, B:205:0x0310, B:207:0x0324, B:209:0x0332, B:211:0x0336, B:214:0x033c, B:216:0x0340, B:275:0x03f6, B:277:0x03fc, B:281:0x0404, B:283:0x0408, B:291:0x041c, B:293:0x0420, B:298:0x0430, B:300:0x043b, B:302:0x043f, B:303:0x0443, B:304:0x0447, B:306:0x045a, B:310:0x0464, B:311:0x0468, B:315:0x0472, B:316:0x0475, B:319:0x047d, B:321:0x0488, B:323:0x048c, B:325:0x0491, B:329:0x04b0, B:337:0x04d0, B:342:0x04dc, B:344:0x04e2, B:346:0x04e6, B:347:0x04e8, B:349:0x04f0, B:351:0x04f4, B:352:0x04f8, B:355:0x0507, B:356:0x0511, B:358:0x0518, B:361:0x0525, B:362:0x0530, B:365:0x053f, B:367:0x0546, B:369:0x054f, B:372:0x0555, B:373:0x055a, B:374:0x055f, B:376:0x0565, B:377:0x056a, B:378:0x0571, B:381:0x0579, B:383:0x0582, B:388:0x0598, B:389:0x059d, B:390:0x05a2, B:391:0x05af, B:392:0x05b4, B:393:0x05bb, B:330:0x04bc, B:285:0x040c, B:287:0x0410, B:218:0x0344, B:225:0x0356, B:227:0x0364, B:229:0x0368, B:232:0x036e, B:234:0x0372, B:237:0x0379, B:239:0x0381, B:241:0x038f, B:243:0x0393, B:246:0x039d, B:248:0x03a1, B:250:0x03a7, B:251:0x03ac, B:253:0x03b4, B:255:0x03c2, B:257:0x03c6, B:260:0x03cf, B:262:0x03d3, B:264:0x03d9, B:266:0x03df, B:268:0x03e3, B:400:0x05e9, B:405:0x05fa, B:406:0x05fe, B:408:0x0604, B:409:0x060f, B:411:0x0614, B:413:0x061d, B:414:0x0623, B:416:0x062e, B:418:0x0632, B:419:0x0636, B:421:0x063c), top: B:435:0x05c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x062e A[Catch: all -> 0x034a, Exception -> 0x034f, TryCatch #7 {Exception -> 0x034f, all -> 0x034a, blocks: (B:395:0x05c3, B:205:0x0310, B:207:0x0324, B:209:0x0332, B:211:0x0336, B:214:0x033c, B:216:0x0340, B:275:0x03f6, B:277:0x03fc, B:281:0x0404, B:283:0x0408, B:291:0x041c, B:293:0x0420, B:298:0x0430, B:300:0x043b, B:302:0x043f, B:303:0x0443, B:304:0x0447, B:306:0x045a, B:310:0x0464, B:311:0x0468, B:315:0x0472, B:316:0x0475, B:319:0x047d, B:321:0x0488, B:323:0x048c, B:325:0x0491, B:329:0x04b0, B:337:0x04d0, B:342:0x04dc, B:344:0x04e2, B:346:0x04e6, B:347:0x04e8, B:349:0x04f0, B:351:0x04f4, B:352:0x04f8, B:355:0x0507, B:356:0x0511, B:358:0x0518, B:361:0x0525, B:362:0x0530, B:365:0x053f, B:367:0x0546, B:369:0x054f, B:372:0x0555, B:373:0x055a, B:374:0x055f, B:376:0x0565, B:377:0x056a, B:378:0x0571, B:381:0x0579, B:383:0x0582, B:388:0x0598, B:389:0x059d, B:390:0x05a2, B:391:0x05af, B:392:0x05b4, B:393:0x05bb, B:330:0x04bc, B:285:0x040c, B:287:0x0410, B:218:0x0344, B:225:0x0356, B:227:0x0364, B:229:0x0368, B:232:0x036e, B:234:0x0372, B:237:0x0379, B:239:0x0381, B:241:0x038f, B:243:0x0393, B:246:0x039d, B:248:0x03a1, B:250:0x03a7, B:251:0x03ac, B:253:0x03b4, B:255:0x03c2, B:257:0x03c6, B:260:0x03cf, B:262:0x03d3, B:264:0x03d9, B:266:0x03df, B:268:0x03e3, B:400:0x05e9, B:405:0x05fa, B:406:0x05fe, B:408:0x0604, B:409:0x060f, B:411:0x0614, B:413:0x061d, B:414:0x0623, B:416:0x062e, B:418:0x0632, B:419:0x0636, B:421:0x063c), top: B:435:0x05c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x064d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d8 A[Catch: all -> 0x0091, Exception -> 0x0095, TryCatch #6 {Exception -> 0x0095, all -> 0x0091, blocks: (B:39:0x0081, B:41:0x0089, B:43:0x008d, B:48:0x0099, B:49:0x009d, B:51:0x00a8, B:53:0x00b1, B:54:0x00b7, B:56:0x00c2, B:59:0x00c9, B:61:0x00d0, B:63:0x00d4, B:76:0x00fd, B:78:0x0101, B:79:0x0105, B:81:0x010b, B:85:0x011b, B:87:0x0124, B:91:0x012e, B:96:0x013b, B:100:0x0145, B:101:0x015a, B:106:0x0179, B:108:0x017d, B:113:0x0193, B:117:0x019c, B:118:0x01a0, B:120:0x01a6, B:133:0x01d7, B:148:0x0231, B:155:0x024e, B:156:0x0252, B:158:0x0258, B:171:0x028a, B:178:0x02a3, B:179:0x02aa, B:181:0x02b0, B:188:0x02cb, B:191:0x02d4, B:193:0x02db, B:194:0x02e0, B:195:0x02e6, B:197:0x02ec, B:174:0x0295, B:176:0x029c, B:151:0x023e, B:153:0x0245, B:137:0x01ed, B:139:0x0201, B:140:0x0212, B:65:0x00d8, B:67:0x00de, B:71:0x00e7, B:73:0x00ee, B:74:0x00f6, B:70:0x00e3), top: B:437:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0101 A[Catch: all -> 0x0091, Exception -> 0x0095, TryCatch #6 {Exception -> 0x0095, all -> 0x0091, blocks: (B:39:0x0081, B:41:0x0089, B:43:0x008d, B:48:0x0099, B:49:0x009d, B:51:0x00a8, B:53:0x00b1, B:54:0x00b7, B:56:0x00c2, B:59:0x00c9, B:61:0x00d0, B:63:0x00d4, B:76:0x00fd, B:78:0x0101, B:79:0x0105, B:81:0x010b, B:85:0x011b, B:87:0x0124, B:91:0x012e, B:96:0x013b, B:100:0x0145, B:101:0x015a, B:106:0x0179, B:108:0x017d, B:113:0x0193, B:117:0x019c, B:118:0x01a0, B:120:0x01a6, B:133:0x01d7, B:148:0x0231, B:155:0x024e, B:156:0x0252, B:158:0x0258, B:171:0x028a, B:178:0x02a3, B:179:0x02aa, B:181:0x02b0, B:188:0x02cb, B:191:0x02d4, B:193:0x02db, B:194:0x02e0, B:195:0x02e6, B:197:0x02ec, B:174:0x0295, B:176:0x029c, B:151:0x023e, B:153:0x0245, B:137:0x01ed, B:139:0x0201, B:140:0x0212, B:65:0x00d8, B:67:0x00de, B:71:0x00e7, B:73:0x00ee, B:74:0x00f6, B:70:0x00e3), top: B:437:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0144  */
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(com.alibaba.fastjson.serializer.JSONSerializer r43, java.lang.Object r44, java.lang.Object r45, java.lang.reflect.Type r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.JavaBeanSerializer.write(com.alibaba.fastjson.serializer.JSONSerializer, java.lang.Object, java.lang.Object, java.lang.reflect.Type):void");
    }

    public JavaBeanSerializer(Class<?> cls, PropertyNamingStrategy propertyNamingStrategy) {
        this(cls, cls.getModifiers(), null, false, true, true, true, propertyNamingStrategy);
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, cls.getModifiers(), map(strArr), false, true, true, true, null);
    }

    public JavaBeanSerializer(Class<?> cls, int i11, Map<String, String> map, boolean z11, boolean z12, boolean z13, boolean z14, PropertyNamingStrategy propertyNamingStrategy) throws SecurityException {
        PropertyNamingStrategy propertyNamingStrategy2;
        String strTypeName;
        String strTypeKey;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        this.features = 0;
        JSONType jSONType = z12 ? (JSONType) cls.getAnnotation(JSONType.class) : null;
        if (jSONType != null) {
            this.features = SerializerFeature.m17986of(jSONType.serialzeFeatures());
            strTypeName = jSONType.typeName();
            if (strTypeName.length() == 0) {
                strTypeName = null;
                strTypeKey = null;
            } else {
                strTypeKey = null;
                for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    JSONType jSONType2 = (JSONType) superclass.getAnnotation(JSONType.class);
                    if (jSONType2 == null) {
                        break;
                    }
                    strTypeKey = jSONType2.typeKey();
                    if (strTypeKey.length() != 0) {
                        break;
                    }
                }
                for (Class<?> cls2 : cls.getInterfaces()) {
                    JSONType jSONType3 = (JSONType) cls2.getAnnotation(JSONType.class);
                    if (jSONType3 != null) {
                        strTypeKey = jSONType3.typeKey();
                        if (strTypeKey.length() != 0) {
                            break;
                        }
                    }
                }
                if (strTypeKey != null && strTypeKey.length() == 0) {
                    strTypeKey = null;
                }
            }
            propertyNamingStrategy2 = (propertyNamingStrategy != null || (propertyNamingStrategyNaming = jSONType.naming()) == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        } else {
            propertyNamingStrategy2 = propertyNamingStrategy;
            strTypeName = null;
            strTypeKey = null;
        }
        this.typeName = strTypeName;
        this.typeKey = strTypeKey;
        List<FieldInfo> listComputeGetters = TypeUtils.computeGetters(cls, i11, z11, jSONType, map, false, z13, z14, propertyNamingStrategy2);
        ArrayList arrayList = new ArrayList();
        Iterator<FieldInfo> it = listComputeGetters.iterator();
        while (it.hasNext()) {
            arrayList.add(new FieldSerializer(it.next()));
        }
        FieldSerializer[] fieldSerializerArr = (FieldSerializer[]) arrayList.toArray(new FieldSerializer[arrayList.size()]);
        this.getters = fieldSerializerArr;
        String[] strArrOrders = jSONType != null ? jSONType.orders() : null;
        if (strArrOrders != null && strArrOrders.length != 0) {
            List<FieldInfo> listComputeGetters2 = TypeUtils.computeGetters(cls, i11, z11, jSONType, map, true, z13, z14, propertyNamingStrategy2);
            ArrayList arrayList2 = new ArrayList();
            Iterator<FieldInfo> it2 = listComputeGetters2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new FieldSerializer(it2.next()));
            }
            this.sortedGetters = (FieldSerializer[]) arrayList2.toArray(new FieldSerializer[arrayList2.size()]);
            return;
        }
        FieldSerializer[] fieldSerializerArr2 = new FieldSerializer[fieldSerializerArr.length];
        System.arraycopy(fieldSerializerArr, 0, fieldSerializerArr2, 0, fieldSerializerArr.length);
        Arrays.sort(fieldSerializerArr2);
        if (Arrays.equals(fieldSerializerArr2, fieldSerializerArr)) {
            this.sortedGetters = fieldSerializerArr;
        } else {
            this.sortedGetters = fieldSerializerArr2;
        }
    }
}
