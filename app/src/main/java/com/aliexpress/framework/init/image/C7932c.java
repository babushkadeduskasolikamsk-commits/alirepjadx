package com.aliexpress.framework.init.image;

import okhttp3.AbstractC19689b0;
import okhttp3.C19767v;
import okio.AbstractC19807n;
import okio.AbstractC19818x;
import okio.C19781e;
import okio.InterfaceC19785g;
import okio.InterfaceC19802k0;

/* renamed from: com.aliexpress.framework.init.image.c */
/* loaded from: classes4.dex */
public class C7932c extends AbstractC19689b0 {

    /* renamed from: c */
    public final int f24461c;

    /* renamed from: d */
    public AbstractC19689b0 f24462d;

    /* renamed from: e */
    public boolean f24463e = false;

    /* renamed from: f */
    public a f24464f;

    /* renamed from: com.aliexpress.framework.init.image.c$a */
    public class a extends AbstractC19807n {
        public a(InterfaceC19802k0 interfaceC19802k0) {
            super(interfaceC19802k0);
        }

        @Override // okio.AbstractC19807n, okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e c19781e, long j11) {
            try {
                long jMo16137Q1 = super.mo16137Q1(c19781e, j11);
                return jMo16137Q1 <= 0 ? jMo16137Q1 : jMo16137Q1;
            } finally {
                m29883c();
            }
        }

        /* renamed from: c */
        public final void m29883c() {
            if (C7932c.this.f24463e) {
                return;
            }
            C7932c.this.f24463e = true;
        }

        @Override // okio.AbstractC19807n, okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            super.close();
            m29883c();
        }
    }

    public C7932c(AbstractC19689b0 abstractC19689b0, int i11) {
        this.f24462d = abstractC19689b0;
        this.f24461c = i11;
    }

    @Override // okhttp3.AbstractC19689b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        this.f24464f.m29883c();
    }

    @Override // okhttp3.AbstractC19689b0
    /* renamed from: g */
    public long mo29879g() {
        return this.f24462d.mo29879g();
    }

    @Override // okhttp3.AbstractC19689b0
    /* renamed from: h */
    public C19767v mo29880h() {
        return this.f24462d.mo29880h();
    }

    @Override // okhttp3.AbstractC19689b0
    /* renamed from: j */
    public InterfaceC19785g mo29881j() {
        a aVar = new a(this.f24462d.mo29881j());
        this.f24464f = aVar;
        return AbstractC19818x.m64009d(aVar);
    }
}
