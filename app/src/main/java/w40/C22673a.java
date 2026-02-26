package w40;

import java.util.Locale;

/* renamed from: w40.a */
/* loaded from: classes.dex */
public class C22673a {

    /* renamed from: c */
    public static volatile C22673a f67406c;

    /* renamed from: a */
    public final C22675c f67407a;

    /* renamed from: b */
    public boolean f67408b;

    public C22673a(C22675c c22675c) {
        this.f67408b = false;
        this.f67407a = c22675c == null ? C22675c.m72228c() : c22675c;
    }

    /* renamed from: e */
    public static C22673a m72213e() {
        if (f67406c == null) {
            synchronized (C22673a.class) {
                try {
                    if (f67406c == null) {
                        f67406c = new C22673a();
                    }
                } finally {
                }
            }
        }
        return f67406c;
    }

    /* renamed from: a */
    public void m72214a(String str) {
        if (this.f67408b) {
            this.f67407a.m72229a(str);
        }
    }

    /* renamed from: b */
    public void m72215b(String str, Object... objArr) {
        if (this.f67408b) {
            this.f67407a.m72229a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* renamed from: c */
    public void m72216c(String str) {
        if (this.f67408b) {
            this.f67407a.m72230b(str);
        }
    }

    /* renamed from: d */
    public void m72217d(String str, Object... objArr) {
        if (this.f67408b) {
            this.f67407a.m72230b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* renamed from: f */
    public void m72218f(String str) {
        if (this.f67408b) {
            this.f67407a.m72231d(str);
        }
    }

    /* renamed from: g */
    public void m72219g(String str, Object... objArr) {
        if (this.f67408b) {
            this.f67407a.m72231d(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* renamed from: h */
    public boolean m72220h() {
        return this.f67408b;
    }

    /* renamed from: i */
    public void m72221i(boolean z11) {
        this.f67408b = z11;
    }

    /* renamed from: j */
    public void m72222j(String str) {
        if (this.f67408b) {
            this.f67407a.m72232e(str);
        }
    }

    /* renamed from: k */
    public void m72223k(String str, Object... objArr) {
        if (this.f67408b) {
            this.f67407a.m72232e(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public C22673a() {
        this(null);
    }
}
