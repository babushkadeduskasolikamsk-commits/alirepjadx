package com.aliexpress.aer.reviews.product.data;

import androidx.paging.AbstractC2394o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.aliexpress.aer.reviews.product.data.f */
/* loaded from: classes4.dex */
public final class C7274f {

    /* renamed from: a */
    public final long f22761a;

    /* renamed from: b */
    public final int f22762b;

    /* renamed from: c */
    public final String f22763c;

    /* renamed from: d */
    public final List f22764d;

    /* renamed from: e */
    public final boolean f22765e;

    public C7274f(long j11, int i11, String text, List images, boolean z11) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(images, "images");
        this.f22761a = j11;
        this.f22762b = i11;
        this.f22763c = text;
        this.f22764d = images;
        this.f22765e = z11;
    }

    /* renamed from: a */
    public final boolean m27630a() {
        return this.f22765e;
    }

    /* renamed from: b */
    public final int m27631b() {
        return this.f22762b;
    }

    /* renamed from: c */
    public final List m27632c() {
        return this.f22764d;
    }

    /* renamed from: d */
    public final long m27633d() {
        return this.f22761a;
    }

    /* renamed from: e */
    public final String m27634e() {
        return this.f22763c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7274f)) {
            return false;
        }
        C7274f c7274f = (C7274f) obj;
        return this.f22761a == c7274f.f22761a && this.f22762b == c7274f.f22762b && Intrinsics.areEqual(this.f22763c, c7274f.f22763c) && Intrinsics.areEqual(this.f22764d, c7274f.f22764d) && this.f22765e == c7274f.f22765e;
    }

    public int hashCode() {
        return (((((((AbstractC0051k.m126a(this.f22761a) * 31) + this.f22762b) * 31) + this.f22763c.hashCode()) * 31) + this.f22764d.hashCode()) * 31) + AbstractC2394o.m11299a(this.f22765e);
    }

    public String toString() {
        return "ReviewData(orderLineId=" + this.f22761a + ", grade=" + this.f22762b + ", text=" + this.f22763c + ", images=" + this.f22764d + ", anonymously=" + this.f22765e + ")";
    }
}
