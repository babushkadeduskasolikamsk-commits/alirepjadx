package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1", m58029f = "BindPhoneWithRegistrationDelegateImpl.kt", m58030i = {}, m58031l = {59}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $accountBindSafeToken;
    final /* synthetic */ InterfaceC6263z0 $view;
    int label;
    final /* synthetic */ BindPhoneWithRegistrationDelegateImpl this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1$1", m58029f = "BindPhoneWithRegistrationDelegateImpl.kt", m58030i = {}, m58031l = {60}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1$1 */
    public static final class C61591 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $accountBindSafeToken;
        final /* synthetic */ InterfaceC6263z0 $view;
        int label;
        final /* synthetic */ BindPhoneWithRegistrationDelegateImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C61591(BindPhoneWithRegistrationDelegateImpl bindPhoneWithRegistrationDelegateImpl, String str, InterfaceC6263z0 interfaceC6263z0, Continuation<? super C61591> continuation) {
            super(1, continuation);
            this.this$0 = bindPhoneWithRegistrationDelegateImpl;
            this.$accountBindSafeToken = str;
            this.$view = interfaceC6263z0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(InterfaceC15406a interfaceC15406a) {
            interfaceC15406a.mo53494l();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C61591(this.this$0, this.$accountBindSafeToken, this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                BindPhoneUseCase bindPhoneUseCase = this.this$0.f20592b;
                String str = this.$accountBindSafeToken;
                this.label = 1;
                obj = bindPhoneUseCase.m23033a(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BindPhoneUseCase.AbstractC5712a abstractC5712a = (BindPhoneUseCase.AbstractC5712a) obj;
            if (abstractC5712a instanceof BindPhoneUseCase.AbstractC5712a.a) {
                BindPhoneUseCase.AbstractC5712a.a aVar = (BindPhoneUseCase.AbstractC5712a.a) abstractC5712a;
                this.this$0.f20593c.mo24617s(null, aVar.mo23034a());
                this.$view.getDisplayErrorMessage().invoke(aVar.mo23034a());
            } else {
                if (!(abstractC5712a instanceof BindPhoneUseCase.AbstractC5712a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.this$0.f20593c.mo24613P(Boxing.boxBoolean(true));
                this.$view.getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.y0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1.C61591.invokeSuspend$lambda$0((InterfaceC15406a) obj2);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C61591) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1(BindPhoneWithRegistrationDelegateImpl bindPhoneWithRegistrationDelegateImpl, InterfaceC6263z0 interfaceC6263z0, String str, Continuation<? super BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1> continuation) {
        super(2, continuation);
        this.this$0 = bindPhoneWithRegistrationDelegateImpl;
        this.$view = interfaceC6263z0;
        this.$accountBindSafeToken = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1(this.this$0, this.$view, this.$accountBindSafeToken, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            BindPhoneWithRegistrationDelegateImpl bindPhoneWithRegistrationDelegateImpl = this.this$0;
            InterfaceC6263z0 interfaceC6263z0 = this.$view;
            C61591 c61591 = new C61591(bindPhoneWithRegistrationDelegateImpl, this.$accountBindSafeToken, interfaceC6263z0, null);
            this.label = 1;
            if (bindPhoneWithRegistrationDelegateImpl.m24490h(interfaceC6263z0, c61591, this) == coroutine_suspended) {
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
        return ((BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
