package androidx.view;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"T", "Landroidx/lifecycle/z;", "", "<anonymous>", "(Landroidx/lifecycle/z;)V"}, m57992k = 3, m57993mv = {1, 8, 0})
@DebugMetadata(m58028c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", m58029f = "FlowLiveData.kt", m58030i = {}, m58031l = {80}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
final class FlowLiveDataConversions$asLiveData$1 extends SuspendLambda implements Function2<InterfaceC2184z, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18294d $this_asLiveData;
    private /* synthetic */ Object L$0;
    int label;

    /* renamed from: androidx.lifecycle.FlowLiveDataConversions$asLiveData$1$a */
    public static final class C2119a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC2184z f7727a;

        public C2119a(InterfaceC2184z interfaceC2184z) {
            this.f7727a = interfaceC2184z;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public final Object emit(Object obj, Continuation continuation) {
            Object objEmit = this.f7727a.emit(obj, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLiveDataConversions$asLiveData$1(InterfaceC18294d interfaceC18294d, Continuation<? super FlowLiveDataConversions$asLiveData$1> continuation) {
        super(2, continuation);
        this.$this_asLiveData = interfaceC18294d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FlowLiveDataConversions$asLiveData$1 flowLiveDataConversions$asLiveData$1 = new FlowLiveDataConversions$asLiveData$1(this.$this_asLiveData, continuation);
        flowLiveDataConversions$asLiveData$1.L$0 = obj;
        return flowLiveDataConversions$asLiveData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC2184z interfaceC2184z, @Nullable Continuation<? super Unit> continuation) {
        return ((FlowLiveDataConversions$asLiveData$1) create(interfaceC2184z, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC2184z interfaceC2184z = (InterfaceC2184z) this.L$0;
            InterfaceC18294d interfaceC18294d = this.$this_asLiveData;
            C2119a c2119a = new C2119a(interfaceC2184z);
            this.label = 1;
            if (interfaceC18294d.mo7947a(c2119a, this) == coroutine_suspended) {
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
