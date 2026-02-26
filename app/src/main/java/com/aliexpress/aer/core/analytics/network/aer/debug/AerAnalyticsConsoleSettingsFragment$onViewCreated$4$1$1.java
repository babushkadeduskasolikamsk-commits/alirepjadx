package com.aliexpress.aer.core.analytics.network.aer.debug;

import android.text.Editable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.selects.AbstractC18477b;
import kotlinx.coroutines.selects.SelectImplementation;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1", m58029f = "AerAnalyticsConsoleSettingsFragment.kt", m58030i = {}, m58031l = {154}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nAerAnalyticsConsoleSettingsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerAnalyticsConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/aer/debug/AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,149:1\n54#2,5:150\n*S KotlinDebug\n*F\n+ 1 AerAnalyticsConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/aer/debug/AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1\n*L\n82#1:150,5\n*E\n"})
/* loaded from: classes4.dex */
public final class AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Editable $it;
    int label;
    final /* synthetic */ AerAnalyticsConsoleSettingsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1(AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment, Editable editable, Continuation<? super AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aerAnalyticsConsoleSettingsFragment;
        this.$it = editable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment = this.this$0;
            Editable editable = this.$it;
            SelectImplementation selectImplementation = new SelectImplementation(get$context());
            AbstractC18477b.m59299a(selectImplementation, 500L, new AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1$1$1(aerAnalyticsConsoleSettingsFragment, editable, null));
            this.label = 1;
            if (selectImplementation.m59286p(this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
