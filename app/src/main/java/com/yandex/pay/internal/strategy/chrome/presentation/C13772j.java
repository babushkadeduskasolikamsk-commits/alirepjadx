package com.yandex.pay.internal.strategy.chrome.presentation;

/* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.j */
/* loaded from: classes4.dex */
public final class C13772j {

    /* renamed from: a */
    public static final C13772j f41059a = new C13772j();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r0.equals("error") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r0.equals("abort") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r0.equals("failure") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        return new com.yandex.pay.YPayResult.Failure("transaction error", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r0.equals("cancel") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        return com.yandex.pay.YPayResult.Cancelled.f40139a;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.yandex.pay.YPayResult m48985a(android.net.Uri r4) {
        /*
            r3 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "metadata"
            java.lang.String r0 = r4.getQueryParameter(r0)
            if (r0 == 0) goto L13
            com.yandex.pay.Metadata r1 = new com.yandex.pay.Metadata
            r1.<init>(r0)
            goto L14
        L13:
            r1 = 0
        L14:
            java.lang.String r0 = "result"
            java.lang.String r0 = r4.getQueryParameter(r0)
            if (r0 == 0) goto L77
            int r2 = r0.hashCode()
            switch(r2) {
                case -1867169789: goto L53;
                case -1367724422: goto L47;
                case -1086574198: goto L36;
                case 92611376: goto L2d;
                case 96784904: goto L24;
                default: goto L23;
            }
        L23:
            goto L77
        L24:
            java.lang.String r4 = "error"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L3f
            goto L77
        L2d:
            java.lang.String r4 = "abort"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L50
            goto L77
        L36:
            java.lang.String r4 = "failure"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L3f
            goto L77
        L3f:
            com.yandex.pay.YPayResult$Failure r4 = new com.yandex.pay.YPayResult$Failure
            java.lang.String r0 = "transaction error"
            r4.<init>(r0, r1)
            return r4
        L47:
            java.lang.String r4 = "cancel"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L50
            goto L77
        L50:
            com.yandex.pay.YPayResult$Cancelled r4 = com.yandex.pay.YPayResult.Cancelled.f40139a
            return r4
        L53:
            java.lang.String r2 = "success"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L5c
            goto L77
        L5c:
            java.lang.String r0 = "orderId"
            java.lang.String r4 = r4.getQueryParameter(r0)
            if (r4 == 0) goto L6f
            com.yandex.pay.YPayResult$Success r0 = new com.yandex.pay.YPayResult$Success
            com.yandex.pay.OrderId r2 = new com.yandex.pay.OrderId
            r2.<init>(r4)
            r0.<init>(r2, r1)
            return r0
        L6f:
            com.yandex.pay.YPayResult$Failure r4 = new com.yandex.pay.YPayResult$Failure
            java.lang.String r0 = "failed to parse order ID"
            r4.<init>(r0, r1)
            return r4
        L77:
            com.yandex.pay.YPayResult$Failure r4 = new com.yandex.pay.YPayResult$Failure
            java.lang.String r0 = "incorrect payment url"
            r4.<init>(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.internal.strategy.chrome.presentation.C13772j.m48985a(android.net.Uri):com.yandex.pay.YPayResult");
    }
}
