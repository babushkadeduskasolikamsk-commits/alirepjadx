package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12449o;
import com.google.gson.InterfaceC12450p;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ObjectTypeAdapter extends TypeAdapter {

    /* renamed from: c */
    public static final InterfaceC12450p f37255c = m44718g(ToNumberPolicy.DOUBLE);

    /* renamed from: a */
    public final Gson f37256a;

    /* renamed from: b */
    public final InterfaceC12449o f37257b;

    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$a */
    public static /* synthetic */ class C12389a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37259a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f37259a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37259a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37259a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37259a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37259a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37259a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: f */
    public static InterfaceC12450p m44717f(InterfaceC12449o interfaceC12449o) {
        return interfaceC12449o == ToNumberPolicy.DOUBLE ? f37255c : m44718g(interfaceC12449o);
    }

    /* renamed from: g */
    private static InterfaceC12450p m44718g(final InterfaceC12449o interfaceC12449o) {
        return new InterfaceC12450p() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
                if (typeToken.m44863d() == Object.class) {
                    return new ObjectTypeAdapter(gson, interfaceC12449o);
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: c */
    public Object mo21166c(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        Object objM44720i = m44720i(jsonReader, jsonTokenPeek);
        if (objM44720i == null) {
            return m44719h(jsonReader, jsonTokenPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                String strNextName = objM44720i instanceof Map ? jsonReader.nextName() : null;
                JsonToken jsonTokenPeek2 = jsonReader.peek();
                Object objM44720i2 = m44720i(jsonReader, jsonTokenPeek2);
                boolean z11 = objM44720i2 != null;
                if (objM44720i2 == null) {
                    objM44720i2 = m44719h(jsonReader, jsonTokenPeek2);
                }
                if (objM44720i instanceof List) {
                    ((List) objM44720i).add(objM44720i2);
                } else {
                    ((Map) objM44720i).put(strNextName, objM44720i2);
                }
                if (z11) {
                    arrayDeque.addLast(objM44720i);
                    objM44720i = objM44720i2;
                }
            } else {
                if (objM44720i instanceof List) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return objM44720i;
                }
                objM44720i = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public void mo21167e(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        TypeAdapter typeAdapterM44588q = this.f37256a.m44588q(obj.getClass());
        if (!(typeAdapterM44588q instanceof ObjectTypeAdapter)) {
            typeAdapterM44588q.mo21167e(jsonWriter, obj);
        } else {
            jsonWriter.beginObject();
            jsonWriter.endObject();
        }
    }

    /* renamed from: h */
    public final Object m44719h(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i11 = C12389a.f37259a[jsonToken.ordinal()];
        if (i11 == 3) {
            return jsonReader.nextString();
        }
        if (i11 == 4) {
            return this.f37257b.readNumber(jsonReader);
        }
        if (i11 == 5) {
            return Boolean.valueOf(jsonReader.nextBoolean());
        }
        if (i11 == 6) {
            jsonReader.nextNull();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    /* renamed from: i */
    public final Object m44720i(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i11 = C12389a.f37259a[jsonToken.ordinal()];
        if (i11 == 1) {
            jsonReader.beginArray();
            return new ArrayList();
        }
        if (i11 != 2) {
            return null;
        }
        jsonReader.beginObject();
        return new LinkedTreeMap();
    }

    public ObjectTypeAdapter(Gson gson, InterfaceC12449o interfaceC12449o) {
        this.f37256a = gson;
        this.f37257b = interfaceC12449o;
    }
}
