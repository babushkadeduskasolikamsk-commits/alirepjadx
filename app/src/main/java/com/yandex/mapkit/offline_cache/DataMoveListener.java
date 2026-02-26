package com.yandex.mapkit.offline_cache;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.yandex.runtime.Error;

/* loaded from: classes5.dex */
public interface DataMoveListener {
    @UiThread
    void onDataMoveCompleted();

    @UiThread
    void onDataMoveError(@NonNull Error error);

    @UiThread
    void onDataMoveProgress(int i11);
}
