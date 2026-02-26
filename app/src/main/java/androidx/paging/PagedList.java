package androidx.paging;

import androidx.paging.AbstractC2345b1;
import java.util.AbstractList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.InterfaceC18448n0;

/* loaded from: classes3.dex */
public abstract class PagedList extends AbstractList {

    /* renamed from: f */
    public static final Companion f8420f = new Companion(null);

    /* renamed from: a */
    public final List f8421a;

    /* renamed from: b */
    public final AbstractC2345b1 f8422b;

    /* renamed from: c */
    public final InterfaceC18448n0 f8423c;

    /* renamed from: d */
    public final AbstractC18385i0 f8424d;

    /* renamed from: e */
    public final C2353e0 f8425e;

    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final PagedList m11111a(AbstractC2345b1 pagingSource, AbstractC2345b1.b.C23503b c23503b, InterfaceC18448n0 coroutineScope, AbstractC18385i0 notifyDispatcher, AbstractC18385i0 fetchDispatcher, AbstractC2319a abstractC2319a, C2321c config, Object obj) {
            Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Intrinsics.checkNotNullParameter(notifyDispatcher, "notifyDispatcher");
            Intrinsics.checkNotNullParameter(fetchDispatcher, "fetchDispatcher");
            Intrinsics.checkNotNullParameter(config, "config");
            if (c23503b != null) {
                return new ContiguousPagedList(pagingSource, coroutineScope, notifyDispatcher, fetchDispatcher, abstractC2319a, config, c23503b, obj);
            }
            new Ref.ObjectRef();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: androidx.paging.PagedList$a */
    public static abstract class AbstractC2319a {
    }

    /* renamed from: androidx.paging.PagedList$b */
    public static abstract class AbstractC2320b {
    }

    /* renamed from: androidx.paging.PagedList$c */
    public static final class C2321c {
    }

    /* renamed from: androidx.paging.PagedList$d */
    public static abstract class AbstractC2322d {
        /* renamed from: a */
        public abstract void m11112a(LoadType loadType, AbstractC2397p abstractC2397p);
    }

    public PagedList(AbstractC2345b1 pagingSource, InterfaceC18448n0 coroutineScope, AbstractC18385i0 notifyDispatcher, C2353e0 storage, C2321c config) {
        Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(notifyDispatcher, "notifyDispatcher");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f8422b = pagingSource;
        this.f8423c = coroutineScope;
        this.f8424d = notifyDispatcher;
        this.f8425e = storage;
        throw null;
    }

    /* renamed from: d */
    public final C2321c m11107d() {
        return null;
    }

    /* renamed from: f */
    public abstract Object mo10967f();

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i11) {
        return this.f8425e.get(i11);
    }

    /* renamed from: i */
    public abstract AbstractC2345b1 mo10968i();

    /* renamed from: k */
    public int m11108k() {
        return this.f8425e.size();
    }

    /* renamed from: l */
    public final C2353e0 m11109l() {
        return this.f8425e;
    }

    /* renamed from: o */
    public /* bridge */ Object m11110o(int i11) {
        return super.remove(i11);
    }

    /* renamed from: p */
    public abstract void mo10969p(LoadType loadType, AbstractC2397p abstractC2397p);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i11) {
        return m11110o(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m11108k();
    }
}
