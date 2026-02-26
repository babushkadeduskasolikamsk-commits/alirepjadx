package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum EcdsaSignatureEncoding implements AbstractC11909w.a {
    UNKNOWN_ENCODING(0),
    IEEE_P1363(1),
    DER(2),
    UNRECOGNIZED(-1);

    public static final int DER_VALUE = 2;
    public static final int IEEE_P1363_VALUE = 1;
    public static final int UNKNOWN_ENCODING_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.EcdsaSignatureEncoding.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.EcdsaSignatureEncoding$b */
    public static final class C11790b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35793a = new C11790b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return EcdsaSignatureEncoding.forNumber(i11) != null;
        }
    }

    EcdsaSignatureEncoding(int i11) {
        this.value = i11;
    }

    public static EcdsaSignatureEncoding forNumber(int i11) {
        if (i11 == 0) {
            return UNKNOWN_ENCODING;
        }
        if (i11 == 1) {
            return IEEE_P1363;
        }
        if (i11 != 2) {
            return null;
        }
        return DER;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11790b.f35793a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static EcdsaSignatureEncoding valueOf(int i11) {
        return forNumber(i11);
    }
}
