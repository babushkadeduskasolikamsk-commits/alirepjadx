package p015ab;

import lb.InterfaceC18906a;
import lb.InterfaceC18907b;

/* renamed from: ab.g */
/* loaded from: classes.dex */
public class C0171g {

    /* renamed from: d */
    public static volatile C0171g f425d;

    /* renamed from: a */
    public InterfaceC18907b f426a;

    /* renamed from: b */
    public InterfaceC18906a f427b;

    /* renamed from: c */
    public C0166b f428c = new C0166b();

    /* renamed from: c */
    public static C0171g m589c() {
        if (f425d == null) {
            synchronized (C0171g.class) {
                try {
                    if (f425d == null) {
                        f425d = new C0171g();
                    }
                } finally {
                }
            }
        }
        return f425d;
    }

    /* renamed from: a */
    public InterfaceC0165a m590a() {
        return this.f428c;
    }

    /* renamed from: b */
    public InterfaceC18907b m591b() {
        return this.f426a;
    }

    /* renamed from: d */
    public void m592d(InterfaceC0165a interfaceC0165a) {
        this.f428c.m551e(interfaceC0165a);
    }

    /* renamed from: e */
    public void m593e(InterfaceC18906a interfaceC18906a) {
        this.f427b = interfaceC18906a;
    }

    /* renamed from: f */
    public void m594f(InterfaceC18907b interfaceC18907b) {
        this.f426a = interfaceC18907b;
    }
}
