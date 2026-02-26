package com.google.gson;

import com.google.gson.internal.bind.C12430a;
import com.google.gson.internal.bind.C12431b;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class TypeAdapter {
    /* renamed from: a */
    public final Object m44610a(AbstractC12373i abstractC12373i) {
        try {
            return mo21166c(new C12430a(abstractC12373i));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    /* renamed from: b */
    public final TypeAdapter m44611b() {
        return new TypeAdapter() { // from class: com.google.gson.TypeAdapter.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: c */
            public Object mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return TypeAdapter.this.mo21166c(jsonReader);
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: e */
            public void mo21167e(JsonWriter jsonWriter, Object obj) throws IOException {
                if (obj == null) {
                    jsonWriter.nullValue();
                } else {
                    TypeAdapter.this.mo21167e(jsonWriter, obj);
                }
            }
        };
    }

    /* renamed from: c */
    public abstract Object mo21166c(JsonReader jsonReader);

    /* renamed from: d */
    public final AbstractC12373i m44612d(Object obj) {
        try {
            C12431b c12431b = new C12431b();
            mo21167e(c12431b, obj);
            return c12431b.m44814a();
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    /* renamed from: e */
    public abstract void mo21167e(JsonWriter jsonWriter, Object obj);
}
