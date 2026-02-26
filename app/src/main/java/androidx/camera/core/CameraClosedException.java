package androidx.camera.core;

import androidx.annotation.RestrictTo;

/* loaded from: classes3.dex */
final class CameraClosedException extends RuntimeException {
    @RestrictTo
    public CameraClosedException(String str, Throwable th2) {
        super(str, th2);
    }

    @RestrictTo
    public CameraClosedException(String str) {
        super(str);
    }
}
