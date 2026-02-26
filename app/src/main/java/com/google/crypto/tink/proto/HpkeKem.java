package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum HpkeKem implements AbstractC11909w.a {
    KEM_UNKNOWN(0),
    DHKEM_X25519_HKDF_SHA256(1),
    DHKEM_P256_HKDF_SHA256(2),
    DHKEM_P384_HKDF_SHA384(3),
    DHKEM_P521_HKDF_SHA512(4),
    UNRECOGNIZED(-1);

    public static final int DHKEM_P256_HKDF_SHA256_VALUE = 2;
    public static final int DHKEM_P384_HKDF_SHA384_VALUE = 3;
    public static final int DHKEM_P521_HKDF_SHA512_VALUE = 4;
    public static final int DHKEM_X25519_HKDF_SHA256_VALUE = 1;
    public static final int KEM_UNKNOWN_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.HpkeKem.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.HpkeKem$b */
    public static final class C11800b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35798a = new C11800b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return HpkeKem.forNumber(i11) != null;
        }
    }

    HpkeKem(int i11) {
        this.value = i11;
    }

    public static HpkeKem forNumber(int i11) {
        if (i11 == 0) {
            return KEM_UNKNOWN;
        }
        if (i11 == 1) {
            return DHKEM_X25519_HKDF_SHA256;
        }
        if (i11 == 2) {
            return DHKEM_P256_HKDF_SHA256;
        }
        if (i11 == 3) {
            return DHKEM_P384_HKDF_SHA384;
        }
        if (i11 != 4) {
            return null;
        }
        return DHKEM_P521_HKDF_SHA512;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11800b.f35798a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static HpkeKem valueOf(int i11) {
        return forNumber(i11);
    }
}
