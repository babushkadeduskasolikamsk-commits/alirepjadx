package com.aliexpress.aer.binding.common.unified.verifyBindedCredential;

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
import uk.InterfaceC22256a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.binding.common.unified.verifyBindedCredential.VerifyBindedCredentialViewModel$verifyCode$1", m58029f = "VerifyBindedCredentialViewModel.kt", m58030i = {}, m58031l = {26}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class VerifyBindedCredentialViewModel$verifyCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ VerifyBindedCredentialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyBindedCredentialViewModel$verifyCode$1(VerifyBindedCredentialViewModel verifyBindedCredentialViewModel, String str, Continuation<? super VerifyBindedCredentialViewModel$verifyCode$1> continuation) {
        super(2, continuation);
        this.this$0 = verifyBindedCredentialViewModel;
        this.$code = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VerifyBindedCredentialViewModel$verifyCode$1(this.this$0, this.$code, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC22256a interfaceC22256a = this.this$0.f16827s;
            String strM26063i0 = this.this$0.m26063i0();
            String str = this.$code;
            this.label = 1;
            obj = interfaceC22256a.mo19408a(strM26063i0, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC22256a.a aVar = (InterfaceC22256a.a) obj;
        if (aVar instanceof InterfaceC22256a.a.b) {
            this.this$0.m19363K0((InterfaceC22256a.a.b) aVar);
        } else if (aVar instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a) {
            this.this$0.m19362J0((InterfaceC22256a.a.AbstractC23832a.AbstractC23833a) aVar);
        } else if (aVar instanceof InterfaceC22256a.a.AbstractC23832a.b) {
            this.this$0.m26067l0(((InterfaceC22256a.a.AbstractC23832a.b) aVar).m70906a());
        } else {
            if (!(aVar instanceof InterfaceC22256a.a.AbstractC23832a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.m26067l0(((InterfaceC22256a.a.AbstractC23832a.c) aVar).m70907a());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((VerifyBindedCredentialViewModel$verifyCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
