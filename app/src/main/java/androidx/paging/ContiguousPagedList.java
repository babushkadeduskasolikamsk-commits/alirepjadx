package androidx.paging;

import androidx.paging.AbstractC2345b1;
import androidx.paging.PagedList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.InterfaceC18448n0;

/* loaded from: classes3.dex */
public class ContiguousPagedList extends PagedList {

    /* renamed from: m */
    public static final C2279a f8307m = new C2279a(null);

    /* renamed from: g */
    public boolean f8308g;

    /* renamed from: h */
    public boolean f8309h;

    /* renamed from: i */
    public int f8310i;

    /* renamed from: j */
    public int f8311j;

    /* renamed from: k */
    public final AbstractC2345b1 f8312k;

    /* renamed from: l */
    public final Object f8313l;

    /* renamed from: androidx.paging.ContiguousPagedList$a */
    public static final class C2279a {
        public C2279a() {
        }

        public /* synthetic */ C2279a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContiguousPagedList(AbstractC2345b1 pagingSource, InterfaceC18448n0 coroutineScope, AbstractC18385i0 notifyDispatcher, AbstractC18385i0 backgroundDispatcher, PagedList.AbstractC2319a abstractC2319a, PagedList.C2321c config, AbstractC2345b1.b.C23503b initialPage, Object obj) {
        super(pagingSource, coroutineScope, notifyDispatcher, new C2353e0(), config);
        Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(notifyDispatcher, "notifyDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(initialPage, "initialPage");
        this.f8312k = pagingSource;
        this.f8313l = obj;
        this.f8310i = Integer.MAX_VALUE;
        this.f8311j = Integer.MIN_VALUE;
        throw null;
    }

    @Override // androidx.paging.PagedList
    /* renamed from: f */
    public Object mo10967f() {
        Object objMo10984d;
        C2353e0 c2353e0M11109l = m11109l();
        m11107d();
        C2354e1 c2354e1M11190q = c2353e0M11109l.m11190q(null);
        return (c2354e1M11190q == null || (objMo10984d = this.f8312k.mo10984d(c2354e1M11190q)) == null) ? this.f8313l : objMo10984d;
    }

    @Override // androidx.paging.PagedList
    /* renamed from: i */
    public final AbstractC2345b1 mo10968i() {
        return this.f8312k;
    }

    @Override // androidx.paging.PagedList
    /* renamed from: p */
    public void mo10969p(LoadType loadType, AbstractC2397p loadState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        throw null;
    }

    /* renamed from: u */
    public final void m10970u(boolean z11, boolean z12) {
        if (z11) {
            Intrinsics.checkNotNull(null);
            m11109l().m11187l();
            throw null;
        }
        if (z12) {
            Intrinsics.checkNotNull(null);
            m11109l().m11189p();
            throw null;
        }
    }

    /* renamed from: v */
    public final PagedList.AbstractC2319a m10971v() {
        return null;
    }

    /* renamed from: w */
    public final void m10972w(boolean z11) {
        if (this.f8308g) {
            m11107d();
            throw null;
        }
        if (this.f8309h) {
            size();
            m11107d();
            throw null;
        }
    }
}
