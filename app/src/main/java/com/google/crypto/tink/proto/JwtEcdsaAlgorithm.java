package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum JwtEcdsaAlgorithm implements AbstractC11909w.a {
    ES_UNKNOWN(0),
    ES256(1),
    ES384(2),
    ES512(3),
    UNRECOGNIZED(-1);

    public static final int ES256_VALUE = 1;
    public static final int ES384_VALUE = 2;
    public static final int ES512_VALUE = 3;
    public static final int ES_UNKNOWN_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.JwtEcdsaAlgorithm.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.JwtEcdsaAlgorithm$b */
    public static final class C11802b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35799a = new C11802b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return JwtEcdsaAlgorithm.forNumber(i11) != null;
        }
    }

    JwtEcdsaAlgorithm(int i11) {
        this.value = i11;
    }

    public static JwtEcdsaAlgorithm forNumber(int i11) {
        if (i11 == 0) {
            return ES_UNKNOWN;
        }
        if (i11 == 1) {
            return ES256;
        }
        if (i11 == 2) {
            return ES384;
        }
        if (i11 != 3) {
            return null;
        }
        return ES512;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11802b.f35799a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static JwtEcdsaAlgorithm valueOf(int i11) {
        return forNumber(i11);
    }
}
