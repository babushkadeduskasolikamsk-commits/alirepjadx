package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import cl.AbstractC3707a;
import com.aliexpress.aer.login.data.repositories.InterfaceC5669a;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryUiState;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14268a;
import p558rk.InterfaceC20845b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$onRequestCodeClick$1", m58029f = "PasswordRecoveryFreshViewModel.kt", m58030i = {}, m58031l = {64}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nPasswordRecoveryFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordRecoveryFreshViewModel.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshViewModel$onRequestCodeClick$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,190:1\n230#2,5:191\n230#2,5:196\n230#2,5:201\n*S KotlinDebug\n*F\n+ 1 PasswordRecoveryFreshViewModel.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshViewModel$onRequestCodeClick$1\n*L\n82#1:191,5\n86#1:196,5\n93#1:201,5\n*E\n"})
/* loaded from: classes4.dex */
public final class PasswordRecoveryFreshViewModel$onRequestCodeClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PasswordRecoveryFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryFreshViewModel$onRequestCodeClick$1(PasswordRecoveryFreshViewModel passwordRecoveryFreshViewModel, Continuation<? super PasswordRecoveryFreshViewModel$onRequestCodeClick$1> continuation) {
        super(2, continuation);
        this.this$0 = passwordRecoveryFreshViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(PasswordRecoveryFreshViewModel passwordRecoveryFreshViewModel, VerificationResendCodeData verificationResendCodeData, InterfaceC20845b interfaceC20845b) {
        String str = passwordRecoveryFreshViewModel.f21116j;
        Integer codeLength = verificationResendCodeData.getCodeLength();
        interfaceC20845b.mo53522p(str, codeLength != null ? codeLength.intValue() : 6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(PasswordRecoveryFreshViewModel passwordRecoveryFreshViewModel, InterfaceC5669a.a aVar, InterfaceC20845b interfaceC20845b) {
        String str = passwordRecoveryFreshViewModel.f21116j;
        Integer codeLength = ((InterfaceC5669a.a.b) aVar).m22880a().getCodeLength();
        interfaceC20845b.mo53522p(str, codeLength != null ? codeLength.intValue() : 6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$5(InterfaceC20845b interfaceC20845b) {
        interfaceC20845b.mo15265a();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PasswordRecoveryFreshViewModel$onRequestCodeClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            final VerificationResendCodeData verificationResendCodeData = (VerificationResendCodeData) this.this$0.f21115i.get(this.this$0.f21116j);
            if (verificationResendCodeData != null && C14268a.f42108a.m50354d(this.this$0.f21116j, VerificationChannel.EMAIL)) {
                final PasswordRecoveryFreshViewModel passwordRecoveryFreshViewModel = this.this$0;
                passwordRecoveryFreshViewModel.m25311Z(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PasswordRecoveryFreshViewModel$onRequestCodeClick$1.invokeSuspend$lambda$0(passwordRecoveryFreshViewModel, verificationResendCodeData, (InterfaceC20845b) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            InterfaceC5669a interfaceC5669a = this.this$0.f21110d;
            String str = this.this$0.f21116j;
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
            this.this$0.f21115i.put(this.this$0.f21116j, ((InterfaceC5669a.a.b) aVar).m22880a());
            C14268a.f42108a.m50355e(this.this$0.f21116j, VerificationChannel.EMAIL, 30);
            final PasswordRecoveryFreshViewModel passwordRecoveryFreshViewModel2 = this.this$0;
            passwordRecoveryFreshViewModel2.m25311Z(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PasswordRecoveryFreshViewModel$onRequestCodeClick$1.invokeSuspend$lambda$1(passwordRecoveryFreshViewModel2, aVar, (InterfaceC20845b) obj2);
                }
            });
        } else if (aVar instanceof InterfaceC5669a.a.AbstractC23567a.c) {
            InterfaceC5669a.a.AbstractC23567a.c cVar = (InterfaceC5669a.a.AbstractC23567a.c) aVar;
            if (cVar.m22879a() == null) {
                InterfaceC18369w0 interfaceC18369w0 = this.this$0.f21113g;
                do {
                    value3 = interfaceC18369w0.getValue();
                } while (!interfaceC18369w0.mo58754e(value3, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value3, null, false, null, null, null, null, new PasswordRecoveryUiState.AbstractC6475a.a(null), null, null, 447, null)));
            } else {
                InterfaceC18369w0 interfaceC18369w02 = this.this$0.f21113g;
                do {
                    value2 = interfaceC18369w02.getValue();
                } while (!interfaceC18369w02.mo58754e(value2, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value2, null, false, null, null, null, new AbstractC3707a.b(cVar.m22879a()), null, null, null, 479, null)));
            }
        } else if (aVar instanceof InterfaceC5669a.a.AbstractC23567a.b) {
            InterfaceC18369w0 interfaceC18369w03 = this.this$0.f21113g;
            do {
                value = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, null, false, null, null, null, null, new PasswordRecoveryUiState.AbstractC6475a.a(((InterfaceC5669a.a.AbstractC23567a.b) aVar).m22878a()), null, null, 447, null)));
        } else {
            if (!(aVar instanceof InterfaceC5669a.a.AbstractC23567a.C23568a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.m25311Z(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PasswordRecoveryFreshViewModel$onRequestCodeClick$1.invokeSuspend$lambda$5((InterfaceC20845b) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((PasswordRecoveryFreshViewModel$onRequestCodeClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
