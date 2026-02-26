package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C12381b;
import com.google.gson.internal.InterfaceC12434e;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements InterfaceC12450p {

    /* renamed from: a */
    public final C12381b f37235a;

    public static final class Adapter<E> extends TypeAdapter {

        /* renamed from: a */
        public final TypeAdapter f37236a;

        /* renamed from: b */
        public final InterfaceC12434e f37237b;

        public Adapter(Gson gson, Type type, TypeAdapter typeAdapter, InterfaceC12434e interfaceC12434e) {
            this.f37236a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f37237b = interfaceC12434e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection mo21166c(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Collection collection = (Collection) this.f37237b.mo44695a();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                collection.add(this.f37236a.mo21166c(jsonReader));
            }
            jsonReader.endArray();
            return collection;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo21167e(JsonWriter jsonWriter, Collection collection) throws IOException {
            if (collection == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginArray();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f37236a.mo21167e(jsonWriter, it.next());
            }
            jsonWriter.endArray();
        }
    }

    public CollectionTypeAdapterFactory(C12381b c12381b) {
        this.f37235a = c12381b;
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
        Type typeM44864e = typeToken.m44864e();
        Class clsM44863d = typeToken.m44863d();
        if (!Collection.class.isAssignableFrom(clsM44863d)) {
            return null;
        }
        Type typeM44656h = C$Gson$Types.m44656h(typeM44864e, clsM44863d);
        return new Adapter(gson, typeM44656h, gson.m44587p(TypeToken.m44861b(typeM44656h)), this.f37235a.m44693b(typeToken));
    }
}
