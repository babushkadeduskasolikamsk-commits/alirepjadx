package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kc0.C17737h;
import kc0.InterfaceC17733d;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19727q;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okio.AbstractC19805m;
import okio.AbstractC19807n;
import okio.AbstractC19818x;
import okio.C19781e;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;

/* renamed from: okhttp3.internal.connection.c */
/* loaded from: classes3.dex */
public final class C19711c {

    /* renamed from: a */
    public boolean f58028a;

    /* renamed from: b */
    public final RealConnection f58029b;

    /* renamed from: c */
    public final C19713e f58030c;

    /* renamed from: d */
    public final AbstractC19727q f58031d;

    /* renamed from: e */
    public final C19712d f58032e;

    /* renamed from: f */
    public final InterfaceC17733d f58033f;

    /* renamed from: okhttp3.internal.connection.c$a */
    public final class a extends AbstractC19805m {

        /* renamed from: b */
        public boolean f58034b;

        /* renamed from: c */
        public long f58035c;

        /* renamed from: d */
        public boolean f58036d;

        /* renamed from: e */
        public final long f58037e;

        /* renamed from: f */
        public final /* synthetic */ C19711c f58038f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19711c c19711c, InterfaceC19790i0 delegate, long j11) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f58038f = c19711c;
            this.f58037e = j11;
        }

        /* renamed from: a */
        private final IOException m63108a(IOException iOException) {
            if (this.f58034b) {
                return iOException;
            }
            this.f58034b = true;
            return this.f58038f.m63088a(this.f58035c, false, true, iOException);
        }

        @Override // okio.AbstractC19805m, okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f58036d) {
                return;
            }
            this.f58036d = true;
            long j11 = this.f58037e;
            if (j11 != -1 && this.f58035c != j11) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m63108a(null);
            } catch (IOException e11) {
                throw m63108a(e11);
            }
        }

        @Override // okio.AbstractC19805m, okio.InterfaceC19790i0, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e11) {
                throw m63108a(e11);
            }
        }

        @Override // okio.AbstractC19805m, okio.InterfaceC19790i0
        /* renamed from: l0 */
        public void mo16242l0(C19781e source, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f58036d) {
                throw new IllegalStateException("closed");
            }
            long j12 = this.f58037e;
            if (j12 == -1 || this.f58035c + j11 <= j12) {
                try {
                    super.mo16242l0(source, j11);
                    this.f58035c += j11;
                    return;
                } catch (IOException e11) {
                    throw m63108a(e11);
                }
            }
            throw new ProtocolException("expected " + this.f58037e + " bytes but received " + (this.f58035c + j11));
        }
    }

    /* renamed from: okhttp3.internal.connection.c$b */
    public final class b extends AbstractC19807n {

        /* renamed from: b */
        public long f58039b;

        /* renamed from: c */
        public boolean f58040c;

        /* renamed from: d */
        public boolean f58041d;

        /* renamed from: e */
        public boolean f58042e;

        /* renamed from: f */
        public final long f58043f;

        /* renamed from: g */
        public final /* synthetic */ C19711c f58044g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C19711c c19711c, InterfaceC19802k0 delegate, long j11) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f58044g = c19711c;
            this.f58043f = j11;
            this.f58040c = true;
            if (j11 == 0) {
                m63109b(null);
            }
        }

        @Override // okio.AbstractC19807n, okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.f58042e) {
                throw new IllegalStateException("closed");
            }
            try {
                long jMo16137Q1 = m63985a().mo16137Q1(sink, j11);
                if (this.f58040c) {
                    this.f58040c = false;
                    this.f58044g.m63096i().m63249w(this.f58044g.m63094g());
                }
                if (jMo16137Q1 == -1) {
                    m63109b(null);
                    return -1L;
                }
                long j12 = this.f58039b + jMo16137Q1;
                long j13 = this.f58043f;
                if (j13 != -1 && j12 > j13) {
                    throw new ProtocolException("expected " + this.f58043f + " bytes but received " + j12);
                }
                this.f58039b = j12;
                if (j12 == j13) {
                    m63109b(null);
                }
                return jMo16137Q1;
            } catch (IOException e11) {
                throw m63109b(e11);
            }
        }

        /* renamed from: b */
        public final IOException m63109b(IOException iOException) {
            if (this.f58041d) {
                return iOException;
            }
            this.f58041d = true;
            if (iOException == null && this.f58040c) {
                this.f58040c = false;
                this.f58044g.m63096i().m63249w(this.f58044g.m63094g());
            }
            return this.f58044g.m63088a(this.f58039b, true, false, iOException);
        }

        @Override // okio.AbstractC19807n, okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f58042e) {
                return;
            }
            this.f58042e = true;
            try {
                super.close();
                m63109b(null);
            } catch (IOException e11) {
                throw m63109b(e11);
            }
        }
    }

    public C19711c(C19713e call, AbstractC19727q eventListener, C19712d finder, InterfaceC17733d codec) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.f58030c = call;
        this.f58031d = eventListener;
        this.f58032e = finder;
        this.f58033f = codec;
        this.f58029b = codec.mo57710c();
    }

    /* renamed from: a */
    public final IOException m63088a(long j11, boolean z11, boolean z12, IOException iOException) {
        if (iOException != null) {
            m63106s(iOException);
        }
        if (z12) {
            if (iOException != null) {
                this.f58031d.m63245s(this.f58030c, iOException);
            } else {
                this.f58031d.m63243q(this.f58030c, j11);
            }
        }
        if (z11) {
            if (iOException != null) {
                this.f58031d.m63250x(this.f58030c, iOException);
            } else {
                this.f58031d.m63248v(this.f58030c, j11);
            }
        }
        return this.f58030c.m63140w(this, z12, z11, iOException);
    }

    /* renamed from: b */
    public final void m63089b() {
        this.f58033f.cancel();
    }

    /* renamed from: c */
    public final InterfaceC19790i0 m63090c(C19770y request, boolean z11) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f58028a = z11;
        AbstractC19771z abstractC19771zM63655a = request.m63655a();
        Intrinsics.checkNotNull(abstractC19771zM63655a);
        long jContentLength = abstractC19771zM63655a.contentLength();
        this.f58031d.m63244r(this.f58030c);
        return new a(this, this.f58033f.mo57712e(request, jContentLength), jContentLength);
    }

    /* renamed from: d */
    public final void m63091d() {
        this.f58033f.cancel();
        this.f58030c.m63140w(this, true, true, null);
    }

    /* renamed from: e */
    public final void m63092e() throws IOException {
        try {
            this.f58033f.mo57708a();
        } catch (IOException e11) {
            this.f58031d.m63245s(this.f58030c, e11);
            m63106s(e11);
            throw e11;
        }
    }

    /* renamed from: f */
    public final void m63093f() throws IOException {
        try {
            this.f58033f.mo57715h();
        } catch (IOException e11) {
            this.f58031d.m63245s(this.f58030c, e11);
            m63106s(e11);
            throw e11;
        }
    }

    /* renamed from: g */
    public final C19713e m63094g() {
        return this.f58030c;
    }

    /* renamed from: h */
    public final RealConnection m63095h() {
        return this.f58029b;
    }

    /* renamed from: i */
    public final AbstractC19727q m63096i() {
        return this.f58031d;
    }

    /* renamed from: j */
    public final C19712d m63097j() {
        return this.f58032e;
    }

    /* renamed from: k */
    public final boolean m63098k() {
        return !Intrinsics.areEqual(this.f58032e.m63113d().m62849l().m63298i(), this.f58029b.mo62969b().m62930a().m62849l().m63298i());
    }

    /* renamed from: l */
    public final boolean m63099l() {
        return this.f58028a;
    }

    /* renamed from: m */
    public final void m63100m() {
        this.f58033f.mo57710c().m63045B();
    }

    /* renamed from: n */
    public final void m63101n() {
        this.f58030c.m63140w(this, true, false, null);
    }

    /* renamed from: o */
    public final AbstractC19689b0 m63102o(C19687a0 response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String strM62850k = C19687a0.m62850k(response, "Content-Type", null, 2, null);
            long jMo57711d = this.f58033f.mo57711d(response);
            return new C17737h(strM62850k, jMo57711d, AbstractC19818x.m64009d(new b(this, this.f58033f.mo57709b(response), jMo57711d)));
        } catch (IOException e11) {
            this.f58031d.m63250x(this.f58030c, e11);
            m63106s(e11);
            throw e11;
        }
    }

    /* renamed from: p */
    public final C19687a0.a m63103p(boolean z11) throws IOException {
        try {
            C19687a0.a aVarMo57714g = this.f58033f.mo57714g(z11);
            if (aVarMo57714g == null) {
                return aVarMo57714g;
            }
            aVarMo57714g.m62882l(this);
            return aVarMo57714g;
        } catch (IOException e11) {
            this.f58031d.m63250x(this.f58030c, e11);
            m63106s(e11);
            throw e11;
        }
    }

    /* renamed from: q */
    public final void m63104q(C19687a0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.f58031d.m63251y(this.f58030c, response);
    }

    /* renamed from: r */
    public final void m63105r() {
        this.f58031d.m63252z(this.f58030c);
    }

    /* renamed from: s */
    public final void m63106s(IOException iOException) {
        this.f58032e.m63117h(iOException);
        this.f58033f.mo57710c().m63052I(this.f58030c, iOException);
    }

    /* renamed from: t */
    public final void m63107t(C19770y request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            this.f58031d.m63247u(this.f58030c);
            this.f58033f.mo57713f(request);
            this.f58031d.m63246t(this.f58030c, request);
        } catch (IOException e11) {
            this.f58031d.m63245s(this.f58030c, e11);
            m63106s(e11);
            throw e11;
        }
    }
}
