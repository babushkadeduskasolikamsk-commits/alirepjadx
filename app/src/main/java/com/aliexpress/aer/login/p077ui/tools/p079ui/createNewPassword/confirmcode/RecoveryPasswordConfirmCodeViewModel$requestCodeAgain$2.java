package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.RecoveryPasswordConfirmCodeViewModel$requestCodeAgain$2", m58029f = "RecoveryPasswordConfirmCodeViewModel.kt", m58030i = {}, m58031l = {246}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RecoveryPasswordConfirmCodeViewModel$requestCodeAgain$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ VerificationChannel $channel;
    int label;
    final /* synthetic */ RecoveryPasswordConfirmCodeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecoveryPasswordConfirmCodeViewModel$requestCodeAgain$2(RecoveryPasswordConfirmCodeViewModel recoveryPasswordConfirmCodeViewModel, VerificationChannel verificationChannel, Continuation<? super RecoveryPasswordConfirmCodeViewModel$requestCodeAgain$2> continuation) {
        super(2, continuation);
        this.this$0 = recoveryPasswordConfirmCodeViewModel;
        this.$channel = verificationChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecoveryPasswordConfirmCodeViewModel$requestCodeAgain$2(this.this$0, this.$channel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5769n interfaceC5769n = this.this$0.f21839f;
            VerificationChannel verificationChannel = this.$channel;
            this.label = 1;
            obj = interfaceC5769n.mo23234a("", verificationChannel, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5769n.a aVar = (InterfaceC5769n.a) obj;
        if (aVar instanceof InterfaceC5769n.a.b) {
            this.this$0.m26427n0(this.$channel, ((InterfaceC5769n.a.b) aVar).m23262a());
        } else if (aVar instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a) {
            this.this$0.m26428o0((InterfaceC5769n.a.AbstractC23640a) aVar);
        } else if (aVar instanceof InterfaceC5769n.a.AbstractC23640a) {
            this.this$0.m26421h0(((InterfaceC5769n.a.AbstractC23640a) aVar).mo23261a());
        } else {
            this.this$0.m26421h0(null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RecoveryPasswordConfirmCodeViewModel$requestCodeAgain$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
