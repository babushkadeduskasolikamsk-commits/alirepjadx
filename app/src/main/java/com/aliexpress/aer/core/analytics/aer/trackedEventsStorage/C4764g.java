package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.g */
/* loaded from: classes4.dex */
public final class C4764g {

    /* renamed from: a */
    public long f17150a;

    /* renamed from: b */
    public final long f17151b;

    /* renamed from: c */
    public final C4758a f17152c;

    public C4764g(long j11, long j12, C4758a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f17150a = j11;
        this.f17151b = j12;
        this.f17152c = event;
    }

    /* renamed from: a */
    public final C4758a m19919a() {
        return this.f17152c;
    }

    /* renamed from: b */
    public final long m19920b() {
        return this.f17150a;
    }

    /* renamed from: c */
    public final long m19921c() {
        return this.f17151b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4764g)) {
            return false;
        }
        C4764g c4764g = (C4764g) obj;
        return this.f17150a == c4764g.f17150a && this.f17151b == c4764g.f17151b && Intrinsics.areEqual(this.f17152c, c4764g.f17152c);
    }

    public int hashCode() {
        return (((AbstractC0051k.m126a(this.f17150a) * 31) + AbstractC0051k.m126a(this.f17151b)) * 31) + this.f17152c.hashCode();
    }

    public String toString() {
        return "TrackedEventEntity(id=" + this.f17150a + ", timestamp=" + this.f17151b + ", event=" + this.f17152c + ")";
    }
}
