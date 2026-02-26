package com.yandex.mapkit.road_events;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.yandex.mapkit.GeoObject;
import com.yandex.runtime.Error;

/* loaded from: classes5.dex */
public interface EventInfoSession {

    public interface EventInfoListener {
        @UiThread
        void onEventInfoError(@NonNull Error error);

        @UiThread
        void onEventInfoReceived(@NonNull GeoObject geoObject);
    }

    void cancel();

    void retry(@NonNull EventInfoListener eventInfoListener);
}
