package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.camera2.internal.C0899v;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import p047c1.C3499a;
import p047c1.C3501b;
import p174e1.C14114g;
import p174e1.C14117j;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.v */
/* loaded from: classes3.dex */
public class C0899v implements CameraControlInternal {

    /* renamed from: b */
    public final b f3131b;

    /* renamed from: c */
    public final Executor f3132c;

    /* renamed from: d */
    public final Object f3133d = new Object();

    /* renamed from: e */
    public final C0776z f3134e;

    /* renamed from: f */
    public final CameraControlInternal.InterfaceC0991b f3135f;

    /* renamed from: g */
    public final SessionConfig.C0998b f3136g;

    /* renamed from: h */
    public final C0909w3 f3137h;

    /* renamed from: i */
    public final C0804g5 f3138i;

    /* renamed from: j */
    public final C0916x4 f3139j;

    /* renamed from: k */
    public final C0809h3 f3140k;

    /* renamed from: l */
    public InterfaceC0818i5 f3141l;

    /* renamed from: m */
    public final C14114g f3142m;

    /* renamed from: n */
    public final C0924z0 f3143n;

    /* renamed from: o */
    public final C0718b5 f3144o;

    /* renamed from: p */
    public int f3145p;

    /* renamed from: q */
    public ImageCapture.InterfaceC0943i f3146q;

    /* renamed from: r */
    public volatile boolean f3147r;

    /* renamed from: s */
    public volatile int f3148s;

    /* renamed from: t */
    public final C3499a f3149t;

    /* renamed from: u */
    public final C3501b f3150u;

    /* renamed from: v */
    public final AtomicLong f3151v;

    /* renamed from: w */
    public volatile InterfaceFutureC11769o f3152w;

    /* renamed from: x */
    public int f3153x;

    /* renamed from: y */
    public long f3154y;

    /* renamed from: z */
    public final a f3155z;

    /* renamed from: androidx.camera.camera2.internal.v$a */
    public static final class a extends AbstractC1059n {

        /* renamed from: a */
        public Set f3156a = new HashSet();

        /* renamed from: b */
        public Map f3157b = new ArrayMap();

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: a */
        public void mo3350a(final int i11) {
            for (final AbstractC1059n abstractC1059n : this.f3156a) {
                try {
                    ((Executor) this.f3157b.get(abstractC1059n)).execute(new Runnable() { // from class: androidx.camera.camera2.internal.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1059n.mo3350a(i11);
                        }
                    });
                } catch (RejectedExecutionException e11) {
                    AbstractC0967c1.m3809d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e11);
                }
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(final int i11, final InterfaceC1071q interfaceC1071q) {
            for (final AbstractC1059n abstractC1059n : this.f3156a) {
                try {
                    ((Executor) this.f3157b.get(abstractC1059n)).execute(new Runnable() { // from class: androidx.camera.camera2.internal.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1059n.mo3351b(i11, interfaceC1071q);
                        }
                    });
                } catch (RejectedExecutionException e11) {
                    AbstractC0967c1.m3809d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e11);
                }
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: c */
        public void mo3352c(final int i11, final CameraCaptureFailure cameraCaptureFailure) {
            for (final AbstractC1059n abstractC1059n : this.f3156a) {
                try {
                    ((Executor) this.f3157b.get(abstractC1059n)).execute(new Runnable() { // from class: androidx.camera.camera2.internal.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1059n.mo3352c(i11, cameraCaptureFailure);
                        }
                    });
                } catch (RejectedExecutionException e11) {
                    AbstractC0967c1.m3809d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e11);
                }
            }
        }

        /* renamed from: h */
        public void m3353h(Executor executor, AbstractC1059n abstractC1059n) {
            this.f3156a.add(abstractC1059n);
            this.f3157b.put(abstractC1059n, executor);
        }

        /* renamed from: i */
        public void m3354i(AbstractC1059n abstractC1059n) {
            this.f3156a.remove(abstractC1059n);
            this.f3157b.remove(abstractC1059n);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.v$b */
    public static final class b extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a */
        public final Set f3158a = new HashSet();

        /* renamed from: b */
        public final Executor f3159b;

        public b(Executor executor) {
            this.f3159b = executor;
        }

        /* renamed from: a */
        public static /* synthetic */ void m3355a(b bVar, TotalCaptureResult totalCaptureResult) {
            bVar.getClass();
            HashSet hashSet = new HashSet();
            for (c cVar : bVar.f3158a) {
                if (cVar.mo3147a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            bVar.f3158a.removeAll(hashSet);
        }

        /* renamed from: b */
        public void m3356b(c cVar) {
            this.f3158a.add(cVar);
        }

        /* renamed from: c */
        public void m3357c(c cVar) {
            this.f3158a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f3159b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.w
                @Override // java.lang.Runnable
                public final void run() {
                    C0899v.b.m3355a(this.f3166a, totalCaptureResult);
                }
            });
        }
    }

    /* renamed from: androidx.camera.camera2.internal.v$c */
    public interface c {
        /* renamed from: a */
        boolean mo3147a(TotalCaptureResult totalCaptureResult);
    }

    public C0899v(C0776z c0776z, ScheduledExecutorService scheduledExecutorService, Executor executor, CameraControlInternal.InterfaceC0991b interfaceC0991b, C1034g2 c1034g2) {
        SessionConfig.C0998b c0998b = new SessionConfig.C0998b();
        this.f3136g = c0998b;
        this.f3145p = 0;
        this.f3147r = false;
        this.f3148s = 2;
        this.f3151v = new AtomicLong(0L);
        this.f3152w = AbstractC15002n.m52420p(null);
        this.f3153x = 1;
        this.f3154y = 0L;
        a aVar = new a();
        this.f3155z = aVar;
        this.f3134e = c0776z;
        this.f3135f = interfaceC0991b;
        this.f3132c = executor;
        this.f3144o = new C0718b5(executor);
        b bVar = new b(executor);
        this.f3131b = bVar;
        c0998b.m4005z(this.f3153x);
        c0998b.m3990j(C0871q2.m3235e(bVar));
        c0998b.m3990j(aVar);
        this.f3140k = new C0809h3(this, c0776z, executor);
        this.f3137h = new C0909w3(this, scheduledExecutorService, executor, c1034g2);
        this.f3138i = new C0804g5(this, c0776z, executor);
        this.f3139j = new C0916x4(this, c0776z, executor);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f3141l = new C0860o5(c0776z);
        } else {
            this.f3141l = new C0867p5();
        }
        this.f3149t = new C3499a(c1034g2);
        this.f3150u = new C3501b(c1034g2);
        this.f3142m = new C14114g(this, executor);
        this.f3143n = new C0924z0(this, c0776z, c1034g2, executor, scheduledExecutorService);
    }

    /* renamed from: N */
    public static int m3284N(C0776z c0776z, int i11) {
        int[] iArr = (int[]) c0776z.m3007a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return m3285X(i11, iArr) ? i11 : m3285X(1, iArr) ? 1 : 0;
    }

    /* renamed from: X */
    public static boolean m3285X(int i11, int[] iArr) {
        for (int i12 : iArr) {
            if (i11 == i12) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Y */
    public static boolean m3286Y(TotalCaptureResult totalCaptureResult, long j11) {
        Long l11;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof C1082s2) && (l11 = (Long) ((C1082s2) tag).m4269d("CameraControlSessionUpdateId")) != null && l11.longValue() >= j11;
    }

    /* renamed from: p */
    public static /* synthetic */ void m3287p() {
    }

    /* renamed from: q */
    public static /* synthetic */ void m3288q() {
    }

    /* renamed from: u */
    public static /* synthetic */ Object m3292u(C0899v c0899v, final long j11, final CallbackToFutureAdapter.C1421a c1421a) {
        c0899v.getClass();
        c0899v.m3346z(new c() { // from class: androidx.camera.camera2.internal.i
            @Override // androidx.camera.camera2.internal.C0899v.c
            /* renamed from: a */
            public final boolean mo3147a(TotalCaptureResult totalCaptureResult) {
                return C0899v.m3296y(j11, c1421a, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j11;
    }

    /* renamed from: v */
    public static /* synthetic */ Object m3293v(final C0899v c0899v, final CallbackToFutureAdapter.C1421a c1421a) {
        c0899v.f3132c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o
            @Override // java.lang.Runnable
            public final void run() {
                C0899v c0899v2 = this.f3033a;
                AbstractC15002n.m52424t(c0899v2.m3341k0(c0899v2.m3339j0()), c1421a);
            }
        });
        return "updateSessionConfigAsync";
    }

    /* renamed from: y */
    public static /* synthetic */ boolean m3296y(long j11, CallbackToFutureAdapter.C1421a c1421a, TotalCaptureResult totalCaptureResult) {
        if (!m3286Y(totalCaptureResult, j11)) {
            return false;
        }
        c1421a.m5632c(null);
        return true;
    }

    /* renamed from: A */
    public void m3297A(final Executor executor, final AbstractC1059n abstractC1059n) {
        this.f3132c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f2978a.f3155z.m3353h(executor, abstractC1059n);
            }
        });
    }

    /* renamed from: B */
    public void m3298B() {
        synchronized (this.f3133d) {
            try {
                int i11 = this.f3145p;
                if (i11 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f3145p = i11 - 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: C */
    public void m3299C(boolean z11) {
        this.f3147r = z11;
        if (!z11) {
            C1052l0.a aVar = new C1052l0.a();
            aVar.m4193v(this.f3153x);
            aVar.m4194w(true);
            C23288a.a aVar2 = new C23288a.a();
            aVar2.m73678f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m3309M(1)));
            aVar2.m73678f(CaptureRequest.FLASH_MODE, 0);
            aVar.m4178e(aVar2.m73675b());
            m3335h0(Collections.singletonList(aVar.m4181h()));
        }
        m3339j0();
    }

    /* renamed from: D */
    public Rect m3300D() {
        return this.f3138i.m3140g();
    }

    /* renamed from: E */
    public int m3301E() {
        return this.f3148s;
    }

    /* renamed from: F */
    public C0909w3 m3302F() {
        return this.f3137h;
    }

    /* renamed from: G */
    public int m3303G() {
        Integer num = (Integer) this.f3134e.m3007a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: H */
    public int m3304H() {
        Integer num = (Integer) this.f3134e.m3007a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: I */
    public int m3305I() {
        Integer num = (Integer) this.f3134e.m3007a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: J */
    public ImageCapture.InterfaceC0943i m3306J() {
        return this.f3146q;
    }

    /* renamed from: K */
    public SessionConfig m3307K() {
        this.f3136g.m4005z(this.f3153x);
        this.f3136g.m4001v(m3308L());
        this.f3136g.m3994n("CameraControlSessionUpdateId", Long.valueOf(this.f3154y));
        return this.f3136g.m3995o();
    }

    /* renamed from: L */
    public Config m3308L() {
        C23288a.a aVar = new C23288a.a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        Config.OptionPriority optionPriority = Config.OptionPriority.REQUIRED;
        aVar.m73679g(key, 1, optionPriority);
        this.f3137h.m3392n(aVar);
        this.f3149t.m15464a(aVar);
        this.f3138i.m3139e(aVar);
        int iM15466a = this.f3137h.m3381G() ? 5 : 1;
        if (this.f3147r) {
            aVar.m73679g(CaptureRequest.FLASH_MODE, 2, optionPriority);
        } else {
            int i11 = this.f3148s;
            if (i11 == 0) {
                iM15466a = this.f3150u.m15466a(2);
            } else if (i11 == 1) {
                iM15466a = 3;
            } else if (i11 == 2) {
                iM15466a = 1;
            }
        }
        aVar.m73679g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m3309M(iM15466a)), optionPriority);
        aVar.m73679g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(m3311P(1)), optionPriority);
        this.f3140k.m3161c(aVar);
        this.f3142m.m49868i(aVar);
        return aVar.m73675b();
    }

    /* renamed from: M */
    public int m3309M(int i11) {
        return m3284N(this.f3134e, i11);
    }

    /* renamed from: O */
    public int m3310O(int i11) {
        int[] iArr = (int[]) this.f3134e.m3007a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m3285X(i11, iArr)) {
            return i11;
        }
        if (m3285X(4, iArr)) {
            return 4;
        }
        return m3285X(1, iArr) ? 1 : 0;
    }

    /* renamed from: P */
    public final int m3311P(int i11) {
        int[] iArr = (int[]) this.f3134e.m3007a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return m3285X(i11, iArr) ? i11 : m3285X(1, iArr) ? 1 : 0;
    }

    /* renamed from: Q */
    public C0916x4 m3312Q() {
        return this.f3139j;
    }

    /* renamed from: R */
    public int m3313R() {
        int i11;
        synchronized (this.f3133d) {
            i11 = this.f3145p;
        }
        return i11;
    }

    /* renamed from: S */
    public C0804g5 m3314S() {
        return this.f3138i;
    }

    /* renamed from: T */
    public InterfaceC0818i5 m3315T() {
        return this.f3141l;
    }

    /* renamed from: U */
    public void m3316U() {
        synchronized (this.f3133d) {
            this.f3145p++;
        }
    }

    /* renamed from: V */
    public final boolean m3317V() {
        return m3313R() > 0;
    }

    /* renamed from: W */
    public boolean m3318W() {
        int iM2737e = this.f3144o.m2737e();
        AbstractC0967c1.m3806a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iM2737e);
        return iM2737e > 0;
    }

    /* renamed from: Z */
    public boolean m3319Z() {
        return this.f3147r;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: a */
    public void mo3320a(SessionConfig.C0998b c0998b) {
        this.f3141l.mo3195a(c0998b);
    }

    /* renamed from: a0 */
    public void m3321a0(c cVar) {
        this.f3131b.m3357c(cVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: b */
    public void mo3322b() {
        this.f3144o.m2736c();
    }

    /* renamed from: b0 */
    public void m3323b0(final AbstractC1059n abstractC1059n) {
        this.f3132c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f3073a.f3155z.m3354i(abstractC1059n);
            }
        });
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: c */
    public InterfaceFutureC11769o mo3324c(float f11) {
        return !m3317V() ? AbstractC15002n.m52418n(new CameraControl.OperationCanceledException("Camera is not active.")) : AbstractC15002n.m52423s(this.f3138i.m3143m(f11));
    }

    /* renamed from: c0 */
    public void m3325c0() {
        m3331f0(1);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: d */
    public InterfaceFutureC11769o mo3326d(final List list, final int i11, final int i12) {
        if (m3317V()) {
            final int iM3301E = m3301E();
            return C14992d.m52400a(AbstractC15002n.m52423s(this.f3152w)).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.j
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return this.f2961a.f3143n.m3443h(list, i11, iM3301E, i12);
                }
            }, this.f3132c);
        }
        AbstractC0967c1.m3817l("Camera2CameraControlImp", "Camera is not active.");
        return AbstractC15002n.m52418n(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    /* renamed from: d0 */
    public void m3327d0(boolean z11) {
        AbstractC0967c1.m3806a("Camera2CameraControlImp", "setActive: isActive = " + z11);
        this.f3137h.m3382J(z11);
        this.f3138i.m3142l(z11);
        this.f3139j.m3431g(z11);
        this.f3140k.m3160b(z11);
        this.f3142m.m49874o(z11);
        if (z11) {
            return;
        }
        this.f3146q = null;
        this.f3144o.m2739h();
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: e */
    public InterfaceFutureC11769o mo3328e(float f11) {
        return !m3317V() ? AbstractC15002n.m52418n(new CameraControl.OperationCanceledException("Camera is not active.")) : AbstractC15002n.m52423s(this.f3138i.m3144n(f11));
    }

    /* renamed from: e0 */
    public void m3329e0(Rational rational) {
        this.f3137h.m3383K(rational);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: f */
    public Rect mo3330f() {
        Rect rect = (Rect) this.f3134e.m3007a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, SecExceptionCode.SEC_ERROR_ORANGE) : (Rect) AbstractC1614i.m7168g(rect);
    }

    /* renamed from: f0 */
    public void m3331f0(int i11) {
        this.f3153x = i11;
        this.f3137h.m3384L(i11);
        this.f3143n.m3442g(this.f3153x);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: g */
    public void mo3332g(int i11) {
        if (!m3317V()) {
            AbstractC0967c1.m3817l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f3148s = i11;
        AbstractC0967c1.m3806a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f3148s);
        InterfaceC0818i5 interfaceC0818i5 = this.f3141l;
        boolean z11 = true;
        if (this.f3148s != 1 && this.f3148s != 0) {
            z11 = false;
        }
        interfaceC0818i5.mo3197c(z11);
        this.f3152w = m3337i0();
    }

    /* renamed from: g0 */
    public void m3333g0(boolean z11) {
        this.f3141l.mo3198d(z11);
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: h */
    public InterfaceFutureC11769o mo3334h(boolean z11) {
        return !m3317V() ? AbstractC15002n.m52418n(new CameraControl.OperationCanceledException("Camera is not active.")) : AbstractC15002n.m52423s(this.f3139j.m3428d(z11));
    }

    /* renamed from: h0 */
    public void m3335h0(List list) {
        this.f3135f.mo2665b(list);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: i */
    public Config mo3336i() {
        return this.f3142m.m49873n();
    }

    /* renamed from: i0 */
    public InterfaceFutureC11769o m3337i0() {
        return AbstractC15002n.m52423s(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.m
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0899v.m3293v(this.f2999a, c1421a);
            }
        }));
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: j */
    public InterfaceFutureC11769o mo3338j(FocusMeteringAction focusMeteringAction) {
        return !m3317V() ? AbstractC15002n.m52418n(new CameraControl.OperationCanceledException("Camera is not active.")) : AbstractC15002n.m52423s(this.f3137h.m3386N(focusMeteringAction));
    }

    /* renamed from: j0 */
    public long m3339j0() {
        this.f3154y = this.f3151v.getAndIncrement();
        this.f3135f.mo2664a();
        return this.f3154y;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: k */
    public void mo3340k() {
        this.f3144o.m2738f();
    }

    /* renamed from: k0 */
    public final InterfaceFutureC11769o m3341k0(final long j11) {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.q
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0899v.m3292u(this.f3061a, j11, c1421a);
            }
        });
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: l */
    public void mo3342l(Config config) {
        this.f3142m.m49866g(C14117j.a.m49881d(config).m49882c()).mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.l
            @Override // java.lang.Runnable
            public final void run() {
                C0899v.m3287p();
            }
        }, AbstractC1101a.m4330a());
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: m */
    public InterfaceFutureC11769o mo3343m(final int i11, final int i12) {
        if (m3317V()) {
            final int iM3301E = m3301E();
            return C14992d.m52400a(AbstractC15002n.m52423s(this.f3152w)).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.p
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return AbstractC15002n.m52420p(this.f3051a.f3143n.m3440c(i11, iM3301E, i12));
                }
            }, this.f3132c);
        }
        AbstractC0967c1.m3817l("Camera2CameraControlImp", "Camera is not active.");
        return AbstractC15002n.m52418n(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: n */
    public void mo3344n(ImageCapture.InterfaceC0943i interfaceC0943i) {
        this.f3146q = interfaceC0943i;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: o */
    public void mo3345o() {
        this.f3142m.m49869j().mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.n
            @Override // java.lang.Runnable
            public final void run() {
                C0899v.m3288q();
            }
        }, AbstractC1101a.m4330a());
    }

    /* renamed from: z */
    public void m3346z(c cVar) {
        this.f3131b.m3356b(cVar);
    }
}
