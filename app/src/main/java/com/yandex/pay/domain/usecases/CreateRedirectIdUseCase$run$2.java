package com.yandex.pay.domain.usecases;

import com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdResponseDto;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/flow/e;", "Ln80/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$run$2", m58029f = "CreateRedirectIdUseCase.kt", m58030i = {0}, m58031l = {22, 23}, m58032m = "invokeSuspend", m58033n = {"$this$flow"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nCreateRedirectIdUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateRedirectIdUseCase.kt\ncom/yandex/pay/domain/usecases/CreateRedirectIdUseCase$run$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
/* loaded from: classes4.dex */
public final class CreateRedirectIdUseCase$run$2 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $params;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CreateRedirectIdUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateRedirectIdUseCase$run$2(CreateRedirectIdUseCase createRedirectIdUseCase, String str, Continuation<? super CreateRedirectIdUseCase$run$2> continuation) {
        super(2, continuation);
        this.this$0 = createRedirectIdUseCase;
        this.$params = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$nextStep(CreateRedirectIdUseCase createRedirectIdUseCase, CreateRedirectIdResponseDto createRedirectIdResponseDto, Continuation continuation) {
        return createRedirectIdUseCase.m48867h(createRedirectIdResponseDto);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CreateRedirectIdUseCase$run$2 createRedirectIdUseCase$run$2 = new CreateRedirectIdUseCase$run$2(this.this$0, this.$params, continuation);
        createRedirectIdUseCase$run$2.L$0 = obj;
        return createRedirectIdUseCase$run$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L29
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.getValue()
            goto L54
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$run$2$result$1 r8 = new com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$run$2$result$1
            com.yandex.pay.domain.usecases.CreateRedirectIdUseCase r5 = r7.this$0
            java.lang.String r6 = r7.$params
            r8.<init>(r5, r6, r4)
            com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$run$2$result$2 r5 = new com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$run$2$result$2
            com.yandex.pay.domain.usecases.CreateRedirectIdUseCase r6 = r7.this$0
            r5.<init>(r6)
            com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$a r6 = com.yandex.pay.domain.usecases.CreateRedirectIdUseCase.m48863d()
            com.yandex.pay.core.network.polling.a r6 = r6.m48870a()
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = com.yandex.pay.core.network.polling.PollingKt.m48644a(r8, r5, r6, r7)
            if (r8 != r0) goto L54
            goto L7b
        L54:
            boolean r3 = kotlin.Result.m74323isFailureimpl(r8)
            if (r3 == 0) goto L5b
            r8 = r4
        L5b:
            com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdResponseDto r8 = (com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdResponseDto) r8
            if (r8 == 0) goto L68
            java.lang.String r8 = r8.getRedirectId()
            java.lang.String r8 = n80.C19402b.m62164b(r8)
            goto L69
        L68:
            r8 = r4
        L69:
            if (r8 == 0) goto L70
            n80.b r8 = n80.C19402b.m62163a(r8)
            goto L71
        L70:
            r8 = r4
        L71:
            r7.L$0 = r4
            r7.label = r2
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L7c
        L7b:
            return r0
        L7c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$run$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((CreateRedirectIdUseCase$run$2) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
