package okhttp3.internal.connection;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import hc0.AbstractC15098b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kc0.C17730a;
import kc0.C17731b;
import kc0.C17736g;
import kc0.C17739j;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;
import okhttp3.AbstractC19727q;
import okhttp3.C19686a;
import okhttp3.C19687a0;
import okhttp3.C19725o;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.CertificatePinner;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import okhttp3.internal.cache.C19702a;
import okio.C19777c;

/* renamed from: okhttp3.internal.connection.e */
/* loaded from: classes3.dex */
public final class C19713e implements InterfaceC19693e {

    /* renamed from: a */
    public final C19715g f58055a;

    /* renamed from: b */
    public final AbstractC19727q f58056b;

    /* renamed from: c */
    public final c f58057c;

    /* renamed from: d */
    public final AtomicBoolean f58058d;

    /* renamed from: e */
    public Object f58059e;

    /* renamed from: f */
    public C19712d f58060f;

    /* renamed from: g */
    public RealConnection f58061g;

    /* renamed from: h */
    public boolean f58062h;

    /* renamed from: i */
    public C19711c f58063i;

    /* renamed from: j */
    public boolean f58064j;

    /* renamed from: k */
    public boolean f58065k;

    /* renamed from: l */
    public boolean f58066l;

    /* renamed from: m */
    public volatile boolean f58067m;

    /* renamed from: n */
    public volatile C19711c f58068n;

    /* renamed from: o */
    public volatile RealConnection f58069o;

    /* renamed from: p */
    public final C19769x f58070p;

    /* renamed from: q */
    public final C19770y f58071q;

    /* renamed from: r */
    public final boolean f58072r;

    /* renamed from: okhttp3.internal.connection.e$a */
    public final class a implements Runnable {

        /* renamed from: a */
        public volatile AtomicInteger f58073a;

        /* renamed from: b */
        public final InterfaceC19694f f58074b;

        /* renamed from: c */
        public final /* synthetic */ C19713e f58075c;

        public a(C19713e c19713e, InterfaceC19694f responseCallback) {
            Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
            this.f58075c = c19713e;
            this.f58074b = responseCallback;
            this.f58073a = new AtomicInteger(0);
        }

        /* renamed from: a */
        public final void m63144a(ExecutorService executorService) {
            Intrinsics.checkNotNullParameter(executorService, "executorService");
            C19725o c19725oM63595r = this.f58075c.m63132n().m63595r();
            if (AbstractC15098b.f44682h && Thread.holdsLock(c19725oM63595r)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(c19725oM63595r);
                throw new AssertionError(sb2.toString());
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e11) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e11);
                    this.f58075c.m63141x(interruptedIOException);
                    this.f58074b.mo15947a(this.f58075c, interruptedIOException);
                    this.f58075c.m63132n().m63595r().m63222f(this);
                }
            } catch (Throwable th2) {
                this.f58075c.m63132n().m63595r().m63222f(this);
                throw th2;
            }
        }

        /* renamed from: b */
        public final C19713e m63145b() {
            return this.f58075c;
        }

        /* renamed from: c */
        public final AtomicInteger m63146c() {
            return this.f58073a;
        }

        /* renamed from: d */
        public final String m63147d() {
            return this.f58075c.m63137s().m63666l().m63298i();
        }

        /* renamed from: e */
        public final void m63148e(a other) {
            Intrinsics.checkNotNullParameter(other, "other");
            this.f58073a = other.f58073a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th2;
            boolean z11;
            IOException e11;
            C19769x c19769xM63132n;
            String str = "OkHttp " + this.f58075c.m63142y();
            Thread currentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName(str);
            try {
                this.f58075c.f58057c.m63742v();
                try {
                    try {
                        z11 = true;
                        try {
                            this.f58074b.mo15948b(this.f58075c, this.f58075c.m63138u());
                            c19769xM63132n = this.f58075c.m63132n();
                        } catch (IOException e12) {
                            e11 = e12;
                            if (z11) {
                                C19634h.f57590c.m62712g().m62705k("Callback failure for " + this.f58075c.m63124E(), 4, e11);
                            } else {
                                this.f58074b.mo15947a(this.f58075c, e11);
                            }
                            c19769xM63132n = this.f58075c.m63132n();
                            c19769xM63132n.m63595r().m63222f(this);
                        } catch (Throwable th3) {
                            th2 = th3;
                            this.f58075c.cancel();
                            if (!z11) {
                                IOException iOException = new IOException("canceled due to " + th2);
                                ExceptionsKt.addSuppressed(iOException, th2);
                                this.f58074b.mo15947a(this.f58075c, iOException);
                            }
                            throw th2;
                        }
                    } catch (IOException e13) {
                        e11 = e13;
                        z11 = false;
                    } catch (Throwable th4) {
                        th2 = th4;
                        z11 = false;
                    }
                    c19769xM63132n.m63595r().m63222f(this);
                } catch (Throwable th5) {
                    this.f58075c.m63132n().m63595r().m63222f(this);
                    throw th5;
                }
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* renamed from: okhttp3.internal.connection.e$b */
    public static final class b extends WeakReference {

        /* renamed from: a */
        public final Object f58076a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C19713e referent, Object obj) {
            super(referent);
            Intrinsics.checkNotNullParameter(referent, "referent");
            this.f58076a = obj;
        }

        /* renamed from: a */
        public final Object m63149a() {
            return this.f58076a;
        }
    }

    /* renamed from: okhttp3.internal.connection.e$c */
    public static final class c extends C19777c {
        public c() {
        }

        @Override // okio.C19777c
        /* renamed from: B */
        public void mo61397B() throws IOException {
            C19713e.this.cancel();
        }
    }

    public C19713e(C19769x client, C19770y originalRequest, boolean z11) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        this.f58070p = client;
        this.f58071q = originalRequest;
        this.f58072r = z11;
        this.f58055a = client.m63592o().m63173b();
        this.f58056b = client.m63597u().mo52779a(this);
        c cVar = new c();
        cVar.mo63981g(client.m63588j(), TimeUnit.MILLISECONDS);
        Unit unit = Unit.INSTANCE;
        this.f58057c = cVar;
        this.f58058d = new AtomicBoolean();
        this.f58066l = true;
    }

    /* renamed from: A */
    public final boolean m63120A() {
        C19712d c19712d = this.f58060f;
        Intrinsics.checkNotNull(c19712d);
        return c19712d.m63114e();
    }

    /* renamed from: B */
    public final void m63121B(RealConnection realConnection) {
        this.f58069o = realConnection;
    }

    /* renamed from: C */
    public final void m63122C() {
        if (this.f58062h) {
            throw new IllegalStateException("Check failed.");
        }
        this.f58062h = true;
        this.f58057c.m63743w();
    }

    /* renamed from: D */
    public final IOException m63123D(IOException iOException) {
        if (this.f58062h || !this.f58057c.m63743w()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(MtopJSBridge.MtopJSParam.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: E */
    public final String m63124E() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mo62954t() ? "canceled " : "");
        sb2.append(this.f58072r ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(m63142y());
        return sb2.toString();
    }

    @Override // okhttp3.InterfaceC19693e
    /* renamed from: Y0 */
    public void mo62952Y0(InterfaceC19694f responseCallback) {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (!this.f58058d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        m63127f();
        this.f58070p.m63595r().m63217a(new a(this, responseCallback));
    }

    @Override // okhttp3.InterfaceC19693e
    /* renamed from: b */
    public C19770y mo62953b() {
        return this.f58071q;
    }

    @Override // okhttp3.InterfaceC19693e
    public void cancel() throws IOException {
        if (this.f58067m) {
            return;
        }
        this.f58067m = true;
        C19711c c19711c = this.f58068n;
        if (c19711c != null) {
            c19711c.m63089b();
        }
        RealConnection realConnection = this.f58069o;
        if (realConnection != null) {
            realConnection.m63053f();
        }
        this.f58056b.m63234g(this);
    }

    /* renamed from: d */
    public final void m63125d(RealConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!AbstractC15098b.f44682h || Thread.holdsLock(connection)) {
            if (!(this.f58061g == null)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f58061g = connection;
            connection.m63063p().add(new b(this, this.f58059e));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        sb2.append(threadCurrentThread.getName());
        sb2.append(" MUST hold lock on ");
        sb2.append(connection);
        throw new AssertionError(sb2.toString());
    }

    /* renamed from: e */
    public final IOException m63126e(IOException iOException) throws IOException {
        Socket socketM63143z;
        boolean z11 = AbstractC15098b.f44682h;
        if (z11 && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        RealConnection realConnection = this.f58061g;
        if (realConnection != null) {
            if (z11 && Thread.holdsLock(realConnection)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Thread ");
                Thread threadCurrentThread2 = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread2, "Thread.currentThread()");
                sb3.append(threadCurrentThread2.getName());
                sb3.append(" MUST NOT hold lock on ");
                sb3.append(realConnection);
                throw new AssertionError(sb3.toString());
            }
            synchronized (realConnection) {
                socketM63143z = m63143z();
            }
            if (this.f58061g == null) {
                if (socketM63143z != null) {
                    AbstractC15098b.m52763k(socketM63143z);
                }
                this.f58056b.m63238l(this, realConnection);
            } else {
                if (!(socketM63143z == null)) {
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
        IOException iOExceptionM63123D = m63123D(iOException);
        if (iOException == null) {
            this.f58056b.m63232d(this);
            return iOExceptionM63123D;
        }
        AbstractC19727q abstractC19727q = this.f58056b;
        Intrinsics.checkNotNull(iOExceptionM63123D);
        abstractC19727q.m63233e(this, iOExceptionM63123D);
        return iOExceptionM63123D;
    }

    @Override // okhttp3.InterfaceC19693e
    public C19687a0 execute() {
        if (!this.f58058d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f58057c.m63742v();
        m63127f();
        try {
            this.f58070p.m63595r().m63218b(this);
            return m63138u();
        } finally {
            this.f58070p.m63595r().m63223g(this);
        }
    }

    /* renamed from: f */
    public final void m63127f() {
        this.f58059e = C19634h.f57590c.m62712g().mo62677i("response.body().close()");
        this.f58056b.mo29862f(this);
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C19713e clone() {
        return new C19713e(this.f58070p, this.f58071q, this.f58072r);
    }

    /* renamed from: j */
    public final C19686a m63129j(C19730t c19730t) {
        SSLSocketFactory sSLSocketFactoryM63582L;
        HostnameVerifier hostnameVerifierM63601y;
        CertificatePinner certificatePinnerM63590m;
        if (c19730t.m63299j()) {
            sSLSocketFactoryM63582L = this.f58070p.m63582L();
            hostnameVerifierM63601y = this.f58070p.m63601y();
            certificatePinnerM63590m = this.f58070p.m63590m();
        } else {
            sSLSocketFactoryM63582L = null;
            hostnameVerifierM63601y = null;
            certificatePinnerM63590m = null;
        }
        return new C19686a(c19730t.m63298i(), c19730t.m63303o(), this.f58070p.m63596s(), this.f58070p.m63581K(), sSLSocketFactoryM63582L, hostnameVerifierM63601y, certificatePinnerM63590m, this.f58070p.m63577G(), this.f58070p.m63576F(), this.f58070p.m63575E(), this.f58070p.m63593p(), this.f58070p.m63578H());
    }

    /* renamed from: l */
    public final void m63130l(C19770y request, boolean z11) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!(this.f58063i == null)) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f58065k) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f58064j) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z11) {
            this.f58060f = new C19712d(this.f58055a, m63129j(request.m63666l()), this, this.f58056b);
        }
    }

    /* renamed from: m */
    public final void m63131m(boolean z11) {
        C19711c c19711c;
        synchronized (this) {
            if (!this.f58066l) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z11 && (c19711c = this.f58068n) != null) {
            c19711c.m63091d();
        }
        this.f58063i = null;
    }

    /* renamed from: n */
    public final C19769x m63132n() {
        return this.f58070p;
    }

    /* renamed from: o */
    public final RealConnection m63133o() {
        return this.f58061g;
    }

    /* renamed from: p */
    public final AbstractC19727q m63134p() {
        return this.f58056b;
    }

    /* renamed from: q */
    public final boolean m63135q() {
        return this.f58072r;
    }

    /* renamed from: r */
    public final C19711c m63136r() {
        return this.f58063i;
    }

    /* renamed from: s */
    public final C19770y m63137s() {
        return this.f58071q;
    }

    @Override // okhttp3.InterfaceC19693e
    /* renamed from: t */
    public boolean mo62954t() {
        return this.f58067m;
    }

    /* renamed from: u */
    public final C19687a0 m63138u() {
        ArrayList arrayList = new ArrayList();
        CollectionsKt.addAll(arrayList, this.f58070p.m63602z());
        arrayList.add(new C17739j(this.f58070p));
        arrayList.add(new C17730a(this.f58070p.m63594q()));
        arrayList.add(new C19702a(this.f58070p.m63587h()));
        arrayList.add(C19709a.f58023a);
        if (!this.f58072r) {
            CollectionsKt.addAll(arrayList, this.f58070p.m63572B());
        }
        arrayList.add(new C17731b(this.f58072r));
        try {
            try {
                C19687a0 c19687a0Mo57730a = new C17736g(this, arrayList, 0, null, this.f58071q, this.f58070p.m63591n(), this.f58070p.m63579I(), this.f58070p.m63584N()).mo57730a(this.f58071q);
                if (mo62954t()) {
                    AbstractC15098b.m52762j(c19687a0Mo57730a);
                    throw new IOException("Canceled");
                }
                m63141x(null);
                return c19687a0Mo57730a;
            } catch (IOException e11) {
                IOException iOExceptionM63141x = m63141x(e11);
                if (iOExceptionM63141x == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionM63141x;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                m63141x(null);
            }
            throw th2;
        }
    }

    /* renamed from: v */
    public final C19711c m63139v(C17736g chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        synchronized (this) {
            if (!this.f58066l) {
                throw new IllegalStateException("released");
            }
            if (this.f58065k) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f58064j) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.INSTANCE;
        }
        C19712d c19712d = this.f58060f;
        Intrinsics.checkNotNull(c19712d);
        C19711c c19711c = new C19711c(this, this.f58056b, c19712d, c19712d.m63110a(this.f58070p, chain));
        this.f58063i = c19711c;
        this.f58068n = c19711c;
        synchronized (this) {
            this.f58064j = true;
            this.f58065k = true;
        }
        if (this.f58067m) {
            throw new IOException("Canceled");
        }
        return c19711c;
    }

    /* renamed from: w */
    public final IOException m63140w(C19711c exchange, boolean z11, boolean z12, IOException iOException) {
        boolean z13;
        boolean z14;
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        if (Intrinsics.areEqual(exchange, this.f58068n)) {
            synchronized (this) {
                z13 = false;
                if (z11) {
                    try {
                        if (!this.f58064j) {
                            if (z12 || !this.f58065k) {
                                z14 = false;
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        if (z11) {
                            this.f58064j = false;
                        }
                        if (z12) {
                            this.f58065k = false;
                        }
                        boolean z15 = this.f58064j;
                        boolean z16 = (z15 || this.f58065k) ? false : true;
                        if (!z15 && !this.f58065k && !this.f58066l) {
                            z13 = true;
                        }
                        z14 = z13;
                        z13 = z16;
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    if (z12) {
                    }
                    z14 = false;
                    Unit unit22 = Unit.INSTANCE;
                }
            }
            if (z13) {
                this.f58068n = null;
                RealConnection realConnection = this.f58061g;
                if (realConnection != null) {
                    realConnection.m63069v();
                }
            }
            if (z14) {
                return m63126e(iOException);
            }
        }
        return iOException;
    }

    /* renamed from: x */
    public final IOException m63141x(IOException iOException) {
        boolean z11;
        synchronized (this) {
            try {
                z11 = false;
                if (this.f58066l) {
                    this.f58066l = false;
                    if (!this.f58064j && !this.f58065k) {
                        z11 = true;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11 ? m63126e(iOException) : iOException;
    }

    /* renamed from: y */
    public final String m63142y() {
        return this.f58071q.m63666l().m63308t();
    }

    /* renamed from: z */
    public final Socket m63143z() {
        RealConnection realConnection = this.f58061g;
        Intrinsics.checkNotNull(realConnection);
        if (AbstractC15098b.f44682h && !Thread.holdsLock(realConnection)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(realConnection);
            throw new AssertionError(sb2.toString());
        }
        List listM63063p = realConnection.m63063p();
        Iterator it = listM63063p.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (Intrinsics.areEqual((C19713e) ((Reference) it.next()).get(), this)) {
                break;
            }
            i11++;
        }
        if (!(i11 != -1)) {
            throw new IllegalStateException("Check failed.");
        }
        listM63063p.remove(i11);
        this.f58061g = null;
        if (listM63063p.isEmpty()) {
            realConnection.m63047D(System.nanoTime());
            if (this.f58055a.m63152c(realConnection)) {
                return realConnection.m63049F();
            }
        }
        return null;
    }
}
