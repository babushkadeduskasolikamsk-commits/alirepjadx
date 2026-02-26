package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum HpkeKdf implements AbstractC11909w.a {
    KDF_UNKNOWN(0),
    HKDF_SHA256(1),
    HKDF_SHA384(2),
    HKDF_SHA512(3),
    UNRECOGNIZED(-1);

    public static final int HKDF_SHA256_VALUE = 1;
    public static final int HKDF_SHA384_VALUE = 2;
    public static final int HKDF_SHA512_VALUE = 3;
    public static final int KDF_UNKNOWN_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.HpkeKdf.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.HpkeKdf$b */
    public static final class C11798b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35797a = new C11798b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return HpkeKdf.forNumber(i11) != null;
        }
    }

    HpkeKdf(int i11) {
        this.value = i11;
    }

    public static HpkeKdf forNumber(int i11) {
        if (i11 == 0) {
            return KDF_UNKNOWN;
        }
        if (i11 == 1) {
            return HKDF_SHA256;
        }
        if (i11 == 2) {
            return HKDF_SHA384;
        }
        if (i11 != 3) {
            return null;
        }
        return HKDF_SHA512;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11798b.f35797a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static HpkeKdf valueOf(int i11) {
        return forNumber(i11);
    }
}
