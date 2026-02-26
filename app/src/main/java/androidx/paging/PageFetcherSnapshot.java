package androidx.paging;

import androidx.paging.AbstractC2345b1;
import androidx.paging.AbstractC2396o1;
import androidx.paging.AbstractC2397p;
import androidx.paging.PageFetcherSnapshotState;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.InterfaceC18526z;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18367v0;

/* loaded from: classes3.dex */
public final class PageFetcherSnapshot {

    /* renamed from: a */
    public final InterfaceC18367v0 f8370a;

    /* renamed from: b */
    public AbstractC2396o1.a f8371b;

    /* renamed from: c */
    public final AtomicBoolean f8372c;

    /* renamed from: d */
    public final InterfaceC18210g f8373d;

    /* renamed from: e */
    public final PageFetcherSnapshotState.Holder f8374e;

    /* renamed from: f */
    public final InterfaceC18526z f8375f;

    /* renamed from: g */
    public final InterfaceC18294d f8376g;

    /* renamed from: h */
    public final Object f8377h;

    /* renamed from: i */
    public final AbstractC2345b1 f8378i;

    /* renamed from: j */
    public final C2356f0 f8379j;

    /* renamed from: k */
    public final InterfaceC18294d f8380k;

    /* renamed from: l */
    public final boolean f8381l;

    /* renamed from: m */
    public final InterfaceC2363h1 f8382m;

    /* renamed from: n */
    public final C2354e1 f8383n;

    /* renamed from: o */
    public final Function0 f8384o;

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, m57991d2 = {"<anonymous>", "", "Key", "", "Value", "invoke"}, m57992k = 3, m57993mv = {1, 4, 2})
    /* renamed from: androidx.paging.PageFetcherSnapshot$1 */
    public static final class C23111 extends Lambda implements Function0<Unit> {
        public static final C23111 INSTANCE = new C23111();

        public C23111() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: androidx.paging.PageFetcherSnapshot$a */
    public static final class C2312a implements InterfaceC18297e {

        /* renamed from: b */
        public final /* synthetic */ LoadType f8397b;

        public C2312a(LoadType loadType) {
            this.f8397b = loadType;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public Object emit(Object obj, Continuation continuation) throws Throwable {
            Object objM11051q = PageFetcherSnapshot.this.m11051q(this.f8397b, (C2367j) obj, continuation);
            return objM11051q == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11051q : Unit.INSTANCE;
        }
    }

    public PageFetcherSnapshot(Object obj, AbstractC2345b1 pagingSource, C2356f0 config, InterfaceC18294d retryFlow, boolean z11, InterfaceC2363h1 interfaceC2363h1, C2354e1 c2354e1, Function0 invalidate) {
        Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(retryFlow, "retryFlow");
        Intrinsics.checkNotNullParameter(invalidate, "invalidate");
        this.f8377h = obj;
        this.f8378i = pagingSource;
        this.f8379j = config;
        this.f8380k = retryFlow;
        this.f8381l = z11;
        this.f8382m = interfaceC2363h1;
        this.f8383n = c2354e1;
        this.f8384o = invalidate;
        if (!(config.f8510f == Integer.MIN_VALUE || pagingSource.mo10983b())) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.f8370a = AbstractC18290b1.m58764b(1, 0, null, 6, null);
        this.f8372c = new AtomicBoolean(false);
        this.f8373d = AbstractC18212i.m58545b(-2, null, null, 6, null);
        this.f8374e = new PageFetcherSnapshotState.Holder(config);
        InterfaceC18526z interfaceC18526zM58199b = JobKt__JobKt.m58199b(null, 1, null);
        this.f8375f = interfaceC18526zM58199b;
        this.f8376g = CancelableChannelFlowKt.m10960a(interfaceC18526zM58199b, new PageFetcherSnapshot$pageEventFlow$1(this, null));
    }

    /* renamed from: l */
    public final void m11046l(AbstractC2396o1 viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        if (viewportHint instanceof AbstractC2396o1.a) {
            this.f8371b = (AbstractC2396o1.a) viewportHint;
        }
        this.f8370a.mo58744b(viewportHint);
    }

    /* renamed from: m */
    public final void m11047m() {
        InterfaceC18512v1.a.m59396a(this.f8375f, null, 1, null);
    }

    /* renamed from: n */
    public final /* synthetic */ Object m11048n(InterfaceC18294d interfaceC18294d, LoadType loadType, Continuation continuation) {
        Object objMo7947a = AbstractC18300f.m58828o(FlowExtKt.m10980b(FlowExtKt.m10982d(interfaceC18294d, new C2306xe29ec4fd(null, this, loadType)), new PageFetcherSnapshot$collectAsGenerationalViewportHints$3(loadType, null))).mo7947a(new C2312a(loadType), continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11049o(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcherSnapshot$currentPagingState$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcherSnapshot$currentPagingState$1 r0 = (androidx.paging.PageFetcherSnapshot$currentPagingState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.PageFetcherSnapshot$currentPagingState$1 r0 = new androidx.paging.PageFetcherSnapshot$currentPagingState$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r1 = r0.L$2
            kotlinx.coroutines.sync.a r1 = (kotlinx.coroutines.sync.InterfaceC18492a) r1
            java.lang.Object r2 = r0.L$1
            androidx.paging.PageFetcherSnapshotState$Holder r2 = (androidx.paging.PageFetcherSnapshotState.Holder) r2
            java.lang.Object r0 = r0.L$0
            androidx.paging.PageFetcherSnapshot r0 = (androidx.paging.PageFetcherSnapshot) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.paging.PageFetcherSnapshotState$Holder r2 = r5.f8374e
            kotlinx.coroutines.sync.a r6 = androidx.paging.PageFetcherSnapshotState.Holder.m11082a(r2)
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r0 = r6.mo12825g(r4, r0)
            if (r0 != r1) goto L56
            return r1
        L56:
            r0 = r5
            r1 = r6
        L58:
            androidx.paging.PageFetcherSnapshotState r6 = androidx.paging.PageFetcherSnapshotState.Holder.m11083b(r2)     // Catch: java.lang.Throwable -> L66
            androidx.paging.o1$a r0 = r0.f8371b     // Catch: java.lang.Throwable -> L66
            androidx.paging.e1 r6 = r6.m11066g(r0)     // Catch: java.lang.Throwable -> L66
            r1.mo12826h(r4)
            return r6
        L66:
            r6 = move-exception
            r1.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.m11049o(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x02c5, code lost:
    
        if (r2.mo11151B(r7, r0) == r1) goto L114;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02ae A[Catch: all -> 0x02c8, TRY_LEAVE, TryCatch #3 {all -> 0x02c8, blocks: (B:110:0x0297, B:112:0x02ae), top: B:132:0x0297 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0188 A[EXC_TOP_SPLITTER, PHI: r2 r3 r5 r6 r7
  0x0188: PHI (r2v23 boolean) = (r2v20 boolean), (r2v27 boolean) binds: [B:54:0x0184, B:25:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r3v2 kotlinx.coroutines.sync.a) = (r3v1 kotlinx.coroutines.sync.a), (r3v6 kotlinx.coroutines.sync.a) binds: [B:54:0x0184, B:25:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r5v16 androidx.paging.PageFetcherSnapshotState$Holder) = (r5v13 androidx.paging.PageFetcherSnapshotState$Holder), (r5v29 androidx.paging.PageFetcherSnapshotState$Holder) binds: [B:54:0x0184, B:25:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r6v10 androidx.paging.b1$b) = (r6v7 androidx.paging.b1$b), (r6v13 androidx.paging.b1$b) binds: [B:54:0x0184, B:25:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r7v7 androidx.paging.PageFetcherSnapshot) = (r7v4 androidx.paging.PageFetcherSnapshot), (r7v9 androidx.paging.PageFetcherSnapshot) binds: [B:54:0x0184, B:25:0x008d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a0 A[Catch: all -> 0x01aa, TryCatch #4 {all -> 0x01aa, blocks: (B:56:0x0188, B:58:0x01a0, B:61:0x01ad, B:63:0x01b6, B:64:0x01bf), top: B:134:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b6 A[Catch: all -> 0x01aa, TryCatch #4 {all -> 0x01aa, blocks: (B:56:0x0188, B:58:0x01a0, B:61:0x01ad, B:63:0x01b6, B:64:0x01bf), top: B:134:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0263  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v33, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.a] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ java.lang.Object m11050p(kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.m11050p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:214:0x0659, code lost:
    
        if (r6.mo12825g(null, r3) != r4) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:199:0x0611, B:202:0x061c], limit reached: 241 */
    /* JADX WARN: Path cross not found for [B:205:0x0621, B:208:0x062b], limit reached: 241 */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04c8 A[Catch: all -> 0x04ee, TRY_LEAVE, TryCatch #7 {all -> 0x04ee, blocks: (B:150:0x04b3, B:152:0x04c8), top: B:250:0x04b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x055f A[Catch: all -> 0x0599, TRY_LEAVE, TryCatch #5 {all -> 0x0599, blocks: (B:173:0x0551, B:175:0x055f), top: B:246:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05b3 A[Catch: all -> 0x008f, TryCatch #8 {all -> 0x008f, blocks: (B:179:0x0590, B:183:0x05a0, B:185:0x05b3, B:187:0x05bf, B:189:0x05c3, B:191:0x05d0, B:190:0x05ca, B:192:0x05d3, B:196:0x0607, B:14:0x0083, B:19:0x00bb), top: B:252:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05c3 A[Catch: all -> 0x008f, TryCatch #8 {all -> 0x008f, blocks: (B:179:0x0590, B:183:0x05a0, B:185:0x05b3, B:187:0x05bf, B:189:0x05c3, B:191:0x05d0, B:190:0x05ca, B:192:0x05d3, B:196:0x0607, B:14:0x0083, B:19:0x00bb), top: B:252:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x05ca A[Catch: all -> 0x008f, TryCatch #8 {all -> 0x008f, blocks: (B:179:0x0590, B:183:0x05a0, B:185:0x05b3, B:187:0x05bf, B:189:0x05c3, B:191:0x05d0, B:190:0x05ca, B:192:0x05d3, B:196:0x0607, B:14:0x0083, B:19:0x00bb), top: B:252:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0291 A[Catch: all -> 0x0247, TryCatch #3 {all -> 0x0247, blocks: (B:46:0x022b, B:72:0x02e7, B:52:0x0241, B:53:0x0246, B:56:0x024b, B:58:0x025e, B:59:0x026b, B:61:0x0275, B:63:0x028e, B:64:0x0291, B:66:0x02ac, B:69:0x02cb, B:71:0x02e4), top: B:243:0x022b }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0331 A[Catch: all -> 0x0351, TRY_LEAVE, TryCatch #0 {all -> 0x0351, blocks: (B:77:0x031c, B:79:0x0331), top: B:237:0x031c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x039a  */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v16, types: [T] */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x062e -> B:222:0x067b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:212:0x0632 -> B:222:0x067b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x0659 -> B:239:0x065c). Please report as a decompilation issue!!! */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ java.lang.Object m11051q(androidx.paging.LoadType r19, androidx.paging.C2367j r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.m11051q(androidx.paging.LoadType, androidx.paging.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: r */
    public final InterfaceC18294d m11052r() {
        return this.f8376g;
    }

    /* renamed from: s */
    public final AbstractC2345b1 m11053s() {
        return this.f8378i;
    }

    /* renamed from: t */
    public final InterfaceC2363h1 m11054t() {
        return this.f8382m;
    }

    /* renamed from: u */
    public final AbstractC2345b1.a m11055u(LoadType loadType, Object obj) {
        return AbstractC2345b1.a.f8469c.m11172a(loadType, obj, loadType == LoadType.REFRESH ? this.f8379j.f8508d : this.f8379j.f8505a, this.f8379j.f8507c);
    }

    /* renamed from: v */
    public final Object m11056v(PageFetcherSnapshotState pageFetcherSnapshotState, LoadType loadType, int i11, int i12) {
        if (i11 == pageFetcherSnapshotState.m11069j(loadType) && !(pageFetcherSnapshotState.m11075p().m11323d(loadType) instanceof AbstractC2397p.a) && i12 < this.f8379j.f8506b) {
            return loadType == LoadType.PREPEND ? ((AbstractC2345b1.b.C23503b) CollectionsKt.first(pageFetcherSnapshotState.m11072m())).m11178e() : ((AbstractC2345b1.b.C23503b) CollectionsKt.last(pageFetcherSnapshotState.m11072m())).m11177d();
        }
        return null;
    }

    /* renamed from: w */
    public final /* synthetic */ Object m11057w(LoadType loadType, AbstractC2396o1 abstractC2396o1, Continuation continuation) throws Throwable {
        if (AbstractC2416y.f8620b[loadType.ordinal()] != 1) {
            if (!(abstractC2396o1 != null)) {
                throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
            }
            this.f8370a.mo58744b(abstractC2396o1);
        } else {
            Object objM11050p = m11050p(continuation);
            if (objM11050p == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objM11050p;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ java.lang.Object m11058x(androidx.paging.PageFetcherSnapshotState r6, androidx.paging.LoadType r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.paging.PageFetcherSnapshot$setLoading$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.paging.PageFetcherSnapshot$setLoading$1 r0 = (androidx.paging.PageFetcherSnapshot$setLoading$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.PageFetcherSnapshot$setLoading$1 r0 = new androidx.paging.PageFetcherSnapshot$setLoading$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.paging.p$b r8 = androidx.paging.AbstractC2397p.b.f8585b
            boolean r6 = r6.m11080u(r7, r8)
            if (r6 == 0) goto L4d
            kotlinx.coroutines.channels.g r6 = r5.f8373d
            androidx.paging.PageEvent$b r2 = new androidx.paging.PageEvent$b
            r4 = 0
            r2.<init>(r7, r4, r8)
            r0.label = r3
            java.lang.Object r6 = r6.mo11151B(r2, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.m11058x(androidx.paging.PageFetcherSnapshotState, androidx.paging.LoadType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: y */
    public final void m11059y(InterfaceC18448n0 interfaceC18448n0) {
        if (this.f8379j.f8510f != Integer.MIN_VALUE) {
            AbstractC18431j.m59116d(interfaceC18448n0, null, null, new PageFetcherSnapshot$startConsumingHints$1(this, null), 3, null);
        }
        AbstractC18431j.m59116d(interfaceC18448n0, null, null, new PageFetcherSnapshot$startConsumingHints$2(this, null), 3, null);
        AbstractC18431j.m59116d(interfaceC18448n0, null, null, new PageFetcherSnapshot$startConsumingHints$3(this, null), 3, null);
    }
}
