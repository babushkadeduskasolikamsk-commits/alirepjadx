package com.google.gson;

import com.google.gson.internal.AbstractC12438i;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;

/* renamed from: com.google.gson.i */
/* loaded from: classes.dex */
public abstract class AbstractC12373i {
    /* renamed from: b */
    public C12366f m44642b() {
        if (m44645l()) {
            return (C12366f) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: d */
    public C12445k m44643d() {
        if (m44647p()) {
            return (C12445k) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: f */
    public C12446l m44644f() {
        if (m44648q()) {
            return (C12446l) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: i */
    public long mo44625i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: k */
    public String mo44626k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: l */
    public boolean m44645l() {
        return this instanceof C12366f;
    }

    /* renamed from: o */
    public boolean m44646o() {
        return this instanceof C12444j;
    }

    /* renamed from: p */
    public boolean m44647p() {
        return this instanceof C12445k;
    }

    /* renamed from: q */
    public boolean m44648q() {
        return this instanceof C12446l;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.setLenient(true);
            AbstractC12438i.m44831b(this, jsonWriter);
            return stringWriter.toString();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }
}
