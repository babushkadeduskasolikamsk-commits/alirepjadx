package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.InterfaceC7009i;
import com.aliexpress.aer.login.tools.dto.Credential;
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
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import uk.InterfaceC22258c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2ViewModel$executePhoneVerify$1", m58029f = "EnterPhoneV2ViewModel.kt", m58030i = {}, m58031l = {151}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nEnterPhoneV2ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterPhoneV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2ViewModel$executePhoneVerify$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,214:1\n230#2,5:215\n*S KotlinDebug\n*F\n+ 1 EnterPhoneV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2ViewModel$executePhoneVerify$1\n*L\n150#1:215,5\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterPhoneV2ViewModel$executePhoneVerify$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Credential.Phone $phoneCredential;
    int label;
    final /* synthetic */ EnterPhoneV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPhoneV2ViewModel$executePhoneVerify$1(EnterPhoneV2ViewModel enterPhoneV2ViewModel, Credential.Phone phone, Continuation<? super EnterPhoneV2ViewModel$executePhoneVerify$1> continuation) {
        super(2, continuation);
        this.this$0 = enterPhoneV2ViewModel;
        this.$phoneCredential = phone;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterPhoneV2ViewModel$executePhoneVerify$1(this.this$0, this.$phoneCredential, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f22051i;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, InterfaceC7009i.c.b.f22070a));
            InterfaceC22258c interfaceC22258c = this.this$0.f22049g;
            String str = this.this$0.f22046d;
            Credential.Phone phone = this.$phoneCredential;
            this.label = 1;
            obj = interfaceC22258c.mo19405a(str, phone, this);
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
            this.this$0.m26713c0(this.$phoneCredential, ((InterfaceC22258c.a.b) aVar).m70915a());
        } else {
            if (!(aVar instanceof InterfaceC22258c.a.AbstractC23838a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.m26708b0((InterfaceC22258c.a.AbstractC23838a) aVar);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((EnterPhoneV2ViewModel$executePhoneVerify$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
