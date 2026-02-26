package com.google.gson.internal.bind;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12366f;
import com.google.gson.C12444j;
import com.google.gson.C12445k;
import com.google.gson.C12446l;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: com.google.gson.internal.bind.b */
/* loaded from: classes.dex */
public final class C12431b extends JsonWriter {

    /* renamed from: d */
    public static final Writer f37379d = new a();

    /* renamed from: e */
    public static final C12446l f37380e = new C12446l("closed");

    /* renamed from: a */
    public final List f37381a;

    /* renamed from: b */
    public String f37382b;

    /* renamed from: c */
    public AbstractC12373i f37383c;

    /* renamed from: com.google.gson.internal.bind.b$a */
    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) {
            throw new AssertionError();
        }
    }

    public C12431b() {
        super(f37379d);
        this.f37381a = new ArrayList();
        this.f37383c = C12444j.f37409a;
    }

    /* renamed from: a */
    public AbstractC12373i m44814a() {
        if (this.f37381a.isEmpty()) {
            return this.f37383c;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f37381a);
    }

    /* renamed from: b */
    public final AbstractC12373i m44815b() {
        return (AbstractC12373i) this.f37381a.get(r0.size() - 1);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter beginArray() {
        C12366f c12366f = new C12366f();
        m44816c(c12366f);
        this.f37381a.add(c12366f);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter beginObject() {
        C12445k c12445k = new C12445k();
        m44816c(c12445k);
        this.f37381a.add(c12445k);
        return this;
    }

    /* renamed from: c */
    public final void m44816c(AbstractC12373i abstractC12373i) {
        if (this.f37382b != null) {
            if (!abstractC12373i.m44646o() || getSerializeNulls()) {
                ((C12445k) m44815b()).m44846r(this.f37382b, abstractC12373i);
            }
            this.f37382b = null;
            return;
        }
        if (this.f37381a.isEmpty()) {
            this.f37383c = abstractC12373i;
            return;
        }
        AbstractC12373i abstractC12373iM44815b = m44815b();
        if (!(abstractC12373iM44815b instanceof C12366f)) {
            throw new IllegalStateException();
        }
        ((C12366f) abstractC12373iM44815b).m44627r(abstractC12373i);
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f37381a.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f37381a.add(f37380e);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter endArray() {
        if (this.f37381a.isEmpty() || this.f37382b != null) {
            throw new IllegalStateException();
        }
        if (!(m44815b() instanceof C12366f)) {
            throw new IllegalStateException();
        }
        this.f37381a.remove(r0.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter endObject() {
        if (this.f37381a.isEmpty() || this.f37382b != null) {
            throw new IllegalStateException();
        }
        if (!(m44815b() instanceof C12445k)) {
            throw new IllegalStateException();
        }
        this.f37381a.remove(r0.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() {
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter jsonValue(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter name(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f37381a.isEmpty() || this.f37382b != null) {
            throw new IllegalStateException();
        }
        if (!(m44815b() instanceof C12445k)) {
            throw new IllegalStateException();
        }
        this.f37382b = str;
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter nullValue() {
        m44816c(C12444j.f37409a);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(String str) {
        if (str == null) {
            return nullValue();
        }
        m44816c(new C12446l(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(boolean z11) {
        m44816c(new C12446l(Boolean.valueOf(z11)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(Boolean bool) {
        if (bool == null) {
            return nullValue();
        }
        m44816c(new C12446l(bool));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(float f11) {
        if (!isLenient() && (Float.isNaN(f11) || Float.isInfinite(f11))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + f11);
        }
        m44816c(new C12446l(Float.valueOf(f11)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(double d11) {
        if (!isLenient() && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d11);
        }
        m44816c(new C12446l(Double.valueOf(d11)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(long j11) {
        m44816c(new C12446l(Long.valueOf(j11)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(Number number) {
        if (number == null) {
            return nullValue();
        }
        if (!isLenient()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m44816c(new C12446l(number));
        return this;
    }
}
