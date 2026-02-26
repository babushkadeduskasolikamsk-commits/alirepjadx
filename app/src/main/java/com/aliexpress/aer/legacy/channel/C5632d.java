package com.aliexpress.aer.legacy.channel;

import android.util.Log;

/* renamed from: com.aliexpress.aer.legacy.channel.d */
/* loaded from: classes.dex */
public class C5632d {

    /* renamed from: c */
    public static C5632d f19264c;

    /* renamed from: a */
    public InterfaceC5633e f19265a;

    /* renamed from: b */
    public InterfaceC5633e f19266b = new a();

    /* renamed from: com.aliexpress.aer.legacy.channel.d$a */
    public class a implements InterfaceC5633e {
        public a() {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: a */
        public void mo22650a(String str, String str2, Object... objArr) {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: b */
        public void mo22651b(String str, String str2, Object... objArr) {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: c */
        public void mo22652c(String str, String str2, Throwable th2, Object... objArr) {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: d */
        public void mo22653d(String str, String str2, Throwable th2, Object... objArr) {
            Log.e(str, str2, th2);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: e */
        public void mo22654e(String str, Throwable th2, Object... objArr) {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: f */
        public void mo22655f(String str, String str2, Object... objArr) {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: g */
        public void mo22656g(String str, String str2, Object... objArr) {
            Log.e(str, str2);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: h */
        public void mo22657h(String str, String str2, Object... objArr) {
        }
    }

    /* renamed from: a */
    public static void m22643a(String str, String str2, Object... objArr) {
        InterfaceC5633e interfaceC5633eM22648c = m22645d().m22648c();
        if (interfaceC5633eM22648c != null) {
            interfaceC5633eM22648c.mo22656g(str, str2, objArr);
        }
    }

    /* renamed from: b */
    public static void m22644b(String str, Throwable th2, Object... objArr) {
        InterfaceC5633e interfaceC5633eM22648c = m22645d().m22648c();
        if (interfaceC5633eM22648c != null) {
            interfaceC5633eM22648c.mo22654e(str, th2, objArr);
        }
    }

    /* renamed from: d */
    public static C5632d m22645d() {
        if (f19264c == null) {
            synchronized (C5632d.class) {
                try {
                    if (f19264c == null) {
                        f19264c = new C5632d();
                    }
                } finally {
                }
            }
        }
        return f19264c;
    }

    /* renamed from: e */
    public static void m22646e(String str, String str2, Object... objArr) {
        InterfaceC5633e interfaceC5633eM22648c = m22645d().m22648c();
        if (interfaceC5633eM22648c != null) {
            interfaceC5633eM22648c.mo22651b(str, str2, objArr);
        }
    }

    /* renamed from: g */
    public static void m22647g(String str, String str2, Object... objArr) {
        InterfaceC5633e interfaceC5633eM22648c = m22645d().m22648c();
        if (interfaceC5633eM22648c != null) {
            interfaceC5633eM22648c.mo22650a(str, str2, objArr);
        }
    }

    /* renamed from: c */
    public InterfaceC5633e m22648c() {
        InterfaceC5633e interfaceC5633e = this.f19265a;
        return interfaceC5633e == null ? this.f19266b : interfaceC5633e;
    }

    /* renamed from: f */
    public void m22649f(InterfaceC5633e interfaceC5633e) {
        this.f19265a = interfaceC5633e;
    }
}
