package p210f7;

import p035b7.C3314e;
import p357k7.InterfaceC17694a;

/* renamed from: f7.a */
/* loaded from: classes.dex */
public class C14450a {

    /* renamed from: e */
    public static C14450a f42755e;

    /* renamed from: a */
    public String f42756a = "198.11.132.100";

    /* renamed from: b */
    public a f42757b;

    /* renamed from: c */
    public C3314e.b f42758c;

    /* renamed from: d */
    public InterfaceC17694a f42759d;

    /* renamed from: f7.a$a */
    public interface a {
        /* renamed from: a */
        boolean mo50878a();
    }

    /* renamed from: c */
    public static C14450a m50870c() {
        if (f42755e == null) {
            synchronized (C14450a.class) {
                try {
                    if (f42755e == null) {
                        f42755e = new C14450a();
                    }
                } finally {
                }
            }
        }
        return f42755e;
    }

    /* renamed from: a */
    public String m50871a() {
        return this.f42756a;
    }

    /* renamed from: b */
    public C3314e.b m50872b() {
        return this.f42758c;
    }

    /* renamed from: d */
    public a m50873d() {
        return this.f42757b;
    }

    /* renamed from: e */
    public InterfaceC17694a m50874e() {
        return this.f42759d;
    }

    /* renamed from: f */
    public C14450a m50875f(C3314e.b bVar) {
        this.f42758c = bVar;
        return this;
    }

    /* renamed from: g */
    public C14450a m50876g(a aVar) {
        this.f42757b = aVar;
        return this;
    }

    /* renamed from: h */
    public C14450a m50877h(InterfaceC17694a interfaceC17694a) {
        this.f42759d = interfaceC17694a;
        return this;
    }
}
