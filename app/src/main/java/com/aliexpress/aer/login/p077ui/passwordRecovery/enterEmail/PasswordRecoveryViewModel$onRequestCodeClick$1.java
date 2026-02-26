package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import com.aliexpress.aer.login.data.repositories.InterfaceC5669a;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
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
import p191el.C14268a;
import p558rk.InterfaceC20845b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$onRequestCodeClick$1", m58029f = "PasswordRecoveryViewModel.kt", m58030i = {}, m58031l = {128}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PasswordRecoveryViewModel$onRequestCodeClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PasswordRecoveryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryViewModel$onRequestCodeClick$1(PasswordRecoveryViewModel passwordRecoveryViewModel, Continuation<? super PasswordRecoveryViewModel$onRequestCodeClick$1> continuation) {
        super(2, continuation);
        this.this$0 = passwordRecoveryViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(PasswordRecoveryViewModel passwordRecoveryViewModel, VerificationResendCodeData verificationResendCodeData, InterfaceC20845b interfaceC20845b) {
        String str = passwordRecoveryViewModel.f21132n;
        Integer codeLength = verificationResendCodeData.getCodeLength();
        interfaceC20845b.mo53522p(str, codeLength != null ? codeLength.intValue() : 6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(PasswordRecoveryViewModel passwordRecoveryViewModel, InterfaceC5669a.a aVar, InterfaceC20845b interfaceC20845b) {
        String str = passwordRecoveryViewModel.f21132n;
        Integer codeLength = ((InterfaceC5669a.a.b) aVar).m22880a().getCodeLength();
        interfaceC20845b.mo53522p(str, codeLength != null ? codeLength.intValue() : 6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(InterfaceC20845b interfaceC20845b) {
        interfaceC20845b.mo15265a();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PasswordRecoveryViewModel$onRequestCodeClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            final VerificationResendCodeData verificationResendCodeData = (VerificationResendCodeData) this.this$0.f21131m.get(this.this$0.f21132n);
            if (verificationResendCodeData != null && C14268a.f42108a.m50354d(this.this$0.f21132n, VerificationChannel.EMAIL)) {
                Function1 executePasswordRecoveryNavigation = this.this$0.mo19562h().getExecutePasswordRecoveryNavigation();
                final PasswordRecoveryViewModel passwordRecoveryViewModel = this.this$0;
                executePasswordRecoveryNavigation.invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PasswordRecoveryViewModel$onRequestCodeClick$1.invokeSuspend$lambda$0(passwordRecoveryViewModel, verificationResendCodeData, (InterfaceC20845b) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            InterfaceC5669a interfaceC5669a = this.this$0.f21127i;
            String str = this.this$0.f21132n;
            this.label = 1;
            obj = interfaceC5669a.mo22824a(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final InterfaceC5669a.a aVar = (InterfaceC5669a.a) obj;
        if (aVar instanceof InterfaceC5669a.a.b) {
            this.this$0.f21131m.put(this.this$0.f21132n, ((InterfaceC5669a.a.b) aVar).m22880a());
            C14268a.f42108a.m50355e(this.this$0.f21132n, VerificationChannel.EMAIL, 30);
            Function1 executePasswordRecoveryNavigation2 = this.this$0.mo19562h().getExecutePasswordRecoveryNavigation();
            final PasswordRecoveryViewModel passwordRecoveryViewModel2 = this.this$0;
            executePasswordRecoveryNavigation2.invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.o0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PasswordRecoveryViewModel$onRequestCodeClick$1.invokeSuspend$lambda$1(passwordRecoveryViewModel2, aVar, (InterfaceC20845b) obj2);
                }
            });
        } else if (aVar instanceof InterfaceC5669a.a.AbstractC23567a.c) {
            InterfaceC5669a.a.AbstractC23567a.c cVar = (InterfaceC5669a.a.AbstractC23567a.c) aVar;
            if (cVar.m22879a() == null) {
                this.this$0.mo19562h().getDisplayToastError().invoke(null);
            } else {
                this.this$0.mo19562h().mo25256J1(new InterfaceC6500l0.a.b(cVar.m22879a()));
            }
        } else if (aVar instanceof InterfaceC5669a.a.AbstractC23567a.b) {
            this.this$0.mo19562h().getDisplayToastError().invoke(((InterfaceC5669a.a.AbstractC23567a.b) aVar).m22878a());
        } else {
            if (!(aVar instanceof InterfaceC5669a.a.AbstractC23567a.C23568a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.mo19562h().getExecutePasswordRecoveryNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.p0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PasswordRecoveryViewModel$onRequestCodeClick$1.invokeSuspend$lambda$2((InterfaceC20845b) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((PasswordRecoveryViewModel$onRequestCodeClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
