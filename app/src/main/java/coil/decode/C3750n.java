package coil.decode;

import coil.decode.AbstractC3751o;
import coil.util.AbstractC3826j;
import java.io.Closeable;
import okio.AbstractC19801k;
import okio.AbstractC19818x;
import okio.C19778c0;
import okio.InterfaceC19785g;

/* renamed from: coil.decode.n */
/* loaded from: classes3.dex */
public final class C3750n extends AbstractC3751o {

    /* renamed from: a */
    public final C19778c0 f12775a;

    /* renamed from: b */
    public final AbstractC19801k f12776b;

    /* renamed from: c */
    public final String f12777c;

    /* renamed from: d */
    public final Closeable f12778d;

    /* renamed from: e */
    public final AbstractC3751o.a f12779e;

    /* renamed from: f */
    public boolean f12780f;

    /* renamed from: g */
    public InterfaceC19785g f12781g;

    public C3750n(C19778c0 c19778c0, AbstractC19801k abstractC19801k, String str, Closeable closeable, AbstractC3751o.a aVar) {
        super(null);
        this.f12775a = c19778c0;
        this.f12776b = abstractC19801k;
        this.f12777c = str;
        this.f12778d = closeable;
        this.f12779e = aVar;
    }

    @Override // coil.decode.AbstractC3751o
    /* renamed from: a */
    public AbstractC3751o.a mo16164a() {
        return this.f12779e;
    }

    @Override // coil.decode.AbstractC3751o
    /* renamed from: b */
    public synchronized InterfaceC19785g mo16165b() {
        m16166c();
        InterfaceC19785g interfaceC19785g = this.f12781g;
        if (interfaceC19785g != null) {
            return interfaceC19785g;
        }
        InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(m16168g().mo63892t(this.f12775a));
        this.f12781g = interfaceC19785gM64009d;
        return interfaceC19785gM64009d;
    }

    /* renamed from: c */
    public final void m16166c() {
        if (this.f12780f) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.f12780f = true;
            InterfaceC19785g interfaceC19785g = this.f12781g;
            if (interfaceC19785g != null) {
                AbstractC3826j.m16532c(interfaceC19785g);
            }
            Closeable closeable = this.f12778d;
            if (closeable != null) {
                AbstractC3826j.m16532c(closeable);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public final String m16167e() {
        return this.f12777c;
    }

    /* renamed from: g */
    public AbstractC19801k m16168g() {
        return this.f12776b;
    }
}
