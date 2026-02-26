package com.yandex.pay.core.network.polling;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;

/* renamed from: com.yandex.pay.core.network.polling.a */
/* loaded from: classes4.dex */
public final class C13679a {

    /* renamed from: a */
    public final long f40773a;

    /* renamed from: b */
    public final long f40774b;

    public /* synthetic */ C13679a(long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12);
    }

    /* renamed from: a */
    public final long m48645a() {
        return this.f40773a;
    }

    /* renamed from: b */
    public final long m48646b() {
        return this.f40774b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13679a)) {
            return false;
        }
        C13679a c13679a = (C13679a) obj;
        return Duration.m75661equalsimpl0(this.f40773a, c13679a.f40773a) && Duration.m75661equalsimpl0(this.f40774b, c13679a.f40774b);
    }

    public int hashCode() {
        return (Duration.m75677hashCodeimpl(this.f40773a) * 31) + Duration.m75677hashCodeimpl(this.f40774b);
    }

    public String toString() {
        return "PollingOptions(nextInterval=" + Duration.m75696toStringimpl(this.f40773a) + ", timeout=" + Duration.m75696toStringimpl(this.f40774b) + ")";
    }

    public C13679a(long j11, long j12) {
        this.f40773a = j11;
        this.f40774b = j12;
    }
}
