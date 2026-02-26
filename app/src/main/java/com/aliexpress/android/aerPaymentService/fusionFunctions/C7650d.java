package com.aliexpress.android.aerPaymentService.fusionFunctions;

import com.aliexpress.android.aerPaymentService.common.domain.pojo.BankCardConfig;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.PaymentChannel;
import kotlin.jvm.internal.Intrinsics;
import p526qo.C20507a;

/* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.d */
/* loaded from: classes.dex */
public final class C7650d extends AbstractC7649c {

    /* renamed from: c */
    public final String f23673c = "payment.encodeJson";

    @Override // com.aliexpress.android.aerPaymentService.fusionFunctions.AbstractC7649c
    /* renamed from: c */
    public String mo29018c(BankCardConfig bankCardConfig, PaymentChannel paymentChannel, String puid, String jsonStringObject) {
        Intrinsics.checkNotNullParameter(bankCardConfig, "bankCardConfig");
        Intrinsics.checkNotNullParameter(paymentChannel, "paymentChannel");
        Intrinsics.checkNotNullParameter(puid, "puid");
        Intrinsics.checkNotNullParameter(jsonStringObject, "jsonStringObject");
        return C20507a.f60295a.m65551a(paymentChannel, bankCardConfig, puid).mo679b(jsonStringObject);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23673c;
    }
}
