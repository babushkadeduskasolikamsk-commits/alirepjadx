package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.C0899v;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.h3 */
/* loaded from: classes3.dex */
public class C0809h3 {

    /* renamed from: a */
    public final C0899v f2934a;

    /* renamed from: b */
    public final C0816i3 f2935b;

    /* renamed from: c */
    public final Executor f2936c;

    /* renamed from: d */
    public boolean f2937d = false;

    /* renamed from: e */
    public CallbackToFutureAdapter.C1421a f2938e;

    /* renamed from: f */
    public C0899v.c f2939f;

    public C0809h3(C0899v c0899v, C0776z c0776z, Executor executor) {
        this.f2934a = c0899v;
        this.f2935b = new C0816i3(c0776z, 0);
        this.f2936c = executor;
    }

    /* renamed from: a */
    public final void m3159a() {
        CallbackToFutureAdapter.C1421a c1421a = this.f2938e;
        if (c1421a != null) {
            c1421a.m5635f(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.f2938e = null;
        }
        C0899v.c cVar = this.f2939f;
        if (cVar != null) {
            this.f2934a.m3321a0(cVar);
            this.f2939f = null;
        }
    }

    /* renamed from: b */
    public void m3160b(boolean z11) {
        if (z11 == this.f2937d) {
            return;
        }
        this.f2937d = z11;
        if (z11) {
            return;
        }
        this.f2935b.m3194b(0);
        m3159a();
    }

    /* renamed from: c */
    public void m3161c(C23288a.a aVar) {
        aVar.m73679g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f2935b.m3193a()), Config.OptionPriority.REQUIRED);
    }
}
