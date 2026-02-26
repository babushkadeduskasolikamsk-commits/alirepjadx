package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.a */
/* loaded from: classes.dex */
public final class C4758a {

    /* renamed from: a */
    public final String f17137a;

    /* renamed from: b */
    public final String f17138b;

    /* renamed from: c */
    public String f17139c;

    /* renamed from: d */
    public long f17140d;

    public C4758a(String actionType, String str) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.f17137a = actionType;
        this.f17138b = str;
    }

    /* renamed from: a */
    public final long m19907a() {
        return this.f17140d;
    }

    /* renamed from: b */
    public final String m19908b() {
        return this.f17139c;
    }

    /* renamed from: c */
    public final void m19909c(long j11) {
        this.f17140d = j11;
    }

    /* renamed from: d */
    public final void m19910d(String str) {
        this.f17139c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4758a)) {
            return false;
        }
        C4758a c4758a = (C4758a) obj;
        return Intrinsics.areEqual(this.f17137a, c4758a.f17137a) && Intrinsics.areEqual(this.f17138b, c4758a.f17138b);
    }

    public int hashCode() {
        int iHashCode = this.f17137a.hashCode() * 31;
        String str = this.f17138b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TrackedEvent(actionType=" + this.f17137a + ", pageName=" + this.f17138b + ")";
    }
}
