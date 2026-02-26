package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.firebase.components.c */
/* loaded from: classes.dex */
public final class C11932c {

    /* renamed from: a */
    public final String f36066a;

    /* renamed from: b */
    public final Set f36067b;

    /* renamed from: c */
    public final Set f36068c;

    /* renamed from: d */
    public final int f36069d;

    /* renamed from: e */
    public final int f36070e;

    /* renamed from: f */
    public final InterfaceC11937h f36071f;

    /* renamed from: g */
    public final Set f36072g;

    /* renamed from: a */
    public static /* synthetic */ Object m42968a(Object obj, InterfaceC11934e interfaceC11934e) {
        return obj;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m42969b(Object obj, InterfaceC11934e interfaceC11934e) {
        return obj;
    }

    /* renamed from: c */
    public static b m42970c(Qualified qualified) {
        return new b(qualified, new Qualified[0]);
    }

    /* renamed from: d */
    public static b m42971d(Qualified qualified, Qualified... qualifiedArr) {
        return new b(qualified, qualifiedArr);
    }

    /* renamed from: e */
    public static b m42972e(Class cls) {
        return new b(cls, new Class[0]);
    }

    /* renamed from: f */
    public static b m42973f(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    /* renamed from: l */
    public static C11932c m42974l(final Object obj, Class cls) {
        return m42975m(cls).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.components.a
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return C11932c.m42969b(obj, interfaceC11934e);
            }
        }).m42989d();
    }

    /* renamed from: m */
    public static b m42975m(Class cls) {
        return m42972e(cls).m42992g();
    }

    /* renamed from: q */
    public static C11932c m42976q(final Object obj, Class cls, Class... clsArr) {
        return m42973f(cls, clsArr).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.components.b
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return C11932c.m42968a(obj, interfaceC11934e);
            }
        }).m42989d();
    }

    /* renamed from: g */
    public Set m42977g() {
        return this.f36068c;
    }

    /* renamed from: h */
    public InterfaceC11937h m42978h() {
        return this.f36071f;
    }

    /* renamed from: i */
    public String m42979i() {
        return this.f36066a;
    }

    /* renamed from: j */
    public Set m42980j() {
        return this.f36067b;
    }

    /* renamed from: k */
    public Set m42981k() {
        return this.f36072g;
    }

    /* renamed from: n */
    public boolean m42982n() {
        return this.f36069d == 1;
    }

    /* renamed from: o */
    public boolean m42983o() {
        return this.f36069d == 2;
    }

    /* renamed from: p */
    public boolean m42984p() {
        return this.f36070e == 0;
    }

    /* renamed from: r */
    public C11932c m42985r(InterfaceC11937h interfaceC11937h) {
        return new C11932c(this.f36066a, this.f36067b, this.f36068c, this.f36069d, this.f36070e, interfaceC11937h, this.f36072g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f36067b.toArray()) + ">{" + this.f36069d + ", type=" + this.f36070e + ", deps=" + Arrays.toString(this.f36068c.toArray()) + "}";
    }

    /* renamed from: com.google.firebase.components.c$b */
    public static class b {

        /* renamed from: a */
        public String f36073a;

        /* renamed from: b */
        public final Set f36074b;

        /* renamed from: c */
        public final Set f36075c;

        /* renamed from: d */
        public int f36076d;

        /* renamed from: e */
        public int f36077e;

        /* renamed from: f */
        public InterfaceC11937h f36078f;

        /* renamed from: g */
        public final Set f36079g;

        /* renamed from: b */
        public b m42987b(C11947r c11947r) {
            AbstractC11929a0.m42957c(c11947r, "Null dependency");
            m42995j(c11947r.m43049c());
            this.f36075c.add(c11947r);
            return this;
        }

        /* renamed from: c */
        public b m42988c() {
            return m42994i(1);
        }

        /* renamed from: d */
        public C11932c m42989d() {
            AbstractC11929a0.m42958d(this.f36078f != null, "Missing required property: factory.");
            return new C11932c(this.f36073a, new HashSet(this.f36074b), new HashSet(this.f36075c), this.f36076d, this.f36077e, this.f36078f, this.f36079g);
        }

        /* renamed from: e */
        public b m42990e() {
            return m42994i(2);
        }

        /* renamed from: f */
        public b m42991f(InterfaceC11937h interfaceC11937h) {
            this.f36078f = (InterfaceC11937h) AbstractC11929a0.m42957c(interfaceC11937h, "Null factory");
            return this;
        }

        /* renamed from: g */
        public final b m42992g() {
            this.f36077e = 1;
            return this;
        }

        /* renamed from: h */
        public b m42993h(String str) {
            this.f36073a = str;
            return this;
        }

        /* renamed from: i */
        public final b m42994i(int i11) {
            AbstractC11929a0.m42958d(this.f36076d == 0, "Instantiation type has already been set.");
            this.f36076d = i11;
            return this;
        }

        /* renamed from: j */
        public final void m42995j(Qualified qualified) {
            AbstractC11929a0.m42955a(!this.f36074b.contains(qualified), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b(Class cls, Class... clsArr) {
            this.f36073a = null;
            HashSet hashSet = new HashSet();
            this.f36074b = hashSet;
            this.f36075c = new HashSet();
            this.f36076d = 0;
            this.f36077e = 0;
            this.f36079g = new HashSet();
            AbstractC11929a0.m42957c(cls, "Null interface");
            hashSet.add(Qualified.m42954b(cls));
            for (Class cls2 : clsArr) {
                AbstractC11929a0.m42957c(cls2, "Null interface");
                this.f36074b.add(Qualified.m42954b(cls2));
            }
        }

        public b(Qualified qualified, Qualified... qualifiedArr) {
            this.f36073a = null;
            HashSet hashSet = new HashSet();
            this.f36074b = hashSet;
            this.f36075c = new HashSet();
            this.f36076d = 0;
            this.f36077e = 0;
            this.f36079g = new HashSet();
            AbstractC11929a0.m42957c(qualified, "Null interface");
            hashSet.add(qualified);
            for (Qualified qualified2 : qualifiedArr) {
                AbstractC11929a0.m42957c(qualified2, "Null interface");
            }
            Collections.addAll(this.f36074b, qualifiedArr);
        }
    }

    public C11932c(String str, Set set, Set set2, int i11, int i12, InterfaceC11937h interfaceC11937h, Set set3) {
        this.f36066a = str;
        this.f36067b = Collections.unmodifiableSet(set);
        this.f36068c = Collections.unmodifiableSet(set2);
        this.f36069d = i11;
        this.f36070e = i12;
        this.f36071f = interfaceC11937h;
        this.f36072g = Collections.unmodifiableSet(set3);
    }
}
