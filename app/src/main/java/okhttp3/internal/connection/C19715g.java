package okhttp3.internal.connection;

import hc0.AbstractC15098b;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import jc0.AbstractC17485a;
import jc0.C17488d;
import jc0.C17489e;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;
import okhttp3.internal.connection.C19713e;
import p252h.AbstractC14982b;

/* renamed from: okhttp3.internal.connection.g */
/* loaded from: classes3.dex */
public final class C19715g {

    /* renamed from: f */
    public static final a f58079f = new a(null);

    /* renamed from: a */
    public final long f58080a;

    /* renamed from: b */
    public final C17488d f58081b;

    /* renamed from: c */
    public final b f58082c;

    /* renamed from: d */
    public final ConcurrentLinkedQueue f58083d;

    /* renamed from: e */
    public final int f58084e;

    /* renamed from: okhttp3.internal.connection.g$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.internal.connection.g$b */
    public static final class b extends AbstractC17485a {
        public b(String str) {
            super(str, false, 2, null);
        }

        @Override // jc0.AbstractC17485a
        /* renamed from: f */
        public long mo57161f() {
            return C19715g.this.m63151b(System.nanoTime());
        }
    }

    public C19715g(C17489e taskRunner, int i11, long j11, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.f58084e = i11;
        this.f58080a = timeUnit.toNanos(j11);
        this.f58081b = taskRunner.m57188i();
        this.f58082c = new b(AbstractC15098b.f44683i + " ConnectionPool");
        this.f58083d = new ConcurrentLinkedQueue();
        if (j11 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j11).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:8:0x0024, B:15:0x0033, B:13:0x002d, B:18:0x0037), top: B:26:0x0024 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m63150a(okhttp3.C19686a r4, okhttp3.internal.connection.C19713e r5, java.util.List r6, boolean r7) {
        /*
            r3 = this;
            java.lang.String r0 = "address"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "call"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.concurrent.ConcurrentLinkedQueue r0 = r3.f58083d
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            okhttp3.internal.connection.RealConnection r1 = (okhttp3.internal.connection.RealConnection) r1
            java.lang.String r2 = "connection"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            monitor-enter(r1)
            if (r7 == 0) goto L2d
            boolean r2 = r1.m63072y()     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L2d
            goto L33
        L2b:
            r4 = move-exception
            goto L3d
        L2d:
            boolean r2 = r1.m63070w(r4, r6)     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L37
        L33:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)
            goto L10
        L37:
            r5.m63125d(r1)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)
            r4 = 1
            return r4
        L3d:
            monitor-exit(r1)
            throw r4
        L3f:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.C19715g.m63150a(okhttp3.a, okhttp3.internal.connection.e, java.util.List, boolean):boolean");
    }

    /* renamed from: b */
    public final long m63151b(long j11) throws IOException {
        Iterator it = this.f58083d.iterator();
        int i11 = 0;
        long j12 = Long.MIN_VALUE;
        RealConnection realConnection = null;
        int i12 = 0;
        while (it.hasNext()) {
            RealConnection connection = (RealConnection) it.next();
            Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                try {
                    if (m63155f(connection, j11) > 0) {
                        i12++;
                    } else {
                        i11++;
                        long jM63065r = j11 - connection.m63065r();
                        if (jM63065r > j12) {
                            Unit unit = Unit.INSTANCE;
                            realConnection = connection;
                            j12 = jM63065r;
                        } else {
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        long j13 = this.f58080a;
        if (j12 < j13 && i11 <= this.f58084e) {
            if (i11 > 0) {
                return j13 - j12;
            }
            if (i12 > 0) {
                return j13;
            }
            return -1L;
        }
        Intrinsics.checkNotNull(realConnection);
        synchronized (realConnection) {
            if (!realConnection.m63063p().isEmpty()) {
                return 0L;
            }
            if (realConnection.m63065r() + j12 != j11) {
                return 0L;
            }
            realConnection.m63048E(true);
            this.f58083d.remove(realConnection);
            AbstractC15098b.m52763k(realConnection.m63049F());
            if (this.f58083d.isEmpty()) {
                this.f58081b.m57167a();
            }
            return 0L;
        }
    }

    /* renamed from: c */
    public final boolean m63152c(RealConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (AbstractC15098b.f44682h && !Thread.holdsLock(connection)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(connection);
            throw new AssertionError(sb2.toString());
        }
        if (!connection.m63066s() && this.f58084e != 0) {
            C17488d.m57166j(this.f58081b, this.f58082c, 0L, 2, null);
            return false;
        }
        connection.m63048E(true);
        this.f58083d.remove(connection);
        if (this.f58083d.isEmpty()) {
            this.f58081b.m57167a();
        }
        return true;
    }

    /* renamed from: d */
    public final void m63153d() throws IOException {
        Socket socketM63049F;
        Iterator it = this.f58083d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "connections.iterator()");
        while (it.hasNext()) {
            RealConnection connection = (RealConnection) it.next();
            Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                if (connection.m63063p().isEmpty()) {
                    it.remove();
                    connection.m63048E(true);
                    socketM63049F = connection.m63049F();
                } else {
                    socketM63049F = null;
                }
            }
            if (socketM63049F != null) {
                AbstractC15098b.m52763k(socketM63049F);
            }
        }
        if (this.f58083d.isEmpty()) {
            this.f58081b.m57167a();
        }
    }

    /* renamed from: e */
    public final int m63154e() {
        boolean zIsEmpty;
        ConcurrentLinkedQueue<RealConnection> concurrentLinkedQueue = this.f58083d;
        int i11 = 0;
        if (AbstractC14982b.m52392a(concurrentLinkedQueue) && concurrentLinkedQueue.isEmpty()) {
            return 0;
        }
        for (RealConnection it : concurrentLinkedQueue) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            synchronized (it) {
                zIsEmpty = it.m63063p().isEmpty();
            }
            if (zIsEmpty && (i11 = i11 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i11;
    }

    /* renamed from: f */
    public final int m63155f(RealConnection realConnection, long j11) {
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
        int i11 = 0;
        while (i11 < listM63063p.size()) {
            Reference reference = (Reference) listM63063p.get(i11);
            if (reference.get() != null) {
                i11++;
            } else {
                C19634h.f57590c.m62712g().mo62678m("A connection to " + realConnection.mo62969b().m62930a().m62849l() + " was leaked. Did you forget to close a response body?", ((C19713e.b) reference).m63149a());
                listM63063p.remove(i11);
                realConnection.m63048E(true);
                if (listM63063p.isEmpty()) {
                    realConnection.m63047D(j11 - this.f58080a);
                    return 0;
                }
            }
        }
        return listM63063p.size();
    }

    /* renamed from: g */
    public final void m63156g(RealConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!AbstractC15098b.f44682h || Thread.holdsLock(connection)) {
            this.f58083d.add(connection);
            C17488d.m57166j(this.f58081b, this.f58082c, 0L, 2, null);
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
}
