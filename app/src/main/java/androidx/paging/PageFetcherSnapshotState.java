package androidx.paging;

import androidx.paging.AbstractC2345b1;
import androidx.paging.AbstractC2396o1;
import androidx.paging.AbstractC2397p;
import androidx.paging.PageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
public final class PageFetcherSnapshotState {

    /* renamed from: a */
    public final List f8399a;

    /* renamed from: b */
    public final List f8400b;

    /* renamed from: c */
    public int f8401c;

    /* renamed from: d */
    public int f8402d;

    /* renamed from: e */
    public int f8403e;

    /* renamed from: f */
    public int f8404f;

    /* renamed from: g */
    public int f8405g;

    /* renamed from: h */
    public final InterfaceC18210g f8406h;

    /* renamed from: i */
    public final InterfaceC18210g f8407i;

    /* renamed from: j */
    public final Map f8408j;

    /* renamed from: k */
    public C2402r f8409k;

    /* renamed from: l */
    public final C2356f0 f8410l;

    public static final class Holder {

        /* renamed from: a */
        public final InterfaceC18492a f8411a;

        /* renamed from: b */
        public final PageFetcherSnapshotState f8412b;

        /* renamed from: c */
        public final C2356f0 f8413c;

        public Holder(C2356f0 config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.f8413c = config;
            this.f8411a = MutexKt.m59323b(false, 1, null);
            this.f8412b = new PageFetcherSnapshotState(config, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object m11084c(kotlin.jvm.functions.Function1 r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof androidx.paging.PageFetcherSnapshotState$Holder$withLock$1
                if (r0 == 0) goto L13
                r0 = r7
                androidx.paging.PageFetcherSnapshotState$Holder$withLock$1 r0 = (androidx.paging.PageFetcherSnapshotState$Holder$withLock$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.PageFetcherSnapshotState$Holder$withLock$1 r0 = new androidx.paging.PageFetcherSnapshotState$Holder$withLock$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L40
                if (r2 != r3) goto L38
                java.lang.Object r6 = r0.L$2
                kotlinx.coroutines.sync.a r6 = (kotlinx.coroutines.sync.InterfaceC18492a) r6
                java.lang.Object r1 = r0.L$1
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                java.lang.Object r0 = r0.L$0
                androidx.paging.PageFetcherSnapshotState$Holder r0 = (androidx.paging.PageFetcherSnapshotState.Holder) r0
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r6
                r6 = r1
                goto L57
            L38:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L40:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.sync.a r7 = m11082a(r5)
                r0.L$0 = r5
                r0.L$1 = r6
                r0.L$2 = r7
                r0.label = r3
                java.lang.Object r0 = r7.mo12825g(r4, r0)
                if (r0 != r1) goto L56
                return r1
            L56:
                r0 = r5
            L57:
                androidx.paging.PageFetcherSnapshotState r0 = m11083b(r0)     // Catch: java.lang.Throwable -> L69
                java.lang.Object r6 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L69
                kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                r7.mo12826h(r4)
                kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                return r6
            L69:
                r6 = move-exception
                kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                r7.mo12826h(r4)
                kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshotState.Holder.m11084c(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public PageFetcherSnapshotState(C2356f0 c2356f0) {
        this.f8410l = c2356f0;
        ArrayList arrayList = new ArrayList();
        this.f8399a = arrayList;
        this.f8400b = arrayList;
        this.f8406h = AbstractC18212i.m58545b(-1, null, null, 6, null);
        this.f8407i = AbstractC18212i.m58545b(-1, null, null, 6, null);
        this.f8408j = new LinkedHashMap();
        this.f8409k = C2402r.f8591e.m11328a();
    }

    /* renamed from: e */
    public final InterfaceC18294d m11064e() {
        return AbstractC18300f.m58800X(AbstractC18300f.m58829p(this.f8407i), new PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1(this, null));
    }

    /* renamed from: f */
    public final InterfaceC18294d m11065f() {
        return AbstractC18300f.m58800X(AbstractC18300f.m58829p(this.f8406h), new PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1(this, null));
    }

    /* renamed from: g */
    public final C2354e1 m11066g(AbstractC2396o1.a aVar) {
        Integer numValueOf;
        List list = CollectionsKt.toList(this.f8400b);
        if (aVar != null) {
            int iM11074o = m11074o();
            int i11 = -this.f8401c;
            int lastIndex = CollectionsKt.getLastIndex(this.f8400b) - this.f8401c;
            int iM11305f = aVar.m11305f();
            int i12 = i11;
            while (i12 < iM11305f) {
                iM11074o += i12 > lastIndex ? this.f8410l.f8505a : ((AbstractC2345b1.b.C23503b) this.f8400b.get(this.f8401c + i12)).m11174a().size();
                i12++;
            }
            int iM11304e = iM11074o + aVar.m11304e();
            if (aVar.m11305f() < i11) {
                iM11304e -= this.f8410l.f8505a;
            }
            numValueOf = Integer.valueOf(iM11304e);
        } else {
            numValueOf = null;
        }
        return new C2354e1(list, numValueOf, this.f8410l, m11074o());
    }

    /* renamed from: h */
    public final void m11067h(PageEvent.C2295a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event.m11013j() <= this.f8400b.size())) {
            throw new IllegalStateException(("invalid drop count. have " + this.f8400b.size() + " but wanted to drop " + event.m11013j()).toString());
        }
        this.f8408j.remove(event.m11010g());
        this.f8409k = this.f8409k.m11327h(event.m11010g(), AbstractC2397p.c.f8588d.m11310b());
        int i11 = AbstractC2341a0.f8462e[event.m11010g().ordinal()];
        if (i11 == 1) {
            int iM11013j = event.m11013j();
            for (int i12 = 0; i12 < iM11013j; i12++) {
                this.f8399a.remove(0);
            }
            this.f8401c -= event.m11013j();
            m11079t(event.m11014k());
            int i13 = this.f8404f + 1;
            this.f8404f = i13;
            this.f8406h.offer(Integer.valueOf(i13));
            return;
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("cannot drop " + event.m11010g());
        }
        int iM11013j2 = event.m11013j();
        for (int i14 = 0; i14 < iM11013j2; i14++) {
            this.f8399a.remove(this.f8400b.size() - 1);
        }
        m11078s(event.m11014k());
        int i15 = this.f8405g + 1;
        this.f8405g = i15;
        this.f8407i.offer(Integer.valueOf(i15));
    }

    /* renamed from: i */
    public final PageEvent.C2295a m11068i(LoadType loadType, AbstractC2396o1 hint) {
        int lastIndex;
        int i11;
        int size;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (this.f8410l.f8509e == Integer.MAX_VALUE || this.f8400b.size() <= 2 || m11076q() <= this.f8410l.f8509e) {
            return null;
        }
        int iM11074o = 0;
        if (!(loadType != LoadType.REFRESH)) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < this.f8400b.size() && m11076q() - i13 > this.f8410l.f8509e) {
            if (AbstractC2341a0.f8463f[loadType.ordinal()] != 1) {
                List list = this.f8400b;
                size = ((AbstractC2345b1.b.C23503b) list.get(CollectionsKt.getLastIndex(list) - i12)).m11174a().size();
            } else {
                size = ((AbstractC2345b1.b.C23503b) this.f8400b.get(i12)).m11174a().size();
            }
            if (((AbstractC2341a0.f8464g[loadType.ordinal()] != 1 ? hint.m11302c() : hint.m11303d()) - i13) - size < this.f8410l.f8506b) {
                break;
            }
            i13 += size;
            i12++;
        }
        if (i12 == 0) {
            return null;
        }
        int lastIndex2 = AbstractC2341a0.f8465h[loadType.ordinal()] != 1 ? (CollectionsKt.getLastIndex(this.f8400b) - this.f8401c) - (i12 - 1) : -this.f8401c;
        if (AbstractC2341a0.f8466i[loadType.ordinal()] != 1) {
            lastIndex = CollectionsKt.getLastIndex(this.f8400b);
            i11 = this.f8401c;
        } else {
            lastIndex = i12 - 1;
            i11 = this.f8401c;
        }
        int i14 = lastIndex - i11;
        if (this.f8410l.f8507c) {
            iM11074o = (loadType == LoadType.PREPEND ? m11074o() : m11073n()) + i13;
        }
        return new PageEvent.C2295a(loadType, lastIndex2, i14, iM11074o);
    }

    /* renamed from: j */
    public final int m11069j(LoadType loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i11 = AbstractC2341a0.f8458a[loadType.ordinal()];
        if (i11 == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i11 == 2) {
            return this.f8404f;
        }
        if (i11 == 3) {
            return this.f8405g;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: k */
    public final Map m11070k() {
        return this.f8408j;
    }

    /* renamed from: l */
    public final int m11071l() {
        return this.f8401c;
    }

    /* renamed from: m */
    public final List m11072m() {
        return this.f8400b;
    }

    /* renamed from: n */
    public final int m11073n() {
        if (this.f8410l.f8507c) {
            return this.f8403e;
        }
        return 0;
    }

    /* renamed from: o */
    public final int m11074o() {
        if (this.f8410l.f8507c) {
            return this.f8402d;
        }
        return 0;
    }

    /* renamed from: p */
    public final C2402r m11075p() {
        return this.f8409k;
    }

    /* renamed from: q */
    public final int m11076q() {
        Iterator it = this.f8400b.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((AbstractC2345b1.b.C23503b) it.next()).m11174a().size();
        }
        return size;
    }

    /* renamed from: r */
    public final boolean m11077r(int i11, LoadType loadType, AbstractC2345b1.b.C23503b page) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(page, "page");
        int i12 = AbstractC2341a0.f8461d[loadType.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    if (this.f8400b.isEmpty()) {
                        throw new IllegalStateException("should've received an init before append");
                    }
                    if (i11 != this.f8405g) {
                        return false;
                    }
                    this.f8399a.add(page);
                    m11078s(page.m11175b() == Integer.MIN_VALUE ? RangesKt.coerceAtLeast(m11073n() - page.m11174a().size(), 0) : page.m11175b());
                    this.f8408j.remove(LoadType.APPEND);
                }
            } else {
                if (this.f8400b.isEmpty()) {
                    throw new IllegalStateException("should've received an init before prepend");
                }
                if (i11 != this.f8404f) {
                    return false;
                }
                this.f8399a.add(0, page);
                this.f8401c++;
                m11079t(page.m11176c() == Integer.MIN_VALUE ? RangesKt.coerceAtLeast(m11074o() - page.m11174a().size(), 0) : page.m11176c());
                this.f8408j.remove(LoadType.PREPEND);
            }
        } else {
            if (!this.f8400b.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (!(i11 == 0)) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            this.f8399a.add(page);
            this.f8401c = 0;
            m11078s(page.m11175b());
            m11079t(page.m11176c());
        }
        return true;
    }

    /* renamed from: s */
    public final void m11078s(int i11) {
        if (i11 == Integer.MIN_VALUE) {
            i11 = 0;
        }
        this.f8403e = i11;
    }

    /* renamed from: t */
    public final void m11079t(int i11) {
        if (i11 == Integer.MIN_VALUE) {
            i11 = 0;
        }
        this.f8402d = i11;
    }

    /* renamed from: u */
    public final boolean m11080u(LoadType type, AbstractC2397p newState) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (Intrinsics.areEqual(this.f8409k.m11323d(type), newState)) {
            return false;
        }
        this.f8409k = this.f8409k.m11327h(type, newState);
        return true;
    }

    /* renamed from: v */
    public final PageEvent m11081v(AbstractC2345b1.b.C23503b toPageEvent, LoadType loadType) {
        Intrinsics.checkNotNullParameter(toPageEvent, "$this$toPageEvent");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i11 = AbstractC2341a0.f8459b[loadType.ordinal()];
        int size = 0;
        if (i11 != 1) {
            if (i11 == 2) {
                size = 0 - this.f8401c;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                size = (this.f8400b.size() - this.f8401c) - 1;
            }
        }
        List listListOf = CollectionsKt.listOf(new C2378m1(size, toPageEvent.m11174a()));
        int i12 = AbstractC2341a0.f8460c[loadType.ordinal()];
        if (i12 == 1) {
            return PageEvent.Insert.f8339g.m11008c(listListOf, m11074o(), m11073n(), new C2349d(this.f8409k.m11326g(), this.f8409k.m11325f(), this.f8409k.m11324e(), this.f8409k, null));
        }
        if (i12 == 2) {
            return PageEvent.Insert.f8339g.m11007b(listListOf, m11074o(), new C2349d(this.f8409k.m11326g(), this.f8409k.m11325f(), this.f8409k.m11324e(), this.f8409k, null));
        }
        if (i12 == 3) {
            return PageEvent.Insert.f8339g.m11006a(listListOf, m11073n(), new C2349d(this.f8409k.m11326g(), this.f8409k.m11325f(), this.f8409k.m11324e(), this.f8409k, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ PageFetcherSnapshotState(C2356f0 c2356f0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2356f0);
    }
}
