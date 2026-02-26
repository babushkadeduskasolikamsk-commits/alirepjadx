package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.internal.C0804g5;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import p005a1.C0042b;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.c */
/* loaded from: classes3.dex */
public final class C0719c implements C0804g5.b {

    /* renamed from: a */
    public final C0776z f2671a;

    /* renamed from: b */
    public final Range f2672b;

    /* renamed from: d */
    public CallbackToFutureAdapter.C1421a f2674d;

    /* renamed from: f */
    public boolean f2676f;

    /* renamed from: c */
    public float f2673c = 1.0f;

    /* renamed from: e */
    public float f2675e = 1.0f;

    public C0719c(C0776z c0776z) {
        this.f2676f = false;
        this.f2671a = c0776z;
        this.f2672b = (Range) c0776z.m3007a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f2676f = c0776z.m3010d();
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: a */
    public void mo2740a(TotalCaptureResult totalCaptureResult) {
        if (this.f2674d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f11 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f11 == null) {
                return;
            }
            if (this.f2675e == f11.floatValue()) {
                this.f2674d.m5632c(null);
                this.f2674d = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: b */
    public void mo2741b(float f11, CallbackToFutureAdapter.C1421a c1421a) {
        this.f2673c = f11;
        CallbackToFutureAdapter.C1421a c1421a2 = this.f2674d;
        if (c1421a2 != null) {
            c1421a2.m5635f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f2675e = this.f2673c;
        this.f2674d = c1421a;
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: c */
    public void mo2742c(C23288a.a aVar) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f2673c);
        Config.OptionPriority optionPriority = Config.OptionPriority.REQUIRED;
        aVar.m73679g(key, fValueOf, optionPriority);
        if (this.f2676f) {
            C0042b.m89a(aVar, optionPriority);
        }
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: d */
    public void mo2743d() {
        this.f2673c = 1.0f;
        CallbackToFutureAdapter.C1421a c1421a = this.f2674d;
        if (c1421a != null) {
            c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f2674d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    /* renamed from: e */
    public Rect mo2744e() {
        return (Rect) AbstractC1614i.m7168g((Rect) this.f2671a.m3007a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    public float getMaxZoom() {
        return ((Float) this.f2672b.getUpper()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.C0804g5.b
    public float getMinZoom() {
        return ((Float) this.f2672b.getLower()).floatValue();
    }
}
