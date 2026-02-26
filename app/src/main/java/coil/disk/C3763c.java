package coil.disk;

import coil.disk.DiskLruCache;
import coil.disk.InterfaceC3761a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AbstractC18385i0;
import okio.AbstractC19801k;
import okio.ByteString;
import okio.C19778c0;

/* renamed from: coil.disk.c */
/* loaded from: classes3.dex */
public final class C3763c implements InterfaceC3761a {

    /* renamed from: e */
    public static final a f12837e = new a(null);

    /* renamed from: a */
    public final long f12838a;

    /* renamed from: b */
    public final C19778c0 f12839b;

    /* renamed from: c */
    public final AbstractC19801k f12840c;

    /* renamed from: d */
    public final DiskLruCache f12841d;

    /* renamed from: coil.disk.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: coil.disk.c$b */
    public static final class b implements InterfaceC3761a.b {

        /* renamed from: a */
        public final DiskLruCache.C3757b f12842a;

        public b(DiskLruCache.C3757b c3757b) {
            this.f12842a = c3757b;
        }

        @Override // coil.disk.InterfaceC3761a.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c mo16239q() {
            DiskLruCache.C3759d c3759dM16210c = this.f12842a.m16210c();
            if (c3759dM16210c != null) {
                return new c(c3759dM16210c);
            }
            return null;
        }

        @Override // coil.disk.InterfaceC3761a.b
        public void abort() {
            this.f12842a.m16208a();
        }

        @Override // coil.disk.InterfaceC3761a.b
        public C19778c0 getData() {
            return this.f12842a.m16213f(1);
        }

        @Override // coil.disk.InterfaceC3761a.b
        /* renamed from: p */
        public C19778c0 mo16238p() {
            return this.f12842a.m16213f(0);
        }
    }

    /* renamed from: coil.disk.c$c */
    public static final class c implements InterfaceC3761a.c {

        /* renamed from: a */
        public final DiskLruCache.C3759d f12843a;

        public c(DiskLruCache.C3759d c3759d) {
            this.f12843a = c3759d;
        }

        @Override // coil.disk.InterfaceC3761a.c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b mo16241v1() {
            DiskLruCache.C3757b c3757bM16231a = this.f12843a.m16231a();
            if (c3757bM16231a != null) {
                return new b(c3757bM16231a);
            }
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f12843a.close();
        }

        @Override // coil.disk.InterfaceC3761a.c
        public C19778c0 getData() {
            return this.f12843a.m16232b(1);
        }

        @Override // coil.disk.InterfaceC3761a.c
        /* renamed from: p */
        public C19778c0 mo16240p() {
            return this.f12843a.m16232b(0);
        }
    }

    public C3763c(long j11, C19778c0 c19778c0, AbstractC19801k abstractC19801k, AbstractC18385i0 abstractC18385i0) {
        this.f12838a = j11;
        this.f12839b = c19778c0;
        this.f12840c = abstractC19801k;
        this.f12841d = new DiskLruCache(getFileSystem(), m16243b(), abstractC18385i0, m16244c(), 1, 2);
    }

    @Override // coil.disk.InterfaceC3761a
    /* renamed from: a */
    public InterfaceC3761a.b mo16234a(String str) {
        DiskLruCache.C3757b c3757bM16195N = this.f12841d.m16195N(m16245d(str));
        if (c3757bM16195N != null) {
            return new b(c3757bM16195N);
        }
        return null;
    }

    /* renamed from: b */
    public C19778c0 m16243b() {
        return this.f12839b;
    }

    /* renamed from: c */
    public long m16244c() {
        return this.f12838a;
    }

    /* renamed from: d */
    public final String m16245d(String str) {
        return ByteString.INSTANCE.m63698d(str).sha256().hex();
    }

    @Override // coil.disk.InterfaceC3761a
    public InterfaceC3761a.c get(String str) {
        DiskLruCache.C3759d c3759dM16196S = this.f12841d.m16196S(m16245d(str));
        if (c3759dM16196S != null) {
            return new c(c3759dM16196S);
        }
        return null;
    }

    @Override // coil.disk.InterfaceC3761a
    public AbstractC19801k getFileSystem() {
        return this.f12840c;
    }
}
