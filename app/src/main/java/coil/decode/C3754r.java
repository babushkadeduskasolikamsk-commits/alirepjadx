package coil.decode;

import coil.decode.AbstractC3751o;
import coil.util.AbstractC3826j;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19801k;
import okio.AbstractC19818x;
import okio.C19778c0;
import okio.InterfaceC19785g;

/* renamed from: coil.decode.r */
/* loaded from: classes3.dex */
public final class C3754r extends AbstractC3751o {

    /* renamed from: a */
    public final File f12785a;

    /* renamed from: b */
    public final AbstractC3751o.a f12786b;

    /* renamed from: c */
    public boolean f12787c;

    /* renamed from: d */
    public InterfaceC19785g f12788d;

    /* renamed from: e */
    public C19778c0 f12789e;

    public C3754r(InterfaceC19785g interfaceC19785g, File file, AbstractC3751o.a aVar) {
        super(null);
        this.f12785a = file;
        this.f12786b = aVar;
        this.f12788d = interfaceC19785g;
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("cacheDirectory must be a directory.");
        }
    }

    /* renamed from: c */
    private final void m16174c() {
        if (this.f12787c) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // coil.decode.AbstractC3751o
    /* renamed from: a */
    public AbstractC3751o.a mo16164a() {
        return this.f12786b;
    }

    @Override // coil.decode.AbstractC3751o
    /* renamed from: b */
    public synchronized InterfaceC19785g mo16165b() {
        m16174c();
        InterfaceC19785g interfaceC19785g = this.f12788d;
        if (interfaceC19785g != null) {
            return interfaceC19785g;
        }
        AbstractC19801k abstractC19801kM16175e = m16175e();
        C19778c0 c19778c0 = this.f12789e;
        Intrinsics.checkNotNull(c19778c0);
        InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(abstractC19801kM16175e.mo63892t(c19778c0));
        this.f12788d = interfaceC19785gM64009d;
        return interfaceC19785gM64009d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.f12787c = true;
            InterfaceC19785g interfaceC19785g = this.f12788d;
            if (interfaceC19785g != null) {
                AbstractC3826j.m16532c(interfaceC19785g);
            }
            C19778c0 c19778c0 = this.f12789e;
            if (c19778c0 != null) {
                m16175e().m63968h(c19778c0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public AbstractC19801k m16175e() {
        return AbstractC19801k.f58517b;
    }
}
