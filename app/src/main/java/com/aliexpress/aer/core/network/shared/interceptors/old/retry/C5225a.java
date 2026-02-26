package com.aliexpress.aer.core.network.shared.interceptors.old.retry;

import com.alibaba.wireless.security.SecExceptionCode;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p780yg.AbstractC23211a;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.old.retry.a */
/* loaded from: classes.dex */
public final class C5225a {

    /* renamed from: f */
    public static final a f18114f = new a(null);

    /* renamed from: g */
    public static final C5225a f18115g = new C5225a(3, 1000, SecExceptionCode.SEC_ERROR_ORANGE, 2.0d, CollectionsKt.listOf((Object[]) new Integer[]{400, 401, 429}));

    /* renamed from: a */
    public final int f18116a;

    /* renamed from: b */
    public final int f18117b;

    /* renamed from: c */
    public final int f18118c;

    /* renamed from: d */
    public final double f18119d;

    /* renamed from: e */
    public final List f18120e;

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.old.retry.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C5225a m21332a() {
            return C5225a.f18115g;
        }

        public a() {
        }
    }

    public C5225a(int i11, int i12, int i13, double d11, List ignoredHttpCodes) {
        Intrinsics.checkNotNullParameter(ignoredHttpCodes, "ignoredHttpCodes");
        this.f18116a = i11;
        this.f18117b = i12;
        this.f18118c = i13;
        this.f18119d = d11;
        this.f18120e = ignoredHttpCodes;
    }

    /* renamed from: b */
    public final int m21327b() {
        return this.f18116a;
    }

    /* renamed from: c */
    public final double m21328c() {
        return this.f18119d;
    }

    /* renamed from: d */
    public final List m21329d() {
        return this.f18120e;
    }

    /* renamed from: e */
    public final int m21330e() {
        return this.f18118c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5225a)) {
            return false;
        }
        C5225a c5225a = (C5225a) obj;
        return this.f18116a == c5225a.f18116a && this.f18117b == c5225a.f18117b && this.f18118c == c5225a.f18118c && Double.compare(this.f18119d, c5225a.f18119d) == 0 && Intrinsics.areEqual(this.f18120e, c5225a.f18120e);
    }

    /* renamed from: f */
    public final int m21331f() {
        return this.f18117b;
    }

    public int hashCode() {
        return (((((((this.f18116a * 31) + this.f18117b) * 31) + this.f18118c) * 31) + AbstractC23211a.m73543a(this.f18119d)) * 31) + this.f18120e.hashCode();
    }

    public String toString() {
        return "RetryPolicy(count=" + this.f18116a + ", minDelay=" + this.f18117b + ", maxDelay=" + this.f18118c + ", delayRaiseFactor=" + this.f18119d + ", ignoredHttpCodes=" + this.f18120e + ")";
    }
}
