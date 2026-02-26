package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1", m58029f = "LoginEnterPasswordViewModel.kt", m58030i = {}, m58031l = {84}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginEnterPasswordViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1$1", m58029f = "LoginEnterPasswordViewModel.kt", m58030i = {}, m58031l = {85}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1$1 */
    public static final class C58801 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LoginEnterPasswordViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C58801(LoginEnterPasswordViewModel loginEnterPasswordViewModel, Continuation<? super C58801> continuation) {
            super(1, continuation);
            this.this$0 = loginEnterPasswordViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ProcessUseCase.AbstractC5719a abstractC5719a, InterfaceC15406a interfaceC15406a) {
            ((ProcessUseCase.AbstractC5719a.g) abstractC5719a).m23140c().invoke(interfaceC15406a);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C58801(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C58801 c58801;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                ProcessUseCase processUseCase = this.this$0.f20056i;
                ProcessStateRequestBody.ProcessType processType = ProcessStateRequestBody.ProcessType.RECOVER_PASSWORD;
                String str = this.this$0.f20062o;
                this.label = 1;
                c58801 = this;
                obj = ProcessUseCase.m23123u(processUseCase, processType, str, null, null, null, null, c58801, 60, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c58801 = this;
            }
            final ProcessUseCase.AbstractC5719a abstractC5719a = (ProcessUseCase.AbstractC5719a) obj;
            if (abstractC5719a instanceof ProcessUseCase.AbstractC5719a.g) {
                c58801.this$0.mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.m1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1.C58801.invokeSuspend$lambda$0(abstractC5719a, (InterfaceC15406a) obj2);
                    }
                });
            } else {
                c58801.this$0.mo19562h().getDisplayToastError().invoke(new InterfaceC5964g1.b.a(null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C58801) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1(LoginEnterPasswordViewModel loginEnterPasswordViewModel, Continuation<? super LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1> continuation) {
        super(2, continuation);
        this.this$0 = loginEnterPasswordViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            LoginEnterPasswordViewModel loginEnterPasswordViewModel = this.this$0;
            C58801 c58801 = new C58801(loginEnterPasswordViewModel, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(loginEnterPasswordViewModel, c58801, this) == coroutine_suspended) {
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
        return ((LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
