package com.aliexpress.android.aerPaymentService.fusionFunctions;

import com.aliexpress.android.aerPaymentService.common.domain.pojo.BankCardConfig;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.PaymentChannel;
import kotlin.jvm.internal.Intrinsics;
import p526qo.C20507a;
import ru.aliexpress.payment.android_card_encryption.pojo.CardData;
import ze0.InterfaceC23398a;

/* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.a */
/* loaded from: classes.dex */
public final class C7647a extends AbstractC7649c {

    /* renamed from: c */
    public final String f23670c = "encodeBankCard";

    @Override // com.aliexpress.android.aerPaymentService.fusionFunctions.AbstractC7649c
    /* renamed from: c */
    public String mo29018c(BankCardConfig bankCardConfig, PaymentChannel paymentChannel, String puid, String jsonStringObject) {
        Intrinsics.checkNotNullParameter(bankCardConfig, "bankCardConfig");
        Intrinsics.checkNotNullParameter(paymentChannel, "paymentChannel");
        Intrinsics.checkNotNullParameter(puid, "puid");
        Intrinsics.checkNotNullParameter(jsonStringObject, "jsonStringObject");
        InterfaceC23398a interfaceC23398aM65551a = C20507a.f60295a.m65551a(paymentChannel, bankCardConfig, puid);
        CardData cardData = (CardData) m29021d().m44585n(jsonStringObject, CardData.class);
        Intrinsics.checkNotNull(cardData);
        return interfaceC23398aM65551a.mo678a(cardData);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23670c;
    }
}
