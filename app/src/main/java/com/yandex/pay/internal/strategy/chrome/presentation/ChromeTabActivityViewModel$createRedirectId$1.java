package com.yandex.pay.internal.strategy.chrome.presentation;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$createRedirectId$1", m58029f = "ChromeTabActivityViewModel.kt", m58030i = {}, m58031l = {AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS, AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS, 94}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChromeTabActivityViewModel$createRedirectId$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChromeTabActivityViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChromeTabActivityViewModel$createRedirectId$1(ChromeTabActivityViewModel chromeTabActivityViewModel, Continuation<? super ChromeTabActivityViewModel$createRedirectId$1> continuation) {
        super(2, continuation);
        this.this$0 = chromeTabActivityViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChromeTabActivityViewModel$createRedirectId$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r8.emit(r1, r7) != r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r8)
            goto L96
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3e
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r8 = r7.this$0
            com.yandex.pay.domain.usecases.CreateRedirectIdUseCase r8 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48910S(r8)
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r1 = r7.this$0
            java.lang.String r1 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48912U(r1)
            r7.label = r4
            java.lang.Object r8 = r8.mo48014a(r1, r7)
            if (r8 != r0) goto L3e
            goto L95
        L3e:
            kotlinx.coroutines.flow.d r8 = (kotlinx.coroutines.flow.InterfaceC18294d) r8
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.flow.AbstractC18300f.m58779C(r8, r7)
            if (r8 != r0) goto L49
            goto L95
        L49:
            n80.b r8 = (n80.C19402b) r8
            r1 = 0
            if (r8 == 0) goto L53
            java.lang.String r8 = r8.m62168f()
            goto L54
        L53:
            r8 = r1
        L54:
            r70.g r3 = r70.C20686g.f60888a
            if (r8 != 0) goto L5a
            r4 = r1
            goto L5b
        L5a:
            r4 = r8
        L5b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Got redirect id: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "YPayRedirect"
            r3.m66180c(r5, r4)
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r3 = r7.this$0
            com.yandex.pay.core.network.metrica.Metrica r3 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48911T(r3)
            if (r3 == 0) goto L85
            s80.a$a r4 = new s80.a$a
            if (r8 != 0) goto L7e
            goto L7f
        L7e:
            r1 = r8
        L7f:
            r4.<init>(r1)
            r3.mo48052d(r4)
        L85:
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r8 = r7.this$0
            kotlinx.coroutines.flow.v0 r8 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48914W(r8)
            com.yandex.pay.internal.strategy.chrome.presentation.a$a r1 = com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13763a.a.f41043a
            r7.label = r2
            java.lang.Object r8 = r8.emit(r1, r7)
            if (r8 != r0) goto L96
        L95:
            return r0
        L96:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$createRedirectId$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ChromeTabActivityViewModel$createRedirectId$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
