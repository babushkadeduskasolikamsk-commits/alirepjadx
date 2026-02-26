package androidx.camera.camera2.internal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Rational;
import androidx.camera.camera2.internal.C0899v;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.C0983g1;
import androidx.camera.core.C1196x;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p047c1.C3513m;
import p254h1.AbstractC15002n;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.w3 */
/* loaded from: classes3.dex */
public class C0909w3 {

    /* renamed from: x */
    public static final MeteringRectangle[] f3171x = new MeteringRectangle[0];

    /* renamed from: a */
    public final C0899v f3172a;

    /* renamed from: b */
    public final Executor f3173b;

    /* renamed from: c */
    public final ScheduledExecutorService f3174c;

    /* renamed from: f */
    public final C3513m f3177f;

    /* renamed from: i */
    public ScheduledFuture f3180i;

    /* renamed from: j */
    public ScheduledFuture f3181j;

    /* renamed from: q */
    public MeteringRectangle[] f3188q;

    /* renamed from: r */
    public MeteringRectangle[] f3189r;

    /* renamed from: s */
    public MeteringRectangle[] f3190s;

    /* renamed from: t */
    public CallbackToFutureAdapter.C1421a f3191t;

    /* renamed from: u */
    public CallbackToFutureAdapter.C1421a f3192u;

    /* renamed from: v */
    public boolean f3193v;

    /* renamed from: w */
    public C0899v.c f3194w;

    /* renamed from: d */
    public volatile boolean f3175d = false;

    /* renamed from: e */
    public volatile Rational f3176e = null;

    /* renamed from: g */
    public boolean f3178g = false;

    /* renamed from: h */
    public Integer f3179h = 0;

    /* renamed from: k */
    public long f3182k = 0;

    /* renamed from: l */
    public boolean f3183l = false;

    /* renamed from: m */
    public boolean f3184m = false;

    /* renamed from: n */
    public int f3185n = 1;

    /* renamed from: o */
    public C0899v.c f3186o = null;

    /* renamed from: p */
    public C0899v.c f3187p = null;

    /* renamed from: androidx.camera.camera2.internal.w3$a */
    public class a extends AbstractC1059n {

        /* renamed from: a */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f3195a;

        public a(CallbackToFutureAdapter.C1421a c1421a) {
            this.f3195a = c1421a;
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: a */
        public void mo3350a(int i11) {
            CallbackToFutureAdapter.C1421a c1421a = this.f3195a;
            if (c1421a != null) {
                c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
            CallbackToFutureAdapter.C1421a c1421a = this.f3195a;
            if (c1421a != null) {
                c1421a.m5632c(interfaceC1071q);
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: c */
        public void mo3352c(int i11, CameraCaptureFailure cameraCaptureFailure) {
            CallbackToFutureAdapter.C1421a c1421a = this.f3195a;
            if (c1421a != null) {
                c1421a.m5635f(new CameraControlInternal.CameraControlException(cameraCaptureFailure));
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.w3$b */
    public class b extends AbstractC1059n {

        /* renamed from: a */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f3197a;

        public b(CallbackToFutureAdapter.C1421a c1421a) {
            this.f3197a = c1421a;
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: a */
        public void mo3350a(int i11) {
            CallbackToFutureAdapter.C1421a c1421a = this.f3197a;
            if (c1421a != null) {
                c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
            if (this.f3197a != null) {
                AbstractC0967c1.m3806a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f3197a.m5632c(null);
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: c */
        public void mo3352c(int i11, CameraCaptureFailure cameraCaptureFailure) {
            CallbackToFutureAdapter.C1421a c1421a = this.f3197a;
            if (c1421a != null) {
                c1421a.m5635f(new CameraControlInternal.CameraControlException(cameraCaptureFailure));
            }
        }
    }

    public C0909w3(C0899v c0899v, ScheduledExecutorService scheduledExecutorService, Executor executor, C1034g2 c1034g2) {
        MeteringRectangle[] meteringRectangleArr = f3171x;
        this.f3188q = meteringRectangleArr;
        this.f3189r = meteringRectangleArr;
        this.f3190s = meteringRectangleArr;
        this.f3191t = null;
        this.f3192u = null;
        this.f3193v = false;
        this.f3194w = null;
        this.f3172a = c0899v;
        this.f3173b = executor;
        this.f3174c = scheduledExecutorService;
        this.f3177f = new C3513m(c1034g2);
    }

    /* renamed from: C */
    public static PointF m3360C(C0983g1 c0983g1, Rational rational, Rational rational2, int i11, C3513m c3513m) {
        if (c0983g1.m3859b() != null) {
            rational2 = c0983g1.m3859b();
        }
        PointF pointFM15482a = c3513m.m15482a(c0983g1, i11);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointFM15482a.y = (((float) ((fDoubleValue - 1.0d) / 2.0d)) + pointFM15482a.y) * (1.0f / fDoubleValue);
                return pointFM15482a;
            }
            float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
            pointFM15482a.x = (((float) ((fDoubleValue2 - 1.0d) / 2.0d)) + pointFM15482a.x) * (1.0f / fDoubleValue2);
        }
        return pointFM15482a;
    }

    /* renamed from: D */
    public static MeteringRectangle m3361D(C0983g1 c0983g1, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iM3858a = ((int) (c0983g1.m3858a() * rect.width())) / 2;
        int iM3858a2 = ((int) (c0983g1.m3858a() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iM3858a, iHeight - iM3858a2, iWidth + iM3858a, iHeight + iM3858a2);
        rect2.left = m3363I(rect2.left, rect.right, rect.left);
        rect2.right = m3363I(rect2.right, rect.right, rect.left);
        rect2.top = m3363I(rect2.top, rect.bottom, rect.top);
        rect2.bottom = m3363I(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    /* renamed from: H */
    public static boolean m3362H(C0983g1 c0983g1) {
        return c0983g1.m3860c() >= 0.0f && c0983g1.m3860c() <= 1.0f && c0983g1.m3861d() >= 0.0f && c0983g1.m3861d() <= 1.0f;
    }

    /* renamed from: I */
    public static int m3363I(int i11, int i12, int i13) {
        return Math.min(Math.max(i11, i13), i12);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m3364a(C0909w3 c0909w3, int i11, long j11, TotalCaptureResult totalCaptureResult) {
        c0909w3.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i11 || !C0899v.m3286Y(totalCaptureResult, j11)) {
            return false;
        }
        c0909w3.m3398t();
        return true;
    }

    /* renamed from: b */
    public static /* synthetic */ void m3365b(C0909w3 c0909w3, boolean z11, CallbackToFutureAdapter.C1421a c1421a) {
        c0909w3.f3172a.m3321a0(c0909w3.f3194w);
        c0909w3.f3193v = z11;
        c0909w3.m3401w(c1421a);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m3366c(final C0909w3 c0909w3, final FocusMeteringAction focusMeteringAction, final long j11, final CallbackToFutureAdapter.C1421a c1421a) {
        c0909w3.f3173b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.u3
            @Override // java.lang.Runnable
            public final void run() {
                this.f3125a.m3388P(c1421a, focusMeteringAction, j11);
            }
        });
        return "startFocusAndMetering";
    }

    /* renamed from: f */
    public static /* synthetic */ Object m3369f(final C0909w3 c0909w3, final boolean z11, final CallbackToFutureAdapter.C1421a c1421a) {
        c0909w3.f3173b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.q3
            @Override // java.lang.Runnable
            public final void run() {
                C0909w3.m3365b(this.f3066a, z11, c1421a);
            }
        });
        return "enableExternalFlashAeMode";
    }

    /* renamed from: h */
    public static /* synthetic */ boolean m3371h(C0909w3 c0909w3, long j11, CallbackToFutureAdapter.C1421a c1421a, TotalCaptureResult totalCaptureResult) {
        c0909w3.getClass();
        boolean z11 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        AbstractC0967c1.m3806a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z11);
        if (z11 != c0909w3.f3193v || !C0899v.m3286Y(totalCaptureResult, j11)) {
            return false;
        }
        AbstractC0967c1.m3806a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z11);
        if (c1421a != null) {
            c1421a.m5632c(null);
        }
        return true;
    }

    /* renamed from: i */
    public static /* synthetic */ Object m3372i(final C0909w3 c0909w3, final CallbackToFutureAdapter.C1421a c1421a) {
        c0909w3.f3173b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.r3
            @Override // java.lang.Runnable
            public final void run() {
                this.f3077a.m3390R(c1421a);
            }
        });
        return "triggerAePrecapture";
    }

    /* renamed from: j */
    public static /* synthetic */ void m3373j(C0909w3 c0909w3, long j11) {
        if (j11 == c0909w3.f3182k) {
            c0909w3.f3184m = false;
            c0909w3.m3397s(false);
        }
    }

    /* renamed from: k */
    public static /* synthetic */ boolean m3374k(C0909w3 c0909w3, boolean z11, long j11, TotalCaptureResult totalCaptureResult) {
        c0909w3.getClass();
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (c0909w3.m3385M()) {
            if (!z11 || num == null) {
                c0909w3.f3184m = true;
                c0909w3.f3183l = true;
            } else if (c0909w3.f3179h.intValue() == 3) {
                if (num.intValue() == 4) {
                    c0909w3.f3184m = true;
                    c0909w3.f3183l = true;
                } else if (num.intValue() == 5) {
                    c0909w3.f3184m = false;
                    c0909w3.f3183l = true;
                }
            }
        }
        if (c0909w3.f3183l && C0899v.m3286Y(totalCaptureResult, j11)) {
            c0909w3.m3397s(c0909w3.f3184m);
            return true;
        }
        if (!c0909w3.f3179h.equals(num) && num != null) {
            c0909w3.f3179h = num;
        }
        return false;
    }

    /* renamed from: l */
    public static /* synthetic */ void m3375l(C0909w3 c0909w3, long j11) {
        if (j11 == c0909w3.f3182k) {
            c0909w3.m3395q();
        }
    }

    /* renamed from: A */
    public int m3377A() {
        return this.f3185n != 3 ? 4 : 3;
    }

    /* renamed from: B */
    public final Rational m3378B() {
        if (this.f3176e != null) {
            return this.f3176e;
        }
        Rect rectM3300D = this.f3172a.m3300D();
        return new Rational(rectM3300D.width(), rectM3300D.height());
    }

    /* renamed from: E */
    public final List m3379E(List list, int i11, Rational rational, Rect rect, int i12) {
        if (list.isEmpty() || i11 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0983g1 c0983g1 = (C0983g1) it.next();
            if (arrayList.size() == i11) {
                break;
            }
            if (m3362H(c0983g1)) {
                MeteringRectangle meteringRectangleM3361D = m3361D(c0983g1, m3360C(c0983g1, rational2, rational, i12, this.f3177f), rect);
                if (meteringRectangleM3361D.getWidth() != 0 && meteringRectangleM3361D.getHeight() != 0) {
                    arrayList.add(meteringRectangleM3361D);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: F */
    public final boolean m3380F() {
        return this.f3172a.m3310O(1) == 1;
    }

    /* renamed from: G */
    public boolean m3381G() {
        return this.f3193v;
    }

    /* renamed from: J */
    public void m3382J(boolean z11) {
        if (z11 == this.f3175d) {
            return;
        }
        this.f3175d = z11;
        if (this.f3175d) {
            return;
        }
        m3395q();
    }

    /* renamed from: K */
    public void m3383K(Rational rational) {
        this.f3176e = rational;
    }

    /* renamed from: L */
    public void m3384L(int i11) {
        this.f3185n = i11;
    }

    /* renamed from: M */
    public final boolean m3385M() {
        return this.f3188q.length > 0;
    }

    /* renamed from: N */
    public InterfaceFutureC11769o m3386N(FocusMeteringAction focusMeteringAction) {
        return m3387O(focusMeteringAction, 5000L);
    }

    /* renamed from: O */
    public InterfaceFutureC11769o m3387O(final FocusMeteringAction focusMeteringAction, final long j11) {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.t3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0909w3.m3366c(this.f3117a, focusMeteringAction, j11, c1421a);
            }
        });
    }

    /* renamed from: P */
    public void m3388P(CallbackToFutureAdapter.C1421a c1421a, FocusMeteringAction focusMeteringAction, long j11) {
        if (!this.f3175d) {
            c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        Rect rectM3300D = this.f3172a.m3300D();
        Rational rationalM3378B = m3378B();
        List listM3379E = m3379E(focusMeteringAction.m3526c(), this.f3172a.m3304H(), rationalM3378B, rectM3300D, 1);
        List listM3379E2 = m3379E(focusMeteringAction.m3525b(), this.f3172a.m3303G(), rationalM3378B, rectM3300D, 2);
        List listM3379E3 = m3379E(focusMeteringAction.m3527d(), this.f3172a.m3305I(), rationalM3378B, rectM3300D, 4);
        if (listM3379E.isEmpty() && listM3379E2.isEmpty() && listM3379E3.isEmpty()) {
            c1421a.m5635f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        m3403y("Cancelled by another startFocusAndMetering()");
        m3404z("Cancelled by another startFocusAndMetering()");
        m3399u();
        this.f3191t = c1421a;
        MeteringRectangle[] meteringRectangleArr = f3171x;
        m3402x((MeteringRectangle[]) listM3379E.toArray(meteringRectangleArr), (MeteringRectangle[]) listM3379E2.toArray(meteringRectangleArr), (MeteringRectangle[]) listM3379E3.toArray(meteringRectangleArr), focusMeteringAction, j11);
    }

    /* renamed from: Q */
    public InterfaceFutureC11769o m3389Q() {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.p3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0909w3.m3372i(this.f3059a, c1421a);
            }
        });
    }

    /* renamed from: R */
    public void m3390R(CallbackToFutureAdapter.C1421a c1421a) {
        AbstractC0967c1.m3806a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f3175d) {
            if (c1421a != null) {
                c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        C1052l0.a aVar = new C1052l0.a();
        aVar.m4193v(this.f3185n);
        aVar.m4194w(true);
        C23288a.a aVar2 = new C23288a.a();
        aVar2.m73678f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar.m4178e(aVar2.m73675b());
        aVar.m4176c(new b(c1421a));
        this.f3172a.m3335h0(Collections.singletonList(aVar.m4181h()));
    }

    /* renamed from: S */
    public void m3391S(CallbackToFutureAdapter.C1421a c1421a, boolean z11) {
        if (!this.f3175d) {
            if (c1421a != null) {
                c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        C1052l0.a aVar = new C1052l0.a();
        aVar.m4193v(this.f3185n);
        aVar.m4194w(true);
        C23288a.a aVar2 = new C23288a.a();
        aVar2.m73678f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z11) {
            aVar2.m73679g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f3172a.m3309M(1)), Config.OptionPriority.HIGH_PRIORITY_REQUIRED);
        }
        aVar.m4178e(aVar2.m73675b());
        aVar.m4176c(new a(c1421a));
        this.f3172a.m3335h0(Collections.singletonList(aVar.m4181h()));
    }

    /* renamed from: n */
    public void m3392n(C23288a.a aVar) {
        int iM3377A = this.f3178g ? 1 : m3377A();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Object objValueOf = Integer.valueOf(this.f3172a.m3310O(iM3377A));
        Config.OptionPriority optionPriority = Config.OptionPriority.REQUIRED;
        aVar.m73679g(key, objValueOf, optionPriority);
        MeteringRectangle[] meteringRectangleArr = this.f3188q;
        if (meteringRectangleArr.length != 0) {
            aVar.m73679g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, optionPriority);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f3189r;
        if (meteringRectangleArr2.length != 0) {
            aVar.m73679g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, optionPriority);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f3190s;
        if (meteringRectangleArr3.length != 0) {
            aVar.m73679g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, optionPriority);
        }
    }

    /* renamed from: o */
    public void m3393o(boolean z11, boolean z12) {
        if (this.f3175d) {
            C1052l0.a aVar = new C1052l0.a();
            aVar.m4194w(true);
            aVar.m4193v(this.f3185n);
            C23288a.a aVar2 = new C23288a.a();
            if (z11) {
                aVar2.m73678f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (Build.VERSION.SDK_INT >= 23 && z12) {
                aVar2.m73678f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.m4178e(aVar2.m73675b());
            this.f3172a.m3335h0(Collections.singletonList(aVar.m4181h()));
        }
    }

    /* renamed from: p */
    public void m3394p(CallbackToFutureAdapter.C1421a c1421a) {
        m3404z("Cancelled by another cancelFocusAndMetering()");
        m3403y("Cancelled by cancelFocusAndMetering()");
        this.f3192u = c1421a;
        m3399u();
        m3396r();
        if (m3385M()) {
            m3393o(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f3171x;
        this.f3188q = meteringRectangleArr;
        this.f3189r = meteringRectangleArr;
        this.f3190s = meteringRectangleArr;
        this.f3178g = false;
        final long jM3339j0 = this.f3172a.m3339j0();
        if (this.f3192u != null) {
            final int iM3310O = this.f3172a.m3310O(m3377A());
            C0899v.c cVar = new C0899v.c() { // from class: androidx.camera.camera2.internal.v3
                @Override // androidx.camera.camera2.internal.C0899v.c
                /* renamed from: a */
                public final boolean mo3147a(TotalCaptureResult totalCaptureResult) {
                    return C0909w3.m3364a(this.f3162a, iM3310O, jM3339j0, totalCaptureResult);
                }
            };
            this.f3187p = cVar;
            this.f3172a.m3346z(cVar);
        }
    }

    /* renamed from: q */
    public void m3395q() {
        m3394p(null);
    }

    /* renamed from: r */
    public final void m3396r() {
        ScheduledFuture scheduledFuture = this.f3181j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f3181j = null;
        }
    }

    /* renamed from: s */
    public void m3397s(boolean z11) {
        m3396r();
        CallbackToFutureAdapter.C1421a c1421a = this.f3191t;
        if (c1421a != null) {
            c1421a.m5632c(C1196x.m4724a(z11));
            this.f3191t = null;
        }
    }

    /* renamed from: t */
    public final void m3398t() {
        CallbackToFutureAdapter.C1421a c1421a = this.f3192u;
        if (c1421a != null) {
            c1421a.m5632c(null);
            this.f3192u = null;
        }
    }

    /* renamed from: u */
    public final void m3399u() {
        ScheduledFuture scheduledFuture = this.f3180i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f3180i = null;
        }
    }

    /* renamed from: v */
    public InterfaceFutureC11769o m3400v(final boolean z11) {
        return Build.VERSION.SDK_INT < 28 ? AbstractC15002n.m52420p(null) : this.f3172a.m3309M(5) != 5 ? AbstractC15002n.m52420p(null) : CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.n3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0909w3.m3369f(this.f3014a, z11, c1421a);
            }
        });
    }

    /* renamed from: w */
    public final void m3401w(final CallbackToFutureAdapter.C1421a c1421a) {
        if (!this.f3175d) {
            if (c1421a != null) {
                c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
            }
        } else {
            final long jM3339j0 = this.f3172a.m3339j0();
            C0899v.c cVar = new C0899v.c() { // from class: androidx.camera.camera2.internal.s3
                @Override // androidx.camera.camera2.internal.C0899v.c
                /* renamed from: a */
                public final boolean mo3147a(TotalCaptureResult totalCaptureResult) {
                    return C0909w3.m3371h(this.f3107a, jM3339j0, c1421a, totalCaptureResult);
                }
            };
            this.f3194w = cVar;
            this.f3172a.m3346z(cVar);
        }
    }

    /* renamed from: x */
    public final void m3402x(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, FocusMeteringAction focusMeteringAction, long j11) {
        final long jM3339j0;
        this.f3172a.m3321a0(this.f3186o);
        m3399u();
        m3396r();
        this.f3188q = meteringRectangleArr;
        this.f3189r = meteringRectangleArr2;
        this.f3190s = meteringRectangleArr3;
        if (m3385M()) {
            this.f3178g = true;
            this.f3183l = false;
            this.f3184m = false;
            jM3339j0 = this.f3172a.m3339j0();
            m3391S(null, true);
        } else {
            this.f3178g = false;
            this.f3183l = true;
            this.f3184m = false;
            jM3339j0 = this.f3172a.m3339j0();
        }
        this.f3179h = 0;
        final boolean zM3380F = m3380F();
        C0899v.c cVar = new C0899v.c() { // from class: androidx.camera.camera2.internal.k3
            @Override // androidx.camera.camera2.internal.C0899v.c
            /* renamed from: a */
            public final boolean mo3147a(TotalCaptureResult totalCaptureResult) {
                return C0909w3.m3374k(this.f2985a, zM3380F, jM3339j0, totalCaptureResult);
            }
        };
        this.f3186o = cVar;
        this.f3172a.m3346z(cVar);
        final long j12 = this.f3182k + 1;
        this.f3182k = j12;
        Runnable runnable = new Runnable() { // from class: androidx.camera.camera2.internal.l3
            @Override // java.lang.Runnable
            public final void run() {
                C0909w3 c0909w3 = this.f2996a;
                c0909w3.f3173b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0909w3.m3373j(c0909w3, j);
                    }
                });
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.f3174c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f3181j = scheduledExecutorService.schedule(runnable, j11, timeUnit);
        if (focusMeteringAction.m3528e()) {
            this.f3180i = this.f3174c.schedule(new Runnable() { // from class: androidx.camera.camera2.internal.m3
                @Override // java.lang.Runnable
                public final void run() {
                    C0909w3 c0909w3 = this.f3003a;
                    c0909w3.f3173b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.j3
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0909w3.m3375l(this.f2974a, j);
                        }
                    });
                }
            }, focusMeteringAction.m3524a(), timeUnit);
        }
    }

    /* renamed from: y */
    public final void m3403y(String str) {
        this.f3172a.m3321a0(this.f3186o);
        CallbackToFutureAdapter.C1421a c1421a = this.f3191t;
        if (c1421a != null) {
            c1421a.m5635f(new CameraControl.OperationCanceledException(str));
            this.f3191t = null;
        }
    }

    /* renamed from: z */
    public final void m3404z(String str) {
        this.f3172a.m3321a0(this.f3187p);
        CallbackToFutureAdapter.C1421a c1421a = this.f3192u;
        if (c1421a != null) {
            c1421a.m5635f(new CameraControl.OperationCanceledException(str));
            this.f3192u = null;
        }
    }
}
