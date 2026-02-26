package coil.disk;

import coil.util.AbstractC3821e;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;
import okio.AbstractC19801k;
import okio.AbstractC19803l;
import okio.AbstractC19818x;
import okio.C19778c0;
import okio.InterfaceC19783f;
import okio.InterfaceC19790i0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class DiskLruCache implements Closeable, Flushable {

    /* renamed from: s */
    public static final C3756a f12792s = new C3756a(null);

    /* renamed from: t */
    public static final Regex f12793t = new Regex("[a-z0-9_-]{1,120}");

    /* renamed from: a */
    public final C19778c0 f12794a;

    /* renamed from: b */
    public final long f12795b;

    /* renamed from: c */
    public final int f12796c;

    /* renamed from: d */
    public final int f12797d;

    /* renamed from: e */
    public final C19778c0 f12798e;

    /* renamed from: f */
    public final C19778c0 f12799f;

    /* renamed from: g */
    public final C19778c0 f12800g;

    /* renamed from: h */
    public final LinkedHashMap f12801h;

    /* renamed from: i */
    public final InterfaceC18448n0 f12802i;

    /* renamed from: j */
    public long f12803j;

    /* renamed from: k */
    public int f12804k;

    /* renamed from: l */
    public InterfaceC19783f f12805l;

    /* renamed from: m */
    public boolean f12806m;

    /* renamed from: n */
    public boolean f12807n;

    /* renamed from: o */
    public boolean f12808o;

    /* renamed from: p */
    public boolean f12809p;

    /* renamed from: q */
    public boolean f12810q;

    /* renamed from: r */
    public final C3760e f12811r;

    /* renamed from: coil.disk.DiskLruCache$a */
    public static final class C3756a {
        public /* synthetic */ C3756a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C3756a() {
        }
    }

    /* renamed from: coil.disk.DiskLruCache$b */
    public final class C3757b {

        /* renamed from: a */
        public final C3758c f12812a;

        /* renamed from: b */
        public boolean f12813b;

        /* renamed from: c */
        public final boolean[] f12814c;

        public C3757b(C3758c c3758c) {
            this.f12812a = c3758c;
            this.f12814c = new boolean[DiskLruCache.this.f12797d];
        }

        /* renamed from: a */
        public final void m16208a() {
            m16211d(false);
        }

        /* renamed from: b */
        public final void m16209b() {
            m16211d(true);
        }

        /* renamed from: c */
        public final C3759d m16210c() {
            C3759d c3759dM16196S;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                m16209b();
                c3759dM16196S = diskLruCache.m16196S(this.f12812a.m16219d());
            }
            return c3759dM16196S;
        }

        /* renamed from: d */
        public final void m16211d(boolean z11) {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    if (this.f12813b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.areEqual(this.f12812a.m16217b(), this)) {
                        diskLruCache.m16193I(this, z11);
                    }
                    this.f12813b = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: e */
        public final void m16212e() {
            if (Intrinsics.areEqual(this.f12812a.m16217b(), this)) {
                this.f12812a.m16228m(true);
            }
        }

        /* renamed from: f */
        public final C19778c0 m16213f(int i11) {
            C19778c0 c19778c0;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                if (this.f12813b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.f12814c[i11] = true;
                Object obj = this.f12812a.m16218c().get(i11);
                AbstractC3821e.m16519a(diskLruCache.f12811r, (C19778c0) obj);
                c19778c0 = (C19778c0) obj;
            }
            return c19778c0;
        }

        /* renamed from: g */
        public final C3758c m16214g() {
            return this.f12812a;
        }

        /* renamed from: h */
        public final boolean[] m16215h() {
            return this.f12814c;
        }
    }

    /* renamed from: coil.disk.DiskLruCache$c */
    public final class C3758c {

        /* renamed from: a */
        public final String f12816a;

        /* renamed from: b */
        public final long[] f12817b;

        /* renamed from: c */
        public final ArrayList f12818c;

        /* renamed from: d */
        public final ArrayList f12819d;

        /* renamed from: e */
        public boolean f12820e;

        /* renamed from: f */
        public boolean f12821f;

        /* renamed from: g */
        public C3757b f12822g;

        /* renamed from: h */
        public int f12823h;

        public C3758c(String str) {
            this.f12816a = str;
            this.f12817b = new long[DiskLruCache.this.f12797d];
            this.f12818c = new ArrayList(DiskLruCache.this.f12797d);
            this.f12819d = new ArrayList(DiskLruCache.this.f12797d);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i11 = DiskLruCache.this.f12797d;
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append(i12);
                this.f12818c.add(DiskLruCache.this.f12794a.m63764n(sb2.toString()));
                sb2.append(".tmp");
                this.f12819d.add(DiskLruCache.this.f12794a.m63764n(sb2.toString()));
                sb2.setLength(length);
            }
        }

        /* renamed from: a */
        public final ArrayList m16216a() {
            return this.f12818c;
        }

        /* renamed from: b */
        public final C3757b m16217b() {
            return this.f12822g;
        }

        /* renamed from: c */
        public final ArrayList m16218c() {
            return this.f12819d;
        }

        /* renamed from: d */
        public final String m16219d() {
            return this.f12816a;
        }

        /* renamed from: e */
        public final long[] m16220e() {
            return this.f12817b;
        }

        /* renamed from: f */
        public final int m16221f() {
            return this.f12823h;
        }

        /* renamed from: g */
        public final boolean m16222g() {
            return this.f12820e;
        }

        /* renamed from: h */
        public final boolean m16223h() {
            return this.f12821f;
        }

        /* renamed from: i */
        public final void m16224i(C3757b c3757b) {
            this.f12822g = c3757b;
        }

        /* renamed from: j */
        public final void m16225j(List list) throws IOException {
            if (list.size() != DiskLruCache.this.f12797d) {
                throw new IOException("unexpected journal line: " + list);
            }
            try {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    this.f12817b[i11] = Long.parseLong((String) list.get(i11));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + list);
            }
        }

        /* renamed from: k */
        public final void m16226k(int i11) {
            this.f12823h = i11;
        }

        /* renamed from: l */
        public final void m16227l(boolean z11) {
            this.f12820e = z11;
        }

        /* renamed from: m */
        public final void m16228m(boolean z11) {
            this.f12821f = z11;
        }

        /* renamed from: n */
        public final C3759d m16229n() {
            if (!this.f12820e || this.f12822g != null || this.f12821f) {
                return null;
            }
            ArrayList arrayList = this.f12818c;
            DiskLruCache diskLruCache = DiskLruCache.this;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!diskLruCache.f12811r.m63969j((C19778c0) arrayList.get(i11))) {
                    try {
                        diskLruCache.m16204t0(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.f12823h++;
            return DiskLruCache.this.new C3759d(this);
        }

        /* renamed from: o */
        public final void m16230o(InterfaceC19783f interfaceC19783f) {
            for (long j11 : this.f12817b) {
                interfaceC19783f.writeByte(32).mo63788J0(j11);
            }
        }
    }

    /* renamed from: coil.disk.DiskLruCache$d */
    public final class C3759d implements Closeable {

        /* renamed from: a */
        public final C3758c f12825a;

        /* renamed from: b */
        public boolean f12826b;

        public C3759d(C3758c c3758c) {
            this.f12825a = c3758c;
        }

        /* renamed from: a */
        public final C3757b m16231a() {
            C3757b c3757bM16195N;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                close();
                c3757bM16195N = diskLruCache.m16195N(this.f12825a.m16219d());
            }
            return c3757bM16195N;
        }

        /* renamed from: b */
        public final C19778c0 m16232b(int i11) {
            if (this.f12826b) {
                throw new IllegalStateException("snapshot is closed");
            }
            return (C19778c0) this.f12825a.m16216a().get(i11);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f12826b) {
                return;
            }
            this.f12826b = true;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    this.f12825a.m16226k(r1.m16221f() - 1);
                    if (this.f12825a.m16221f() == 0 && this.f12825a.m16223h()) {
                        diskLruCache.m16204t0(this.f12825a);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: coil.disk.DiskLruCache$e */
    public static final class C3760e extends AbstractC19803l {
        public C3760e(AbstractC19801k abstractC19801k) {
            super(abstractC19801k);
        }

        @Override // okio.AbstractC19803l, okio.AbstractC19801k
        /* renamed from: s */
        public InterfaceC19790i0 mo16233s(C19778c0 c19778c0, boolean z11) {
            C19778c0 c19778c0M63762l = c19778c0.m63762l();
            if (c19778c0M63762l != null) {
                m63965d(c19778c0M63762l);
            }
            return super.mo16233s(c19778c0, z11);
        }
    }

    public DiskLruCache(AbstractC19801k abstractC19801k, C19778c0 c19778c0, AbstractC18385i0 abstractC18385i0, long j11, int i11, int i12) {
        this.f12794a = c19778c0;
        this.f12795b = j11;
        this.f12796c = i11;
        this.f12797d = i12;
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f12798e = c19778c0.m63764n("journal");
        this.f12799f = c19778c0.m63764n("journal.tmp");
        this.f12800g = c19778c0.m63764n("journal.bkp");
        this.f12801h = new LinkedHashMap(0, 0.75f, true);
        this.f12802i = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null).plus(abstractC18385i0.m58953s0(1)));
        this.f12811r = new C3760e(abstractC19801k);
    }

    /* renamed from: D0 */
    public final synchronized void m16191D0() {
        Unit unit;
        try {
            InterfaceC19783f interfaceC19783f = this.f12805l;
            if (interfaceC19783f != null) {
                interfaceC19783f.close();
            }
            InterfaceC19783f interfaceC19783fM64008c = AbstractC19818x.m64008c(this.f12811r.mo16233s(this.f12799f, false));
            Throwable th2 = null;
            try {
                interfaceC19783fM64008c.mo63816f0("libcore.io.DiskLruCache").writeByte(10);
                interfaceC19783fM64008c.mo63816f0("1").writeByte(10);
                interfaceC19783fM64008c.mo63788J0(this.f12796c).writeByte(10);
                interfaceC19783fM64008c.mo63788J0(this.f12797d).writeByte(10);
                interfaceC19783fM64008c.writeByte(10);
                for (C3758c c3758c : this.f12801h.values()) {
                    if (c3758c.m16217b() != null) {
                        interfaceC19783fM64008c.mo63816f0("DIRTY");
                        interfaceC19783fM64008c.writeByte(32);
                        interfaceC19783fM64008c.mo63816f0(c3758c.m16219d());
                        interfaceC19783fM64008c.writeByte(10);
                    } else {
                        interfaceC19783fM64008c.mo63816f0("CLEAN");
                        interfaceC19783fM64008c.writeByte(32);
                        interfaceC19783fM64008c.mo63816f0(c3758c.m16219d());
                        c3758c.m16230o(interfaceC19783fM64008c);
                        interfaceC19783fM64008c.writeByte(10);
                    }
                }
                unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                unit = null;
                th2 = th3;
            }
            if (interfaceC19783fM64008c != null) {
                try {
                    interfaceC19783fM64008c.close();
                } catch (Throwable th4) {
                    if (th2 == null) {
                        th2 = th4;
                    } else {
                        ExceptionsKt.addSuppressed(th2, th4);
                    }
                }
            }
            if (th2 != null) {
                throw th2;
            }
            Intrinsics.checkNotNull(unit);
            if (this.f12811r.m63969j(this.f12798e)) {
                this.f12811r.mo63884c(this.f12798e, this.f12800g);
                this.f12811r.mo63884c(this.f12799f, this.f12798e);
                this.f12811r.m63968h(this.f12800g);
            } else {
                this.f12811r.mo63884c(this.f12799f, this.f12798e);
            }
            this.f12805l = m16200i0();
            this.f12804k = 0;
            this.f12806m = false;
            this.f12810q = false;
        } finally {
        }
    }

    /* renamed from: G */
    public final void m16192G() {
        if (this.f12808o) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: I */
    public final synchronized void m16193I(C3757b c3757b, boolean z11) {
        C3758c c3758cM16214g = c3757b.m16214g();
        if (!Intrinsics.areEqual(c3758cM16214g.m16217b(), c3757b)) {
            throw new IllegalStateException("Check failed.");
        }
        int i11 = 0;
        if (!z11 || c3758cM16214g.m16223h()) {
            int i12 = this.f12797d;
            while (i11 < i12) {
                this.f12811r.m63968h((C19778c0) c3758cM16214g.m16218c().get(i11));
                i11++;
            }
        } else {
            int i13 = this.f12797d;
            for (int i14 = 0; i14 < i13; i14++) {
                if (c3757b.m16215h()[i14] && !this.f12811r.m63969j((C19778c0) c3758cM16214g.m16218c().get(i14))) {
                    c3757b.m16208a();
                    return;
                }
            }
            int i15 = this.f12797d;
            while (i11 < i15) {
                C19778c0 c19778c0 = (C19778c0) c3758cM16214g.m16218c().get(i11);
                C19778c0 c19778c02 = (C19778c0) c3758cM16214g.m16216a().get(i11);
                if (this.f12811r.m63969j(c19778c0)) {
                    this.f12811r.mo63884c(c19778c0, c19778c02);
                } else {
                    AbstractC3821e.m16519a(this.f12811r, (C19778c0) c3758cM16214g.m16216a().get(i11));
                }
                long j11 = c3758cM16214g.m16220e()[i11];
                Long lM63960d = this.f12811r.m63970m(c19778c02).m63960d();
                long jLongValue = lM63960d != null ? lM63960d.longValue() : 0L;
                c3758cM16214g.m16220e()[i11] = jLongValue;
                this.f12803j = (this.f12803j - j11) + jLongValue;
                i11++;
            }
        }
        c3758cM16214g.m16224i(null);
        if (c3758cM16214g.m16223h()) {
            m16204t0(c3758cM16214g);
            return;
        }
        this.f12804k++;
        InterfaceC19783f interfaceC19783f = this.f12805l;
        Intrinsics.checkNotNull(interfaceC19783f);
        if (z11 || c3758cM16214g.m16222g()) {
            c3758cM16214g.m16227l(true);
            interfaceC19783f.mo63816f0("CLEAN");
            interfaceC19783f.writeByte(32);
            interfaceC19783f.mo63816f0(c3758cM16214g.m16219d());
            c3758cM16214g.m16230o(interfaceC19783f);
            interfaceC19783f.writeByte(10);
        } else {
            this.f12801h.remove(c3758cM16214g.m16219d());
            interfaceC19783f.mo63816f0("REMOVE");
            interfaceC19783f.writeByte(32);
            interfaceC19783f.mo63816f0(c3758cM16214g.m16219d());
            interfaceC19783f.writeByte(10);
        }
        interfaceC19783f.flush();
        if (this.f12803j > this.f12795b || m16198c0()) {
            m16199d0();
        }
    }

    /* renamed from: K */
    public final void m16194K() throws IOException {
        close();
        AbstractC3821e.m16520b(this.f12811r, this.f12794a);
    }

    /* renamed from: N */
    public final synchronized C3757b m16195N(String str) {
        m16192G();
        m16207x0(str);
        m16197U();
        C3758c c3758c = (C3758c) this.f12801h.get(str);
        if ((c3758c != null ? c3758c.m16217b() : null) != null) {
            return null;
        }
        if (c3758c != null && c3758c.m16221f() != 0) {
            return null;
        }
        if (!this.f12809p && !this.f12810q) {
            InterfaceC19783f interfaceC19783f = this.f12805l;
            Intrinsics.checkNotNull(interfaceC19783f);
            interfaceC19783f.mo63816f0("DIRTY");
            interfaceC19783f.writeByte(32);
            interfaceC19783f.mo63816f0(str);
            interfaceC19783f.writeByte(10);
            interfaceC19783f.flush();
            if (this.f12806m) {
                return null;
            }
            if (c3758c == null) {
                c3758c = new C3758c(str);
                this.f12801h.put(str, c3758c);
            }
            C3757b c3757b = new C3757b(c3758c);
            c3758c.m16224i(c3757b);
            return c3757b;
        }
        m16199d0();
        return null;
    }

    /* renamed from: S */
    public final synchronized C3759d m16196S(String str) {
        C3759d c3759dM16229n;
        m16192G();
        m16207x0(str);
        m16197U();
        C3758c c3758c = (C3758c) this.f12801h.get(str);
        if (c3758c != null && (c3759dM16229n = c3758c.m16229n()) != null) {
            this.f12804k++;
            InterfaceC19783f interfaceC19783f = this.f12805l;
            Intrinsics.checkNotNull(interfaceC19783f);
            interfaceC19783f.mo63816f0("READ");
            interfaceC19783f.writeByte(32);
            interfaceC19783f.mo63816f0(str);
            interfaceC19783f.writeByte(10);
            if (m16198c0()) {
                m16199d0();
            }
            return c3759dM16229n;
        }
        return null;
    }

    /* renamed from: U */
    public final synchronized void m16197U() {
        try {
            if (this.f12807n) {
                return;
            }
            this.f12811r.m63968h(this.f12799f);
            if (this.f12811r.m63969j(this.f12800g)) {
                if (this.f12811r.m63969j(this.f12798e)) {
                    this.f12811r.m63968h(this.f12800g);
                } else {
                    this.f12811r.mo63884c(this.f12800g, this.f12798e);
                }
            }
            if (this.f12811r.m63969j(this.f12798e)) {
                try {
                    m16202r0();
                    m16201q0();
                    this.f12807n = true;
                    return;
                } catch (IOException unused) {
                    try {
                        m16194K();
                        this.f12808o = false;
                    } catch (Throwable th2) {
                        this.f12808o = false;
                        throw th2;
                    }
                }
            }
            m16191D0();
            this.f12807n = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: c0 */
    public final boolean m16198c0() {
        return this.f12804k >= 2000;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f12807n && !this.f12808o) {
                Object[] array = this.f12801h.values().toArray(new C3758c[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                for (C3758c c3758c : (C3758c[]) array) {
                    C3757b c3757bM16217b = c3758c.m16217b();
                    if (c3757bM16217b != null) {
                        c3757bM16217b.m16212e();
                    }
                }
                m16206w0();
                AbstractC18452o0.m59184e(this.f12802i, null, 1, null);
                InterfaceC19783f interfaceC19783f = this.f12805l;
                Intrinsics.checkNotNull(interfaceC19783f);
                interfaceC19783f.close();
                this.f12805l = null;
                this.f12808o = true;
                return;
            }
            this.f12808o = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d0 */
    public final void m16199d0() {
        AbstractC18431j.m59116d(this.f12802i, null, null, new DiskLruCache$launchCleanup$1(this, null), 3, null);
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f12807n) {
            m16192G();
            m16206w0();
            InterfaceC19783f interfaceC19783f = this.f12805l;
            Intrinsics.checkNotNull(interfaceC19783f);
            interfaceC19783f.flush();
        }
    }

    /* renamed from: i0 */
    public final InterfaceC19783f m16200i0() {
        return AbstractC19818x.m64008c(new C3762b(this.f12811r.m63964a(this.f12798e), new Function1<IOException, Unit>() { // from class: coil.disk.DiskLruCache$newJournalWriter$faultHidingSink$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IOException iOException) {
                invoke2(iOException);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull IOException iOException) {
                this.this$0.f12806m = true;
            }
        }));
    }

    /* renamed from: q0 */
    public final void m16201q0() {
        Iterator it = this.f12801h.values().iterator();
        long j11 = 0;
        while (it.hasNext()) {
            C3758c c3758c = (C3758c) it.next();
            int i11 = 0;
            if (c3758c.m16217b() == null) {
                int i12 = this.f12797d;
                while (i11 < i12) {
                    j11 += c3758c.m16220e()[i11];
                    i11++;
                }
            } else {
                c3758c.m16224i(null);
                int i13 = this.f12797d;
                while (i11 < i13) {
                    this.f12811r.m63968h((C19778c0) c3758c.m16216a().get(i11));
                    this.f12811r.m63968h((C19778c0) c3758c.m16218c().get(i11));
                    i11++;
                }
                it.remove();
            }
        }
        this.f12803j = j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m16202r0() throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.String r0 = ", "
            coil.disk.DiskLruCache$e r1 = r12.f12811r
            okio.c0 r2 = r12.f12798e
            okio.k0 r1 = r1.mo63892t(r2)
            okio.g r1 = okio.AbstractC19818x.m64009d(r1)
            r2 = 0
            java.lang.String r3 = r1.mo63839y0()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = r1.mo63839y0()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r5 = r1.mo63839y0()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r6 = r1.mo63839y0()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r7 = r1.mo63839y0()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r8 = "libcore.io.DiskLruCache"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L7a
            java.lang.String r8 = "1"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L7a
            int r8 = r12.f12796c     // Catch: java.lang.Throwable -> L5c
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L5c
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L7a
            int r8 = r12.f12797d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L5c
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L7a
            int r8 = r7.length()     // Catch: java.lang.Throwable -> L5c
            if (r8 > 0) goto L7a
            r0 = 0
        L52:
            java.lang.String r3 = r1.mo63839y0()     // Catch: java.lang.Throwable -> L5c java.io.EOFException -> L5e
            r12.m16203s0(r3)     // Catch: java.lang.Throwable -> L5c java.io.EOFException -> L5e
            int r0 = r0 + 1
            goto L52
        L5c:
            r0 = move-exception
            goto Lae
        L5e:
            java.util.LinkedHashMap r3 = r12.f12801h     // Catch: java.lang.Throwable -> L5c
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L5c
            int r0 = r0 - r3
            r12.f12804k = r0     // Catch: java.lang.Throwable -> L5c
            boolean r0 = r1.mo63811c1()     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L71
            r12.m16191D0()     // Catch: java.lang.Throwable -> L5c
            goto L77
        L71:
            okio.f r0 = r12.m16200i0()     // Catch: java.lang.Throwable -> L5c
            r12.f12805l = r0     // Catch: java.lang.Throwable -> L5c
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5c
            goto Lb1
        L7a:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L5c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c
            r9.<init>()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r10 = "unexpected journal header: ["
            r9.append(r10)     // Catch: java.lang.Throwable -> L5c
            r9.append(r3)     // Catch: java.lang.Throwable -> L5c
            r9.append(r0)     // Catch: java.lang.Throwable -> L5c
            r9.append(r4)     // Catch: java.lang.Throwable -> L5c
            r9.append(r0)     // Catch: java.lang.Throwable -> L5c
            r9.append(r5)     // Catch: java.lang.Throwable -> L5c
            r9.append(r0)     // Catch: java.lang.Throwable -> L5c
            r9.append(r6)     // Catch: java.lang.Throwable -> L5c
            r9.append(r0)     // Catch: java.lang.Throwable -> L5c
            r9.append(r7)     // Catch: java.lang.Throwable -> L5c
            r0 = 93
            r9.append(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Throwable -> L5c
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            throw r8     // Catch: java.lang.Throwable -> L5c
        Lae:
            r11 = r2
            r2 = r0
            r0 = r11
        Lb1:
            if (r1 == 0) goto Lbf
            r1.close()     // Catch: java.lang.Throwable -> Lb7
            goto Lbf
        Lb7:
            r1 = move-exception
            if (r2 != 0) goto Lbc
            r2 = r1
            goto Lbf
        Lbc:
            kotlin.ExceptionsKt.addSuppressed(r2, r1)
        Lbf:
            if (r2 != 0) goto Lc5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return
        Lc5:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.disk.DiskLruCache.m16202r0():void");
    }

    /* renamed from: s0 */
    public final void m16203s0(String str) throws IOException {
        String strSubstring;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i11 = iIndexOf$default + 1;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, ' ', i11, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            strSubstring = str.substring(i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (iIndexOf$default == 6 && StringsKt.startsWith$default(str, "REMOVE", false, 2, (Object) null)) {
                this.f12801h.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        LinkedHashMap linkedHashMap = this.f12801h;
        Object c3758c = linkedHashMap.get(strSubstring);
        if (c3758c == null) {
            c3758c = new C3758c(strSubstring);
            linkedHashMap.put(strSubstring, c3758c);
        }
        C3758c c3758c2 = (C3758c) c3758c;
        if (iIndexOf$default2 != -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(str, "CLEAN", false, 2, (Object) null)) {
            String strSubstring2 = str.substring(iIndexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            List listSplit$default = StringsKt.split$default((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
            c3758c2.m16227l(true);
            c3758c2.m16224i(null);
            c3758c2.m16225j(listSplit$default);
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(str, "DIRTY", false, 2, (Object) null)) {
            c3758c2.m16224i(new C3757b(c3758c2));
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 4 && StringsKt.startsWith$default(str, "READ", false, 2, (Object) null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: t0 */
    public final boolean m16204t0(C3758c c3758c) {
        InterfaceC19783f interfaceC19783f;
        if (c3758c.m16221f() > 0 && (interfaceC19783f = this.f12805l) != null) {
            interfaceC19783f.mo63816f0("DIRTY");
            interfaceC19783f.writeByte(32);
            interfaceC19783f.mo63816f0(c3758c.m16219d());
            interfaceC19783f.writeByte(10);
            interfaceC19783f.flush();
        }
        if (c3758c.m16221f() > 0 || c3758c.m16217b() != null) {
            c3758c.m16228m(true);
            return true;
        }
        int i11 = this.f12797d;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f12811r.m63968h((C19778c0) c3758c.m16216a().get(i12));
            this.f12803j -= c3758c.m16220e()[i12];
            c3758c.m16220e()[i12] = 0;
        }
        this.f12804k++;
        InterfaceC19783f interfaceC19783f2 = this.f12805l;
        if (interfaceC19783f2 != null) {
            interfaceC19783f2.mo63816f0("REMOVE");
            interfaceC19783f2.writeByte(32);
            interfaceC19783f2.mo63816f0(c3758c.m16219d());
            interfaceC19783f2.writeByte(10);
        }
        this.f12801h.remove(c3758c.m16219d());
        if (m16198c0()) {
            m16199d0();
        }
        return true;
    }

    /* renamed from: v0 */
    public final boolean m16205v0() {
        for (C3758c c3758c : this.f12801h.values()) {
            if (!c3758c.m16223h()) {
                m16204t0(c3758c);
                return true;
            }
        }
        return false;
    }

    /* renamed from: w0 */
    public final void m16206w0() {
        while (this.f12803j > this.f12795b) {
            if (!m16205v0()) {
                return;
            }
        }
        this.f12809p = false;
    }

    /* renamed from: x0 */
    public final void m16207x0(String str) {
        if (f12793t.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + Typography.quote).toString());
    }
}
