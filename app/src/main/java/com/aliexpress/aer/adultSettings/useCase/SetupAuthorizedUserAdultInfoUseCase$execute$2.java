package com.aliexpress.aer.adultSettings.useCase;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase$execute$2", m58029f = "SetupAuthorizedUserAdultInfoUseCase.kt", m58030i = {}, m58031l = {21, C23082f.HIGH_LIMITED_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SetupAuthorizedUserAdultInfoUseCase$execute$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SetupAuthorizedUserAdultInfoUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetupAuthorizedUserAdultInfoUseCase$execute$2(SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, Continuation<? super SetupAuthorizedUserAdultInfoUseCase$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = setupAuthorizedUserAdultInfoUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SetupAuthorizedUserAdultInfoUseCase$execute$2(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        if (r13.mo19184a(r3, r12) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L81
        L12:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1a:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L30
        L1e:
            kotlin.ResultKt.throwOnFailure(r13)
            com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase r13 = r12.this$0
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.a r13 = com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase.m19176b(r13)
            r12.label = r3
            java.lang.Object r13 = r13.mo19166a(r12)
            if (r13 != r0) goto L30
            goto L80
        L30:
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a r13 = (com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a.a) r13
            boolean r1 = r13 instanceof com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a.a.b
            if (r1 != 0) goto L39
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L39:
            com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase r1 = r12.this$0
            com.aliexpress.aer.adultSettings.localStorage.a r1 = com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase.m19175a(r1)
            com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo r1 = r1.mo19173a()
            com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase r3 = r12.this$0
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$b r13 = (com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a.a.b) r13
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerResponseData r13 = r13.m19169a()
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerResponseData$AdultStatus r13 = r13.getAdultStatus()
            java.lang.Boolean r13 = com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase.m19178d(r3, r13)
            if (r13 != 0) goto L84
            com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status r3 = r1.m19171b()
            com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status r4 = com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo.Status.UNKNOWN
            if (r3 == r4) goto L84
            com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase r13 = r12.this$0
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.c r13 = com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase.m19177c(r13)
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerRequestData r3 = new com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerRequestData
            com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status r1 = r1.m19171b()
            java.lang.Boolean r9 = r1.toNullableBoolean()
            r10 = 31
            r11 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r12.label = r2
            java.lang.Object r13 = r13.mo19184a(r3, r12)
            if (r13 != r0) goto L81
        L80:
            return r0
        L81:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L84:
            com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase r0 = r12.this$0
            com.aliexpress.aer.adultSettings.localStorage.a r0 = com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase.m19175a(r0)
            com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status$a r1 = com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo.Status.INSTANCE
            com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status r13 = r1.m19172a(r13)
            r0.mo19174b(r13)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((SetupAuthorizedUserAdultInfoUseCase$execute$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
