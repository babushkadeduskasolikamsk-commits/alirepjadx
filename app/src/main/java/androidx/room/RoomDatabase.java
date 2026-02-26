package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.room.driver.C2667a;
import androidx.room.support.AutoCloser;
import androidx.room.support.AutoClosingRoomOpenHelper;
import androidx.room.support.C2726l;
import androidx.room.support.C2727m;
import androidx.room.support.C2728n;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.AbstractC2748f;
import androidx.room.util.AbstractC2749g;
import androidx.sqlite.p023db.framework.C2801i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.AbstractC18453o1;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import p008a4.AbstractC0109b;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3284c;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;
import p050c4.InterfaceC3597g;
import p050c4.InterfaceC3598h;
import p315j$.util.Objects;
import p596s0.C21329a;
import p803z3.C23315a;

/* loaded from: classes.dex */
public abstract class RoomDatabase {

    /* renamed from: o */
    public static final C2630c f9610o = new C2630c(null);

    /* renamed from: a */
    public volatile InterfaceC3594d f9611a;

    /* renamed from: b */
    public InterfaceC18448n0 f9612b;

    /* renamed from: c */
    public CoroutineContext f9613c;

    /* renamed from: d */
    public Executor f9614d;

    /* renamed from: e */
    public Executor f9615e;

    /* renamed from: f */
    public C2732t f9616f;

    /* renamed from: g */
    public InvalidationTracker f9617g;

    /* renamed from: i */
    public boolean f9619i;

    /* renamed from: j */
    public List f9620j;

    /* renamed from: k */
    public AutoCloser f9621k;

    /* renamed from: h */
    public final C23315a f9618h = new C23315a(new RoomDatabase$closeBarrier$1(this));

    /* renamed from: l */
    public final ThreadLocal f9622l = new ThreadLocal();

    /* renamed from: m */
    public final Map f9623m = new LinkedHashMap();

    /* renamed from: n */
    public boolean f9624n = true;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000b"}, m57991d2 = {"Landroidx/room/RoomDatabase$JournalMode;", "", "<init>", "(Ljava/lang/String;I)V", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "resolve", "context", "Landroid/content/Context;", "resolve$room_runtime_release", "room-runtime_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class JournalMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ JournalMode[] $VALUES;
        public static final JournalMode AUTOMATIC = new JournalMode("AUTOMATIC", 0);
        public static final JournalMode TRUNCATE = new JournalMode("TRUNCATE", 1);
        public static final JournalMode WRITE_AHEAD_LOGGING = new JournalMode("WRITE_AHEAD_LOGGING", 2);

        private static final /* synthetic */ JournalMode[] $values() {
            return new JournalMode[]{AUTOMATIC, TRUNCATE, WRITE_AHEAD_LOGGING};
        }

        static {
            JournalMode[] journalModeArr$values = $values();
            $VALUES = journalModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(journalModeArr$values);
        }

        private JournalMode(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<JournalMode> getEntries() {
            return $ENTRIES;
        }

        public static JournalMode valueOf(String str) {
            return (JournalMode) Enum.valueOf(JournalMode.class, str);
        }

        public static JournalMode[] values() {
            return (JournalMode[]) $VALUES.clone();
        }

        @NotNull
        public final JournalMode resolve$room_runtime_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* renamed from: androidx.room.RoomDatabase$a */
    public static class C2628a {

        /* renamed from: A */
        public boolean f9625A;

        /* renamed from: a */
        public final KClass f9626a;

        /* renamed from: b */
        public final Context f9627b;

        /* renamed from: c */
        public final String f9628c;

        /* renamed from: d */
        public final Function0 f9629d;

        /* renamed from: e */
        public final List f9630e;

        /* renamed from: f */
        public final List f9631f;

        /* renamed from: g */
        public Executor f9632g;

        /* renamed from: h */
        public Executor f9633h;

        /* renamed from: i */
        public InterfaceC3595e.c f9634i;

        /* renamed from: j */
        public boolean f9635j;

        /* renamed from: k */
        public JournalMode f9636k;

        /* renamed from: l */
        public Intent f9637l;

        /* renamed from: m */
        public long f9638m;

        /* renamed from: n */
        public TimeUnit f9639n;

        /* renamed from: o */
        public final C2631d f9640o;

        /* renamed from: p */
        public Set f9641p;

        /* renamed from: q */
        public final Set f9642q;

        /* renamed from: r */
        public final List f9643r;

        /* renamed from: s */
        public boolean f9644s;

        /* renamed from: t */
        public boolean f9645t;

        /* renamed from: u */
        public boolean f9646u;

        /* renamed from: v */
        public String f9647v;

        /* renamed from: w */
        public File f9648w;

        /* renamed from: x */
        public Callable f9649x;

        /* renamed from: y */
        public InterfaceC3284c f9650y;

        /* renamed from: z */
        public CoroutineContext f9651z;

        public C2628a(Context context, Class klass, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(klass, "klass");
            this.f9630e = new ArrayList();
            this.f9631f = new ArrayList();
            this.f9636k = JournalMode.AUTOMATIC;
            this.f9638m = -1L;
            this.f9640o = new C2631d();
            this.f9641p = new LinkedHashSet();
            this.f9642q = new LinkedHashSet();
            this.f9643r = new ArrayList();
            this.f9644s = true;
            this.f9625A = true;
            this.f9626a = JvmClassMappingKt.getKotlinClass(klass);
            this.f9627b = context;
            this.f9628c = str;
            this.f9629d = null;
        }

        /* renamed from: a */
        public C2628a m12650a(AbstractC2629b callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f9630e.add(callback);
            return this;
        }

        /* renamed from: b */
        public C2628a m12651b(AbstractC0109b... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (AbstractC0109b abstractC0109b : migrations) {
                this.f9642q.add(Integer.valueOf(abstractC0109b.f208a));
                this.f9642q.add(Integer.valueOf(abstractC0109b.f209b));
            }
            this.f9640o.m12665b((AbstractC0109b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        /* renamed from: c */
        public C2628a m12652c() {
            this.f9635j = true;
            return this;
        }

        /* renamed from: d */
        public RoomDatabase m12653d() {
            InterfaceC3595e.c c2728n;
            InterfaceC3595e.c cVar;
            RoomDatabase roomDatabase;
            Executor executor = this.f9632g;
            if (executor == null && this.f9633h == null) {
                Executor executorM68548d = C21329a.m68548d();
                this.f9633h = executorM68548d;
                this.f9632g = executorM68548d;
            } else if (executor != null && this.f9633h == null) {
                this.f9633h = executor;
            } else if (executor == null) {
                this.f9632g = this.f9633h;
            }
            AbstractC2644a0.m12758c(this.f9642q, this.f9641p);
            InterfaceC3284c interfaceC3284c = this.f9650y;
            if (interfaceC3284c == null && this.f9634i == null) {
                c2728n = new C2801i();
            } else if (interfaceC3284c == null) {
                c2728n = this.f9634i;
            } else {
                if (this.f9634i != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                c2728n = null;
            }
            boolean z11 = this.f9638m > 0;
            boolean z12 = (this.f9647v == null && this.f9648w == null && this.f9649x == null) ? false : true;
            if (c2728n != null) {
                if (z11) {
                    if (this.f9628c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j11 = this.f9638m;
                    TimeUnit timeUnit = this.f9639n;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    c2728n = new C2726l(c2728n, new AutoCloser(j11, timeUnit, null, 4, null));
                }
                if (z12) {
                    if (this.f9628c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.f9647v;
                    int i11 = str == null ? 0 : 1;
                    File file = this.f9648w;
                    int i12 = file == null ? 0 : 1;
                    Callable callable = this.f9649x;
                    if (i11 + i12 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    c2728n = new C2728n(str, file, callable, c2728n);
                }
                cVar = c2728n;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z11) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z12) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.f9627b;
            String str2 = this.f9628c;
            C2631d c2631d = this.f9640o;
            List list = this.f9630e;
            boolean z13 = this.f9635j;
            JournalMode journalModeResolve$room_runtime_release = this.f9636k.resolve$room_runtime_release(context);
            Executor executor2 = this.f9632g;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.f9633h;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2663d c2663d = new C2663d(context, str2, cVar, c2631d, list, z13, journalModeResolve$room_runtime_release, executor2, executor3, this.f9637l, this.f9644s, this.f9645t, this.f9641p, this.f9647v, this.f9648w, this.f9649x, null, this.f9631f, this.f9643r, this.f9646u, this.f9650y, this.f9651z);
            c2663d.m12833f(this.f9625A);
            Function0 function0 = this.f9629d;
            if (function0 == null || (roomDatabase = (RoomDatabase) function0.invoke()) == null) {
                roomDatabase = (RoomDatabase) AbstractC2748f.m13032b(JvmClassMappingKt.getJavaClass(this.f9626a), null, 2, null);
            }
            roomDatabase.m12621N(c2663d);
            return roomDatabase;
        }

        /* renamed from: e */
        public C2628a m12654e() {
            this.f9644s = false;
            this.f9645t = true;
            return this;
        }

        /* renamed from: f */
        public C2628a m12655f(int... startVersions) {
            Intrinsics.checkNotNullParameter(startVersions, "startVersions");
            for (int i11 : startVersions) {
                this.f9641p.add(Integer.valueOf(i11));
            }
            return this;
        }

        /* renamed from: g */
        public C2628a m12656g(InterfaceC3595e.c cVar) {
            this.f9634i = cVar;
            return this;
        }

        /* renamed from: h */
        public C2628a m12657h(Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (this.f9651z != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.f9632g = executor;
            return this;
        }
    }

    /* renamed from: androidx.room.RoomDatabase$b */
    public static abstract class AbstractC2629b {
        /* renamed from: a */
        public void m12658a(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof C2667a) {
                m12659b(((C2667a) connection).m12836a());
            }
        }

        /* renamed from: b */
        public void m12659b(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* renamed from: c */
        public void m12660c(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof C2667a) {
                m12661d(((C2667a) connection).m12836a());
            }
        }

        /* renamed from: d */
        public void m12661d(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* renamed from: e */
        public void m12662e(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof C2667a) {
                mo12663f(((C2667a) connection).m12836a());
            }
        }

        /* renamed from: f */
        public void mo12663f(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }
    }

    /* renamed from: androidx.room.RoomDatabase$c */
    public static final class C2630c {
        public /* synthetic */ C2630c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2630c() {
        }
    }

    /* renamed from: androidx.room.RoomDatabase$d */
    public static class C2631d {

        /* renamed from: a */
        public final Map f9652a = new LinkedHashMap();

        /* renamed from: a */
        public final void m12664a(AbstractC0109b migration) {
            Intrinsics.checkNotNullParameter(migration, "migration");
            int i11 = migration.f208a;
            int i12 = migration.f209b;
            Map map = this.f9652a;
            Integer numValueOf = Integer.valueOf(i11);
            Object treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i12))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i12)));
                migration.toString();
            }
            treeMap2.put(Integer.valueOf(i12), migration);
        }

        /* renamed from: b */
        public void m12665b(AbstractC0109b... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (AbstractC0109b abstractC0109b : migrations) {
                m12664a(abstractC0109b);
            }
        }

        /* renamed from: c */
        public final boolean m12666c(int i11, int i12) {
            return AbstractC2749g.m13033a(this, i11, i12);
        }

        /* renamed from: d */
        public List m12667d(int i11, int i12) {
            return AbstractC2749g.m13034b(this, i11, i12);
        }

        /* renamed from: e */
        public Map m12668e() {
            return this.f9652a;
        }

        /* renamed from: f */
        public final Pair m12669f(int i11) {
            TreeMap treeMap = (TreeMap) this.f9652a.get(Integer.valueOf(i11));
            if (treeMap == null) {
                return null;
            }
            return TuplesKt.m57998to(treeMap, treeMap.descendingKeySet());
        }

        /* renamed from: g */
        public final Pair m12670g(int i11) {
            TreeMap treeMap = (TreeMap) this.f9652a.get(Integer.valueOf(i11));
            if (treeMap == null) {
                return null;
            }
            return TuplesKt.m57998to(treeMap, treeMap.keySet());
        }
    }

    /* renamed from: androidx.room.RoomDatabase$e */
    public static abstract class AbstractC2632e {
    }

    /* renamed from: androidx.room.RoomDatabase$f */
    /* loaded from: classes3.dex */
    public interface InterfaceC2633f {
    }

    /* renamed from: Z */
    public static final Unit m12594Z(Runnable runnable) {
        runnable.run();
        return Unit.INSTANCE;
    }

    /* renamed from: a0 */
    public static final Object m12596a0(Callable callable) {
        return callable.call();
    }

    /* renamed from: b0 */
    public static final Object m12598b0(Function0 function0, InterfaceC3283b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return function0.invoke();
    }

    /* renamed from: m */
    public static final Unit m12605m(RoomDatabase roomDatabase, InterfaceC3594d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        roomDatabase.m12622O();
        return Unit.INSTANCE;
    }

    /* renamed from: p */
    public static final InterfaceC3595e m12606p(RoomDatabase roomDatabase, C2663d config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return roomDatabase.mo12644t(config);
    }

    /* renamed from: v */
    public static final Unit m12607v(RoomDatabase roomDatabase, InterfaceC3594d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        roomDatabase.m12623P();
        return Unit.INSTANCE;
    }

    /* renamed from: A */
    public InterfaceC3595e m12608A() {
        C2732t c2732t = this.f9616f;
        if (c2732t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            c2732t = null;
        }
        InterfaceC3595e interfaceC3595eM12997G = c2732t.m12997G();
        if (interfaceC3595eM12997G != null) {
            return interfaceC3595eM12997G;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    /* renamed from: B */
    public final CoroutineContext m12609B() {
        InterfaceC18448n0 interfaceC18448n0 = this.f9612b;
        if (interfaceC18448n0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            interfaceC18448n0 = null;
        }
        return interfaceC18448n0.getCoroutineContext();
    }

    /* renamed from: C */
    public Set mo12610C() {
        Set setMo12611D = mo12611D();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setMo12611D, 10));
        Iterator it = setMo12611D.iterator();
        while (it.hasNext()) {
            arrayList.add(JvmClassMappingKt.getKotlinClass((Class) it.next()));
        }
        return CollectionsKt.toSet(arrayList);
    }

    /* renamed from: D */
    public Set mo12611D() {
        return SetsKt.emptySet();
    }

    /* renamed from: E */
    public Map mo12612E() {
        Set<Map.Entry> setEntrySet = mo12614G().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            KClass kotlinClass = JvmClassMappingKt.getKotlinClass(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(JvmClassMappingKt.getKotlinClass((Class) it.next()));
            }
            Pair pairM57998to = TuplesKt.m57998to(kotlinClass, arrayList);
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return linkedHashMap;
    }

    /* renamed from: F */
    public final Map m12613F() {
        return mo12612E();
    }

    /* renamed from: G */
    public Map mo12614G() {
        return MapsKt.emptyMap();
    }

    /* renamed from: H */
    public final ThreadLocal m12615H() {
        return this.f9622l;
    }

    /* renamed from: I */
    public final CoroutineContext m12616I() {
        CoroutineContext coroutineContext = this.f9613c;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transactionContext");
        return null;
    }

    /* renamed from: J */
    public Executor m12617J() {
        Executor executor = this.f9615e;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
        return null;
    }

    /* renamed from: K */
    public final boolean m12618K() {
        return this.f9624n;
    }

    /* renamed from: L */
    public final boolean m12619L() {
        C2732t c2732t = this.f9616f;
        if (c2732t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            c2732t = null;
        }
        return c2732t.m12997G() != null;
    }

    /* renamed from: M */
    public boolean m12620M() {
        return m12627T() && m12608A().mo12932o1().mo12948H1();
    }

    /* renamed from: N */
    public void m12621N(C2663d configuration) {
        CoroutineContext coroutineContextMo10269D0;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f9624n = configuration.m12831d();
        this.f9616f = m12641q(configuration);
        this.f9617g = mo12642r();
        AbstractC2644a0.m12757b(this, configuration);
        AbstractC2644a0.m12759d(this, configuration);
        CoroutineContext coroutineContext = configuration.f9770u;
        InterfaceC18448n0 interfaceC18448n0 = null;
        if (coroutineContext != null) {
            CoroutineContext.Element element = coroutineContext.get(ContinuationInterceptor.INSTANCE);
            Intrinsics.checkNotNull(element, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            AbstractC18385i0 abstractC18385i0 = (AbstractC18385i0) element;
            Executor executorM59189a = AbstractC18453o1.m59189a(abstractC18385i0);
            this.f9614d = executorM59189a;
            if (executorM59189a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executorM59189a = null;
            }
            this.f9615e = new ExecutorC2684k0(executorM59189a);
            this.f9612b = AbstractC18452o0.m59180a(configuration.f9770u.plus(AbstractC18450n2.m59143a((InterfaceC18512v1) configuration.f9770u.get(InterfaceC18512v1.f53781m0))));
            if (m12619L()) {
                InterfaceC18448n0 interfaceC18448n02 = this.f9612b;
                if (interfaceC18448n02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                    interfaceC18448n02 = null;
                }
                coroutineContextMo10269D0 = interfaceC18448n02.getCoroutineContext().plus(abstractC18385i0.m58953s0(1));
            } else {
                InterfaceC18448n0 interfaceC18448n03 = this.f9612b;
                if (interfaceC18448n03 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                    interfaceC18448n03 = null;
                }
                coroutineContextMo10269D0 = interfaceC18448n03.getCoroutineContext();
            }
            this.f9613c = coroutineContextMo10269D0;
        } else {
            this.f9614d = configuration.f9757h;
            this.f9615e = new ExecutorC2684k0(configuration.f9758i);
            Executor executor = this.f9614d;
            if (executor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executor = null;
            }
            InterfaceC18448n0 interfaceC18448n0M59180a = AbstractC18452o0.m59180a(AbstractC18453o1.m59190b(executor).plus(AbstractC18450n2.m59144b(null, 1, null)));
            this.f9612b = interfaceC18448n0M59180a;
            if (interfaceC18448n0M59180a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                interfaceC18448n0M59180a = null;
            }
            CoroutineContext coroutineContextMo10269D02 = interfaceC18448n0M59180a.getCoroutineContext();
            Executor executor2 = this.f9615e;
            if (executor2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
                executor2 = null;
            }
            this.f9613c = coroutineContextMo10269D02.plus(AbstractC18453o1.m59190b(executor2));
        }
        this.f9619i = configuration.f9755f;
        C2732t c2732t = this.f9616f;
        if (c2732t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            c2732t = null;
        }
        InterfaceC3595e interfaceC3595eM12997G = c2732t.m12997G();
        if (interfaceC3595eM12997G != null) {
            while (!(interfaceC3595eM12997G instanceof C2727m)) {
                if (!(interfaceC3595eM12997G instanceof InterfaceC2671e)) {
                    interfaceC3595eM12997G = null;
                    break;
                }
                interfaceC3595eM12997G = ((InterfaceC2671e) interfaceC3595eM12997G).getDelegate();
            }
        } else {
            interfaceC3595eM12997G = null;
            break;
        }
        C2727m c2727m = (C2727m) interfaceC3595eM12997G;
        if (c2727m != null) {
            c2727m.m12987c(configuration);
        }
        C2732t c2732t2 = this.f9616f;
        if (c2732t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            c2732t2 = null;
        }
        InterfaceC3595e interfaceC3595eM12997G2 = c2732t2.m12997G();
        if (interfaceC3595eM12997G2 != null) {
            while (!(interfaceC3595eM12997G2 instanceof AutoClosingRoomOpenHelper)) {
                if (!(interfaceC3595eM12997G2 instanceof InterfaceC2671e)) {
                    interfaceC3595eM12997G2 = null;
                    break;
                }
                interfaceC3595eM12997G2 = ((InterfaceC2671e) interfaceC3595eM12997G2).getDelegate();
            }
        } else {
            interfaceC3595eM12997G2 = null;
            break;
        }
        AutoClosingRoomOpenHelper autoClosingRoomOpenHelper = (AutoClosingRoomOpenHelper) interfaceC3595eM12997G2;
        if (autoClosingRoomOpenHelper != null) {
            this.f9621k = autoClosingRoomOpenHelper.m12931a();
            AutoCloser autoCloserM12931a = autoClosingRoomOpenHelper.m12931a();
            InterfaceC18448n0 interfaceC18448n04 = this.f9612b;
            if (interfaceC18448n04 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            } else {
                interfaceC18448n0 = interfaceC18448n04;
            }
            autoCloserM12931a.m12927k(interfaceC18448n0);
            m12649z().m12544A(autoClosingRoomOpenHelper.m12931a());
        }
        if (configuration.f9759j != null) {
            if (configuration.f9751b == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            m12649z().m12554p(configuration.f9750a, configuration.f9751b, configuration.f9759j);
        }
    }

    /* renamed from: O */
    public final void m12622O() {
        m12636j();
        InterfaceC3594d interfaceC3594dMo12932o1 = m12608A().mo12932o1();
        if (!interfaceC3594dMo12932o1.mo12948H1()) {
            m12649z().m12547D();
        }
        if (interfaceC3594dMo12932o1.mo12950R1()) {
            interfaceC3594dMo12932o1.mo12956a0();
        } else {
            interfaceC3594dMo12932o1.mo12966v();
        }
    }

    /* renamed from: P */
    public final void m12623P() {
        m12608A().mo12932o1().mo12962k0();
        if (m12620M()) {
            return;
        }
        m12649z().m12560x();
    }

    /* renamed from: Q */
    public final void m12624Q(InterfaceC3283b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        m12649z().m12555q(connection);
    }

    /* renamed from: R */
    public void m12625R(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        m12624Q(new C2667a(db2));
    }

    /* renamed from: S */
    public final boolean m12626S() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: T */
    public final boolean m12627T() {
        C2732t c2732t = this.f9616f;
        if (c2732t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            c2732t = null;
        }
        return c2732t.m13000J();
    }

    /* renamed from: U */
    public final void m12628U() {
        InterfaceC18448n0 interfaceC18448n0 = this.f9612b;
        C2732t c2732t = null;
        if (interfaceC18448n0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            interfaceC18448n0 = null;
        }
        AbstractC18452o0.m59184e(interfaceC18448n0, null, 1, null);
        m12649z().m12545B();
        C2732t c2732t2 = this.f9616f;
        if (c2732t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
        } else {
            c2732t = c2732t2;
        }
        c2732t.m12996F();
    }

    /* renamed from: V */
    public Cursor m12629V(InterfaceC3597g query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        m12636j();
        m12637k();
        return cancellationSignal != null ? m12608A().mo12932o1().mo12967x(query, cancellationSignal) : m12608A().mo12932o1().mo12946C1(query);
    }

    /* renamed from: W */
    public Object m12630W(final Callable body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return m12631X(new Function0() { // from class: androidx.room.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RoomDatabase.m12596a0(body);
            }
        });
    }

    /* renamed from: X */
    public final Object m12631X(final Function0 function0) {
        if (!m12619L()) {
            return AbstractC2744b.m13021d(this, false, true, new Function1() { // from class: androidx.room.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RoomDatabase.m12598b0(function0, (InterfaceC3283b) obj);
                }
            });
        }
        m12638l();
        try {
            Object objInvoke = function0.invoke();
            m12633c0();
            return objInvoke;
        } finally {
            m12645u();
        }
    }

    /* renamed from: Y */
    public void m12632Y(final Runnable body) {
        Intrinsics.checkNotNullParameter(body, "body");
        m12631X(new Function0() { // from class: androidx.room.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RoomDatabase.m12594Z(body);
            }
        });
    }

    /* renamed from: c0 */
    public void m12633c0() {
        m12608A().mo12932o1().mo12954Y();
    }

    /* renamed from: d0 */
    public final Object m12634d0(boolean z11, Function2 function2, Continuation continuation) {
        C2732t c2732t = this.f9616f;
        if (c2732t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            c2732t = null;
        }
        return c2732t.m13001K(z11, function2, continuation);
    }

    /* renamed from: i */
    public final void m12635i(KClass kclass, Object converter) {
        Intrinsics.checkNotNullParameter(kclass, "kclass");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.f9623m.put(kclass, converter);
    }

    /* renamed from: j */
    public void m12636j() {
        if (!this.f9619i && m12626S()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    /* renamed from: k */
    public void m12637k() {
        if (m12619L() && !m12620M() && this.f9622l.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    /* renamed from: l */
    public void m12638l() {
        m12636j();
        AutoCloser autoCloser = this.f9621k;
        if (autoCloser == null) {
            m12622O();
        } else {
            autoCloser.m12924h(new Function1() { // from class: androidx.room.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RoomDatabase.m12605m(this.f9920a, (InterfaceC3594d) obj);
                }
            });
        }
    }

    /* renamed from: n */
    public InterfaceC3598h m12639n(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        m12636j();
        m12637k();
        return m12608A().mo12932o1().mo12953X0(sql);
    }

    /* renamed from: o */
    public List mo12640o(Map autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(autoMigrationSpecs.size()));
        for (Map.Entry entry : autoMigrationSpecs.entrySet()) {
            linkedHashMap.put(JvmClassMappingKt.getJavaClass((KClass) entry.getKey()), entry.getValue());
        }
        return mo12646w(linkedHashMap);
    }

    /* renamed from: q */
    public final C2732t m12641q(C2663d configuration) {
        AbstractC2648c0 abstractC2648c0;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        try {
            InterfaceC2664d0 interfaceC2664d0Mo12643s = mo12643s();
            Intrinsics.checkNotNull(interfaceC2664d0Mo12643s, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            abstractC2648c0 = (AbstractC2648c0) interfaceC2664d0Mo12643s;
        } catch (NotImplementedError unused) {
            abstractC2648c0 = null;
        }
        return abstractC2648c0 == null ? new C2732t(configuration, new Function1() { // from class: androidx.room.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RoomDatabase.m12606p(this.f9922a, (C2663d) obj);
            }
        }) : new C2732t(configuration, abstractC2648c0);
    }

    /* renamed from: r */
    public abstract InvalidationTracker mo12642r();

    /* renamed from: s */
    public InterfaceC2664d0 mo12643s() {
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: t */
    public InterfaceC3595e mo12644t(C2663d config) {
        Intrinsics.checkNotNullParameter(config, "config");
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: u */
    public void m12645u() {
        AutoCloser autoCloser = this.f9621k;
        if (autoCloser == null) {
            m12623P();
        } else {
            autoCloser.m12924h(new Function1() { // from class: androidx.room.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RoomDatabase.m12607v(this.f9890a, (InterfaceC3594d) obj);
                }
            });
        }
    }

    /* renamed from: w */
    public List mo12646w(Map autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return CollectionsKt.emptyList();
    }

    /* renamed from: x */
    public final C23315a m12647x() {
        return this.f9618h;
    }

    /* renamed from: y */
    public final InterfaceC18448n0 m12648y() {
        InterfaceC18448n0 interfaceC18448n0 = this.f9612b;
        if (interfaceC18448n0 != null) {
            return interfaceC18448n0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
        return null;
    }

    /* renamed from: z */
    public InvalidationTracker m12649z() {
        InvalidationTracker invalidationTracker = this.f9617g;
        if (invalidationTracker != null) {
            return invalidationTracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalTracker");
        return null;
    }
}
