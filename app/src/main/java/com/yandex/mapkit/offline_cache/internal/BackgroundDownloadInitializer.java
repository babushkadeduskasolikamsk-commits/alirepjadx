package com.yandex.mapkit.offline_cache.internal;

import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public interface BackgroundDownloadInitializer {
    void initializeMapkit();

    void setListener(@Nullable BackgroundWorkerListener backgroundWorkerListener);
}
