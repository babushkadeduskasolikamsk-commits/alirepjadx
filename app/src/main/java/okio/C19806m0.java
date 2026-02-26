package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.C19778c0;
import okio.internal.C19797f;
import okio.internal.C19798g;
import okio.internal.ZipFilesKt;

/* renamed from: okio.m0 */
/* loaded from: classes6.dex */
public final class C19806m0 extends AbstractC19801k {

    /* renamed from: i */
    public static final a f58527i = new a(null);

    /* renamed from: j */
    public static final C19778c0 f58528j = C19778c0.a.m63770e(C19778c0.f58428b, "/", false, 1, null);

    /* renamed from: e */
    public final C19778c0 f58529e;

    /* renamed from: f */
    public final AbstractC19801k f58530f;

    /* renamed from: g */
    public final Map f58531g;

    /* renamed from: h */
    public final String f58532h;

    /* renamed from: okio.m0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C19806m0(C19778c0 zipPath, AbstractC19801k fileSystem, Map entries, String str) {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f58529e = zipPath;
        this.f58530f = fileSystem;
        this.f58531g = entries;
        this.f58532h = str;
    }

    /* renamed from: v */
    private final List m63983v(C19778c0 c19778c0, boolean z11) throws IOException {
        C19798g c19798g = (C19798g) this.f58531g.get(m63984u(c19778c0));
        if (c19798g != null) {
            return CollectionsKt.toList(c19798g.m63950b());
        }
        if (!z11) {
            return null;
        }
        throw new IOException("not a directory: " + c19778c0);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: b */
    public InterfaceC19790i0 mo63883b(C19778c0 file, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: c */
    public void mo63884c(C19778c0 source, C19778c0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: g */
    public void mo63885g(C19778c0 dir, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: i */
    public void mo63886i(C19778c0 path, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: k */
    public List mo63887k(C19778c0 dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List listM63983v = m63983v(dir, true);
        Intrinsics.checkNotNull(listM63983v);
        return listM63983v;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: l */
    public List mo63888l(C19778c0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return m63983v(dir, false);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: n */
    public C19799j mo63889n(C19778c0 path) throws Throwable {
        InterfaceC19785g interfaceC19785gM64009d;
        Intrinsics.checkNotNullParameter(path, "path");
        C19798g c19798g = (C19798g) this.f58531g.get(m63984u(path));
        Throwable th2 = null;
        if (c19798g == null) {
            return null;
        }
        C19799j c19799j = new C19799j(!c19798g.m63956h(), c19798g.m63956h(), null, c19798g.m63956h() ? null : Long.valueOf(c19798g.m63955g()), null, c19798g.m63953e(), null, null, 128, null);
        if (c19798g.m63954f() == -1) {
            return c19799j;
        }
        AbstractC19789i abstractC19789iMo63890o = this.f58530f.mo63890o(this.f58529e);
        try {
            interfaceC19785gM64009d = AbstractC19818x.m64009d(abstractC19789iMo63890o.m63865G(c19798g.m63954f()));
            if (abstractC19789iMo63890o != null) {
                try {
                    abstractC19789iMo63890o.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
        } catch (Throwable th4) {
            if (abstractC19789iMo63890o != null) {
                try {
                    abstractC19789iMo63890o.close();
                } catch (Throwable th5) {
                    ExceptionsKt.addSuppressed(th4, th5);
                }
            }
            th2 = th4;
            interfaceC19785gM64009d = null;
        }
        if (th2 != null) {
            throw th2;
        }
        Intrinsics.checkNotNull(interfaceC19785gM64009d);
        return ZipFilesKt.m63909h(interfaceC19785gM64009d, c19799j);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: o */
    public AbstractC19789i mo63890o(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: q */
    public AbstractC19789i mo63891q(C19778c0 file, boolean z11, boolean z12) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: s */
    public InterfaceC19790i0 mo16233s(C19778c0 file, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: t */
    public InterfaceC19802k0 mo63892t(C19778c0 file) throws Throwable {
        InterfaceC19785g interfaceC19785gM64009d;
        Intrinsics.checkNotNullParameter(file, "file");
        C19798g c19798g = (C19798g) this.f58531g.get(m63984u(file));
        if (c19798g == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        AbstractC19789i abstractC19789iMo63890o = this.f58530f.mo63890o(this.f58529e);
        Throwable th2 = null;
        try {
            interfaceC19785gM64009d = AbstractC19818x.m64009d(abstractC19789iMo63890o.m63865G(c19798g.m63954f()));
            if (abstractC19789iMo63890o != null) {
                try {
                    abstractC19789iMo63890o.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
        } catch (Throwable th4) {
            if (abstractC19789iMo63890o != null) {
                try {
                    abstractC19789iMo63890o.close();
                } catch (Throwable th5) {
                    ExceptionsKt.addSuppressed(th4, th5);
                }
            }
            interfaceC19785gM64009d = null;
            th2 = th4;
        }
        if (th2 != null) {
            throw th2;
        }
        Intrinsics.checkNotNull(interfaceC19785gM64009d);
        ZipFilesKt.m63912k(interfaceC19785gM64009d);
        return c19798g.m63952d() == 0 ? new C19797f(interfaceC19785gM64009d, c19798g.m63955g(), true) : new C19797f(new C19812r(new C19797f(interfaceC19785gM64009d, c19798g.m63951c(), true), new Inflater(true)), c19798g.m63955g(), false);
    }

    /* renamed from: u */
    public final C19778c0 m63984u(C19778c0 c19778c0) {
        return f58528j.m63766p(c19778c0, true);
    }
}
