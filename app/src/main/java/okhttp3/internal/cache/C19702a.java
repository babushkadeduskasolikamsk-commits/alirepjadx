package okhttp3.internal.cache;

import com.alibaba.wireless.security.SecExceptionCode;
import hc0.AbstractC15098b;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kc0.AbstractC17734e;
import kc0.C17735f;
import kc0.C17737h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19727q;
import okhttp3.C19687a0;
import okhttp3.C19690c;
import okhttp3.C19729s;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19766u;
import okhttp3.Protocol;
import okhttp3.internal.cache.C19704c;
import okhttp3.internal.connection.C19713e;
import okio.AbstractC19818x;
import okio.C19781e;
import okio.C19804l0;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;

/* renamed from: okhttp3.internal.cache.a */
/* loaded from: classes3.dex */
public final class C19702a implements InterfaceC19766u {

    /* renamed from: b */
    public static final a f57971b = new a(null);

    /* renamed from: a */
    public final C19690c f57972a;

    /* renamed from: okhttp3.internal.cache.a$a */
    public static final class a {
        public a() {
        }

        /* renamed from: c */
        public final C19729s m63030c(C19729s c19729s, C19729s c19729s2) {
            C19729s.a aVar = new C19729s.a();
            int size = c19729s.size();
            for (int i11 = 0; i11 < size; i11++) {
                String strM63264f = c19729s.m63264f(i11);
                String strM63268p = c19729s.m63268p(i11);
                if ((!StringsKt.equals("Warning", strM63264f, true) || !StringsKt.startsWith$default(strM63268p, "1", false, 2, (Object) null)) && (m63031d(strM63264f) || !m63032e(strM63264f) || c19729s2.m63262b(strM63264f) == null)) {
                    aVar.m63274e(strM63264f, strM63268p);
                }
            }
            int size2 = c19729s2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                String strM63264f2 = c19729s2.m63264f(i12);
                if (!m63031d(strM63264f2) && m63032e(strM63264f2)) {
                    aVar.m63274e(strM63264f2, c19729s2.m63268p(i12));
                }
            }
            return aVar.m63276g();
        }

        /* renamed from: d */
        public final boolean m63031d(String str) {
            return StringsKt.equals("Content-Length", str, true) || StringsKt.equals("Content-Encoding", str, true) || StringsKt.equals("Content-Type", str, true);
        }

        /* renamed from: e */
        public final boolean m63032e(String str) {
            return (StringsKt.equals("Connection", str, true) || StringsKt.equals("Keep-Alive", str, true) || StringsKt.equals("Proxy-Authenticate", str, true) || StringsKt.equals("Proxy-Authorization", str, true) || StringsKt.equals("TE", str, true) || StringsKt.equals("Trailers", str, true) || StringsKt.equals("Transfer-Encoding", str, true) || StringsKt.equals("Upgrade", str, true)) ? false : true;
        }

        /* renamed from: f */
        public final C19687a0 m63033f(C19687a0 c19687a0) {
            return (c19687a0 != null ? c19687a0.m62859a() : null) != null ? c19687a0.m62852E().m62872b(null).m62873c() : c19687a0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.internal.cache.a$b */
    public static final class b implements InterfaceC19802k0 {

        /* renamed from: a */
        public boolean f57973a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19785g f57974b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC19703b f57975c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC19783f f57976d;

        public b(InterfaceC19785g interfaceC19785g, InterfaceC19703b interfaceC19703b, InterfaceC19783f interfaceC19783f) {
            this.f57974b = interfaceC19785g;
            this.f57975c = interfaceC19703b;
            this.f57976d = interfaceC19783f;
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                long jMo16137Q1 = this.f57974b.mo16137Q1(sink, j11);
                if (jMo16137Q1 != -1) {
                    sink.m63822j(this.f57976d.mo63815f(), sink.size() - jMo16137Q1, jMo16137Q1);
                    this.f57976d.mo63797R();
                    return jMo16137Q1;
                }
                if (!this.f57973a) {
                    this.f57973a = true;
                    this.f57976d.close();
                }
                return -1L;
            } catch (IOException e11) {
                if (this.f57973a) {
                    throw e11;
                }
                this.f57973a = true;
                this.f57975c.abort();
                throw e11;
            }
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f57973a && !AbstractC15098b.m52768p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f57973a = true;
                this.f57975c.abort();
            }
            this.f57974b.close();
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: o */
        public C19804l0 mo60810o() {
            return this.f57974b.mo60810o();
        }
    }

    public C19702a(C19690c c19690c) {
        this.f57972a = c19690c;
    }

    /* renamed from: a */
    public final C19687a0 m63027a(InterfaceC19703b interfaceC19703b, C19687a0 c19687a0) {
        if (interfaceC19703b == null) {
            return c19687a0;
        }
        InterfaceC19790i0 interfaceC19790i0Mo62927a = interfaceC19703b.mo62927a();
        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
        Intrinsics.checkNotNull(abstractC19689b0M62859a);
        b bVar = new b(abstractC19689b0M62859a.mo29881j(), interfaceC19703b, AbstractC19818x.m64008c(interfaceC19790i0Mo62927a));
        return c19687a0.m62852E().m62872b(new C17737h(C19687a0.m62850k(c19687a0, "Content-Type", null, 2, null), c19687a0.m62859a().mo29879g(), AbstractC19818x.m64009d(bVar))).m62873c();
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) throws IOException {
        AbstractC19727q abstractC19727qM63134p;
        AbstractC19689b0 abstractC19689b0M62859a;
        AbstractC19689b0 abstractC19689b0M62859a2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC19693e interfaceC19693eCall = chain.call();
        C19690c c19690c = this.f57972a;
        C19687a0 c19687a0M62902b = c19690c != null ? c19690c.m62902b(chain.mo57731b()) : null;
        C19704c c19704cM63038b = new C19704c.b(System.currentTimeMillis(), chain.mo57731b(), c19687a0M62902b).m63038b();
        C19770y c19770yM63035b = c19704cM63038b.m63035b();
        C19687a0 c19687a0M63034a = c19704cM63038b.m63034a();
        C19690c c19690c2 = this.f57972a;
        if (c19690c2 != null) {
            c19690c2.m62910m(c19704cM63038b);
        }
        C19713e c19713e = (C19713e) (interfaceC19693eCall instanceof C19713e ? interfaceC19693eCall : null);
        if (c19713e == null || (abstractC19727qM63134p = c19713e.m63134p()) == null) {
            abstractC19727qM63134p = AbstractC19727q.f58149a;
        }
        if (c19687a0M62902b != null && c19687a0M63034a == null && (abstractC19689b0M62859a2 = c19687a0M62902b.m62859a()) != null) {
            AbstractC15098b.m52762j(abstractC19689b0M62859a2);
        }
        if (c19770yM63035b == null && c19687a0M63034a == null) {
            C19687a0 c19687a0M62873c = new C19687a0.a().m62888r(chain.mo57731b()).m62886p(Protocol.HTTP_1_1).m62877g(SecExceptionCode.SEC_ERROR_DYN_STORE_GET_DATA_FILE_KEY_FAILED).m62883m("Unsatisfiable Request (only-if-cached)").m62872b(AbstractC15098b.f44677c).m62889s(-1L).m62887q(System.currentTimeMillis()).m62873c();
            abstractC19727qM63134p.m63226A(interfaceC19693eCall, c19687a0M62873c);
            return c19687a0M62873c;
        }
        if (c19770yM63035b == null) {
            Intrinsics.checkNotNull(c19687a0M63034a);
            C19687a0 c19687a0M62873c2 = c19687a0M63034a.m62852E().m62874d(f57971b.m63033f(c19687a0M63034a)).m62873c();
            abstractC19727qM63134p.m63230b(interfaceC19693eCall, c19687a0M62873c2);
            return c19687a0M62873c2;
        }
        if (c19687a0M63034a != null) {
            abstractC19727qM63134p.m63229a(interfaceC19693eCall, c19687a0M63034a);
        } else if (this.f57972a != null) {
            abstractC19727qM63134p.m63231c(interfaceC19693eCall);
        }
        try {
            C19687a0 c19687a0Mo57730a = chain.mo57730a(c19770yM63035b);
            if (c19687a0Mo57730a == null && c19687a0M62902b != null && abstractC19689b0M62859a != null) {
            }
            if (c19687a0M63034a != null) {
                if (c19687a0Mo57730a != null && c19687a0Mo57730a.m62863g() == 304) {
                    C19687a0.a aVarM62852E = c19687a0M63034a.m62852E();
                    a aVar = f57971b;
                    C19687a0 c19687a0M62873c3 = aVarM62852E.m62881k(aVar.m63030c(c19687a0M63034a.m62868n(), c19687a0Mo57730a.m62868n())).m62889s(c19687a0Mo57730a.m62858U()).m62887q(c19687a0Mo57730a.m62856N()).m62874d(aVar.m63033f(c19687a0M63034a)).m62884n(aVar.m63033f(c19687a0Mo57730a)).m62873c();
                    AbstractC19689b0 abstractC19689b0M62859a3 = c19687a0Mo57730a.m62859a();
                    Intrinsics.checkNotNull(abstractC19689b0M62859a3);
                    abstractC19689b0M62859a3.close();
                    C19690c c19690c3 = this.f57972a;
                    Intrinsics.checkNotNull(c19690c3);
                    c19690c3.m62909k();
                    this.f57972a.m62911n(c19687a0M63034a, c19687a0M62873c3);
                    abstractC19727qM63134p.m63230b(interfaceC19693eCall, c19687a0M62873c3);
                    return c19687a0M62873c3;
                }
                AbstractC19689b0 abstractC19689b0M62859a4 = c19687a0M63034a.m62859a();
                if (abstractC19689b0M62859a4 != null) {
                    AbstractC15098b.m52762j(abstractC19689b0M62859a4);
                }
            }
            Intrinsics.checkNotNull(c19687a0Mo57730a);
            C19687a0.a aVarM62852E2 = c19687a0Mo57730a.m62852E();
            a aVar2 = f57971b;
            C19687a0 c19687a0M62873c4 = aVarM62852E2.m62874d(aVar2.m63033f(c19687a0M63034a)).m62884n(aVar2.m63033f(c19687a0Mo57730a)).m62873c();
            if (this.f57972a != null) {
                if (AbstractC17734e.m57717b(c19687a0M62873c4) && C19704c.f57977c.m63036a(c19687a0M62873c4, c19770yM63035b)) {
                    C19687a0 c19687a0M63027a = m63027a(this.f57972a.m62905g(c19687a0M62873c4), c19687a0M62873c4);
                    if (c19687a0M63034a != null) {
                        abstractC19727qM63134p.m63231c(interfaceC19693eCall);
                    }
                    return c19687a0M63027a;
                }
                if (C17735f.f52598a.m57726a(c19770yM63035b.m63662h())) {
                    try {
                        this.f57972a.m62906h(c19770yM63035b);
                    } catch (IOException unused) {
                    }
                }
            }
            return c19687a0M62873c4;
        } finally {
            if (c19687a0M62902b != null && (abstractC19689b0M62859a = c19687a0M62902b.m62859a()) != null) {
                AbstractC15098b.m52762j(abstractC19689b0M62859a);
            }
        }
    }
}
