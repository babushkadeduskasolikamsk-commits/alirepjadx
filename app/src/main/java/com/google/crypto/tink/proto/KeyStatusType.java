package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;

/* loaded from: classes.dex */
public enum KeyStatusType implements AbstractC11909w.a {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    private static final AbstractC11909w.b internalValueMap = new AbstractC11909w.b() { // from class: com.google.crypto.tink.proto.KeyStatusType.a
    };
    private final int value;

    /* renamed from: com.google.crypto.tink.proto.KeyStatusType$b */
    /* loaded from: classes5.dex */
    public static final class C11814b implements AbstractC11909w.c {

        /* renamed from: a */
        public static final AbstractC11909w.c f35805a = new C11814b();

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
        /* renamed from: a */
        public boolean mo41999a(int i11) {
            return KeyStatusType.forNumber(i11) != null;
        }
    }

    KeyStatusType(int i11) {
        this.value = i11;
    }

    public static KeyStatusType forNumber(int i11) {
        if (i11 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i11 == 1) {
            return ENABLED;
        }
        if (i11 == 2) {
            return DISABLED;
        }
        if (i11 != 3) {
            return null;
        }
        return DESTROYED;
    }

    public static AbstractC11909w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC11909w.c internalGetVerifier() {
        return C11814b.f35805a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static KeyStatusType valueOf(int i11) {
        return forNumber(i11);
    }
}
