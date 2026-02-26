package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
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
import p502q.InterfaceC20330q;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$onCreateButtonClick$1", m58029f = "RegistrationSuggestionViewModel.kt", m58030i = {}, m58031l = {InterfaceC20330q.FROM_UC_WEBVIEW_E}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RegistrationSuggestionViewModel$onCreateButtonClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RegistrationSuggestionViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$onCreateButtonClick$1$1", m58029f = "RegistrationSuggestionViewModel.kt", m58030i = {}, m58031l = {73, C23082f.MEDIUM_LIMITED_MAX_APP_NUM, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$onCreateButtonClick$1$1 */
    public static final class C66341 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ RegistrationSuggestionViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C66341(RegistrationSuggestionViewModel registrationSuggestionViewModel, Continuation<? super C66341> continuation) {
            super(1, continuation);
            this.this$0 = registrationSuggestionViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(InterfaceC15406a interfaceC15406a) {
            interfaceC15406a.mo53494l();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(InterfaceC15406a interfaceC15406a) {
            interfaceC15406a.mo53494l();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(RegisterPhoneUseCase.AbstractC5721a abstractC5721a, InterfaceC15406a interfaceC15406a) {
            ((RegisterPhoneUseCase.AbstractC5721a.b) abstractC5721a).m23148a().invoke(interfaceC15406a);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C66341(this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        
            if (r7 == r0) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x014e, code lost:
        
            if (r7 == r0) goto L67;
         */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01bd  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionViewModel$onCreateButtonClick$1.C66341.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C66341) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationSuggestionViewModel$onCreateButtonClick$1(RegistrationSuggestionViewModel registrationSuggestionViewModel, Continuation<? super RegistrationSuggestionViewModel$onCreateButtonClick$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationSuggestionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationSuggestionViewModel$onCreateButtonClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            RegistrationSuggestionViewModel registrationSuggestionViewModel = this.this$0;
            C66341 c66341 = new C66341(registrationSuggestionViewModel, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(registrationSuggestionViewModel, c66341, this) == coroutine_suspended) {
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
        return ((RegistrationSuggestionViewModel$onCreateButtonClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
