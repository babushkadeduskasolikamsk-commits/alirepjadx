package com.yandex.mapkit.offline_cache;

import androidx.annotation.UiThread;

/* loaded from: classes5.dex */
public interface RegionListener {
    @UiThread
    void onRegionProgress(int i11);

    @UiThread
    void onRegionStateChanged(int i11);
}
