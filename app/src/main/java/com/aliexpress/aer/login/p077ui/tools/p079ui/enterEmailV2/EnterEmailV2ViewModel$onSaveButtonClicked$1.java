package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2;

import cl.AbstractC3707a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.InterfaceC6962g;
import com.aliexpress.aer.login.tools.AbstractC5751b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2ViewModel$onSaveButtonClicked$1", m58029f = "EnterEmailV2ViewModel.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nEnterEmailV2ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterEmailV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2ViewModel$onSaveButtonClicked$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,152:1\n230#2,5:153\n*S KotlinDebug\n*F\n+ 1 EnterEmailV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2ViewModel$onSaveButtonClicked$1\n*L\n48#1:153,5\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterEmailV2ViewModel$onSaveButtonClicked$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EnterEmailV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailV2ViewModel$onSaveButtonClicked$1(EnterEmailV2ViewModel enterEmailV2ViewModel, Continuation<? super EnterEmailV2ViewModel$onSaveButtonClicked$1> continuation) {
        super(2, continuation);
        this.this$0 = enterEmailV2ViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterEmailV2ViewModel$onSaveButtonClicked$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String string = StringsKt.trim((CharSequence) this.this$0.f21957j).toString();
        if (AbstractC5751b.m23197a(string)) {
            this.this$0.m26561i0(string);
            this.this$0.f21954g.mo25998a("email");
            return Unit.INSTANCE;
        }
        InterfaceC18369w0 interfaceC18369w0 = this.this$0.f21955h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, new InterfaceC6962g.a.C23656a(null, AbstractC3707a.c.f12637a, 1, null)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((EnterEmailV2ViewModel$onSaveButtonClicked$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
