package com.google.gson.typeadapters;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12445k;
import com.google.gson.C12446l;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class RuntimeTypeAdapterFactory<T> implements InterfaceC12450p {

    /* renamed from: a */
    public final Class f37418a;

    /* renamed from: b */
    public final String f37419b;

    /* renamed from: c */
    public final Map f37420c = new LinkedHashMap();

    /* renamed from: d */
    public final Map f37421d = new LinkedHashMap();

    /* renamed from: e */
    public final boolean f37422e;

    /* renamed from: f */
    public boolean f37423f;

    public RuntimeTypeAdapterFactory(Class cls, String str, boolean z11) {
        if (str == null || cls == null) {
            throw null;
        }
        this.f37418a = cls;
        this.f37419b = str;
        this.f37422e = z11;
    }

    /* renamed from: f */
    public static RuntimeTypeAdapterFactory m44870f(Class cls, String str) {
        return new RuntimeTypeAdapterFactory(cls, str, false);
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
        if (typeToken == null) {
            return null;
        }
        Class<?> clsM44863d = typeToken.m44863d();
        if (!(this.f37423f ? this.f37418a.isAssignableFrom(clsM44863d) : this.f37418a.equals(clsM44863d))) {
            return null;
        }
        final TypeAdapter typeAdapterM44588q = gson.m44588q(AbstractC12373i.class);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : this.f37420c.entrySet()) {
            TypeAdapter typeAdapterM44589r = gson.m44589r(this, TypeToken.m44860a((Class) entry.getValue()));
            linkedHashMap.put(entry.getKey(), typeAdapterM44589r);
            linkedHashMap2.put(entry.getValue(), typeAdapterM44589r);
        }
        return new TypeAdapter() { // from class: com.google.gson.typeadapters.RuntimeTypeAdapterFactory.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: c */
            public Object mo21166c(JsonReader jsonReader) {
                AbstractC12373i abstractC12373i = (AbstractC12373i) typeAdapterM44588q.mo21166c(jsonReader);
                AbstractC12373i abstractC12373iM44848t = RuntimeTypeAdapterFactory.this.f37422e ? abstractC12373i.m44643d().m44848t(RuntimeTypeAdapterFactory.this.f37419b) : abstractC12373i.m44643d().m44851w(RuntimeTypeAdapterFactory.this.f37419b);
                if (abstractC12373iM44848t == null) {
                    throw new JsonParseException("cannot deserialize " + RuntimeTypeAdapterFactory.this.f37418a + " because it does not define a field named " + RuntimeTypeAdapterFactory.this.f37419b);
                }
                String strMo44626k = abstractC12373iM44848t.mo44626k();
                TypeAdapter typeAdapter = (TypeAdapter) linkedHashMap.get(strMo44626k);
                if (typeAdapter != null) {
                    return typeAdapter.m44610a(abstractC12373i);
                }
                throw new JsonParseException("cannot deserialize " + RuntimeTypeAdapterFactory.this.f37418a + " subtype named " + strMo44626k + "; did you forget to register a subtype?");
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: e */
            public void mo21167e(JsonWriter jsonWriter, Object obj) {
                Class<?> cls = obj.getClass();
                String str = (String) RuntimeTypeAdapterFactory.this.f37421d.get(cls);
                TypeAdapter typeAdapter = (TypeAdapter) linkedHashMap2.get(cls);
                if (typeAdapter == null) {
                    throw new JsonParseException("cannot serialize " + cls.getName() + "; did you forget to register a subtype?");
                }
                C12445k c12445kM44643d = typeAdapter.m44612d(obj).m44643d();
                if (RuntimeTypeAdapterFactory.this.f37422e) {
                    typeAdapterM44588q.mo21167e(jsonWriter, c12445kM44643d);
                    return;
                }
                C12445k c12445k = new C12445k();
                if (c12445kM44643d.m44850v(RuntimeTypeAdapterFactory.this.f37419b)) {
                    throw new JsonParseException("cannot serialize " + cls.getName() + " because it already defines a field named " + RuntimeTypeAdapterFactory.this.f37419b);
                }
                c12445k.m44846r(RuntimeTypeAdapterFactory.this.f37419b, new C12446l(str));
                for (Map.Entry entry2 : c12445kM44643d.entrySet()) {
                    c12445k.m44846r((String) entry2.getKey(), (AbstractC12373i) entry2.getValue());
                }
                typeAdapterM44588q.mo21167e(jsonWriter, c12445k);
            }
        }.m44611b();
    }

    /* renamed from: g */
    public RuntimeTypeAdapterFactory m44871g(Class cls, String str) {
        if (cls == null || str == null) {
            throw null;
        }
        if (this.f37421d.containsKey(cls) || this.f37420c.containsKey(str)) {
            throw new IllegalArgumentException("types and labels must be unique");
        }
        this.f37420c.put(str, cls);
        this.f37421d.put(cls, str);
        return this;
    }
}
