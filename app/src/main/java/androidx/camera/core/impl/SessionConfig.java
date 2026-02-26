package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.C1039i;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.SessionConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p379l1.C18833f;

/* loaded from: classes3.dex */
public final class SessionConfig {

    /* renamed from: j */
    public static final List f3588j = Arrays.asList(1, 5, 3);

    /* renamed from: a */
    public final List f3589a;

    /* renamed from: b */
    public final AbstractC1002f f3590b;

    /* renamed from: c */
    public final List f3591c;

    /* renamed from: d */
    public final List f3592d;

    /* renamed from: e */
    public final List f3593e;

    /* renamed from: f */
    public final InterfaceC1000d f3594f;

    /* renamed from: g */
    public final C1052l0 f3595g;

    /* renamed from: h */
    public final int f3596h;

    /* renamed from: i */
    public InputConfiguration f3597i;

    public enum SessionError {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* renamed from: androidx.camera.core.impl.SessionConfig$a */
    public static class C0997a {

        /* renamed from: f */
        public InterfaceC1000d f3603f;

        /* renamed from: g */
        public InputConfiguration f3604g;

        /* renamed from: i */
        public AbstractC1002f f3606i;

        /* renamed from: a */
        public final Set f3598a = new LinkedHashSet();

        /* renamed from: b */
        public final C1052l0.a f3599b = new C1052l0.a();

        /* renamed from: c */
        public final List f3600c = new ArrayList();

        /* renamed from: d */
        public final List f3601d = new ArrayList();

        /* renamed from: e */
        public final List f3602e = new ArrayList();

        /* renamed from: h */
        public int f3605h = 0;
    }

    /* renamed from: androidx.camera.core.impl.SessionConfig$b */
    public static class C0998b extends C0997a {
        /* renamed from: q */
        public static C0998b m3979q(InterfaceC1010a3 interfaceC1010a3, Size size) {
            InterfaceC1001e interfaceC1001eMo2764P = interfaceC1010a3.mo2764P(null);
            if (interfaceC1001eMo2764P != null) {
                C0998b c0998b = new C0998b();
                interfaceC1001eMo2764P.mo3075a(size, interfaceC1010a3, c0998b);
                return c0998b;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + interfaceC1010a3.mo2776r(interfaceC1010a3.toString()));
        }

        /* renamed from: A */
        public C0998b m3980A(int i11) {
            if (i11 != 0) {
                this.f3599b.m4195x(i11);
            }
            return this;
        }

        /* renamed from: a */
        public C0998b m3981a(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                AbstractC1059n abstractC1059n = (AbstractC1059n) it.next();
                this.f3599b.m4176c(abstractC1059n);
                if (!this.f3602e.contains(abstractC1059n)) {
                    this.f3602e.add(abstractC1059n);
                }
            }
            return this;
        }

        /* renamed from: b */
        public C0998b m3982b(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                m3986f((CameraDevice.StateCallback) it.next());
            }
            return this;
        }

        /* renamed from: c */
        public C0998b m3983c(Collection collection) {
            this.f3599b.m4174a(collection);
            return this;
        }

        /* renamed from: d */
        public C0998b m3984d(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m3991k((CameraCaptureSession.StateCallback) it.next());
            }
            return this;
        }

        /* renamed from: e */
        public C0998b m3985e(AbstractC1059n abstractC1059n) {
            this.f3599b.m4176c(abstractC1059n);
            if (!this.f3602e.contains(abstractC1059n)) {
                this.f3602e.add(abstractC1059n);
            }
            return this;
        }

        /* renamed from: f */
        public C0998b m3986f(CameraDevice.StateCallback stateCallback) {
            if (this.f3600c.contains(stateCallback)) {
                return this;
            }
            this.f3600c.add(stateCallback);
            return this;
        }

        /* renamed from: g */
        public C0998b m3987g(Config config) {
            this.f3599b.m4178e(config);
            return this;
        }

        /* renamed from: h */
        public C0998b m3988h(DeferrableSurface deferrableSurface) {
            return m3989i(deferrableSurface, DynamicRange.f3305d);
        }

        /* renamed from: i */
        public C0998b m3989i(DeferrableSurface deferrableSurface, DynamicRange dynamicRange) {
            this.f3598a.add(AbstractC1002f.m4007a(deferrableSurface).mo4015b(dynamicRange).mo4014a());
            return this;
        }

        /* renamed from: j */
        public C0998b m3990j(AbstractC1059n abstractC1059n) {
            this.f3599b.m4176c(abstractC1059n);
            return this;
        }

        /* renamed from: k */
        public C0998b m3991k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f3601d.contains(stateCallback)) {
                return this;
            }
            this.f3601d.add(stateCallback);
            return this;
        }

        /* renamed from: l */
        public C0998b m3992l(DeferrableSurface deferrableSurface) {
            return m3993m(deferrableSurface, DynamicRange.f3305d, null, -1);
        }

        /* renamed from: m */
        public C0998b m3993m(DeferrableSurface deferrableSurface, DynamicRange dynamicRange, String str, int i11) {
            this.f3598a.add(AbstractC1002f.m4007a(deferrableSurface).mo4017d(str).mo4015b(dynamicRange).mo4016c(i11).mo4014a());
            this.f3599b.m4179f(deferrableSurface);
            return this;
        }

        /* renamed from: n */
        public C0998b m3994n(String str, Object obj) {
            this.f3599b.m4180g(str, obj);
            return this;
        }

        /* renamed from: o */
        public SessionConfig m3995o() {
            return new SessionConfig(new ArrayList(this.f3598a), new ArrayList(this.f3600c), new ArrayList(this.f3601d), new ArrayList(this.f3602e), this.f3599b.m4181h(), this.f3603f, this.f3604g, this.f3605h, this.f3606i);
        }

        /* renamed from: p */
        public C0998b m3996p() {
            this.f3598a.clear();
            this.f3599b.m4182i();
            return this;
        }

        /* renamed from: r */
        public List m3997r() {
            return Collections.unmodifiableList(this.f3602e);
        }

        /* renamed from: s */
        public boolean m3998s(AbstractC1059n abstractC1059n) {
            return this.f3599b.m4186o(abstractC1059n) || this.f3602e.remove(abstractC1059n);
        }

        /* renamed from: t */
        public C0998b m3999t(InterfaceC1000d interfaceC1000d) {
            this.f3603f = interfaceC1000d;
            return this;
        }

        /* renamed from: u */
        public C0998b m4000u(Range range) {
            this.f3599b.m4188q(range);
            return this;
        }

        /* renamed from: v */
        public C0998b m4001v(Config config) {
            this.f3599b.m4190s(config);
            return this;
        }

        /* renamed from: w */
        public C0998b m4002w(InputConfiguration inputConfiguration) {
            this.f3604g = inputConfiguration;
            return this;
        }

        /* renamed from: x */
        public C0998b m4003x(DeferrableSurface deferrableSurface) {
            this.f3606i = AbstractC1002f.m4007a(deferrableSurface).mo4014a();
            return this;
        }

        /* renamed from: y */
        public C0998b m4004y(int i11) {
            if (i11 != 0) {
                this.f3599b.m4192u(i11);
            }
            return this;
        }

        /* renamed from: z */
        public C0998b m4005z(int i11) {
            this.f3599b.m4193v(i11);
            return this;
        }
    }

    /* renamed from: androidx.camera.core.impl.SessionConfig$c */
    public static final class C0999c implements InterfaceC1000d {

        /* renamed from: a */
        public final AtomicBoolean f3607a = new AtomicBoolean(false);

        /* renamed from: b */
        public final InterfaceC1000d f3608b;

        public C0999c(InterfaceC1000d interfaceC1000d) {
            this.f3608b = interfaceC1000d;
        }

        @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
        /* renamed from: a */
        public void mo2730a(SessionConfig sessionConfig, SessionError sessionError) {
            if (this.f3607a.get()) {
                return;
            }
            this.f3608b.mo2730a(sessionConfig, sessionError);
        }

        /* renamed from: b */
        public void m4006b() {
            this.f3607a.set(true);
        }
    }

    /* renamed from: androidx.camera.core.impl.SessionConfig$d */
    public interface InterfaceC1000d {
        /* renamed from: a */
        void mo2730a(SessionConfig sessionConfig, SessionError sessionError);
    }

    /* renamed from: androidx.camera.core.impl.SessionConfig$e */
    public interface InterfaceC1001e {
        /* renamed from: a */
        void mo3075a(Size size, InterfaceC1010a3 interfaceC1010a3, C0998b c0998b);
    }

    /* renamed from: androidx.camera.core.impl.SessionConfig$f */
    public static abstract class AbstractC1002f {

        /* renamed from: androidx.camera.core.impl.SessionConfig$f$a */
        public static abstract class a {
            /* renamed from: a */
            public abstract AbstractC1002f mo4014a();

            /* renamed from: b */
            public abstract a mo4015b(DynamicRange dynamicRange);

            /* renamed from: c */
            public abstract a mo4016c(int i11);

            /* renamed from: d */
            public abstract a mo4017d(String str);

            /* renamed from: e */
            public abstract a mo4018e(List list);

            /* renamed from: f */
            public abstract a mo4019f(int i11);
        }

        /* renamed from: a */
        public static a m4007a(DeferrableSurface deferrableSurface) {
            return new C1039i.b().m4110g(deferrableSurface).mo4018e(Collections.EMPTY_LIST).mo4017d(null).mo4016c(-1).mo4019f(-1).mo4015b(DynamicRange.f3305d);
        }

        /* renamed from: b */
        public abstract DynamicRange mo4008b();

        /* renamed from: c */
        public abstract int mo4009c();

        /* renamed from: d */
        public abstract String mo4010d();

        /* renamed from: e */
        public abstract List mo4011e();

        /* renamed from: f */
        public abstract DeferrableSurface mo4012f();

        /* renamed from: g */
        public abstract int mo4013g();
    }

    /* renamed from: androidx.camera.core.impl.SessionConfig$g */
    public static final class C1003g extends C0997a {

        /* renamed from: j */
        public final C18833f f3609j = new C18833f();

        /* renamed from: k */
        public boolean f3610k = true;

        /* renamed from: l */
        public boolean f3611l = false;

        /* renamed from: m */
        public List f3612m = new ArrayList();

        /* renamed from: a */
        public static /* synthetic */ void m4020a(C1003g c1003g, SessionConfig sessionConfig, SessionError sessionError) {
            Iterator it = c1003g.f3612m.iterator();
            while (it.hasNext()) {
                ((InterfaceC1000d) it.next()).mo2730a(sessionConfig, sessionError);
            }
        }

        /* renamed from: b */
        public void m4021b(SessionConfig sessionConfig) {
            C1052l0 c1052l0M3973j = sessionConfig.m3973j();
            if (c1052l0M3973j.m4169k() != -1) {
                this.f3611l = true;
                this.f3599b.m4193v(SessionConfig.m3966e(c1052l0M3973j.m4169k(), this.f3599b.m4185n()));
            }
            m4025f(c1052l0M3973j.m4163e());
            m4026g(c1052l0M3973j.m4166h());
            m4027h(c1052l0M3973j.m4170l());
            this.f3599b.m4175b(sessionConfig.m3973j().m4168j());
            this.f3600c.addAll(sessionConfig.m3967c());
            this.f3601d.addAll(sessionConfig.m3974k());
            this.f3599b.m4174a(sessionConfig.m3972i());
            this.f3602e.addAll(sessionConfig.m3976m());
            if (sessionConfig.m3968d() != null) {
                this.f3612m.add(sessionConfig.m3968d());
            }
            if (sessionConfig.m3970g() != null) {
                this.f3604g = sessionConfig.m3970g();
            }
            this.f3598a.addAll(sessionConfig.m3971h());
            this.f3599b.m4184m().addAll(c1052l0M3973j.m4167i());
            if (!m4023d().containsAll(this.f3599b.m4184m())) {
                AbstractC0967c1.m3806a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f3610k = false;
            }
            if (sessionConfig.m3975l() != this.f3605h && sessionConfig.m3975l() != 0 && this.f3605h != 0) {
                AbstractC0967c1.m3806a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f3610k = false;
            } else if (sessionConfig.m3975l() != 0) {
                this.f3605h = sessionConfig.m3975l();
            }
            if (sessionConfig.f3590b != null) {
                if (this.f3606i == sessionConfig.f3590b || this.f3606i == null) {
                    this.f3606i = sessionConfig.f3590b;
                } else {
                    AbstractC0967c1.m3806a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f3610k = false;
                }
            }
            this.f3599b.m4178e(c1052l0M3973j.m4165g());
        }

        /* renamed from: c */
        public SessionConfig m4022c() {
            if (!this.f3610k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f3598a);
            this.f3609j.m60533c(arrayList);
            return new SessionConfig(arrayList, new ArrayList(this.f3600c), new ArrayList(this.f3601d), new ArrayList(this.f3602e), this.f3599b.m4181h(), !this.f3612m.isEmpty() ? new InterfaceC1000d() { // from class: androidx.camera.core.impl.m2
                @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
                /* renamed from: a */
                public final void mo2730a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                    SessionConfig.C1003g.m4020a(this.f3777a, sessionConfig, sessionError);
                }
            } : null, this.f3604g, this.f3605h, this.f3606i);
        }

        /* renamed from: d */
        public final List m4023d() {
            ArrayList arrayList = new ArrayList();
            for (AbstractC1002f abstractC1002f : this.f3598a) {
                arrayList.add(abstractC1002f.mo4012f());
                Iterator it = abstractC1002f.mo4011e().iterator();
                while (it.hasNext()) {
                    arrayList.add((DeferrableSurface) it.next());
                }
            }
            return arrayList;
        }

        /* renamed from: e */
        public boolean m4024e() {
            return this.f3611l && this.f3610k;
        }

        /* renamed from: f */
        public final void m4025f(Range range) {
            Range range2 = AbstractC1070p2.f3804a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f3599b.m4183l().equals(range2)) {
                this.f3599b.m4188q(range);
            } else {
                if (this.f3599b.m4183l().equals(range)) {
                    return;
                }
                this.f3610k = false;
                AbstractC0967c1.m3806a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }

        /* renamed from: g */
        public final void m4026g(int i11) {
            if (i11 != 0) {
                this.f3599b.m4192u(i11);
            }
        }

        /* renamed from: h */
        public final void m4027h(int i11) {
            if (i11 != 0) {
                this.f3599b.m4195x(i11);
            }
        }
    }

    public SessionConfig(List list, List list2, List list3, List list4, C1052l0 c1052l0, InterfaceC1000d interfaceC1000d, InputConfiguration inputConfiguration, int i11, AbstractC1002f abstractC1002f) {
        this.f3589a = list;
        this.f3591c = Collections.unmodifiableList(list2);
        this.f3592d = Collections.unmodifiableList(list3);
        this.f3593e = Collections.unmodifiableList(list4);
        this.f3594f = interfaceC1000d;
        this.f3595g = c1052l0;
        this.f3597i = inputConfiguration;
        this.f3596h = i11;
        this.f3590b = abstractC1002f;
    }

    /* renamed from: b */
    public static SessionConfig m3965b() {
        return new SessionConfig(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new C1052l0.a().m4181h(), null, null, 0, null);
    }

    /* renamed from: e */
    public static int m3966e(int i11, int i12) {
        List list = f3588j;
        return list.indexOf(Integer.valueOf(i11)) >= list.indexOf(Integer.valueOf(i12)) ? i11 : i12;
    }

    /* renamed from: c */
    public List m3967c() {
        return this.f3591c;
    }

    /* renamed from: d */
    public InterfaceC1000d m3968d() {
        return this.f3594f;
    }

    /* renamed from: f */
    public Config m3969f() {
        return this.f3595g.m4165g();
    }

    /* renamed from: g */
    public InputConfiguration m3970g() {
        return this.f3597i;
    }

    /* renamed from: h */
    public List m3971h() {
        return this.f3589a;
    }

    /* renamed from: i */
    public List m3972i() {
        return this.f3595g.m4161c();
    }

    /* renamed from: j */
    public C1052l0 m3973j() {
        return this.f3595g;
    }

    /* renamed from: k */
    public List m3974k() {
        return this.f3592d;
    }

    /* renamed from: l */
    public int m3975l() {
        return this.f3596h;
    }

    /* renamed from: m */
    public List m3976m() {
        return this.f3593e;
    }

    /* renamed from: n */
    public List m3977n() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1002f abstractC1002f : this.f3589a) {
            arrayList.add(abstractC1002f.mo4012f());
            Iterator it = abstractC1002f.mo4011e().iterator();
            while (it.hasNext()) {
                arrayList.add((DeferrableSurface) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: o */
    public int m3978o() {
        return this.f3595g.m4169k();
    }
}
