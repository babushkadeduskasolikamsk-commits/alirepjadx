package com.google.api;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum ResourceDescriptor$History implements AbstractC12579v.a {
    HISTORY_UNSPECIFIED(0),
    ORIGINALLY_SINGLE_PATTERN(1),
    FUTURE_MULTI_PATTERN(2),
    UNRECOGNIZED(-1);

    public static final int FUTURE_MULTI_PATTERN_VALUE = 2;
    public static final int HISTORY_UNSPECIFIED_VALUE = 0;
    public static final int ORIGINALLY_SINGLE_PATTERN_VALUE = 1;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.api.ResourceDescriptor$History.a
    };
    private final int value;

    /* renamed from: com.google.api.ResourceDescriptor$History$b */
    public static final class C11236b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f34914a = new C11236b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return ResourceDescriptor$History.forNumber(i11) != null;
        }
    }

    ResourceDescriptor$History(int i11) {
        this.value = i11;
    }

    public static ResourceDescriptor$History forNumber(int i11) {
        if (i11 == 0) {
            return HISTORY_UNSPECIFIED;
        }
        if (i11 == 1) {
            return ORIGINALLY_SINGLE_PATTERN;
        }
        if (i11 != 2) {
            return null;
        }
        return FUTURE_MULTI_PATTERN;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C11236b.f34914a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static ResourceDescriptor$History valueOf(int i11) {
        return forNumber(i11);
    }
}
