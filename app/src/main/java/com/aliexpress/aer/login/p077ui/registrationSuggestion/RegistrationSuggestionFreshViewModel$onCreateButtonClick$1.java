package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshViewModel$onCreateButtonClick$1", m58029f = "RegistrationSuggestionFreshViewModel.kt", m58030i = {}, m58031l = {54, 56, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nRegistrationSuggestionFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationSuggestionFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel$onCreateButtonClick$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,222:1\n230#2,5:223\n230#2,5:228\n230#2,5:233\n230#2,5:238\n230#2,5:243\n230#2,5:248\n230#2,5:253\n230#2,5:258\n230#2,5:263\n230#2,5:268\n*S KotlinDebug\n*F\n+ 1 RegistrationSuggestionFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel$onCreateButtonClick$1\n*L\n52#1:223,5\n61#1:228,5\n66#1:233,5\n75#1:238,5\n84#1:243,5\n95#1:248,5\n108#1:253,5\n117#1:258,5\n132#1:263,5\n149#1:268,5\n*E\n"})
/* loaded from: classes4.dex */
public final class RegistrationSuggestionFreshViewModel$onCreateButtonClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RegistrationSuggestionFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationSuggestionFreshViewModel$onCreateButtonClick$1(RegistrationSuggestionFreshViewModel registrationSuggestionFreshViewModel, Continuation<? super RegistrationSuggestionFreshViewModel$onCreateButtonClick$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationSuggestionFreshViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$11(InterfaceC15406a interfaceC15406a) {
        interfaceC15406a.mo53494l();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$12(RegisterPhoneUseCase.AbstractC5721a abstractC5721a, InterfaceC15406a interfaceC15406a) {
        ((RegisterPhoneUseCase.AbstractC5721a.b) abstractC5721a).m23148a().invoke(interfaceC15406a);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(InterfaceC15406a interfaceC15406a) {
        interfaceC15406a.mo53494l();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationSuggestionFreshViewModel$onCreateButtonClick$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r15 == r0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0193, code lost:
    
        if (r15 == r0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0187  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel$onCreateButtonClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RegistrationSuggestionFreshViewModel$onCreateButtonClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
