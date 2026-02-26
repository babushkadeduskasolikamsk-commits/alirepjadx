package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.AbstractC8354h;
import com.bumptech.glide.request.AbstractC8442a;
import com.bumptech.glide.request.C8443b;
import com.bumptech.glide.request.C8446e;
import com.bumptech.glide.request.C8448g;
import com.bumptech.glide.request.C8450i;
import com.bumptech.glide.request.InterfaceC8445d;
import com.bumptech.glide.request.InterfaceC8447f;
import com.bumptech.glide.request.InterfaceFutureC8444c;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p315j$.util.Objects;
import p533qv.InterfaceC20534i;
import sv.C21639a;
import tv.AbstractC21939e;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.i */
/* loaded from: classes.dex */
public class C8307i extends AbstractC8442a implements Cloneable {

    /* renamed from: O */
    public static final C8448g f25562O = (C8448g) ((C8448g) ((C8448g) new C8448g().mo31874j(AbstractC8354h.f25772c)).mo31873i0(Priority.LOW)).mo31890r0(true);

    /* renamed from: A */
    public final Context f25563A;

    /* renamed from: B */
    public final ComponentCallbacks2C8308j f25564B;

    /* renamed from: C */
    public final Class f25565C;

    /* renamed from: D */
    public final ComponentCallbacks2C8299c f25566D;

    /* renamed from: E */
    public final C8301e f25567E;

    /* renamed from: F */
    public AbstractC8309k f25568F;

    /* renamed from: G */
    public Object f25569G;

    /* renamed from: H */
    public List f25570H;

    /* renamed from: I */
    public C8307i f25571I;

    /* renamed from: J */
    public C8307i f25572J;

    /* renamed from: K */
    public Float f25573K;

    /* renamed from: L */
    public boolean f25574L;

    /* renamed from: M */
    public boolean f25575M;

    /* renamed from: N */
    public boolean f25576N;

    /* renamed from: com.bumptech.glide.i$a */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25577a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f25578b;

        static {
            int[] iArr = new int[Priority.values().length];
            f25578b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25578b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25578b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25578b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f25577a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25577a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25577a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25577a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25577a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25577a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25577a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f25577a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C8307i(ComponentCallbacks2C8299c componentCallbacks2C8299c, ComponentCallbacks2C8308j componentCallbacks2C8308j, Class cls, Context context) {
        this.f25574L = true;
        this.f25566D = componentCallbacks2C8299c;
        this.f25564B = componentCallbacks2C8308j;
        this.f25565C = cls;
        this.f25563A = context;
        this.f25568F = componentCallbacks2C8308j.m31323r(cls);
        this.f25567E = componentCallbacks2C8299c.m31220i();
        m31286J0(componentCallbacks2C8308j.m31321p());
        mo31301a(componentCallbacks2C8308j.m31322q());
    }

    @Override // com.bumptech.glide.request.AbstractC8442a
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public C8307i mo31301a(AbstractC8442a abstractC8442a) {
        AbstractC21945k.m70053d(abstractC8442a);
        return (C8307i) super.mo31301a(abstractC8442a);
    }

    /* renamed from: B0 */
    public final C8307i m31278B0(C8307i c8307i) {
        return (C8307i) ((C8307i) c8307i.mo31892s0(this.f25563A.getTheme())).mo31886p0(C21639a.m69369b(this.f25563A));
    }

    /* renamed from: C0 */
    public final InterfaceC8445d m31279C0(InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, AbstractC8442a abstractC8442a, Executor executor) {
        return m31280D0(new Object(), interfaceC20534i, interfaceC8447f, null, this.f25568F, abstractC8442a.m31840D(), abstractC8442a.m31837A(), abstractC8442a.m31903z(), abstractC8442a, executor);
    }

    /* renamed from: D0 */
    public final InterfaceC8445d m31280D0(Object obj, InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, RequestCoordinator requestCoordinator, AbstractC8309k abstractC8309k, Priority priority, int i11, int i12, AbstractC8442a abstractC8442a, Executor executor) {
        C8443b c8443b;
        RequestCoordinator requestCoordinator2;
        Object obj2;
        InterfaceC20534i interfaceC20534i2;
        InterfaceC8447f interfaceC8447f2;
        AbstractC8309k abstractC8309k2;
        Priority priority2;
        int i13;
        int i14;
        AbstractC8442a abstractC8442a2;
        Executor executor2;
        C8307i c8307i;
        if (this.f25572J != null) {
            c8443b = new C8443b(obj, requestCoordinator);
            requestCoordinator2 = c8443b;
            c8307i = this;
            obj2 = obj;
            interfaceC20534i2 = interfaceC20534i;
            interfaceC8447f2 = interfaceC8447f;
            abstractC8309k2 = abstractC8309k;
            priority2 = priority;
            i13 = i11;
            i14 = i12;
            abstractC8442a2 = abstractC8442a;
            executor2 = executor;
        } else {
            c8443b = null;
            requestCoordinator2 = requestCoordinator;
            obj2 = obj;
            interfaceC20534i2 = interfaceC20534i;
            interfaceC8447f2 = interfaceC8447f;
            abstractC8309k2 = abstractC8309k;
            priority2 = priority;
            i13 = i11;
            i14 = i12;
            abstractC8442a2 = abstractC8442a;
            executor2 = executor;
            c8307i = this;
        }
        InterfaceC8445d interfaceC8445dM31281E0 = c8307i.m31281E0(obj2, interfaceC20534i2, interfaceC8447f2, requestCoordinator2, abstractC8309k2, priority2, i13, i14, abstractC8442a2, executor2);
        if (c8443b == null) {
            return interfaceC8445dM31281E0;
        }
        int iM31837A = this.f25572J.m31837A();
        int iM31903z = this.f25572J.m31903z();
        if (AbstractC21946l.m70076v(i11, i12) && !this.f25572J.m31859X()) {
            iM31837A = abstractC8442a.m31837A();
            iM31903z = abstractC8442a.m31903z();
        }
        C8307i c8307i2 = this.f25572J;
        C8443b c8443b2 = c8443b;
        c8443b2.m31908n(interfaceC8445dM31281E0, c8307i2.m31280D0(obj, interfaceC20534i, interfaceC8447f, c8443b2, c8307i2.f25568F, c8307i2.m31840D(), iM31837A, iM31903z, this.f25572J, executor));
        return c8443b2;
    }

    /* renamed from: E0 */
    public final InterfaceC8445d m31281E0(Object obj, InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, RequestCoordinator requestCoordinator, AbstractC8309k abstractC8309k, Priority priority, int i11, int i12, AbstractC8442a abstractC8442a, Executor executor) {
        C8307i c8307i = this.f25571I;
        if (c8307i == null) {
            if (this.f25573K == null) {
                return m31303b1(obj, interfaceC20534i, interfaceC8447f, abstractC8442a, requestCoordinator, abstractC8309k, priority, i11, i12, executor);
            }
            C8450i c8450i = new C8450i(obj, requestCoordinator);
            c8450i.m31925m(m31303b1(obj, interfaceC20534i, interfaceC8447f, abstractC8442a, c8450i, abstractC8309k, priority, i11, i12, executor), m31303b1(obj, interfaceC20534i, interfaceC8447f, abstractC8442a.clone().mo31888q0(this.f25573K.floatValue()), c8450i, abstractC8309k, m31285I0(priority), i11, i12, executor));
            return c8450i;
        }
        if (this.f25576N) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC8309k abstractC8309k2 = c8307i.f25574L ? abstractC8309k : c8307i.f25568F;
        Priority priorityM31840D = c8307i.m31852P() ? this.f25571I.m31840D() : m31285I0(priority);
        int iM31837A = this.f25571I.m31837A();
        int iM31903z = this.f25571I.m31903z();
        if (AbstractC21946l.m70076v(i11, i12) && !this.f25571I.m31859X()) {
            iM31837A = abstractC8442a.m31837A();
            iM31903z = abstractC8442a.m31903z();
        }
        C8450i c8450i2 = new C8450i(obj, requestCoordinator);
        InterfaceC8445d interfaceC8445dM31303b1 = m31303b1(obj, interfaceC20534i, interfaceC8447f, abstractC8442a, c8450i2, abstractC8309k, priority, i11, i12, executor);
        this.f25576N = true;
        C8307i c8307i2 = this.f25571I;
        InterfaceC8445d interfaceC8445dM31280D0 = c8307i2.m31280D0(obj, interfaceC20534i, interfaceC8447f, c8450i2, abstractC8309k2, priorityM31840D, iM31837A, iM31903z, c8307i2, executor);
        this.f25576N = false;
        c8450i2.m31925m(interfaceC8445dM31303b1, interfaceC8445dM31280D0);
        return c8450i2;
    }

    @Override // com.bumptech.glide.request.AbstractC8442a
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public C8307i clone() {
        C8307i c8307i = (C8307i) super.clone();
        c8307i.f25568F = c8307i.f25568F.clone();
        if (c8307i.f25570H != null) {
            c8307i.f25570H = new ArrayList(c8307i.f25570H);
        }
        C8307i c8307i2 = c8307i.f25571I;
        if (c8307i2 != null) {
            c8307i.f25571I = c8307i2.clone();
        }
        C8307i c8307i3 = c8307i.f25572J;
        if (c8307i3 != null) {
            c8307i.f25572J = c8307i3.clone();
        }
        return c8307i;
    }

    /* renamed from: G0 */
    public InterfaceFutureC8444c m31283G0(int i11, int i12) {
        return mo31284H0().m31304c1(i11, i12);
    }

    /* renamed from: H0 */
    public C8307i mo31284H0() {
        return new C8307i(File.class, this).mo31301a(f25562O);
    }

    /* renamed from: I0 */
    public final Priority m31285I0(Priority priority) {
        int i11 = a.f25578b[priority.ordinal()];
        if (i11 == 1) {
            return Priority.NORMAL;
        }
        if (i11 == 2) {
            return Priority.HIGH;
        }
        if (i11 == 3 || i11 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m31840D());
    }

    /* renamed from: J0 */
    public final void m31286J0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mo31308z0((InterfaceC8447f) it.next());
        }
    }

    /* renamed from: K0 */
    public InterfaceC20534i m31287K0(InterfaceC20534i interfaceC20534i) {
        return m31289M0(interfaceC20534i, null, AbstractC21939e.m70042b());
    }

    /* renamed from: L0 */
    public final InterfaceC20534i m31288L0(InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, AbstractC8442a abstractC8442a, Executor executor) {
        AbstractC21945k.m70053d(interfaceC20534i);
        if (!this.f25575M) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        InterfaceC8445d interfaceC8445dM31279C0 = m31279C0(interfaceC20534i, interfaceC8447f, abstractC8442a, executor);
        InterfaceC8445d interfaceC8445dMo31909a = interfaceC20534i.mo31909a();
        if (interfaceC8445dM31279C0.mo31818g(interfaceC8445dMo31909a) && !m31291O0(abstractC8442a, interfaceC8445dMo31909a)) {
            if (!((InterfaceC8445d) AbstractC21945k.m70053d(interfaceC8445dMo31909a)).isRunning()) {
                interfaceC8445dMo31909a.mo31819h();
            }
            return interfaceC20534i;
        }
        this.f25564B.m31319n(interfaceC20534i);
        interfaceC20534i.mo31911g(interfaceC8445dM31279C0);
        this.f25564B.m31311C(interfaceC20534i, interfaceC8445dM31279C0);
        return interfaceC20534i;
    }

    /* renamed from: M0 */
    public InterfaceC20534i m31289M0(InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, Executor executor) {
        return m31288L0(interfaceC20534i, interfaceC8447f, this, executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* renamed from: N0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p533qv.AbstractC20535j m31290N0(android.widget.ImageView r4) {
        /*
            r3 = this;
            tv.AbstractC21946l.m70056b()
            tv.AbstractC21945k.m70053d(r4)
            boolean r0 = r3.m31858W()
            if (r0 != 0) goto L4c
            boolean r0 = r3.m31856U()
            if (r0 == 0) goto L4c
            android.widget.ImageView$ScaleType r0 = r4.getScaleType()
            if (r0 == 0) goto L4c
            int[] r0 = com.bumptech.glide.C8307i.a.f25577a
            android.widget.ImageView$ScaleType r1 = r4.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L43;
                case 2: goto L3a;
                case 3: goto L31;
                case 4: goto L31;
                case 5: goto L31;
                case 6: goto L28;
                default: goto L27;
            }
        L27:
            goto L4c
        L28:
            com.bumptech.glide.request.a r0 = r3.clone()
            com.bumptech.glide.request.a r0 = r0.mo31862a0()
            goto L4d
        L31:
            com.bumptech.glide.request.a r0 = r3.clone()
            com.bumptech.glide.request.a r0 = r0.mo31863b0()
            goto L4d
        L3a:
            com.bumptech.glide.request.a r0 = r3.clone()
            com.bumptech.glide.request.a r0 = r0.mo31862a0()
            goto L4d
        L43:
            com.bumptech.glide.request.a r0 = r3.clone()
            com.bumptech.glide.request.a r0 = r0.mo31861Z()
            goto L4d
        L4c:
            r0 = r3
        L4d:
            com.bumptech.glide.e r1 = r3.f25567E
            java.lang.Class r2 = r3.f25565C
            qv.j r4 = r1.m31235a(r4, r2)
            r1 = 0
            java.util.concurrent.Executor r2 = tv.AbstractC21939e.m70042b()
            qv.i r4 = r3.m31288L0(r4, r1, r0, r2)
            qv.j r4 = (p533qv.AbstractC20535j) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.C8307i.m31290N0(android.widget.ImageView):qv.j");
    }

    /* renamed from: O0 */
    public final boolean m31291O0(AbstractC8442a abstractC8442a, InterfaceC8445d interfaceC8445d) {
        return !abstractC8442a.m31851O() && interfaceC8445d.isComplete();
    }

    /* renamed from: P0 */
    public C8307i mo31292P0(InterfaceC8447f interfaceC8447f) {
        if (m31848L()) {
            return clone().mo31292P0(interfaceC8447f);
        }
        this.f25570H = null;
        return mo31308z0(interfaceC8447f);
    }

    /* renamed from: R0 */
    public C8307i mo31293R0(Bitmap bitmap) {
        return m31300Z0(bitmap).mo31301a(C8448g.m31918B0(AbstractC8354h.f25771b));
    }

    /* renamed from: S0 */
    public C8307i mo31294S0(Uri uri) {
        return m31302a1(uri, m31300Z0(uri));
    }

    /* renamed from: T0 */
    public C8307i mo31295T0(File file) {
        return m31300Z0(file);
    }

    /* renamed from: U0 */
    public C8307i mo31296U0(Integer num) {
        return m31278B0(m31300Z0(num));
    }

    /* renamed from: V0 */
    public C8307i mo31297V0(Object obj) {
        return m31300Z0(obj);
    }

    /* renamed from: W0 */
    public C8307i mo31298W0(String str) {
        return m31300Z0(str);
    }

    /* renamed from: X0 */
    public C8307i mo31299X0(byte[] bArr) {
        C8307i c8307iM31300Z0 = m31300Z0(bArr);
        if (!c8307iM31300Z0.m31849M()) {
            c8307iM31300Z0 = c8307iM31300Z0.mo31301a(C8448g.m31918B0(AbstractC8354h.f25771b));
        }
        return !c8307iM31300Z0.m31855T() ? c8307iM31300Z0.mo31301a(C8448g.m31920D0(true)) : c8307iM31300Z0;
    }

    /* renamed from: Z0 */
    public final C8307i m31300Z0(Object obj) {
        if (m31848L()) {
            return clone().m31300Z0(obj);
        }
        this.f25569G = obj;
        this.f25575M = true;
        return (C8307i) m31882n0();
    }

    /* renamed from: a1 */
    public final C8307i m31302a1(Uri uri, C8307i c8307i) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? c8307i : m31278B0(c8307i);
    }

    /* renamed from: b1 */
    public final InterfaceC8445d m31303b1(Object obj, InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, AbstractC8442a abstractC8442a, RequestCoordinator requestCoordinator, AbstractC8309k abstractC8309k, Priority priority, int i11, int i12, Executor executor) {
        Context context = this.f25563A;
        C8301e c8301e = this.f25567E;
        return SingleRequest.m31811x(context, c8301e, obj, this.f25569G, this.f25565C, abstractC8442a, i11, i12, priority, interfaceC20534i, interfaceC8447f, this.f25570H, requestCoordinator, c8301e.m31240f(), abstractC8309k.m31337d(), executor);
    }

    /* renamed from: c1 */
    public InterfaceFutureC8444c m31304c1(int i11, int i12) {
        C8446e c8446e = new C8446e(i11, i12);
        return (InterfaceFutureC8444c) m31289M0(c8446e, c8446e, AbstractC21939e.m70041a());
    }

    /* renamed from: d1 */
    public C8307i mo31305d1(C8307i c8307i) {
        if (m31848L()) {
            return clone().mo31305d1(c8307i);
        }
        this.f25571I = c8307i;
        return (C8307i) m31882n0();
    }

    /* renamed from: e1 */
    public C8307i mo31306e1(AbstractC8309k abstractC8309k) {
        if (m31848L()) {
            return clone().mo31306e1(abstractC8309k);
        }
        this.f25568F = (AbstractC8309k) AbstractC21945k.m70053d(abstractC8309k);
        this.f25574L = false;
        return (C8307i) m31882n0();
    }

    @Override // com.bumptech.glide.request.AbstractC8442a
    public boolean equals(Object obj) {
        if (obj instanceof C8307i) {
            C8307i c8307i = (C8307i) obj;
            if (super.equals(c8307i) && Objects.equals(this.f25565C, c8307i.f25565C) && this.f25568F.equals(c8307i.f25568F) && Objects.equals(this.f25569G, c8307i.f25569G) && Objects.equals(this.f25570H, c8307i.f25570H) && Objects.equals(this.f25571I, c8307i.f25571I) && Objects.equals(this.f25572J, c8307i.f25572J) && Objects.equals(this.f25573K, c8307i.f25573K) && this.f25574L == c8307i.f25574L && this.f25575M == c8307i.f25575M) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.AbstractC8442a
    public int hashCode() {
        return AbstractC21946l.m70072r(this.f25575M, AbstractC21946l.m70072r(this.f25574L, AbstractC21946l.m70071q(this.f25573K, AbstractC21946l.m70071q(this.f25572J, AbstractC21946l.m70071q(this.f25571I, AbstractC21946l.m70071q(this.f25570H, AbstractC21946l.m70071q(this.f25569G, AbstractC21946l.m70071q(this.f25568F, AbstractC21946l.m70071q(this.f25565C, super.hashCode())))))))));
    }

    /* renamed from: z0 */
    public C8307i mo31308z0(InterfaceC8447f interfaceC8447f) {
        if (m31848L()) {
            return clone().mo31308z0(interfaceC8447f);
        }
        if (interfaceC8447f != null) {
            if (this.f25570H == null) {
                this.f25570H = new ArrayList();
            }
            this.f25570H.add(interfaceC8447f);
        }
        return (C8307i) m31882n0();
    }

    public C8307i(Class cls, C8307i c8307i) {
        this(c8307i.f25566D, c8307i.f25564B, cls, c8307i.f25563A);
        this.f25569G = c8307i.f25569G;
        this.f25575M = c8307i.f25575M;
        mo31301a(c8307i);
    }
}
