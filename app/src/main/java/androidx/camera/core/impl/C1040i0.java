package androidx.camera.core.impl;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.concurrent.CameraCoordinator;
import androidx.camera.core.impl.CameraInternal;
import androidx.core.util.AbstractC1614i;
import androidx.tracing.AbstractC2819a;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.impl.i0 */
/* loaded from: classes3.dex */
public final class C1040i0 implements CameraCoordinator.InterfaceC0969a {

    /* renamed from: a */
    public final StringBuilder f3722a = new StringBuilder();

    /* renamed from: b */
    public final Object f3723b;

    /* renamed from: c */
    public int f3724c;

    /* renamed from: d */
    public final CameraCoordinator f3725d;

    /* renamed from: e */
    public final Map f3726e;

    /* renamed from: f */
    public int f3727f;

    /* renamed from: androidx.camera.core.impl.i0$a */
    public static class a {

        /* renamed from: a */
        public CameraInternal.State f3728a;

        /* renamed from: b */
        public final Executor f3729b;

        /* renamed from: c */
        public final b f3730c;

        /* renamed from: d */
        public final c f3731d;

        public a(CameraInternal.State state, Executor executor, b bVar, c cVar) {
            this.f3728a = state;
            this.f3729b = executor;
            this.f3730c = bVar;
            this.f3731d = cVar;
        }

        /* renamed from: a */
        public CameraInternal.State m4122a() {
            return this.f3728a;
        }

        /* renamed from: b */
        public void m4123b() {
            try {
                Executor executor = this.f3729b;
                final b bVar = this.f3730c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.mo2663a();
                    }
                });
            } catch (RejectedExecutionException e11) {
                AbstractC0967c1.m3809d("CameraStateRegistry", "Unable to notify camera to configure.", e11);
            }
        }

        /* renamed from: c */
        public void m4124c() {
            try {
                Executor executor = this.f3729b;
                final c cVar = this.f3731d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.mo2661a();
                    }
                });
            } catch (RejectedExecutionException e11) {
                AbstractC0967c1.m3809d("CameraStateRegistry", "Unable to notify camera to open.", e11);
            }
        }

        /* renamed from: d */
        public CameraInternal.State m4125d(CameraInternal.State state) {
            CameraInternal.State state2 = this.f3728a;
            this.f3728a = state;
            return state2;
        }
    }

    /* renamed from: androidx.camera.core.impl.i0$b */
    public interface b {
        /* renamed from: a */
        void mo2663a();
    }

    /* renamed from: androidx.camera.core.impl.i0$c */
    public interface c {
        /* renamed from: a */
        void mo2661a();
    }

    public C1040i0(CameraCoordinator cameraCoordinator, int i11) {
        Object obj = new Object();
        this.f3723b = obj;
        this.f3726e = new HashMap();
        this.f3724c = i11;
        synchronized (obj) {
            this.f3725d = cameraCoordinator;
            this.f3727f = this.f3724c;
        }
    }

    /* renamed from: d */
    public static boolean m4111d(CameraInternal.State state) {
        return state != null && state.holdsCameraSlot();
    }

    /* renamed from: h */
    public static void m4112h(InterfaceC1147l interfaceC1147l, CameraInternal.State state) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (AbstractC2819a.m13261h()) {
            AbstractC2819a.m13263j("CX:State[" + interfaceC1147l + "]", state.ordinal());
        }
    }

    @Override // androidx.camera.core.concurrent.CameraCoordinator.InterfaceC0969a
    /* renamed from: a */
    public void mo3823a(int i11, int i12) {
        synchronized (this.f3723b) {
            boolean z11 = true;
            this.f3724c = i12 == 2 ? 2 : 1;
            boolean z12 = i11 != 2 && i12 == 2;
            if (i11 != 2 || i12 == 2) {
                z11 = false;
            }
            if (z12 || z11) {
                m4116f();
            }
        }
    }

    /* renamed from: b */
    public final a m4113b(String str) {
        for (InterfaceC1147l interfaceC1147l : this.f3726e.keySet()) {
            if (str.equals(((InterfaceC1012b0) interfaceC1147l.mo2617a()).mo3248c())) {
                return (a) this.f3726e.get(interfaceC1147l);
            }
        }
        return null;
    }

    /* renamed from: c */
    public boolean m4114c() {
        synchronized (this.f3723b) {
            try {
                Iterator it = this.f3726e.entrySet().iterator();
                while (it.hasNext()) {
                    if (((a) ((Map.Entry) it.next()).getValue()).m4122a() == CameraInternal.State.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m4115e(androidx.camera.core.InterfaceC1147l r7, androidx.camera.core.impl.CameraInternal.State r8, boolean r9) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f3723b
            monitor-enter(r0)
            int r1 = r6.f3727f     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.RELEASED     // Catch: java.lang.Throwable -> Le
            if (r8 != r2) goto L11
            androidx.camera.core.impl.CameraInternal$State r2 = r6.m4120k(r7)     // Catch: java.lang.Throwable -> Le
            goto L15
        Le:
            r7 = move-exception
            goto Lbf
        L11:
            androidx.camera.core.impl.CameraInternal$State r2 = r6.m4121l(r7, r8)     // Catch: java.lang.Throwable -> Le
        L15:
            if (r2 != r8) goto L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return
        L19:
            androidx.camera.core.concurrent.CameraCoordinator r2 = r6.f3725d     // Catch: java.lang.Throwable -> Le
            int r2 = r2.mo3820b()     // Catch: java.lang.Throwable -> Le
            r3 = 2
            r4 = 0
            if (r2 != r3) goto L3e
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.CONFIGURED     // Catch: java.lang.Throwable -> Le
            if (r8 != r2) goto L3e
            androidx.camera.core.CameraInfo r2 = r7.mo2617a()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.b0 r2 = (androidx.camera.core.impl.InterfaceC1012b0) r2     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = r2.mo3248c()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.concurrent.CameraCoordinator r3 = r6.f3725d     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = r3.mo3819a(r2)     // Catch: java.lang.Throwable -> Le
            if (r2 == 0) goto L3e
            androidx.camera.core.impl.i0$a r2 = r6.m4113b(r2)     // Catch: java.lang.Throwable -> Le
            goto L3f
        L3e:
            r2 = r4
        L3f:
            r3 = 1
            if (r1 >= r3) goto L7f
            int r1 = r6.f3727f     // Catch: java.lang.Throwable -> Le
            if (r1 <= 0) goto L7f
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le
            r4.<init>()     // Catch: java.lang.Throwable -> Le
            java.util.Map r8 = r6.f3726e     // Catch: java.lang.Throwable -> Le
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Throwable -> Le
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Le
        L55:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L97
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> Le
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> Le
            java.lang.Object r3 = r1.getValue()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.i0$a r3 = (androidx.camera.core.impl.C1040i0.a) r3     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.CameraInternal$State r3 = r3.m4122a()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.CameraInternal$State r5 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch: java.lang.Throwable -> Le
            if (r3 != r5) goto L55
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.l r3 = (androidx.camera.core.InterfaceC1147l) r3     // Catch: java.lang.Throwable -> Le
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.i0$a r1 = (androidx.camera.core.impl.C1040i0.a) r1     // Catch: java.lang.Throwable -> Le
            r4.put(r3, r1)     // Catch: java.lang.Throwable -> Le
            goto L55
        L7f:
            androidx.camera.core.impl.CameraInternal$State r1 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch: java.lang.Throwable -> Le
            if (r8 != r1) goto L97
            int r8 = r6.f3727f     // Catch: java.lang.Throwable -> Le
            if (r8 <= 0) goto L97
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le
            r4.<init>()     // Catch: java.lang.Throwable -> Le
            java.util.Map r8 = r6.f3726e     // Catch: java.lang.Throwable -> Le
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.i0$a r8 = (androidx.camera.core.impl.C1040i0.a) r8     // Catch: java.lang.Throwable -> Le
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> Le
        L97:
            if (r4 == 0) goto L9e
            if (r9 != 0) goto L9e
            r4.remove(r7)     // Catch: java.lang.Throwable -> Le
        L9e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            if (r4 == 0) goto Lb9
            java.util.Collection r7 = r4.values()
            java.util.Iterator r7 = r7.iterator()
        La9:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lb9
            java.lang.Object r8 = r7.next()
            androidx.camera.core.impl.i0$a r8 = (androidx.camera.core.impl.C1040i0.a) r8
            r8.m4124c()
            goto La9
        Lb9:
            if (r2 == 0) goto Lbe
            r2.m4123b()
        Lbe:
            return
        Lbf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.C1040i0.m4115e(androidx.camera.core.l, androidx.camera.core.impl.CameraInternal$State, boolean):void");
    }

    /* renamed from: f */
    public final void m4116f() {
        if (AbstractC0967c1.m3811f("CameraStateRegistry")) {
            this.f3722a.setLength(0);
            this.f3722a.append("Recalculating open cameras:\n");
            this.f3722a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f3722a.append("-------------------------------------------------------------------\n");
        }
        int i11 = 0;
        for (Map.Entry entry : this.f3726e.entrySet()) {
            if (AbstractC0967c1.m3811f("CameraStateRegistry")) {
                this.f3722a.append(String.format(Locale.US, "%-45s%-22s\n", ((InterfaceC1147l) entry.getKey()).toString(), ((a) entry.getValue()).m4122a() != null ? ((a) entry.getValue()).m4122a().toString() : "UNKNOWN"));
            }
            if (m4111d(((a) entry.getValue()).m4122a())) {
                i11++;
            }
        }
        if (AbstractC0967c1.m3811f("CameraStateRegistry")) {
            this.f3722a.append("-------------------------------------------------------------------\n");
            this.f3722a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i11), Integer.valueOf(this.f3724c)));
            AbstractC0967c1.m3806a("CameraStateRegistry", this.f3722a.toString());
        }
        this.f3727f = Math.max(this.f3724c - i11, 0);
    }

    /* renamed from: g */
    public void m4117g(InterfaceC1147l interfaceC1147l, Executor executor, b bVar, c cVar) {
        synchronized (this.f3723b) {
            AbstractC1614i.m7171j(!this.f3726e.containsKey(interfaceC1147l), "Camera is already registered: " + interfaceC1147l);
            this.f3726e.put(interfaceC1147l, new a(null, executor, bVar, cVar));
        }
    }

    /* renamed from: i */
    public boolean m4118i(InterfaceC1147l interfaceC1147l) {
        boolean z11;
        synchronized (this.f3723b) {
            try {
                a aVar = (a) AbstractC1614i.m7169h((a) this.f3726e.get(interfaceC1147l), "Camera must first be registered with registerCamera()");
                if (AbstractC0967c1.m3811f("CameraStateRegistry")) {
                    this.f3722a.setLength(0);
                    this.f3722a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC1147l, Integer.valueOf(this.f3727f), Boolean.valueOf(m4111d(aVar.m4122a())), aVar.m4122a()));
                }
                if (this.f3727f > 0 || m4111d(aVar.m4122a())) {
                    CameraInternal.State state = CameraInternal.State.OPENING;
                    aVar.m4125d(state);
                    m4112h(interfaceC1147l, state);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (AbstractC0967c1.m3811f("CameraStateRegistry")) {
                    this.f3722a.append(String.format(Locale.US, " --> %s", z11 ? "SUCCESS" : "FAIL"));
                    AbstractC0967c1.m3806a("CameraStateRegistry", this.f3722a.toString());
                }
                if (z11) {
                    m4116f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: j */
    public boolean m4119j(String str, String str2) {
        synchronized (this.f3723b) {
            try {
                boolean z11 = true;
                if (this.f3725d.mo3820b() != 2) {
                    return true;
                }
                a aVarM4113b = m4113b(str);
                CameraInternal.State stateM4122a = aVarM4113b != null ? aVarM4113b.m4122a() : null;
                a aVarM4113b2 = str2 != null ? m4113b(str2) : null;
                CameraInternal.State stateM4122a2 = aVarM4113b2 != null ? aVarM4113b2.m4122a() : null;
                CameraInternal.State state = CameraInternal.State.OPEN;
                boolean z12 = state.equals(stateM4122a) || CameraInternal.State.CONFIGURED.equals(stateM4122a);
                boolean z13 = state.equals(stateM4122a2) || CameraInternal.State.CONFIGURED.equals(stateM4122a2);
                if (!z12 || !z13) {
                    z11 = false;
                }
                return z11;
            } finally {
            }
        }
    }

    /* renamed from: k */
    public final CameraInternal.State m4120k(InterfaceC1147l interfaceC1147l) {
        a aVar = (a) this.f3726e.remove(interfaceC1147l);
        if (aVar == null) {
            return null;
        }
        m4116f();
        return aVar.m4122a();
    }

    /* renamed from: l */
    public final CameraInternal.State m4121l(InterfaceC1147l interfaceC1147l, CameraInternal.State state) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        CameraInternal.State stateM4125d = ((a) AbstractC1614i.m7169h((a) this.f3726e.get(interfaceC1147l), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).m4125d(state);
        CameraInternal.State state2 = CameraInternal.State.OPENING;
        if (state == state2) {
            AbstractC1614i.m7171j(m4111d(state) || stateM4125d == state2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (stateM4125d != state) {
            m4112h(interfaceC1147l, state);
            m4116f();
        }
        return stateM4125d;
    }
}
