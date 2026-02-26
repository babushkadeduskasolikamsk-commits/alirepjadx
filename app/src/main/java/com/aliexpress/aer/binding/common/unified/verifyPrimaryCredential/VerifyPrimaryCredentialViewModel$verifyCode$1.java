package com.aliexpress.aer.binding.common.unified.verifyPrimaryCredential;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p430nd.InterfaceC19428a;
import uk.InterfaceC22257b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.binding.common.unified.verifyPrimaryCredential.VerifyPrimaryCredentialViewModel$verifyCode$1", m58029f = "VerifyPrimaryCredentialViewModel.kt", m58030i = {}, m58031l = {22}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class VerifyPrimaryCredentialViewModel$verifyCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ VerifyPrimaryCredentialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyPrimaryCredentialViewModel$verifyCode$1(VerifyPrimaryCredentialViewModel verifyPrimaryCredentialViewModel, String str, Continuation<? super VerifyPrimaryCredentialViewModel$verifyCode$1> continuation) {
        super(2, continuation);
        this.this$0 = verifyPrimaryCredentialViewModel;
        this.$code = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(InterfaceC19428a interfaceC19428a) {
        interfaceC19428a.mo62325c();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VerifyPrimaryCredentialViewModel$verifyCode$1(this.this$0, this.$code, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC22257b interfaceC22257b = this.this$0.f16830s;
            String strM26063i0 = this.this$0.m26063i0();
            String str = this.$code;
            this.label = 1;
            obj = interfaceC22257b.mo19412a(strM26063i0, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC22257b.a aVar = (InterfaceC22257b.a) obj;
        if (aVar instanceof InterfaceC22257b.a.b) {
            this.this$0.mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.binding.common.unified.verifyPrimaryCredential.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VerifyPrimaryCredentialViewModel$verifyCode$1.invokeSuspend$lambda$0((InterfaceC19428a) obj2);
                }
            });
        } else if (aVar instanceof InterfaceC22257b.a.AbstractC23835a.AbstractC23836a) {
            this.this$0.m19369G0((InterfaceC22257b.a.AbstractC23835a.AbstractC23836a) aVar);
        } else if (aVar instanceof InterfaceC22257b.a.AbstractC23835a.b) {
            this.this$0.m26067l0(((InterfaceC22257b.a.AbstractC23835a.b) aVar).m70912a());
        } else {
            if (!(aVar instanceof InterfaceC22257b.a.AbstractC23835a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.m26067l0(((InterfaceC22257b.a.AbstractC23835a.c) aVar).m70913a());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((VerifyPrimaryCredentialViewModel$verifyCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
