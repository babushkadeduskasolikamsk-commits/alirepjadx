package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.data.repositories.InterfaceC5673c;
import com.aliexpress.aer.login.domain.C5723a;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1", m58029f = "BindPhoneWithRegistrationDelegateImpl.kt", m58030i = {}, m58031l = {33}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $accountBindSafeToken;
    final /* synthetic */ InterfaceC6263z0 $view;
    int label;
    final /* synthetic */ BindPhoneWithRegistrationDelegateImpl this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1$1", m58029f = "BindPhoneWithRegistrationDelegateImpl.kt", m58030i = {}, m58031l = {34}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1$1 */
    public static final class C61581 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $accountBindSafeToken;
        final /* synthetic */ InterfaceC6263z0 $view;
        int label;
        final /* synthetic */ BindPhoneWithRegistrationDelegateImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C61581(BindPhoneWithRegistrationDelegateImpl bindPhoneWithRegistrationDelegateImpl, String str, InterfaceC6263z0 interfaceC6263z0, Continuation<? super C61581> continuation) {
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
            return new C61581(this.this$0, this.$accountBindSafeToken, this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                C5723a c5723a = this.this$0.f20591a;
                String str = this.$accountBindSafeToken;
                this.label = 1;
                obj = c5723a.m23151a(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            InterfaceC5673c.a aVar = (InterfaceC5673c.a) obj;
            if (aVar instanceof InterfaceC5673c.a.AbstractC23570a) {
                InterfaceC5673c.a.AbstractC23570a abstractC23570a = (InterfaceC5673c.a.AbstractC23570a) aVar;
                this.this$0.f20593c.mo24617s(null, abstractC23570a.mo22888a());
                this.$view.getDisplayErrorMessage().invoke(abstractC23570a.mo22888a());
            } else if (aVar instanceof InterfaceC5673c.a.b) {
                this.this$0.f20593c.mo24617s(null, ((InterfaceC5673c.a.b) aVar).m22889a());
                this.$view.getDisplayUndefinedError().invoke();
            } else {
                if (!Intrinsics.areEqual(aVar, InterfaceC5673c.a.c.f19371a)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.this$0.f20593c.mo24613P(Boxing.boxBoolean(true));
                this.$view.getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1.C61581.invokeSuspend$lambda$0((InterfaceC15406a) obj2);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C61581) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1(BindPhoneWithRegistrationDelegateImpl bindPhoneWithRegistrationDelegateImpl, InterfaceC6263z0 interfaceC6263z0, String str, Continuation<? super BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = bindPhoneWithRegistrationDelegateImpl;
        this.$view = interfaceC6263z0;
        this.$accountBindSafeToken = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1(this.this$0, this.$view, this.$accountBindSafeToken, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            BindPhoneWithRegistrationDelegateImpl bindPhoneWithRegistrationDelegateImpl = this.this$0;
            InterfaceC6263z0 interfaceC6263z0 = this.$view;
            C61581 c61581 = new C61581(bindPhoneWithRegistrationDelegateImpl, this.$accountBindSafeToken, interfaceC6263z0, null);
            this.label = 1;
            if (bindPhoneWithRegistrationDelegateImpl.m24490h(interfaceC6263z0, c61581, this) == coroutine_suspended) {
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
        return ((BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
