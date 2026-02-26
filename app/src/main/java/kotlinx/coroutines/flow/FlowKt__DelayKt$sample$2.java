package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.AbstractC18330l;
import kotlinx.coroutines.selects.SelectImplementation;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"T", "Lkotlinx/coroutines/n0;", "Lkotlinx/coroutines/flow/e;", "downstream", "", "<anonymous>", "(Lkotlinx/coroutines/n0;Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", m58029f = "Delay.kt", m58030i = {0, 0, 0, 0}, m58031l = {412}, m58032m = "invokeSuspend", m58033n = {"downstream", "values", "lastValue", "ticker"}, m58034s = {"L$0", "L$1", "L$2", "L$3"})
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n54#2,5:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n*L\n278#1:408,5\n*E\n"})
/* loaded from: classes6.dex */
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements Function3<InterfaceC18448n0, InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ InterfaceC18294d $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2(long j11, InterfaceC18294d interfaceC18294d, Continuation<? super FlowKt__DelayKt$sample$2> continuation) {
        super(3, continuation);
        this.$periodMillis = j11;
        this.$this_sample = interfaceC18294d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ReceiveChannel receiveChannel;
        ReceiveChannel receiveChannelM58781E;
        Ref.ObjectRef objectRef;
        InterfaceC18297e interfaceC18297e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
            InterfaceC18297e interfaceC18297e2 = (InterfaceC18297e) this.L$1;
            ReceiveChannel receiveChannelM58528d = ProduceKt.m58528d(interfaceC18448n0, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1, null);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            receiveChannel = receiveChannelM58528d;
            receiveChannelM58781E = AbstractC18300f.m58781E(interfaceC18448n0, this.$periodMillis);
            objectRef = objectRef2;
            interfaceC18297e = interfaceC18297e2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            receiveChannelM58781E = (ReceiveChannel) this.L$3;
            objectRef = (Ref.ObjectRef) this.L$2;
            receiveChannel = (ReceiveChannel) this.L$1;
            interfaceC18297e = (InterfaceC18297e) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (objectRef.element != AbstractC18330l.f53562c) {
            SelectImplementation selectImplementation = new SelectImplementation(get$context());
            selectImplementation.mo59282g(receiveChannel.mo58446t(), new FlowKt__DelayKt$sample$2$1$1(objectRef, receiveChannelM58781E, null));
            selectImplementation.mo59282g(receiveChannelM58781E.mo58442r(), new FlowKt__DelayKt$sample$2$1$2(objectRef, interfaceC18297e, null));
            this.L$0 = interfaceC18297e;
            this.L$1 = receiveChannel;
            this.L$2 = objectRef;
            this.L$3 = receiveChannelM58781E;
            this.label = 1;
            if (selectImplementation.m59286p(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, continuation);
        flowKt__DelayKt$sample$2.L$0 = interfaceC18448n0;
        flowKt__DelayKt$sample$2.L$1 = interfaceC18297e;
        return flowKt__DelayKt$sample$2.invokeSuspend(Unit.INSTANCE);
    }
}
