package androidx.paging;

import androidx.paging.PageEvent;
import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"", "Key", "Value", "Landroidx/paging/k1;", "Landroidx/paging/PageEvent;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.PageFetcher$injectRemoteEvents$1", m58029f = "PageFetcher.kt", m58030i = {}, m58031l = {253}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class PageFetcher$injectRemoteEvents$1 extends SuspendLambda implements Function2<InterfaceC2372k1, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC2360g1 $accessor;
    final /* synthetic */ PageFetcherSnapshot $this_injectRemoteEvents;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\b\u0010\t"}, m57991d2 = {"", "Key", "Value", "Landroidx/paging/LoadType;", "type", "Landroidx/paging/p;", "state", "", "invoke", "(Landroidx/paging/LoadType;Landroidx/paging/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchIfValid"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcher$injectRemoteEvents$1$1", m58029f = "PageFetcher.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$1 */
    public static final class C23041 extends SuspendLambda implements Function3<LoadType, AbstractC2397p, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC2372k1 $this_simpleChannelFlow;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23041(InterfaceC2372k1 interfaceC2372k1, Continuation continuation) {
            super(3, continuation);
            this.$this_simpleChannelFlow = interfaceC2372k1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull LoadType type, @NotNull AbstractC2397p state, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            C23041 c23041 = new C23041(this.$this_simpleChannelFlow, continuation);
            c23041.L$0 = type;
            c23041.L$1 = state;
            return c23041;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull LoadType loadType, @NotNull AbstractC2397p abstractC2397p, @NotNull Continuation<? super Unit> continuation) {
            return ((C23041) create(loadType, abstractC2397p, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                LoadType loadType = (LoadType) this.L$0;
                AbstractC2397p abstractC2397p = (AbstractC2397p) this.L$1;
                if (PageEvent.C2296b.f8349d.m11018a(abstractC2397p, true)) {
                    InterfaceC2372k1 interfaceC2372k1 = this.$this_simpleChannelFlow;
                    PageEvent.C2296b c2296b = new PageEvent.C2296b(loadType, true, abstractC2397p);
                    this.L$0 = null;
                    this.label = 1;
                    if (interfaceC2372k1.mo11151B(c2296b, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    @DebugMetadata(m58028c = "androidx.paging.PageFetcher$injectRemoteEvents$1$2", m58029f = "PageFetcher.kt", m58030i = {}, m58031l = {253}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$2 */
    public static final class C23052 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ C23041 $dispatchIfValid$1;
        final /* synthetic */ C2406t $loadStates;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23052(C2406t c2406t, C23041 c23041, Continuation continuation) {
            super(2, continuation);
            this.$loadStates = c2406t;
            this.$dispatchIfValid$1 = c23041;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return PageFetcher$injectRemoteEvents$1.this.new C23052(this.$loadStates, this.$dispatchIfValid$1, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C23052) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.paging.r] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = C2402r.f8591e.m11328a();
                InterfaceC18308h1 state = PageFetcher$injectRemoteEvents$1.this.$accessor.getState();
                C2297x43858827 c2297x43858827 = new C2297x43858827(this, objectRef);
                this.label = 1;
                if (state.mo7947a(c2297x43858827, this) == coroutine_suspended) {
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
    public PageFetcher$injectRemoteEvents$1(PageFetcherSnapshot pageFetcherSnapshot, InterfaceC2360g1 interfaceC2360g1, Continuation continuation) {
        super(2, continuation);
        this.$this_injectRemoteEvents = pageFetcherSnapshot;
        this.$accessor = interfaceC2360g1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        PageFetcher$injectRemoteEvents$1 pageFetcher$injectRemoteEvents$1 = new PageFetcher$injectRemoteEvents$1(this.$this_injectRemoteEvents, this.$accessor, completion);
        pageFetcher$injectRemoteEvents$1.L$0 = obj;
        return pageFetcher$injectRemoteEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2372k1 interfaceC2372k1, Continuation<? super Unit> continuation) {
        return ((PageFetcher$injectRemoteEvents$1) create(interfaceC2372k1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC2372k1 interfaceC2372k1 = (InterfaceC2372k1) this.L$0;
            C2406t c2406t = new C2406t();
            AbstractC18431j.m59116d(interfaceC2372k1, null, null, new C23052(c2406t, new C23041(interfaceC2372k1, null), null), 3, null);
            InterfaceC18294d interfaceC18294dM11052r = this.$this_injectRemoteEvents.m11052r();
            C2298x8e1fc4b5 c2298x8e1fc4b5 = new C2298x8e1fc4b5(this, interfaceC2372k1, c2406t);
            this.label = 1;
            if (interfaceC18294dM11052r.mo7947a(c2298x8e1fc4b5, this) == coroutine_suspended) {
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
