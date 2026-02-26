package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class ImageCaptureException extends Exception {
    private final int mImageCaptureError;

    public ImageCaptureException(int i11, @NonNull String str, @Nullable Throwable th2) {
        super(str, th2);
        this.mImageCaptureError = i11;
    }

    public int getImageCaptureError() {
        return this.mImageCaptureError;
    }
}
