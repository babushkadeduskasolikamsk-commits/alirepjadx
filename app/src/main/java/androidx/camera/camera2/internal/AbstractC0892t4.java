package androidx.camera.camera2.internal;

import androidx.camera.core.impl.UseCaseConfigFactory;

/* renamed from: androidx.camera.camera2.internal.t4 */
/* loaded from: classes3.dex */
public abstract class AbstractC0892t4 {

    /* renamed from: androidx.camera.camera2.internal.t4$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3120a;

        static {
            int[] iArr = new int[UseCaseConfigFactory.CaptureType.values().length];
            f3120a = iArr;
            try {
                iArr[UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3120a[UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3120a[UseCaseConfigFactory.CaptureType.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3120a[UseCaseConfigFactory.CaptureType.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3120a[UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static int m3280a(UseCaseConfigFactory.CaptureType captureType, int i11) {
        int i12 = a.f3120a[captureType.ordinal()];
        return i12 != 1 ? i12 != 2 ? 1 : 3 : i11 == 2 ? 5 : 2;
    }

    /* renamed from: b */
    public static int m3281b(UseCaseConfigFactory.CaptureType captureType, int i11) {
        int i12 = a.f3120a[captureType.ordinal()];
        return i12 != 1 ? i12 != 2 ? 1 : 3 : i11 == 2 ? 5 : 1;
    }
}
