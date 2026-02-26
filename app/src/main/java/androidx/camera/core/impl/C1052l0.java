package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.impl.l0 */
/* loaded from: classes3.dex */
public final class C1052l0 {

    /* renamed from: i */
    public static final Config.AbstractC0993a f3748i = Config.AbstractC0993a.m3900a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* renamed from: j */
    public static final Config.AbstractC0993a f3749j = Config.AbstractC0993a.m3900a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* renamed from: k */
    public static final Config.AbstractC0993a f3750k = Config.AbstractC0993a.m3900a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* renamed from: a */
    public final List f3751a;

    /* renamed from: b */
    public final Config f3752b;

    /* renamed from: c */
    public final int f3753c;

    /* renamed from: d */
    public final boolean f3754d;

    /* renamed from: e */
    public final List f3755e;

    /* renamed from: f */
    public final boolean f3756f;

    /* renamed from: g */
    public final C1082s2 f3757g;

    /* renamed from: h */
    public final InterfaceC1071q f3758h;

    /* renamed from: androidx.camera.core.impl.l0$b */
    public interface b {
        /* renamed from: a */
        void mo3282a(InterfaceC1010a3 interfaceC1010a3, a aVar);
    }

    public C1052l0(List list, Config config, int i11, boolean z11, List list2, boolean z12, C1082s2 c1082s2, InterfaceC1071q interfaceC1071q) {
        this.f3751a = list;
        this.f3752b = config;
        this.f3753c = i11;
        this.f3755e = Collections.unmodifiableList(list2);
        this.f3756f = z12;
        this.f3757g = c1082s2;
        this.f3758h = interfaceC1071q;
        this.f3754d = z11;
    }

    /* renamed from: b */
    public static C1052l0 m4160b() {
        return new a().m4181h();
    }

    /* renamed from: c */
    public List m4161c() {
        return this.f3755e;
    }

    /* renamed from: d */
    public InterfaceC1071q m4162d() {
        return this.f3758h;
    }

    /* renamed from: e */
    public Range m4163e() {
        Range range = (Range) this.f3752b.mo2769d(f3750k, AbstractC1070p2.f3804a);
        Objects.requireNonNull(range);
        return range;
    }

    /* renamed from: f */
    public int m4164f() {
        Object objM4269d = this.f3757g.m4269d("CAPTURE_CONFIG_ID_KEY");
        if (objM4269d == null) {
            return -1;
        }
        return ((Integer) objM4269d).intValue();
    }

    /* renamed from: g */
    public Config m4165g() {
        return this.f3752b;
    }

    /* renamed from: h */
    public int m4166h() {
        Integer num = (Integer) this.f3752b.mo2769d(InterfaceC1010a3.f3618C, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* renamed from: i */
    public List m4167i() {
        return Collections.unmodifiableList(this.f3751a);
    }

    /* renamed from: j */
    public C1082s2 m4168j() {
        return this.f3757g;
    }

    /* renamed from: k */
    public int m4169k() {
        return this.f3753c;
    }

    /* renamed from: l */
    public int m4170l() {
        Integer num = (Integer) this.f3752b.mo2769d(InterfaceC1010a3.f3619D, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* renamed from: m */
    public boolean m4171m() {
        return this.f3756f;
    }

    /* renamed from: androidx.camera.core.impl.l0$a */
    public static final class a {

        /* renamed from: a */
        public final Set f3759a;

        /* renamed from: b */
        public InterfaceC1081s1 f3760b;

        /* renamed from: c */
        public int f3761c;

        /* renamed from: d */
        public boolean f3762d;

        /* renamed from: e */
        public List f3763e;

        /* renamed from: f */
        public boolean f3764f;

        /* renamed from: g */
        public C1120v1 f3765g;

        /* renamed from: h */
        public InterfaceC1071q f3766h;

        public a() {
            this.f3759a = new HashSet();
            this.f3760b = C1085t1.m4272V();
            this.f3761c = -1;
            this.f3762d = false;
            this.f3763e = new ArrayList();
            this.f3764f = false;
            this.f3765g = C1120v1.m4427g();
        }

        /* renamed from: j */
        public static a m4172j(InterfaceC1010a3 interfaceC1010a3) {
            b bVarMo2774n = interfaceC1010a3.mo2774n(null);
            if (bVarMo2774n != null) {
                a aVar = new a();
                bVarMo2774n.mo3282a(interfaceC1010a3, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + interfaceC1010a3.mo2776r(interfaceC1010a3.toString()));
        }

        /* renamed from: k */
        public static a m4173k(C1052l0 c1052l0) {
            return new a(c1052l0);
        }

        /* renamed from: a */
        public void m4174a(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                m4176c((AbstractC1059n) it.next());
            }
        }

        /* renamed from: b */
        public void m4175b(C1082s2 c1082s2) {
            this.f3765g.m4429f(c1082s2);
        }

        /* renamed from: c */
        public void m4176c(AbstractC1059n abstractC1059n) {
            if (this.f3763e.contains(abstractC1059n)) {
                return;
            }
            this.f3763e.add(abstractC1059n);
        }

        /* renamed from: d */
        public void m4177d(Config.AbstractC0993a abstractC0993a, Object obj) {
            this.f3760b.mo4265o(abstractC0993a, obj);
        }

        /* renamed from: e */
        public void m4178e(Config config) {
            for (Config.AbstractC0993a abstractC0993a : config.mo2768c()) {
                this.f3760b.mo2769d(abstractC0993a, null);
                this.f3760b.mo4264k(abstractC0993a, config.mo2761K(abstractC0993a), config.mo2766a(abstractC0993a));
            }
        }

        /* renamed from: f */
        public void m4179f(DeferrableSurface deferrableSurface) {
            this.f3759a.add(deferrableSurface);
        }

        /* renamed from: g */
        public void m4180g(String str, Object obj) {
            this.f3765g.m4430i(str, obj);
        }

        /* renamed from: h */
        public C1052l0 m4181h() {
            return new C1052l0(new ArrayList(this.f3759a), C1132y1.m4449U(this.f3760b), this.f3761c, this.f3762d, new ArrayList(this.f3763e), this.f3764f, C1082s2.m4268c(this.f3765g), this.f3766h);
        }

        /* renamed from: i */
        public void m4182i() {
            this.f3759a.clear();
        }

        /* renamed from: l */
        public Range m4183l() {
            return (Range) this.f3760b.mo2769d(C1052l0.f3750k, AbstractC1070p2.f3804a);
        }

        /* renamed from: m */
        public Set m4184m() {
            return this.f3759a;
        }

        /* renamed from: n */
        public int m4185n() {
            return this.f3761c;
        }

        /* renamed from: o */
        public boolean m4186o(AbstractC1059n abstractC1059n) {
            return this.f3763e.remove(abstractC1059n);
        }

        /* renamed from: p */
        public void m4187p(InterfaceC1071q interfaceC1071q) {
            this.f3766h = interfaceC1071q;
        }

        /* renamed from: q */
        public void m4188q(Range range) {
            m4177d(C1052l0.f3750k, range);
        }

        /* renamed from: r */
        public void m4189r(int i11) {
            this.f3765g.m4430i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i11));
        }

        /* renamed from: s */
        public void m4190s(Config config) {
            this.f3760b = C1085t1.m4273W(config);
        }

        /* renamed from: t */
        public void m4191t(boolean z11) {
            this.f3762d = z11;
        }

        /* renamed from: u */
        public void m4192u(int i11) {
            if (i11 != 0) {
                m4177d(InterfaceC1010a3.f3618C, Integer.valueOf(i11));
            }
        }

        /* renamed from: v */
        public void m4193v(int i11) {
            this.f3761c = i11;
        }

        /* renamed from: w */
        public void m4194w(boolean z11) {
            this.f3764f = z11;
        }

        /* renamed from: x */
        public void m4195x(int i11) {
            if (i11 != 0) {
                m4177d(InterfaceC1010a3.f3619D, Integer.valueOf(i11));
            }
        }

        public a(C1052l0 c1052l0) {
            HashSet hashSet = new HashSet();
            this.f3759a = hashSet;
            this.f3760b = C1085t1.m4272V();
            this.f3761c = -1;
            this.f3762d = false;
            this.f3763e = new ArrayList();
            this.f3764f = false;
            this.f3765g = C1120v1.m4427g();
            hashSet.addAll(c1052l0.f3751a);
            this.f3760b = C1085t1.m4273W(c1052l0.f3752b);
            this.f3761c = c1052l0.f3753c;
            this.f3763e.addAll(c1052l0.m4161c());
            this.f3764f = c1052l0.m4171m();
            this.f3765g = C1120v1.m4428h(c1052l0.m4168j());
            this.f3762d = c1052l0.f3754d;
        }
    }
}
