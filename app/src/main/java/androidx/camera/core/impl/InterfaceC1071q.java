package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.utils.ExifData;

/* renamed from: androidx.camera.core.impl.q */
/* loaded from: classes3.dex */
public interface InterfaceC1071q {

    /* renamed from: androidx.camera.core.impl.q$a */
    public static final class a implements InterfaceC1071q {
        /* renamed from: k */
        public static InterfaceC1071q m4235k() {
            return new a();
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: a */
        public /* synthetic */ void mo3148a(ExifData.C1092b c1092b) {
            AbstractC1067p.m4231b(this, c1092b);
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: b */
        public C1082s2 mo3149b() {
            return C1082s2.m4267b();
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: c */
        public CameraCaptureMetaData$FlashState mo3150c() {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: d */
        public CameraCaptureMetaData$AwbMode mo3151d() {
            return CameraCaptureMetaData$AwbMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: e */
        public CaptureResult mo3152e() {
            return null;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: f */
        public CameraCaptureMetaData$AeMode mo3153f() {
            return CameraCaptureMetaData$AeMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: g */
        public CameraCaptureMetaData$AfState mo3154g() {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        public long getTimestamp() {
            return -1L;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: h */
        public CameraCaptureMetaData$AwbState mo3155h() {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: i */
        public CameraCaptureMetaData$AfMode mo3156i() {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.InterfaceC1071q
        /* renamed from: j */
        public CameraCaptureMetaData$AeState mo3157j() {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }
    }

    /* renamed from: a */
    void mo3148a(ExifData.C1092b c1092b);

    /* renamed from: b */
    C1082s2 mo3149b();

    /* renamed from: c */
    CameraCaptureMetaData$FlashState mo3150c();

    /* renamed from: d */
    CameraCaptureMetaData$AwbMode mo3151d();

    /* renamed from: e */
    CaptureResult mo3152e();

    /* renamed from: f */
    CameraCaptureMetaData$AeMode mo3153f();

    /* renamed from: g */
    CameraCaptureMetaData$AfState mo3154g();

    long getTimestamp();

    /* renamed from: h */
    CameraCaptureMetaData$AwbState mo3155h();

    /* renamed from: i */
    CameraCaptureMetaData$AfMode mo3156i();

    /* renamed from: j */
    CameraCaptureMetaData$AeState mo3157j();
}
