package okhttp3.internal.cache;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import hc0.AbstractC15098b;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import jc0.AbstractC17485a;
import jc0.C17488d;
import jc0.C17489e;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import nc0.InterfaceC19427a;
import oc0.C19634h;
import okio.AbstractC19807n;
import okio.AbstractC19818x;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class DiskLruCache implements Closeable, Flushable {

    /* renamed from: a */
    public long f57927a;

    /* renamed from: b */
    public final File f57928b;

    /* renamed from: c */
    public final File f57929c;

    /* renamed from: d */
    public final File f57930d;

    /* renamed from: e */
    public long f57931e;

    /* renamed from: f */
    public InterfaceC19783f f57932f;

    /* renamed from: g */
    public final LinkedHashMap f57933g;

    /* renamed from: h */
    public int f57934h;

    /* renamed from: i */
    public boolean f57935i;

    /* renamed from: j */
    public boolean f57936j;

    /* renamed from: k */
    public boolean f57937k;

    /* renamed from: l */
    public boolean f57938l;

    /* renamed from: m */
    public boolean f57939m;

    /* renamed from: n */
    public boolean f57940n;

    /* renamed from: o */
    public long f57941o;

    /* renamed from: p */
    public final C17488d f57942p;

    /* renamed from: q */
    public final C19701d f57943q;

    /* renamed from: r */
    public final InterfaceC19427a f57944r;

    /* renamed from: s */
    public final File f57945s;

    /* renamed from: t */
    public final int f57946t;

    /* renamed from: u */
    public final int f57947u;

    /* renamed from: G */
    public static final C19698a f57921G = new C19698a(null);

    /* renamed from: v */
    public static final String f57922v = "journal";

    /* renamed from: w */
    public static final String f57923w = "journal.tmp";

    /* renamed from: x */
    public static final String f57924x = "journal.bkp";

    /* renamed from: y */
    public static final String f57925y = "libcore.io.DiskLruCache";

    /* renamed from: z */
    public static final String f57926z = "1";

    /* renamed from: A */
    public static final long f57915A = -1;

    /* renamed from: B */
    public static final Regex f57916B = new Regex("[a-z0-9_-]{1,120}");

    /* renamed from: C */
    public static final String f57917C = "CLEAN";

    /* renamed from: D */
    public static final String f57918D = "DIRTY";

    /* renamed from: E */
    public static final String f57919E = "REMOVE";

    /* renamed from: F */
    public static final String f57920F = "READ";

    public final class Editor {

        /* renamed from: a */
        public final boolean[] f57948a;

        /* renamed from: b */
        public boolean f57949b;

        /* renamed from: c */
        public final C19699b f57950c;

        /* renamed from: d */
        public final /* synthetic */ DiskLruCache f57951d;

        public Editor(DiskLruCache diskLruCache, C19699b entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.f57951d = diskLruCache;
            this.f57950c = entry;
            this.f57948a = entry.m63012g() ? null : new boolean[diskLruCache.m62983N()];
        }

        /* renamed from: a */
        public final void m63000a() {
            synchronized (this.f57951d) {
                try {
                    if (this.f57949b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.areEqual(this.f57950c.m63007b(), this)) {
                        this.f57951d.m62990m(this, false);
                    }
                    this.f57949b = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        public final void m63001b() {
            synchronized (this.f57951d) {
                try {
                    if (this.f57949b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.areEqual(this.f57950c.m63007b(), this)) {
                        this.f57951d.m62990m(this, true);
                    }
                    this.f57949b = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public final void m63002c() {
            if (Intrinsics.areEqual(this.f57950c.m63007b(), this)) {
                if (this.f57951d.f57936j) {
                    this.f57951d.m62990m(this, false);
                } else {
                    this.f57950c.m63022q(true);
                }
            }
        }

        /* renamed from: d */
        public final C19699b m63003d() {
            return this.f57950c;
        }

        /* renamed from: e */
        public final boolean[] m63004e() {
            return this.f57948a;
        }

        /* renamed from: f */
        public final InterfaceC19790i0 m63005f(final int i11) {
            synchronized (this.f57951d) {
                if (this.f57949b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!Intrinsics.areEqual(this.f57950c.m63007b(), this)) {
                    return AbstractC19818x.m64007b();
                }
                if (!this.f57950c.m63012g()) {
                    boolean[] zArr = this.f57948a;
                    Intrinsics.checkNotNull(zArr);
                    zArr[i11] = true;
                }
                try {
                    return new C19705d(this.f57951d.m62982K().mo62321f((File) this.f57950c.m63008c().get(i11)), new Function1<IOException, Unit>() { // from class: okhttp3.internal.cache.DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(IOException iOException) {
                            invoke2(iOException);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull IOException it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            synchronized (this.this$0.f57951d) {
                                this.this$0.m63002c();
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                    });
                } catch (FileNotFoundException unused) {
                    return AbstractC19818x.m64007b();
                }
            }
        }
    }

    /* renamed from: okhttp3.internal.cache.DiskLruCache$a */
    public static final class C19698a {
        public C19698a() {
        }

        public /* synthetic */ C19698a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.internal.cache.DiskLruCache$b */
    public final class C19699b {

        /* renamed from: a */
        public final long[] f57952a;

        /* renamed from: b */
        public final List f57953b;

        /* renamed from: c */
        public final List f57954c;

        /* renamed from: d */
        public boolean f57955d;

        /* renamed from: e */
        public boolean f57956e;

        /* renamed from: f */
        public Editor f57957f;

        /* renamed from: g */
        public int f57958g;

        /* renamed from: h */
        public long f57959h;

        /* renamed from: i */
        public final String f57960i;

        /* renamed from: j */
        public final /* synthetic */ DiskLruCache f57961j;

        /* renamed from: okhttp3.internal.cache.DiskLruCache$b$a */
        /* loaded from: classes6.dex */
        public static final class a extends AbstractC19807n {

            /* renamed from: b */
            public boolean f57962b;

            /* renamed from: d */
            public final /* synthetic */ InterfaceC19802k0 f57964d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC19802k0 interfaceC19802k0, InterfaceC19802k0 interfaceC19802k02) {
                super(interfaceC19802k02);
                this.f57964d = interfaceC19802k0;
            }

            @Override // okio.AbstractC19807n, okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.f57962b) {
                    return;
                }
                this.f57962b = true;
                synchronized (C19699b.this.f57961j) {
                    try {
                        C19699b.this.m63019n(r1.m63011f() - 1);
                        if (C19699b.this.m63011f() == 0 && C19699b.this.m63014i()) {
                            C19699b c19699b = C19699b.this;
                            c19699b.f57961j.m62996t0(c19699b);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public C19699b(DiskLruCache diskLruCache, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f57961j = diskLruCache;
            this.f57960i = key;
            this.f57952a = new long[diskLruCache.m62983N()];
            this.f57953b = new ArrayList();
            this.f57954c = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            int iM62983N = diskLruCache.m62983N();
            for (int i11 = 0; i11 < iM62983N; i11++) {
                sb2.append(i11);
                this.f57953b.add(new File(diskLruCache.m62981I(), sb2.toString()));
                sb2.append(".tmp");
                this.f57954c.add(new File(diskLruCache.m62981I(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        /* renamed from: a */
        public final List m63006a() {
            return this.f57953b;
        }

        /* renamed from: b */
        public final Editor m63007b() {
            return this.f57957f;
        }

        /* renamed from: c */
        public final List m63008c() {
            return this.f57954c;
        }

        /* renamed from: d */
        public final String m63009d() {
            return this.f57960i;
        }

        /* renamed from: e */
        public final long[] m63010e() {
            return this.f57952a;
        }

        /* renamed from: f */
        public final int m63011f() {
            return this.f57958g;
        }

        /* renamed from: g */
        public final boolean m63012g() {
            return this.f57955d;
        }

        /* renamed from: h */
        public final long m63013h() {
            return this.f57959h;
        }

        /* renamed from: i */
        public final boolean m63014i() {
            return this.f57956e;
        }

        /* renamed from: j */
        public final Void m63015j(List list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        /* renamed from: k */
        public final InterfaceC19802k0 m63016k(int i11) {
            InterfaceC19802k0 interfaceC19802k0Mo62320e = this.f57961j.m62982K().mo62320e((File) this.f57953b.get(i11));
            if (this.f57961j.f57936j) {
                return interfaceC19802k0Mo62320e;
            }
            this.f57958g++;
            return new a(interfaceC19802k0Mo62320e, interfaceC19802k0Mo62320e);
        }

        /* renamed from: l */
        public final void m63017l(Editor editor) {
            this.f57957f = editor;
        }

        /* renamed from: m */
        public final void m63018m(List strings) throws IOException {
            Intrinsics.checkNotNullParameter(strings, "strings");
            if (strings.size() != this.f57961j.m62983N()) {
                m63015j(strings);
                throw new KotlinNothingValueException();
            }
            try {
                int size = strings.size();
                for (int i11 = 0; i11 < size; i11++) {
                    this.f57952a[i11] = Long.parseLong((String) strings.get(i11));
                }
            } catch (NumberFormatException unused) {
                m63015j(strings);
                throw new KotlinNothingValueException();
            }
        }

        /* renamed from: n */
        public final void m63019n(int i11) {
            this.f57958g = i11;
        }

        /* renamed from: o */
        public final void m63020o(boolean z11) {
            this.f57955d = z11;
        }

        /* renamed from: p */
        public final void m63021p(long j11) {
            this.f57959h = j11;
        }

        /* renamed from: q */
        public final void m63022q(boolean z11) {
            this.f57956e = z11;
        }

        /* renamed from: r */
        public final C19700c m63023r() throws IOException {
            DiskLruCache diskLruCache = this.f57961j;
            if (AbstractC15098b.f44682h && !Thread.holdsLock(diskLruCache)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                sb2.append(" MUST hold lock on ");
                sb2.append(diskLruCache);
                throw new AssertionError(sb2.toString());
            }
            if (!this.f57955d) {
                return null;
            }
            if (!this.f57961j.f57936j && (this.f57957f != null || this.f57956e)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f57952a.clone();
            try {
                int iM62983N = this.f57961j.m62983N();
                for (int i11 = 0; i11 < iM62983N; i11++) {
                    arrayList.add(m63016k(i11));
                }
                return new C19700c(this.f57961j, this.f57960i, this.f57959h, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC15098b.m52762j((InterfaceC19802k0) it.next());
                }
                try {
                    this.f57961j.m62996t0(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        /* renamed from: s */
        public final void m63024s(InterfaceC19783f writer) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            for (long j11 : this.f57952a) {
                writer.writeByte(32).mo63788J0(j11);
            }
        }
    }

    /* renamed from: okhttp3.internal.cache.DiskLruCache$c */
    public final class C19700c implements Closeable {

        /* renamed from: a */
        public final String f57965a;

        /* renamed from: b */
        public final long f57966b;

        /* renamed from: c */
        public final List f57967c;

        /* renamed from: d */
        public final long[] f57968d;

        /* renamed from: e */
        public final /* synthetic */ DiskLruCache f57969e;

        public C19700c(DiskLruCache diskLruCache, String key, long j11, List sources, long[] lengths) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(lengths, "lengths");
            this.f57969e = diskLruCache;
            this.f57965a = key;
            this.f57966b = j11;
            this.f57967c = sources;
            this.f57968d = lengths;
        }

        /* renamed from: a */
        public final Editor m63025a() {
            return this.f57969e.m62994s(this.f57965a, this.f57966b);
        }

        /* renamed from: b */
        public final InterfaceC19802k0 m63026b(int i11) {
            return (InterfaceC19802k0) this.f57967c.get(i11);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Iterator it = this.f57967c.iterator();
            while (it.hasNext()) {
                AbstractC15098b.m52762j((InterfaceC19802k0) it.next());
            }
        }
    }

    /* renamed from: okhttp3.internal.cache.DiskLruCache$d */
    public static final class C19701d extends AbstractC17485a {
        public C19701d(String str) {
            super(str, false, 2, null);
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() {
            synchronized (DiskLruCache.this) {
                if (!DiskLruCache.this.f57937k || DiskLruCache.this.m62980G()) {
                    return -1L;
                }
                try {
                    DiskLruCache.this.m62998w0();
                } catch (IOException unused) {
                    DiskLruCache.this.f57939m = true;
                }
                try {
                    if (DiskLruCache.this.m62985U()) {
                        DiskLruCache.this.m62993r0();
                        DiskLruCache.this.f57934h = 0;
                    }
                } catch (IOException unused2) {
                    DiskLruCache.this.f57940n = true;
                    DiskLruCache.this.f57932f = AbstractC19818x.m64008c(AbstractC19818x.m64007b());
                }
                return -1L;
            }
        }
    }

    public DiskLruCache(InterfaceC19427a fileSystem, File directory, int i11, int i12, long j11, C17489e taskRunner) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.f57944r = fileSystem;
        this.f57945s = directory;
        this.f57946t = i11;
        this.f57947u = i12;
        this.f57927a = j11;
        this.f57933g = new LinkedHashMap(0, 0.75f, true);
        this.f57942p = taskRunner.m57188i();
        this.f57943q = new C19701d(AbstractC15098b.f44683i + " Cache");
        if (!(j11 > 0)) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (!(i12 > 0)) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f57928b = new File(directory, f57922v);
        this.f57929c = new File(directory, f57923w);
        this.f57930d = new File(directory, f57924x);
    }

    /* renamed from: t */
    public static /* synthetic */ Editor m62978t(DiskLruCache diskLruCache, String str, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = f57915A;
        }
        return diskLruCache.m62994s(str, j11);
    }

    /* renamed from: E */
    public final synchronized C19700c m62979E(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m62984S();
        m62989k();
        m62999x0(key);
        C19699b c19699b = (C19699b) this.f57933g.get(key);
        if (c19699b == null) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(c19699b, "lruEntries[key] ?: return null");
        C19700c c19700cM63023r = c19699b.m63023r();
        if (c19700cM63023r == null) {
            return null;
        }
        this.f57934h++;
        InterfaceC19783f interfaceC19783f = this.f57932f;
        Intrinsics.checkNotNull(interfaceC19783f);
        interfaceC19783f.mo63816f0(f57920F).writeByte(32).mo63816f0(key).writeByte(10);
        if (m62985U()) {
            C17488d.m57166j(this.f57942p, this.f57943q, 0L, 2, null);
        }
        return c19700cM63023r;
    }

    /* renamed from: G */
    public final boolean m62980G() {
        return this.f57938l;
    }

    /* renamed from: I */
    public final File m62981I() {
        return this.f57945s;
    }

    /* renamed from: K */
    public final InterfaceC19427a m62982K() {
        return this.f57944r;
    }

    /* renamed from: N */
    public final int m62983N() {
        return this.f57947u;
    }

    /* renamed from: S */
    public final synchronized void m62984S() {
        try {
            if (AbstractC15098b.f44682h && !Thread.holdsLock(this)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                sb2.append(" MUST hold lock on ");
                sb2.append(this);
                throw new AssertionError(sb2.toString());
            }
            if (this.f57937k) {
                return;
            }
            if (this.f57944r.mo62317b(this.f57930d)) {
                if (this.f57944r.mo62317b(this.f57928b)) {
                    this.f57944r.mo62323h(this.f57930d);
                } else {
                    this.f57944r.mo62322g(this.f57930d, this.f57928b);
                }
            }
            this.f57936j = AbstractC15098b.m52731C(this.f57944r, this.f57930d);
            if (this.f57944r.mo62317b(this.f57928b)) {
                try {
                    m62988i0();
                    m62987d0();
                    this.f57937k = true;
                    return;
                } catch (IOException e11) {
                    C19634h.f57590c.m62712g().m62705k("DiskLruCache " + this.f57945s + " is corrupt: " + e11.getMessage() + ", removing", 5, e11);
                    try {
                        m62991n();
                        this.f57938l = false;
                    } catch (Throwable th2) {
                        this.f57938l = false;
                        throw th2;
                    }
                }
            }
            m62993r0();
            this.f57937k = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: U */
    public final boolean m62985U() {
        int i11 = this.f57934h;
        return i11 >= 2000 && i11 >= this.f57933g.size();
    }

    /* renamed from: c0 */
    public final InterfaceC19783f m62986c0() {
        return AbstractC19818x.m64008c(new C19705d(this.f57944r.mo62318c(this.f57928b), new Function1<IOException, Unit>() { // from class: okhttp3.internal.cache.DiskLruCache$newJournalWriter$faultHidingSink$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IOException iOException) {
                invoke2(iOException);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull IOException it) {
                Intrinsics.checkNotNullParameter(it, "it");
                DiskLruCache diskLruCache = this.this$0;
                if (!AbstractC15098b.f44682h || Thread.holdsLock(diskLruCache)) {
                    this.this$0.f57935i = true;
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                sb2.append(" MUST hold lock on ");
                sb2.append(diskLruCache);
                throw new AssertionError(sb2.toString());
            }
        }));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        Editor editorM63007b;
        try {
            if (this.f57937k && !this.f57938l) {
                Collection collectionValues = this.f57933g.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "lruEntries.values");
                Object[] array = collectionValues.toArray(new C19699b[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                for (C19699b c19699b : (C19699b[]) array) {
                    if (c19699b.m63007b() != null && (editorM63007b = c19699b.m63007b()) != null) {
                        editorM63007b.m63002c();
                    }
                }
                m62998w0();
                InterfaceC19783f interfaceC19783f = this.f57932f;
                Intrinsics.checkNotNull(interfaceC19783f);
                interfaceC19783f.close();
                this.f57932f = null;
                this.f57938l = true;
                return;
            }
            this.f57938l = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d0 */
    public final void m62987d0() {
        this.f57944r.mo62323h(this.f57929c);
        Iterator it = this.f57933g.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            C19699b c19699b = (C19699b) next;
            int i11 = 0;
            if (c19699b.m63007b() == null) {
                int i12 = this.f57947u;
                while (i11 < i12) {
                    this.f57931e += c19699b.m63010e()[i11];
                    i11++;
                }
            } else {
                c19699b.m63017l(null);
                int i13 = this.f57947u;
                while (i11 < i13) {
                    this.f57944r.mo62323h((File) c19699b.m63006a().get(i11));
                    this.f57944r.mo62323h((File) c19699b.m63008c().get(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f57937k) {
            m62989k();
            m62998w0();
            InterfaceC19783f interfaceC19783f = this.f57932f;
            Intrinsics.checkNotNull(interfaceC19783f);
            interfaceC19783f.flush();
        }
    }

    /* renamed from: i0 */
    public final void m62988i0() {
        InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(this.f57944r.mo62320e(this.f57928b));
        try {
            String strMo63839y0 = interfaceC19785gM64009d.mo63839y0();
            String strMo63839y02 = interfaceC19785gM64009d.mo63839y0();
            String strMo63839y03 = interfaceC19785gM64009d.mo63839y0();
            String strMo63839y04 = interfaceC19785gM64009d.mo63839y0();
            String strMo63839y05 = interfaceC19785gM64009d.mo63839y0();
            if (!Intrinsics.areEqual(f57925y, strMo63839y0) || !Intrinsics.areEqual(f57926z, strMo63839y02) || !Intrinsics.areEqual(String.valueOf(this.f57946t), strMo63839y03) || !Intrinsics.areEqual(String.valueOf(this.f57947u), strMo63839y04) || strMo63839y05.length() > 0) {
                throw new IOException("unexpected journal header: [" + strMo63839y0 + AVFSCacheConstants.COMMA_SEP + strMo63839y02 + AVFSCacheConstants.COMMA_SEP + strMo63839y04 + AVFSCacheConstants.COMMA_SEP + strMo63839y05 + ']');
            }
            int i11 = 0;
            while (true) {
                try {
                    m62992q0(interfaceC19785gM64009d.mo63839y0());
                    i11++;
                } catch (EOFException unused) {
                    this.f57934h = i11 - this.f57933g.size();
                    if (interfaceC19785gM64009d.mo63811c1()) {
                        this.f57932f = m62986c0();
                    } else {
                        m62993r0();
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(interfaceC19785gM64009d, null);
                    return;
                }
            }
        } finally {
        }
    }

    /* renamed from: k */
    public final synchronized void m62989k() {
        if (this.f57938l) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: m */
    public final synchronized void m62990m(Editor editor, boolean z11) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        C19699b c19699bM63003d = editor.m63003d();
        if (!Intrinsics.areEqual(c19699bM63003d.m63007b(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z11 && !c19699bM63003d.m63012g()) {
            int i11 = this.f57947u;
            for (int i12 = 0; i12 < i11; i12++) {
                boolean[] zArrM63004e = editor.m63004e();
                Intrinsics.checkNotNull(zArrM63004e);
                if (!zArrM63004e[i12]) {
                    editor.m63000a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i12);
                }
                if (!this.f57944r.mo62317b((File) c19699bM63003d.m63008c().get(i12))) {
                    editor.m63000a();
                    return;
                }
            }
        }
        int i13 = this.f57947u;
        for (int i14 = 0; i14 < i13; i14++) {
            File file = (File) c19699bM63003d.m63008c().get(i14);
            if (!z11 || c19699bM63003d.m63014i()) {
                this.f57944r.mo62323h(file);
            } else if (this.f57944r.mo62317b(file)) {
                File file2 = (File) c19699bM63003d.m63006a().get(i14);
                this.f57944r.mo62322g(file, file2);
                long j11 = c19699bM63003d.m63010e()[i14];
                long jMo62319d = this.f57944r.mo62319d(file2);
                c19699bM63003d.m63010e()[i14] = jMo62319d;
                this.f57931e = (this.f57931e - j11) + jMo62319d;
            }
        }
        c19699bM63003d.m63017l(null);
        if (c19699bM63003d.m63014i()) {
            m62996t0(c19699bM63003d);
            return;
        }
        this.f57934h++;
        InterfaceC19783f interfaceC19783f = this.f57932f;
        Intrinsics.checkNotNull(interfaceC19783f);
        if (c19699bM63003d.m63012g() || z11) {
            c19699bM63003d.m63020o(true);
            interfaceC19783f.mo63816f0(f57917C).writeByte(32);
            interfaceC19783f.mo63816f0(c19699bM63003d.m63009d());
            c19699bM63003d.m63024s(interfaceC19783f);
            interfaceC19783f.writeByte(10);
            if (z11) {
                long j12 = this.f57941o;
                this.f57941o = 1 + j12;
                c19699bM63003d.m63021p(j12);
            }
        } else {
            this.f57933g.remove(c19699bM63003d.m63009d());
            interfaceC19783f.mo63816f0(f57919E).writeByte(32);
            interfaceC19783f.mo63816f0(c19699bM63003d.m63009d());
            interfaceC19783f.writeByte(10);
        }
        interfaceC19783f.flush();
        if (this.f57931e > this.f57927a || m62985U()) {
            C17488d.m57166j(this.f57942p, this.f57943q, 0L, 2, null);
        }
    }

    /* renamed from: n */
    public final void m62991n() {
        close();
        this.f57944r.mo62316a(this.f57945s);
    }

    /* renamed from: q0 */
    public final void m62992q0(String str) throws IOException {
        String strSubstring;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i11 = iIndexOf$default + 1;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, ' ', i11, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
            String str2 = f57919E;
            if (iIndexOf$default == str2.length() && StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                this.f57933g.remove(strSubstring);
                return;
            }
        } else {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(i11, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        C19699b c19699b = (C19699b) this.f57933g.get(strSubstring);
        if (c19699b == null) {
            c19699b = new C19699b(this, strSubstring);
            this.f57933g.put(strSubstring, c19699b);
        }
        if (iIndexOf$default2 != -1) {
            String str3 = f57917C;
            if (iIndexOf$default == str3.length() && StringsKt.startsWith$default(str, str3, false, 2, (Object) null)) {
                int i12 = iIndexOf$default2 + 1;
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring2 = str.substring(i12);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                List listSplit$default = StringsKt.split$default((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
                c19699b.m63020o(true);
                c19699b.m63017l(null);
                c19699b.m63018m(listSplit$default);
                return;
            }
        }
        if (iIndexOf$default2 == -1) {
            String str4 = f57918D;
            if (iIndexOf$default == str4.length() && StringsKt.startsWith$default(str, str4, false, 2, (Object) null)) {
                c19699b.m63017l(new Editor(this, c19699b));
                return;
            }
        }
        if (iIndexOf$default2 == -1) {
            String str5 = f57920F;
            if (iIndexOf$default == str5.length() && StringsKt.startsWith$default(str, str5, false, 2, (Object) null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: r0 */
    public final synchronized void m62993r0() {
        try {
            InterfaceC19783f interfaceC19783f = this.f57932f;
            if (interfaceC19783f != null) {
                interfaceC19783f.close();
            }
            InterfaceC19783f interfaceC19783fM64008c = AbstractC19818x.m64008c(this.f57944r.mo62321f(this.f57929c));
            try {
                interfaceC19783fM64008c.mo63816f0(f57925y).writeByte(10);
                interfaceC19783fM64008c.mo63816f0(f57926z).writeByte(10);
                interfaceC19783fM64008c.mo63788J0(this.f57946t).writeByte(10);
                interfaceC19783fM64008c.mo63788J0(this.f57947u).writeByte(10);
                interfaceC19783fM64008c.writeByte(10);
                for (C19699b c19699b : this.f57933g.values()) {
                    if (c19699b.m63007b() != null) {
                        interfaceC19783fM64008c.mo63816f0(f57918D).writeByte(32);
                        interfaceC19783fM64008c.mo63816f0(c19699b.m63009d());
                        interfaceC19783fM64008c.writeByte(10);
                    } else {
                        interfaceC19783fM64008c.mo63816f0(f57917C).writeByte(32);
                        interfaceC19783fM64008c.mo63816f0(c19699b.m63009d());
                        c19699b.m63024s(interfaceC19783fM64008c);
                        interfaceC19783fM64008c.writeByte(10);
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(interfaceC19783fM64008c, null);
                if (this.f57944r.mo62317b(this.f57928b)) {
                    this.f57944r.mo62322g(this.f57928b, this.f57930d);
                }
                this.f57944r.mo62322g(this.f57929c, this.f57928b);
                this.f57944r.mo62323h(this.f57930d);
                this.f57932f = m62986c0();
                this.f57935i = false;
                this.f57940n = false;
            } finally {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: s */
    public final synchronized Editor m62994s(String key, long j11) {
        Intrinsics.checkNotNullParameter(key, "key");
        m62984S();
        m62989k();
        m62999x0(key);
        C19699b c19699b = (C19699b) this.f57933g.get(key);
        if (j11 != f57915A && (c19699b == null || c19699b.m63013h() != j11)) {
            return null;
        }
        if ((c19699b != null ? c19699b.m63007b() : null) != null) {
            return null;
        }
        if (c19699b != null && c19699b.m63011f() != 0) {
            return null;
        }
        if (!this.f57939m && !this.f57940n) {
            InterfaceC19783f interfaceC19783f = this.f57932f;
            Intrinsics.checkNotNull(interfaceC19783f);
            interfaceC19783f.mo63816f0(f57918D).writeByte(32).mo63816f0(key).writeByte(10);
            interfaceC19783f.flush();
            if (this.f57935i) {
                return null;
            }
            if (c19699b == null) {
                c19699b = new C19699b(this, key);
                this.f57933g.put(key, c19699b);
            }
            Editor editor = new Editor(this, c19699b);
            c19699b.m63017l(editor);
            return editor;
        }
        C17488d.m57166j(this.f57942p, this.f57943q, 0L, 2, null);
        return null;
    }

    /* renamed from: s0 */
    public final synchronized boolean m62995s0(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m62984S();
        m62989k();
        m62999x0(key);
        C19699b c19699b = (C19699b) this.f57933g.get(key);
        if (c19699b == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(c19699b, "lruEntries[key] ?: return false");
        boolean zM62996t0 = m62996t0(c19699b);
        if (zM62996t0 && this.f57931e <= this.f57927a) {
            this.f57939m = false;
        }
        return zM62996t0;
    }

    /* renamed from: t0 */
    public final boolean m62996t0(C19699b entry) {
        InterfaceC19783f interfaceC19783f;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.f57936j) {
            if (entry.m63011f() > 0 && (interfaceC19783f = this.f57932f) != null) {
                interfaceC19783f.mo63816f0(f57918D);
                interfaceC19783f.writeByte(32);
                interfaceC19783f.mo63816f0(entry.m63009d());
                interfaceC19783f.writeByte(10);
                interfaceC19783f.flush();
            }
            if (entry.m63011f() > 0 || entry.m63007b() != null) {
                entry.m63022q(true);
                return true;
            }
        }
        Editor editorM63007b = entry.m63007b();
        if (editorM63007b != null) {
            editorM63007b.m63002c();
        }
        int i11 = this.f57947u;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f57944r.mo62323h((File) entry.m63006a().get(i12));
            this.f57931e -= entry.m63010e()[i12];
            entry.m63010e()[i12] = 0;
        }
        this.f57934h++;
        InterfaceC19783f interfaceC19783f2 = this.f57932f;
        if (interfaceC19783f2 != null) {
            interfaceC19783f2.mo63816f0(f57919E);
            interfaceC19783f2.writeByte(32);
            interfaceC19783f2.mo63816f0(entry.m63009d());
            interfaceC19783f2.writeByte(10);
        }
        this.f57933g.remove(entry.m63009d());
        if (m62985U()) {
            C17488d.m57166j(this.f57942p, this.f57943q, 0L, 2, null);
        }
        return true;
    }

    /* renamed from: v0 */
    public final boolean m62997v0() {
        for (C19699b toEvict : this.f57933g.values()) {
            if (!toEvict.m63014i()) {
                Intrinsics.checkNotNullExpressionValue(toEvict, "toEvict");
                m62996t0(toEvict);
                return true;
            }
        }
        return false;
    }

    /* renamed from: w0 */
    public final void m62998w0() {
        while (this.f57931e > this.f57927a) {
            if (!m62997v0()) {
                return;
            }
        }
        this.f57939m = false;
    }

    /* renamed from: x0 */
    public final void m62999x0(String str) {
        if (f57916B.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + Typography.quote).toString());
    }
}
