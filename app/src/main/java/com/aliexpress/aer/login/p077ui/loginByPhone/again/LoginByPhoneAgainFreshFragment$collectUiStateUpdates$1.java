package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.aliexpress.aer.login.p077ui.loginByPhone.LoginByPhoneUiState;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1", m58029f = "LoginByPhoneAgainFreshFragment.kt", m58030i = {}, m58031l = {97}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginByPhoneAgainFreshFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1$1", m58029f = "LoginByPhoneAgainFreshFragment.kt", m58030i = {}, m58031l = {98}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1$1 */
    public static final class C61071 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LoginByPhoneAgainFreshFragment this$0;

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ LoginByPhoneAgainFreshFragment f20477a;

            public a(LoginByPhoneAgainFreshFragment loginByPhoneAgainFreshFragment) {
                this.f20477a = loginByPhoneAgainFreshFragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(LoginByPhoneUiState loginByPhoneUiState, Continuation continuation) {
                this.f20477a.m24288r5(loginByPhoneUiState);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C61071(LoginByPhoneAgainFreshFragment loginByPhoneAgainFreshFragment, Continuation<? super C61071> continuation) {
            super(2, continuation);
            this.this$0 = loginByPhoneAgainFreshFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C61071(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M24206s = this.this$0.m24290v5().m24206s();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M24206s.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C61071) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1(LoginByPhoneAgainFreshFragment loginByPhoneAgainFreshFragment, Continuation<? super LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneAgainFreshFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            LoginByPhoneAgainFreshFragment loginByPhoneAgainFreshFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            C61071 c61071 = new C61071(loginByPhoneAgainFreshFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(loginByPhoneAgainFreshFragment, state, c61071, this) == coroutine_suspended) {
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
        return ((LoginByPhoneAgainFreshFragment$collectUiStateUpdates$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
