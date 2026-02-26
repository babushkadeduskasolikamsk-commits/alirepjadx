package okhttp3;

import hc0.AbstractC15098b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.C19713e;

/* renamed from: okhttp3.o */
/* loaded from: classes3.dex */
public final class C19725o {

    /* renamed from: c */
    public Runnable f58142c;

    /* renamed from: d */
    public ExecutorService f58143d;

    /* renamed from: a */
    public int f58140a = 64;

    /* renamed from: b */
    public int f58141b = 5;

    /* renamed from: e */
    public final ArrayDeque f58144e = new ArrayDeque();

    /* renamed from: f */
    public final ArrayDeque f58145f = new ArrayDeque();

    /* renamed from: g */
    public final ArrayDeque f58146g = new ArrayDeque();

    /* renamed from: a */
    public final void m63217a(C19713e.a call) {
        C19713e.a aVarM63220d;
        Intrinsics.checkNotNullParameter(call, "call");
        synchronized (this) {
            try {
                this.f58144e.add(call);
                if (!call.m63145b().m63135q() && (aVarM63220d = m63220d(call.m63147d())) != null) {
                    call.m63148e(aVarM63220d);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m63224h();
    }

    /* renamed from: b */
    public final synchronized void m63218b(C19713e call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.f58146g.add(call);
    }

    /* renamed from: c */
    public final synchronized ExecutorService m63219c() {
        ExecutorService executorService;
        try {
            if (this.f58143d == null) {
                this.f58143d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), AbstractC15098b.m52740L(AbstractC15098b.f44683i + " Dispatcher", false));
            }
            executorService = this.f58143d;
            Intrinsics.checkNotNull(executorService);
        } catch (Throwable th2) {
            throw th2;
        }
        return executorService;
    }

    /* renamed from: d */
    public final C19713e.a m63220d(String str) {
        Iterator it = this.f58145f.iterator();
        while (it.hasNext()) {
            C19713e.a aVar = (C19713e.a) it.next();
            if (Intrinsics.areEqual(aVar.m63147d(), str)) {
                return aVar;
            }
        }
        Iterator it2 = this.f58144e.iterator();
        while (it2.hasNext()) {
            C19713e.a aVar2 = (C19713e.a) it2.next();
            if (Intrinsics.areEqual(aVar2.m63147d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m63221e(Deque deque, Object obj) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f58142c;
            Unit unit = Unit.INSTANCE;
        }
        if (m63224h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* renamed from: f */
    public final void m63222f(C19713e.a call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.m63146c().decrementAndGet();
        m63221e(this.f58145f, call);
    }

    /* renamed from: g */
    public final void m63223g(C19713e call) {
        Intrinsics.checkNotNullParameter(call, "call");
        m63221e(this.f58146g, call);
    }

    /* renamed from: h */
    public final boolean m63224h() {
        int i11;
        boolean z11;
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
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f58144e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    C19713e.a asyncCall = (C19713e.a) it.next();
                    if (this.f58145f.size() >= this.f58140a) {
                        break;
                    }
                    if (asyncCall.m63146c().get() < this.f58141b) {
                        it.remove();
                        asyncCall.m63146c().incrementAndGet();
                        Intrinsics.checkNotNullExpressionValue(asyncCall, "asyncCall");
                        arrayList.add(asyncCall);
                        this.f58145f.add(asyncCall);
                    }
                }
                z11 = m63225i() > 0;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int size = arrayList.size();
        for (i11 = 0; i11 < size; i11++) {
            ((C19713e.a) arrayList.get(i11)).m63144a(m63219c());
        }
        return z11;
    }

    /* renamed from: i */
    public final synchronized int m63225i() {
        return this.f58145f.size() + this.f58146g.size();
    }
}
