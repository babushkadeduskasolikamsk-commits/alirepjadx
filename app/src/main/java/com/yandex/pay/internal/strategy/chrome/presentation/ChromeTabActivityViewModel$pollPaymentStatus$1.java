package com.yandex.pay.internal.strategy.chrome.presentation;

import com.alibaba.wireless.security.SecExceptionCode;
import com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$pollPaymentStatus$1", m58029f = "ChromeTabActivityViewModel.kt", m58030i = {}, m58031l = {106, 106, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChromeTabActivityViewModel$pollPaymentStatus$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChromeTabActivityViewModel this$0;

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$pollPaymentStatus$1$a */
    public /* synthetic */ class C13755a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41029a;

        static {
            int[] iArr = new int[SimplifiedPaymentStatus.values().length];
            try {
                iArr[SimplifiedPaymentStatus.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SimplifiedPaymentStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SimplifiedPaymentStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41029a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChromeTabActivityViewModel$pollPaymentStatus$1(ChromeTabActivityViewModel chromeTabActivityViewModel, Continuation<? super ChromeTabActivityViewModel$pollPaymentStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = chromeTabActivityViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChromeTabActivityViewModel$pollPaymentStatus$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009b, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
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
            goto L9e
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
            com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase r8 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48913V(r8)
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r1 = r7.this$0
            java.lang.String r1 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48912U(r1)
            r7.label = r4
            java.lang.Object r8 = r8.mo48014a(r1, r7)
            if (r8 != r0) goto L3e
            goto L9d
        L3e:
            kotlinx.coroutines.flow.d r8 = (kotlinx.coroutines.flow.InterfaceC18294d) r8
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.flow.AbstractC18300f.m58779C(r8, r7)
            if (r8 != r0) goto L49
            goto L9d
        L49:
            n80.a r8 = (n80.C19401a) r8
            r1 = 0
            if (r8 == 0) goto L53
            com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus r8 = r8.m62162a()
            goto L54
        L53:
            r8 = r1
        L54:
            r5 = -1
            if (r8 != 0) goto L59
            r8 = -1
            goto L61
        L59:
            int[] r6 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$pollPaymentStatus$1.C13755a.f41029a
            int r8 = r8.ordinal()
            r8 = r6[r8]
        L61:
            if (r8 == r5) goto L85
            if (r8 == r4) goto L7d
            if (r8 == r3) goto L70
            if (r8 != r2) goto L6a
            goto L85
        L6a:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L70:
            com.yandex.pay.YPayResult$Success r8 = new com.yandex.pay.YPayResult$Success
            com.yandex.pay.OrderId r3 = new com.yandex.pay.OrderId
            java.lang.String r4 = ""
            r3.<init>(r4)
            r8.<init>(r3, r1)
            goto L87
        L7d:
            com.yandex.pay.YPayResult$Failure r8 = new com.yandex.pay.YPayResult$Failure
            java.lang.String r3 = "transaction error"
            r8.<init>(r3, r1)
            goto L87
        L85:
            com.yandex.pay.YPayResult$Cancelled r8 = com.yandex.pay.YPayResult.Cancelled.f40139a
        L87:
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r1 = r7.this$0
            kotlinx.coroutines.flow.w0 r1 = com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48915X(r1)
            com.yandex.pay.YPayResult r8 = com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13764b.a.m48969b(r8)
            com.yandex.pay.internal.strategy.chrome.presentation.b$a r8 = com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13764b.a.m48968a(r8)
            r7.label = r2
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L9e
        L9d:
            return r0
        L9e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$pollPaymentStatus$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ChromeTabActivityViewModel$pollPaymentStatus$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
