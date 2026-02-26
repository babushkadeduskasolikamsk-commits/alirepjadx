package androidx.paging;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public final class PageFetcher {

    /* renamed from: a */
    public final ConflatedEventBus f8353a;

    /* renamed from: b */
    public final ConflatedEventBus f8354b;

    /* renamed from: c */
    public final InterfaceC18294d f8355c;

    /* renamed from: d */
    public final Function1 f8356d;

    /* renamed from: e */
    public final Object f8357e;

    /* renamed from: f */
    public final C2356f0 f8358f;

    /* renamed from: androidx.paging.PageFetcher$a */
    public static final class C2299a {

        /* renamed from: a */
        public final PageFetcherSnapshot f8364a;

        /* renamed from: b */
        public final C2354e1 f8365b;

        public C2299a(PageFetcherSnapshot snapshot, C2354e1 c2354e1) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.f8364a = snapshot;
            this.f8365b = c2354e1;
        }

        /* renamed from: a */
        public final PageFetcherSnapshot m11031a() {
            return this.f8364a;
        }

        /* renamed from: b */
        public final C2354e1 m11032b() {
            return this.f8365b;
        }
    }

    /* renamed from: androidx.paging.PageFetcher$b */
    public final class C2300b implements InterfaceC2393n1 {

        /* renamed from: a */
        public final PageFetcherSnapshot f8366a;

        /* renamed from: b */
        public final ConflatedEventBus f8367b;

        /* renamed from: c */
        public final /* synthetic */ PageFetcher f8368c;

        public C2300b(PageFetcher pageFetcher, PageFetcherSnapshot pageFetcherSnapshot, ConflatedEventBus retryEventBus) {
            Intrinsics.checkNotNullParameter(pageFetcherSnapshot, "pageFetcherSnapshot");
            Intrinsics.checkNotNullParameter(retryEventBus, "retryEventBus");
            this.f8368c = pageFetcher;
            this.f8366a = pageFetcherSnapshot;
            this.f8367b = retryEventBus;
        }

        @Override // androidx.paging.InterfaceC2393n1
        /* renamed from: a */
        public void mo11033a(AbstractC2396o1 viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
            this.f8366a.m11046l(viewportHint);
        }

        @Override // androidx.paging.InterfaceC2393n1
        /* renamed from: b */
        public void mo11034b() {
            this.f8367b.m10962b(Unit.INSTANCE);
        }
    }

    public PageFetcher(Function1 pagingSourceFactory, Object obj, C2356f0 config, RemoteMediator remoteMediator) {
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f8356d = pagingSourceFactory;
        this.f8357e = obj;
        this.f8358f = config;
        this.f8353a = new ConflatedEventBus(null, 1, null);
        this.f8354b = new ConflatedEventBus(null, 1, null);
        this.f8355c = SimpleChannelFlowKt.m11150a(new PageFetcher$flow$1(this, null));
    }

    /* renamed from: d */
    public static final /* synthetic */ RemoteMediator m11022d(PageFetcher pageFetcher) {
        pageFetcher.getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ java.lang.Object m11026h(androidx.paging.AbstractC2345b1 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcher$generateNewPagingSource$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcher$generateNewPagingSource$1 r0 = (androidx.paging.PageFetcher$generateNewPagingSource$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.PageFetcher$generateNewPagingSource$1 r0 = new androidx.paging.PageFetcher$generateNewPagingSource$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            androidx.paging.b1 r5 = (androidx.paging.AbstractC2345b1) r5
            java.lang.Object r0 = r0.L$0
            androidx.paging.PageFetcher r0 = (androidx.paging.PageFetcher) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function1 r6 = r4.f8356d
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            androidx.paging.b1 r6 = (androidx.paging.AbstractC2345b1) r6
            boolean r1 = r6 instanceof androidx.paging.LegacyPagingSource
            if (r1 == 0) goto L5c
            r1 = r6
            androidx.paging.LegacyPagingSource r1 = (androidx.paging.LegacyPagingSource) r1
            androidx.paging.f0 r2 = r0.f8358f
            int r2 = r2.f8505a
            r1.m10988k(r2)
        L5c:
            if (r6 == r5) goto L5f
            goto L60
        L5f:
            r3 = 0
        L60:
            if (r3 == 0) goto L7a
            androidx.paging.PageFetcher$generateNewPagingSource$3 r1 = new androidx.paging.PageFetcher$generateNewPagingSource$3
            r1.<init>(r0)
            r6.m11167g(r1)
            if (r5 == 0) goto L74
            androidx.paging.PageFetcher$generateNewPagingSource$4 r1 = new androidx.paging.PageFetcher$generateNewPagingSource$4
            r1.<init>(r0)
            r5.m11168h(r1)
        L74:
            if (r5 == 0) goto L79
            r5.m11166e()
        L79:
            return r6
        L7a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher.m11026h(androidx.paging.b1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final InterfaceC18294d m11027i() {
        return this.f8355c;
    }

    /* renamed from: j */
    public final InterfaceC18294d m11028j(PageFetcherSnapshot pageFetcherSnapshot, InterfaceC2360g1 interfaceC2360g1) {
        return interfaceC2360g1 == null ? pageFetcherSnapshot.m11052r() : SimpleChannelFlowKt.m11150a(new PageFetcher$injectRemoteEvents$1(pageFetcherSnapshot, interfaceC2360g1, null));
    }

    /* renamed from: k */
    public final void m11029k() {
        this.f8353a.m10962b(Boolean.FALSE);
    }

    /* renamed from: l */
    public final void m11030l() {
        this.f8353a.m10962b(Boolean.TRUE);
    }
}
