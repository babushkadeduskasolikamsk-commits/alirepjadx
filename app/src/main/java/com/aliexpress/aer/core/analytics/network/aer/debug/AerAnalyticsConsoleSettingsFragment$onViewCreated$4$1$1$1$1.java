package com.aliexpress.aer.core.analytics.network.aer.debug;

import android.text.Editable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1$1$1", m58029f = "AerAnalyticsConsoleSettingsFragment.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Editable $it;
    int label;
    final /* synthetic */ AerAnalyticsConsoleSettingsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1$1$1(AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment, Editable editable, Continuation<? super AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1$1$1> continuation) {
        super(1, continuation);
        this.this$0 = aerAnalyticsConsoleSettingsFragment;
        this.$it = editable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment = this.this$0;
        Editable editable = this.$it;
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        aerAnalyticsConsoleSettingsFragment.m20034l5(string);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
