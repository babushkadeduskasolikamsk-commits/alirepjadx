package com.aliexpress.aer.core.analytics.network.p070ut.debug;

import android.text.Editable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KMutableProperty0;

@Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$setupWithDataSync$1$1$1$1", m58029f = "UtConsoleSettingsFragment.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class UtConsoleSettingsFragment$setupWithDataSync$1$1$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Editable $it;
    final /* synthetic */ KMutableProperty0<String> $property;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtConsoleSettingsFragment$setupWithDataSync$1$1$1$1(KMutableProperty0<String> kMutableProperty0, Editable editable, Continuation<? super UtConsoleSettingsFragment$setupWithDataSync$1$1$1$1> continuation) {
        super(1, continuation);
        this.$property = kMutableProperty0;
        this.$it = editable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UtConsoleSettingsFragment$setupWithDataSync$1$1$1$1(this.$property, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$property.set(UtConsoleSettingsFragment.m20085r5(this.$it));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((UtConsoleSettingsFragment$setupWithDataSync$1$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
