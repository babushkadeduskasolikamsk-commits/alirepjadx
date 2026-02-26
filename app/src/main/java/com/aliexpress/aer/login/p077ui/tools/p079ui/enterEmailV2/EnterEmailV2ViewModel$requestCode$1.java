package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2;

import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.InterfaceC6962g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import uk.InterfaceC22258c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2ViewModel$requestCode$1", m58029f = "EnterEmailV2ViewModel.kt", m58030i = {}, m58031l = {91}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nEnterEmailV2ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterEmailV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2ViewModel$requestCode$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,152:1\n230#2,5:153\n*S KotlinDebug\n*F\n+ 1 EnterEmailV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2ViewModel$requestCode$1\n*L\n90#1:153,5\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterEmailV2ViewModel$requestCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ EnterEmailV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailV2ViewModel$requestCode$1(EnterEmailV2ViewModel enterEmailV2ViewModel, String str, Continuation<? super EnterEmailV2ViewModel$requestCode$1> continuation) {
        super(2, continuation);
        this.this$0 = enterEmailV2ViewModel;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterEmailV2ViewModel$requestCode$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f21955h;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, InterfaceC6962g.a.b.f21967a));
            AbstractC18385i0 abstractC18385i0M59437b = C18527z0.m59437b();
            EnterEmailV2ViewModel$requestCode$1$result$1 enterEmailV2ViewModel$requestCode$1$result$1 = new EnterEmailV2ViewModel$requestCode$1$result$1(this.this$0, this.$email, null);
            this.label = 1;
            obj = AbstractC18380h.m58946g(abstractC18385i0M59437b, enterEmailV2ViewModel$requestCode$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC22258c.a aVar = (InterfaceC22258c.a) obj;
        if (aVar instanceof InterfaceC22258c.a.b) {
            this.this$0.m26564b0(this.$email, ((InterfaceC22258c.a.b) aVar).m70915a());
        } else {
            if (!(aVar instanceof InterfaceC22258c.a.AbstractC23838a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.m26563a0((InterfaceC22258c.a.AbstractC23838a) aVar);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((EnterEmailV2ViewModel$requestCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
