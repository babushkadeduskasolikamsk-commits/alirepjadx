package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.CacheArguments;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.location.impl.i */
/* loaded from: classes6.dex */
public final class C16779i {

    /* renamed from: a */
    public final LocationFilter f48964a;

    /* renamed from: b */
    public final CacheArguments f48965b;

    public C16779i(LocationFilter locationFilter, CacheArguments cacheArguments) {
        this.f48964a = locationFilter;
        this.f48965b = cacheArguments;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C16779i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.location.impl.LocationConfig");
        }
        C16779i c16779i = (C16779i) obj;
        return Intrinsics.areEqual(this.f48964a, c16779i.f48964a) && Intrinsics.areEqual(this.f48965b, c16779i.f48965b);
    }

    public final int hashCode() {
        return this.f48965b.hashCode() + (this.f48964a.hashCode() * 31);
    }

    public final String toString() {
        return "LocationConfig(locationFilter=" + this.f48964a + ", cacheArguments=" + this.f48965b + ')';
    }

    public /* synthetic */ C16779i() {
        this(new LocationFilter(0L, 0.0f, 3, null), new CacheArguments(0L, 0L, 3, null));
    }
}
