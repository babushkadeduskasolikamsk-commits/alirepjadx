package androidx.camera.core;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.C1187u;
import androidx.camera.core.RetryPolicy;
import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.impl.C1026e2;
import androidx.camera.core.impl.C1028f0;
import androidx.camera.core.impl.InterfaceC1130y;
import androidx.camera.core.impl.InterfaceC1134z;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.QuirkSettingsLoader;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1098e;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.AbstractC1590h;
import androidx.core.util.AbstractC1614i;
import androidx.tracing.AbstractC2819a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import p254h1.AbstractC15002n;
import p632u0.InterfaceC21967a;

/* loaded from: classes3.dex */
public final class CameraX {

    /* renamed from: o */
    public static final Object f3288o = new Object();

    /* renamed from: p */
    public static final SparseArray f3289p = new SparseArray();

    /* renamed from: a */
    public final C1028f0 f3290a;

    /* renamed from: b */
    public final Object f3291b;

    /* renamed from: c */
    public final C1187u f3292c;

    /* renamed from: d */
    public final Executor f3293d;

    /* renamed from: e */
    public final Handler f3294e;

    /* renamed from: f */
    public final HandlerThread f3295f;

    /* renamed from: g */
    public InterfaceC1134z f3296g;

    /* renamed from: h */
    public InterfaceC1130y f3297h;

    /* renamed from: i */
    public UseCaseConfigFactory f3298i;

    /* renamed from: j */
    public final RetryPolicy f3299j;

    /* renamed from: k */
    public final InterfaceFutureC11769o f3300k;

    /* renamed from: l */
    public InternalInitState f3301l;

    /* renamed from: m */
    public InterfaceFutureC11769o f3302m;

    /* renamed from: n */
    public final Integer f3303n;

    public enum InternalInitState {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public CameraX(Context context, C1187u.b bVar) {
        this(context, bVar, new QuirkSettingsLoader());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0103 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:3:0x0015, B:5:0x001d, B:7:0x003f, B:9:0x0059, B:11:0x0063, B:18:0x0072, B:20:0x0081, B:21:0x0084, B:24:0x008e, B:25:0x009a, B:26:0x009b, B:27:0x00a7, B:28:0x00a8, B:29:0x00b4, B:30:0x00b5, B:34:0x00ce, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0148, B:47:0x014c, B:48:0x0150, B:54:0x015f, B:37:0x0106, B:38:0x010a), top: B:58:0x0015, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void m3503a(final androidx.camera.core.CameraX r14, android.content.Context r15, final java.util.concurrent.Executor r16, final int r17, final androidx.concurrent.futures.CallbackToFutureAdapter.C1421a r18, final long r19) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.CameraX.m3503a(androidx.camera.core.CameraX, android.content.Context, java.util.concurrent.Executor, int, androidx.concurrent.futures.CallbackToFutureAdapter$a, long):void");
    }

    /* renamed from: b */
    public static /* synthetic */ Object m3504b(CameraX cameraX, Context context, CallbackToFutureAdapter.C1421a c1421a) {
        cameraX.m3515k(cameraX.f3293d, SystemClock.elapsedRealtime(), 1, context, c1421a);
        return "CameraX initInternal";
    }

    /* renamed from: g */
    public static C1187u.b m3506g(Context context) {
        ComponentCallbacks2 componentCallbacks2M4324b = AbstractC1098e.m4324b(context);
        if (componentCallbacks2M4324b instanceof C1187u.b) {
            return (C1187u.b) componentCallbacks2M4324b;
        }
        try {
            Context contextM4323a = AbstractC1098e.m4323a(context);
            Bundle bundle = contextM4323a.getPackageManager().getServiceInfo(new ComponentName(contextM4323a, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (C1187u.b) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            AbstractC0967c1.m3808c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            e = e11;
            AbstractC0967c1.m3809d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e12) {
            e = e12;
            AbstractC0967c1.m3809d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e13) {
            e = e13;
            AbstractC0967c1.m3809d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e14) {
            e = e14;
            AbstractC0967c1.m3809d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e15) {
            e = e15;
            AbstractC0967c1.m3809d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e16) {
            e = e16;
            AbstractC0967c1.m3809d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e17) {
            e = e17;
            AbstractC0967c1.m3809d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    /* renamed from: j */
    public static void m3507j(Integer num) {
        synchronized (f3288o) {
            try {
                if (num == null) {
                    return;
                }
                AbstractC1614i.m7164c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray sparseArray = f3289p;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + ((Integer) sparseArray.get(num.intValue())).intValue() : 1));
                m3508o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o */
    public static void m3508o() {
        SparseArray sparseArray = f3289p;
        if (sparseArray.size() == 0) {
            AbstractC0967c1.m3814i();
            return;
        }
        if (sparseArray.get(3) != null) {
            AbstractC0967c1.m3815j(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            AbstractC0967c1.m3815j(4);
        } else if (sparseArray.get(5) != null) {
            AbstractC0967c1.m3815j(5);
        } else if (sparseArray.get(6) != null) {
            AbstractC0967c1.m3815j(6);
        }
    }

    /* renamed from: p */
    public static void m3509p(Context context, C1022d2 c1022d2, InterfaceC21967a interfaceC21967a) {
        if (c1022d2 != null) {
            AbstractC0967c1.m3806a("CameraX", "QuirkSettings from CameraXConfig: " + c1022d2);
        } else {
            c1022d2 = (C1022d2) interfaceC21967a.apply(context);
            AbstractC0967c1.m3806a("CameraX", "QuirkSettings from app metadata: " + c1022d2);
        }
        if (c1022d2 == null) {
            c1022d2 = C1026e2.f3669b;
            AbstractC0967c1.m3806a("CameraX", "QuirkSettings by default: " + c1022d2);
        }
        C1026e2.m4078b().m4081d(c1022d2);
    }

    /* renamed from: d */
    public InterfaceC1130y m3510d() {
        InterfaceC1130y interfaceC1130y = this.f3297h;
        if (interfaceC1130y != null) {
            return interfaceC1130y;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    /* renamed from: e */
    public InterfaceC1134z m3511e() {
        InterfaceC1134z interfaceC1134z = this.f3296g;
        if (interfaceC1134z != null) {
            return interfaceC1134z;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    /* renamed from: f */
    public C1028f0 m3512f() {
        return this.f3290a;
    }

    /* renamed from: h */
    public UseCaseConfigFactory m3513h() {
        UseCaseConfigFactory useCaseConfigFactory = this.f3298i;
        if (useCaseConfigFactory != null) {
            return useCaseConfigFactory;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    /* renamed from: i */
    public InterfaceFutureC11769o m3514i() {
        return this.f3300k;
    }

    /* renamed from: k */
    public final void m3515k(final Executor executor, final long j11, final int i11, final Context context, final CallbackToFutureAdapter.C1421a c1421a) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.s
            @Override // java.lang.Runnable
            public final void run() {
                CameraX.m3503a(this.f4095a, context, executor, i11, c1421a, j11);
            }
        });
    }

    /* renamed from: l */
    public final InterfaceFutureC11769o m3516l(final Context context) {
        InterfaceFutureC11769o interfaceFutureC11769oM5629a;
        synchronized (this.f3291b) {
            AbstractC1614i.m7171j(this.f3301l == InternalInitState.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f3301l = InternalInitState.INITIALIZING;
            interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.r
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return CameraX.m3504b(this.f4073a, context, c1421a);
                }
            });
        }
        return interfaceFutureC11769oM5629a;
    }

    /* renamed from: m */
    public final void m3517m() {
        synchronized (this.f3291b) {
            this.f3301l = InternalInitState.INITIALIZED;
        }
    }

    /* renamed from: n */
    public final void m3518n(RetryPolicy.ExecutionState executionState) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (AbstractC2819a.m13261h()) {
            AbstractC2819a.m13263j("CX:CameraProvider-RetryStatus", executionState != null ? executionState.getStatus() : -1);
        }
    }

    public CameraX(Context context, C1187u.b bVar, InterfaceC21967a interfaceC21967a) {
        this.f3290a = new C1028f0();
        this.f3291b = new Object();
        this.f3301l = InternalInitState.UNINITIALIZED;
        this.f3302m = AbstractC15002n.m52420p(null);
        if (bVar != null) {
            this.f3292c = bVar.getCameraXConfig();
        } else {
            C1187u.b bVarM3506g = m3506g(context);
            if (bVarM3506g == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.f3292c = bVarM3506g.getCameraXConfig();
        }
        m3509p(context, this.f3292c.m4712Y(), interfaceC21967a);
        Executor executorM4707T = this.f3292c.m4707T(null);
        Handler handlerM4713Z = this.f3292c.m4713Z(null);
        this.f3293d = executorM4707T == null ? new ExecutorC1153n() : executorM4707T;
        if (handlerM4713Z == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f3295f = handlerThread;
            handlerThread.start();
            this.f3294e = AbstractC1590h.m7078a(handlerThread.getLooper());
        } else {
            this.f3295f = null;
            this.f3294e = handlerM4713Z;
        }
        Integer num = (Integer) this.f3292c.mo2769d(C1187u.f4115O, null);
        this.f3303n = num;
        m3507j(num);
        this.f3299j = new RetryPolicy.C0945a(this.f3292c.m4710W()).m3676a();
        this.f3300k = m3516l(context);
    }
}
