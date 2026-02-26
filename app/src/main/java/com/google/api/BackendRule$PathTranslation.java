package com.google.api;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum BackendRule$PathTranslation implements AbstractC12579v.a {
    PATH_TRANSLATION_UNSPECIFIED(0),
    CONSTANT_ADDRESS(1),
    APPEND_PATH_TO_ADDRESS(2),
    UNRECOGNIZED(-1);

    public static final int APPEND_PATH_TO_ADDRESS_VALUE = 2;
    public static final int CONSTANT_ADDRESS_VALUE = 1;
    public static final int PATH_TRANSLATION_UNSPECIFIED_VALUE = 0;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.api.BackendRule$PathTranslation.a
    };
    private final int value;

    /* renamed from: com.google.api.BackendRule$PathTranslation$b */
    public static final class C11220b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f34905a = new C11220b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return BackendRule$PathTranslation.forNumber(i11) != null;
        }
    }

    BackendRule$PathTranslation(int i11) {
        this.value = i11;
    }

    public static BackendRule$PathTranslation forNumber(int i11) {
        if (i11 == 0) {
            return PATH_TRANSLATION_UNSPECIFIED;
        }
        if (i11 == 1) {
            return CONSTANT_ADDRESS;
        }
        if (i11 != 2) {
            return null;
        }
        return APPEND_PATH_TO_ADDRESS;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C11220b.f34905a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static BackendRule$PathTranslation valueOf(int i11) {
        return forNumber(i11);
    }
}
