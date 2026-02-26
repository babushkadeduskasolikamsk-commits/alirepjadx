package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum DescriptorProtos$MethodOptions$IdempotencyLevel implements AbstractC12579v.a {
    IDEMPOTENCY_UNKNOWN(0),
    NO_SIDE_EFFECTS(1),
    IDEMPOTENT(2);

    public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
    public static final int IDEMPOTENT_VALUE = 2;
    public static final int NO_SIDE_EFFECTS_VALUE = 1;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.protobuf.DescriptorProtos$MethodOptions$IdempotencyLevel.a
    };
    private final int value;

    /* renamed from: com.google.protobuf.DescriptorProtos$MethodOptions$IdempotencyLevel$b */
    public static final class C12498b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f37500a = new C12498b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return DescriptorProtos$MethodOptions$IdempotencyLevel.forNumber(i11) != null;
        }
    }

    DescriptorProtos$MethodOptions$IdempotencyLevel(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$MethodOptions$IdempotencyLevel forNumber(int i11) {
        if (i11 == 0) {
            return IDEMPOTENCY_UNKNOWN;
        }
        if (i11 == 1) {
            return NO_SIDE_EFFECTS;
        }
        if (i11 != 2) {
            return null;
        }
        return IDEMPOTENT;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12498b.f37500a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$MethodOptions$IdempotencyLevel valueOf(int i11) {
        return forNumber(i11);
    }
}
