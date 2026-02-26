package com.alibaba.aliexpress.featuremanager;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.alibaba.aliexpress.featuremanager.c */
/* loaded from: classes3.dex */
public final class C4048c {

    /* renamed from: j */
    public static final b f13742j = new b(null);

    /* renamed from: a */
    public final List f13743a;

    /* renamed from: b */
    public final List f13744b;

    /* renamed from: c */
    public final boolean f13745c;

    /* renamed from: d */
    public final boolean f13746d;

    /* renamed from: e */
    public final InterfaceC4047b f13747e;

    /* renamed from: f */
    public boolean f13748f;

    /* renamed from: g */
    public final C4053h f13749g;

    /* renamed from: h */
    public int f13750h;

    /* renamed from: i */
    public Exception f13751i;

    /* renamed from: com.alibaba.aliexpress.featuremanager.c$a */
    public static final class a {

        /* renamed from: a */
        public final List f13752a = new ArrayList();

        /* renamed from: b */
        public final List f13753b = new ArrayList();

        /* renamed from: c */
        public boolean f13754c;

        /* renamed from: d */
        public boolean f13755d;

        /* renamed from: e */
        public InterfaceC4047b f13756e;

        /* renamed from: a */
        public final a m16930a(String feature) {
            Intrinsics.checkParameterIsNotNull(feature, "feature");
            this.f13752a.add(feature);
            return this;
        }

        /* renamed from: b */
        public final C4048c m16931b() {
            return new C4048c(this, null);
        }

        /* renamed from: c */
        public final boolean m16932c() {
            return this.f13755d;
        }

        /* renamed from: d */
        public final List m16933d() {
            return this.f13752a;
        }

        /* renamed from: e */
        public final List m16934e() {
            return this.f13753b;
        }

        /* renamed from: f */
        public final InterfaceC4047b m16935f() {
            return this.f13756e;
        }

        /* renamed from: g */
        public final boolean m16936g() {
            return this.f13754c;
        }

        /* renamed from: h */
        public final a m16937h(InterfaceC4047b listener) {
            Intrinsics.checkParameterIsNotNull(listener, "listener");
            this.f13756e = listener;
            return this;
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.c$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final a m16938a() {
            return new a();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C4048c(a aVar) {
        this.f13750h = -1;
        if (!aVar.m16933d().isEmpty() && !aVar.m16934e().isEmpty()) {
            throw new IllegalArgumentException("Installation of features and languages in one session is not supported yet! ");
        }
        this.f13743a = aVar.m16933d();
        this.f13744b = aVar.m16934e();
        this.f13745c = aVar.m16936g();
        this.f13746d = aVar.m16932c();
        this.f13747e = aVar.m16935f();
        this.f13749g = new C4053h(m16929l());
    }

    /* renamed from: a */
    public final boolean m16918a() {
        return this.f13746d;
    }

    /* renamed from: b */
    public final List m16919b() {
        return this.f13743a;
    }

    /* renamed from: c */
    public final int m16920c() {
        return this.f13750h;
    }

    /* renamed from: d */
    public final List m16921d() {
        return this.f13744b;
    }

    /* renamed from: e */
    public final InterfaceC4047b m16922e() {
        return this.f13747e;
    }

    /* renamed from: f */
    public final boolean m16923f() {
        return this.f13748f;
    }

    /* renamed from: g */
    public final C4053h m16924g() {
        return this.f13749g;
    }

    /* renamed from: h */
    public final boolean m16925h() {
        return this.f13745c;
    }

    /* renamed from: i */
    public final void m16926i(Exception exc) {
        this.f13751i = exc;
    }

    /* renamed from: j */
    public final void m16927j(int i11) {
        if (this.f13750h != i11) {
            this.f13750h = i11;
        }
    }

    /* renamed from: k */
    public final void m16928k(boolean z11) {
        this.f13748f = z11;
    }

    /* renamed from: l */
    public final String m16929l() {
        List list = !this.f13743a.isEmpty() ? this.f13743a : this.f13744b;
        return list.size() == 1 ? (String) list.get(0) : list.toString();
    }

    public /* synthetic */ C4048c(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }
}
