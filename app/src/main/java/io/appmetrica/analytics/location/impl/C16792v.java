package io.appmetrica.analytics.location.impl;

import android.location.Location;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: io.appmetrica.analytics.location.impl.v */
/* loaded from: classes6.dex */
public final class C16792v {

    /* renamed from: a */
    public LocationFilter f48997a;

    /* renamed from: d */
    public Location f49000d;

    /* renamed from: e */
    public long f49001e;

    /* renamed from: c */
    public final CopyOnWriteArrayList f48999c = new CopyOnWriteArrayList();

    /* renamed from: b */
    public final TimePassedChecker f48998b = new TimePassedChecker();

    public C16792v(LocationFilter locationFilter) {
        this.f48997a = locationFilter;
    }
}
