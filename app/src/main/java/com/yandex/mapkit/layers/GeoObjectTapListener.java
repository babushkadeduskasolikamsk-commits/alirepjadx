package com.yandex.mapkit.layers;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;

/* loaded from: classes5.dex */
public interface GeoObjectTapListener {
    @UiThread
    boolean onObjectTap(@NonNull GeoObjectTapEvent geoObjectTapEvent);
}
