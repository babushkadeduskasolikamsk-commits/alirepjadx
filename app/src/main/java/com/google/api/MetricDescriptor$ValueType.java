package com.google.api;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum MetricDescriptor$ValueType implements AbstractC12579v.a {
    VALUE_TYPE_UNSPECIFIED(0),
    BOOL(1),
    INT64(2),
    DOUBLE(3),
    STRING(4),
    DISTRIBUTION(5),
    MONEY(6),
    UNRECOGNIZED(-1);

    public static final int BOOL_VALUE = 1;
    public static final int DISTRIBUTION_VALUE = 5;
    public static final int DOUBLE_VALUE = 3;
    public static final int INT64_VALUE = 2;
    public static final int MONEY_VALUE = 6;
    public static final int STRING_VALUE = 4;
    public static final int VALUE_TYPE_UNSPECIFIED_VALUE = 0;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.api.MetricDescriptor$ValueType.a
    };
    private final int value;

    /* renamed from: com.google.api.MetricDescriptor$ValueType$b */
    public static final class C11232b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f34912a = new C11232b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return MetricDescriptor$ValueType.forNumber(i11) != null;
        }
    }

    MetricDescriptor$ValueType(int i11) {
        this.value = i11;
    }

    public static MetricDescriptor$ValueType forNumber(int i11) {
        switch (i11) {
            case 0:
                return VALUE_TYPE_UNSPECIFIED;
            case 1:
                return BOOL;
            case 2:
                return INT64;
            case 3:
                return DOUBLE;
            case 4:
                return STRING;
            case 5:
                return DISTRIBUTION;
            case 6:
                return MONEY;
            default:
                return null;
        }
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C11232b.f34912a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static MetricDescriptor$ValueType valueOf(int i11) {
        return forNumber(i11);
    }
}
