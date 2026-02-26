package androidx.paging;

import com.alibaba.wireless.security.SecExceptionCode;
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
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"", "Key", "Value", "Landroidx/paging/k1;", "Landroidx/paging/PageEvent;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", m58029f = "PageFetcherSnapshot.kt", m58030i = {0, 0, 0, 0, 1, 2, 2, 2}, m58031l = {595, 160, SecExceptionCode.SEC_ERROR_SIGNATURE_DATA_FILE_MISMATCH}, m58032m = "invokeSuspend", m58033n = {"$this$cancelableChannelFlow", "it", "this_$iv", "$this$withLock$iv$iv", "$this$cancelableChannelFlow", "$this$cancelableChannelFlow", "this_$iv", "$this$withLock$iv$iv"}, m58034s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
public final class PageFetcherSnapshot$pageEventFlow$1 extends SuspendLambda implements Function2<InterfaceC2372k1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PageFetcherSnapshot this$0;

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "Key", "Value", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", m58029f = "PageFetcherSnapshot.kt", m58030i = {}, m58031l = {589}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2 */
    public static final class C23132 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC2372k1 $this_cancelableChannelFlow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23132(InterfaceC2372k1 interfaceC2372k1, Continuation continuation) {
            super(2, continuation);
            this.$this_cancelableChannelFlow = interfaceC2372k1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return PageFetcherSnapshot$pageEventFlow$1.this.new C23132(this.$this_cancelableChannelFlow, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C23132) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18294d interfaceC18294dM58829p = AbstractC18300f.m58829p(PageFetcherSnapshot$pageEventFlow$1.this.this$0.f8373d);
                C2308x5e48bbd2 c2308x5e48bbd2 = new C2308x5e48bbd2(this);
                this.label = 1;
                if (interfaceC18294dM58829p.mo7947a(c2308x5e48bbd2, this) == coroutine_suspended) {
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

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "Key", "Value", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", m58029f = "PageFetcherSnapshot.kt", m58030i = {}, m58031l = {589}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3 */
    public static final class C23143 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC18210g $retryChannel;
        int label;

        /* renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3$a */
        public static final class a implements InterfaceC18297e {
            public a() {
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            public Object emit(Object obj, Continuation continuation) {
                C23143.this.$retryChannel.offer((Unit) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23143(InterfaceC18210g interfaceC18210g, Continuation continuation) {
            super(2, continuation);
            this.$retryChannel = interfaceC18210g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return PageFetcherSnapshot$pageEventFlow$1.this.new C23143(this.$retryChannel, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C23143) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18294d interfaceC18294d = PageFetcherSnapshot$pageEventFlow$1.this.this$0.f8380k;
                a aVar = new a();
                this.label = 1;
                if (interfaceC18294d.mo7947a(aVar, this) == coroutine_suspended) {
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

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "Key", "Value", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", m58029f = "PageFetcherSnapshot.kt", m58030i = {}, m58031l = {589}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4 */
    public static final class C23154 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC18210g $retryChannel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23154(InterfaceC18210g interfaceC18210g, Continuation continuation) {
            super(2, continuation);
            this.$retryChannel = interfaceC18210g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            C23154 c23154 = PageFetcherSnapshot$pageEventFlow$1.this.new C23154(this.$retryChannel, completion);
            c23154.L$0 = obj;
            return c23154;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C23154) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
                InterfaceC18294d interfaceC18294dM58829p = AbstractC18300f.m58829p(this.$retryChannel);
                C2309xd8884410 c2309xd8884410 = new C2309xd8884410(this, interfaceC18448n0);
                this.label = 1;
                if (interfaceC18294dM58829p.mo7947a(c2309xd8884410, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcherSnapshot$pageEventFlow$1(PageFetcherSnapshot pageFetcherSnapshot, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pageFetcherSnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        PageFetcherSnapshot$pageEventFlow$1 pageFetcherSnapshot$pageEventFlow$1 = new PageFetcherSnapshot$pageEventFlow$1(this.this$0, completion);
        pageFetcherSnapshot$pageEventFlow$1.L$0 = obj;
        return pageFetcherSnapshot$pageEventFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2372k1 interfaceC2372k1, Continuation<? super Unit> continuation) {
        return ((PageFetcherSnapshot$pageEventFlow$1) create(interfaceC2372k1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot$pageEventFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
