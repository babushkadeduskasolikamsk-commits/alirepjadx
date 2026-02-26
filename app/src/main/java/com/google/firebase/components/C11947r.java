package com.google.firebase.components;

/* renamed from: com.google.firebase.components.r */
/* loaded from: classes.dex */
public final class C11947r {

    /* renamed from: a */
    public final Qualified f36110a;

    /* renamed from: b */
    public final int f36111b;

    /* renamed from: c */
    public final int f36112c;

    public C11947r(Class cls, int i11, int i12) {
        this(Qualified.m42954b(cls), i11, i12);
    }

    /* renamed from: a */
    public static C11947r m43039a(Class cls) {
        return new C11947r(cls, 0, 2);
    }

    /* renamed from: b */
    public static String m43040b(int i11) {
        if (i11 == 0) {
            return "direct";
        }
        if (i11 == 1) {
            return "provider";
        }
        if (i11 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i11);
    }

    /* renamed from: h */
    public static C11947r m43041h(Class cls) {
        return new C11947r(cls, 0, 0);
    }

    /* renamed from: i */
    public static C11947r m43042i(Qualified qualified) {
        return new C11947r(qualified, 0, 1);
    }

    /* renamed from: j */
    public static C11947r m43043j(Class cls) {
        return new C11947r(cls, 0, 1);
    }

    /* renamed from: k */
    public static C11947r m43044k(Qualified qualified) {
        return new C11947r(qualified, 1, 0);
    }

    /* renamed from: l */
    public static C11947r m43045l(Class cls) {
        return new C11947r(cls, 1, 0);
    }

    /* renamed from: m */
    public static C11947r m43046m(Qualified qualified) {
        return new C11947r(qualified, 1, 1);
    }

    /* renamed from: n */
    public static C11947r m43047n(Class cls) {
        return new C11947r(cls, 1, 1);
    }

    /* renamed from: o */
    public static C11947r m43048o(Class cls) {
        return new C11947r(cls, 2, 0);
    }

    /* renamed from: c */
    public Qualified m43049c() {
        return this.f36110a;
    }

    /* renamed from: d */
    public boolean m43050d() {
        return this.f36112c == 2;
    }

    /* renamed from: e */
    public boolean m43051e() {
        return this.f36112c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C11947r) {
            C11947r c11947r = (C11947r) obj;
            if (this.f36110a.equals(c11947r.f36110a) && this.f36111b == c11947r.f36111b && this.f36112c == c11947r.f36112c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m43052f() {
        return this.f36111b == 1;
    }

    /* renamed from: g */
    public boolean m43053g() {
        return this.f36111b == 2;
    }

    public int hashCode() {
        return ((((this.f36110a.hashCode() ^ 1000003) * 1000003) ^ this.f36111b) * 1000003) ^ this.f36112c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f36110a);
        sb2.append(", type=");
        int i11 = this.f36111b;
        sb2.append(i11 == 1 ? "required" : i11 == 0 ? "optional" : "set");
        sb2.append(", injection=");
        sb2.append(m43040b(this.f36112c));
        sb2.append("}");
        return sb2.toString();
    }

    public C11947r(Qualified qualified, int i11, int i12) {
        this.f36110a = (Qualified) AbstractC11929a0.m42957c(qualified, "Null dependency anInterface.");
        this.f36111b = i11;
        this.f36112c = i12;
    }
}
