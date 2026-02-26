package com.aliexpress.aer.core.analytics.network.p070ut.debug;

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
import kotlin.reflect.KMutableProperty0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.selects.AbstractC18477b;
import kotlinx.coroutines.selects.SelectImplementation;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$setupWithDataSync$1$1", m58029f = "UtConsoleSettingsFragment.kt", m58030i = {}, m58031l = {166}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nUtConsoleSettingsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UtConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsFragment$setupWithDataSync$1$1\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,161:1\n54#2,5:162\n*S KotlinDebug\n*F\n+ 1 UtConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsFragment$setupWithDataSync$1$1\n*L\n109#1:162,5\n*E\n"})
/* loaded from: classes4.dex */
public final class UtConsoleSettingsFragment$setupWithDataSync$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Editable $it;
    final /* synthetic */ KMutableProperty0<String> $property;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtConsoleSettingsFragment$setupWithDataSync$1$1(KMutableProperty0<String> kMutableProperty0, Editable editable, Continuation<? super UtConsoleSettingsFragment$setupWithDataSync$1$1> continuation) {
        super(2, continuation);
        this.$property = kMutableProperty0;
        this.$it = editable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UtConsoleSettingsFragment$setupWithDataSync$1$1(this.$property, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            KMutableProperty0<String> kMutableProperty0 = this.$property;
            Editable editable = this.$it;
            SelectImplementation selectImplementation = new SelectImplementation(get$context());
            AbstractC18477b.m59299a(selectImplementation, 500L, new UtConsoleSettingsFragment$setupWithDataSync$1$1$1$1(kMutableProperty0, editable, null));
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
        return ((UtConsoleSettingsFragment$setupWithDataSync$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
