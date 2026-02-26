package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import io.appmetrica.analytics.locationapi.internal.LocationClient;

/* renamed from: io.appmetrica.analytics.impl.ga */
/* loaded from: classes6.dex */
public final class C16278ga {

    /* renamed from: C */
    public static volatile C16278ga f47728C;

    /* renamed from: a */
    public final Context f47731a;

    /* renamed from: b */
    public volatile C15749Kf f47732b;

    /* renamed from: c */
    public volatile C15616F6 f47733c;

    /* renamed from: e */
    public volatile C16321i3 f47735e;

    /* renamed from: f */
    public volatile C15776Li f47736f;

    /* renamed from: g */
    public volatile C15972U f47737g;

    /* renamed from: h */
    public volatile C16270g2 f47738h;

    /* renamed from: i */
    public volatile PlatformIdentifiers f47739i;

    /* renamed from: j */
    public volatile C15868Pe f47740j;

    /* renamed from: k */
    public volatile C16096Z3 f47741k;

    /* renamed from: l */
    public volatile C16657ve f47742l;

    /* renamed from: m */
    public volatile C15533Bn f47743m;

    /* renamed from: n */
    public volatile C15578Di f47744n;

    /* renamed from: o */
    public volatile C16554rb f47745o;

    /* renamed from: p */
    public C15730Jk f47746p;

    /* renamed from: r */
    public volatile C15818Nc f47748r;

    /* renamed from: w */
    public volatile InterfaceC16654vb f47753w;

    /* renamed from: x */
    public volatile C16615tm f47754x;

    /* renamed from: y */
    public volatile C15555Ck f47755y;

    /* renamed from: z */
    public volatile C16081Yc f47756z;

    /* renamed from: q */
    public final C16253fa f47747q = new C16253fa();

    /* renamed from: s */
    public final C16755zc f47749s = new C16755zc();

    /* renamed from: t */
    public final C15522Bc f47750t = new C15522Bc();

    /* renamed from: u */
    public final C16589sl f47751u = new C16589sl();

    /* renamed from: v */
    public final C16687wj f47752v = new C16687wj();

    /* renamed from: A */
    public final C16481od f47729A = new C16481od();

    /* renamed from: B */
    public final UtilityServiceProvider f47730B = new UtilityServiceProvider();

    /* renamed from: d */
    public final C15504Aj f47734d = new C15504Aj();

    public C16278ga(Context context) {
        this.f47731a = context;
    }

    /* renamed from: a */
    public static void m54854a(Context context) {
        if (f47728C == null) {
            synchronized (C16278ga.class) {
                try {
                    if (f47728C == null) {
                        f47728C = new C16278ga(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: h */
    public static C16278ga m54855h() {
        return f47728C;
    }

    /* renamed from: A */
    public final void m54856A() {
        if (this.f47740j == null) {
            synchronized (this) {
                try {
                    if (this.f47740j == null) {
                        AbstractC16190cm abstractC16190cmM54643a = C16165bm.m54643a(C16757ze.class);
                        Context context = this.f47731a;
                        ProtobufStateStorage<Object> protobufStateStorageMo54359a = abstractC16190cmM54643a.mo54359a(context, abstractC16190cmM54643a.mo54360c(context));
                        C16757ze c16757ze = (C16757ze) protobufStateStorageMo54359a.read();
                        this.f47740j = new C15868Pe(this.f47731a, protobufStateStorageMo54359a, new C15649Ge(), new C16707xe(c16757ze), new C15844Oe(), new C15624Fe(this.f47731a), new C15748Ke(m54855h().m54878w()), new C15499Ae(), c16757ze, "[PreloadInfoStorage]");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public final C16270g2 m54858b() {
        C16270g2 c16270g2;
        C16270g2 c16270g22 = this.f47738h;
        if (c16270g22 != null) {
            return c16270g22;
        }
        synchronized (this) {
            try {
                c16270g2 = this.f47738h;
                if (c16270g2 == null) {
                    c16270g2 = new C16270g2(this.f47731a, AbstractC16295h2.m54909a());
                    this.f47738h = c16270g2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16270g2;
    }

    /* renamed from: c */
    public final C16470o2 m54859c() {
        return m54864i().f48472b;
    }

    /* renamed from: d */
    public final C16096Z3 m54860d() {
        if (this.f47741k == null) {
            synchronized (this) {
                try {
                    if (this.f47741k == null) {
                        AbstractC16190cm abstractC16190cmM54643a = C16165bm.m54643a(C15928S3.class);
                        Context context = this.f47731a;
                        ProtobufStateStorage<Object> protobufStateStorageMo54359a = abstractC16190cmM54643a.mo54359a(context, abstractC16190cmM54643a.mo54360c(context));
                        this.f47741k = new C16096Z3(this.f47731a, protobufStateStorageMo54359a, new C16121a4(), new C15809N3(), new C16197d4(), new C16536qi(this.f47731a), new C16147b4(m54878w()), new C15833O3(), (C15928S3) protobufStateStorageMo54359a.read(), "[ClidsInfoStorage]");
                    }
                } finally {
                }
            }
        }
        return this.f47741k;
    }

    /* renamed from: e */
    public final Context m54861e() {
        return this.f47731a;
    }

    /* renamed from: f */
    public final C15616F6 m54862f() {
        if (this.f47733c == null) {
            synchronized (this) {
                try {
                    if (this.f47733c == null) {
                        this.f47733c = new C15616F6(new C15591E6(m54878w()));
                    }
                } finally {
                }
            }
        }
        return this.f47733c;
    }

    /* renamed from: g */
    public final PermissionExtractor m54863g() {
        C15555Ck c15555Ck = this.f47755y;
        if (c15555Ck != null) {
            return c15555Ck;
        }
        synchronized (this) {
            try {
                C15555Ck c15555Ck2 = this.f47755y;
                if (c15555Ck2 != null) {
                    return c15555Ck2;
                }
                C15555Ck c15555Ck3 = new C15555Ck(m54868m().f46588c.getAskForPermissionStrategy());
                this.f47755y = c15555Ck3;
                return c15555Ck3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final C16554rb m54864i() {
        C16554rb c16554rb;
        C16554rb c16554rb2 = this.f47745o;
        if (c16554rb2 != null) {
            return c16554rb2;
        }
        synchronized (this) {
            try {
                c16554rb = this.f47745o;
                if (c16554rb == null) {
                    c16554rb = new C16554rb(new C16246f3(this.f47731a, this.f47734d.m53641a()), new C16470o2());
                    this.f47745o = c16554rb;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16554rb;
    }

    /* renamed from: j */
    public final InterfaceC16654vb m54865j() {
        InterfaceC16654vb c16704xb;
        InterfaceC16654vb interfaceC16654vb = this.f47753w;
        if (interfaceC16654vb != null) {
            return interfaceC16654vb;
        }
        synchronized (this) {
            try {
                c16704xb = this.f47753w;
                if (c16704xb == null) {
                    Context context = this.f47731a;
                    LocationClient locationClient = (LocationClient) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor("io.appmetrica.analytics.location.internal.LocationClientImpl", LocationClient.class);
                    c16704xb = locationClient == null ? new C16704xb() : new C16679wb(context, new C15596Eb(), locationClient);
                    this.f47753w = c16704xb;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16704xb;
    }

    /* renamed from: k */
    public final InterfaceC16654vb m54866k() {
        return m54865j();
    }

    /* renamed from: l */
    public final C15522Bc m54867l() {
        return this.f47750t;
    }

    /* renamed from: m */
    public final C15818Nc m54868m() {
        C15818Nc c15818Nc;
        C15818Nc c15818Nc2 = this.f47748r;
        if (c15818Nc2 != null) {
            return c15818Nc2;
        }
        synchronized (this) {
            try {
                c15818Nc = this.f47748r;
                if (c15818Nc == null) {
                    c15818Nc = new C15818Nc();
                    this.f47748r = c15818Nc;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c15818Nc;
    }

    /* renamed from: n */
    public final C16081Yc m54869n() {
        C16081Yc c16081Yc;
        C16081Yc c16081Yc2 = this.f47756z;
        if (c16081Yc2 != null) {
            return c16081Yc2;
        }
        synchronized (this) {
            try {
                c16081Yc = this.f47756z;
                if (c16081Yc == null) {
                    c16081Yc = new C16081Yc(this.f47731a, new C16441mn());
                    this.f47756z = c16081Yc;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16081Yc;
    }

    /* renamed from: o */
    public final C16481od m54870o() {
        return this.f47729A;
    }

    /* renamed from: p */
    public final PlatformIdentifiers m54871p() {
        PlatformIdentifiers platformIdentifiers;
        PlatformIdentifiers platformIdentifiers2 = this.f47739i;
        if (platformIdentifiers2 != null) {
            return platformIdentifiers2;
        }
        synchronized (this) {
            try {
                platformIdentifiers = this.f47739i;
                if (platformIdentifiers == null) {
                    platformIdentifiers = new PlatformIdentifiers(m54877v(), m54858b());
                    this.f47739i = platformIdentifiers;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return platformIdentifiers;
    }

    /* renamed from: q */
    public final C15868Pe m54872q() {
        m54856A();
        return this.f47740j;
    }

    /* renamed from: r */
    public final C15749Kf m54873r() {
        if (this.f47732b == null) {
            synchronized (this) {
                try {
                    if (this.f47732b == null) {
                        this.f47732b = new C15749Kf(this.f47731a, f47728C.m54881z().f45940c);
                    }
                } finally {
                }
            }
        }
        return this.f47732b;
    }

    /* renamed from: s */
    public final C15578Di m54874s() {
        C15578Di c15578Di;
        C15578Di c15578Di2 = this.f47744n;
        if (c15578Di2 != null) {
            return c15578Di2;
        }
        synchronized (this) {
            try {
                c15578Di = this.f47744n;
                if (c15578Di == null) {
                    c15578Di = new C15578Di(this.f47731a);
                    this.f47744n = c15578Di;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c15578Di;
    }

    /* renamed from: t */
    public final synchronized C15776Li m54875t() {
        return this.f47736f;
    }

    /* renamed from: u */
    public final C15504Aj m54876u() {
        return this.f47734d;
    }

    /* renamed from: v */
    public final C15972U m54877v() {
        C15972U c15972u;
        C15972U c15972u2 = this.f47737g;
        if (c15972u2 != null) {
            return c15972u2;
        }
        synchronized (this) {
            try {
                c15972u = this.f47737g;
                if (c15972u == null) {
                    C15972U c15972u3 = new C15972U(new C15924S(), new C15805N(), new C15781M(), this.f47734d.m53641a(), "ServiceInternal");
                    this.f47751u.m55399a(c15972u3);
                    this.f47737g = c15972u3;
                    c15972u = c15972u3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c15972u;
    }

    /* renamed from: w */
    public final C16657ve m54878w() {
        if (this.f47742l == null) {
            synchronized (this) {
                try {
                    if (this.f47742l == null) {
                        this.f47742l = new C16657ve(C16099Z6.m54513a(this.f47731a).m54518c());
                    }
                } finally {
                }
            }
        }
        return this.f47742l;
    }

    /* renamed from: x */
    public final synchronized InterfaceC16146b3 m54879x() {
        try {
            if (this.f47746p == null) {
                C15730Jk c15730Jk = new C15730Jk(this.f47731a);
                this.f47746p = c15730Jk;
                this.f47751u.m55399a(c15730Jk);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f47746p;
    }

    /* renamed from: y */
    public final C16615tm m54880y() {
        C16615tm c16615tm;
        C16615tm c16615tm2 = this.f47754x;
        if (c16615tm2 != null) {
            return c16615tm2;
        }
        synchronized (this) {
            try {
                c16615tm = this.f47754x;
                if (c16615tm == null) {
                    c16615tm = new C16615tm(this.f47731a);
                    this.f47754x = c16615tm;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16615tm;
    }

    /* renamed from: z */
    public final synchronized C15533Bn m54881z() {
        try {
            if (this.f47743m == null) {
                this.f47743m = new C15533Bn(this.f47731a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f47743m;
    }

    /* renamed from: a */
    public final WaitForActivationDelayBarrier m54857a() {
        return this.f47730B.getActivationBarrier();
    }
}
