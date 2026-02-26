package com.yandex.mapkit.map;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.mapkit.Animation;

/* loaded from: classes5.dex */
public interface MapObject {
    void addTapListener(@NonNull MapObjectTapListener mapObjectTapListener);

    @NonNull
    BaseMapObjectCollection getParent();

    @Nullable
    Object getUserData();

    float getZIndex();

    boolean isDraggable();

    boolean isValid();

    boolean isVisible();

    void removeTapListener(@NonNull MapObjectTapListener mapObjectTapListener);

    void setDragListener(@Nullable MapObjectDragListener mapObjectDragListener);

    void setDraggable(boolean z11);

    void setUserData(@Nullable Object obj);

    void setVisible(boolean z11);

    void setVisible(boolean z11, @NonNull Animation animation, @Nullable Callback callback);

    void setZIndex(float f11);
}
