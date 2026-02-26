package retrofit2;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19767v;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import okio.AbstractC19807n;
import okio.AbstractC19818x;
import okio.C19781e;
import okio.InterfaceC19785g;
import okio.InterfaceC19802k0;
import p315j$.util.Objects;

/* renamed from: retrofit2.m */
/* loaded from: classes6.dex */
public final class C20792m implements InterfaceC20781b {

    /* renamed from: a */
    public final C20799t f61419a;

    /* renamed from: b */
    public final Object[] f61420b;

    /* renamed from: c */
    public final InterfaceC19693e.a f61421c;

    /* renamed from: d */
    public final InterfaceC20786g f61422d;

    /* renamed from: e */
    public volatile boolean f61423e;

    /* renamed from: f */
    public InterfaceC19693e f61424f;

    /* renamed from: g */
    public Throwable f61425g;

    /* renamed from: h */
    public boolean f61426h;

    /* renamed from: retrofit2.m$a */
    public class a implements InterfaceC19694f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20783d f61427a;

        public a(InterfaceC20783d interfaceC20783d) {
            this.f61427a = interfaceC20783d;
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: a */
        public void mo15947a(InterfaceC19693e interfaceC19693e, IOException iOException) {
            m66550c(iOException);
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: b */
        public void mo15948b(InterfaceC19693e interfaceC19693e, C19687a0 c19687a0) {
            try {
                try {
                    this.f61427a.mo46663b(C20792m.this, C20792m.this.m66549e(c19687a0));
                } catch (Throwable th2) {
                    AbstractC20803x.m66641s(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                AbstractC20803x.m66641s(th3);
                m66550c(th3);
            }
        }

        /* renamed from: c */
        public final void m66550c(Throwable th2) {
            try {
                this.f61427a.mo46662a(C20792m.this, th2);
            } catch (Throwable th3) {
                AbstractC20803x.m66641s(th3);
                th3.printStackTrace();
            }
        }
    }

    /* renamed from: retrofit2.m$b */
    public static final class b extends AbstractC19689b0 {

        /* renamed from: c */
        public final AbstractC19689b0 f61429c;

        /* renamed from: d */
        public final InterfaceC19785g f61430d;

        /* renamed from: e */
        public IOException f61431e;

        /* renamed from: retrofit2.m$b$a */
        public class a extends AbstractC19807n {
            public a(InterfaceC19802k0 interfaceC19802k0) {
                super(interfaceC19802k0);
            }

            @Override // okio.AbstractC19807n, okio.InterfaceC19802k0
            /* renamed from: Q1 */
            public long mo16137Q1(C19781e c19781e, long j11) throws IOException {
                try {
                    return super.mo16137Q1(c19781e, j11);
                } catch (IOException e11) {
                    b.this.f61431e = e11;
                    throw e11;
                }
            }
        }

        public b(AbstractC19689b0 abstractC19689b0) {
            this.f61429c = abstractC19689b0;
            this.f61430d = AbstractC19818x.m64009d(new a(abstractC19689b0.mo29881j()));
        }

        @Override // okhttp3.AbstractC19689b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f61429c.close();
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: g */
        public long mo29879g() {
            return this.f61429c.mo29879g();
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: h */
        public C19767v mo29880h() {
            return this.f61429c.mo29880h();
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: j */
        public InterfaceC19785g mo29881j() {
            return this.f61430d;
        }

        /* renamed from: m */
        public void m66551m() throws IOException {
            IOException iOException = this.f61431e;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    /* renamed from: retrofit2.m$c */
    public static final class c extends AbstractC19689b0 {

        /* renamed from: c */
        public final C19767v f61433c;

        /* renamed from: d */
        public final long f61434d;

        public c(C19767v c19767v, long j11) {
            this.f61433c = c19767v;
            this.f61434d = j11;
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: g */
        public long mo29879g() {
            return this.f61434d;
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: h */
        public C19767v mo29880h() {
            return this.f61433c;
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: j */
        public InterfaceC19785g mo29881j() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public C20792m(C20799t c20799t, Object[] objArr, InterfaceC19693e.a aVar, InterfaceC20786g interfaceC20786g) {
        this.f61419a = c20799t;
        this.f61420b = objArr;
        this.f61421c = aVar;
        this.f61422d = interfaceC20786g;
    }

    @Override // retrofit2.InterfaceC20781b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20792m clone() {
        return new C20792m(this.f61419a, this.f61420b, this.f61421c, this.f61422d);
    }

    @Override // retrofit2.InterfaceC20781b
    /* renamed from: b */
    public synchronized C19770y mo66523b() {
        try {
        } catch (IOException e11) {
            throw new RuntimeException("Unable to create request.", e11);
        }
        return m66548d().mo62953b();
    }

    /* renamed from: c */
    public final InterfaceC19693e m66547c() {
        InterfaceC19693e interfaceC19693eMo62955a = this.f61421c.mo62955a(this.f61419a.m66587a(this.f61420b));
        if (interfaceC19693eMo62955a != null) {
            return interfaceC19693eMo62955a;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // retrofit2.InterfaceC20781b
    public void cancel() {
        InterfaceC19693e interfaceC19693e;
        this.f61423e = true;
        synchronized (this) {
            interfaceC19693e = this.f61424f;
        }
        if (interfaceC19693e != null) {
            interfaceC19693e.cancel();
        }
    }

    /* renamed from: d */
    public final InterfaceC19693e m66548d() throws IOException {
        InterfaceC19693e interfaceC19693e = this.f61424f;
        if (interfaceC19693e != null) {
            return interfaceC19693e;
        }
        Throwable th2 = this.f61425g;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            InterfaceC19693e interfaceC19693eM66547c = m66547c();
            this.f61424f = interfaceC19693eM66547c;
            return interfaceC19693eM66547c;
        } catch (IOException | Error | RuntimeException e11) {
            AbstractC20803x.m66641s(e11);
            this.f61425g = e11;
            throw e11;
        }
    }

    @Override // retrofit2.InterfaceC20781b
    /* renamed from: d0 */
    public void mo66524d0(InterfaceC20783d interfaceC20783d) {
        InterfaceC19693e interfaceC19693e;
        Throwable th2;
        Objects.requireNonNull(interfaceC20783d, "callback == null");
        synchronized (this) {
            try {
                if (this.f61426h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f61426h = true;
                interfaceC19693e = this.f61424f;
                th2 = this.f61425g;
                if (interfaceC19693e == null && th2 == null) {
                    try {
                        InterfaceC19693e interfaceC19693eM66547c = m66547c();
                        this.f61424f = interfaceC19693eM66547c;
                        interfaceC19693e = interfaceC19693eM66547c;
                    } catch (Throwable th3) {
                        th2 = th3;
                        AbstractC20803x.m66641s(th2);
                        this.f61425g = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC20783d.mo46662a(this, th2);
            return;
        }
        if (this.f61423e) {
            interfaceC19693e.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(interfaceC19693e, new a(interfaceC20783d));
    }

    /* renamed from: e */
    public C20800u m66549e(C19687a0 c19687a0) throws IOException {
        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
        C19687a0 c19687a0M62873c = c19687a0.m62852E().m62872b(new c(abstractC19689b0M62859a.mo29880h(), abstractC19689b0M62859a.mo29879g())).m62873c();
        int iM62863g = c19687a0M62873c.m62863g();
        if (iM62863g < 200 || iM62863g >= 300) {
            try {
                return C20800u.m66598c(AbstractC20803x.m66623a(abstractC19689b0M62859a), c19687a0M62873c);
            } finally {
                abstractC19689b0M62859a.close();
            }
        }
        if (iM62863g == 204 || iM62863g == 205) {
            abstractC19689b0M62859a.close();
            return C20800u.m66599h(null, c19687a0M62873c);
        }
        b bVar = new b(abstractC19689b0M62859a);
        try {
            return C20800u.m66599h(this.f61422d.mo66516a(bVar), c19687a0M62873c);
        } catch (RuntimeException e11) {
            bVar.m66551m();
            throw e11;
        }
    }

    @Override // retrofit2.InterfaceC20781b
    public C20800u execute() {
        InterfaceC19693e interfaceC19693eM66548d;
        synchronized (this) {
            if (this.f61426h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f61426h = true;
            interfaceC19693eM66548d = m66548d();
        }
        if (this.f61423e) {
            interfaceC19693eM66548d.cancel();
        }
        return m66549e(FirebasePerfOkHttpClient.execute(interfaceC19693eM66548d));
    }

    @Override // retrofit2.InterfaceC20781b
    /* renamed from: t */
    public boolean mo66525t() {
        boolean z11 = true;
        if (this.f61423e) {
            return true;
        }
        synchronized (this) {
            try {
                InterfaceC19693e interfaceC19693e = this.f61424f;
                if (interfaceC19693e == null || !interfaceC19693e.mo62954t()) {
                    z11 = false;
                }
            } finally {
            }
        }
        return z11;
    }
}
