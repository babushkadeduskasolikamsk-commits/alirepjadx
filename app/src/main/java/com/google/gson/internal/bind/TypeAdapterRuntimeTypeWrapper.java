package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter {

    /* renamed from: a */
    public final Gson f37299a;

    /* renamed from: b */
    public final TypeAdapter f37300b;

    /* renamed from: c */
    public final Type f37301c;

    public TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter typeAdapter, Type type) {
        this.f37299a = gson;
        this.f37300b = typeAdapter;
        this.f37301c = type;
    }

    /* renamed from: f */
    public static Type m44739f(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    /* renamed from: g */
    public static boolean m44740g(TypeAdapter typeAdapter) {
        TypeAdapter typeAdapterMo44608f;
        while ((typeAdapter instanceof SerializationDelegatingTypeAdapter) && (typeAdapterMo44608f = ((SerializationDelegatingTypeAdapter) typeAdapter).mo44608f()) != typeAdapter) {
            typeAdapter = typeAdapterMo44608f;
        }
        return typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: c */
    public Object mo21166c(JsonReader jsonReader) {
        return this.f37300b.mo21166c(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public void mo21167e(JsonWriter jsonWriter, Object obj) {
        TypeAdapter typeAdapterM44587p = this.f37300b;
        Type typeM44739f = m44739f(this.f37301c, obj);
        if (typeM44739f != this.f37301c) {
            typeAdapterM44587p = this.f37299a.m44587p(TypeToken.m44861b(typeM44739f));
            if ((typeAdapterM44587p instanceof ReflectiveTypeAdapterFactory.Adapter) && !m44740g(this.f37300b)) {
                typeAdapterM44587p = this.f37300b;
            }
        }
        typeAdapterM44587p.mo21167e(jsonWriter, obj);
    }
}
