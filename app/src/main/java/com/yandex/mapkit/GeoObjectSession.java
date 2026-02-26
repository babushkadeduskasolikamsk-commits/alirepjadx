package com.yandex.mapkit;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.yandex.runtime.Error;

/* loaded from: classes5.dex */
public interface GeoObjectSession {

    public interface GeoObjectListener {
        @UiThread
        void onGeoObjectError(@NonNull Error error);

        @UiThread
        void onGeoObjectResult(@NonNull GeoObject geoObject);
    }

    void cancel();

    void retry(@NonNull GeoObjectListener geoObjectListener);
}
