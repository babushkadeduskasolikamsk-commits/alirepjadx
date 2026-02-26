package io.appmetrica.analytics.location.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.cache.SynchronizedDataCache;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.location.impl.m */
/* loaded from: classes6.dex */
public final class C16783m extends SynchronizedDataCache {

    /* renamed from: d */
    public static final long f48980d = 200;

    /* renamed from: e */
    public static final long f48981e = 50;

    /* renamed from: a */
    public final C16782l f48983a;

    /* renamed from: b */
    public static final long f48978b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c */
    public static final long f48979c = TimeUnit.MINUTES.toMillis(2);

    /* renamed from: f */
    public static final List<String> f48982f = Arrays.asList("gps", "network");

    public C16783m() {
        C16782l c16782l = new C16782l(f48979c);
        long j11 = f48978b;
        this(c16782l, j11, 2 * j11);
    }

    @Override // io.appmetrica.analytics.coreutils.internal.cache.DataCache
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean shouldUpdate(@NonNull Location location) {
        if (f48982f.contains(location.getProvider())) {
            return this.mCachedData.isEmpty() || this.mCachedData.shouldUpdateData() || m55653a(location, (Location) this.mCachedData.getData(), this.f48983a.f48977a, 200L);
        }
        return false;
    }

    public C16783m(C16782l c16782l, long j11, long j12) {
        super(j11, j12, "location");
        this.f48983a = c16782l;
    }

    /* renamed from: a */
    public static boolean m55653a(@Nullable Location location, @Nullable Location location2, long j11, long j12) {
        boolean zEquals;
        if (location2 == null) {
            return true;
        }
        if (location == null) {
            return false;
        }
        long time = location.getTime() - location2.getTime();
        boolean z11 = time > j11;
        boolean z12 = time < (-j11);
        boolean z13 = time > 0;
        if (z11) {
            return true;
        }
        if (z12) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z14 = accuracy > 0;
        boolean z15 = accuracy < 0;
        boolean z16 = ((long) accuracy) > j12;
        String provider = location.getProvider();
        String provider2 = location2.getProvider();
        if (provider == null) {
            zEquals = provider2 == null;
        } else {
            zEquals = provider.equals(provider2);
        }
        if (z15) {
            return true;
        }
        if (!z13 || z14) {
            return z13 && !z16 && zEquals;
        }
        return true;
    }
}
