package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum EllipticCurveType implements AbstractC11909w.a {
    UNKNOWN_CURVE(0),
    NIST_P256(2),
    NIST_P384(3),
    NIST_P521(4),
    CURVE25519(5),
    UNRECOGNIZED(-1);

    public static final int CURVE25519_VALUE = 5;
    public static final int NIST_P256_VALUE = 2;
    public static final int NIST_P384_VALUE = 3;
    public static final int NIST_P521_VALUE = 4;
    public static final int UNKNOWN_CURVE_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.EllipticCurveType.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.EllipticCurveType$b */
    public static final class C11792b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35794a = new C11792b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return EllipticCurveType.forNumber(i11) != null;
        }
    }

    EllipticCurveType(int i11) {
        this.value = i11;
    }

    public static EllipticCurveType forNumber(int i11) {
        if (i11 == 0) {
            return UNKNOWN_CURVE;
        }
        if (i11 == 2) {
            return NIST_P256;
        }
        if (i11 == 3) {
            return NIST_P384;
        }
        if (i11 == 4) {
            return NIST_P521;
        }
        if (i11 != 5) {
            return null;
        }
        return CURVE25519;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11792b.f35794a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static EllipticCurveType valueOf(int i11) {
        return forNumber(i11);
    }
}
