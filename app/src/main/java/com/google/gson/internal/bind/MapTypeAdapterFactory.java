package com.google.gson.internal.bind;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12446l;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.AbstractC12433d;
import com.google.gson.internal.AbstractC12438i;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C12381b;
import com.google.gson.internal.InterfaceC12434e;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements InterfaceC12450p {

    /* renamed from: a */
    public final C12381b f37245a;

    /* renamed from: b */
    public final boolean f37246b;

    public final class Adapter<K, V> extends TypeAdapter {

        /* renamed from: a */
        public final TypeAdapter f37247a;

        /* renamed from: b */
        public final TypeAdapter f37248b;

        /* renamed from: c */
        public final InterfaceC12434e f37249c;

        public Adapter(Gson gson, Type type, TypeAdapter typeAdapter, Type type2, TypeAdapter typeAdapter2, InterfaceC12434e interfaceC12434e) {
            this.f37247a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f37248b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.f37249c = interfaceC12434e;
        }

        /* renamed from: f */
        public final String m44710f(AbstractC12373i abstractC12373i) {
            if (!abstractC12373i.m44648q()) {
                if (abstractC12373i.m44646o()) {
                    return "null";
                }
                throw new AssertionError();
            }
            C12446l c12446lM44644f = abstractC12373i.m44644f();
            if (c12446lM44644f.m44858x()) {
                return String.valueOf(c12446lM44644f.m44856u());
            }
            if (c12446lM44644f.m44857v()) {
                return Boolean.toString(c12446lM44644f.m44853r());
            }
            if (c12446lM44644f.m44859y()) {
                return c12446lM44644f.mo44626k();
            }
            throw new AssertionError();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map mo21166c(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map map = (Map) this.f37249c.mo44695a();
            if (jsonTokenPeek != JsonToken.BEGIN_ARRAY) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    AbstractC12433d.INSTANCE.promoteNameToValue(jsonReader);
                    Object objMo21166c = this.f37247a.mo21166c(jsonReader);
                    if (map.put(objMo21166c, this.f37248b.mo21166c(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + objMo21166c);
                    }
                }
                jsonReader.endObject();
                return map;
            }
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginArray();
                Object objMo21166c2 = this.f37247a.mo21166c(jsonReader);
                if (map.put(objMo21166c2, this.f37248b.mo21166c(jsonReader)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + objMo21166c2);
                }
                jsonReader.endArray();
            }
            jsonReader.endArray();
            return map;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo21167e(JsonWriter jsonWriter, Map map) throws IOException {
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!MapTypeAdapterFactory.this.f37246b) {
                jsonWriter.beginObject();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.name(String.valueOf(entry.getKey()));
                    this.f37248b.mo21167e(jsonWriter, entry.getValue());
                }
                jsonWriter.endObject();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i11 = 0;
            boolean z11 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC12373i abstractC12373iM44612d = this.f37247a.m44612d(entry2.getKey());
                arrayList.add(abstractC12373iM44612d);
                arrayList2.add(entry2.getValue());
                z11 |= abstractC12373iM44612d.m44645l() || abstractC12373iM44612d.m44647p();
            }
            if (!z11) {
                jsonWriter.beginObject();
                int size = arrayList.size();
                while (i11 < size) {
                    jsonWriter.name(m44710f((AbstractC12373i) arrayList.get(i11)));
                    this.f37248b.mo21167e(jsonWriter, arrayList2.get(i11));
                    i11++;
                }
                jsonWriter.endObject();
                return;
            }
            jsonWriter.beginArray();
            int size2 = arrayList.size();
            while (i11 < size2) {
                jsonWriter.beginArray();
                AbstractC12438i.m44831b((AbstractC12373i) arrayList.get(i11), jsonWriter);
                this.f37248b.mo21167e(jsonWriter, arrayList2.get(i11));
                jsonWriter.endArray();
                i11++;
            }
            jsonWriter.endArray();
        }
    }

    public MapTypeAdapterFactory(C12381b c12381b, boolean z11) {
        this.f37245a = c12381b;
        this.f37246b = z11;
    }

    /* renamed from: a */
    public final TypeAdapter m44709a(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f37331f : gson.m44587p(TypeToken.m44861b(type));
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        Type typeM44864e = typeToken.m44864e();
        Class clsM44863d = typeToken.m44863d();
        if (!Map.class.isAssignableFrom(clsM44863d)) {
            return null;
        }
        Type[] typeArrM44658j = C$Gson$Types.m44658j(typeM44864e, clsM44863d);
        return new Adapter(gson, typeArrM44658j[0], m44709a(gson, typeArrM44658j[0]), typeArrM44658j[1], gson.m44587p(TypeToken.m44861b(typeArrM44658j[1])), this.f37245a.m44693b(typeToken));
    }
}
