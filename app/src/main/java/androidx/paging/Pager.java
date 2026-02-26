package androidx.paging;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public final class Pager {

    /* renamed from: a */
    public final InterfaceC18294d f8426a;

    public Pager(C2356f0 config, Object obj, RemoteMediator remoteMediator, Function0 pagingSourceFactory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
        this.f8426a = new PageFetcher(new Pager$flow$2(pagingSourceFactory, null), obj, config, remoteMediator).m11027i();
    }

    /* renamed from: a */
    public final InterfaceC18294d m11113a() {
        return this.f8426a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pager(C2356f0 config, Object obj, Function0 pagingSourceFactory) {
        this(config, obj, null, pagingSourceFactory);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
    }
}
