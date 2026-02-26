package com.yandex.mapkit.images;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;

/* loaded from: classes5.dex */
public interface ImageUrlProvider {
    @NonNull
    @AnyThread
    String formatUrl(@NonNull ImageDataDescriptor imageDataDescriptor);
}
