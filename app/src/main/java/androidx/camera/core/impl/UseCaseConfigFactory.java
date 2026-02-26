package androidx.camera.core.impl;

import android.content.Context;

/* loaded from: classes3.dex */
public interface UseCaseConfigFactory {

    /* renamed from: a */
    public static final UseCaseConfigFactory f3613a = new C1004a();

    public enum CaptureType {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* renamed from: androidx.camera.core.impl.UseCaseConfigFactory$a */
    public class C1004a implements UseCaseConfigFactory {
        @Override // androidx.camera.core.impl.UseCaseConfigFactory
        /* renamed from: a */
        public Config mo3158a(CaptureType captureType, int i11) {
            return null;
        }
    }

    /* renamed from: androidx.camera.core.impl.UseCaseConfigFactory$b */
    public interface InterfaceC1005b {
        /* renamed from: a */
        UseCaseConfigFactory mo4036a(Context context);
    }

    /* renamed from: a */
    Config mo3158a(CaptureType captureType, int i11);
}
