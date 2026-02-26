package androidx.paging;

import androidx.paging.AbstractC2397p;
import androidx.paging.PageEvent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: androidx.paging.h */
/* loaded from: classes3.dex */
public final class C2361h {

    /* renamed from: a */
    public int f8521a;

    /* renamed from: b */
    public int f8522b;

    /* renamed from: c */
    public final ArrayDeque f8523c = new ArrayDeque();

    /* renamed from: d */
    public final C2406t f8524d = new C2406t();

    /* renamed from: a */
    public final void m11206a(PageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof PageEvent.Insert) {
            m11208c((PageEvent.Insert) event);
        } else if (event instanceof PageEvent.C2295a) {
            m11210e((PageEvent.C2295a) event);
        } else if (event instanceof PageEvent.C2296b) {
            m11209d((PageEvent.C2296b) event);
        }
    }

    /* renamed from: b */
    public final List m11207b() {
        ArrayList arrayList = new ArrayList();
        if (!this.f8523c.isEmpty()) {
            arrayList.add(PageEvent.Insert.f8339g.m11008c(CollectionsKt.toList(this.f8523c), this.f8521a, this.f8522b, this.f8524d.m11336h()));
            return arrayList;
        }
        C2406t c2406t = this.f8524d;
        C2402r c2402r = c2406t.f8600d;
        LoadType loadType = LoadType.REFRESH;
        AbstractC2397p abstractC2397pM11326g = c2402r.m11326g();
        PageEvent.C2296b.a aVar = PageEvent.C2296b.f8349d;
        if (aVar.m11018a(abstractC2397pM11326g, false)) {
            arrayList.add(new PageEvent.C2296b(loadType, false, abstractC2397pM11326g));
        }
        LoadType loadType2 = LoadType.PREPEND;
        AbstractC2397p abstractC2397pM11325f = c2402r.m11325f();
        if (aVar.m11018a(abstractC2397pM11325f, false)) {
            arrayList.add(new PageEvent.C2296b(loadType2, false, abstractC2397pM11325f));
        }
        LoadType loadType3 = LoadType.APPEND;
        AbstractC2397p abstractC2397pM11324e = c2402r.m11324e();
        if (aVar.m11018a(abstractC2397pM11324e, false)) {
            arrayList.add(new PageEvent.C2296b(loadType3, false, abstractC2397pM11324e));
        }
        C2402r c2402r2 = c2406t.f8601e;
        if (c2402r2 != null) {
            AbstractC2397p abstractC2397pM11326g2 = c2402r2.m11326g();
            if (aVar.m11018a(abstractC2397pM11326g2, true)) {
                arrayList.add(new PageEvent.C2296b(loadType, true, abstractC2397pM11326g2));
            }
            AbstractC2397p abstractC2397pM11325f2 = c2402r2.m11325f();
            if (aVar.m11018a(abstractC2397pM11325f2, true)) {
                arrayList.add(new PageEvent.C2296b(loadType2, true, abstractC2397pM11325f2));
            }
            AbstractC2397p abstractC2397pM11324e2 = c2402r2.m11324e();
            if (aVar.m11018a(abstractC2397pM11324e2, true)) {
                arrayList.add(new PageEvent.C2296b(loadType3, true, abstractC2397pM11324e2));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final void m11208c(PageEvent.Insert insert) {
        this.f8524d.m11333e(insert.m11001j());
        int i11 = AbstractC2358g.f8515b[insert.m11002k().ordinal()];
        if (i11 == 1) {
            this.f8523c.clear();
            this.f8522b = insert.m11004m();
            this.f8521a = insert.m11005n();
            this.f8523c.addAll(insert.m11003l());
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            this.f8522b = insert.m11004m();
            this.f8523c.addAll(insert.m11003l());
            return;
        }
        this.f8521a = insert.m11005n();
        Iterator<Integer> it = RangesKt.downTo(insert.m11003l().size() - 1, 0).iterator();
        while (it.hasNext()) {
            this.f8523c.addFirst(insert.m11003l().get(((IntIterator) it).nextInt()));
        }
    }

    /* renamed from: d */
    public final void m11209d(PageEvent.C2296b c2296b) {
        this.f8524d.m11335g(c2296b.m11017i(), c2296b.m11015g(), c2296b.m11016h());
    }

    /* renamed from: e */
    public final void m11210e(PageEvent.C2295a c2295a) {
        int i11 = 0;
        this.f8524d.m11335g(c2295a.m11010g(), false, AbstractC2397p.c.f8588d.m11310b());
        int i12 = AbstractC2358g.f8514a[c2295a.m11010g().ordinal()];
        if (i12 == 1) {
            this.f8521a = c2295a.m11014k();
            int iM11013j = c2295a.m11013j();
            while (i11 < iM11013j) {
                this.f8523c.removeFirst();
                i11++;
            }
            return;
        }
        if (i12 != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.f8522b = c2295a.m11014k();
        int iM11013j2 = c2295a.m11013j();
        while (i11 < iM11013j2) {
            this.f8523c.removeLast();
            i11++;
        }
    }
}
