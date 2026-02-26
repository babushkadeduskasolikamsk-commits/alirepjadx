package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.C6635x565914c;
import com.aliexpress.aer.login.tools.utils.AbstractC5790c;
import com.aliexpress.aer.login.tools.utils.C5789b;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$onLoginAnotherAccountButtonClick$1", m58029f = "RegistrationSuggestionViewModel.kt", m58030i = {}, m58031l = {147}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$onLoginAnotherAccountButtonClick$1 */
/* loaded from: classes4.dex */
public final class C6635x565914c extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RegistrationSuggestionViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$onLoginAnotherAccountButtonClick$1$1", m58029f = "RegistrationSuggestionViewModel.kt", m58030i = {}, m58031l = {148}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$onLoginAnotherAccountButtonClick$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ RegistrationSuggestionViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RegistrationSuggestionViewModel registrationSuggestionViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = registrationSuggestionViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(InterfaceC15406a interfaceC15406a) {
            interfaceC15406a.mo53482D();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC5694m0 interfaceC5694m0 = this.this$0.f21362i;
                String strM23364d = AbstractC5790c.m23364d(C5789b.f19857a.m23356a(), null, 1, null);
                this.label = 1;
                obj = interfaceC5694m0.mo22877b(strM23364d, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.g0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C6635x565914c.AnonymousClass1.invokeSuspend$lambda$0((InterfaceC15406a) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6635x565914c(RegistrationSuggestionViewModel registrationSuggestionViewModel, Continuation<? super C6635x565914c> continuation) {
        super(2, continuation);
        this.this$0 = registrationSuggestionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6635x565914c(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            RegistrationSuggestionViewModel registrationSuggestionViewModel = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(registrationSuggestionViewModel, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(registrationSuggestionViewModel, anonymousClass1, this) == coroutine_suspended) {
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
        return ((C6635x565914c) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
