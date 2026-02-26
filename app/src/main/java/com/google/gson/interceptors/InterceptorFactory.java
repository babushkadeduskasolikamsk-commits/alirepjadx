package com.google.gson.interceptors;

import android.support.v4.media.AbstractC0272a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes5.dex */
public final class InterceptorFactory implements InterfaceC12450p {

    public static class InterceptorAdapter<T> extends TypeAdapter {

        /* renamed from: a */
        public final TypeAdapter f37178a;

        public InterceptorAdapter(TypeAdapter typeAdapter, Intercept intercept) {
            try {
                this.f37178a = typeAdapter;
                AbstractC0272a.m854a(intercept.postDeserialize().newInstance());
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: c */
        public Object mo21166c(JsonReader jsonReader) {
            this.f37178a.mo21166c(jsonReader);
            throw null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: e */
        public void mo21167e(JsonWriter jsonWriter, Object obj) {
            this.f37178a.mo21167e(jsonWriter, obj);
        }
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
        Intercept intercept = (Intercept) typeToken.m44863d().getAnnotation(Intercept.class);
        if (intercept == null) {
            return null;
        }
        return new InterceptorAdapter(gson.m44589r(this, typeToken), intercept);
    }
}
