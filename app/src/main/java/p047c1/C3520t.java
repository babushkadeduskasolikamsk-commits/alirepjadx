package p047c1;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.AbstractC0888t0;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p047c1.C3520t;
import p254h1.AbstractC15002n;
import p315j$.util.Objects;
import p632u0.InterfaceC21967a;

/* renamed from: c1.t */
/* loaded from: classes3.dex */
public class C3520t {

    /* renamed from: a */
    public final boolean f12193a;

    /* renamed from: b */
    public final List f12194b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c1.t$a */
    public static class a extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a */
        public final InterfaceFutureC11769o f12195a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: c1.s
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C3520t.a.m15498a(this.f12192a, c1421a);
            }
        });

        /* renamed from: b */
        public CallbackToFutureAdapter.C1421a f12196b;

        /* renamed from: a */
        public static /* synthetic */ Object m15498a(a aVar, CallbackToFutureAdapter.C1421a c1421a) {
            aVar.f12196b = c1421a;
            return "RequestCompleteListener[" + aVar + "]";
        }

        /* renamed from: b */
        public final void m15499b() {
            CallbackToFutureAdapter.C1421a c1421a = this.f12196b;
            if (c1421a != null) {
                c1421a.m5632c(null);
                this.f12196b = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            m15499b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            m15499b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i11) {
            m15499b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i11, long j11) {
            m15499b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j11, long j12) {
            m15499b();
        }
    }

    public C3520t(boolean z11) {
        this.f12193a = z11;
    }

    /* renamed from: a */
    public static /* synthetic */ void m15491a(C3520t c3520t, a aVar, InterfaceFutureC11769o interfaceFutureC11769o) {
        c3520t.getClass();
        Objects.toString(aVar);
        c3520t.toString();
        c3520t.f12194b.remove(interfaceFutureC11769o);
    }

    /* renamed from: b */
    public static /* synthetic */ Void m15492b(List list) {
        return null;
    }

    /* renamed from: c */
    public final CameraCaptureSession.CaptureCallback m15493c() {
        final a aVar = new a();
        final InterfaceFutureC11769o interfaceFutureC11769o = aVar.f12195a;
        this.f12194b.add(interfaceFutureC11769o);
        toString();
        interfaceFutureC11769o.mo5612b(new Runnable() { // from class: c1.q
            @Override // java.lang.Runnable
            public final void run() {
                C3520t.m15491a(this.f12189a, aVar, interfaceFutureC11769o);
            }
        }, AbstractC1101a.m4330a());
        return aVar;
    }

    /* renamed from: d */
    public CameraCaptureSession.CaptureCallback m15494d(CameraCaptureSession.CaptureCallback captureCallback) {
        return m15496f() ? AbstractC0888t0.m3277b(m15493c(), captureCallback) : captureCallback;
    }

    /* renamed from: e */
    public InterfaceFutureC11769o m15495e() {
        return this.f12194b.isEmpty() ? AbstractC15002n.m52420p(null) : AbstractC15002n.m52423s(AbstractC15002n.m52428x(AbstractC15002n.m52427w(new ArrayList(this.f12194b)), new InterfaceC21967a() { // from class: c1.r
            @Override // p632u0.InterfaceC21967a
            public final Object apply(Object obj) {
                return C3520t.m15492b((List) obj);
            }
        }, AbstractC1101a.m4330a()));
    }

    /* renamed from: f */
    public boolean m15496f() {
        return this.f12193a;
    }

    /* renamed from: g */
    public void m15497g() {
        LinkedList linkedList = new LinkedList(this.f12194b);
        while (!linkedList.isEmpty()) {
            InterfaceFutureC11769o interfaceFutureC11769o = (InterfaceFutureC11769o) linkedList.poll();
            Objects.requireNonNull(interfaceFutureC11769o);
            interfaceFutureC11769o.cancel(true);
        }
    }
}
