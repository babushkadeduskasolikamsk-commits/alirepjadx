package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.InterfaceFutureC11769o;

/* loaded from: classes3.dex */
public interface CameraControl {

    public static final class OperationCanceledException extends Exception {
        @RestrictTo
        public OperationCanceledException(@NonNull String str) {
            super(str);
        }

        @RestrictTo
        public OperationCanceledException(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    /* renamed from: c */
    InterfaceFutureC11769o mo3324c(float f11);

    /* renamed from: e */
    InterfaceFutureC11769o mo3328e(float f11);

    /* renamed from: h */
    InterfaceFutureC11769o mo3334h(boolean z11);

    /* renamed from: j */
    InterfaceFutureC11769o mo3338j(FocusMeteringAction focusMeteringAction);
}
