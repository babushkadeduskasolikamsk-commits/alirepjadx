package com.alipay.p087a.p088a.p089a.p090a;

import android.content.Context;
import java.lang.reflect.Proxy;

/* renamed from: com.alipay.a.a.a.a.d */
/* loaded from: classes.dex */
public final class C8198d extends AbstractC8212r {

    /* renamed from: a */
    public Context f25247a;

    /* renamed from: com.alipay.a.a.a.a.d$a */
    public class a implements InterfaceC8197c {

        /* renamed from: a */
        public final /* synthetic */ C8217w f25248a;

        public a(C8217w c8217w) {
            this.f25248a = c8217w;
        }

        @Override // com.alipay.p087a.p088a.p089a.p090a.InterfaceC8197c
        /* renamed from: a */
        public final String mo30897a() {
            return this.f25248a.f25317a;
        }

        @Override // com.alipay.p087a.p088a.p089a.p090a.InterfaceC8197c
        /* renamed from: b */
        public final InterfaceC8218x mo30898b() {
            return C8202h.m30908b(C8198d.this.f25247a.getApplicationContext());
        }

        @Override // com.alipay.p087a.p088a.p089a.p090a.InterfaceC8197c
        /* renamed from: c */
        public final C8217w mo30899c() {
            return this.f25248a;
        }

        @Override // com.alipay.p087a.p088a.p089a.p090a.InterfaceC8197c
        /* renamed from: d */
        public final boolean mo30900d() {
            return this.f25248a.f25319c;
        }
    }

    public C8198d(Context context) {
        this.f25247a = context;
    }

    @Override // com.alipay.p087a.p088a.p089a.p090a.AbstractC8212r
    /* renamed from: a */
    public final Object mo30901a(Class cls, C8217w c8217w) {
        C8214t c8214t = new C8214t(new a(c8217w));
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C8215u(c8214t.f25307a, cls, c8214t.f25308b));
    }
}
