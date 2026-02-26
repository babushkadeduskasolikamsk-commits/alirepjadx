package androidx.camera.core.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class CameraMode {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* renamed from: a */
    public static String m3897a(int i11) {
        return i11 != 1 ? i11 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA";
    }
}
