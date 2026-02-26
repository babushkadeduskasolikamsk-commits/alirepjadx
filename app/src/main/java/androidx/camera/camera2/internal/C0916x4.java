package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.C0899v;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.Executor;
import p047c1.AbstractC3507g;
import p254h1.AbstractC15002n;
import p315j$.util.Objects;

/* renamed from: androidx.camera.camera2.internal.x4 */
/* loaded from: classes3.dex */
public final class C0916x4 {

    /* renamed from: a */
    public final C0899v f3218a;

    /* renamed from: b */
    public final C2141c0 f3219b;

    /* renamed from: c */
    public final boolean f3220c;

    /* renamed from: d */
    public final Executor f3221d;

    /* renamed from: e */
    public boolean f3222e;

    /* renamed from: f */
    public CallbackToFutureAdapter.C1421a f3223f;

    /* renamed from: g */
    public boolean f3224g;

    public C0916x4(C0899v c0899v, C0776z c0776z, Executor executor) {
        this.f3218a = c0899v;
        this.f3221d = executor;
        Objects.requireNonNull(c0776z);
        this.f3220c = AbstractC3507g.m15471a(new C0906w0(c0776z));
        this.f3219b = new C2141c0(0);
        c0899v.m3346z(new C0899v.c() { // from class: androidx.camera.camera2.internal.v4
            @Override // androidx.camera.camera2.internal.C0899v.c
            /* renamed from: a */
            public final boolean mo3147a(TotalCaptureResult totalCaptureResult) {
                return C0916x4.m3426b(this.f3165a, totalCaptureResult);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ Object m3425a(final C0916x4 c0916x4, final boolean z11, final CallbackToFutureAdapter.C1421a c1421a) {
        c0916x4.f3221d.execute(new Runnable() { // from class: androidx.camera.camera2.internal.w4
            @Override // java.lang.Runnable
            public final void run() {
                this.f3199a.m3429e(c1421a, z11);
            }
        });
        return "enableTorch: " + z11;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m3426b(C0916x4 c0916x4, TotalCaptureResult totalCaptureResult) {
        if (c0916x4.f3223f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == c0916x4.f3224g) {
                c0916x4.f3223f.m5632c(null);
                c0916x4.f3223f = null;
            }
        }
        return false;
    }

    /* renamed from: d */
    public InterfaceFutureC11769o m3428d(final boolean z11) {
        if (this.f3220c) {
            m3432h(this.f3219b, Integer.valueOf(z11 ? 1 : 0));
            return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.u4
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C0916x4.m3425a(this.f3129a, z11, c1421a);
                }
            });
        }
        AbstractC0967c1.m3806a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
        return AbstractC15002n.m52418n(new IllegalStateException("No flash unit"));
    }

    /* renamed from: e */
    public void m3429e(CallbackToFutureAdapter.C1421a c1421a, boolean z11) {
        if (!this.f3220c) {
            if (c1421a != null) {
                c1421a.m5635f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.f3222e) {
                m3432h(this.f3219b, 0);
                if (c1421a != null) {
                    c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
                    return;
                }
                return;
            }
            this.f3224g = z11;
            this.f3218a.m3299C(z11);
            m3432h(this.f3219b, Integer.valueOf(z11 ? 1 : 0));
            CallbackToFutureAdapter.C1421a c1421a2 = this.f3223f;
            if (c1421a2 != null) {
                c1421a2.m5635f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.f3223f = c1421a;
        }
    }

    /* renamed from: f */
    public LiveData m3430f() {
        return this.f3219b;
    }

    /* renamed from: g */
    public void m3431g(boolean z11) {
        if (this.f3222e == z11) {
            return;
        }
        this.f3222e = z11;
        if (z11) {
            return;
        }
        if (this.f3224g) {
            this.f3224g = false;
            this.f3218a.m3299C(false);
            m3432h(this.f3219b, 0);
        }
        CallbackToFutureAdapter.C1421a c1421a = this.f3223f;
        if (c1421a != null) {
            c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f3223f = null;
        }
    }

    /* renamed from: h */
    public final void m3432h(C2141c0 c2141c0, Object obj) {
        if (AbstractC1116o.m4403c()) {
            c2141c0.mo10283o(obj);
        } else {
            c2141c0.mo10281m(obj);
        }
    }
}
