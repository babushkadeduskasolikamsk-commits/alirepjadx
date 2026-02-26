package com.yandex.mapkit.location;

import androidx.annotation.NonNull;

/* loaded from: classes5.dex */
public interface LocationManager {
    void requestSingleUpdate(@NonNull LocationListener locationListener);

    void resume();

    void subscribeForLocationUpdates(double d11, long j11, double d12, boolean z11, @NonNull FilteringMode filteringMode, @NonNull LocationListener locationListener);

    void suspend();

    void unsubscribe(@NonNull LocationListener locationListener);
}
