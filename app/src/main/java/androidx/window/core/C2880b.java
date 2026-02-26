package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.core.b */
/* loaded from: classes3.dex */
public final class C2880b {

    /* renamed from: a */
    public final int f10445a;

    /* renamed from: b */
    public final int f10446b;

    /* renamed from: c */
    public final int f10447c;

    /* renamed from: d */
    public final int f10448d;

    public C2880b(int i11, int i12, int i13, int i14) {
        this.f10445a = i11;
        this.f10446b = i12;
        this.f10447c = i13;
        this.f10448d = i14;
    }

    /* renamed from: a */
    public final int m13585a() {
        return this.f10448d - this.f10446b;
    }

    /* renamed from: b */
    public final int m13586b() {
        return this.f10445a;
    }

    /* renamed from: c */
    public final int m13587c() {
        return this.f10446b;
    }

    /* renamed from: d */
    public final int m13588d() {
        return this.f10447c - this.f10445a;
    }

    /* renamed from: e */
    public final boolean m13589e() {
        return m13585a() == 0 && m13588d() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2880b.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        C2880b c2880b = (C2880b) obj;
        return this.f10445a == c2880b.f10445a && this.f10446b == c2880b.f10446b && this.f10447c == c2880b.f10447c && this.f10448d == c2880b.f10448d;
    }

    /* renamed from: f */
    public final Rect m13590f() {
        return new Rect(this.f10445a, this.f10446b, this.f10447c, this.f10448d);
    }

    public int hashCode() {
        return (((((this.f10445a * 31) + this.f10446b) * 31) + this.f10447c) * 31) + this.f10448d;
    }

    public String toString() {
        return ((Object) C2880b.class.getSimpleName()) + " { [" + this.f10445a + ',' + this.f10446b + ',' + this.f10447c + ',' + this.f10448d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2880b(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }
}
