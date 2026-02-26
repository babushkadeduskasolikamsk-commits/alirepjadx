package com.google.api;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum LabelDescriptor$ValueType implements AbstractC12579v.a {
    STRING(0),
    BOOL(1),
    INT64(2),
    UNRECOGNIZED(-1);

    public static final int BOOL_VALUE = 1;
    public static final int INT64_VALUE = 2;
    public static final int STRING_VALUE = 0;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.api.LabelDescriptor$ValueType.a
    };
    private final int value;

    /* renamed from: com.google.api.LabelDescriptor$ValueType$b */
    public static final class C11226b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f34908a = new C11226b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return LabelDescriptor$ValueType.forNumber(i11) != null;
        }
    }

    LabelDescriptor$ValueType(int i11) {
        this.value = i11;
    }

    public static LabelDescriptor$ValueType forNumber(int i11) {
        if (i11 == 0) {
            return STRING;
        }
        if (i11 == 1) {
            return BOOL;
        }
        if (i11 != 2) {
            return null;
        }
        return INT64;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C11226b.f34908a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static LabelDescriptor$ValueType valueOf(int i11) {
        return forNumber(i11);
    }
}
