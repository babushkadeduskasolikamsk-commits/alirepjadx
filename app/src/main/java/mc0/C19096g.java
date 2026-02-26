package mc0;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import hc0.AbstractC15098b;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19729s;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okio.C19777c;
import okio.C19781e;
import okio.C19804l0;
import okio.InterfaceC19785g;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;

/* renamed from: mc0.g */
/* loaded from: classes3.dex */
public final class C19096g {

    /* renamed from: o */
    public static final a f55754o = new a(null);

    /* renamed from: a */
    public long f55755a;

    /* renamed from: b */
    public long f55756b;

    /* renamed from: c */
    public long f55757c;

    /* renamed from: d */
    public long f55758d;

    /* renamed from: e */
    public final ArrayDeque f55759e;

    /* renamed from: f */
    public boolean f55760f;

    /* renamed from: g */
    public final c f55761g;

    /* renamed from: h */
    public final b f55762h;

    /* renamed from: i */
    public final d f55763i;

    /* renamed from: j */
    public final d f55764j;

    /* renamed from: k */
    public ErrorCode f55765k;

    /* renamed from: l */
    public IOException f55766l;

    /* renamed from: m */
    public final int f55767m;

    /* renamed from: n */
    public final C19093d f55768n;

    /* renamed from: mc0.g$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: mc0.g$b */
    public final class b implements InterfaceC19790i0 {

        /* renamed from: a */
        public final C19781e f55769a = new C19781e();

        /* renamed from: b */
        public C19729s f55770b;

        /* renamed from: c */
        public boolean f55771c;

        /* renamed from: d */
        public boolean f55772d;

        public b(boolean z11) {
            this.f55772d = z11;
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: a */
        public final void m61388a(boolean z11) throws IOException {
            long jMin;
            boolean z12;
            synchronized (C19096g.this) {
                try {
                    C19096g.this.m61380s().m63742v();
                    while (C19096g.this.m61379r() >= C19096g.this.m61378q() && !this.f55772d && !this.f55771c && C19096g.this.m61369h() == null) {
                        try {
                            C19096g.this.m61360D();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    C19096g.this.m61380s().m61398C();
                    C19096g.this.m61364c();
                    jMin = Math.min(C19096g.this.m61378q() - C19096g.this.m61379r(), this.f55769a.size());
                    C19096g c19096g = C19096g.this;
                    c19096g.m61358B(c19096g.m61379r() + jMin);
                    z12 = z11 && jMin == this.f55769a.size() && C19096g.this.m61369h() == null;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            C19096g.this.m61380s().m63742v();
            try {
                C19096g.this.m61368g().m61273K1(C19096g.this.m61371j(), z12, this.f55769a, jMin);
            } finally {
                C19096g.this.m61380s().m61398C();
            }
        }

        /* renamed from: b */
        public final boolean m61389b() {
            return this.f55771c;
        }

        /* renamed from: c */
        public final boolean m61390c() {
            return this.f55772d;
        }

        @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C19096g c19096g = C19096g.this;
            if (AbstractC15098b.f44682h && Thread.holdsLock(c19096g)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(c19096g);
                throw new AssertionError(sb2.toString());
            }
            synchronized (C19096g.this) {
                if (this.f55771c) {
                    return;
                }
                boolean z11 = C19096g.this.m61369h() == null;
                Unit unit = Unit.INSTANCE;
                if (!C19096g.this.m61376o().f55772d) {
                    boolean z12 = this.f55769a.size() > 0;
                    if (this.f55770b != null) {
                        while (this.f55769a.size() > 0) {
                            m61388a(false);
                        }
                        C19093d c19093dM61368g = C19096g.this.m61368g();
                        int iM61371j = C19096g.this.m61371j();
                        C19729s c19729s = this.f55770b;
                        Intrinsics.checkNotNull(c19729s);
                        c19093dM61368g.m61275L1(iM61371j, z11, AbstractC15098b.m52741M(c19729s));
                    } else if (z12) {
                        while (this.f55769a.size() > 0) {
                            m61388a(true);
                        }
                    } else if (z11) {
                        C19096g.this.m61368g().m61273K1(C19096g.this.m61371j(), true, null, 0L);
                    }
                }
                synchronized (C19096g.this) {
                    this.f55771c = true;
                    Unit unit2 = Unit.INSTANCE;
                }
                C19096g.this.m61368g().flush();
                C19096g.this.m61363b();
            }
        }

        @Override // okio.InterfaceC19790i0, java.io.Flushable
        public void flush() throws IOException {
            C19096g c19096g = C19096g.this;
            if (AbstractC15098b.f44682h && Thread.holdsLock(c19096g)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(c19096g);
                throw new AssertionError(sb2.toString());
            }
            synchronized (C19096g.this) {
                C19096g.this.m61364c();
                Unit unit = Unit.INSTANCE;
            }
            while (this.f55769a.size() > 0) {
                m61388a(false);
                C19096g.this.m61368g().flush();
            }
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: l0 */
        public void mo16242l0(C19781e source, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            C19096g c19096g = C19096g.this;
            if (!AbstractC15098b.f44682h || !Thread.holdsLock(c19096g)) {
                this.f55769a.mo16242l0(source, j11);
                while (this.f55769a.size() >= 16384) {
                    m61388a(false);
                }
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(c19096g);
            throw new AssertionError(sb2.toString());
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: o */
        public C19804l0 mo60811o() {
            return C19096g.this.m61380s();
        }
    }

    /* renamed from: mc0.g$c */
    public final class c implements InterfaceC19802k0 {

        /* renamed from: a */
        public final C19781e f55774a = new C19781e();

        /* renamed from: b */
        public final C19781e f55775b = new C19781e();

        /* renamed from: c */
        public C19729s f55776c;

        /* renamed from: d */
        public boolean f55777d;

        /* renamed from: e */
        public final long f55778e;

        /* renamed from: f */
        public boolean f55779f;

        public c(long j11, boolean z11) {
            this.f55778e = j11;
            this.f55779f = z11;
        }

        /* JADX WARN: Finally extract failed */
        @Override // okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            IOException iOExceptionM61370i;
            long jMo16137Q1;
            boolean z11;
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (!(j11 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
            }
            do {
                synchronized (C19096g.this) {
                    C19096g.this.m61374m().m63742v();
                    try {
                        if (C19096g.this.m61369h() != null) {
                            iOExceptionM61370i = C19096g.this.m61370i();
                            if (iOExceptionM61370i == null) {
                                ErrorCode errorCodeM61369h = C19096g.this.m61369h();
                                Intrinsics.checkNotNull(errorCodeM61369h);
                                iOExceptionM61370i = new StreamResetException(errorCodeM61369h);
                            }
                        } else {
                            iOExceptionM61370i = null;
                        }
                        if (this.f55777d) {
                            throw new IOException("stream closed");
                        }
                        if (this.f55775b.size() > 0) {
                            C19781e c19781e = this.f55775b;
                            jMo16137Q1 = c19781e.mo16137Q1(sink, Math.min(j11, c19781e.size()));
                            C19096g c19096g = C19096g.this;
                            c19096g.m61357A(c19096g.m61373l() + jMo16137Q1);
                            long jM61373l = C19096g.this.m61373l() - C19096g.this.m61372k();
                            if (iOExceptionM61370i == null && jM61373l >= C19096g.this.m61368g().m61296s0().m61427c() / 2) {
                                C19096g.this.m61368g().m61283V1(C19096g.this.m61371j(), jM61373l);
                                C19096g c19096g2 = C19096g.this;
                                c19096g2.m61387z(c19096g2.m61373l());
                            }
                        } else if (this.f55779f || iOExceptionM61370i != null) {
                            jMo16137Q1 = -1;
                        } else {
                            C19096g.this.m61360D();
                            jMo16137Q1 = -1;
                            z11 = true;
                            C19096g.this.m61374m().m61398C();
                            Unit unit = Unit.INSTANCE;
                        }
                        z11 = false;
                        C19096g.this.m61374m().m61398C();
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        C19096g.this.m61374m().m61398C();
                        throw th2;
                    }
                }
            } while (z11);
            if (jMo16137Q1 != -1) {
                m61396h(jMo16137Q1);
                return jMo16137Q1;
            }
            if (iOExceptionM61370i == null) {
                return -1L;
            }
            Intrinsics.checkNotNull(iOExceptionM61370i);
            throw iOExceptionM61370i;
        }

        /* renamed from: a */
        public final boolean m61391a() {
            return this.f55777d;
        }

        /* renamed from: b */
        public final boolean m61392b() {
            return this.f55779f;
        }

        /* renamed from: c */
        public final void m61393c(InterfaceC19785g source, long j11) throws EOFException {
            boolean z11;
            boolean z12;
            long size;
            Intrinsics.checkNotNullParameter(source, "source");
            C19096g c19096g = C19096g.this;
            if (AbstractC15098b.f44682h && Thread.holdsLock(c19096g)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(c19096g);
                throw new AssertionError(sb2.toString());
            }
            while (j11 > 0) {
                synchronized (C19096g.this) {
                    z11 = this.f55779f;
                    z12 = this.f55775b.size() + j11 > this.f55778e;
                    Unit unit = Unit.INSTANCE;
                }
                if (z12) {
                    source.skip(j11);
                    C19096g.this.m61367f(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z11) {
                    source.skip(j11);
                    return;
                }
                long jMo16137Q1 = source.mo16137Q1(this.f55774a, j11);
                if (jMo16137Q1 == -1) {
                    throw new EOFException();
                }
                j11 -= jMo16137Q1;
                synchronized (C19096g.this) {
                    try {
                        if (this.f55777d) {
                            size = this.f55774a.size();
                            this.f55774a.m63806a();
                        } else {
                            boolean z13 = this.f55775b.size() == 0;
                            this.f55775b.mo63828o0(this.f55774a);
                            if (z13) {
                                C19096g c19096g2 = C19096g.this;
                                if (c19096g2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                }
                                c19096g2.notifyAll();
                            }
                            size = 0;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (size > 0) {
                    m61396h(size);
                }
            }
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            synchronized (C19096g.this) {
                this.f55777d = true;
                size = this.f55775b.size();
                this.f55775b.m63806a();
                C19096g c19096g = C19096g.this;
                if (c19096g == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                c19096g.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
            if (size > 0) {
                m61396h(size);
            }
            C19096g.this.m61363b();
        }

        /* renamed from: e */
        public final void m61394e(boolean z11) {
            this.f55779f = z11;
        }

        /* renamed from: g */
        public final void m61395g(C19729s c19729s) {
            this.f55776c = c19729s;
        }

        /* renamed from: h */
        public final void m61396h(long j11) {
            C19096g c19096g = C19096g.this;
            if (!AbstractC15098b.f44682h || !Thread.holdsLock(c19096g)) {
                C19096g.this.m61368g().m61272I1(j11);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(c19096g);
            throw new AssertionError(sb2.toString());
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: o */
        public C19804l0 mo60810o() {
            return C19096g.this.m61374m();
        }
    }

    /* renamed from: mc0.g$d */
    public final class d extends C19777c {
        public d() {
        }

        @Override // okio.C19777c
        /* renamed from: B */
        public void mo61397B() {
            C19096g.this.m61367f(ErrorCode.CANCEL);
            C19096g.this.m61368g().m61292n1();
        }

        /* renamed from: C */
        public final void m61398C() throws IOException {
            if (m63743w()) {
                throw mo61399x(null);
            }
        }

        @Override // okio.C19777c
        /* renamed from: x */
        public IOException mo61399x(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(MtopJSBridge.MtopJSParam.TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public C19096g(int i11, C19093d connection, boolean z11, boolean z12, C19729s c19729s) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.f55767m = i11;
        this.f55768n = connection;
        this.f55758d = connection.m61297t0().m61427c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f55759e = arrayDeque;
        this.f55761g = new c(connection.m61296s0().m61427c(), z12);
        this.f55762h = new b(z11);
        this.f55763i = new d();
        this.f55764j = new d();
        if (c19729s == null) {
            if (!m61381t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (m61381t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(c19729s);
        }
    }

    /* renamed from: A */
    public final void m61357A(long j11) {
        this.f55755a = j11;
    }

    /* renamed from: B */
    public final void m61358B(long j11) {
        this.f55757c = j11;
    }

    /* renamed from: C */
    public final synchronized C19729s m61359C() {
        Object objRemoveFirst;
        this.f55763i.m63742v();
        while (this.f55759e.isEmpty() && this.f55765k == null) {
            try {
                m61360D();
            } catch (Throwable th2) {
                this.f55763i.m61398C();
                throw th2;
            }
        }
        this.f55763i.m61398C();
        if (this.f55759e.isEmpty()) {
            IOException iOException = this.f55766l;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f55765k;
            Intrinsics.checkNotNull(errorCode);
            throw new StreamResetException(errorCode);
        }
        objRemoveFirst = this.f55759e.removeFirst();
        Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "headersQueue.removeFirst()");
        return (C19729s) objRemoveFirst;
    }

    /* renamed from: D */
    public final void m61360D() throws InterruptedException, InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* renamed from: E */
    public final C19804l0 m61361E() {
        return this.f55764j;
    }

    /* renamed from: a */
    public final void m61362a(long j11) {
        this.f55758d += j11;
        if (j11 > 0) {
            notifyAll();
        }
    }

    /* renamed from: b */
    public final void m61363b() {
        boolean z11;
        boolean zM61382u;
        if (AbstractC15098b.f44682h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this) {
            try {
                z11 = !this.f55761g.m61392b() && this.f55761g.m61391a() && (this.f55762h.m61390c() || this.f55762h.m61389b());
                zM61382u = m61382u();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            m61365d(ErrorCode.CANCEL, null);
        } else {
            if (zM61382u) {
                return;
            }
            this.f55768n.m61291k1(this.f55767m);
        }
    }

    /* renamed from: c */
    public final void m61364c() throws IOException {
        if (this.f55762h.m61389b()) {
            throw new IOException("stream closed");
        }
        if (this.f55762h.m61390c()) {
            throw new IOException("stream finished");
        }
        if (this.f55765k != null) {
            IOException iOException = this.f55766l;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f55765k;
            Intrinsics.checkNotNull(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    /* renamed from: d */
    public final void m61365d(ErrorCode rstStatusCode, IOException iOException) {
        Intrinsics.checkNotNullParameter(rstStatusCode, "rstStatusCode");
        if (m61366e(rstStatusCode, iOException)) {
            this.f55768n.m61277O1(this.f55767m, rstStatusCode);
        }
    }

    /* renamed from: e */
    public final boolean m61366e(ErrorCode errorCode, IOException iOException) {
        if (AbstractC15098b.f44682h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this) {
            if (this.f55765k != null) {
                return false;
            }
            if (this.f55761g.m61392b() && this.f55762h.m61390c()) {
                return false;
            }
            this.f55765k = errorCode;
            this.f55766l = iOException;
            notifyAll();
            Unit unit = Unit.INSTANCE;
            this.f55768n.m61291k1(this.f55767m);
            return true;
        }
    }

    /* renamed from: f */
    public final void m61367f(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (m61366e(errorCode, null)) {
            this.f55768n.m61280S1(this.f55767m, errorCode);
        }
    }

    /* renamed from: g */
    public final C19093d m61368g() {
        return this.f55768n;
    }

    /* renamed from: h */
    public final synchronized ErrorCode m61369h() {
        return this.f55765k;
    }

    /* renamed from: i */
    public final IOException m61370i() {
        return this.f55766l;
    }

    /* renamed from: j */
    public final int m61371j() {
        return this.f55767m;
    }

    /* renamed from: k */
    public final long m61372k() {
        return this.f55756b;
    }

    /* renamed from: l */
    public final long m61373l() {
        return this.f55755a;
    }

    /* renamed from: m */
    public final d m61374m() {
        return this.f55763i;
    }

    /* renamed from: n */
    public final InterfaceC19790i0 m61375n() {
        synchronized (this) {
            try {
                if (!(this.f55760f || m61381t())) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                Unit unit = Unit.INSTANCE;
            } finally {
            }
        }
        return this.f55762h;
    }

    /* renamed from: o */
    public final b m61376o() {
        return this.f55762h;
    }

    /* renamed from: p */
    public final c m61377p() {
        return this.f55761g;
    }

    /* renamed from: q */
    public final long m61378q() {
        return this.f55758d;
    }

    /* renamed from: r */
    public final long m61379r() {
        return this.f55757c;
    }

    /* renamed from: s */
    public final d m61380s() {
        return this.f55764j;
    }

    /* renamed from: t */
    public final boolean m61381t() {
        return this.f55768n.m61287c0() == ((this.f55767m & 1) == 1);
    }

    /* renamed from: u */
    public final synchronized boolean m61382u() {
        try {
            if (this.f55765k != null) {
                return false;
            }
            if (this.f55761g.m61392b() || this.f55761g.m61391a()) {
                if (this.f55762h.m61390c() || this.f55762h.m61389b()) {
                    if (this.f55760f) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: v */
    public final C19804l0 m61383v() {
        return this.f55763i;
    }

    /* renamed from: w */
    public final void m61384w(InterfaceC19785g source, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!AbstractC15098b.f44682h || !Thread.holdsLock(this)) {
            this.f55761g.m61393c(source, i11);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        sb2.append(threadCurrentThread.getName());
        sb2.append(" MUST NOT hold lock on ");
        sb2.append(this);
        throw new AssertionError(sb2.toString());
    }

    /* renamed from: x */
    public final void m61385x(C19729s headers, boolean z11) {
        boolean zM61382u;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (AbstractC15098b.f44682h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this) {
            try {
                if (this.f55760f && z11) {
                    this.f55761g.m61395g(headers);
                } else {
                    this.f55760f = true;
                    this.f55759e.add(headers);
                }
                if (z11) {
                    this.f55761g.m61394e(true);
                }
                zM61382u = m61382u();
                notifyAll();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zM61382u) {
            return;
        }
        this.f55768n.m61291k1(this.f55767m);
    }

    /* renamed from: y */
    public final synchronized void m61386y(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.f55765k == null) {
            this.f55765k = errorCode;
            notifyAll();
        }
    }

    /* renamed from: z */
    public final void m61387z(long j11) {
        this.f55756b = j11;
    }
}
