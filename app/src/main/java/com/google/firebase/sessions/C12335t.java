package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.t */
/* loaded from: classes5.dex */
public final class C12335t {

    /* renamed from: a */
    public final String f37089a;

    /* renamed from: b */
    public final int f37090b;

    /* renamed from: c */
    public final int f37091c;

    /* renamed from: d */
    public final boolean f37092d;

    public C12335t(String processName, int i11, int i12, boolean z11) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.f37089a = processName;
        this.f37090b = i11;
        this.f37091c = i12;
        this.f37092d = z11;
    }

    /* renamed from: a */
    public final int m44545a() {
        return this.f37091c;
    }

    /* renamed from: b */
    public final int m44546b() {
        return this.f37090b;
    }

    /* renamed from: c */
    public final String m44547c() {
        return this.f37089a;
    }

    /* renamed from: d */
    public final boolean m44548d() {
        return this.f37092d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12335t)) {
            return false;
        }
        C12335t c12335t = (C12335t) obj;
        return Intrinsics.areEqual(this.f37089a, c12335t.f37089a) && this.f37090b == c12335t.f37090b && this.f37091c == c12335t.f37091c && this.f37092d == c12335t.f37092d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((this.f37089a.hashCode() * 31) + this.f37090b) * 31) + this.f37091c) * 31;
        boolean z11 = this.f37092d;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        return iHashCode + i11;
    }

    public String toString() {
        return "ProcessDetails(processName=" + this.f37089a + ", pid=" + this.f37090b + ", importance=" + this.f37091c + ", isDefaultProcess=" + this.f37092d + ')';
    }
}
