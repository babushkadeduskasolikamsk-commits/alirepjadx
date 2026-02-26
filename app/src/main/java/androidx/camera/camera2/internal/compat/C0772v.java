package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.C0736f;
import androidx.core.util.AbstractC1614i;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.compat.v */
/* loaded from: classes3.dex */
public class C0772v implements C0736f.a {

    /* renamed from: a */
    public final CameraCaptureSession f2820a;

    /* renamed from: b */
    public final Object f2821b;

    /* renamed from: androidx.camera.camera2.internal.compat.v$a */
    public static class a {

        /* renamed from: a */
        public final Handler f2822a;

        public a(Handler handler) {
            this.f2822a = handler;
        }
    }

    public C0772v(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f2820a = (CameraCaptureSession) AbstractC1614i.m7168g(cameraCaptureSession);
        this.f2821b = obj;
    }

    /* renamed from: d */
    public static C0736f.a m3002d(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new C0772v(cameraCaptureSession, new a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.C0736f.a
    /* renamed from: a */
    public CameraCaptureSession mo2798a() {
        return this.f2820a;
    }

    @Override // androidx.camera.camera2.internal.compat.C0736f.a
    /* renamed from: b */
    public int mo2799b(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f2820a.captureBurst(list, new C0736f.b(executor, captureCallback), ((a) this.f2821b).f2822a);
    }

    @Override // androidx.camera.camera2.internal.compat.C0736f.a
    /* renamed from: c */
    public int mo2800c(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f2820a.setRepeatingRequest(captureRequest, new C0736f.b(executor, captureCallback), ((a) this.f2821b).f2822a);
    }
}
