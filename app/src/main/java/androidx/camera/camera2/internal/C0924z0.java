package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.C0899v;
import androidx.camera.camera2.internal.C0924z0;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.AbstractC1072q0;
import androidx.camera.core.impl.AbstractC1075r;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p047c1.AbstractC3507g;
import p047c1.C3500a0;
import p047c1.C3502b0;
import p047c1.C3515o;
import p204f1.InterfaceC14364k;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p315j$.util.Objects;
import p632u0.InterfaceC21967a;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.z0 */
/* loaded from: classes3.dex */
public class C0924z0 {

    /* renamed from: a */
    public final C0899v f3232a;

    /* renamed from: b */
    public final C3502b0 f3233b;

    /* renamed from: c */
    public final boolean f3234c;

    /* renamed from: d */
    public final C1034g2 f3235d;

    /* renamed from: e */
    public final Executor f3236e;

    /* renamed from: f */
    public final ScheduledExecutorService f3237f;

    /* renamed from: g */
    public final boolean f3238g;

    /* renamed from: h */
    public int f3239h = 1;

    /* renamed from: androidx.camera.camera2.internal.z0$a */
    public static class a implements e {

        /* renamed from: a */
        public final C0899v f3240a;

        /* renamed from: b */
        public final C3515o f3241b;

        /* renamed from: c */
        public final int f3242c;

        /* renamed from: d */
        public boolean f3243d = false;

        public a(C0899v c0899v, int i11, C3515o c3515o) {
            this.f3240a = c0899v;
            this.f3242c = i11;
            this.f3241b = c3515o;
        }

        /* renamed from: e */
        public static /* synthetic */ Object m3445e(a aVar, CallbackToFutureAdapter.C1421a c1421a) {
            aVar.f3240a.m3302F().m3390R(c1421a);
            aVar.f3241b.m15487b();
            return "AePreCapture";
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: a */
        public InterfaceFutureC11769o mo3446a(TotalCaptureResult totalCaptureResult) {
            if (!C0924z0.m3436e(this.f3242c, totalCaptureResult)) {
                return AbstractC15002n.m52420p(Boolean.FALSE);
            }
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "Trigger AE");
            this.f3243d = true;
            return C14992d.m52400a(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.x0
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C0924z0.a.m3445e(this.f3211a, c1421a);
                }
            })).m52403e(new InterfaceC21967a() { // from class: androidx.camera.camera2.internal.y0
                @Override // p632u0.InterfaceC21967a
                public final Object apply(Object obj) {
                    return Boolean.TRUE;
                }
            }, AbstractC1101a.m4330a());
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: b */
        public boolean mo3447b() {
            return this.f3242c == 0;
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: c */
        public void mo3448c() {
            if (this.f3243d) {
                AbstractC0967c1.m3806a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f3240a.m3302F().m3393o(false, true);
                this.f3241b.m15486a();
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.z0$b */
    public static class b implements e {

        /* renamed from: a */
        public final C0899v f3244a;

        /* renamed from: b */
        public boolean f3245b = false;

        public b(C0899v c0899v) {
            this.f3244a = c0899v;
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: a */
        public InterfaceFutureC11769o mo3446a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            int iIntValue;
            InterfaceFutureC11769o interfaceFutureC11769oM52420p = AbstractC15002n.m52420p(Boolean.TRUE);
            if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
                AbstractC0967c1.m3806a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    AbstractC0967c1.m3806a("Camera2CapturePipeline", "Trigger AF");
                    this.f3245b = true;
                    this.f3244a.m3302F().m3391S(null, false);
                }
            }
            return interfaceFutureC11769oM52420p;
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: b */
        public boolean mo3447b() {
            return true;
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: c */
        public void mo3448c() {
            if (this.f3245b) {
                AbstractC0967c1.m3806a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f3244a.m3302F().m3393o(true, false);
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.z0$c */
    public static class c implements InterfaceC14364k {

        /* renamed from: a */
        public final Executor f3246a;

        /* renamed from: b */
        public final d f3247b;

        /* renamed from: c */
        public int f3248c;

        public c(d dVar, Executor executor, int i11) {
            this.f3247b = dVar;
            this.f3246a = executor;
            this.f3248c = i11;
        }

        /* renamed from: c */
        public static /* synthetic */ Object m3449c(c cVar, CallbackToFutureAdapter.C1421a c1421a) {
            cVar.f3247b.m3462j();
            c1421a.m5632c(null);
            return "invokePostCaptureFuture";
        }

        /* renamed from: d */
        public static /* synthetic */ Void m3450d(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // p204f1.InterfaceC14364k
        /* renamed from: a */
        public InterfaceFutureC11769o mo3451a() {
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "invokePreCapture");
            return C14992d.m52400a(this.f3247b.m3463k(this.f3248c)).m52403e(new InterfaceC21967a() { // from class: androidx.camera.camera2.internal.b1
                @Override // p632u0.InterfaceC21967a
                public final Object apply(Object obj) {
                    return C0924z0.c.m3450d((TotalCaptureResult) obj);
                }
            }, this.f3246a);
        }

        @Override // p204f1.InterfaceC14364k
        /* renamed from: b */
        public InterfaceFutureC11769o mo3452b() {
            return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.a1
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C0924z0.c.m3449c(this.f2662a, c1421a);
                }
            });
        }
    }

    /* renamed from: androidx.camera.camera2.internal.z0$d */
    public static class d {

        /* renamed from: j */
        public static final long f3249j;

        /* renamed from: k */
        public static final long f3250k;

        /* renamed from: a */
        public final int f3251a;

        /* renamed from: b */
        public final Executor f3252b;

        /* renamed from: c */
        public final ScheduledExecutorService f3253c;

        /* renamed from: d */
        public final C0899v f3254d;

        /* renamed from: e */
        public final C3515o f3255e;

        /* renamed from: f */
        public final boolean f3256f;

        /* renamed from: g */
        public long f3257g = f3249j;

        /* renamed from: h */
        public final List f3258h = new ArrayList();

        /* renamed from: i */
        public final e f3259i = new a();

        /* renamed from: androidx.camera.camera2.internal.z0$d$a */
        public class a implements e {
            public a() {
            }

            @Override // androidx.camera.camera2.internal.C0924z0.e
            /* renamed from: a */
            public InterfaceFutureC11769o mo3446a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator it = d.this.f3258h.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e) it.next()).mo3446a(totalCaptureResult));
                }
                return AbstractC15002n.m52428x(AbstractC15002n.m52415k(arrayList), new InterfaceC21967a() { // from class: androidx.camera.camera2.internal.i1
                    @Override // p632u0.InterfaceC21967a
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
                    }
                }, AbstractC1101a.m4330a());
            }

            @Override // androidx.camera.camera2.internal.C0924z0.e
            /* renamed from: b */
            public boolean mo3447b() {
                Iterator it = d.this.f3258h.iterator();
                while (it.hasNext()) {
                    if (((e) it.next()).mo3447b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // androidx.camera.camera2.internal.C0924z0.e
            /* renamed from: c */
            public void mo3448c() {
                Iterator it = d.this.f3258h.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).mo3448c();
                }
            }
        }

        /* renamed from: androidx.camera.camera2.internal.z0$d$b */
        public class b extends AbstractC1059n {

            /* renamed from: a */
            public final /* synthetic */ CallbackToFutureAdapter.C1421a f3261a;

            public b(CallbackToFutureAdapter.C1421a c1421a) {
                this.f3261a = c1421a;
            }

            @Override // androidx.camera.core.impl.AbstractC1059n
            /* renamed from: a */
            public void mo3350a(int i11) {
                this.f3261a.m5635f(new ImageCaptureException(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // androidx.camera.core.impl.AbstractC1059n
            /* renamed from: b */
            public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
                this.f3261a.m5632c(null);
            }

            @Override // androidx.camera.core.impl.AbstractC1059n
            /* renamed from: c */
            public void mo3352c(int i11, CameraCaptureFailure cameraCaptureFailure) {
                this.f3261a.m5635f(new ImageCaptureException(2, "Capture request failed with reason " + cameraCaptureFailure.m3890b(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f3249j = timeUnit.toNanos(1L);
            f3250k = timeUnit.toNanos(5L);
        }

        public d(int i11, Executor executor, ScheduledExecutorService scheduledExecutorService, C0899v c0899v, boolean z11, C3515o c3515o) {
            this.f3251a = i11;
            this.f3252b = executor;
            this.f3253c = scheduledExecutorService;
            this.f3254d = c0899v;
            this.f3256f = z11;
            this.f3255e = c3515o;
        }

        /* renamed from: a */
        public static /* synthetic */ InterfaceFutureC11769o m3453a(d dVar, int i11, TotalCaptureResult totalCaptureResult) {
            dVar.getClass();
            if (C0924z0.m3436e(i11, totalCaptureResult)) {
                dVar.m3464l(f3250k);
            }
            return dVar.f3259i.mo3446a(totalCaptureResult);
        }

        /* renamed from: d */
        public static /* synthetic */ InterfaceFutureC11769o m3456d(d dVar, Boolean bool) {
            dVar.getClass();
            return Boolean.TRUE.equals(bool) ? C0924z0.m3437i(dVar.f3257g, dVar.f3253c, dVar.f3254d, new f.a() { // from class: androidx.camera.camera2.internal.c1
                @Override // androidx.camera.camera2.internal.C0924z0.f.a
                /* renamed from: a */
                public final boolean mo2745a(TotalCaptureResult totalCaptureResult) {
                    return C0924z0.m3435d(totalCaptureResult, false);
                }
            }) : AbstractC15002n.m52420p(null);
        }

        /* renamed from: e */
        public static /* synthetic */ Object m3457e(d dVar, C1052l0.a aVar, CallbackToFutureAdapter.C1421a c1421a) {
            dVar.getClass();
            aVar.m4176c(dVar.new b(c1421a));
            return "submitStillCapture";
        }

        /* renamed from: f */
        public void m3458f(e eVar) {
            this.f3258h.add(eVar);
        }

        /* renamed from: g */
        public final void m3459g(C1052l0.a aVar) {
            C23288a.a aVar2 = new C23288a.a();
            aVar2.m73678f(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.m4178e(aVar2.m73675b());
        }

        /* renamed from: h */
        public final void m3460h(C1052l0.a aVar, C1052l0 c1052l0) {
            int i11 = (this.f3251a != 3 || this.f3256f) ? (c1052l0.m4169k() == -1 || c1052l0.m4169k() == 5) ? 2 : -1 : 4;
            if (i11 != -1) {
                aVar.m4193v(i11);
            }
        }

        /* renamed from: i */
        public InterfaceFutureC11769o m3461i(final List list, final int i11) {
            C14992d c14992dM52404f = C14992d.m52400a(m3463k(i11)).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.d1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return this.f2836a.m3465m(list, i11);
                }
            }, this.f3252b);
            c14992dM52404f.mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.e1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2854a.m3462j();
                }
            }, this.f3252b);
            return c14992dM52404f;
        }

        /* renamed from: j */
        public void m3462j() {
            this.f3259i.mo3448c();
        }

        /* renamed from: k */
        public InterfaceFutureC11769o m3463k(final int i11) {
            InterfaceFutureC11769o interfaceFutureC11769oM52420p = AbstractC15002n.m52420p(null);
            if (this.f3258h.isEmpty()) {
                return interfaceFutureC11769oM52420p;
            }
            return C14992d.m52400a(this.f3259i.mo3447b() ? C0924z0.m3438j(this.f3254d, null) : AbstractC15002n.m52420p(null)).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.g1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return C0924z0.d.m3453a(this.f2890a, i11, (TotalCaptureResult) obj);
                }
            }, this.f3252b).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.h1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return C0924z0.d.m3456d(this.f2932a, (Boolean) obj);
                }
            }, this.f3252b);
        }

        /* renamed from: l */
        public final void m3464l(long j11) {
            this.f3257g = j11;
        }

        /* renamed from: m */
        public InterfaceFutureC11769o m3465m(List list, int i11) {
            InterfaceC1197x0 interfaceC1197x0Mo3199e;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1052l0 c1052l0 = (C1052l0) it.next();
                final C1052l0.a aVarM4173k = C1052l0.a.m4173k(c1052l0);
                InterfaceC1071q interfaceC1071qM4241a = (c1052l0.m4169k() != 5 || this.f3254d.m3315T().mo3201g() || this.f3254d.m3315T().mo3196b() || (interfaceC1197x0Mo3199e = this.f3254d.m3315T().mo3199e()) == null || !this.f3254d.m3315T().mo3200f(interfaceC1197x0Mo3199e)) ? null : AbstractC1075r.m4241a(interfaceC1197x0Mo3199e.mo3780A1());
                if (interfaceC1071qM4241a != null) {
                    aVarM4173k.m4187p(interfaceC1071qM4241a);
                } else {
                    m3460h(aVarM4173k, c1052l0);
                }
                if (this.f3255e.m15488c(i11)) {
                    m3459g(aVarM4173k);
                }
                arrayList.add(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.f1
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                    /* renamed from: a */
                    public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                        return C0924z0.d.m3457e(this.f2869a, aVarM4173k, c1421a);
                    }
                }));
                arrayList2.add(aVarM4173k.m4181h());
            }
            this.f3254d.m3335h0(arrayList2);
            return AbstractC15002n.m52415k(arrayList);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.z0$e */
    public interface e {
        /* renamed from: a */
        InterfaceFutureC11769o mo3446a(TotalCaptureResult totalCaptureResult);

        /* renamed from: b */
        boolean mo3447b();

        /* renamed from: c */
        void mo3448c();
    }

    /* renamed from: androidx.camera.camera2.internal.z0$f */
    public static class f implements C0899v.c {

        /* renamed from: a */
        public CallbackToFutureAdapter.C1421a f3263a;

        /* renamed from: b */
        public final InterfaceFutureC11769o f3264b = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.j1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0924z0.f.m3467b(this.f2972a, c1421a);
            }
        });

        /* renamed from: c */
        public final a f3265c;

        /* renamed from: androidx.camera.camera2.internal.z0$f$a */
        public interface a {
            /* renamed from: a */
            boolean mo2745a(TotalCaptureResult totalCaptureResult);
        }

        public f(a aVar) {
            this.f3265c = aVar;
        }

        /* renamed from: b */
        public static /* synthetic */ Object m3467b(f fVar, CallbackToFutureAdapter.C1421a c1421a) {
            fVar.f3263a = c1421a;
            return "waitFor3AResult";
        }

        @Override // androidx.camera.camera2.internal.C0899v.c
        /* renamed from: a */
        public boolean mo3147a(TotalCaptureResult totalCaptureResult) {
            a aVar = this.f3265c;
            if (aVar != null && !aVar.mo2745a(totalCaptureResult)) {
                return false;
            }
            this.f3263a.m5632c(totalCaptureResult);
            return true;
        }

        /* renamed from: c */
        public InterfaceFutureC11769o m3468c() {
            return this.f3264b;
        }
    }

    /* renamed from: androidx.camera.camera2.internal.z0$g */
    public static class g implements e {

        /* renamed from: f */
        public static final long f3266f = TimeUnit.SECONDS.toNanos(2);

        /* renamed from: a */
        public final C0899v f3267a;

        /* renamed from: b */
        public final Executor f3268b;

        /* renamed from: c */
        public final ScheduledExecutorService f3269c;

        /* renamed from: d */
        public final ImageCapture.InterfaceC0943i f3270d;

        /* renamed from: e */
        public final C3500a0 f3271e;

        public g(C0899v c0899v, Executor executor, ScheduledExecutorService scheduledExecutorService, C3500a0 c3500a0) {
            this.f3267a = c0899v;
            this.f3268b = executor;
            this.f3269c = scheduledExecutorService;
            this.f3271e = c3500a0;
            ImageCapture.InterfaceC0943i interfaceC0943iM3306J = c0899v.m3306J();
            Objects.requireNonNull(interfaceC0943iM3306J);
            this.f3270d = interfaceC0943iM3306J;
        }

        /* renamed from: d */
        public static /* synthetic */ void m3469d(g gVar, AtomicReference atomicReference, CallbackToFutureAdapter.C1421a c1421a) {
            gVar.getClass();
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            gVar.f3270d.mo3656a(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L), (ImageCapture.InterfaceC0944j) atomicReference.get());
            c1421a.m5632c(null);
        }

        /* renamed from: h */
        public static /* synthetic */ InterfaceFutureC11769o m3473h(final g gVar, Void r12) {
            gVar.getClass();
            return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.w1
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C0924z0.g.m3477l(this.f3169a, c1421a);
                }
            });
        }

        /* renamed from: i */
        public static /* synthetic */ void m3474i() {
        }

        /* renamed from: j */
        public static /* synthetic */ Object m3475j(final g gVar, final AtomicReference atomicReference, final CallbackToFutureAdapter.C1421a c1421a) {
            gVar.getClass();
            AbstractC1101a.m4333d().execute(new Runnable() { // from class: androidx.camera.camera2.internal.x1
                @Override // java.lang.Runnable
                public final void run() {
                    C0924z0.g.m3469d(this.f3212a, atomicReference, c1421a);
                }
            });
            return "OnScreenFlashStart";
        }

        /* renamed from: k */
        public static /* synthetic */ void m3476k(CallbackToFutureAdapter.C1421a c1421a) {
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            c1421a.m5632c(null);
        }

        /* renamed from: l */
        public static /* synthetic */ Object m3477l(g gVar, CallbackToFutureAdapter.C1421a c1421a) {
            if (!gVar.f3271e.m15465a()) {
                c1421a.m5632c(null);
                return "EnableTorchInternal";
            }
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            gVar.f3267a.m3299C(true);
            c1421a.m5632c(null);
            return "EnableTorchInternal";
        }

        /* renamed from: n */
        public static /* synthetic */ Object m3479n(AtomicReference atomicReference, final CallbackToFutureAdapter.C1421a c1421a) {
            atomicReference.set(new ImageCapture.InterfaceC0944j() { // from class: androidx.camera.camera2.internal.m1
                @Override // androidx.camera.core.ImageCapture.InterfaceC0944j
                /* renamed from: a */
                public final void mo3210a() {
                    C0924z0.g.m3476k(c1421a);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        /* renamed from: p */
        public static /* synthetic */ InterfaceFutureC11769o m3481p(g gVar, InterfaceFutureC11769o interfaceFutureC11769o, Object obj) {
            gVar.getClass();
            return AbstractC15002n.m52422r(TimeUnit.SECONDS.toMillis(3L), gVar.f3269c, null, true, interfaceFutureC11769o);
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: a */
        public InterfaceFutureC11769o mo3446a(TotalCaptureResult totalCaptureResult) {
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.k1
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C0924z0.g.m3479n(atomicReference, c1421a);
                }
            });
            return C14992d.m52400a(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.p1
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C0924z0.g.m3475j(this.f3056a, atomicReference, c1421a);
                }
            })).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.q1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return this.f3064a.f3267a.m3302F().m3400v(true);
                }
            }, this.f3268b).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.r1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return C0924z0.g.m3473h(this.f3076a, (Void) obj);
                }
            }, this.f3268b).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.s1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return C0924z0.g.m3481p(this.f3105a, interfaceFutureC11769oM5629a, obj);
                }
            }, this.f3268b).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.t1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return this.f3116a.f3267a.m3302F().m3389Q();
                }
            }, this.f3268b).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.u1
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    C0924z0.g gVar = this.f3124a;
                    return C0924z0.m3437i(C0924z0.g.f3266f, gVar.f3269c, gVar.f3267a, new C0924z0.f.a() { // from class: androidx.camera.camera2.internal.l1
                        @Override // androidx.camera.camera2.internal.C0924z0.f.a
                        /* renamed from: a */
                        public final boolean mo2745a(TotalCaptureResult totalCaptureResult2) {
                            return C0924z0.m3435d(totalCaptureResult2, false);
                        }
                    });
                }
            }, this.f3268b).m52403e(new InterfaceC21967a() { // from class: androidx.camera.camera2.internal.v1
                @Override // p632u0.InterfaceC21967a
                public final Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, AbstractC1101a.m4330a());
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: b */
        public boolean mo3447b() {
            return false;
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: c */
        public void mo3448c() {
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f3271e.m15465a()) {
                this.f3267a.m3299C(false);
            }
            this.f3267a.m3302F().m3400v(false).mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.n1
                @Override // java.lang.Runnable
                public final void run() {
                    C0924z0.g.m3474i();
                }
            }, this.f3268b);
            this.f3267a.m3302F().m3393o(false, true);
            ScheduledExecutorService scheduledExecutorServiceM4333d = AbstractC1101a.m4333d();
            final ImageCapture.InterfaceC0943i interfaceC0943i = this.f3270d;
            Objects.requireNonNull(interfaceC0943i);
            scheduledExecutorServiceM4333d.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o1
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC0943i.clear();
                }
            });
        }
    }

    /* renamed from: androidx.camera.camera2.internal.z0$h */
    public static class h implements e {

        /* renamed from: g */
        public static final long f3272g = TimeUnit.SECONDS.toNanos(2);

        /* renamed from: a */
        public final C0899v f3273a;

        /* renamed from: b */
        public final int f3274b;

        /* renamed from: c */
        public boolean f3275c = false;

        /* renamed from: d */
        public final Executor f3276d;

        /* renamed from: e */
        public final ScheduledExecutorService f3277e;

        /* renamed from: f */
        public final boolean f3278f;

        public h(C0899v c0899v, int i11, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z11) {
            this.f3273a = c0899v;
            this.f3274b = i11;
            this.f3276d = executor;
            this.f3277e = scheduledExecutorService;
            this.f3278f = z11;
        }

        /* renamed from: d */
        public static /* synthetic */ InterfaceFutureC11769o m3482d(h hVar, Void r12) {
            return hVar.f3278f ? hVar.f3273a.m3302F().m3389Q() : AbstractC15002n.m52420p(null);
        }

        /* renamed from: e */
        public static /* synthetic */ Object m3483e(h hVar, CallbackToFutureAdapter.C1421a c1421a) {
            hVar.f3273a.m3312Q().m3429e(c1421a, true);
            return "TorchOn";
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: a */
        public InterfaceFutureC11769o mo3446a(TotalCaptureResult totalCaptureResult) {
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + C0924z0.m3436e(this.f3274b, totalCaptureResult));
            if (C0924z0.m3436e(this.f3274b, totalCaptureResult)) {
                if (!this.f3273a.m3319Z()) {
                    AbstractC0967c1.m3806a("Camera2CapturePipeline", "Turn on torch");
                    this.f3275c = true;
                    return C14992d.m52400a(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.y1
                        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                        /* renamed from: a */
                        public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                            return C0924z0.h.m3483e(this.f3226a, c1421a);
                        }
                    })).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.z1
                        @Override // p254h1.InterfaceC14989a
                        public final InterfaceFutureC11769o apply(Object obj) {
                            return C0924z0.h.m3482d(this.f3279a, (Void) obj);
                        }
                    }, this.f3276d).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.a2
                        @Override // p254h1.InterfaceC14989a
                        public final InterfaceFutureC11769o apply(Object obj) {
                            C0924z0.h hVar = this.f2663a;
                            return C0924z0.m3437i(C0924z0.h.f3272g, hVar.f3277e, hVar.f3273a, new C0924z0.f.a() { // from class: androidx.camera.camera2.internal.c2
                                @Override // androidx.camera.camera2.internal.C0924z0.f.a
                                /* renamed from: a */
                                public final boolean mo2745a(TotalCaptureResult totalCaptureResult2) {
                                    return C0924z0.m3435d(totalCaptureResult2, true);
                                }
                            });
                        }
                    }, this.f3276d).m52403e(new InterfaceC21967a() { // from class: androidx.camera.camera2.internal.b2
                        @Override // p632u0.InterfaceC21967a
                        public final Object apply(Object obj) {
                            return Boolean.FALSE;
                        }
                    }, AbstractC1101a.m4330a());
                }
                AbstractC0967c1.m3806a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
            return AbstractC15002n.m52420p(Boolean.FALSE);
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: b */
        public boolean mo3447b() {
            return this.f3274b == 0;
        }

        @Override // androidx.camera.camera2.internal.C0924z0.e
        /* renamed from: c */
        public void mo3448c() {
            if (this.f3275c) {
                this.f3273a.m3312Q().m3429e(null, false);
                AbstractC0967c1.m3806a("Camera2CapturePipeline", "Turning off torch");
                if (this.f3278f) {
                    this.f3273a.m3302F().m3393o(false, true);
                }
            }
        }
    }

    public C0924z0(C0899v c0899v, C0776z c0776z, C1034g2 c1034g2, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f3232a = c0899v;
        Integer num = (Integer) c0776z.m3007a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f3238g = num != null && num.intValue() == 2;
        this.f3236e = executor;
        this.f3237f = scheduledExecutorService;
        this.f3235d = c1034g2;
        this.f3233b = new C3502b0(c1034g2);
        this.f3234c = AbstractC3507g.m15471a(new C0906w0(c0776z));
    }

    /* renamed from: d */
    public static boolean m3435d(TotalCaptureResult totalCaptureResult, boolean z11) {
        if (totalCaptureResult == null) {
            return false;
        }
        return AbstractC1072q0.m4236a(new C0805h(totalCaptureResult), z11);
    }

    /* renamed from: e */
    public static boolean m3436e(int i11, TotalCaptureResult totalCaptureResult) {
        AbstractC0967c1.m3806a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i11);
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    return false;
                }
                if (i11 != 3) {
                    throw new AssertionError(i11);
                }
            }
            return true;
        }
        Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
        AbstractC0967c1.m3806a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
        return num != null && num.intValue() == 4;
    }

    /* renamed from: i */
    public static InterfaceFutureC11769o m3437i(long j11, ScheduledExecutorService scheduledExecutorService, C0899v c0899v, f.a aVar) {
        return AbstractC15002n.m52422r(TimeUnit.NANOSECONDS.toMillis(j11), scheduledExecutorService, null, true, m3438j(c0899v, aVar));
    }

    /* renamed from: j */
    public static InterfaceFutureC11769o m3438j(final C0899v c0899v, f.a aVar) {
        final f fVar = new f(aVar);
        c0899v.m3346z(fVar);
        InterfaceFutureC11769o interfaceFutureC11769oM3468c = fVar.m3468c();
        interfaceFutureC11769oM3468c.mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.v0
            @Override // java.lang.Runnable
            public final void run() {
                c0899v.m3321a0(fVar);
            }
        }, c0899v.f3132c);
        return interfaceFutureC11769oM3468c;
    }

    /* renamed from: b */
    public d m3439b(int i11, int i12, int i13) {
        int i14;
        C3515o c3515o = new C3515o(this.f3235d);
        d dVar = new d(this.f3239h, this.f3236e, this.f3237f, this.f3232a, this.f3238g, c3515o);
        if (i11 == 0) {
            dVar.m3458f(new b(this.f3232a));
        }
        if (i12 != 3) {
            if (this.f3234c) {
                if (m3441f(i13)) {
                    i14 = i12;
                    dVar.m3458f(new h(this.f3232a, i14, this.f3236e, this.f3237f, (this.f3233b.m15467a() || this.f3232a.m3318W()) ? false : true));
                } else {
                    i14 = i12;
                    dVar.m3458f(new a(this.f3232a, i14, c3515o));
                }
            }
            AbstractC0967c1.m3806a("Camera2CapturePipeline", "createPipeline: captureMode = " + i11 + ", flashMode = " + i14 + ", flashType = " + i13 + ", pipeline tasks = " + dVar.f3258h);
            return dVar;
        }
        dVar.m3458f(new g(this.f3232a, this.f3236e, this.f3237f, new C3500a0(this.f3235d)));
        i14 = i12;
        AbstractC0967c1.m3806a("Camera2CapturePipeline", "createPipeline: captureMode = " + i11 + ", flashMode = " + i14 + ", flashType = " + i13 + ", pipeline tasks = " + dVar.f3258h);
        return dVar;
    }

    /* renamed from: c */
    public InterfaceC14364k m3440c(int i11, int i12, int i13) {
        return new c(m3439b(i11, i12, i13), this.f3236e, i12);
    }

    /* renamed from: f */
    public final boolean m3441f(int i11) {
        return this.f3233b.m15467a() || this.f3239h == 3 || i11 == 1;
    }

    /* renamed from: g */
    public void m3442g(int i11) {
        this.f3239h = i11;
    }

    /* renamed from: h */
    public InterfaceFutureC11769o m3443h(List list, int i11, int i12, int i13) {
        return AbstractC15002n.m52423s(m3439b(i11, i12, i13).m3461i(list, i12));
    }
}
