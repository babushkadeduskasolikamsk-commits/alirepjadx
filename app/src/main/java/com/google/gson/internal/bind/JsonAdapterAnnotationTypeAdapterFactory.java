package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12372h;
import com.google.gson.InterfaceC12448n;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.internal.C12381b;
import com.google.gson.reflect.TypeToken;

/* loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements InterfaceC12450p {

    /* renamed from: a */
    public final C12381b f37244a;

    public JsonAdapterAnnotationTypeAdapterFactory(C12381b c12381b) {
        this.f37244a = c12381b;
    }

    /* renamed from: a */
    public TypeAdapter m44708a(C12381b c12381b, Gson gson, TypeToken typeToken, JsonAdapter jsonAdapter) {
        TypeAdapter typeAdapterMo21165c;
        Object objMo44695a = c12381b.m44693b(TypeToken.m44860a(jsonAdapter.value())).mo44695a();
        boolean zNullSafe = jsonAdapter.nullSafe();
        if (objMo44695a instanceof TypeAdapter) {
            typeAdapterMo21165c = (TypeAdapter) objMo44695a;
        } else if (objMo44695a instanceof InterfaceC12450p) {
            typeAdapterMo21165c = ((InterfaceC12450p) objMo44695a).mo21165c(gson, typeToken);
        } else {
            boolean z11 = objMo44695a instanceof InterfaceC12448n;
            if (!z11 && !(objMo44695a instanceof InterfaceC12372h)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objMo44695a.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            TreeTypeAdapter treeTypeAdapter = new TreeTypeAdapter(z11 ? (InterfaceC12448n) objMo44695a : null, objMo44695a instanceof InterfaceC12372h ? (InterfaceC12372h) objMo44695a : null, gson, typeToken, null, zNullSafe);
            zNullSafe = false;
            typeAdapterMo21165c = treeTypeAdapter;
        }
        return (typeAdapterMo21165c == null || !zNullSafe) ? typeAdapterMo21165c : typeAdapterMo21165c.m44611b();
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
        JsonAdapter jsonAdapter = (JsonAdapter) typeToken.m44863d().getAnnotation(JsonAdapter.class);
        if (jsonAdapter == null) {
            return null;
        }
        return m44708a(this.f37244a, gson, typeToken, jsonAdapter);
    }
}
