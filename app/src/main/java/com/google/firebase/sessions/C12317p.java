package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.p */
/* loaded from: classes5.dex */
public final class C12317p {

    /* renamed from: a */
    public final String f37045a;

    public C12317p(String str) {
        this.f37045a = str;
    }

    /* renamed from: a */
    public final String m44488a() {
        return this.f37045a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12317p) && Intrinsics.areEqual(this.f37045a, ((C12317p) obj).f37045a);
    }

    public int hashCode() {
        String str = this.f37045a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "FirebaseSessionsData(sessionId=" + this.f37045a + ')';
    }
}
