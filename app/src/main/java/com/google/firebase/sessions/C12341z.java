package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.z */
/* loaded from: classes5.dex */
public final class C12341z {

    /* renamed from: a */
    public final EventType f37106a;

    /* renamed from: b */
    public final C12299f0 f37107b;

    /* renamed from: c */
    public final C12290b f37108c;

    public C12341z(EventType eventType, C12299f0 sessionData, C12290b applicationInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.f37106a = eventType;
        this.f37107b = sessionData;
        this.f37108c = applicationInfo;
    }

    /* renamed from: a */
    public final C12290b m44564a() {
        return this.f37108c;
    }

    /* renamed from: b */
    public final EventType m44565b() {
        return this.f37106a;
    }

    /* renamed from: c */
    public final C12299f0 m44566c() {
        return this.f37107b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12341z)) {
            return false;
        }
        C12341z c12341z = (C12341z) obj;
        return this.f37106a == c12341z.f37106a && Intrinsics.areEqual(this.f37107b, c12341z.f37107b) && Intrinsics.areEqual(this.f37108c, c12341z.f37108c);
    }

    public int hashCode() {
        return (((this.f37106a.hashCode() * 31) + this.f37107b.hashCode()) * 31) + this.f37108c.hashCode();
    }

    public String toString() {
        return "SessionEvent(eventType=" + this.f37106a + ", sessionData=" + this.f37107b + ", applicationInfo=" + this.f37108c + ')';
    }
}
