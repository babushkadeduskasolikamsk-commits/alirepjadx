package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone;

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
import kotlinx.coroutines.InterfaceC18448n0;
import uk.InterfaceC22258c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$executePhoneVerify$1", m58029f = "EnterPhoneViewModel.kt", m58030i = {}, m58031l = {142}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class EnterPhoneViewModel$executePhoneVerify$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Credential.Phone $phoneCredential;
    int label;
    final /* synthetic */ EnterPhoneViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPhoneViewModel$executePhoneVerify$1(EnterPhoneViewModel enterPhoneViewModel, Credential.Phone phone, Continuation<? super EnterPhoneViewModel$executePhoneVerify$1> continuation) {
        super(2, continuation);
        this.this$0 = enterPhoneViewModel;
        this.$phoneCredential = phone;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterPhoneViewModel$executePhoneVerify$1(this.this$0, this.$phoneCredential, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC22258c interfaceC22258c = this.this$0.f21996k;
            String str = this.this$0.f21994i;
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
            this.this$0.f21997l.mo25994e();
            this.this$0.m26646o0(this.$phoneCredential, ((InterfaceC22258c.a.b) aVar).m70915a());
        } else if (aVar instanceof InterfaceC22258c.a.AbstractC23838a.AbstractC23839a) {
            InterfaceC22258c.a.AbstractC23838a.AbstractC23839a abstractC23839a = (InterfaceC22258c.a.AbstractC23838a.AbstractC23839a) aVar;
            this.this$0.f21997l.mo25993d(abstractC23839a.m70914a());
            this.this$0.m26645n0(abstractC23839a);
        } else if (aVar instanceof InterfaceC22258c.a.AbstractC23838a.b) {
            InterfaceC22258c.a.AbstractC23838a.b bVar = (InterfaceC22258c.a.AbstractC23838a.b) aVar;
            this.this$0.f21997l.mo25993d(bVar.m70914a());
            this.this$0.mo19562h().mo26617b().invoke(bVar.m70914a());
        } else {
            if (!(aVar instanceof InterfaceC22258c.a.AbstractC23838a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC22258c.a.AbstractC23838a.c cVar = (InterfaceC22258c.a.AbstractC23838a.c) aVar;
            this.this$0.f21997l.mo25993d(cVar.m70914a());
            this.this$0.mo19562h().mo26617b().invoke(cVar.m70914a());
        }
        this.this$0.mo19562h().mo26618g0(false);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((EnterPhoneViewModel$executePhoneVerify$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
