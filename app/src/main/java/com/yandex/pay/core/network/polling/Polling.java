package com.yandex.pay.core.network.polling;

import g70.C14773a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Polling {

    /* renamed from: a */
    public final Function1 f40768a;

    /* renamed from: b */
    public final Function2 f40769b;

    /* renamed from: c */
    public final C13679a f40770c;

    /* renamed from: d */
    public final C14773a f40771d;

    /* renamed from: com.yandex.pay.core.network.polling.Polling$a */
    public /* synthetic */ class C13678a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40772a;

        static {
            int[] iArr = new int[PollingStep.values().length];
            try {
                iArr[PollingStep.Retry.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PollingStep.Done.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40772a = iArr;
        }
    }

    public Polling(Function1 pollFunc, Function2 nextStep, C13679a pollingOptions, C14773a startTimeMark) {
        Intrinsics.checkNotNullParameter(pollFunc, "pollFunc");
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        Intrinsics.checkNotNullParameter(pollingOptions, "pollingOptions");
        Intrinsics.checkNotNullParameter(startTimeMark, "startTimeMark");
        this.f40768a = pollFunc;
        this.f40769b = nextStep;
        this.f40770c = pollingOptions;
        this.f40771d = startTimeMark;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48641c(int r10, kotlin.coroutines.Continuation r11) throws com.yandex.pay.core.network.polling.PollingException {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.yandex.pay.core.network.polling.Polling$poll$3
            if (r0 == 0) goto L13
            r0 = r11
            com.yandex.pay.core.network.polling.Polling$poll$3 r0 = (com.yandex.pay.core.network.polling.Polling$poll$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.core.network.polling.Polling$poll$3 r0 = new com.yandex.pay.core.network.polling.Polling$poll$3
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r11)
            return r11
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$1
            java.lang.Object r6 = r0.L$0
            com.yandex.pay.core.network.polling.Polling r6 = (com.yandex.pay.core.network.polling.Polling) r6
            kotlin.ResultKt.throwOnFailure(r11)
            goto L75
        L43:
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$0
            com.yandex.pay.core.network.polling.Polling r2 = (com.yandex.pay.core.network.polling.Polling) r2
            kotlin.ResultKt.throwOnFailure(r11)
            r6 = r2
            goto L61
        L4e:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.jvm.functions.Function1 r11 = r9.f40768a
            r0.L$0 = r9
            r0.I$0 = r10
            r0.label = r5
            java.lang.Object r11 = r11.invoke(r0)
            if (r11 != r1) goto L60
            goto L98
        L60:
            r6 = r9
        L61:
            kotlin.jvm.functions.Function2 r2 = r6.f40769b
            r0.L$0 = r6
            r0.L$1 = r11
            r0.I$0 = r10
            r0.label = r4
            java.lang.Object r2 = r2.invoke(r11, r0)
            if (r2 != r1) goto L72
            goto L98
        L72:
            r8 = r2
            r2 = r11
            r11 = r8
        L75:
            com.yandex.pay.core.network.polling.PollingStep r11 = (com.yandex.pay.core.network.polling.PollingStep) r11
            int[] r7 = com.yandex.pay.core.network.polling.Polling.C13678a.f40772a
            int r11 = r11.ordinal()
            r11 = r7[r11]
            if (r11 == r5) goto L8a
            if (r11 != r4) goto L84
            return r2
        L84:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L8a:
            int r10 = r10 + r5
            r11 = 0
            r0.L$0 = r11
            r0.L$1 = r11
            r0.label = r3
            java.lang.Object r10 = r6.m48643e(r10, r0)
            if (r10 != r1) goto L99
        L98:
            return r1
        L99:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.polling.Polling.m48641c(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48642d(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.yandex.pay.core.network.polling.Polling$poll$1
            if (r0 == 0) goto L13
            r0 = r5
            com.yandex.pay.core.network.polling.Polling$poll$1 r0 = (com.yandex.pay.core.network.polling.Polling$poll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.core.network.polling.Polling$poll$1 r0 = new com.yandex.pay.core.network.polling.Polling$poll$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L29
            goto L42
        L29:
            r5 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            r5 = 0
            java.lang.Object r5 = r4.m48641c(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L42
            return r1
        L42:
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)     // Catch: java.lang.Throwable -> L29
            return r5
        L47:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.polling.Polling.m48642d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48643e(int r10, kotlin.coroutines.Continuation r11) throws com.yandex.pay.core.network.polling.PollingException {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.yandex.pay.core.network.polling.Polling$retry$1
            if (r0 == 0) goto L13
            r0 = r11
            com.yandex.pay.core.network.polling.Polling$retry$1 r0 = (com.yandex.pay.core.network.polling.Polling$retry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.core.network.polling.Polling$retry$1 r0 = new com.yandex.pay.core.network.polling.Polling$retry$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r11)
            return r11
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L34:
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$0
            com.yandex.pay.core.network.polling.Polling r2 = (com.yandex.pay.core.network.polling.Polling) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L67
        L3e:
            kotlin.ResultKt.throwOnFailure(r11)
            g70.a r11 = r9.f40771d
            long r5 = r11.m51939a()
            com.yandex.pay.core.network.polling.a r11 = r9.f40770c
            long r7 = r11.m48646b()
            int r11 = kotlin.time.Duration.m75655compareToLRDsOJo(r5, r7)
            if (r11 > 0) goto L74
            com.yandex.pay.core.network.polling.a r11 = r9.f40770c
            long r5 = r11.m48645a()
            r0.L$0 = r9
            r0.I$0 = r10
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.m58191c(r5, r0)
            if (r11 != r1) goto L66
            goto L72
        L66:
            r2 = r9
        L67:
            r11 = 0
            r0.L$0 = r11
            r0.label = r3
            java.lang.Object r10 = r2.m48641c(r10, r0)
            if (r10 != r1) goto L73
        L72:
            return r1
        L73:
            return r10
        L74:
            com.yandex.pay.core.network.polling.PollingException r10 = new com.yandex.pay.core.network.polling.PollingException
            java.lang.String r11 = "Timeout reached"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.polling.Polling.m48643e(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
