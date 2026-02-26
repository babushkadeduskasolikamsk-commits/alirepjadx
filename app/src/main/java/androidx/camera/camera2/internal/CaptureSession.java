package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.C0815i2;
import androidx.camera.camera2.internal.C0886s4;
import androidx.camera.camera2.internal.InterfaceC0810h4;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.SurfaceUtil;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p005a1.AbstractC0043c;
import p005a1.C0046f;
import p005a1.C0049i;
import p005a1.C0050j;
import p047c1.C3520t;
import p047c1.C3523w;
import p047c1.C3525y;
import p047c1.C3526z;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;
import p800z0.C23288a;

/* loaded from: classes3.dex */
public final class CaptureSession implements InterfaceC0709a3 {

    /* renamed from: a */
    public final Object f2635a;

    /* renamed from: b */
    public final List f2636b;

    /* renamed from: c */
    public final C0704c f2637c;

    /* renamed from: d */
    public InterfaceC0810h4.a f2638d;

    /* renamed from: e */
    public InterfaceC0810h4 f2639e;

    /* renamed from: f */
    public SessionConfig f2640f;

    /* renamed from: g */
    public final Map f2641g;

    /* renamed from: h */
    public List f2642h;

    /* renamed from: i */
    public State f2643i;

    /* renamed from: j */
    public InterfaceFutureC11769o f2644j;

    /* renamed from: k */
    public CallbackToFutureAdapter.C1421a f2645k;

    /* renamed from: l */
    public Map f2646l;

    /* renamed from: m */
    public final C3523w f2647m;

    /* renamed from: n */
    public final C3526z f2648n;

    /* renamed from: o */
    public final C3520t f2649o;

    /* renamed from: p */
    public final C0046f f2650p;

    /* renamed from: q */
    public final C3525y f2651q;

    /* renamed from: r */
    public final boolean f2652r;

    public enum State {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    /* renamed from: androidx.camera.camera2.internal.CaptureSession$a */
    public class C0702a implements InterfaceC14991c {
        public C0702a() {
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            synchronized (CaptureSession.this.f2635a) {
                try {
                    CaptureSession.this.f2638d.stop();
                    int iOrdinal = CaptureSession.this.f2643i.ordinal();
                    if ((iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 6) && !(th2 instanceof CancellationException)) {
                        AbstractC0967c1.m3818m("CaptureSession", "Opening session with fail " + CaptureSession.this.f2643i, th2);
                        CaptureSession.this.m2716r();
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.CaptureSession$b */
    public class C0703b extends CameraCaptureSession.CaptureCallback {
        public C0703b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (CaptureSession.this.f2635a) {
                try {
                    SessionConfig sessionConfig = CaptureSession.this.f2640f;
                    if (sessionConfig == null) {
                        return;
                    }
                    C1052l0 c1052l0M3973j = sessionConfig.m3973j();
                    AbstractC0967c1.m3806a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    CaptureSession captureSession = CaptureSession.this;
                    captureSession.mo2708c(Collections.singletonList(captureSession.f2648n.m15505a(c1052l0M3973j)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.CaptureSession$c */
    public final class C0704c extends InterfaceC0810h4.c {
        public C0704c() {
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: r */
        public void mo2724r(InterfaceC0810h4 interfaceC0810h4) {
            synchronized (CaptureSession.this.f2635a) {
                try {
                    switch (CaptureSession.this.f2643i) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + CaptureSession.this.f2643i);
                        case OPENING:
                        case CLOSED:
                        case RELEASING:
                            CaptureSession.this.m2716r();
                            break;
                        case RELEASED:
                            AbstractC0967c1.m3806a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                    }
                    AbstractC0967c1.m3808c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + CaptureSession.this.f2643i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: s */
        public void mo2725s(InterfaceC0810h4 interfaceC0810h4) {
            synchronized (CaptureSession.this.f2635a) {
                try {
                    switch (CaptureSession.this.f2643i) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                        case RELEASED:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + CaptureSession.this.f2643i);
                        case OPENING:
                            CaptureSession captureSession = CaptureSession.this;
                            captureSession.f2643i = State.OPENED;
                            captureSession.f2639e = interfaceC0810h4;
                            AbstractC0967c1.m3806a("CaptureSession", "Attempting to send capture request onConfigured");
                            CaptureSession captureSession2 = CaptureSession.this;
                            captureSession2.m2721x(captureSession2.f2640f);
                            CaptureSession.this.m2720w();
                            break;
                        case CLOSED:
                            CaptureSession.this.f2639e = interfaceC0810h4;
                            break;
                        case RELEASING:
                            interfaceC0810h4.close();
                            break;
                    }
                    AbstractC0967c1.m3806a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + CaptureSession.this.f2643i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: t */
        public void mo2726t(InterfaceC0810h4 interfaceC0810h4) {
            synchronized (CaptureSession.this.f2635a) {
                try {
                    if (CaptureSession.this.f2643i.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + CaptureSession.this.f2643i);
                    }
                    AbstractC0967c1.m3806a("CaptureSession", "CameraCaptureSession.onReady() " + CaptureSession.this.f2643i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: u */
        public void mo2727u(InterfaceC0810h4 interfaceC0810h4) {
            synchronized (CaptureSession.this.f2635a) {
                try {
                    if (CaptureSession.this.f2643i == State.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + CaptureSession.this.f2643i);
                    }
                    AbstractC0967c1.m3806a("CaptureSession", "onSessionFinished()");
                    CaptureSession.this.m2716r();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public CaptureSession(C0046f c0046f) {
        this(c0046f, false);
    }

    /* renamed from: j */
    public static /* synthetic */ void m2698j(CaptureSession captureSession) {
        synchronized (captureSession.f2635a) {
            if (captureSession.f2636b.isEmpty()) {
                return;
            }
            try {
                captureSession.m2719v(captureSession.f2636b);
            } finally {
                captureSession.f2636b.clear();
            }
        }
    }

    /* renamed from: k */
    public static /* synthetic */ Object m2699k(CaptureSession captureSession, CallbackToFutureAdapter.C1421a c1421a) {
        String str;
        synchronized (captureSession.f2635a) {
            AbstractC1614i.m7171j(captureSession.f2645k == null, "Release completer expected to be null");
            captureSession.f2645k = c1421a;
            str = "Release[session=" + captureSession + "]";
        }
        return str;
    }

    /* renamed from: m */
    public static /* synthetic */ void m2701m(CaptureSession captureSession, CameraCaptureSession cameraCaptureSession, int i11, boolean z11) {
        synchronized (captureSession.f2635a) {
            try {
                if (captureSession.f2643i == State.OPENED) {
                    captureSession.m2721x(captureSession.f2640f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public static List m2703p(List list, int i11) {
        try {
            return (List) C0902v2.m3358a().getMethod("createInstancesForMultiResolutionOutput", Collection.class, Integer.TYPE).invoke(null, list, Integer.valueOf(i11));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
            AbstractC0967c1.m3808c("CaptureSession", "Failed to create instances for multi-resolution output, " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: q */
    public static Map m2704q(Map map, Map map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            for (SessionConfig.AbstractC1002f abstractC1002f : (List) map.get(num)) {
                SurfaceUtil.C1093a c1093aM4304a = SurfaceUtil.m4304a((Surface) map2.get(abstractC1002f.mo4012f()));
                if (i11 == 0) {
                    i11 = c1093aM4304a.f3854a;
                }
                AbstractC0890t2.m3279a();
                int i12 = c1093aM4304a.f3855b;
                int i13 = c1093aM4304a.f3856c;
                String strMo4010d = abstractC1002f.mo4010d();
                Objects.requireNonNull(strMo4010d);
                arrayList.add(AbstractC0884s2.m3274a(i12, i13, strMo4010d));
            }
            if (i11 == 0 || arrayList.isEmpty()) {
                AbstractC0967c1.m3808c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i11 + ", streamInfos size: " + arrayList.size());
            } else {
                List listM2703p = m2703p(arrayList, i11);
                if (listM2703p != null) {
                    for (SessionConfig.AbstractC1002f abstractC1002f2 : (List) map.get(num)) {
                        OutputConfiguration outputConfigurationM3283a = C0896u2.m3283a(listM2703p.remove(0));
                        outputConfigurationM3283a.addSurface((Surface) map2.get(abstractC1002f2.mo4012f()));
                        map3.put(abstractC1002f2, new C0050j(outputConfigurationM3283a));
                    }
                }
            }
        }
        return map3;
    }

    /* renamed from: u */
    public static Map m2705u(Collection collection) {
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            SessionConfig.AbstractC1002f abstractC1002f = (SessionConfig.AbstractC1002f) it.next();
            if (abstractC1002f.mo4013g() > 0 && abstractC1002f.mo4011e().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(abstractC1002f.mo4013g()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(abstractC1002f.mo4013g()), arrayList);
                }
                arrayList.add(abstractC1002f);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: a */
    public SessionConfig mo2706a() {
        SessionConfig sessionConfig;
        synchronized (this.f2635a) {
            sessionConfig = this.f2640f;
        }
        return sessionConfig;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: b */
    public InterfaceFutureC11769o mo2707b(final SessionConfig sessionConfig, final CameraDevice cameraDevice, InterfaceC0810h4.a aVar) {
        synchronized (this.f2635a) {
            try {
                if (this.f2643i.ordinal() == 1) {
                    this.f2643i = State.GET_SURFACE;
                    ArrayList arrayList = new ArrayList(sessionConfig.m3977n());
                    this.f2642h = arrayList;
                    this.f2638d = aVar;
                    C14992d c14992dM52404f = C14992d.m52400a(aVar.mo3175k(arrayList, 5000L)).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.x2
                        @Override // p254h1.InterfaceC14989a
                        public final InterfaceFutureC11769o apply(Object obj) {
                            return this.f3215a.m2722y((List) obj, sessionConfig, cameraDevice);
                        }
                    }, this.f2638d.mo3172b());
                    AbstractC15002n.m52414j(c14992dM52404f, new C0702a(), this.f2638d.mo3172b());
                    return AbstractC15002n.m52423s(c14992dM52404f);
                }
                AbstractC0967c1.m3808c("CaptureSession", "Open not allowed in state: " + this.f2643i);
                return AbstractC15002n.m52418n(new IllegalStateException("open() should not allow the state: " + this.f2643i));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: c */
    public void mo2708c(List list) {
        synchronized (this.f2635a) {
            try {
                switch (this.f2643i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f2643i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f2636b.addAll(list);
                        break;
                    case OPENED:
                        this.f2636b.addAll(list);
                        m2720w();
                        break;
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    public void close() {
        synchronized (this.f2635a) {
            try {
                int iOrdinal = this.f2643i.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f2643i);
                }
                if (iOrdinal == 1) {
                    this.f2643i = State.RELEASED;
                } else if (iOrdinal == 2) {
                    AbstractC1614i.m7169h(this.f2638d, "The Opener shouldn't null in state:" + this.f2643i);
                    this.f2638d.stop();
                    this.f2643i = State.RELEASED;
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    AbstractC1614i.m7169h(this.f2638d, "The Opener shouldn't null in state:" + this.f2643i);
                    this.f2638d.stop();
                    this.f2643i = State.CLOSED;
                    this.f2649o.m15497g();
                    this.f2640f = null;
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: d */
    public boolean mo2709d() {
        boolean z11;
        synchronized (this.f2635a) {
            try {
                State state = this.f2643i;
                z11 = state == State.OPENED || state == State.OPENING;
            } finally {
            }
        }
        return z11;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: e */
    public void mo2710e() {
        ArrayList<C1052l0> arrayList;
        synchronized (this.f2635a) {
            try {
                if (this.f2636b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f2636b);
                    this.f2636b.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayList != null) {
            for (C1052l0 c1052l0 : arrayList) {
                Iterator it = c1052l0.m4161c().iterator();
                while (it.hasNext()) {
                    ((AbstractC1059n) it.next()).mo3350a(c1052l0.m4164f());
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[Catch: all -> 0x0018, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0009, B:28:0x0089, B:7:0x000e, B:10:0x0014, B:16:0x0023, B:15:0x001c, B:17:0x0028, B:19:0x0051, B:20:0x0055, B:22:0x0059, B:23:0x0064, B:24:0x0066, B:26:0x0068, B:27:0x0085, B:31:0x0090, B:32:0x00a8), top: B:35:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059 A[Catch: all -> 0x0018, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0009, B:28:0x0089, B:7:0x000e, B:10:0x0014, B:16:0x0023, B:15:0x001c, B:17:0x0028, B:19:0x0051, B:20:0x0055, B:22:0x0059, B:23:0x0064, B:24:0x0066, B:26:0x0068, B:27:0x0085, B:31:0x0090, B:32:0x00a8), top: B:35:0x0003, inners: #1 }] */
    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.common.util.concurrent.InterfaceFutureC11769o mo2711f(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2635a
            monitor-enter(r0)
            androidx.camera.camera2.internal.CaptureSession$State r1 = r3.f2643i     // Catch: java.lang.Throwable -> L18
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L18
            switch(r1) {
                case 0: goto L90;
                case 1: goto L85;
                case 2: goto L68;
                case 3: goto L28;
                case 4: goto Le;
                case 5: goto Le;
                case 6: goto L55;
                default: goto Lc;
            }     // Catch: java.lang.Throwable -> L18
        Lc:
            goto L89
        Le:
            androidx.camera.camera2.internal.h4 r1 = r3.f2639e     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L28
            if (r4 == 0) goto L23
            r1.mo3162a()     // Catch: java.lang.Throwable -> L18 android.hardware.camera2.CameraAccessException -> L1b
            goto L23
        L18:
            r4 = move-exception
            goto La9
        L1b:
            r4 = move-exception
            java.lang.String r1 = "CaptureSession"
            java.lang.String r2 = "Unable to abort captures."
            androidx.camera.core.AbstractC0967c1.m3809d(r1, r2, r4)     // Catch: java.lang.Throwable -> L18
        L23:
            androidx.camera.camera2.internal.h4 r4 = r3.f2639e     // Catch: java.lang.Throwable -> L18
            r4.close()     // Catch: java.lang.Throwable -> L18
        L28:
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASING     // Catch: java.lang.Throwable -> L18
            r3.f2643i = r4     // Catch: java.lang.Throwable -> L18
            c1.t r4 = r3.f2649o     // Catch: java.lang.Throwable -> L18
            r4.m15497g()     // Catch: java.lang.Throwable -> L18
            androidx.camera.camera2.internal.h4$a r4 = r3.f2638d     // Catch: java.lang.Throwable -> L18
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r1.<init>()     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> L18
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2643i     // Catch: java.lang.Throwable -> L18
            r1.append(r2)     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L18
            androidx.core.util.AbstractC1614i.m7169h(r4, r1)     // Catch: java.lang.Throwable -> L18
            androidx.camera.camera2.internal.h4$a r4 = r3.f2638d     // Catch: java.lang.Throwable -> L18
            boolean r4 = r4.stop()     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L55
            r3.m2716r()     // Catch: java.lang.Throwable -> L18
            goto L89
        L55:
            com.google.common.util.concurrent.o r4 = r3.f2644j     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L64
            androidx.camera.camera2.internal.w2 r4 = new androidx.camera.camera2.internal.w2     // Catch: java.lang.Throwable -> L18
            r4.<init>()     // Catch: java.lang.Throwable -> L18
            com.google.common.util.concurrent.o r4 = androidx.concurrent.futures.CallbackToFutureAdapter.m5629a(r4)     // Catch: java.lang.Throwable -> L18
            r3.f2644j = r4     // Catch: java.lang.Throwable -> L18
        L64:
            com.google.common.util.concurrent.o r4 = r3.f2644j     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return r4
        L68:
            androidx.camera.camera2.internal.h4$a r4 = r3.f2638d     // Catch: java.lang.Throwable -> L18
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r1.<init>()     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> L18
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2643i     // Catch: java.lang.Throwable -> L18
            r1.append(r2)     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L18
            androidx.core.util.AbstractC1614i.m7169h(r4, r1)     // Catch: java.lang.Throwable -> L18
            androidx.camera.camera2.internal.h4$a r4 = r3.f2638d     // Catch: java.lang.Throwable -> L18
            r4.stop()     // Catch: java.lang.Throwable -> L18
        L85:
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASED     // Catch: java.lang.Throwable -> L18
            r3.f2643i = r4     // Catch: java.lang.Throwable -> L18
        L89:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            r4 = 0
            com.google.common.util.concurrent.o r4 = p254h1.AbstractC15002n.m52420p(r4)
            return r4
        L90:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L18
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r1.<init>()     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = "release() should not be possible in state: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L18
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2643i     // Catch: java.lang.Throwable -> L18
            r1.append(r2)     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L18
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L18
            throw r4     // Catch: java.lang.Throwable -> L18
        La9:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.CaptureSession.mo2711f(boolean):com.google.common.util.concurrent.o");
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: g */
    public List mo2712g() {
        List listUnmodifiableList;
        synchronized (this.f2635a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f2636b);
        }
        return listUnmodifiableList;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: h */
    public void mo2713h(SessionConfig sessionConfig) {
        synchronized (this.f2635a) {
            try {
                switch (this.f2643i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f2643i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f2640f = sessionConfig;
                        break;
                    case OPENED:
                        this.f2640f = sessionConfig;
                        if (sessionConfig != null) {
                            if (!this.f2641g.keySet().containsAll(sessionConfig.m3977n())) {
                                AbstractC0967c1.m3808c("CaptureSession", "Does not have the proper configured lists");
                                return;
                            } else {
                                AbstractC0967c1.m3806a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                                m2721x(this.f2640f);
                                break;
                            }
                        } else {
                            return;
                        }
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0709a3
    /* renamed from: i */
    public void mo2714i(Map map) {
        synchronized (this.f2635a) {
            this.f2646l = map;
        }
    }

    /* renamed from: o */
    public final CameraCaptureSession.CaptureCallback m2715o(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC0878r2.m3239a((AbstractC1059n) it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return AbstractC0888t0.m3276a(arrayList);
    }

    /* renamed from: r */
    public void m2716r() {
        State state = this.f2643i;
        State state2 = State.RELEASED;
        if (state == state2) {
            AbstractC0967c1.m3806a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f2643i = state2;
        this.f2639e = null;
        CallbackToFutureAdapter.C1421a c1421a = this.f2645k;
        if (c1421a != null) {
            c1421a.m5632c(null);
            this.f2645k = null;
        }
    }

    /* renamed from: s */
    public final C0050j m2717s(SessionConfig.AbstractC1002f abstractC1002f, Map map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesM98d;
        Surface surface = (Surface) map.get(abstractC1002f.mo4012f());
        AbstractC1614i.m7169h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        C0050j c0050j = new C0050j(abstractC1002f.mo4013g(), surface);
        if (str != null) {
            c0050j.m115g(str);
        } else {
            c0050j.m115g(abstractC1002f.mo4010d());
        }
        if (abstractC1002f.mo4009c() == 0) {
            c0050j.m114f(1);
        } else if (abstractC1002f.mo4009c() == 1) {
            c0050j.m114f(2);
        }
        if (!abstractC1002f.mo4011e().isEmpty()) {
            c0050j.m110b();
            Iterator it = abstractC1002f.mo4011e().iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) map.get((DeferrableSurface) it.next());
                AbstractC1614i.m7169h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                c0050j.m109a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesM98d = this.f2650p.m98d()) == null) {
            jLongValue = 1;
        } else {
            DynamicRange dynamicRangeMo4008b = abstractC1002f.mo4008b();
            Long lM90a = AbstractC0043c.m90a(dynamicRangeMo4008b, dynamicRangeProfilesM98d);
            if (lM90a == null) {
                AbstractC0967c1.m3808c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + dynamicRangeMo4008b);
                jLongValue = 1;
            } else {
                jLongValue = lM90a.longValue();
            }
        }
        c0050j.m113e(jLongValue);
        return c0050j;
    }

    /* renamed from: t */
    public final List m2718t(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0050j c0050j = (C0050j) it.next();
            if (!arrayList.contains(c0050j.m112d())) {
                arrayList.add(c0050j.m112d());
                arrayList2.add(c0050j);
            }
        }
        return arrayList2;
    }

    /* renamed from: v */
    public int m2719v(List list) {
        C0815i2 c0815i2;
        ArrayList arrayList;
        boolean z11;
        synchronized (this.f2635a) {
            try {
                if (this.f2643i != State.OPENED) {
                    AbstractC0967c1.m3806a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    c0815i2 = new C0815i2();
                    arrayList = new ArrayList();
                    AbstractC0967c1.m3806a("CaptureSession", "Issuing capture request.");
                    Iterator it = list.iterator();
                    z11 = false;
                    while (it.hasNext()) {
                        C1052l0 c1052l0 = (C1052l0) it.next();
                        if (c1052l0.m4167i().isEmpty()) {
                            AbstractC0967c1.m3806a("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator it2 = c1052l0.m4167i().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    DeferrableSurface deferrableSurface = (DeferrableSurface) it2.next();
                                    if (!this.f2641g.containsKey(deferrableSurface)) {
                                        AbstractC0967c1.m3806a("CaptureSession", "Skipping capture request with invalid surface: " + deferrableSurface);
                                        break;
                                    }
                                } else {
                                    if (c1052l0.m4169k() == 2) {
                                        z11 = true;
                                    }
                                    C1052l0.a aVarM4173k = C1052l0.a.m4173k(c1052l0);
                                    if (c1052l0.m4169k() == 5 && c1052l0.m4162d() != null) {
                                        aVarM4173k.m4187p(c1052l0.m4162d());
                                    }
                                    SessionConfig sessionConfig = this.f2640f;
                                    if (sessionConfig != null) {
                                        aVarM4173k.m4178e(sessionConfig.m3973j().m4165g());
                                    }
                                    aVarM4173k.m4178e(c1052l0.m4165g());
                                    CaptureRequest captureRequestM3015e = AbstractC0780d2.m3015e(aVarM4173k.m4181h(), this.f2639e.mo3167g(), this.f2641g, false, this.f2651q);
                                    if (captureRequestM3015e == null) {
                                        AbstractC0967c1.m3806a("CaptureSession", "Skipping issuing request without surface.");
                                        return -1;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it3 = c1052l0.m4161c().iterator();
                                    while (it3.hasNext()) {
                                        AbstractC0878r2.m3240b((AbstractC1059n) it3.next(), arrayList2);
                                    }
                                    c0815i2.m3189a(captureRequestM3015e, arrayList2);
                                    arrayList.add(captureRequestM3015e);
                                }
                            }
                        }
                    }
                } catch (CameraAccessException e11) {
                    AbstractC0967c1.m3808c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                }
                if (arrayList.isEmpty()) {
                    AbstractC0967c1.m3806a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                    return -1;
                }
                if (this.f2647m.m15502a(arrayList, z11)) {
                    this.f2639e.mo3164d();
                    c0815i2.m3191c(new C0815i2.a() { // from class: androidx.camera.camera2.internal.z2
                        @Override // androidx.camera.camera2.internal.C0815i2.a
                        /* renamed from: a */
                        public final void mo3192a(CameraCaptureSession cameraCaptureSession, int i11, boolean z12) {
                            CaptureSession.m2701m(this.f3280a, cameraCaptureSession, i11, z12);
                        }
                    });
                }
                if (this.f2648n.m15506b(arrayList, z11)) {
                    c0815i2.m3189a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new C0703b()));
                }
                return this.f2639e.mo3169l(arrayList, c0815i2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public void m2720w() {
        this.f2649o.m15495e().mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.y2
            @Override // java.lang.Runnable
            public final void run() {
                CaptureSession.m2698j(this.f3227a);
            }
        }, AbstractC1101a.m4330a());
    }

    /* renamed from: x */
    public int m2721x(SessionConfig sessionConfig) {
        synchronized (this.f2635a) {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
            if (sessionConfig == null) {
                AbstractC0967c1.m3806a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            }
            if (this.f2643i != State.OPENED) {
                AbstractC0967c1.m3806a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return -1;
            }
            C1052l0 c1052l0M3973j = sessionConfig.m3973j();
            if (c1052l0M3973j.m4167i().isEmpty()) {
                AbstractC0967c1.m3806a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    this.f2639e.mo3164d();
                } catch (CameraAccessException e11) {
                    AbstractC0967c1.m3808c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                }
                return -1;
            }
            try {
                AbstractC0967c1.m3806a("CaptureSession", "Issuing request for session.");
                CaptureRequest captureRequestM3015e = AbstractC0780d2.m3015e(c1052l0M3973j, this.f2639e.mo3167g(), this.f2641g, true, this.f2651q);
                if (captureRequestM3015e == null) {
                    AbstractC0967c1.m3806a("CaptureSession", "Skipping issuing empty request for session.");
                    return -1;
                }
                return this.f2639e.mo3168h(captureRequestM3015e, this.f2649o.m15494d(m2715o(c1052l0M3973j.m4161c(), new CameraCaptureSession.CaptureCallback[0])));
            } catch (CameraAccessException e12) {
                AbstractC0967c1.m3808c("CaptureSession", "Unable to access camera: " + e12.getMessage());
                Thread.dumpStack();
                return -1;
            }
            throw th2;
        }
    }

    /* renamed from: y */
    public final InterfaceFutureC11769o m2722y(List list, SessionConfig sessionConfig, CameraDevice cameraDevice) {
        synchronized (this.f2635a) {
            try {
                int iOrdinal = this.f2643i.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        this.f2641g.clear();
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            this.f2641g.put((DeferrableSurface) this.f2642h.get(i11), (Surface) list.get(i11));
                        }
                        this.f2643i = State.OPENING;
                        AbstractC0967c1.m3806a("CaptureSession", "Opening capture session.");
                        InterfaceC0810h4.c cVarM3275w = C0886s4.m3275w(this.f2637c, new C0886s4.a(sessionConfig.m3974k()));
                        C23288a c23288a = new C23288a(sessionConfig.m3969f());
                        C1052l0.a aVarM4173k = C1052l0.a.m4173k(sessionConfig.m3973j());
                        Map map = new HashMap();
                        if (this.f2652r && Build.VERSION.SDK_INT >= 35) {
                            map = m2704q(m2705u(sessionConfig.m3971h()), this.f2641g);
                        }
                        ArrayList arrayList = new ArrayList();
                        String strM73671W = c23288a.m73671W(null);
                        for (SessionConfig.AbstractC1002f abstractC1002f : sessionConfig.m3971h()) {
                            C0050j c0050jM2717s = (!this.f2652r || Build.VERSION.SDK_INT < 35) ? null : (C0050j) map.get(abstractC1002f);
                            if (c0050jM2717s == null) {
                                c0050jM2717s = m2717s(abstractC1002f, this.f2641g, strM73671W);
                                if (this.f2646l.containsKey(abstractC1002f.mo4012f())) {
                                    c0050jM2717s.m116h(((Long) this.f2646l.get(abstractC1002f.mo4012f())).longValue());
                                }
                            }
                            arrayList.add(c0050jM2717s);
                        }
                        SessionConfigurationCompat sessionConfigurationCompatMo3174j = this.f2638d.mo3174j(sessionConfig.m3975l(), m2718t(arrayList), cVarM3275w);
                        if (sessionConfig.m3978o() == 5 && sessionConfig.m3970g() != null) {
                            sessionConfigurationCompatMo3174j.m2852f(C0049i.m105b(sessionConfig.m3970g()));
                        }
                        try {
                            CaptureRequest captureRequestM3016f = AbstractC0780d2.m3016f(aVarM4173k.m4181h(), cameraDevice, this.f2651q);
                            if (captureRequestM3016f != null) {
                                sessionConfigurationCompatMo3174j.m2853g(captureRequestM3016f);
                            }
                            return this.f2638d.mo3173i(cameraDevice, sessionConfigurationCompatMo3174j, this.f2642h);
                        } catch (CameraAccessException e11) {
                            return AbstractC15002n.m52418n(e11);
                        }
                    }
                    if (iOrdinal != 4) {
                        return AbstractC15002n.m52418n(new CancellationException("openCaptureSession() not execute in state: " + this.f2643i));
                    }
                }
                return AbstractC15002n.m52418n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f2643i));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public CaptureSession(C0046f c0046f, boolean z11) {
        this(c0046f, new C1034g2(Collections.EMPTY_LIST), z11);
    }

    public CaptureSession(C0046f c0046f, C1034g2 c1034g2) {
        this(c0046f, c1034g2, false);
    }

    public CaptureSession(C0046f c0046f, C1034g2 c1034g2, boolean z11) {
        this.f2635a = new Object();
        this.f2636b = new ArrayList();
        this.f2641g = new HashMap();
        this.f2642h = Collections.EMPTY_LIST;
        this.f2643i = State.UNINITIALIZED;
        this.f2646l = new HashMap();
        this.f2647m = new C3523w();
        this.f2648n = new C3526z();
        this.f2643i = State.INITIALIZED;
        this.f2650p = c0046f;
        this.f2637c = new C0704c();
        this.f2649o = new C3520t(c1034g2.m4099a(CaptureNoResponseQuirk.class));
        this.f2651q = new C3525y(c1034g2);
        this.f2652r = z11;
    }
}
