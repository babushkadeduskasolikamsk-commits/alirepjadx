package com.google.gson.internal;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12444j;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import p315j$.util.Objects;

/* renamed from: com.google.gson.internal.i */
/* loaded from: classes.dex */
public abstract class AbstractC12438i {
    /* renamed from: a */
    public static AbstractC12373i m44830a(JsonReader jsonReader) {
        boolean z11;
        try {
            try {
                jsonReader.peek();
                z11 = false;
                try {
                    return (AbstractC12373i) TypeAdapters.f37323V.mo21166c(jsonReader);
                } catch (EOFException e11) {
                    e = e11;
                    if (z11) {
                        return C12444j.f37409a;
                    }
                    throw new JsonSyntaxException(e);
                }
            } catch (MalformedJsonException e12) {
                throw new JsonSyntaxException(e12);
            } catch (IOException e13) {
                throw new JsonIOException(e13);
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException(e14);
            }
        } catch (EOFException e15) {
            e = e15;
            z11 = true;
        }
    }

    /* renamed from: b */
    public static void m44831b(AbstractC12373i abstractC12373i, JsonWriter jsonWriter) {
        TypeAdapters.f37323V.mo21167e(jsonWriter, abstractC12373i);
    }

    /* renamed from: c */
    public static Writer m44832c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    /* renamed from: com.google.gson.internal.i$b */
    /* loaded from: classes5.dex */
    public static final class b extends Writer {

        /* renamed from: a */
        public final Appendable f37387a;

        /* renamed from: b */
        public final a f37388b = new a();

        /* renamed from: com.google.gson.internal.i$b$a */
        public static class a implements CharSequence {

            /* renamed from: a */
            public char[] f37389a;

            /* renamed from: b */
            public String f37390b;

            public a() {
            }

            /* renamed from: a */
            public void m44833a(char[] cArr) {
                this.f37389a = cArr;
                this.f37390b = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i11) {
                return this.f37389a[i11];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f37389a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i11, int i12) {
                return new String(this.f37389a, i11, i12 - i11);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f37390b == null) {
                    this.f37390b = new String(this.f37389a);
                }
                return this.f37390b;
            }
        }

        public b(Appendable appendable) {
            this.f37387a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) throws IOException {
            this.f37388b.m44833a(cArr);
            this.f37387a.append(this.f37388b, i11, i12 + i11);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f37387a.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i11) throws IOException {
            this.f37387a.append((char) i11);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i11, int i12) throws IOException {
            this.f37387a.append(charSequence, i11, i12);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i11, int i12) throws IOException {
            Objects.requireNonNull(str);
            this.f37387a.append(str, i11, i12 + i11);
        }
    }
}
