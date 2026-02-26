package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum HpkeAead implements AbstractC11909w.a {
    AEAD_UNKNOWN(0),
    AES_128_GCM(1),
    AES_256_GCM(2),
    CHACHA20_POLY1305(3),
    UNRECOGNIZED(-1);

    public static final int AEAD_UNKNOWN_VALUE = 0;
    public static final int AES_128_GCM_VALUE = 1;
    public static final int AES_256_GCM_VALUE = 2;
    public static final int CHACHA20_POLY1305_VALUE = 3;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.HpkeAead.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.HpkeAead$b */
    public static final class C11796b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35796a = new C11796b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return HpkeAead.forNumber(i11) != null;
        }
    }

    HpkeAead(int i11) {
        this.value = i11;
    }

    public static HpkeAead forNumber(int i11) {
        if (i11 == 0) {
            return AEAD_UNKNOWN;
        }
        if (i11 == 1) {
            return AES_128_GCM;
        }
        if (i11 == 2) {
            return AES_256_GCM;
        }
        if (i11 != 3) {
            return null;
        }
        return CHACHA20_POLY1305;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11796b.f35796a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static HpkeAead valueOf(int i11) {
        return forNumber(i11);
    }
}
