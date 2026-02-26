package mc0;

import com.p125uc.webview.export.extension.UCExtension;
import hc0.AbstractC15098b;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import jc0.AbstractC17485a;
import jc0.C17487c;
import jc0.C17488d;
import jc0.C17489e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.InstantKt;
import mc0.C19095f;
import oc0.C19634h;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import okio.C19781e;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;

/* renamed from: mc0.d */
/* loaded from: classes3.dex */
public final class C19093d implements Closeable {

    /* renamed from: C */
    public static final C19100k f55625C;

    /* renamed from: D */
    public static final c f55626D = new c(null);

    /* renamed from: A */
    public final e f55627A;

    /* renamed from: B */
    public final Set f55628B;

    /* renamed from: a */
    public final boolean f55629a;

    /* renamed from: b */
    public final d f55630b;

    /* renamed from: c */
    public final Map f55631c;

    /* renamed from: d */
    public final String f55632d;

    /* renamed from: e */
    public int f55633e;

    /* renamed from: f */
    public int f55634f;

    /* renamed from: g */
    public boolean f55635g;

    /* renamed from: h */
    public final C17489e f55636h;

    /* renamed from: i */
    public final C17488d f55637i;

    /* renamed from: j */
    public final C17488d f55638j;

    /* renamed from: k */
    public final C17488d f55639k;

    /* renamed from: l */
    public final InterfaceC19099j f55640l;

    /* renamed from: m */
    public long f55641m;

    /* renamed from: n */
    public long f55642n;

    /* renamed from: o */
    public long f55643o;

    /* renamed from: p */
    public long f55644p;

    /* renamed from: q */
    public long f55645q;

    /* renamed from: r */
    public long f55646r;

    /* renamed from: s */
    public final C19100k f55647s;

    /* renamed from: t */
    public C19100k f55648t;

    /* renamed from: u */
    public long f55649u;

    /* renamed from: v */
    public long f55650v;

    /* renamed from: w */
    public long f55651w;

    /* renamed from: x */
    public long f55652x;

    /* renamed from: y */
    public final Socket f55653y;

    /* renamed from: z */
    public final C19097h f55654z;

    /* renamed from: mc0.d$a */
    /* loaded from: classes6.dex */
    public static final class a extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55655e;

        /* renamed from: f */
        public final /* synthetic */ C19093d f55656f;

        /* renamed from: g */
        public final /* synthetic */ long f55657g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, C19093d c19093d, long j11) {
            super(str2, false, 2, null);
            this.f55655e = str;
            this.f55656f = c19093d;
            this.f55657g = j11;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() throws IOException {
            boolean z11;
            synchronized (this.f55656f) {
                if (this.f55656f.f55642n < this.f55656f.f55641m) {
                    z11 = true;
                } else {
                    this.f55656f.f55641m++;
                    z11 = false;
                }
            }
            if (z11) {
                this.f55656f.m61282U(null);
                return -1L;
            }
            this.f55656f.m61276N1(false, 1, 0);
            return this.f55657g;
        }
    }

    /* renamed from: mc0.d$b */
    public static final class b {

        /* renamed from: a */
        public Socket f55658a;

        /* renamed from: b */
        public String f55659b;

        /* renamed from: c */
        public InterfaceC19785g f55660c;

        /* renamed from: d */
        public InterfaceC19783f f55661d;

        /* renamed from: e */
        public d f55662e;

        /* renamed from: f */
        public InterfaceC19099j f55663f;

        /* renamed from: g */
        public int f55664g;

        /* renamed from: h */
        public boolean f55665h;

        /* renamed from: i */
        public final C17489e f55666i;

        public b(boolean z11, C17489e taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            this.f55665h = z11;
            this.f55666i = taskRunner;
            this.f55662e = d.f55667a;
            this.f55663f = InterfaceC19099j.f55797a;
        }

        /* renamed from: a */
        public final C19093d m61302a() {
            return new C19093d(this);
        }

        /* renamed from: b */
        public final boolean m61303b() {
            return this.f55665h;
        }

        /* renamed from: c */
        public final String m61304c() {
            String str = this.f55659b;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            }
            return str;
        }

        /* renamed from: d */
        public final d m61305d() {
            return this.f55662e;
        }

        /* renamed from: e */
        public final int m61306e() {
            return this.f55664g;
        }

        /* renamed from: f */
        public final InterfaceC19099j m61307f() {
            return this.f55663f;
        }

        /* renamed from: g */
        public final InterfaceC19783f m61308g() {
            InterfaceC19783f interfaceC19783f = this.f55661d;
            if (interfaceC19783f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sink");
            }
            return interfaceC19783f;
        }

        /* renamed from: h */
        public final Socket m61309h() {
            Socket socket = this.f55658a;
            if (socket == null) {
                Intrinsics.throwUninitializedPropertyAccessException("socket");
            }
            return socket;
        }

        /* renamed from: i */
        public final InterfaceC19785g m61310i() {
            InterfaceC19785g interfaceC19785g = this.f55660c;
            if (interfaceC19785g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
            }
            return interfaceC19785g;
        }

        /* renamed from: j */
        public final C17489e m61311j() {
            return this.f55666i;
        }

        /* renamed from: k */
        public final b m61312k(d listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f55662e = listener;
            return this;
        }

        /* renamed from: l */
        public final b m61313l(int i11) {
            this.f55664g = i11;
            return this;
        }

        /* renamed from: m */
        public final b m61314m(Socket socket, String peerName, InterfaceC19785g source, InterfaceC19783f sink) {
            String str;
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sink, "sink");
            this.f55658a = socket;
            if (this.f55665h) {
                str = AbstractC15098b.f44683i + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            this.f55659b = str;
            this.f55660c = source;
            this.f55661d = sink;
            return this;
        }
    }

    /* renamed from: mc0.d$c */
    public static final class c {
        public c() {
        }

        /* renamed from: a */
        public final C19100k m61315a() {
            return C19093d.f55625C;
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: mc0.d$d */
    public static abstract class d {

        /* renamed from: b */
        public static final b f55668b = new b(null);

        /* renamed from: a */
        public static final d f55667a = new a();

        /* renamed from: mc0.d$d$a */
        public static final class a extends d {
            @Override // mc0.C19093d.d
            /* renamed from: d */
            public void mo61317d(C19096g stream) {
                Intrinsics.checkNotNullParameter(stream, "stream");
                stream.m61365d(ErrorCode.REFUSED_STREAM, null);
            }
        }

        /* renamed from: mc0.d$d$b */
        public static final class b {
            public b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: c */
        public void mo61316c(C19093d connection, C19100k settings) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
        }

        /* renamed from: d */
        public abstract void mo61317d(C19096g c19096g);
    }

    /* renamed from: mc0.d$f */
    /* loaded from: classes6.dex */
    public static final class f extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55697e;

        /* renamed from: f */
        public final /* synthetic */ boolean f55698f;

        /* renamed from: g */
        public final /* synthetic */ C19093d f55699g;

        /* renamed from: h */
        public final /* synthetic */ int f55700h;

        /* renamed from: i */
        public final /* synthetic */ C19781e f55701i;

        /* renamed from: j */
        public final /* synthetic */ int f55702j;

        /* renamed from: k */
        public final /* synthetic */ boolean f55703k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z11, String str2, boolean z12, C19093d c19093d, int i11, C19781e c19781e, int i12, boolean z13) {
            super(str2, z12);
            this.f55697e = str;
            this.f55698f = z11;
            this.f55699g = c19093d;
            this.f55700h = i11;
            this.f55701i = c19781e;
            this.f55702j = i12;
            this.f55703k = z13;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() {
            try {
                boolean zMo61424d = this.f55699g.f55640l.mo61424d(this.f55700h, this.f55701i, this.f55702j, this.f55703k);
                if (zMo61424d) {
                    this.f55699g.m61269D0().m61411n(this.f55700h, ErrorCode.CANCEL);
                }
                if (!zMo61424d && !this.f55703k) {
                    return -1L;
                }
                synchronized (this.f55699g) {
                    this.f55699g.f55628B.remove(Integer.valueOf(this.f55700h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* renamed from: mc0.d$g */
    /* loaded from: classes6.dex */
    public static final class g extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55704e;

        /* renamed from: f */
        public final /* synthetic */ boolean f55705f;

        /* renamed from: g */
        public final /* synthetic */ C19093d f55706g;

        /* renamed from: h */
        public final /* synthetic */ int f55707h;

        /* renamed from: i */
        public final /* synthetic */ List f55708i;

        /* renamed from: j */
        public final /* synthetic */ boolean f55709j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z11, String str2, boolean z12, C19093d c19093d, int i11, List list, boolean z13) {
            super(str2, z12);
            this.f55704e = str;
            this.f55705f = z11;
            this.f55706g = c19093d;
            this.f55707h = i11;
            this.f55708i = list;
            this.f55709j = z13;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() {
            boolean zMo61423c = this.f55706g.f55640l.mo61423c(this.f55707h, this.f55708i, this.f55709j);
            if (zMo61423c) {
                try {
                    this.f55706g.m61269D0().m61411n(this.f55707h, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zMo61423c && !this.f55709j) {
                return -1L;
            }
            synchronized (this.f55706g) {
                this.f55706g.f55628B.remove(Integer.valueOf(this.f55707h));
            }
            return -1L;
        }
    }

    /* renamed from: mc0.d$h */
    /* loaded from: classes6.dex */
    public static final class h extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55710e;

        /* renamed from: f */
        public final /* synthetic */ boolean f55711f;

        /* renamed from: g */
        public final /* synthetic */ C19093d f55712g;

        /* renamed from: h */
        public final /* synthetic */ int f55713h;

        /* renamed from: i */
        public final /* synthetic */ List f55714i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z11, String str2, boolean z12, C19093d c19093d, int i11, List list) {
            super(str2, z12);
            this.f55710e = str;
            this.f55711f = z11;
            this.f55712g = c19093d;
            this.f55713h = i11;
            this.f55714i = list;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() {
            if (!this.f55712g.f55640l.mo61422b(this.f55713h, this.f55714i)) {
                return -1L;
            }
            try {
                this.f55712g.m61269D0().m61411n(this.f55713h, ErrorCode.CANCEL);
                synchronized (this.f55712g) {
                    this.f55712g.f55628B.remove(Integer.valueOf(this.f55713h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* renamed from: mc0.d$i */
    /* loaded from: classes6.dex */
    public static final class i extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55715e;

        /* renamed from: f */
        public final /* synthetic */ boolean f55716f;

        /* renamed from: g */
        public final /* synthetic */ C19093d f55717g;

        /* renamed from: h */
        public final /* synthetic */ int f55718h;

        /* renamed from: i */
        public final /* synthetic */ ErrorCode f55719i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z11, String str2, boolean z12, C19093d c19093d, int i11, ErrorCode errorCode) {
            super(str2, z12);
            this.f55715e = str;
            this.f55716f = z11;
            this.f55717g = c19093d;
            this.f55718h = i11;
            this.f55719i = errorCode;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() {
            this.f55717g.f55640l.mo61421a(this.f55718h, this.f55719i);
            synchronized (this.f55717g) {
                this.f55717g.f55628B.remove(Integer.valueOf(this.f55718h));
                Unit unit = Unit.INSTANCE;
            }
            return -1L;
        }
    }

    /* renamed from: mc0.d$j */
    /* loaded from: classes6.dex */
    public static final class j extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55720e;

        /* renamed from: f */
        public final /* synthetic */ boolean f55721f;

        /* renamed from: g */
        public final /* synthetic */ C19093d f55722g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z11, String str2, boolean z12, C19093d c19093d) {
            super(str2, z12);
            this.f55720e = str;
            this.f55721f = z11;
            this.f55722g = c19093d;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() throws IOException {
            this.f55722g.m61276N1(false, 2, 0);
            return -1L;
        }
    }

    /* renamed from: mc0.d$k */
    /* loaded from: classes6.dex */
    public static final class k extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55723e;

        /* renamed from: f */
        public final /* synthetic */ boolean f55724f;

        /* renamed from: g */
        public final /* synthetic */ C19093d f55725g;

        /* renamed from: h */
        public final /* synthetic */ int f55726h;

        /* renamed from: i */
        public final /* synthetic */ ErrorCode f55727i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z11, String str2, boolean z12, C19093d c19093d, int i11, ErrorCode errorCode) {
            super(str2, z12);
            this.f55723e = str;
            this.f55724f = z11;
            this.f55725g = c19093d;
            this.f55726h = i11;
            this.f55727i = errorCode;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() throws IOException {
            try {
                this.f55725g.m61277O1(this.f55726h, this.f55727i);
                return -1L;
            } catch (IOException e11) {
                this.f55725g.m61282U(e11);
                return -1L;
            }
        }
    }

    /* renamed from: mc0.d$l */
    /* loaded from: classes6.dex */
    public static final class l extends AbstractC17485a {

        /* renamed from: e */
        public final /* synthetic */ String f55728e;

        /* renamed from: f */
        public final /* synthetic */ boolean f55729f;

        /* renamed from: g */
        public final /* synthetic */ C19093d f55730g;

        /* renamed from: h */
        public final /* synthetic */ int f55731h;

        /* renamed from: i */
        public final /* synthetic */ long f55732i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z11, String str2, boolean z12, C19093d c19093d, int i11, long j11) {
            super(str2, z12);
            this.f55728e = str;
            this.f55729f = z11;
            this.f55730g = c19093d;
            this.f55731h = i11;
            this.f55732i = j11;
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() throws IOException {
            try {
                this.f55730g.m61269D0().m61413t(this.f55731h, this.f55732i);
                return -1L;
            } catch (IOException e11) {
                this.f55730g.m61282U(e11);
                return -1L;
            }
        }
    }

    static {
        C19100k c19100k = new C19100k();
        c19100k.m61432h(7, 65535);
        c19100k.m61432h(5, 16384);
        f55625C = c19100k;
    }

    public C19093d(b builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean zM61303b = builder.m61303b();
        this.f55629a = zM61303b;
        this.f55630b = builder.m61305d();
        this.f55631c = new LinkedHashMap();
        String strM61304c = builder.m61304c();
        this.f55632d = strM61304c;
        this.f55634f = builder.m61303b() ? 3 : 2;
        C17489e c17489eM61311j = builder.m61311j();
        this.f55636h = c17489eM61311j;
        C17488d c17488dM57188i = c17489eM61311j.m57188i();
        this.f55637i = c17488dM57188i;
        this.f55638j = c17489eM61311j.m57188i();
        this.f55639k = c17489eM61311j.m57188i();
        this.f55640l = builder.m61307f();
        C19100k c19100k = new C19100k();
        if (builder.m61303b()) {
            c19100k.m61432h(7, UCExtension.EXTEND_INPUT_TYPE_DIGIT);
        }
        Unit unit = Unit.INSTANCE;
        this.f55647s = c19100k;
        this.f55648t = f55625C;
        this.f55652x = r2.m61427c();
        this.f55653y = builder.m61309h();
        this.f55654z = new C19097h(builder.m61308g(), zM61303b);
        this.f55627A = new e(this, new C19095f(builder.m61310i(), zM61303b));
        this.f55628B = new LinkedHashSet();
        if (builder.m61306e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.m61306e());
            String str = strM61304c + " ping";
            c17488dM57188i.m57175i(new a(str, str, this, nanos), nanos);
        }
    }

    /* renamed from: G1 */
    public static /* synthetic */ void m61251G1(C19093d c19093d, boolean z11, C17489e c17489e, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            c17489e = C17489e.f50554h;
        }
        c19093d.m61270D1(z11, c17489e);
    }

    /* renamed from: B1 */
    public final void m61268B1(ErrorCode statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        synchronized (this.f55654z) {
            synchronized (this) {
                if (this.f55635g) {
                    return;
                }
                this.f55635g = true;
                int i11 = this.f55633e;
                Unit unit = Unit.INSTANCE;
                this.f55654z.m61406h(i11, statusCode, AbstractC15098b.f44675a);
            }
        }
    }

    /* renamed from: D0 */
    public final C19097h m61269D0() {
        return this.f55654z;
    }

    /* renamed from: D1 */
    public final void m61270D1(boolean z11, C17489e taskRunner) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        if (z11) {
            this.f55654z.m61402b();
            this.f55654z.m61412s(this.f55647s);
            if (this.f55647s.m61427c() != 65535) {
                this.f55654z.m61413t(0, r7 - 65535);
            }
        }
        C17488d c17488dM57188i = taskRunner.m57188i();
        String str = this.f55632d;
        c17488dM57188i.m57175i(new C17487c(this.f55627A, str, true, str, true), 0L);
    }

    /* renamed from: F0 */
    public final synchronized boolean m61271F0(long j11) {
        if (this.f55635g) {
            return false;
        }
        if (this.f55644p < this.f55643o) {
            if (j11 >= this.f55646r) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: I1 */
    public final synchronized void m61272I1(long j11) {
        long j12 = this.f55649u + j11;
        this.f55649u = j12;
        long j13 = j12 - this.f55650v;
        if (j13 >= this.f55647s.m61427c() / 2) {
            m61283V1(0, j13);
            this.f55650v += j13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f55654z.m61408j());
        r6 = r3;
        r8.f55651w += r6;
        r4 = kotlin.Unit.INSTANCE;
     */
    /* renamed from: K1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m61273K1(int r9, boolean r10, okio.C19781e r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            mc0.h r12 = r8.f55654z
            r12.m61403c(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L6c
            monitor-enter(r8)
        L12:
            long r3 = r8.f55651w     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            long r5 = r8.f55652x     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L34
            java.util.Map r3 = r8.f55631c     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            if (r3 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            goto L12
        L2a:
            r9 = move-exception
            goto L6a
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
        L34:
            long r5 = r5 - r3
            long r3 = java.lang.Math.min(r12, r5)     // Catch: java.lang.Throwable -> L2a
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L2a
            mc0.h r3 = r8.f55654z     // Catch: java.lang.Throwable -> L2a
            int r3 = r3.m61408j()     // Catch: java.lang.Throwable -> L2a
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.f55651w     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.f55651w = r4     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            mc0.h r4 = r8.f55654z
            if (r10 == 0) goto L58
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L58
            r5 = 1
            goto L59
        L58:
            r5 = 0
        L59:
            r4.m61403c(r5, r9, r11, r3)
            goto Ld
        L5d:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L6a:
            monitor-exit(r8)
            throw r9
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mc0.C19093d.m61273K1(int, boolean, okio.e, long):void");
    }

    /* renamed from: L0 */
    public final C19096g m61274L0(int i11, List list, boolean z11) throws Throwable {
        Throwable th2;
        boolean z12 = !z11;
        synchronized (this.f55654z) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.f55634f > 1073741823) {
                                try {
                                    m61268B1(ErrorCode.REFUSED_STREAM);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        try {
                            if (this.f55635g) {
                                throw new ConnectionShutdownException();
                            }
                            int i12 = this.f55634f;
                            this.f55634f = i12 + 2;
                            C19096g c19096g = new C19096g(i12, this, z12, false, null);
                            boolean z13 = !z11 || this.f55651w >= this.f55652x || c19096g.m61379r() >= c19096g.m61378q();
                            if (c19096g.m61382u()) {
                                this.f55631c.put(Integer.valueOf(i12), c19096g);
                            }
                            Unit unit = Unit.INSTANCE;
                            if (i11 == 0) {
                                this.f55654z.m61407i(z12, i12, list);
                            } else {
                                if (this.f55629a) {
                                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                }
                                this.f55654z.m61410m(i11, i12, list);
                            }
                            if (z13) {
                                this.f55654z.flush();
                            }
                            return c19096g;
                        } catch (Throwable th5) {
                            th = th5;
                            th2 = th;
                            throw th2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    /* renamed from: L1 */
    public final void m61275L1(int i11, boolean z11, List alternating) {
        Intrinsics.checkNotNullParameter(alternating, "alternating");
        this.f55654z.m61407i(z11, i11, alternating);
    }

    /* renamed from: N1 */
    public final void m61276N1(boolean z11, int i11, int i12) throws IOException {
        try {
            this.f55654z.m61409k(z11, i11, i12);
        } catch (IOException e11) {
            m61282U(e11);
        }
    }

    /* renamed from: O1 */
    public final void m61277O1(int i11, ErrorCode statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        this.f55654z.m61411n(i11, statusCode);
    }

    /* renamed from: Q0 */
    public final C19096g m61278Q0(List requestHeaders, boolean z11) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        return m61274L0(0, requestHeaders, z11);
    }

    /* renamed from: S */
    public final void m61279S(ErrorCode connectionCode, ErrorCode streamCode, IOException iOException) throws IOException {
        int i11;
        C19096g[] c19096gArr;
        Intrinsics.checkNotNullParameter(connectionCode, "connectionCode");
        Intrinsics.checkNotNullParameter(streamCode, "streamCode");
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
        try {
            m61268B1(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f55631c.isEmpty()) {
                    c19096gArr = null;
                } else {
                    Object[] array = this.f55631c.values().toArray(new C19096g[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    c19096gArr = (C19096g[]) array;
                    this.f55631c.clear();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c19096gArr != null) {
            for (C19096g c19096g : c19096gArr) {
                try {
                    c19096g.m61365d(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f55654z.close();
        } catch (IOException unused3) {
        }
        try {
            this.f55653y.close();
        } catch (IOException unused4) {
        }
        this.f55637i.m57179n();
        this.f55638j.m57179n();
        this.f55639k.m57179n();
    }

    /* renamed from: S1 */
    public final void m61280S1(int i11, ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C17488d c17488d = this.f55637i;
        String str = this.f55632d + '[' + i11 + "] writeSynReset";
        c17488d.m57175i(new k(str, true, str, true, this, i11, errorCode), 0L);
    }

    /* renamed from: T0 */
    public final void m61281T0(int i11, InterfaceC19785g source, int i12, boolean z11) {
        Intrinsics.checkNotNullParameter(source, "source");
        C19781e c19781e = new C19781e();
        long j11 = i12;
        source.mo63786I0(j11);
        source.mo16137Q1(c19781e, j11);
        C17488d c17488d = this.f55638j;
        String str = this.f55632d + '[' + i11 + "] onData";
        c17488d.m57175i(new f(str, true, str, true, this, i11, c19781e, i12, z11), 0L);
    }

    /* renamed from: U */
    public final void m61282U(IOException iOException) throws IOException {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        m61279S(errorCode, errorCode, iOException);
    }

    /* renamed from: V1 */
    public final void m61283V1(int i11, long j11) {
        C17488d c17488d = this.f55637i;
        String str = this.f55632d + '[' + i11 + "] windowUpdate";
        c17488d.m57175i(new l(str, true, str, true, this, i11, j11), 0L);
    }

    /* renamed from: W0 */
    public final void m61284W0(int i11, List requestHeaders, boolean z11) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        C17488d c17488d = this.f55638j;
        String str = this.f55632d + '[' + i11 + "] onHeaders";
        c17488d.m57175i(new g(str, true, str, true, this, i11, requestHeaders, z11), 0L);
    }

    /* renamed from: Y0 */
    public final void m61285Y0(int i11, List requestHeaders) throws Throwable {
        Throwable th2;
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (this.f55628B.contains(Integer.valueOf(i11))) {
                    try {
                        m61280S1(i11, ErrorCode.PROTOCOL_ERROR);
                        return;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                this.f55628B.add(Integer.valueOf(i11));
                C17488d c17488d = this.f55638j;
                String str = this.f55632d + '[' + i11 + "] onRequest";
                c17488d.m57175i(new h(str, true, str, true, this, i11, requestHeaders), 0L);
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
    }

    /* renamed from: Z0 */
    public final void m61286Z0(int i11, ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C17488d c17488d = this.f55638j;
        String str = this.f55632d + '[' + i11 + "] onReset";
        c17488d.m57175i(new i(str, true, str, true, this, i11, errorCode), 0L);
    }

    /* renamed from: c0 */
    public final boolean m61287c0() {
        return this.f55629a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m61279S(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    /* renamed from: d0 */
    public final String m61288d0() {
        return this.f55632d;
    }

    /* renamed from: f1 */
    public final boolean m61289f1(int i11) {
        return i11 != 0 && (i11 & 1) == 0;
    }

    public final void flush() {
        this.f55654z.flush();
    }

    /* renamed from: i0 */
    public final int m61290i0() {
        return this.f55633e;
    }

    /* renamed from: k1 */
    public final synchronized C19096g m61291k1(int i11) {
        C19096g c19096g;
        c19096g = (C19096g) this.f55631c.remove(Integer.valueOf(i11));
        notifyAll();
        return c19096g;
    }

    /* renamed from: n1 */
    public final void m61292n1() {
        synchronized (this) {
            long j11 = this.f55644p;
            long j12 = this.f55643o;
            if (j11 < j12) {
                return;
            }
            this.f55643o = j12 + 1;
            this.f55646r = System.nanoTime() + InstantKt.NANOS_PER_SECOND;
            Unit unit = Unit.INSTANCE;
            C17488d c17488d = this.f55637i;
            String str = this.f55632d + " ping";
            c17488d.m57175i(new j(str, true, str, true, this), 0L);
        }
    }

    /* renamed from: q0 */
    public final d m61293q0() {
        return this.f55630b;
    }

    /* renamed from: r0 */
    public final int m61294r0() {
        return this.f55634f;
    }

    /* renamed from: r1 */
    public final void m61295r1(int i11) {
        this.f55633e = i11;
    }

    /* renamed from: s0 */
    public final C19100k m61296s0() {
        return this.f55647s;
    }

    /* renamed from: t0 */
    public final C19100k m61297t0() {
        return this.f55648t;
    }

    /* renamed from: u1 */
    public final void m61298u1(C19100k c19100k) {
        Intrinsics.checkNotNullParameter(c19100k, "<set-?>");
        this.f55648t = c19100k;
    }

    /* renamed from: v0 */
    public final synchronized C19096g m61299v0(int i11) {
        return (C19096g) this.f55631c.get(Integer.valueOf(i11));
    }

    /* renamed from: w0 */
    public final Map m61300w0() {
        return this.f55631c;
    }

    /* renamed from: x0 */
    public final long m61301x0() {
        return this.f55652x;
    }

    /* renamed from: mc0.d$e */
    public final class e implements C19095f.c, Function0 {

        /* renamed from: a */
        public final C19095f f55669a;

        /* renamed from: b */
        public final /* synthetic */ C19093d f55670b;

        /* renamed from: mc0.d$e$a */
        public static final class a extends AbstractC17485a {

            /* renamed from: e */
            public final /* synthetic */ String f55671e;

            /* renamed from: f */
            public final /* synthetic */ boolean f55672f;

            /* renamed from: g */
            public final /* synthetic */ e f55673g;

            /* renamed from: h */
            public final /* synthetic */ Ref.ObjectRef f55674h;

            /* renamed from: i */
            public final /* synthetic */ boolean f55675i;

            /* renamed from: j */
            public final /* synthetic */ C19100k f55676j;

            /* renamed from: k */
            public final /* synthetic */ Ref.LongRef f55677k;

            /* renamed from: l */
            public final /* synthetic */ Ref.ObjectRef f55678l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z11, String str2, boolean z12, e eVar, Ref.ObjectRef objectRef, boolean z13, C19100k c19100k, Ref.LongRef longRef, Ref.ObjectRef objectRef2) {
                super(str2, z12);
                this.f55671e = str;
                this.f55672f = z11;
                this.f55673g = eVar;
                this.f55674h = objectRef;
                this.f55675i = z13;
                this.f55676j = c19100k;
                this.f55677k = longRef;
                this.f55678l = objectRef2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // jc0.AbstractC17485a
            /* renamed from: f */
            public long mo57161f() {
                this.f55673g.f55670b.m61293q0().mo61316c(this.f55673g.f55670b, (C19100k) this.f55674h.element);
                return -1L;
            }
        }

        /* renamed from: mc0.d$e$b */
        /* loaded from: classes6.dex */
        public static final class b extends AbstractC17485a {

            /* renamed from: e */
            public final /* synthetic */ String f55679e;

            /* renamed from: f */
            public final /* synthetic */ boolean f55680f;

            /* renamed from: g */
            public final /* synthetic */ C19096g f55681g;

            /* renamed from: h */
            public final /* synthetic */ e f55682h;

            /* renamed from: i */
            public final /* synthetic */ C19096g f55683i;

            /* renamed from: j */
            public final /* synthetic */ int f55684j;

            /* renamed from: k */
            public final /* synthetic */ List f55685k;

            /* renamed from: l */
            public final /* synthetic */ boolean f55686l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z11, String str2, boolean z12, C19096g c19096g, e eVar, C19096g c19096g2, int i11, List list, boolean z13) {
                super(str2, z12);
                this.f55679e = str;
                this.f55680f = z11;
                this.f55681g = c19096g;
                this.f55682h = eVar;
                this.f55683i = c19096g2;
                this.f55684j = i11;
                this.f55685k = list;
                this.f55686l = z13;
            }

            @Override // jc0.AbstractC17485a
            /* renamed from: f */
            public long mo57161f() {
                try {
                    this.f55682h.f55670b.m61293q0().mo61317d(this.f55681g);
                    return -1L;
                } catch (IOException e11) {
                    C19634h.f57590c.m62712g().m62705k("Http2Connection.Listener failure for " + this.f55682h.f55670b.m61288d0(), 4, e11);
                    try {
                        this.f55681g.m61365d(ErrorCode.PROTOCOL_ERROR, e11);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* renamed from: mc0.d$e$c */
        /* loaded from: classes6.dex */
        public static final class c extends AbstractC17485a {

            /* renamed from: e */
            public final /* synthetic */ String f55687e;

            /* renamed from: f */
            public final /* synthetic */ boolean f55688f;

            /* renamed from: g */
            public final /* synthetic */ e f55689g;

            /* renamed from: h */
            public final /* synthetic */ int f55690h;

            /* renamed from: i */
            public final /* synthetic */ int f55691i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z11, String str2, boolean z12, e eVar, int i11, int i12) {
                super(str2, z12);
                this.f55687e = str;
                this.f55688f = z11;
                this.f55689g = eVar;
                this.f55690h = i11;
                this.f55691i = i12;
            }

            @Override // jc0.AbstractC17485a
            /* renamed from: f */
            public long mo57161f() throws IOException {
                this.f55689g.f55670b.m61276N1(true, this.f55690h, this.f55691i);
                return -1L;
            }
        }

        /* renamed from: mc0.d$e$d */
        public static final class d extends AbstractC17485a {

            /* renamed from: e */
            public final /* synthetic */ String f55692e;

            /* renamed from: f */
            public final /* synthetic */ boolean f55693f;

            /* renamed from: g */
            public final /* synthetic */ e f55694g;

            /* renamed from: h */
            public final /* synthetic */ boolean f55695h;

            /* renamed from: i */
            public final /* synthetic */ C19100k f55696i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, boolean z11, String str2, boolean z12, e eVar, boolean z13, C19100k c19100k) {
                super(str2, z12);
                this.f55692e = str;
                this.f55693f = z11;
                this.f55694g = eVar;
                this.f55695h = z13;
                this.f55696i = c19100k;
            }

            @Override // jc0.AbstractC17485a
            /* renamed from: f */
            public long mo57161f() {
                this.f55694g.m61328k(this.f55695h, this.f55696i);
                return -1L;
            }
        }

        public e(C19093d c19093d, C19095f reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.f55670b = c19093d;
            this.f55669a = reader;
        }

        @Override // mc0.C19095f.c
        /* renamed from: a */
        public void mo61318a(boolean z11, int i11, int i12, List headerBlock) {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.f55670b.m61289f1(i11)) {
                this.f55670b.m61284W0(i11, headerBlock, z11);
                return;
            }
            synchronized (this.f55670b) {
                C19096g c19096gM61299v0 = this.f55670b.m61299v0(i11);
                if (c19096gM61299v0 != null) {
                    Unit unit = Unit.INSTANCE;
                    c19096gM61299v0.m61385x(AbstractC15098b.m52742N(headerBlock), z11);
                    return;
                }
                if (this.f55670b.f55635g) {
                    return;
                }
                if (i11 <= this.f55670b.m61290i0()) {
                    return;
                }
                if (i11 % 2 == this.f55670b.m61294r0() % 2) {
                    return;
                }
                C19096g c19096g = new C19096g(i11, this.f55670b, false, z11, AbstractC15098b.m52742N(headerBlock));
                this.f55670b.m61295r1(i11);
                this.f55670b.m61300w0().put(Integer.valueOf(i11), c19096g);
                C17488d c17488dM57188i = this.f55670b.f55636h.m57188i();
                String str = this.f55670b.m61288d0() + '[' + i11 + "] onStream";
                c17488dM57188i.m57175i(new b(str, true, str, true, c19096g, this, c19096gM61299v0, i11, headerBlock, z11), 0L);
            }
        }

        @Override // mc0.C19095f.c
        /* renamed from: b */
        public void mo61319b(int i11, long j11) {
            if (i11 != 0) {
                C19096g c19096gM61299v0 = this.f55670b.m61299v0(i11);
                if (c19096gM61299v0 != null) {
                    synchronized (c19096gM61299v0) {
                        c19096gM61299v0.m61362a(j11);
                        Unit unit = Unit.INSTANCE;
                    }
                    return;
                }
                return;
            }
            synchronized (this.f55670b) {
                C19093d c19093d = this.f55670b;
                c19093d.f55652x = c19093d.m61301x0() + j11;
                C19093d c19093d2 = this.f55670b;
                if (c19093d2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                c19093d2.notifyAll();
                Unit unit2 = Unit.INSTANCE;
            }
        }

        @Override // mc0.C19095f.c
        /* renamed from: c */
        public void mo61320c(int i11, int i12, List requestHeaders) throws Throwable {
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            this.f55670b.m61285Y0(i12, requestHeaders);
        }

        @Override // mc0.C19095f.c
        /* renamed from: e */
        public void mo61322e(boolean z11, int i11, InterfaceC19785g source, int i12) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f55670b.m61289f1(i11)) {
                this.f55670b.m61281T0(i11, source, i12, z11);
                return;
            }
            C19096g c19096gM61299v0 = this.f55670b.m61299v0(i11);
            if (c19096gM61299v0 == null) {
                this.f55670b.m61280S1(i11, ErrorCode.PROTOCOL_ERROR);
                long j11 = i12;
                this.f55670b.m61272I1(j11);
                source.skip(j11);
                return;
            }
            c19096gM61299v0.m61384w(source, i12);
            if (z11) {
                c19096gM61299v0.m61385x(AbstractC15098b.f44676b, true);
            }
        }

        @Override // mc0.C19095f.c
        /* renamed from: f */
        public void mo61323f(boolean z11, int i11, int i12) {
            if (!z11) {
                C17488d c17488d = this.f55670b.f55637i;
                String str = this.f55670b.m61288d0() + " ping";
                c17488d.m57175i(new c(str, true, str, true, this, i11, i12), 0L);
                return;
            }
            synchronized (this.f55670b) {
                try {
                    if (i11 == 1) {
                        this.f55670b.f55642n++;
                    } else if (i11 != 2) {
                        if (i11 == 3) {
                            this.f55670b.f55645q++;
                            C19093d c19093d = this.f55670b;
                            if (c19093d == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                            }
                            c19093d.notifyAll();
                        }
                        Unit unit = Unit.INSTANCE;
                    } else {
                        this.f55670b.f55644p++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // mc0.C19095f.c
        /* renamed from: h */
        public void mo61325h(boolean z11, C19100k settings) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            C17488d c17488d = this.f55670b.f55637i;
            String str = this.f55670b.m61288d0() + " applyAndAckSettings";
            c17488d.m57175i(new d(str, true, str, true, this, z11, settings), 0L);
        }

        @Override // mc0.C19095f.c
        /* renamed from: i */
        public void mo61326i(int i11, ErrorCode errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            if (this.f55670b.m61289f1(i11)) {
                this.f55670b.m61286Z0(i11, errorCode);
                return;
            }
            C19096g c19096gM61291k1 = this.f55670b.m61291k1(i11);
            if (c19096gM61291k1 != null) {
                c19096gM61291k1.m61386y(errorCode);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            m61329l();
            return Unit.INSTANCE;
        }

        @Override // mc0.C19095f.c
        /* renamed from: j */
        public void mo61327j(int i11, ErrorCode errorCode, ByteString debugData) {
            int i12;
            C19096g[] c19096gArr;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            debugData.size();
            synchronized (this.f55670b) {
                Object[] array = this.f55670b.m61300w0().values().toArray(new C19096g[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                c19096gArr = (C19096g[]) array;
                this.f55670b.f55635g = true;
                Unit unit = Unit.INSTANCE;
            }
            for (C19096g c19096g : c19096gArr) {
                if (c19096g.m61371j() > i11 && c19096g.m61381t()) {
                    c19096g.m61386y(ErrorCode.REFUSED_STREAM);
                    this.f55670b.m61291k1(c19096g.m61371j());
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, mc0.k] */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* renamed from: k */
        public final void m61328k(boolean z11, C19100k settings) {
            ?? r12;
            T t11;
            Intrinsics.checkNotNullParameter(settings, "settings");
            Ref.LongRef longRef = new Ref.LongRef();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            synchronized (this.f55670b.m61269D0()) {
                synchronized (this.f55670b) {
                    try {
                        C19100k c19100kM61297t0 = this.f55670b.m61297t0();
                        if (z11) {
                            r12 = settings;
                        } else {
                            C19100k c19100k = new C19100k();
                            c19100k.m61431g(c19100kM61297t0);
                            c19100k.m61431g(settings);
                            Unit unit = Unit.INSTANCE;
                            r12 = c19100k;
                        }
                        objectRef2.element = r12;
                        long jM61427c = r12.m61427c() - c19100kM61297t0.m61427c();
                        longRef.element = jM61427c;
                        if (jM61427c == 0 || this.f55670b.m61300w0().isEmpty()) {
                            t11 = 0;
                        } else {
                            Object[] array = this.f55670b.m61300w0().values().toArray(new C19096g[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            t11 = (C19096g[]) array;
                        }
                        objectRef.element = t11;
                        this.f55670b.m61298u1((C19100k) objectRef2.element);
                        C17488d c17488d = this.f55670b.f55639k;
                        String str = this.f55670b.m61288d0() + " onSettings";
                        c17488d.m57175i(new a(str, true, str, true, this, objectRef2, z11, settings, longRef, objectRef), 0L);
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    this.f55670b.m61269D0().m61401a((C19100k) objectRef2.element);
                } catch (IOException e11) {
                    this.f55670b.m61282U(e11);
                }
                Unit unit3 = Unit.INSTANCE;
            }
            T t12 = objectRef.element;
            if (((C19096g[]) t12) != null) {
                C19096g[] c19096gArr = (C19096g[]) t12;
                Intrinsics.checkNotNull(c19096gArr);
                for (C19096g c19096g : c19096gArr) {
                    synchronized (c19096g) {
                        c19096g.m61362a(longRef.element);
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, mc0.f] */
        /* renamed from: l */
        public void m61329l() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2;
            ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
            IOException e11 = null;
            try {
                try {
                    this.f55669a.m61337c(this);
                    while (this.f55669a.m61336b(false, this)) {
                    }
                    errorCode2 = ErrorCode.NO_ERROR;
                } catch (IOException e12) {
                    e11 = e12;
                } catch (Throwable th2) {
                    th = th2;
                    errorCode = errorCode3;
                    this.f55670b.m61279S(errorCode, errorCode3, e11);
                    AbstractC15098b.m52762j(this.f55669a);
                    throw th;
                }
                try {
                    this.f55670b.m61279S(errorCode2, ErrorCode.CANCEL, null);
                    errorCode = errorCode2;
                } catch (IOException e13) {
                    e11 = e13;
                    ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                    C19093d c19093d = this.f55670b;
                    c19093d.m61279S(errorCode4, errorCode4, e11);
                    errorCode = c19093d;
                    errorCode3 = this.f55669a;
                    AbstractC15098b.m52762j(errorCode3);
                }
                errorCode3 = this.f55669a;
                AbstractC15098b.m52762j(errorCode3);
            } catch (Throwable th3) {
                th = th3;
                this.f55670b.m61279S(errorCode, errorCode3, e11);
                AbstractC15098b.m52762j(this.f55669a);
                throw th;
            }
        }

        @Override // mc0.C19095f.c
        /* renamed from: d */
        public void mo61321d() {
        }

        @Override // mc0.C19095f.c
        /* renamed from: g */
        public void mo61324g(int i11, int i12, int i13, boolean z11) {
        }
    }
}
