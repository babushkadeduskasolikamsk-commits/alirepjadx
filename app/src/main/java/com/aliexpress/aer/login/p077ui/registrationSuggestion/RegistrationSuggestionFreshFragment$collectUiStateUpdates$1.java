package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$collectUiStateUpdates$1", m58029f = "RegistrationSuggestionFreshFragment.kt", m58030i = {}, m58031l = {68}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RegistrationSuggestionFreshFragment$collectUiStateUpdates$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RegistrationSuggestionFreshFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$collectUiStateUpdates$1$1", m58029f = "RegistrationSuggestionFreshFragment.kt", m58030i = {}, m58031l = {69}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$collectUiStateUpdates$1$1 */
    public static final class C66301 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ RegistrationSuggestionFreshFragment this$0;

        /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$collectUiStateUpdates$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ RegistrationSuggestionFreshFragment f21345a;

            public a(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment) {
                this.f21345a = registrationSuggestionFreshFragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(RegistrationSuggestionUiState registrationSuggestionUiState, Continuation continuation) {
                this.f21345a.m25674p5(registrationSuggestionUiState);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C66301(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment, Continuation<? super C66301> continuation) {
            super(2, continuation);
            this.this$0 = registrationSuggestionFreshFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C66301(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M25697s = this.this$0.m25676u5().m25697s();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M25697s.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C66301) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationSuggestionFreshFragment$collectUiStateUpdates$1(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment, Continuation<? super RegistrationSuggestionFreshFragment$collectUiStateUpdates$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationSuggestionFreshFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationSuggestionFreshFragment$collectUiStateUpdates$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            C66301 c66301 = new C66301(registrationSuggestionFreshFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(registrationSuggestionFreshFragment, state, c66301, this) == coroutine_suspended) {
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
        return ((RegistrationSuggestionFreshFragment$collectUiStateUpdates$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
