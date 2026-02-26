package p249gv;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import tv.AbstractC21945k;

/* renamed from: gv.c */
/* loaded from: classes.dex */
public final class C14965c {

    /* renamed from: a */
    public final Map f44225a = new HashMap();

    /* renamed from: b */
    public final b f44226b = new b();

    /* renamed from: gv.c$a */
    public static class a {

        /* renamed from: a */
        public final Lock f44227a = new ReentrantLock();

        /* renamed from: b */
        public int f44228b;
    }

    /* renamed from: gv.c$b */
    public static class b {

        /* renamed from: a */
        public final Queue f44229a = new ArrayDeque();

        /* renamed from: a */
        public a m52363a() {
            a aVar;
            synchronized (this.f44229a) {
                aVar = (a) this.f44229a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        /* renamed from: b */
        public void m52364b(a aVar) {
            synchronized (this.f44229a) {
                try {
                    if (this.f44229a.size() < 10) {
                        this.f44229a.offer(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    public void m52361a(String str) {
        a aVarM52363a;
        synchronized (this) {
            try {
                aVarM52363a = (a) this.f44225a.get(str);
                if (aVarM52363a == null) {
                    aVarM52363a = this.f44226b.m52363a();
                    this.f44225a.put(str, aVarM52363a);
                }
                aVarM52363a.f44228b++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVarM52363a.f44227a.lock();
    }

    /* renamed from: b */
    public void m52362b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) AbstractC21945k.m70053d(this.f44225a.get(str));
                int i11 = aVar.f44228b;
                if (i11 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f44228b);
                }
                int i12 = i11 - 1;
                aVar.f44228b = i12;
                if (i12 == 0) {
                    a aVar2 = (a) this.f44225a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f44226b.m52364b(aVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVar.f44227a.unlock();
    }
}
