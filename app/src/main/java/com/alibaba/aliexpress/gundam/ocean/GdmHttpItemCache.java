package com.alibaba.aliexpress.gundam.ocean;

import com.aliexpress.service.utils.AbstractC8194m;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import p035b7.C3317h;

/* loaded from: classes.dex */
public abstract class GdmHttpItemCache {

    /* renamed from: a */
    public static Cache f13842a = new Cache();

    /* renamed from: a */
    public static void m17047a(String str, long j11, int i11) {
        C4059a c4059a = new C4059a();
        c4059a.f13843a = str;
        c4059a.f13844b = String.valueOf(j11);
        c4059a.f13845c = String.valueOf(i11);
        f13842a.add(c4059a);
    }

    /* renamed from: b */
    public static void m17048b(String str, long j11, int i11, long j12) {
        C4059a c4059a = new C4059a();
        c4059a.f13843a = str;
        c4059a.f13844b = String.valueOf(j11);
        c4059a.f13845c = String.valueOf(i11);
        c4059a.f13846d = String.valueOf(j12);
        f13842a.add(c4059a);
    }

    /* renamed from: c */
    public static String m17049c() {
        List listPollBatch = f13842a.pollBatch();
        if (listPollBatch == null || listPollBatch.size() <= 0) {
            return null;
        }
        return m17050d(listPollBatch);
    }

    /* renamed from: d */
    public static String m17050d(List list) {
        return AbstractC8194m.m30888i(list.toArray(), ",");
    }

    /* renamed from: e */
    public static String m17051e(C3317h.a aVar, String str) {
        if (aVar != null) {
            aVar.m15034b("rid", str);
            List listPollBatch = f13842a.pollBatch();
            if (listPollBatch != null && listPollBatch.size() > 0) {
                aVar.m15034b("rts", m17050d(listPollBatch));
            }
        }
        return str;
    }

    public static class Cache<T> extends ConcurrentLinkedQueue<T> {
        private static final int BATCH_SIZE = 1;
        private static final int DEFAULT_CAPACITY = 50;
        private static final int MAX_CAPACITY = 500;
        int capacity;

        public Cache(int i11) {
            this.capacity = i11;
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
        public boolean add(T t11) {
            if (size() >= 500) {
                clear();
            }
            if (size() >= this.capacity) {
                poll();
            }
            return super.add(t11);
        }

        public List<T> pollBatch() {
            if (size() < 1) {
                return null;
            }
            synchronized (this) {
                try {
                    if (size() < 1) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    T tPoll = poll();
                    if (tPoll != null) {
                        arrayList.add(tPoll);
                    }
                    return arrayList;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public Cache() {
            this.capacity = 50;
        }
    }
}
