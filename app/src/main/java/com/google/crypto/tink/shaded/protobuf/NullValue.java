package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes5.dex */
public enum NullValue implements AbstractC11909w.a {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.shaded.protobuf.NullValue.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.NullValue$b */
    public static final class C11839b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35838a = new C11839b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return NullValue.forNumber(i11) != null;
        }
    }

    NullValue(int i11) {
        this.value = i11;
    }

    public static NullValue forNumber(int i11) {
        if (i11 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11839b.f35838a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static NullValue valueOf(int i11) {
        return forNumber(i11);
    }
}
