package com.yandex.mapkit.geometry.geo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.geometry.PolylinePosition;

/* loaded from: classes5.dex */
public interface PolylineIndex {

    public enum Priority {
        CLOSEST_TO_RAW_POINT,
        CLOSEST_TO_START
    }

    @Nullable
    PolylinePosition closestPolylinePosition(@NonNull Point point, @NonNull PolylinePosition polylinePosition, @NonNull PolylinePosition polylinePosition2, double d11);

    @Nullable
    PolylinePosition closestPolylinePosition(@NonNull Point point, @NonNull Priority priority, double d11);
}
