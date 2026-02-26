package androidx.camera.core;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class InitializationException extends Exception {
    public InitializationException(@Nullable String str) {
        super(str);
    }

    public InitializationException(@Nullable String str, @Nullable Throwable th2) {
        super(str, th2);
    }

    public InitializationException(@Nullable Throwable th2) {
        super(th2);
    }
}
