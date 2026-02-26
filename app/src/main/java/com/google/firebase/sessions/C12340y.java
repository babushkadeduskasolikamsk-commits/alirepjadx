package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.google.firebase.sessions.y */
/* loaded from: classes5.dex */
public final class C12340y {

    /* renamed from: a */
    public final String f37102a;

    /* renamed from: b */
    public final String f37103b;

    /* renamed from: c */
    public final int f37104c;

    /* renamed from: d */
    public final long f37105d;

    public C12340y(String sessionId, String firstSessionId, int i11, long j11) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        this.f37102a = sessionId;
        this.f37103b = firstSessionId;
        this.f37104c = i11;
        this.f37105d = j11;
    }

    /* renamed from: a */
    public final String m44560a() {
        return this.f37103b;
    }

    /* renamed from: b */
    public final String m44561b() {
        return this.f37102a;
    }

    /* renamed from: c */
    public final int m44562c() {
        return this.f37104c;
    }

    /* renamed from: d */
    public final long m44563d() {
        return this.f37105d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12340y)) {
            return false;
        }
        C12340y c12340y = (C12340y) obj;
        return Intrinsics.areEqual(this.f37102a, c12340y.f37102a) && Intrinsics.areEqual(this.f37103b, c12340y.f37103b) && this.f37104c == c12340y.f37104c && this.f37105d == c12340y.f37105d;
    }

    public int hashCode() {
        return (((((this.f37102a.hashCode() * 31) + this.f37103b.hashCode()) * 31) + this.f37104c) * 31) + AbstractC0051k.m126a(this.f37105d);
    }

    public String toString() {
        return "SessionDetails(sessionId=" + this.f37102a + ", firstSessionId=" + this.f37103b + ", sessionIndex=" + this.f37104c + ", sessionStartTimestampUs=" + this.f37105d + ')';
    }
}
