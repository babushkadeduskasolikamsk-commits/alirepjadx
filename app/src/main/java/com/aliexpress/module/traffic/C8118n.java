package com.aliexpress.module.traffic;

import com.aliexpress.service.utils.AbstractC8190i;

/* renamed from: com.aliexpress.module.traffic.n */
/* loaded from: classes.dex */
public class C8118n {

    /* renamed from: c */
    public static C8118n f24998c;

    /* renamed from: a */
    public InterfaceC8119o f24999a;

    /* renamed from: b */
    public InterfaceC8119o f25000b = new a();

    /* renamed from: com.aliexpress.module.traffic.n$a */
    public class a implements InterfaceC8119o {
        public a() {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: a */
        public void mo22650a(String str, String str2, Object... objArr) {
            AbstractC8190i.m30870h(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: b */
        public void mo22651b(String str, String str2, Object... objArr) {
            AbstractC8190i.m30867e(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: c */
        public void mo22652c(String str, String str2, Throwable th2, Object... objArr) {
            AbstractC8190i.m30869g(str, str2, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: d */
        public void mo22653d(String str, String str2, Throwable th2, Object... objArr) {
            AbstractC8190i.m30864b(str, str2, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: e */
        public void mo22654e(String str, Throwable th2, Object... objArr) {
            AbstractC8190i.m30866d(str, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: f */
        public void mo22655f(String str, String str2, Object... objArr) {
            AbstractC8190i.m30863a(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: g */
        public void mo22656g(String str, String str2, Object... objArr) {
            AbstractC8190i.m30865c(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: h */
        public void mo22657h(String str, String str2, Object... objArr) {
            AbstractC8190i.m30868f(str, str2, objArr);
        }
    }

    /* renamed from: a */
    public static void m30551a(String str, String str2, Object... objArr) {
        InterfaceC8119o interfaceC8119oM30556d = m30553c().m30556d();
        if (interfaceC8119oM30556d != null) {
            interfaceC8119oM30556d.mo22656g(str, str2, objArr);
        }
    }

    /* renamed from: b */
    public static void m30552b(String str, Throwable th2, Object... objArr) {
        InterfaceC8119o interfaceC8119oM30556d = m30553c().m30556d();
        if (interfaceC8119oM30556d != null) {
            interfaceC8119oM30556d.mo22654e(str, th2, objArr);
        }
    }

    /* renamed from: c */
    public static C8118n m30553c() {
        if (f24998c == null) {
            synchronized (C8118n.class) {
                try {
                    if (f24998c == null) {
                        f24998c = new C8118n();
                    }
                } finally {
                }
            }
        }
        return f24998c;
    }

    /* renamed from: e */
    public static void m30554e(String str, String str2, Object... objArr) {
        InterfaceC8119o interfaceC8119oM30556d = m30553c().m30556d();
        if (interfaceC8119oM30556d != null) {
            interfaceC8119oM30556d.mo22651b(str, str2, objArr);
        }
    }

    /* renamed from: g */
    public static void m30555g(String str, String str2, Object... objArr) {
        InterfaceC8119o interfaceC8119oM30556d = m30553c().m30556d();
        if (interfaceC8119oM30556d != null) {
            interfaceC8119oM30556d.mo22650a(str, str2, objArr);
        }
    }

    /* renamed from: d */
    public InterfaceC8119o m30556d() {
        InterfaceC8119o interfaceC8119o = this.f24999a;
        return interfaceC8119o == null ? this.f25000b : interfaceC8119o;
    }

    /* renamed from: f */
    public void m30557f(InterfaceC8119o interfaceC8119o) {
        this.f24999a = interfaceC8119o;
    }
}
