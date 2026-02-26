package com.yandex.mapkit.map;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.yandex.mapkit.geometry.Point;

/* loaded from: classes5.dex */
public interface MapObjectDragListener {
    @UiThread
    void onMapObjectDrag(@NonNull MapObject mapObject, @NonNull Point point);

    @UiThread
    void onMapObjectDragEnd(@NonNull MapObject mapObject);

    @UiThread
    void onMapObjectDragStart(@NonNull MapObject mapObject);
}
