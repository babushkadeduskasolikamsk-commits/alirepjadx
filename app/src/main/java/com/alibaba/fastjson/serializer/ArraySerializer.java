package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

/* loaded from: classes4.dex */
final class ArraySerializer implements ObjectSerializer {
    private final ObjectSerializer compObjectSerializer;
    private final Class<?> componentType;

    public ArraySerializer(Class<?> cls, ObjectSerializer objectSerializer) {
        this.componentType = cls;
        this.compObjectSerializer = objectSerializer;
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public final void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj == null) {
            if ((serializeWriter.features & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
                serializeWriter.write("[]");
                return;
            } else {
                serializeWriter.writeNull();
                return;
            }
        }
        int i11 = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            serializeWriter.write(91);
            while (i11 < zArr.length) {
                if (i11 != 0) {
                    serializeWriter.write(44);
                }
                serializeWriter.write(zArr[i11]);
                i11++;
            }
            serializeWriter.write(93);
            return;
        }
        if (obj instanceof byte[]) {
            serializeWriter.writeByteArray((byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            serializeWriter.writeString(new String((char[]) obj));
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length - 1;
            if (length == -1) {
                serializeWriter.append((CharSequence) "[]");
                return;
            }
            serializeWriter.write(91);
            while (i11 < length) {
                double d11 = dArr[i11];
                if (Double.isNaN(d11)) {
                    serializeWriter.writeNull();
                } else {
                    serializeWriter.append((CharSequence) Double.toString(d11));
                }
                serializeWriter.write(44);
                i11++;
            }
            double d12 = dArr[length];
            if (Double.isNaN(d12)) {
                serializeWriter.writeNull();
            } else {
                serializeWriter.append((CharSequence) Double.toString(d12));
            }
            serializeWriter.write(93);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length - 1;
            if (length2 == -1) {
                serializeWriter.append((CharSequence) "[]");
                return;
            }
            serializeWriter.write(91);
            while (i11 < length2) {
                float f11 = fArr[i11];
                if (Float.isNaN(f11)) {
                    serializeWriter.writeNull();
                } else {
                    serializeWriter.append((CharSequence) Float.toString(f11));
                }
                serializeWriter.write(44);
                i11++;
            }
            float f12 = fArr[length2];
            if (Float.isNaN(f12)) {
                serializeWriter.writeNull();
            } else {
                serializeWriter.append((CharSequence) Float.toString(f12));
            }
            serializeWriter.write(93);
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            serializeWriter.write(91);
            while (i11 < iArr.length) {
                if (i11 != 0) {
                    serializeWriter.write(44);
                }
                serializeWriter.writeInt(iArr[i11]);
                i11++;
            }
            serializeWriter.write(93);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            serializeWriter.write(91);
            while (i11 < jArr.length) {
                if (i11 != 0) {
                    serializeWriter.write(44);
                }
                serializeWriter.writeLong(jArr[i11]);
                i11++;
            }
            serializeWriter.write(93);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            serializeWriter.write(91);
            while (i11 < sArr.length) {
                if (i11 != 0) {
                    serializeWriter.write(44);
                }
                serializeWriter.writeInt(sArr[i11]);
                i11++;
            }
            serializeWriter.write(93);
            return;
        }
        Object[] objArr = (Object[]) obj;
        int length3 = objArr.length;
        SerialContext serialContext = jSONSerializer.context;
        jSONSerializer.setContext(serialContext, obj, obj2, 0);
        try {
            serializeWriter.write(91);
            while (i11 < length3) {
                if (i11 != 0) {
                    serializeWriter.write(44);
                }
                Object obj3 = objArr[i11];
                if (obj3 == null) {
                    if (serializeWriter.isEnabled(SerializerFeature.WriteNullStringAsEmpty) && (obj instanceof String[])) {
                        serializeWriter.writeString("");
                    } else {
                        serializeWriter.append((CharSequence) "null");
                    }
                } else if (obj3.getClass() == this.componentType) {
                    this.compObjectSerializer.write(jSONSerializer, obj3, Integer.valueOf(i11), null);
                } else {
                    jSONSerializer.config.get(obj3.getClass()).write(jSONSerializer, obj3, Integer.valueOf(i11), null);
                }
                i11++;
            }
            serializeWriter.write(93);
            jSONSerializer.context = serialContext;
        } catch (Throwable th2) {
            jSONSerializer.context = serialContext;
            throw th2;
        }
    }
}
