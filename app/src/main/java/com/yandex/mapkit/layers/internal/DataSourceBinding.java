package com.yandex.mapkit.layers.internal;

import androidx.annotation.NonNull;
import com.yandex.mapkit.layers.DataSource;
import com.yandex.runtime.NativeObject;

/* loaded from: classes5.dex */
public class DataSourceBinding implements DataSource {
    private final NativeObject nativeObject;

    public DataSourceBinding(NativeObject nativeObject) {
        this.nativeObject = nativeObject;
    }

    @Override // com.yandex.mapkit.layers.DataSource
    @NonNull
    public native String getId();

    @Override // com.yandex.mapkit.layers.DataSource
    public native void invalidate(@NonNull String str);

    @Override // com.yandex.mapkit.layers.DataSource
    public native boolean isValid();
}
