package com.google.gson.graph;

import com.google.gson.AbstractC12373i;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12365e;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

/* loaded from: classes5.dex */
class GraphAdapterBuilder$Factory implements InterfaceC12450p, InterfaceC12365e {

    /* renamed from: a */
    public final Map f37166a;

    /* renamed from: b */
    public final ThreadLocal f37167b;

    @Override // com.google.gson.InterfaceC12365e
    /* renamed from: a */
    public Object mo44624a(Type type) {
        C12371c c12371c = (C12371c) this.f37167b.get();
        if (c12371c == null || c12371c.f37177c == null) {
            throw new IllegalStateException("Unexpected call to createInstance() for " + type);
        }
        Object objMo44624a = ((InterfaceC12365e) this.f37166a.get(type)).mo44624a(type);
        c12371c.f37177c.f37172b = objMo44624a;
        c12371c.f37177c = null;
        return objMo44624a;
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
        if (!this.f37166a.containsKey(typeToken.m44864e())) {
            return null;
        }
        final TypeAdapter typeAdapterM44589r = gson.m44589r(this, typeToken);
        final TypeAdapter typeAdapterM44588q = gson.m44588q(AbstractC12373i.class);
        return new TypeAdapter() { // from class: com.google.gson.graph.GraphAdapterBuilder$Factory.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: c */
            public Object mo21166c(JsonReader jsonReader) throws IOException {
                String strNextString;
                boolean z11;
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                C12371c c12371c = (C12371c) GraphAdapterBuilder$Factory.this.f37167b.get();
                if (c12371c == null) {
                    c12371c = new C12371c(new HashMap(), null);
                    jsonReader.beginObject();
                    strNextString = null;
                    while (jsonReader.hasNext()) {
                        String strNextName = jsonReader.nextName();
                        if (strNextString == null) {
                            strNextString = strNextName;
                        }
                        c12371c.f37175a.put(strNextName, new C12370b(null, strNextName, typeAdapterM44589r, (AbstractC12373i) typeAdapterM44588q.mo21166c(jsonReader)));
                    }
                    jsonReader.endObject();
                    z11 = true;
                } else {
                    strNextString = jsonReader.nextString();
                    z11 = false;
                }
                if (z11) {
                    GraphAdapterBuilder$Factory.this.f37167b.set(c12371c);
                }
                try {
                    C12370b c12370b = (C12370b) c12371c.f37175a.get(strNextString);
                    if (c12370b.f37172b == null) {
                        c12370b.f37173c = typeAdapterM44589r;
                        c12370b.m44635e(c12371c);
                    }
                    Object obj = c12370b.f37172b;
                    if (z11) {
                        GraphAdapterBuilder$Factory.this.f37167b.remove();
                    }
                    return obj;
                } catch (Throwable th2) {
                    if (z11) {
                        GraphAdapterBuilder$Factory.this.f37167b.remove();
                    }
                    throw th2;
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: e */
            public void mo21167e(JsonWriter jsonWriter, Object obj) throws IOException {
                boolean z11;
                if (obj == null) {
                    jsonWriter.nullValue();
                    return;
                }
                C12371c c12371c = (C12371c) GraphAdapterBuilder$Factory.this.f37167b.get();
                if (c12371c == null) {
                    c12371c = new C12371c(new IdentityHashMap(), null);
                    z11 = true;
                } else {
                    z11 = false;
                }
                C12370b c12370b = (C12370b) c12371c.f37175a.get(obj);
                if (c12370b == null) {
                    c12370b = new C12370b(obj, c12371c.m44641e(), typeAdapterM44589r, null);
                    c12371c.f37175a.put(obj, c12370b);
                    c12371c.f37176b.add(c12370b);
                }
                if (!z11) {
                    jsonWriter.value(c12370b.f37171a);
                    return;
                }
                GraphAdapterBuilder$Factory.this.f37167b.set(c12371c);
                try {
                    jsonWriter.beginObject();
                    while (true) {
                        C12370b c12370b2 = (C12370b) c12371c.f37176b.poll();
                        if (c12370b2 == null) {
                            jsonWriter.endObject();
                            GraphAdapterBuilder$Factory.this.f37167b.remove();
                            return;
                        } else {
                            jsonWriter.name(c12370b2.f37171a);
                            c12370b2.m44636f(jsonWriter);
                        }
                    }
                } catch (Throwable th2) {
                    GraphAdapterBuilder$Factory.this.f37167b.remove();
                    throw th2;
                }
            }
        };
    }
}
