package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter {

    /* renamed from: c */
    public static final InterfaceC12450p f37232c = new InterfaceC12450p() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.InterfaceC12450p
        /* renamed from: c */
        public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
            Type typeM44864e = typeToken.m44864e();
            if (!(typeM44864e instanceof GenericArrayType) && (!(typeM44864e instanceof Class) || !((Class) typeM44864e).isArray())) {
                return null;
            }
            Type typeM44655g = C$Gson$Types.m44655g(typeM44864e);
            return new ArrayTypeAdapter(gson, gson.m44587p(TypeToken.m44861b(typeM44655g)), C$Gson$Types.m44659k(typeM44655g));
        }
    };

    /* renamed from: a */
    public final Class f37233a;

    /* renamed from: b */
    public final TypeAdapter f37234b;

    public ArrayTypeAdapter(Gson gson, TypeAdapter typeAdapter, Class cls) {
        this.f37234b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.f37233a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: c */
    public Object mo21166c(JsonReader jsonReader) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(this.f37234b.mo21166c(jsonReader));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        if (!this.f37233a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f37233a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f37233a, size);
        for (int i11 = 0; i11 < size; i11++) {
            Array.set(objNewInstance, i11, arrayList.get(i11));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public void mo21167e(JsonWriter jsonWriter, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray();
        int length = Array.getLength(obj);
        for (int i11 = 0; i11 < length; i11++) {
            this.f37234b.mo21167e(jsonWriter, Array.get(obj, i11));
        }
        jsonWriter.endArray();
    }
}
