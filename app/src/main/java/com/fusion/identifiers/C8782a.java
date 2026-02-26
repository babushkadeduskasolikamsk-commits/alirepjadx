package com.fusion.identifiers;

import com.adjust.sdk.Constants;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.fusion.identifiers.a */
/* loaded from: classes.dex */
public final class C8782a {

    /* renamed from: a */
    public static final C8782a f27157a = new C8782a();

    /* renamed from: b */
    public static final a f27158b = new a(1, ArraysKt.plus(new byte[]{6}, StringsKt.encodeToByteArray("FUSION")));

    /* renamed from: c */
    public static final a f27159c = new a(2, StringsKt.encodeToByteArray("FUSIONV2"));

    /* renamed from: d */
    public static final a f27160d = new a(3, StringsKt.encodeToByteArray("FUSIONV3"));

    /* renamed from: com.fusion.identifiers.a$a */
    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a */
        public final int f27161a;

        /* renamed from: b */
        public final byte[] f27162b;

        public a(int i11, byte[] content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.f27161a = i11;
            this.f27162b = content;
        }

        /* renamed from: a */
        public final byte[] m32971a() {
            return this.f27162b;
        }
    }

    /* renamed from: a */
    public final a m32967a() {
        return f27158b;
    }

    /* renamed from: b */
    public final a m32968b() {
        return f27159c;
    }

    /* renamed from: c */
    public final a m32969c() {
        return f27160d;
    }

    /* renamed from: d */
    public final String m32970d(byte b11) {
        return b11 == 0 ? "int" : b11 == 3 ? "string" : b11 == 1 ? Constants.LONG : b11 == 2 ? "double" : b11 == 6 ? "color" : b11 == 7 ? "ap" : b11 == 8 ? "np" : b11 == 5 ? "boolean" : b11 == 12 ? "expression" : b11 == 10 ? "expressionObsolete" : b11 == 11 ? "function" : b11 == 9 ? "null" : b11 == 13 ? "byteArray" : "unknown";
    }
}
