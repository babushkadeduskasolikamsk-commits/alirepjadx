package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum DescriptorProtos$FileOptions$OptimizeMode implements AbstractC12579v.a {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);

    public static final int CODE_SIZE_VALUE = 2;
    public static final int LITE_RUNTIME_VALUE = 3;
    public static final int SPEED_VALUE = 1;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.protobuf.DescriptorProtos$FileOptions$OptimizeMode.a
    };
    private final int value;

    /* renamed from: com.google.protobuf.DescriptorProtos$FileOptions$OptimizeMode$b */
    public static final class C12496b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f37499a = new C12496b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return DescriptorProtos$FileOptions$OptimizeMode.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FileOptions$OptimizeMode(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FileOptions$OptimizeMode forNumber(int i11) {
        if (i11 == 1) {
            return SPEED;
        }
        if (i11 == 2) {
            return CODE_SIZE;
        }
        if (i11 != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12496b.f37499a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FileOptions$OptimizeMode valueOf(int i11) {
        return forNumber(i11);
    }
}
