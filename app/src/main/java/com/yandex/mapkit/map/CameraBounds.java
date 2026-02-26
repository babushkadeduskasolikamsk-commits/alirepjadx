package com.yandex.mapkit.map;

import androidx.annotation.Nullable;
import com.yandex.mapkit.geometry.BoundingBox;

/* loaded from: classes5.dex */
public interface CameraBounds {
    @Nullable
    BoundingBox getLatLngBounds();

    float getMaxZoom();

    float getMinZoom();

    boolean isValid();

    void resetMinMaxZoomPreference();

    void setLatLngBounds(@Nullable BoundingBox boundingBox);

    void setMaxZoomPreference(float f11);

    void setMinZoomPreference(float f11);
}
