package com.yandex.mapkit.user_location;

import androidx.annotation.NonNull;
import com.yandex.mapkit.layers.ObjectEvent;

/* loaded from: classes5.dex */
public interface UserLocationAnchorChanged extends ObjectEvent {
    @NonNull
    UserLocationAnchorType getAnchorType();
}
