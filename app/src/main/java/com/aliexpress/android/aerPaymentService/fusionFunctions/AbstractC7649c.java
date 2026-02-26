package com.aliexpress.android.aerPaymentService.fusionFunctions;

import com.aliexpress.android.aerPaymentService.common.domain.pojo.BankCardConfig;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.PaymentChannel;
import com.fusion.functions.InterfaceC8684c;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18803m;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.c */
/* loaded from: classes.dex */
public abstract class AbstractC7649c implements InterfaceC8684c {

    /* renamed from: b */
    public static final a f23671b = new a(null);

    /* renamed from: a */
    public final Lazy f23672a = LazyKt.lazy(new Function0() { // from class: com.aliexpress.android.aerPaymentService.fusionFunctions.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC7649c.m29020e();
        }
    });

    /* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: e */
    public static final Gson m29020e() {
        return new Gson();
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public final InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        InterfaceC18801k interfaceC18801kM32886e;
        JsonElement jsonElementMo60470a;
        String string;
        String strM60492c;
        String strM60492c2;
        JsonElement jsonElementMo60470a2;
        String string2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        try {
            interfaceC18801kM32886e = args.m32886e(0);
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            args.m32885d(5, AbstractC18803m.m60500a(message));
        }
        if (interfaceC18801kM32886e == null || (jsonElementMo60470a = interfaceC18801kM32886e.mo60470a()) == null || (string = jsonElementMo60470a.toString()) == null) {
            throw new IllegalArgumentException("args[0] bankCardConfig is null");
        }
        BankCardConfig bankCardConfig = (BankCardConfig) m29021d().m44585n(string, BankCardConfig.class);
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18800j c18800j = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
        if (c18800j == null || (strM60492c = c18800j.m60492c()) == null) {
            throw new IllegalArgumentException("args[1] paymentChannel is null");
        }
        PaymentChannel paymentChannel = PaymentChannel.INSTANCE.parse(strM60492c);
        if (paymentChannel == null) {
            throw new IllegalArgumentException("paymentChannel cannot be parsed");
        }
        InterfaceC18801k interfaceC18801kM32886e3 = args.m32886e(2);
        C18800j c18800j2 = interfaceC18801kM32886e3 instanceof C18800j ? (C18800j) interfaceC18801kM32886e3 : null;
        if (c18800j2 == null || (strM60492c2 = c18800j2.m60492c()) == null) {
            throw new IllegalArgumentException("args[2] puid is null");
        }
        InterfaceC18801k interfaceC18801kM32886e4 = args.m32886e(3);
        if (interfaceC18801kM32886e4 == null || (jsonElementMo60470a2 = interfaceC18801kM32886e4.mo60470a()) == null || (string2 = jsonElementMo60470a2.toString()) == null) {
            throw new IllegalArgumentException("args[3] message is null");
        }
        Intrinsics.checkNotNull(bankCardConfig);
        args.m32885d(4, AbstractC18803m.m60500a(mo29018c(bankCardConfig, paymentChannel, strM60492c2, string2)));
        return null;
    }

    /* renamed from: c */
    public abstract String mo29018c(BankCardConfig bankCardConfig, PaymentChannel paymentChannel, String str, String str2);

    /* renamed from: d */
    public final Gson m29021d() {
        return (Gson) this.f23672a.getValue();
    }
}
