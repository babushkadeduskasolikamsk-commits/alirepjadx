package com.alibaba.aliexpress.featuremanager;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.alibaba.aliexpress.featuremanager.h */
/* loaded from: classes3.dex */
public final class C4053h {

    /* renamed from: a */
    public int f13776a;

    /* renamed from: b */
    public int f13777b;

    /* renamed from: c */
    public int f13778c;

    /* renamed from: d */
    public int f13779d;

    /* renamed from: e */
    public long f13780e;

    /* renamed from: f */
    public long f13781f;

    /* renamed from: g */
    public long f13782g;

    /* renamed from: h */
    public long f13783h;

    /* renamed from: i */
    public long f13784i;

    /* renamed from: j */
    public long f13785j;

    /* renamed from: k */
    public final String f13786k;

    /* renamed from: m */
    public static final a f13775m = new a(null);

    /* renamed from: l */
    public static final List f13774l = CollectionsKt.listOf((Object[]) new Integer[]{0, 200, 500, 1024, 3072, 5120, 7168, 10240, 51200});

    /* renamed from: com.alibaba.aliexpress.featuremanager.h$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final int m16961a(long j11) {
            if (j11 <= 0) {
                return -1;
            }
            int iBinarySearch$default = CollectionsKt.binarySearch$default(C4053h.f13774l, Integer.valueOf((int) (j11 >>> 10)), 0, 0, 6, (Object) null);
            return iBinarySearch$default >= 0 ? iBinarySearch$default : Math.max((-(iBinarySearch$default + 1)) - 1, 0);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C4053h(String splits) {
        Intrinsics.checkParameterIsNotNull(splits, "splits");
        this.f13786k = splits;
        this.f13779d = -1;
        this.f13780e = -1L;
        this.f13781f = -1L;
        this.f13782g = -1L;
        this.f13783h = -1L;
        this.f13784i = -1L;
        this.f13785j = -1L;
    }

    /* renamed from: b */
    public final long m16940b() {
        return this.f13784i;
    }

    /* renamed from: c */
    public final long m16941c() {
        return this.f13785j;
    }

    /* renamed from: d */
    public final long m16942d() {
        return this.f13780e;
    }

    /* renamed from: e */
    public final int m16943e() {
        return this.f13777b;
    }

    /* renamed from: f */
    public final long m16944f() {
        return this.f13783h;
    }

    /* renamed from: g */
    public final int m16945g() {
        return this.f13778c;
    }

    /* renamed from: h */
    public final int m16946h() {
        return this.f13779d;
    }

    /* renamed from: i */
    public final String m16947i() {
        return this.f13786k;
    }

    /* renamed from: j */
    public final long m16948j() {
        return this.f13782g;
    }

    /* renamed from: k */
    public final int m16949k() {
        return this.f13776a;
    }

    /* renamed from: l */
    public final long m16950l() {
        return this.f13781f;
    }

    /* renamed from: m */
    public final void m16951m() {
        this.f13776a = 0;
        this.f13777b = 0;
        this.f13778c = 0;
        this.f13779d = -1;
        this.f13780e = -1L;
        m16960v(-1L);
        this.f13782g = -1L;
        this.f13783h = -1L;
        this.f13784i = -1L;
        this.f13785j = -1L;
    }

    /* renamed from: n */
    public final void m16952n(long j11) {
        this.f13784i = j11;
    }

    /* renamed from: o */
    public final void m16953o(long j11) {
        this.f13785j = j11;
    }

    /* renamed from: p */
    public final void m16954p(long j11) {
        this.f13780e = j11;
    }

    /* renamed from: q */
    public final void m16955q(int i11) {
        this.f13777b = i11;
    }

    /* renamed from: r */
    public final void m16956r(long j11) {
        this.f13783h = j11;
    }

    /* renamed from: s */
    public final void m16957s(int i11) {
        this.f13778c = i11;
    }

    /* renamed from: t */
    public final void m16958t(long j11) {
        this.f13782g = j11;
    }

    /* renamed from: u */
    public final void m16959u(int i11) {
        this.f13776a = i11;
    }

    /* renamed from: v */
    public final void m16960v(long j11) {
        if (this.f13781f != j11) {
            this.f13781f = j11;
            this.f13779d = f13775m.m16961a(j11);
        }
    }
}
