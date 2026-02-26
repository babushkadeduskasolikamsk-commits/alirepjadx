package com.fusion.datetime.runtime.functions;

import com.fusion.datetime.identifiers.TimerPrecision;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.InterfaceC18791a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "com.fusion.datetime.runtime.functions.RemainingDuration$eval$1", m58029f = "RemainingDuration.kt", m58030i = {}, m58031l = {33, C16177c9.f47435L}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RemainingDuration$eval$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18791a $observer;
    final /* synthetic */ TimerPrecision $precision;
    int label;

    /* renamed from: com.fusion.datetime.runtime.functions.RemainingDuration$eval$1$a */
    public /* synthetic */ class C8563a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26568a;

        static {
            int[] iArr = new int[TimerPrecision.values().length];
            try {
                iArr[TimerPrecision.Minutes.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f26568a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemainingDuration$eval$1(TimerPrecision timerPrecision, InterfaceC18791a interfaceC18791a, Continuation<? super RemainingDuration$eval$1> continuation) {
        super(2, continuation);
        this.$precision = timerPrecision;
        this.$observer = interfaceC18791a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RemainingDuration$eval$1(this.$precision, this.$observer, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58191c(r1, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58191c(r3, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L1b:
            kotlin.ResultKt.throwOnFailure(r6)
            com.fusion.datetime.identifiers.TimerPrecision r6 = r5.$precision
            int[] r1 = com.fusion.datetime.runtime.functions.RemainingDuration$eval$1.C8563a.f26568a
            int r6 = r6.ordinal()
            r6 = r1[r6]
            if (r6 != r3) goto L3b
            kotlin.time.Duration$Companion r6 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r6 = kotlin.time.DurationUnit.MINUTES
            long r1 = kotlin.time.DurationKt.toDuration(r3, r6)
            r5.label = r3
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.m58191c(r1, r5)
            if (r6 != r0) goto L4c
            goto L4b
        L3b:
            kotlin.time.Duration$Companion r6 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r6 = kotlin.time.DurationUnit.SECONDS
            long r3 = kotlin.time.DurationKt.toDuration(r3, r6)
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.m58191c(r3, r5)
            if (r6 != r0) goto L4c
        L4b:
            return r0
        L4c:
            kw.a r6 = r5.$observer
            r6.mo32434a()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fusion.datetime.runtime.functions.RemainingDuration$eval$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((RemainingDuration$eval$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
