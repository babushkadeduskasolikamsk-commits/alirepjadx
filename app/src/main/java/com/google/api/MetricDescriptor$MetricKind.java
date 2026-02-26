package com.google.api;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum MetricDescriptor$MetricKind implements AbstractC12579v.a {
    METRIC_KIND_UNSPECIFIED(0),
    GAUGE(1),
    DELTA(2),
    CUMULATIVE(3),
    UNRECOGNIZED(-1);

    public static final int CUMULATIVE_VALUE = 3;
    public static final int DELTA_VALUE = 2;
    public static final int GAUGE_VALUE = 1;
    public static final int METRIC_KIND_UNSPECIFIED_VALUE = 0;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.api.MetricDescriptor$MetricKind.a
    };
    private final int value;

    /* renamed from: com.google.api.MetricDescriptor$MetricKind$b */
    public static final class C11230b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f34911a = new C11230b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return MetricDescriptor$MetricKind.forNumber(i11) != null;
        }
    }

    MetricDescriptor$MetricKind(int i11) {
        this.value = i11;
    }

    public static MetricDescriptor$MetricKind forNumber(int i11) {
        if (i11 == 0) {
            return METRIC_KIND_UNSPECIFIED;
        }
        if (i11 == 1) {
            return GAUGE;
        }
        if (i11 == 2) {
            return DELTA;
        }
        if (i11 != 3) {
            return null;
        }
        return CUMULATIVE;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C11230b.f34911a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static MetricDescriptor$MetricKind valueOf(int i11) {
        return forNumber(i11);
    }
}
