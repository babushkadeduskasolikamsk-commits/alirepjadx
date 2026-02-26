package com.google.gson.graph;

import com.google.gson.AbstractC12373i;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;

/* renamed from: com.google.gson.graph.b */
/* loaded from: classes5.dex */
public class C12370b {

    /* renamed from: a */
    public final String f37171a;

    /* renamed from: b */
    public Object f37172b;

    /* renamed from: c */
    public TypeAdapter f37173c;

    /* renamed from: d */
    public final AbstractC12373i f37174d;

    public C12370b(Object obj, String str, TypeAdapter typeAdapter, AbstractC12373i abstractC12373i) {
        this.f37172b = obj;
        this.f37171a = str;
        this.f37173c = typeAdapter;
        this.f37174d = abstractC12373i;
    }

    /* renamed from: e */
    public void m44635e(C12371c c12371c) {
        if (c12371c.f37177c != null) {
            throw new IllegalStateException("Unexpected recursive call to read() for " + this.f37171a);
        }
        c12371c.f37177c = this;
        Object objM44610a = this.f37173c.m44610a(this.f37174d);
        this.f37172b = objM44610a;
        if (objM44610a != null) {
            return;
        }
        throw new IllegalStateException("non-null value deserialized to null: " + this.f37174d);
    }

    /* renamed from: f */
    public void m44636f(JsonWriter jsonWriter) {
        this.f37173c.mo21167e(jsonWriter, this.f37172b);
    }
}
