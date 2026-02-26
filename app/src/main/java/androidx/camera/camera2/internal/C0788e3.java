package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.C0804g5;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.e3 */
/* loaded from: classes3.dex */
public final class C0788e3 implements C0804g5.b {

    /* renamed from: a */
    public final C0776z f2857a;

    /* renamed from: c */
    public CallbackToFutureAdapter.C1421a f2859c;

    /* renamed from: b */
    public Rect f2858b = null;

    /* renamed from: d */
    public Rect f2860d = null;

    public C0788e3(C0776z c0776z) {
        this.f2857a = c0776z;
    }

    /* renamed from: f */
    public static Rect m3043f(Rect rect, float f11) {
        float fWidth = rect.width() / f11;
        float fHeight = rect.height() / f11;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: a */
    public void mo2740a(TotalCaptureResult totalCaptureResult) {
        if (this.f2859c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f2860d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f2859c.m5632c(null);
            this.f2859c = null;
            this.f2860d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: b */
    public void mo2741b(float f11, CallbackToFutureAdapter.C1421a c1421a) {
        this.f2858b = m3043f(m3044g(), f11);
        CallbackToFutureAdapter.C1421a c1421a2 = this.f2859c;
        if (c1421a2 != null) {
            c1421a2.m5635f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f2860d = this.f2858b;
        this.f2859c = c1421a;
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: c */
    public void mo2742c(C23288a.a aVar) {
        Rect rect = this.f2858b;
        if (rect != null) {
            aVar.m73679g(CaptureRequest.SCALER_CROP_REGION, rect, Config.OptionPriority.REQUIRED);
        }
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: d */
    public void mo2743d() {
        this.f2860d = null;
        this.f2858b = null;
        CallbackToFutureAdapter.C1421a c1421a = this.f2859c;
        if (c1421a != null) {
            c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f2859c = null;
        }
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: e */
    public Rect mo2744e() {
        Rect rect = this.f2858b;
        return rect != null ? rect : m3044g();
    }

    /* renamed from: g */
    public final Rect m3044g() {
        return (Rect) AbstractC1614i.m7168g((Rect) this.f2857a.m3007a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    public float getMaxZoom() {
        Float f11 = (Float) this.f2857a.m3007a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f11 == null) {
            return 1.0f;
        }
        return f11.floatValue() < getMinZoom() ? getMinZoom() : f11.floatValue();
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    public float getMinZoom() {
        return 1.0f;
    }
}
