package fusion.biz.common.time;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "fusion.biz.common.time.Timer$eval$1", m58029f = "Timer.kt", m58030i = {1}, m58031l = {C23082f.HIGH_LIMITED_APP_NUM, 37}, m58032m = "invokeSuspend", m58033n = {"currentStep"}, m58034s = {"I$0"})
@SourceDebugExtension({"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\nfusion/biz/common/time/Timer$eval$1\n+ 2 FusionRenderTransaction.kt\ncom/fusion/FusionRenderTransactionKt\n*L\n1#1,43:1\n120#2,8:44\n*S KotlinDebug\n*F\n+ 1 Timer.kt\nfusion/biz/common/time/Timer$eval$1\n*L\n34#1:44,8\n*E\n"})
/* loaded from: classes3.dex */
public final class Timer$eval$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionFunction.Args $args;
    final /* synthetic */ InterfaceC18448n0 $coroutineScope;
    final /* synthetic */ long $initialDelayMillis;
    final /* synthetic */ long $maxStepsCount;
    final /* synthetic */ FusionScope $scope;
    final /* synthetic */ Long $stepDelay;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Timer$eval$1(long j11, InterfaceC18448n0 interfaceC18448n0, long j12, Long l11, FusionFunction.Args args, FusionScope fusionScope, Continuation<? super Timer$eval$1> continuation) {
        super(2, continuation);
        this.$initialDelayMillis = j11;
        this.$coroutineScope = interfaceC18448n0;
        this.$maxStepsCount = j12;
        this.$stepDelay = l11;
        this.$args = args;
        this.$scope = fusionScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new Timer$eval$1(this.$initialDelayMillis, this.$coroutineScope, this.$maxStepsCount, this.$stepDelay, this.$args, this.$scope, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58190b(r5, r9) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58190b(r5, r9) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0063 -> B:7:0x0014). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            int r1 = r9.I$0
            kotlin.ResultKt.throwOnFailure(r10)
        L14:
            r10 = r1
            goto L31
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L30
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            long r5 = r9.$initialDelayMillis
            r9.label = r4
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.m58190b(r5, r9)
            if (r10 != r0) goto L30
            goto L65
        L30:
            r10 = 0
        L31:
            kotlinx.coroutines.n0 r1 = r9.$coroutineScope
            boolean r1 = kotlinx.coroutines.AbstractC18452o0.m59187h(r1)
            if (r1 == 0) goto L6b
            long r5 = (long) r10
            long r7 = r9.$maxStepsCount
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 >= 0) goto L6b
            int r1 = r10 + 1
            com.fusion.functions.FusionFunction$Args r10 = r9.$args
            com.fusion.nodes.FusionScope r5 = r9.$scope
            com.fusion.g$a r6 = com.fusion.C8775g.f27107e
            com.fusion.g r6 = r6.m32936b(r2)
            r10.m32868b(r4, r5)     // Catch: java.lang.Throwable -> L66
            r6.m32932f()     // Catch: java.lang.Throwable -> L66
            r6.m32930a()
            java.lang.Long r10 = r9.$stepDelay
            long r5 = r10.longValue()
            r9.I$0 = r1
            r9.label = r3
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.m58190b(r5, r9)
            if (r10 != r0) goto L14
        L65:
            return r0
        L66:
            r10 = move-exception
            r6.m32930a()
            throw r10
        L6b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.biz.common.time.Timer$eval$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((Timer$eval$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
