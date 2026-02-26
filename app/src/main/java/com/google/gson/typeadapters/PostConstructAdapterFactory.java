package com.google.gson.typeadapters;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.annotation.PostConstruct;

/* loaded from: classes5.dex */
public class PostConstructAdapterFactory implements InterfaceC12450p {

    public static final class PostConstructAdapter<T> extends TypeAdapter {

        /* renamed from: a */
        public final TypeAdapter f37416a;

        /* renamed from: b */
        public final Method f37417b;

        public PostConstructAdapter(TypeAdapter typeAdapter, Method method) {
            this.f37416a = typeAdapter;
            this.f37417b = method;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: c */
        public Object mo21166c(JsonReader jsonReader) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Object objMo21166c = this.f37416a.mo21166c(jsonReader);
            if (objMo21166c == null) {
                return objMo21166c;
            }
            try {
                this.f37417b.invoke(objMo21166c, null);
                return objMo21166c;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e11) {
                if (e11.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e11.getCause());
                }
                throw new RuntimeException(e11.getCause());
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: e */
        public void mo21167e(JsonWriter jsonWriter, Object obj) {
            this.f37416a.mo21167e(jsonWriter, obj);
        }
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) throws SecurityException {
        for (Class clsM44863d = typeToken.m44863d(); clsM44863d != Object.class && clsM44863d.getSuperclass() != null; clsM44863d = clsM44863d.getSuperclass()) {
            for (Method method : clsM44863d.getDeclaredMethods()) {
                if (method.isAnnotationPresent(PostConstruct.class)) {
                    method.setAccessible(true);
                    return new PostConstructAdapter(gson.m44589r(this, typeToken), method);
                }
            }
        }
        return null;
    }
}
