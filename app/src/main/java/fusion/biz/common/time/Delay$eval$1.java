package fusion.biz.common.time;

import com.fusion.C8775g;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "fusion.biz.common.time.Delay$eval$1", m58029f = "Delay.kt", m58030i = {}, m58031l = {C23082f.HIGH_LIMITED_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nfusion/biz/common/time/Delay$eval$1\n+ 2 FusionRenderTransaction.kt\ncom/fusion/FusionRenderTransactionKt\n*L\n1#1,40:1\n120#2,8:41\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nfusion/biz/common/time/Delay$eval$1\n*L\n32#1:41,8\n*E\n"})
/* loaded from: classes3.dex */
public final class Delay$eval$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionFunction.Args $args;
    final /* synthetic */ long $milliseconds;
    final /* synthetic */ FusionScope $scope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Delay$eval$1(long j11, FusionFunction.Args args, FusionScope fusionScope, Continuation<? super Delay$eval$1> continuation) {
        super(2, continuation);
        this.$milliseconds = j11;
        this.$args = args;
        this.$scope = fusionScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new Delay$eval$1(this.$milliseconds, this.$args, this.$scope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            long j11 = this.$milliseconds;
            this.label = 1;
            if (DelayKt.m58190b(j11, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FusionFunction.Args args = this.$args;
        FusionScope fusionScope = this.$scope;
        C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
        try {
            args.m32868b(1, fusionScope);
            Unit unit = Unit.INSTANCE;
            c8775gM32936b.m32932f();
            c8775gM32936b.m32930a();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            c8775gM32936b.m32930a();
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((Delay$eval$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
