package com.yandex.runtime;

import androidx.annotation.NonNull;
import java.util.Map;

/* loaded from: classes4.dex */
public class RuntimeBase {
    @NonNull
    public static native String getVersion();

    public static native void setPreinitializationOptions(@NonNull Map<String, String> map);
}
