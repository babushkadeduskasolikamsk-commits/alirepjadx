package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum JwtHmacAlgorithm implements AbstractC11909w.a {
    HS_UNKNOWN(0),
    HS256(1),
    HS384(2),
    HS512(3),
    UNRECOGNIZED(-1);

    public static final int HS256_VALUE = 1;
    public static final int HS384_VALUE = 2;
    public static final int HS512_VALUE = 3;
    public static final int HS_UNKNOWN_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.JwtHmacAlgorithm.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.JwtHmacAlgorithm$b */
    public static final class C11804b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35800a = new C11804b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return JwtHmacAlgorithm.forNumber(i11) != null;
        }
    }

    JwtHmacAlgorithm(int i11) {
        this.value = i11;
    }

    public static JwtHmacAlgorithm forNumber(int i11) {
        if (i11 == 0) {
            return HS_UNKNOWN;
        }
        if (i11 == 1) {
            return HS256;
        }
        if (i11 == 2) {
            return HS384;
        }
        if (i11 != 3) {
            return null;
        }
        return HS512;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11804b.f35800a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static JwtHmacAlgorithm valueOf(int i11) {
        return forNumber(i11);
    }
}
