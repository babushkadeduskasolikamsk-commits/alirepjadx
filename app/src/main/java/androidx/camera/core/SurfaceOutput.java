package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraInternal;
import androidx.core.util.InterfaceC1607b;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public interface SurfaceOutput extends Closeable {

    public static abstract class Event {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface EventCode {
        }

        /* renamed from: c */
        public static Event m3684c(int i11, SurfaceOutput surfaceOutput) {
            return new C0987i(i11, surfaceOutput);
        }

        /* renamed from: a */
        public abstract int mo3685a();

        /* renamed from: b */
        public abstract SurfaceOutput mo3686b();
    }

    /* renamed from: androidx.camera.core.SurfaceOutput$a */
    public static abstract class AbstractC0947a {
        /* renamed from: f */
        public static AbstractC0947a m3687f(Size size, Rect rect, CameraInternal cameraInternal, int i11, boolean z11) {
            return new C0984h(size, rect, cameraInternal, i11, z11);
        }

        /* renamed from: a */
        public abstract CameraInternal mo3688a();

        /* renamed from: b */
        public abstract Rect mo3689b();

        /* renamed from: c */
        public abstract Size mo3690c();

        /* renamed from: d */
        public abstract boolean mo3691d();

        /* renamed from: e */
        public abstract int mo3692e();
    }

    /* renamed from: C */
    void mo3681C(float[] fArr, float[] fArr2, boolean z11);

    /* renamed from: U0 */
    void mo3682U0(float[] fArr, float[] fArr2);

    /* renamed from: V0 */
    Surface mo3683V0(Executor executor, InterfaceC1607b interfaceC1607b);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getFormat();

    Size getSize();
}
