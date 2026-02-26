package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum JwtRsaSsaPkcs1Algorithm implements AbstractC11909w.a {
    RS_UNKNOWN(0),
    RS256(1),
    RS384(2),
    RS512(3),
    UNRECOGNIZED(-1);

    public static final int RS256_VALUE = 1;
    public static final int RS384_VALUE = 2;
    public static final int RS512_VALUE = 3;
    public static final int RS_UNKNOWN_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.JwtRsaSsaPkcs1Algorithm.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.JwtRsaSsaPkcs1Algorithm$b */
    public static final class C11806b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35801a = new C11806b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return JwtRsaSsaPkcs1Algorithm.forNumber(i11) != null;
        }
    }

    JwtRsaSsaPkcs1Algorithm(int i11) {
        this.value = i11;
    }

    public static JwtRsaSsaPkcs1Algorithm forNumber(int i11) {
        if (i11 == 0) {
            return RS_UNKNOWN;
        }
        if (i11 == 1) {
            return RS256;
        }
        if (i11 == 2) {
            return RS384;
        }
        if (i11 != 3) {
            return null;
        }
        return RS512;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11806b.f35801a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static JwtRsaSsaPkcs1Algorithm valueOf(int i11) {
        return forNumber(i11);
    }
}
