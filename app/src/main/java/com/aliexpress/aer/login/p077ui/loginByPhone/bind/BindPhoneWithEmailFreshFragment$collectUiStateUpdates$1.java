package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1", m58029f = "BindPhoneWithEmailFreshFragment.kt", m58030i = {}, m58031l = {120}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BindPhoneWithEmailFreshFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1$1", m58029f = "BindPhoneWithEmailFreshFragment.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1$1 */
    public static final class C61561 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BindPhoneWithEmailFreshFragment this$0;

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ BindPhoneWithEmailFreshFragment f20560a;

            public a(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment) {
                this.f20560a = bindPhoneWithEmailFreshFragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(LoginByEmailUiState loginByEmailUiState, Continuation continuation) {
                this.f20560a.m24416t5(loginByEmailUiState);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C61561(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, Continuation<? super C61561> continuation) {
            super(2, continuation);
            this.this$0 = bindPhoneWithEmailFreshFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C61561(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M23528s = this.this$0.m24421x5().m23528s();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M23528s.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C61561) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, Continuation<? super BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1> continuation) {
        super(2, continuation);
        this.this$0 = bindPhoneWithEmailFreshFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            C61561 c61561 = new C61561(bindPhoneWithEmailFreshFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(bindPhoneWithEmailFreshFragment, state, c61561, this) == coroutine_suspended) {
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
        return ((BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
