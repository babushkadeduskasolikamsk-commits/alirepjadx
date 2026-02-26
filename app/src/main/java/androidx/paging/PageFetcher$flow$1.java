package androidx.paging;

import androidx.paging.PageFetcher;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"", "Key", "Value", "Landroidx/paging/k1;", "Landroidx/paging/g0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.PageFetcher$flow$1", m58029f = "PageFetcher.kt", m58030i = {}, m58031l = {254}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class PageFetcher$flow$1 extends SuspendLambda implements Function2<InterfaceC2372k1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PageFetcher this$0;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"", "Key", "Value", "Lkotlinx/coroutines/flow/e;", "", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcher$flow$1$1", m58029f = "PageFetcher.kt", m58030i = {}, m58031l = {58, 58}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcher$flow$1$1 */
    public static final class C23011 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC2360g1 $remoteMediatorAccessor;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23011(InterfaceC2360g1 interfaceC2360g1, Continuation continuation) {
            super(2, continuation);
            this.$remoteMediatorAccessor = interfaceC2360g1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            C23011 c23011 = new C23011(this.$remoteMediatorAccessor, completion);
            c23011.L$0 = obj;
            return c23011;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
            return ((C23011) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r7 == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
        
            if (r1.emit(r7, r6) != r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L53
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3a
            L23:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
                androidx.paging.g1 r7 = r6.$remoteMediatorAccessor
                if (r7 == 0) goto L3d
                r6.L$0 = r1
                r6.label = r4
                java.lang.Object r7 = r7.mo11202a(r6)
                if (r7 != r0) goto L3a
                goto L52
            L3a:
                androidx.paging.RemoteMediator$InitializeAction r7 = (androidx.paging.RemoteMediator.InitializeAction) r7
                goto L3e
            L3d:
                r7 = r2
            L3e:
                androidx.paging.RemoteMediator$InitializeAction r5 = androidx.paging.RemoteMediator.InitializeAction.LAUNCH_INITIAL_REFRESH
                if (r7 != r5) goto L43
                goto L44
            L43:
                r4 = 0
            L44:
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                r6.L$0 = r2
                r6.label = r3
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L53
            L52:
                return r0
            L53:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher$flow$1.C23011.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m57991d2 = {"", "Key", "Value", "Landroidx/paging/PageFetcher$a;", "previousGeneration", "", "triggerRemoteRefresh", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcher$flow$1$2", m58029f = "PageFetcher.kt", m58030i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, m58031l = {UCCore.DELETE_CORE_POLICY_ALL, 66, 69}, m58032m = "invokeSuspend", m58033n = {"previousGeneration", "pagingSource", "triggerRemoteRefresh", "previousGeneration", "pagingSource", "triggerRemoteRefresh", "previousGeneration", "pagingSource", "triggerRemoteRefresh"}, m58034s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    /* renamed from: androidx.paging.PageFetcher$flow$1$2 */
    public static final class C23022 extends SuspendLambda implements Function3<PageFetcher.C2299a, Boolean, Continuation<? super PageFetcher.C2299a>, Object> {
        final /* synthetic */ InterfaceC2360g1 $remoteMediatorAccessor;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        private /* synthetic */ boolean Z$0;
        int label;

        @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003¢\u0006\u0002\b\u0005"}, m57991d2 = {"<anonymous>", "", "Key", "", "Value", "invoke"}, m57992k = 3, m57993mv = {1, 4, 2})
        /* renamed from: androidx.paging.PageFetcher$flow$1$2$1, reason: invalid class name */
        public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
            public AnonymousClass1(PageFetcher pageFetcher) {
                super(0, pageFetcher, PageFetcher.class, "refresh", "refresh()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((PageFetcher) this.receiver).m11030l();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23022(InterfaceC2360g1 interfaceC2360g1, Continuation continuation) {
            super(3, continuation);
            this.$remoteMediatorAccessor = interfaceC2360g1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable PageFetcher.C2299a c2299a, boolean z11, @NotNull Continuation<? super PageFetcher.C2299a> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            C23022 c23022 = PageFetcher$flow$1.this.new C23022(this.$remoteMediatorAccessor, continuation);
            c23022.L$0 = c2299a;
            c23022.Z$0 = z11;
            return c23022;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PageFetcher.C2299a c2299a, Boolean bool, Continuation<? super PageFetcher.C2299a> continuation) {
            return ((C23022) create(c2299a, bool.booleanValue(), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00e3  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00f3 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0138  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0143  */
        /* JADX WARN: Type inference failed for: r7v9, types: [T, androidx.paging.b1] */
        /* JADX WARN: Type inference failed for: r8v4, types: [T, androidx.paging.b1] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b6 -> B:29:0x00b7). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 385
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher$flow$1.C23022.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* renamed from: androidx.paging.PageFetcher$flow$1$a */
    public static final class C2303a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC2372k1 f8369a;

        public C2303a(InterfaceC2372k1 interfaceC2372k1) {
            this.f8369a = interfaceC2372k1;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public Object emit(Object obj, Continuation continuation) {
            Object objMo11151B = this.f8369a.mo11151B((C2359g0) obj, continuation);
            return objMo11151B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcher$flow$1(PageFetcher pageFetcher, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pageFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        PageFetcher$flow$1 pageFetcher$flow$1 = new PageFetcher$flow$1(this.this$0, completion);
        pageFetcher$flow$1.L$0 = obj;
        return pageFetcher$flow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2372k1 interfaceC2372k1, Continuation<? super Unit> continuation) {
        return ((PageFetcher$flow$1) create(interfaceC2372k1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC2372k1 interfaceC2372k1 = (InterfaceC2372k1) this.L$0;
            PageFetcher.m11022d(this.this$0);
            InterfaceC18294d interfaceC18294dM10982d = FlowExtKt.m10982d(AbstractC18300f.m58839z(FlowExtKt.m10981c(AbstractC18300f.m58800X(this.this$0.f8353a.m10961a(), new C23011(null, null)), null, new C23022(null, null))), new PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1(null, this, null));
            C2303a c2303a = new C2303a(interfaceC2372k1);
            this.label = 1;
            if (interfaceC18294dM10982d.mo7947a(c2303a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
