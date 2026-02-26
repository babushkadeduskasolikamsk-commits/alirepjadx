package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.google.firebase.sessions.f0 */
/* loaded from: classes5.dex */
public final class C12299f0 {

    /* renamed from: a */
    public final String f37022a;

    /* renamed from: b */
    public final String f37023b;

    /* renamed from: c */
    public final int f37024c;

    /* renamed from: d */
    public final long f37025d;

    /* renamed from: e */
    public final C12296e f37026e;

    /* renamed from: f */
    public final String f37027f;

    /* renamed from: g */
    public final String f37028g;

    public C12299f0(String sessionId, String firstSessionId, int i11, long j11, C12296e dataCollectionStatus, String firebaseInstallationId, String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f37022a = sessionId;
        this.f37023b = firstSessionId;
        this.f37024c = i11;
        this.f37025d = j11;
        this.f37026e = dataCollectionStatus;
        this.f37027f = firebaseInstallationId;
        this.f37028g = firebaseAuthenticationToken;
    }

    /* renamed from: a */
    public final C12296e m44451a() {
        return this.f37026e;
    }

    /* renamed from: b */
    public final long m44452b() {
        return this.f37025d;
    }

    /* renamed from: c */
    public final String m44453c() {
        return this.f37028g;
    }

    /* renamed from: d */
    public final String m44454d() {
        return this.f37027f;
    }

    /* renamed from: e */
    public final String m44455e() {
        return this.f37023b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12299f0)) {
            return false;
        }
        C12299f0 c12299f0 = (C12299f0) obj;
        return Intrinsics.areEqual(this.f37022a, c12299f0.f37022a) && Intrinsics.areEqual(this.f37023b, c12299f0.f37023b) && this.f37024c == c12299f0.f37024c && this.f37025d == c12299f0.f37025d && Intrinsics.areEqual(this.f37026e, c12299f0.f37026e) && Intrinsics.areEqual(this.f37027f, c12299f0.f37027f) && Intrinsics.areEqual(this.f37028g, c12299f0.f37028g);
    }

    /* renamed from: f */
    public final String m44456f() {
        return this.f37022a;
    }

    /* renamed from: g */
    public final int m44457g() {
        return this.f37024c;
    }

    public int hashCode() {
        return (((((((((((this.f37022a.hashCode() * 31) + this.f37023b.hashCode()) * 31) + this.f37024c) * 31) + AbstractC0051k.m126a(this.f37025d)) * 31) + this.f37026e.hashCode()) * 31) + this.f37027f.hashCode()) * 31) + this.f37028g.hashCode();
    }

    public String toString() {
        return "SessionInfo(sessionId=" + this.f37022a + ", firstSessionId=" + this.f37023b + ", sessionIndex=" + this.f37024c + ", eventTimestampUs=" + this.f37025d + ", dataCollectionStatus=" + this.f37026e + ", firebaseInstallationId=" + this.f37027f + ", firebaseAuthenticationToken=" + this.f37028g + ')';
    }
}
