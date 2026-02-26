package com.yandex.mapkit.map;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.yandex.mapkit.geometry.Point;

/* loaded from: classes5.dex */
public interface InputListener {
    @UiThread
    void onMapLongTap(@NonNull Map map, @NonNull Point point);

    @UiThread
    void onMapTap(@NonNull Map map, @NonNull Point point);
}
