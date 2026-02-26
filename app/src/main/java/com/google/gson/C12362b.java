package com.google.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import p315j$.util.Objects;

/* renamed from: com.google.gson.b */
/* loaded from: classes.dex */
public final class C12362b {

    /* renamed from: a */
    public final Field f37144a;

    public C12362b(Field field) {
        Objects.requireNonNull(field);
        this.f37144a = field;
    }

    /* renamed from: a */
    public Annotation m44615a(Class cls) {
        return this.f37144a.getAnnotation(cls);
    }

    public String toString() {
        return this.f37144a.toString();
    }
}
