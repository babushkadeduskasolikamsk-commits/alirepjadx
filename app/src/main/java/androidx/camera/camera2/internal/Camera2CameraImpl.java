package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.C0724c4;
import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.camera2.internal.InterfaceC0810h4;
import androidx.camera.camera2.internal.compat.AbstractC0726a;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.C1149l1;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraState;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.UseCase;
import androidx.camera.core.concurrent.CameraCoordinator;
import androidx.camera.core.impl.AbstractC1006a;
import androidx.camera.core.impl.AbstractC1016c0;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.AbstractC1122w;
import androidx.camera.core.impl.C1040i0;
import androidx.camera.core.impl.C1049k1;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.C1077r1;
import androidx.camera.core.impl.C1133y2;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.tracing.AbstractC2819a;
import com.adjust.sdk.Constants;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p005a1.C0046f;
import p029b1.AbstractC3237d;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;
import p540r1.C20593f;
import p764y.C23082f;

/* loaded from: classes3.dex */
public final class Camera2CameraImpl implements CameraInternal {

    /* renamed from: A */
    public C0724c4 f2568A;

    /* renamed from: B */
    public final C0781d3 f2569B;

    /* renamed from: C */
    public final InterfaceC0810h4.b f2570C;

    /* renamed from: D */
    public final Set f2571D;

    /* renamed from: E */
    public CameraConfig f2572E;

    /* renamed from: F */
    public final Object f2573F;

    /* renamed from: G */
    public boolean f2574G;

    /* renamed from: H */
    public final C0795f3 f2575H;

    /* renamed from: I */
    public final C0776z f2576I;

    /* renamed from: J */
    public final C0046f f2577J;

    /* renamed from: K */
    public final C0803g4 f2578K;

    /* renamed from: L */
    public final C0699h f2579L;

    /* renamed from: a */
    public final C1133y2 f2580a;

    /* renamed from: b */
    public final C0751m0 f2581b;

    /* renamed from: c */
    public final Executor f2582c;

    /* renamed from: d */
    public final ScheduledExecutorService f2583d;

    /* renamed from: e */
    public volatile InternalState f2584e = InternalState.INITIALIZED;

    /* renamed from: f */
    public final C1077r1 f2585f;

    /* renamed from: g */
    public final C0850n2 f2586g;

    /* renamed from: h */
    public final C0899v f2587h;

    /* renamed from: i */
    public final C0700i f2588i;

    /* renamed from: j */
    public final C0882s0 f2589j;

    /* renamed from: k */
    public CameraDevice f2590k;

    /* renamed from: l */
    public int f2591l;

    /* renamed from: m */
    public InterfaceC0709a3 f2592m;

    /* renamed from: n */
    public final AtomicInteger f2593n;

    /* renamed from: o */
    public CallbackToFutureAdapter.C1421a f2594o;

    /* renamed from: p */
    public final Map f2595p;

    /* renamed from: q */
    public int f2596q;

    /* renamed from: r */
    public final C0696e f2597r;

    /* renamed from: s */
    public final C0697f f2598s;

    /* renamed from: t */
    public final CameraCoordinator f2599t;

    /* renamed from: u */
    public final C1040i0 f2600u;

    /* renamed from: v */
    public final boolean f2601v;

    /* renamed from: w */
    public final boolean f2602w;

    /* renamed from: x */
    public boolean f2603x;

    /* renamed from: y */
    public boolean f2604y;

    /* renamed from: z */
    public boolean f2605z;

    public enum InternalState {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$a */
    public class C0692a implements InterfaceC0791f {
        public C0692a() {
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0791f
        /* renamed from: a */
        public CamcorderProfile mo2657a(int i11, int i12) {
            return CamcorderProfile.get(i11, i12);
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0791f
        /* renamed from: b */
        public boolean mo2658b(int i11, int i12) {
            return CamcorderProfile.hasProfile(i11, i12);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$b */
    public class C0693b extends CameraDevice.StateCallback {

        /* renamed from: a */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f2607a;

        public C0693b(CallbackToFutureAdapter.C1421a c1421a) {
            this.f2607a = c1421a;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.m2612U("openCameraConfigAndClose camera closed");
            this.f2607a.m5632c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.m2612U("openCameraConfigAndClose camera disconnected");
            this.f2607a.m5632c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i11) {
            Camera2CameraImpl.this.m2612U("openCameraConfigAndClose camera error " + i11);
            this.f2607a.m5632c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            Camera2CameraImpl.this.m2612U("openCameraConfigAndClose camera opened");
            InterfaceFutureC11769o interfaceFutureC11769oM2609R = Camera2CameraImpl.this.m2609R(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            interfaceFutureC11769oM2609R.mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.n0
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, Camera2CameraImpl.this.f2582c);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$c */
    public class C0694c implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0709a3 f2609a;

        public C0694c(InterfaceC0709a3 interfaceC0709a3) {
            this.f2609a = interfaceC0709a3;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r22) {
            Camera2CameraImpl.this.f2595p.remove(this.f2609a);
            int iOrdinal = Camera2CameraImpl.this.f2584e.ordinal();
            if (iOrdinal != 1 && iOrdinal != 4) {
                if (iOrdinal != 5 && (iOrdinal != 6 || Camera2CameraImpl.this.f2591l == 0)) {
                    return;
                } else {
                    Camera2CameraImpl.this.m2612U("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (Camera2CameraImpl.this.m2623e0()) {
                Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                if (camera2CameraImpl.f2590k != null) {
                    camera2CameraImpl.m2612U("closing camera");
                    AbstractC0726a.m2782a(Camera2CameraImpl.this.f2590k);
                    Camera2CameraImpl.this.f2590k = null;
                }
            }
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$d */
    public class C0695d implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0709a3 f2611a;

        public C0695d(InterfaceC0709a3 interfaceC0709a3) {
            this.f2611a = interfaceC0709a3;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r22) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (Camera2CameraImpl.this.f2599t.mo3820b() == 2 && Camera2CameraImpl.this.f2584e == InternalState.OPENED) {
                Camera2CameraImpl.this.m2649s0(InternalState.CONFIGURED);
            }
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (th2 instanceof DeferrableSurface.SurfaceClosedException) {
                SessionConfig sessionConfigM2614W = Camera2CameraImpl.this.m2614W(((DeferrableSurface.SurfaceClosedException) th2).getDeferrableSurface());
                if (sessionConfigM2614W != null) {
                    Camera2CameraImpl.this.m2641n0(sessionConfigM2614W);
                    return;
                }
                return;
            }
            if (th2 instanceof CancellationException) {
                Camera2CameraImpl.this.m2612U("Unable to configure camera cancelled");
                return;
            }
            InternalState internalState = Camera2CameraImpl.this.f2584e;
            InternalState internalState2 = InternalState.OPENED;
            if (internalState == internalState2) {
                Camera2CameraImpl.this.m2650t0(internalState2, CameraState.AbstractC0930a.m3500b(4, th2));
            }
            AbstractC0967c1.m3809d("Camera2CameraImpl", "Unable to configure camera " + Camera2CameraImpl.this, th2);
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            if (camera2CameraImpl.f2592m == this.f2611a) {
                camera2CameraImpl.m2647q0(false);
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$e */
    public final class C0696e extends CameraManager.AvailabilityCallback implements C1040i0.c {

        /* renamed from: a */
        public final String f2613a;

        /* renamed from: b */
        public boolean f2614b = true;

        public C0696e(String str) {
            this.f2613a = str;
        }

        @Override // androidx.camera.core.impl.C1040i0.c
        /* renamed from: a */
        public void mo2661a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (Camera2CameraImpl.this.f2584e == InternalState.PENDING_OPEN) {
                Camera2CameraImpl.this.m2601B0(false);
            }
        }

        /* renamed from: b */
        public boolean m2662b() {
            return this.f2614b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (this.f2613a.equals(str)) {
                this.f2614b = true;
                if (Camera2CameraImpl.this.f2584e == InternalState.PENDING_OPEN) {
                    Camera2CameraImpl.this.m2601B0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f2613a.equals(str)) {
                this.f2614b = false;
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$f */
    public final class C0697f implements C1040i0.b {
        public C0697f() {
        }

        @Override // androidx.camera.core.impl.C1040i0.b
        /* renamed from: a */
        public void mo2663a() {
            if (Camera2CameraImpl.this.f2584e == InternalState.OPENED) {
                Camera2CameraImpl.this.m2637l0();
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$g */
    public final class C0698g implements CameraControlInternal.InterfaceC0991b {
        public C0698g() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.InterfaceC0991b
        /* renamed from: a */
        public void mo2664a() {
            Camera2CameraImpl.this.m2602C0();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.InterfaceC0991b
        /* renamed from: b */
        public void mo2665b(List list) {
            Camera2CameraImpl.this.m2652v0((List) AbstractC1614i.m7168g(list));
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$i */
    public final class C0700i extends CameraDevice.StateCallback {

        /* renamed from: a */
        public final Executor f2623a;

        /* renamed from: b */
        public final ScheduledExecutorService f2624b;

        /* renamed from: c */
        public b f2625c;

        /* renamed from: d */
        public ScheduledFuture f2626d;

        /* renamed from: e */
        public final a f2627e;

        /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$i$a */
        public class a {

            /* renamed from: a */
            public final long f2629a;

            /* renamed from: b */
            public long f2630b = -1;

            public a(long j11) {
                this.f2629a = j11;
            }

            /* renamed from: a */
            public boolean m2682a() {
                if (m2683b() < m2685d()) {
                    return true;
                }
                m2686e();
                return false;
            }

            /* renamed from: b */
            public long m2683b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.f2630b == -1) {
                    this.f2630b = jUptimeMillis;
                }
                return jUptimeMillis - this.f2630b;
            }

            /* renamed from: c */
            public int m2684c() {
                if (!C0700i.this.m2681f()) {
                    return 700;
                }
                long jM2683b = m2683b();
                if (jM2683b <= 120000) {
                    return 1000;
                }
                return jM2683b <= C23082f.UPDATE_MAX_AGE ? 2000 : 4000;
            }

            /* renamed from: d */
            public int m2685d() {
                if (C0700i.this.m2681f()) {
                    long j11 = this.f2629a;
                    return j11 > 0 ? Math.min((int) j11, Constants.THIRTY_MINUTES) : Constants.THIRTY_MINUTES;
                }
                long j12 = this.f2629a;
                if (j12 > 0) {
                    return Math.min((int) j12, 10000);
                }
                return 10000;
            }

            /* renamed from: e */
            public void m2686e() {
                this.f2630b = -1L;
            }
        }

        /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$i$b */
        public class b implements Runnable {

            /* renamed from: a */
            public Executor f2632a;

            /* renamed from: b */
            public boolean f2633b = false;

            public b(Executor executor) {
                this.f2632a = executor;
            }

            /* renamed from: a */
            public static /* synthetic */ void m2687a(b bVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                if (bVar.f2633b) {
                    return;
                }
                AbstractC1614i.m7170i(Camera2CameraImpl.this.f2584e == InternalState.REOPENING || Camera2CameraImpl.this.f2584e == InternalState.REOPENING_QUIRK);
                if (C0700i.this.m2681f()) {
                    Camera2CameraImpl.this.m2600A0(true);
                } else {
                    Camera2CameraImpl.this.m2601B0(true);
                }
            }

            /* renamed from: b */
            public void m2688b() {
                this.f2633b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2632a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.q0
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        Camera2CameraImpl.C0700i.b.m2687a(this.f3063a);
                    }
                });
            }
        }

        public C0700i(Executor executor, ScheduledExecutorService scheduledExecutorService, long j11) {
            this.f2623a = executor;
            this.f2624b = scheduledExecutorService;
            this.f2627e = new a(j11);
        }

        /* renamed from: a */
        public boolean m2676a() {
            if (this.f2626d == null) {
                return false;
            }
            Camera2CameraImpl.this.m2612U("Cancelling scheduled re-open: " + this.f2625c);
            this.f2625c.m2688b();
            this.f2625c = null;
            this.f2626d.cancel(false);
            this.f2626d = null;
            return true;
        }

        /* renamed from: b */
        public final void m2677b(CameraDevice cameraDevice, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            AbstractC1614i.m7171j(Camera2CameraImpl.this.f2584e == InternalState.OPENING || Camera2CameraImpl.this.f2584e == InternalState.OPENED || Camera2CameraImpl.this.f2584e == InternalState.CONFIGURED || Camera2CameraImpl.this.f2584e == InternalState.REOPENING || Camera2CameraImpl.this.f2584e == InternalState.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + Camera2CameraImpl.this.f2584e);
            if (i11 == 1 || i11 == 2 || i11 == 4) {
                AbstractC0967c1.m3806a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), Camera2CameraImpl.m2588a0(i11)));
                m2678c(i11);
                return;
            }
            AbstractC0967c1.m3808c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + Camera2CameraImpl.m2588a0(i11) + " closing camera.");
            Camera2CameraImpl.this.m2650t0(InternalState.CLOSING, CameraState.AbstractC0930a.m3499a(i11 == 3 ? 5 : 6));
            Camera2CameraImpl.this.m2607P(false);
        }

        /* renamed from: c */
        public final void m2678c(int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            int i12 = 1;
            AbstractC1614i.m7171j(Camera2CameraImpl.this.f2591l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i11 == 1) {
                i12 = 2;
            } else if (i11 != 2) {
                i12 = 3;
            }
            Camera2CameraImpl.this.m2650t0(InternalState.REOPENING, CameraState.AbstractC0930a.m3499a(i12));
            Camera2CameraImpl.this.m2607P(false);
        }

        /* renamed from: d */
        public void m2679d() {
            this.f2627e.m2686e();
        }

        /* renamed from: e */
        public void m2680e() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            AbstractC1614i.m7170i(this.f2625c == null);
            AbstractC1614i.m7170i(this.f2626d == null);
            if (!this.f2627e.m2682a()) {
                AbstractC0967c1.m3808c("Camera2CameraImpl", "Camera reopening attempted for " + this.f2627e.m2685d() + "ms without success.");
                Camera2CameraImpl.this.m2651u0(InternalState.PENDING_OPEN, null, false);
                return;
            }
            this.f2625c = new b(this.f2623a);
            Camera2CameraImpl.this.m2612U("Attempting camera re-open in " + this.f2627e.m2684c() + "ms: " + this.f2625c + " activeResuming = " + Camera2CameraImpl.this.f2574G);
            this.f2626d = this.f2624b.schedule(this.f2625c, (long) this.f2627e.m2684c(), TimeUnit.MILLISECONDS);
        }

        /* renamed from: f */
        public boolean m2681f() {
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            if (!camera2CameraImpl.f2574G) {
                return false;
            }
            int i11 = camera2CameraImpl.f2591l;
            return i11 == 1 || i11 == 2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Camera2CameraImpl.this.m2612U("CameraDevice.onClosed()");
            AbstractC1614i.m7171j(Camera2CameraImpl.this.f2590k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = Camera2CameraImpl.this.f2584e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                AbstractC1614i.m7170i(Camera2CameraImpl.this.m2623e0());
                Camera2CameraImpl.this.m2610S();
                return;
            }
            if (iOrdinal != 5 && iOrdinal != 6) {
                throw new IllegalStateException("Camera closed while in state: " + Camera2CameraImpl.this.f2584e);
            }
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            if (camera2CameraImpl.f2591l == 0) {
                camera2CameraImpl.m2601B0(false);
                return;
            }
            camera2CameraImpl.m2612U("Camera closed due to error: " + Camera2CameraImpl.m2588a0(Camera2CameraImpl.this.f2591l));
            m2680e();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Camera2CameraImpl.this.m2612U("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.f2590k = cameraDevice;
            camera2CameraImpl.f2591l = i11;
            camera2CameraImpl.f2579L.m2667b();
            int iOrdinal = Camera2CameraImpl.this.f2584e.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 4:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        AbstractC0967c1.m3806a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), Camera2CameraImpl.m2588a0(i11), Camera2CameraImpl.this.f2584e.name()));
                        m2677b(cameraDevice, i11);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + Camera2CameraImpl.this.f2584e);
                }
            }
            AbstractC0967c1.m3808c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), Camera2CameraImpl.m2588a0(i11), Camera2CameraImpl.this.f2584e.name()));
            Camera2CameraImpl.this.m2607P(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Camera2CameraImpl.this.m2612U("CameraDevice.onOpened()");
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.f2590k = cameraDevice;
            camera2CameraImpl.f2591l = 0;
            m2679d();
            int iOrdinal = Camera2CameraImpl.this.f2584e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                AbstractC1614i.m7170i(Camera2CameraImpl.this.m2623e0());
                Camera2CameraImpl.this.f2590k.close();
                Camera2CameraImpl.this.f2590k = null;
            } else {
                if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + Camera2CameraImpl.this.f2584e);
                }
                Camera2CameraImpl.this.m2649s0(InternalState.OPENED);
                C1040i0 c1040i0 = Camera2CameraImpl.this.f2600u;
                String id2 = cameraDevice.getId();
                Camera2CameraImpl camera2CameraImpl2 = Camera2CameraImpl.this;
                if (c1040i0.m4119j(id2, camera2CameraImpl2.f2599t.mo3819a(camera2CameraImpl2.f2590k.getId()))) {
                    Camera2CameraImpl.this.m2637l0();
                }
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$j */
    public static abstract class AbstractC0701j {
        /* renamed from: a */
        public static AbstractC0701j m2689a(String str, Class cls, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, Size size, AbstractC1070p2 abstractC1070p2, List list) {
            return new C0777d(str, cls, sessionConfig, interfaceC1010a3, size, abstractC1070p2, list);
        }

        /* renamed from: b */
        public static AbstractC0701j m2690b(UseCase useCase, boolean z11) {
            return m2689a(Camera2CameraImpl.m2590c0(useCase), useCase.getClass(), z11 ? useCase.m3771w() : useCase.m3769u(), useCase.m3759j(), useCase.m3755f(), useCase.m3754e(), Camera2CameraImpl.m2587Z(useCase));
        }

        /* renamed from: c */
        public abstract List mo2691c();

        /* renamed from: d */
        public abstract SessionConfig mo2692d();

        /* renamed from: e */
        public abstract AbstractC1070p2 mo2693e();

        /* renamed from: f */
        public abstract Size mo2694f();

        /* renamed from: g */
        public abstract InterfaceC1010a3 mo2695g();

        /* renamed from: h */
        public abstract String mo2696h();

        /* renamed from: i */
        public abstract Class mo2697i();
    }

    public Camera2CameraImpl(Context context, C0751m0 c0751m0, String str, C0882s0 c0882s0, CameraCoordinator cameraCoordinator, C1040i0 c1040i0, Executor executor, Handler handler, C0795f3 c0795f3, long j11) throws CameraUnavailableException {
        C1077r1 c1077r1 = new C1077r1();
        this.f2585f = c1077r1;
        this.f2591l = 0;
        this.f2593n = new AtomicInteger(0);
        this.f2595p = new LinkedHashMap();
        this.f2596q = 0;
        this.f2603x = false;
        this.f2604y = false;
        this.f2605z = true;
        this.f2571D = new HashSet();
        this.f2572E = AbstractC1122w.m4431a();
        this.f2573F = new Object();
        this.f2574G = false;
        this.f2579L = new C0699h(this, null);
        this.f2581b = c0751m0;
        this.f2599t = cameraCoordinator;
        this.f2600u = c1040i0;
        ScheduledExecutorService scheduledExecutorServiceM4334e = AbstractC1101a.m4334e(handler);
        this.f2583d = scheduledExecutorServiceM4334e;
        Executor executorM4335f = AbstractC1101a.m4335f(executor);
        this.f2582c = executorM4335f;
        this.f2588i = new C0700i(executorM4335f, scheduledExecutorServiceM4334e, j11);
        this.f2580a = new C1133y2(str);
        c1077r1.m4246h(CameraInternal.State.CLOSED);
        C0850n2 c0850n2 = new C0850n2(c1040i0);
        this.f2586g = c0850n2;
        C0781d3 c0781d3 = new C0781d3(executorM4335f);
        this.f2569B = c0781d3;
        this.f2575H = c0795f3;
        try {
            C0776z c0776zM2824c = c0751m0.m2824c(str);
            this.f2576I = c0776zM2824c;
            C0899v c0899v = new C0899v(c0776zM2824c, scheduledExecutorServiceM4334e, executorM4335f, new C0698g(), c0882s0.mo3252g());
            this.f2587h = c0899v;
            this.f2589j = c0882s0;
            c0882s0.m3267v(c0899v);
            c0882s0.m3270y(c0850n2.m3214a());
            this.f2577J = C0046f.m94a(c0776zM2824c);
            this.f2592m = m2627g0();
            this.f2570C = new InterfaceC0810h4.b(executorM4335f, scheduledExecutorServiceM4334e, handler, c0781d3, c0882s0.mo3252g(), AbstractC3237d.m14899c());
            this.f2601v = c0882s0.mo3252g().m4099a(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.f2602w = c0882s0.mo3252g().m4099a(LegacyCameraSurfaceCleanupQuirk.class);
            C0696e c0696e = new C0696e(str);
            this.f2597r = c0696e;
            C0697f c0697f = new C0697f();
            this.f2598s = c0697f;
            c1040i0.m4117g(this, executorM4335f, c0697f, c0696e);
            c0751m0.m2828g(executorM4335f, c0696e);
            this.f2578K = new C0803g4(context, str, c0751m0, new C0692a());
        } catch (CameraAccessExceptionCompat e11) {
            throw AbstractC0857o2.m3227a(e11);
        }
    }

    /* renamed from: B */
    public static /* synthetic */ void m2576B(Camera2CameraImpl camera2CameraImpl) {
        if (camera2CameraImpl.m2621d0()) {
            camera2CameraImpl.m2648r0(m2589b0(camera2CameraImpl.f2568A), camera2CameraImpl.f2568A.m2753h(), camera2CameraImpl.f2568A.m2754i(), null, Collections.singletonList(UseCaseConfigFactory.CaptureType.METERING_REPEATING));
        }
    }

    /* renamed from: C */
    public static /* synthetic */ void m2577C(Camera2CameraImpl camera2CameraImpl, CallbackToFutureAdapter.C1421a c1421a) {
        C0724c4 c0724c4 = camera2CameraImpl.f2568A;
        if (c0724c4 == null) {
            c1421a.m5632c(Boolean.FALSE);
        } else {
            c1421a.m5632c(Boolean.valueOf(camera2CameraImpl.f2580a.m4464o(m2589b0(c0724c4))));
        }
    }

    /* renamed from: D */
    public static /* synthetic */ void m2578D(Camera2CameraImpl camera2CameraImpl, String str, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) {
        camera2CameraImpl.getClass();
        camera2CameraImpl.m2612U("Use case " + str + " ACTIVE");
        camera2CameraImpl.f2580a.m4466q(str, sessionConfig, interfaceC1010a3, abstractC1070p2, list);
        camera2CameraImpl.f2580a.m4470u(str, sessionConfig, interfaceC1010a3, abstractC1070p2, list);
        camera2CameraImpl.m2602C0();
    }

    /* renamed from: E */
    public static /* synthetic */ void m2579E(Camera2CameraImpl camera2CameraImpl, String str, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        camera2CameraImpl.getClass();
        camera2CameraImpl.m2612U("Use case " + str + " RESET");
        camera2CameraImpl.f2580a.m4470u(str, sessionConfig, interfaceC1010a3, abstractC1070p2, list);
        camera2CameraImpl.m2605N();
        camera2CameraImpl.m2647q0(false);
        camera2CameraImpl.m2602C0();
        if (camera2CameraImpl.f2584e == InternalState.OPENED) {
            camera2CameraImpl.m2637l0();
        }
    }

    /* renamed from: F */
    public static /* synthetic */ void m2580F(Camera2CameraImpl camera2CameraImpl, List list) {
        camera2CameraImpl.getClass();
        try {
            camera2CameraImpl.m2655y0(list);
        } finally {
            camera2CameraImpl.f2587h.m3298B();
        }
    }

    /* renamed from: Z */
    public static List m2587Z(UseCase useCase) {
        if (useCase.m3756g() == null) {
            return null;
        }
        return C20593f.m65851i0(useCase);
    }

    /* renamed from: a0 */
    public static String m2588a0(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    /* renamed from: b0 */
    public static String m2589b0(C0724c4 c0724c4) {
        return c0724c4.m2751f() + c0724c4.hashCode();
    }

    /* renamed from: c0 */
    public static String m2590c0(UseCase useCase) {
        return useCase.m3763o() + useCase.hashCode();
    }

    /* renamed from: r */
    public static /* synthetic */ Object m2591r(Camera2CameraImpl camera2CameraImpl, CallbackToFutureAdapter.C1421a c1421a) {
        camera2CameraImpl.getClass();
        try {
            ArrayList arrayList = new ArrayList(camera2CameraImpl.f2580a.m4456g().m4022c().m3967c());
            arrayList.add(camera2CameraImpl.f2569B.m3021c());
            arrayList.add(camera2CameraImpl.new C0693b(c1421a));
            camera2CameraImpl.f2581b.m2827f(camera2CameraImpl.f2589j.mo3248c(), camera2CameraImpl.f2582c, AbstractC0829k2.m3205a(arrayList));
            return "configAndCloseTask";
        } catch (CameraAccessExceptionCompat | SecurityException e11) {
            camera2CameraImpl.m2613V("Unable to open camera for configAndClose: " + e11.getMessage(), e11);
            c1421a.m5635f(e11);
            return "configAndCloseTask";
        }
    }

    /* renamed from: s */
    public static /* synthetic */ Object m2592s(final Camera2CameraImpl camera2CameraImpl, final CallbackToFutureAdapter.C1421a c1421a) {
        camera2CameraImpl.getClass();
        try {
            camera2CameraImpl.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.g0
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl.m2577C(this.f2888a, c1421a);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            c1421a.m5635f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    /* renamed from: t */
    public static /* synthetic */ void m2593t(Camera2CameraImpl camera2CameraImpl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        camera2CameraImpl.f2604y = false;
        camera2CameraImpl.f2603x = false;
        camera2CameraImpl.m2612U("OpenCameraConfigAndClose is done, state: " + camera2CameraImpl.f2584e);
        int iOrdinal = camera2CameraImpl.f2584e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            AbstractC1614i.m7170i(camera2CameraImpl.m2623e0());
            camera2CameraImpl.m2615X();
            return;
        }
        if (iOrdinal != 6) {
            camera2CameraImpl.m2612U("OpenCameraConfigAndClose finished while in state: " + camera2CameraImpl.f2584e);
            return;
        }
        if (camera2CameraImpl.f2591l == 0) {
            camera2CameraImpl.m2601B0(false);
            return;
        }
        camera2CameraImpl.m2612U("OpenCameraConfigAndClose in error: " + m2588a0(camera2CameraImpl.f2591l));
        camera2CameraImpl.f2588i.m2680e();
    }

    /* renamed from: u */
    public static /* synthetic */ void m2594u(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* renamed from: v */
    public static /* synthetic */ void m2595v(Camera2CameraImpl camera2CameraImpl, String str) {
        camera2CameraImpl.getClass();
        camera2CameraImpl.m2612U("Use case " + str + " INACTIVE");
        camera2CameraImpl.f2580a.m4469t(str);
        camera2CameraImpl.m2602C0();
    }

    /* renamed from: w */
    public static /* synthetic */ void m2596w(Camera2CameraImpl camera2CameraImpl, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        camera2CameraImpl.f2574G = z11;
        if (z11 && camera2CameraImpl.f2584e == InternalState.PENDING_OPEN) {
            camera2CameraImpl.m2600A0(false);
        }
    }

    /* renamed from: x */
    public static /* synthetic */ void m2597x(Camera2CameraImpl camera2CameraImpl, String str, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) {
        camera2CameraImpl.getClass();
        camera2CameraImpl.m2612U("Use case " + str + " UPDATED");
        camera2CameraImpl.f2580a.m4470u(str, sessionConfig, interfaceC1010a3, abstractC1070p2, list);
        camera2CameraImpl.m2602C0();
    }

    /* renamed from: z */
    public static /* synthetic */ InterfaceFutureC11769o m2599z(CaptureSession captureSession, DeferrableSurface deferrableSurface, Void r22) {
        captureSession.close();
        deferrableSurface.mo3909d();
        return captureSession.mo2711f(false);
    }

    /* renamed from: A0 */
    public void m2600A0(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2612U("Attempting to force open the camera.");
        if (this.f2600u.m4118i(this)) {
            m2635k0(z11);
        } else {
            m2612U("No cameras available. Waiting for available camera before opening camera.");
            m2649s0(InternalState.PENDING_OPEN);
        }
    }

    /* renamed from: B0 */
    public void m2601B0(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2612U("Attempting to open the camera.");
        if (this.f2597r.m2662b() && this.f2600u.m4118i(this)) {
            m2635k0(z11);
        } else {
            m2612U("No cameras available. Waiting for available camera before opening camera.");
            m2649s0(InternalState.PENDING_OPEN);
        }
    }

    /* renamed from: C0 */
    public void m2602C0() {
        SessionConfig.C1003g c1003gM4454e = this.f2580a.m4454e();
        if (!c1003gM4454e.m4024e()) {
            this.f2587h.m3325c0();
            this.f2592m.mo2713h(this.f2587h.m3307K());
            return;
        }
        this.f2587h.m3331f0(c1003gM4454e.m4022c().m3978o());
        c1003gM4454e.m4021b(this.f2587h.m3307K());
        this.f2592m.mo2713h(c1003gM4454e.m4022c());
    }

    /* renamed from: D0 */
    public final void m2603D0() {
        Iterator it = this.f2580a.m4458i().iterator();
        boolean zMo2760H = false;
        while (it.hasNext()) {
            zMo2760H |= ((InterfaceC1010a3) it.next()).mo2760H(false);
        }
        this.f2587h.m3333g0(zMo2760H);
    }

    /* renamed from: M */
    public final void m2604M() {
        C0724c4 c0724c4 = this.f2568A;
        if (c0724c4 != null) {
            String strM2589b0 = m2589b0(c0724c4);
            C1133y2 c1133y2 = this.f2580a;
            SessionConfig sessionConfigM2753h = this.f2568A.m2753h();
            InterfaceC1010a3 interfaceC1010a3M2754i = this.f2568A.m2754i();
            UseCaseConfigFactory.CaptureType captureType = UseCaseConfigFactory.CaptureType.METERING_REPEATING;
            c1133y2.m4467r(strM2589b0, sessionConfigM2753h, interfaceC1010a3M2754i, null, Collections.singletonList(captureType));
            this.f2580a.m4466q(strM2589b0, this.f2568A.m2753h(), this.f2568A.m2754i(), null, Collections.singletonList(captureType));
        }
    }

    /* renamed from: N */
    public final void m2605N() {
        SessionConfig sessionConfigM4022c = this.f2580a.m4456g().m4022c();
        C1052l0 c1052l0M3973j = sessionConfigM4022c.m3973j();
        int size = c1052l0M3973j.m4167i().size();
        int size2 = sessionConfigM4022c.m3977n().size();
        if (sessionConfigM4022c.m3977n().isEmpty()) {
            return;
        }
        if (c1052l0M3973j.m4167i().isEmpty()) {
            if (this.f2568A == null) {
                this.f2568A = new C0724c4(this.f2589j.m3264s(), this.f2575H, new C0724c4.c() { // from class: androidx.camera.camera2.internal.d0
                    @Override // androidx.camera.camera2.internal.C0724c4.c
                    /* renamed from: a */
                    public final void mo2781a() {
                        Camera2CameraImpl.m2576B(this.f2835a);
                    }
                });
            }
            if (m2625f0()) {
                m2604M();
                return;
            } else {
                AbstractC0967c1.m3808c("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
                return;
            }
        }
        if (size2 == 1 && size == 1) {
            m2645p0();
            return;
        }
        if (size >= 2) {
            m2645p0();
            return;
        }
        if (this.f2568A != null && !m2625f0()) {
            m2645p0();
            return;
        }
        AbstractC0967c1.m3806a("Camera2CameraImpl", "No need to remove a previous mMeteringRepeating, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
    }

    /* renamed from: O */
    public final boolean m2606O(C1052l0.a aVar) {
        if (!aVar.m4184m().isEmpty()) {
            AbstractC0967c1.m3817l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator it = this.f2580a.m4455f().iterator();
        while (it.hasNext()) {
            C1052l0 c1052l0M3973j = ((SessionConfig) it.next()).m3973j();
            List listM4167i = c1052l0M3973j.m4167i();
            if (!listM4167i.isEmpty()) {
                if (c1052l0M3973j.m4166h() != 0) {
                    aVar.m4192u(c1052l0M3973j.m4166h());
                }
                if (c1052l0M3973j.m4170l() != 0) {
                    aVar.m4195x(c1052l0M3973j.m4170l());
                }
                Iterator it2 = listM4167i.iterator();
                while (it2.hasNext()) {
                    aVar.m4179f((DeferrableSurface) it2.next());
                }
            }
        }
        if (!aVar.m4184m().isEmpty()) {
            return true;
        }
        AbstractC0967c1.m3817l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    /* renamed from: P */
    public void m2607P(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC1614i.m7171j(this.f2584e == InternalState.CLOSING || this.f2584e == InternalState.RELEASING || (this.f2584e == InternalState.REOPENING && this.f2591l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f2584e + " (error: " + m2588a0(this.f2591l) + ")");
        m2647q0(z11);
        this.f2592m.mo2710e();
    }

    /* renamed from: Q */
    public final void m2608Q() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2612U("Closing camera.");
        switch (this.f2584e.ordinal()) {
            case 3:
                AbstractC1614i.m7170i(this.f2590k == null);
                m2649s0(InternalState.INITIALIZED);
                break;
            case 4:
            default:
                m2612U("close() ignored due to being in state: " + this.f2584e);
                break;
            case 5:
            case 6:
            case 7:
                if (!this.f2588i.m2676a() && !this.f2579L.m2668c()) {
                    z = false;
                }
                this.f2579L.m2666a();
                m2649s0(InternalState.CLOSING);
                if (z) {
                    AbstractC1614i.m7170i(m2623e0());
                    m2610S();
                    break;
                }
                break;
            case 8:
            case 9:
                m2649s0(InternalState.CLOSING);
                m2607P(false);
                break;
        }
    }

    /* renamed from: R */
    public final InterfaceFutureC11769o m2609R(CameraDevice cameraDevice) {
        final CaptureSession captureSession = new CaptureSession(this.f2577J);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final C1049k1 c1049k1 = new C1049k1(surface);
        c1049k1.m3916k().mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.e0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.m2594u(surface, surfaceTexture);
            }
        }, AbstractC1101a.m4330a());
        SessionConfig.C0998b c0998b = new SessionConfig.C0998b();
        c0998b.m3988h(c1049k1);
        c0998b.m4005z(1);
        m2612U("Start configAndClose.");
        return C14992d.m52400a(AbstractC15002n.m52430z(captureSession.mo2707b(c0998b.m3995o(), cameraDevice, this.f2570C.m3176a()))).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.f0
            @Override // p254h1.InterfaceC14989a
            public final InterfaceFutureC11769o apply(Object obj) {
                return Camera2CameraImpl.m2599z(captureSession, c1049k1, (Void) obj);
            }
        }, this.f2582c);
    }

    /* renamed from: S */
    public final void m2610S() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC1614i.m7170i(this.f2584e == InternalState.RELEASING || this.f2584e == InternalState.CLOSING);
        AbstractC1614i.m7170i(this.f2595p.isEmpty());
        if (!this.f2603x) {
            m2615X();
            return;
        }
        if (this.f2604y) {
            m2612U("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f2597r.m2662b()) {
            this.f2603x = false;
            m2615X();
            m2612U("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            m2612U("Open camera to configAndClose");
            InterfaceFutureC11769o interfaceFutureC11769oM2633j0 = m2633j0();
            this.f2604y = true;
            interfaceFutureC11769oM2633j0.mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.h0
                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    Camera2CameraImpl.m2593t(this.f2931a);
                }
            }, this.f2582c);
        }
    }

    /* renamed from: T */
    public final CameraDevice.StateCallback m2611T() {
        ArrayList arrayList = new ArrayList(this.f2580a.m4456g().m4022c().m3967c());
        arrayList.add(this.f2569B.m3021c());
        arrayList.add(this.f2588i);
        return AbstractC0829k2.m3205a(arrayList);
    }

    /* renamed from: U */
    public void m2612U(String str) {
        m2613V(str, null);
    }

    /* renamed from: V */
    public final void m2613V(String str, Throwable th2) {
        AbstractC0967c1.m3807b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th2);
    }

    /* renamed from: W */
    public SessionConfig m2614W(DeferrableSurface deferrableSurface) {
        for (SessionConfig sessionConfig : this.f2580a.m4457h()) {
            if (sessionConfig.m3977n().contains(deferrableSurface)) {
                return sessionConfig;
            }
        }
        return null;
    }

    /* renamed from: X */
    public void m2615X() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC1614i.m7170i(this.f2584e == InternalState.RELEASING || this.f2584e == InternalState.CLOSING);
        AbstractC1614i.m7170i(this.f2595p.isEmpty());
        this.f2590k = null;
        if (this.f2584e == InternalState.CLOSING) {
            m2649s0(InternalState.INITIALIZED);
            return;
        }
        this.f2581b.m2829h(this.f2597r);
        m2649s0(InternalState.RELEASED);
        CallbackToFutureAdapter.C1421a c1421a = this.f2594o;
        if (c1421a != null) {
            c1421a.m5632c(null);
            this.f2594o = null;
        }
    }

    /* renamed from: Y */
    public final int m2616Y() {
        synchronized (this.f2573F) {
            try {
                return this.f2599t.mo3820b() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.InterfaceC1147l
    /* renamed from: a */
    public /* synthetic */ CameraInfo mo2617a() {
        return AbstractC1016c0.m4055b(this);
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: b */
    public void mo2618b(UseCase useCase) {
        AbstractC1614i.m7168g(useCase);
        final String strM2590c0 = m2590c0(useCase);
        final SessionConfig sessionConfigM3771w = this.f2605z ? useCase.m3771w() : useCase.m3769u();
        final InterfaceC1010a3 interfaceC1010a3M3759j = useCase.m3759j();
        final AbstractC1070p2 abstractC1070p2M3754e = useCase.m3754e();
        final List listM2587Z = m2587Z(useCase);
        this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.l0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.m2578D(this.f2990a, strM2590c0, sessionConfigM3771w, interfaceC1010a3M3759j, abstractC1070p2M3754e, listM2587Z);
            }
        });
    }

    @Override // androidx.camera.core.InterfaceC1147l
    /* renamed from: c */
    public /* synthetic */ CameraControl mo2619c() {
        return AbstractC1016c0.m4054a(this);
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: d */
    public void mo2620d(UseCase useCase) {
        AbstractC1614i.m7168g(useCase);
        final String strM2590c0 = m2590c0(useCase);
        final SessionConfig sessionConfigM3771w = this.f2605z ? useCase.m3771w() : useCase.m3769u();
        final InterfaceC1010a3 interfaceC1010a3M3759j = useCase.m3759j();
        final AbstractC1070p2 abstractC1070p2M3754e = useCase.m3754e();
        final List listM2587Z = m2587Z(useCase);
        this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.j0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.m2597x(this.f2966a, strM2590c0, sessionConfigM3771w, interfaceC1010a3M3759j, abstractC1070p2M3754e, listM2587Z);
            }
        });
    }

    /* renamed from: d0 */
    public boolean m2621d0() {
        try {
            return ((Boolean) CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.y
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return Camera2CameraImpl.m2592s(this.f3225a, c1421a);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e11) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e11);
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: e */
    public CameraControlInternal mo2622e() {
        return this.f2587h;
    }

    /* renamed from: e0 */
    public boolean m2623e0() {
        return this.f2595p.isEmpty();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: f */
    public CameraConfig mo2624f() {
        return this.f2572E;
    }

    /* renamed from: f0 */
    public final boolean m2625f0() {
        ArrayList arrayList = new ArrayList();
        int iM2616Y = m2616Y();
        for (C1133y2.b bVar : this.f2580a.m4459j()) {
            if (bVar.m4473c() == null || bVar.m4473c().get(0) != UseCaseConfigFactory.CaptureType.METERING_REPEATING) {
                if (bVar.m4475e() == null || bVar.m4473c() == null) {
                    AbstractC0967c1.m3817l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                SessionConfig sessionConfigM4474d = bVar.m4474d();
                InterfaceC1010a3 interfaceC1010a3M4476f = bVar.m4476f();
                for (DeferrableSurface deferrableSurface : sessionConfigM4474d.m3977n()) {
                    arrayList.add(AbstractC1006a.m4037a(this.f2578K.m3104M(iM2616Y, interfaceC1010a3M4476f.mo2770i(), deferrableSurface.m3913h()), interfaceC1010a3M4476f.mo2770i(), deferrableSurface.m3913h(), bVar.m4475e().mo4146b(), bVar.m4473c(), bVar.m4475e().mo4148d(), interfaceC1010a3M4476f.mo2779w(null)));
                }
            }
        }
        AbstractC1614i.m7168g(this.f2568A);
        HashMap map = new HashMap();
        map.put(this.f2568A.m2754i(), Collections.singletonList(this.f2568A.m2750e()));
        try {
            this.f2578K.m3094A(iM2616Y, arrayList, map, false, false);
            m2612U("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e11) {
            m2613V("Surface combination with metering repeating  not supported!", e11);
            return false;
        }
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: g */
    public void mo2626g(UseCase useCase) {
        AbstractC1614i.m7168g(useCase);
        m2648r0(m2590c0(useCase), this.f2605z ? useCase.m3771w() : useCase.m3769u(), useCase.m3759j(), useCase.m3754e(), m2587Z(useCase));
    }

    /* renamed from: g0 */
    public final InterfaceC0709a3 m2627g0() {
        CaptureSession captureSession;
        synchronized (this.f2573F) {
            captureSession = new CaptureSession(this.f2577J, this.f2589j.mo3252g());
        }
        return captureSession;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: h */
    public void mo2628h(final boolean z11) {
        this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.b0
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                Camera2CameraImpl.m2596w(this.f2666a, z11);
            }
        });
    }

    /* renamed from: h0 */
    public final void m2629h0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            String strM2590c0 = m2590c0(useCase);
            if (!this.f2571D.contains(strM2590c0)) {
                this.f2571D.add(strM2590c0);
                useCase.mo3742M();
                useCase.mo3599K();
            }
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: i */
    public void mo2630i(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f2587h.m3316U();
        m2629h0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(m2653w0(arrayList));
        try {
            this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.i0
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl.m2580F(this.f2952a, arrayList2);
                }
            });
        } catch (RejectedExecutionException e11) {
            m2613V("Unable to attach use cases.", e11);
            this.f2587h.m3298B();
        }
    }

    /* renamed from: i0 */
    public final void m2631i0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            String strM2590c0 = m2590c0(useCase);
            if (this.f2571D.contains(strM2590c0)) {
                useCase.mo3600N();
                this.f2571D.remove(strM2590c0);
            }
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: j */
    public void mo2632j(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(m2653w0(arrayList));
        m2631i0(new ArrayList(arrayList));
        this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.z
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                this.f3230a.m2656z0(arrayList2);
            }
        });
    }

    /* renamed from: j0 */
    public final InterfaceFutureC11769o m2633j0() {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.c0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return Camera2CameraImpl.m2591r(this.f2677a, c1421a);
            }
        });
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: k */
    public InterfaceC1012b0 mo2634k() {
        return this.f2589j;
    }

    /* renamed from: k0 */
    public final void m2635k0(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!z11) {
            this.f2588i.m2679d();
        }
        this.f2588i.m2676a();
        this.f2579L.m2666a();
        m2612U("Opening camera.");
        m2649s0(InternalState.OPENING);
        try {
            this.f2581b.m2827f(this.f2589j.mo3248c(), this.f2582c, m2611T());
        } catch (CameraAccessExceptionCompat e11) {
            m2612U("Unable to open camera due to " + e11.getMessage());
            if (e11.getReason() != 10001) {
                this.f2579L.m2669d();
            } else {
                m2650t0(InternalState.INITIALIZED, CameraState.AbstractC0930a.m3500b(7, e11));
            }
        } catch (SecurityException e12) {
            m2612U("Unable to open camera due to " + e12.getMessage());
            m2649s0(InternalState.REOPENING);
            this.f2588i.m2680e();
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: l */
    public /* synthetic */ boolean mo2636l() {
        return AbstractC1016c0.m4058e(this);
    }

    /* renamed from: l0 */
    public void m2637l0() {
        AbstractC1614i.m7170i(this.f2584e == InternalState.OPENED);
        SessionConfig.C1003g c1003gM4456g = this.f2580a.m4456g();
        if (!c1003gM4456g.m4024e()) {
            m2612U("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.f2600u.m4119j(this.f2590k.getId(), this.f2599t.mo3819a(this.f2590k.getId()))) {
            m2612U("Unable to create capture session in camera operating mode = " + this.f2599t.mo3820b());
            return;
        }
        HashMap map = new HashMap();
        AbstractC0789e4.m3057m(this.f2580a.m4457h(), this.f2580a.m4458i(), map);
        this.f2592m.mo2714i(map);
        InterfaceC0709a3 interfaceC0709a3 = this.f2592m;
        AbstractC15002n.m52414j(interfaceC0709a3.mo2707b(c1003gM4456g.m4022c(), (CameraDevice) AbstractC1614i.m7168g(this.f2590k), this.f2570C.m3176a()), new C0695d(interfaceC0709a3), this.f2582c);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: m */
    public void mo2638m(CameraConfig cameraConfig) {
        if (cameraConfig == null) {
            cameraConfig = AbstractC1122w.m4431a();
        }
        cameraConfig.mo3894R(null);
        this.f2572E = cameraConfig;
        synchronized (this.f2573F) {
        }
    }

    /* renamed from: m0 */
    public final void m2639m0() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iOrdinal = this.f2584e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            m2600A0(false);
            return;
        }
        if (iOrdinal != 4) {
            m2612U("open() ignored due to being in state: " + this.f2584e);
            return;
        }
        m2649s0(InternalState.REOPENING);
        if (m2623e0() || this.f2604y || this.f2591l != 0) {
            return;
        }
        AbstractC1614i.m7171j(this.f2590k != null, "Camera Device should be open if session close is not complete");
        m2649s0(InternalState.OPENED);
        m2637l0();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: n */
    public InterfaceC1124w1 mo2640n() {
        return this.f2585f;
    }

    /* renamed from: n0 */
    public void m2641n0(final SessionConfig sessionConfig) {
        ScheduledExecutorService scheduledExecutorServiceM4333d = AbstractC1101a.m4333d();
        final SessionConfig.InterfaceC1000d interfaceC1000dM3968d = sessionConfig.m3968d();
        if (interfaceC1000dM3968d != null) {
            m2613V("Posting surface closed", new Throwable());
            scheduledExecutorServiceM4333d.execute(new Runnable() { // from class: androidx.camera.camera2.internal.m0
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1000dM3968d.mo2730a(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
                }
            });
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: o */
    public /* synthetic */ boolean mo2642o() {
        return AbstractC1016c0.m4057d(this);
    }

    /* renamed from: o0 */
    public InterfaceFutureC11769o m2643o0(InterfaceC0709a3 interfaceC0709a3, boolean z11) {
        interfaceC0709a3.close();
        InterfaceFutureC11769o interfaceFutureC11769oMo2711f = interfaceC0709a3.mo2711f(z11);
        m2612U("Releasing session in state " + this.f2584e.name());
        this.f2595p.put(interfaceC0709a3, interfaceFutureC11769oMo2711f);
        AbstractC15002n.m52414j(interfaceFutureC11769oMo2711f, new C0694c(interfaceC0709a3), AbstractC1101a.m4330a());
        return interfaceFutureC11769oMo2711f;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: p */
    public void mo2644p(boolean z11) {
        this.f2605z = z11;
    }

    /* renamed from: p0 */
    public final void m2645p0() {
        if (this.f2568A != null) {
            this.f2580a.m4468s(this.f2568A.m2751f() + this.f2568A.hashCode());
            this.f2580a.m4469t(this.f2568A.m2751f() + this.f2568A.hashCode());
            this.f2568A.m2748c();
            this.f2568A = null;
        }
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: q */
    public void mo2646q(UseCase useCase) {
        AbstractC1614i.m7168g(useCase);
        final String strM2590c0 = m2590c0(useCase);
        this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.m2595v(this.f2981a, strM2590c0);
            }
        });
    }

    /* renamed from: q0 */
    public void m2647q0(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC1614i.m7170i(this.f2592m != null);
        m2612U("Resetting Capture Session");
        InterfaceC0709a3 interfaceC0709a3 = this.f2592m;
        SessionConfig sessionConfigMo2706a = interfaceC0709a3.mo2706a();
        List listMo2712g = interfaceC0709a3.mo2712g();
        InterfaceC0709a3 interfaceC0709a3M2627g0 = m2627g0();
        this.f2592m = interfaceC0709a3M2627g0;
        interfaceC0709a3M2627g0.mo2713h(sessionConfigMo2706a);
        this.f2592m.mo2708c(listMo2712g);
        if (this.f2584e.ordinal() != 8) {
            m2612U("Skipping Capture Session state check due to current camera state: " + this.f2584e + " and previous session status: " + interfaceC0709a3.mo2709d());
        } else if (this.f2601v && interfaceC0709a3.mo2709d()) {
            m2612U("Close camera before creating new session");
            m2649s0(InternalState.REOPENING_QUIRK);
        }
        if (this.f2602w && interfaceC0709a3.mo2709d()) {
            m2612U("ConfigAndClose is required when close the camera.");
            this.f2603x = true;
        }
        m2643o0(interfaceC0709a3, z11);
    }

    /* renamed from: r0 */
    public final void m2648r0(final String str, final SessionConfig sessionConfig, final InterfaceC1010a3 interfaceC1010a3, final AbstractC1070p2 abstractC1070p2, final List list) {
        this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.a0
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                Camera2CameraImpl.m2579E(this.f2656a, str, sessionConfig, interfaceC1010a3, abstractC1070p2, list);
            }
        });
    }

    /* renamed from: s0 */
    public void m2649s0(InternalState internalState) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2650t0(internalState, null);
    }

    /* renamed from: t0 */
    public void m2650t0(InternalState internalState, CameraState.AbstractC0930a abstractC0930a) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2651u0(internalState, abstractC0930a, true);
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f2589j.mo3248c());
    }

    /* renamed from: u0 */
    public void m2651u0(InternalState internalState, CameraState.AbstractC0930a abstractC0930a, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        CameraInternal.State state;
        m2612U("Transitioning camera internal state: " + this.f2584e + " --> " + internalState);
        m2654x0(internalState, abstractC0930a);
        this.f2584e = internalState;
        switch (internalState) {
            case RELEASED:
                state = CameraInternal.State.RELEASED;
                break;
            case RELEASING:
                state = CameraInternal.State.RELEASING;
                break;
            case INITIALIZED:
                state = CameraInternal.State.CLOSED;
                break;
            case PENDING_OPEN:
                state = CameraInternal.State.PENDING_OPEN;
                break;
            case CLOSING:
            case REOPENING_QUIRK:
                state = CameraInternal.State.CLOSING;
                break;
            case REOPENING:
            case OPENING:
                state = CameraInternal.State.OPENING;
                break;
            case OPENED:
                state = CameraInternal.State.OPEN;
                break;
            case CONFIGURED:
                state = CameraInternal.State.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + internalState);
        }
        this.f2600u.m4115e(this, state, z11);
        this.f2585f.m4246h(state);
        this.f2586g.m3216c(state, abstractC0930a);
    }

    /* renamed from: v0 */
    public void m2652v0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1052l0 c1052l0 = (C1052l0) it.next();
            C1052l0.a aVarM4173k = C1052l0.a.m4173k(c1052l0);
            if (c1052l0.m4169k() == 5 && c1052l0.m4162d() != null) {
                aVarM4173k.m4187p(c1052l0.m4162d());
            }
            if (!c1052l0.m4167i().isEmpty() || !c1052l0.m4171m() || m2606O(aVarM4173k)) {
                arrayList.add(aVarM4173k.m4181h());
            }
        }
        m2612U("Issue capture request");
        this.f2592m.mo2708c(arrayList);
    }

    /* renamed from: w0 */
    public final Collection m2653w0(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC0701j.m2690b((UseCase) it.next(), this.f2605z));
        }
        return arrayList;
    }

    /* renamed from: x0 */
    public void m2654x0(InternalState internalState, CameraState.AbstractC0930a abstractC0930a) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (AbstractC2819a.m13261h()) {
            AbstractC2819a.m13263j("CX:C2State[" + this + "]", internalState.ordinal());
            if (abstractC0930a != null) {
                this.f2596q++;
            }
            if (this.f2596q > 0) {
                AbstractC2819a.m13263j("CX:C2StateErrorCode[" + this + "]", abstractC0930a != null ? abstractC0930a.mo3502d() : 0);
            }
        }
    }

    /* renamed from: y0 */
    public final void m2655y0(Collection collection) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Size sizeMo2694f;
        boolean zIsEmpty = this.f2580a.m4457h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        Rational rational = null;
        while (it.hasNext()) {
            AbstractC0701j abstractC0701j = (AbstractC0701j) it.next();
            if (!this.f2580a.m4464o(abstractC0701j.mo2696h())) {
                this.f2580a.m4467r(abstractC0701j.mo2696h(), abstractC0701j.mo2692d(), abstractC0701j.mo2695g(), abstractC0701j.mo2693e(), abstractC0701j.mo2691c());
                arrayList.add(abstractC0701j.mo2696h());
                if (abstractC0701j.mo2697i() == C1149l1.class && (sizeMo2694f = abstractC0701j.mo2694f()) != null) {
                    rational = new Rational(sizeMo2694f.getWidth(), sizeMo2694f.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m2612U("Use cases [" + TextUtils.join(AVFSCacheConstants.COMMA_SEP, arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.f2587h.m3327d0(true);
            this.f2587h.m3316U();
        }
        m2605N();
        m2603D0();
        m2602C0();
        m2647q0(false);
        if (this.f2584e == InternalState.OPENED) {
            m2637l0();
        } else {
            m2639m0();
        }
        if (rational != null) {
            this.f2587h.m3329e0(rational);
        }
    }

    /* renamed from: z0 */
    public final void m2656z0(Collection collection) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            AbstractC0701j abstractC0701j = (AbstractC0701j) it.next();
            if (this.f2580a.m4464o(abstractC0701j.mo2696h())) {
                this.f2580a.m4465p(abstractC0701j.mo2696h());
                arrayList.add(abstractC0701j.mo2696h());
                if (abstractC0701j.mo2697i() == C1149l1.class) {
                    z11 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m2612U("Use cases [" + TextUtils.join(AVFSCacheConstants.COMMA_SEP, arrayList) + "] now DETACHED for camera");
        if (z11) {
            this.f2587h.m3329e0(null);
        }
        m2605N();
        if (this.f2580a.m4458i().isEmpty()) {
            this.f2587h.m3333g0(false);
        } else {
            m2603D0();
        }
        if (this.f2580a.m4457h().isEmpty()) {
            this.f2587h.m3298B();
            m2647q0(false);
            this.f2587h.m3327d0(false);
            this.f2592m = m2627g0();
            m2608Q();
            return;
        }
        m2602C0();
        m2647q0(false);
        if (this.f2584e == InternalState.OPENED) {
            m2637l0();
        }
    }

    /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$h */
    public class C0699h {

        /* renamed from: a */
        public a f2618a;

        /* renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$h$a */
        public class a {

            /* renamed from: a */
            public final ScheduledFuture f2620a;

            /* renamed from: b */
            public final AtomicBoolean f2621b = new AtomicBoolean(false);

            public a() {
                this.f2620a = Camera2CameraImpl.this.f2583d.schedule(new Runnable() { // from class: androidx.camera.camera2.internal.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3035a.m2673d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* renamed from: c */
            public void m2672c() {
                this.f2621b.set(true);
                this.f2620a.cancel(true);
            }

            /* renamed from: d */
            public final void m2673d() {
                if (this.f2621b.getAndSet(true)) {
                    return;
                }
                Camera2CameraImpl.this.f2582c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.p0
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        this.f3055a.m2674e();
                    }
                });
            }

            /* renamed from: e */
            public final void m2674e() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                if (Camera2CameraImpl.this.f2584e == InternalState.OPENING) {
                    Camera2CameraImpl.this.m2612U("Camera onError timeout, reopen it.");
                    Camera2CameraImpl.this.m2649s0(InternalState.REOPENING);
                    Camera2CameraImpl.this.f2588i.m2680e();
                } else {
                    Camera2CameraImpl.this.m2612U("Camera skip reopen at state: " + Camera2CameraImpl.this.f2584e);
                }
            }

            /* renamed from: f */
            public boolean m2675f() {
                return this.f2621b.get();
            }
        }

        public C0699h() {
            this.f2618a = null;
        }

        /* renamed from: a */
        public void m2666a() {
            a aVar = this.f2618a;
            if (aVar != null) {
                aVar.m2672c();
            }
            this.f2618a = null;
        }

        /* renamed from: b */
        public void m2667b() {
            Camera2CameraImpl.this.m2612U("Camera receive onErrorCallback");
            m2666a();
        }

        /* renamed from: c */
        public boolean m2668c() {
            a aVar = this.f2618a;
            return (aVar == null || aVar.m2675f()) ? false : true;
        }

        /* renamed from: d */
        public void m2669d() {
            if (Camera2CameraImpl.this.f2584e != InternalState.OPENING) {
                Camera2CameraImpl.this.m2612U("Don't need the onError timeout handler.");
                return;
            }
            Camera2CameraImpl.this.m2612U("Camera waiting for onError.");
            m2666a();
            this.f2618a = new a();
        }

        public /* synthetic */ C0699h(Camera2CameraImpl camera2CameraImpl, C0692a c0692a) {
            this();
        }
    }
}
