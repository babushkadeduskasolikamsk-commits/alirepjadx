package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum JwtRsaSsaPssAlgorithm implements AbstractC11909w.a {
    PS_UNKNOWN(0),
    PS256(1),
    PS384(2),
    PS512(3),
    UNRECOGNIZED(-1);

    public static final int PS256_VALUE = 1;
    public static final int PS384_VALUE = 2;
    public static final int PS512_VALUE = 3;
    public static final int PS_UNKNOWN_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.JwtRsaSsaPssAlgorithm.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.JwtRsaSsaPssAlgorithm$b */
    public static final class C11808b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35802a = new C11808b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return JwtRsaSsaPssAlgorithm.forNumber(i11) != null;
        }
    }

    JwtRsaSsaPssAlgorithm(int i11) {
        this.value = i11;
    }

    public static JwtRsaSsaPssAlgorithm forNumber(int i11) {
        if (i11 == 0) {
            return PS_UNKNOWN;
        }
        if (i11 == 1) {
            return PS256;
        }
        if (i11 == 2) {
            return PS384;
        }
        if (i11 != 3) {
            return null;
        }
        return PS512;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11808b.f35802a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static JwtRsaSsaPssAlgorithm valueOf(int i11) {
        return forNumber(i11);
    }
}
