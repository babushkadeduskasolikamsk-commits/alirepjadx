package androidx.paging;

import androidx.paging.AbstractC2397p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "Key", "Value", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.LivePagedList$invalidate$1", m58029f = "LivePagedList.kt", m58030i = {0, 1, 1}, m58031l = {79, 86}, m58032m = "invokeSuspend", m58033n = {"pagingSource", "pagingSource", "lastKey"}, m58034s = {"L$0", "L$0", "L$1"})
/* loaded from: classes3.dex */
final class LivePagedList$invalidate$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AbstractC2391n this$0;

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "Key", "Value", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.LivePagedList$invalidate$1$1", m58029f = "LivePagedList.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.LivePagedList$invalidate$1$1 */
    public static final class C22931 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        public C22931(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return LivePagedList$invalidate$1.this.new C22931(completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C22931) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LivePagedList$invalidate$1.this.getClass();
            AbstractC2391n.m11292t(null).mo10969p(LoadType.REFRESH, AbstractC2397p.b.f8585b);
            return Unit.INSTANCE;
        }
    }

    public LivePagedList$invalidate$1(AbstractC2391n abstractC2391n, Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new LivePagedList$invalidate$1(null, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LivePagedList$invalidate$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r14.L$1
            java.lang.Object r1 = r14.L$0
            androidx.paging.b1 r1 = (androidx.paging.AbstractC2345b1) r1
            kotlin.ResultKt.throwOnFailure(r15)
            r13 = r0
        L19:
            r6 = r1
            goto L82
        L1b:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L23:
            java.lang.Object r1 = r14.L$0
            androidx.paging.b1 r1 = (androidx.paging.AbstractC2345b1) r1
            kotlin.ResultKt.throwOnFailure(r15)
            goto L63
        L2b:
            kotlin.ResultKt.throwOnFailure(r15)
            androidx.paging.PagedList r15 = androidx.paging.AbstractC2391n.m11292t(r4)
            androidx.paging.b1 r15 = r15.mo10968i()
            kotlin.jvm.functions.Function0 r1 = androidx.paging.AbstractC2391n.m11289q(r4)
            r15.m11168h(r1)
            kotlin.jvm.functions.Function0 r15 = androidx.paging.AbstractC2391n.m11295w(r4)
            java.lang.Object r15 = r15.invoke()
            androidx.paging.b1 r15 = (androidx.paging.AbstractC2345b1) r15
            kotlin.jvm.functions.Function0 r1 = androidx.paging.AbstractC2391n.m11289q(r4)
            r15.m11167g(r1)
            kotlinx.coroutines.i0 r1 = androidx.paging.AbstractC2391n.m11294v(r4)
            androidx.paging.LivePagedList$invalidate$1$1 r5 = new androidx.paging.LivePagedList$invalidate$1$1
            r5.<init>(r4)
            r14.L$0 = r15
            r14.label = r3
            java.lang.Object r1 = kotlinx.coroutines.AbstractC18380h.m58946g(r1, r5, r14)
            if (r1 != r0) goto L62
            goto L7e
        L62:
            r1 = r15
        L63:
            androidx.paging.PagedList r15 = androidx.paging.AbstractC2391n.m11292t(r4)
            java.lang.Object r15 = r15.mo10967f()
            androidx.paging.AbstractC2391n.m11290r(r4)
            androidx.paging.b1$a r3 = androidx.paging.AbstractC2351d1.m11185a(r4, r15)
            r14.L$0 = r1
            r14.L$1 = r15
            r14.label = r2
            java.lang.Object r2 = r1.mo10985f(r3, r14)
            if (r2 != r0) goto L7f
        L7e:
            return r0
        L7f:
            r13 = r15
            r15 = r2
            goto L19
        L82:
            androidx.paging.b1$b r15 = (androidx.paging.AbstractC2345b1.b) r15
            boolean r0 = r15 instanceof androidx.paging.AbstractC2345b1.b.a
            if (r0 == 0) goto L9d
            androidx.paging.PagedList r0 = androidx.paging.AbstractC2391n.m11292t(r4)
            androidx.paging.LoadType r1 = androidx.paging.LoadType.REFRESH
            androidx.paging.p$a r2 = new androidx.paging.p$a
            androidx.paging.b1$b$a r15 = (androidx.paging.AbstractC2345b1.b.a) r15
            java.lang.Throwable r15 = r15.m11173a()
            r2.<init>(r15)
            r0.mo10969p(r1, r2)
            goto Lcb
        L9d:
            boolean r0 = r15 instanceof androidx.paging.AbstractC2345b1.b.C23503b
            if (r0 == 0) goto Lcb
            androidx.paging.PagedList$Companion r5 = androidx.paging.PagedList.f8420f
            r7 = r15
            androidx.paging.b1$b$b r7 = (androidx.paging.AbstractC2345b1.b.C23503b) r7
            kotlinx.coroutines.n0 r8 = androidx.paging.AbstractC2391n.m11291s(r4)
            kotlinx.coroutines.i0 r9 = androidx.paging.AbstractC2391n.m11294v(r4)
            kotlinx.coroutines.i0 r10 = androidx.paging.AbstractC2391n.m11293u(r4)
            androidx.paging.AbstractC2391n.m11288p(r4)
            androidx.paging.AbstractC2391n.m11290r(r4)
            r12 = 0
            r11 = 0
            androidx.paging.PagedList r15 = r5.m11111a(r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.paging.PagedList r0 = androidx.paging.AbstractC2391n.m11292t(r4)
            androidx.paging.AbstractC2391n.m11297y(r4, r0, r15)
            androidx.paging.AbstractC2391n.m11287A(r4, r15)
            androidx.paging.AbstractC2391n.m11298z(r4, r15)
        Lcb:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.LivePagedList$invalidate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
