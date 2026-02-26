package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.support.AutoCloser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import p032b4.InterfaceC3283b;

/* loaded from: classes.dex */
public class InvalidationTracker {

    /* renamed from: o */
    public static final C2620a f9565o = new C2620a(null);

    /* renamed from: a */
    public final RoomDatabase f9566a;

    /* renamed from: b */
    public final Map f9567b;

    /* renamed from: c */
    public final Map f9568c;

    /* renamed from: d */
    public final String[] f9569d;

    /* renamed from: e */
    public final TriggerBasedInvalidationTracker f9570e;

    /* renamed from: f */
    public final Map f9571f;

    /* renamed from: g */
    public final ReentrantLock f9572g;

    /* renamed from: h */
    public AutoCloser f9573h;

    /* renamed from: i */
    public final Function0 f9574i;

    /* renamed from: j */
    public final Function0 f9575j;

    /* renamed from: k */
    public final C2685l f9576k;

    /* renamed from: l */
    public Intent f9577l;

    /* renamed from: m */
    public MultiInstanceInvalidationClient f9578m;

    /* renamed from: n */
    public final Object f9579n;

    /* renamed from: androidx.room.InvalidationTracker$a */
    public static final class C2620a {
        public /* synthetic */ C2620a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2620a() {
        }
    }

    /* renamed from: androidx.room.InvalidationTracker$b */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC2621b {

        /* renamed from: a */
        public final String[] f9580a;

        public AbstractC2621b(String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            this.f9580a = tables;
        }

        /* renamed from: a */
        public final String[] m12563a() {
            return this.f9580a;
        }

        /* renamed from: b */
        public abstract boolean mo12564b();

        /* renamed from: c */
        public abstract void mo12565c(Set set);
    }

    public InvalidationTracker(RoomDatabase database, Map shadowTablesMap, Map viewTables, String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f9566a = database;
        this.f9567b = shadowTablesMap;
        this.f9568c = viewTables;
        this.f9569d = tableNames;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = new TriggerBasedInvalidationTracker(database, shadowTablesMap, viewTables, tableNames, database.m12618K(), new InvalidationTracker$implementation$1(this));
        this.f9570e = triggerBasedInvalidationTracker;
        this.f9571f = new LinkedHashMap();
        this.f9572g = new ReentrantLock();
        this.f9574i = new Function0() { // from class: androidx.room.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvalidationTracker.m12543v(this.f9821a);
            }
        };
        this.f9575j = new Function0() { // from class: androidx.room.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvalidationTracker.m12542u(this.f9822a);
            }
        };
        this.f9576k = new C2685l(database);
        this.f9579n = new Object();
        triggerBasedInvalidationTracker.m12715v(new Function0() { // from class: androidx.room.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(InvalidationTracker.m12536d(this.f9823a));
            }
        });
    }

    /* renamed from: d */
    public static final boolean m12536d(InvalidationTracker invalidationTracker) {
        return !invalidationTracker.f9566a.m12619L() || invalidationTracker.f9566a.m12627T();
    }

    /* renamed from: u */
    public static final Unit m12542u(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.f9573h;
        if (autoCloser != null) {
            autoCloser.m12923g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: v */
    public static final Unit m12543v(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.f9573h;
        if (autoCloser != null) {
            autoCloser.m12926j();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: A */
    public final void m12544A(AutoCloser autoCloser) {
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f9573h = autoCloser;
        autoCloser.m12929m(new InvalidationTracker$setAutoCloser$1(this));
    }

    /* renamed from: B */
    public final void m12545B() {
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f9578m;
        if (multiInstanceInvalidationClient != null) {
            multiInstanceInvalidationClient.m12577l();
        }
    }

    /* renamed from: C */
    public final Object m12546C(Continuation continuation) throws Throwable {
        if (this.f9566a.m12619L() && !this.f9566a.m12627T()) {
            return Unit.INSTANCE;
        }
        Object objM12718y = this.f9570e.m12718y(continuation);
        return objM12718y == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM12718y : Unit.INSTANCE;
    }

    /* renamed from: D */
    public final void m12547D() {
        RunBlockingUninterruptible_androidKt.m12814a(new InvalidationTracker$syncBlocking$1(this, null));
    }

    /* renamed from: j */
    public final boolean m12548j(AbstractC2621b abstractC2621b) {
        Pair pairM12719z = this.f9570e.m12719z(abstractC2621b.m12563a());
        String[] strArr = (String[]) pairM12719z.component1();
        int[] iArr = (int[]) pairM12719z.component2();
        C2693p c2693p = new C2693p(abstractC2621b, iArr, strArr);
        ReentrantLock reentrantLock = this.f9572g;
        reentrantLock.lock();
        try {
            C2693p c2693p2 = this.f9571f.containsKey(abstractC2621b) ? (C2693p) MapsKt.getValue(this.f9571f, abstractC2621b) : (C2693p) this.f9571f.put(abstractC2621b, c2693p);
            reentrantLock.unlock();
            return c2693p2 == null && this.f9570e.m12709p(iArr);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: k */
    public final void m12549k(AbstractC2621b observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!observer.mo12564b()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        m12548j(observer);
    }

    /* renamed from: l */
    public final InterfaceC18294d m12550l(String[] tables, boolean z11) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        Pair pairM12719z = this.f9570e.m12719z(tables);
        String[] strArr = (String[]) pairM12719z.component1();
        InterfaceC18294d interfaceC18294dM12707m = this.f9570e.m12707m(strArr, (int[]) pairM12719z.component2(), z11);
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f9578m;
        InterfaceC18294d interfaceC18294dM12573h = multiInstanceInvalidationClient != null ? multiInstanceInvalidationClient.m12573h(strArr) : null;
        return interfaceC18294dM12573h != null ? AbstractC18300f.m58795S(interfaceC18294dM12707m, interfaceC18294dM12573h) : interfaceC18294dM12707m;
    }

    /* renamed from: m */
    public final List m12551m() {
        ReentrantLock reentrantLock = this.f9572g;
        reentrantLock.lock();
        try {
            return CollectionsKt.toList(this.f9571f.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: n */
    public final RoomDatabase m12552n() {
        return this.f9566a;
    }

    /* renamed from: o */
    public final String[] m12553o() {
        return this.f9569d;
    }

    /* renamed from: p */
    public final void m12554p(Context context, String name, Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        this.f9577l = serviceIntent;
        this.f9578m = new MultiInstanceInvalidationClient(context, name, this);
    }

    /* renamed from: q */
    public final void m12555q(InterfaceC3283b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.f9570e.m12706l(connection);
        synchronized (this.f9579n) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f9578m;
                if (multiInstanceInvalidationClient != null) {
                    Intent intent = this.f9577l;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    multiInstanceInvalidationClient.m12576k(intent);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public final void m12556r(Set set) {
        ReentrantLock reentrantLock = this.f9572g;
        reentrantLock.lock();
        try {
            List list = CollectionsKt.toList(this.f9571f.values());
            reentrantLock.unlock();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C2693p) it.next()).m12913c(set);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: s */
    public final void m12557s(Set tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        ReentrantLock reentrantLock = this.f9572g;
        reentrantLock.lock();
        try {
            List<C2693p> list = CollectionsKt.toList(this.f9571f.values());
            reentrantLock.unlock();
            for (C2693p c2693p : list) {
                if (!c2693p.m12911a().mo12564b()) {
                    c2693p.m12914d(tables);
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: t */
    public final void m12558t() {
        synchronized (this.f9579n) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f9578m;
                if (multiInstanceInvalidationClient != null) {
                    List listM12551m = m12551m();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM12551m) {
                        if (!((AbstractC2621b) obj).mo12564b()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        multiInstanceInvalidationClient.m12577l();
                    }
                }
                this.f9570e.m12713t();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public final void m12559w() {
        this.f9570e.m12712s(this.f9574i, this.f9575j);
    }

    /* renamed from: x */
    public void m12560x() {
        this.f9570e.m12712s(this.f9574i, this.f9575j);
    }

    /* renamed from: y */
    public void m12561y(AbstractC2621b observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (m12562z(observer)) {
            RunBlockingUninterruptible_androidKt.m12814a(new InvalidationTracker$removeObserver$1(this, null));
        }
    }

    /* renamed from: z */
    public final boolean m12562z(AbstractC2621b abstractC2621b) {
        ReentrantLock reentrantLock = this.f9572g;
        reentrantLock.lock();
        try {
            C2693p c2693p = (C2693p) this.f9571f.remove(abstractC2621b);
            return c2693p != null && this.f9570e.m12710q(c2693p.m12912b());
        } finally {
            reentrantLock.unlock();
        }
    }
}
