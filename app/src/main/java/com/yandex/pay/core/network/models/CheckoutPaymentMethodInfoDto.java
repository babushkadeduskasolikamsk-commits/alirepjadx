package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.paytoken.PaymentMethodTypeDto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002\u001d)B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0016R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\"\u0012\u0004\b%\u0010!\u001a\u0004\b#\u0010$R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001e\u0012\u0004\b(\u0010!\u001a\u0004\b'\u0010\u0016¨\u0006*"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CheckoutPaymentMethodInfoDto;", "", "", "seen0", "", "cardNetworkDto", "Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "paymentMethodType", "lastFourDigits", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/CheckoutPaymentMethodInfoDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCardNetworkDto", "getCardNetworkDto$annotations", "()V", "Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "getPaymentMethodType", "()Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "getPaymentMethodType$annotations", "c", "getLastFourDigits", "getLastFourDigits$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CheckoutPaymentMethodInfoDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final InterfaceC20417b[] f40265d = {null, PaymentMethodTypeDto.INSTANCE.serializer(), null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String cardNetworkDto;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PaymentMethodTypeDto paymentMethodType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String lastFourDigits;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CheckoutPaymentMethodInfoDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/CheckoutPaymentMethodInfoDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13553a.f40269a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.CheckoutPaymentMethodInfoDto$a */
    public /* synthetic */ class C13553a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13553a f40269a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13553a c13553a = new C13553a();
            f40269a = c13553a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.CheckoutPaymentMethodInfoDto", c13553a, 3);
            c22109g2.m70506o("card_network", false);
            c22109g2.m70506o("type", false);
            c22109g2.m70506o("card_last4", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckoutPaymentMethodInfoDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            PaymentMethodTypeDto paymentMethodTypeDto;
            String strMo60357D;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = CheckoutPaymentMethodInfoDto.f40265d;
            String strMo60357D2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                paymentMethodTypeDto = (PaymentMethodTypeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], null);
                str = strMo60357D3;
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                i11 = 7;
            } else {
                PaymentMethodTypeDto paymentMethodTypeDto2 = null;
                String strMo60357D4 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        paymentMethodTypeDto2 = (PaymentMethodTypeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], paymentMethodTypeDto2);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                str = strMo60357D2;
                paymentMethodTypeDto = paymentMethodTypeDto2;
                strMo60357D = strMo60357D4;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CheckoutPaymentMethodInfoDto(i11, str, paymentMethodTypeDto, strMo60357D, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CheckoutPaymentMethodInfoDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CheckoutPaymentMethodInfoDto.m48109b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417b = CheckoutPaymentMethodInfoDto.f40265d[1];
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, interfaceC20417b, c22180v2};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ CheckoutPaymentMethodInfoDto(int i11, String str, PaymentMethodTypeDto paymentMethodTypeDto, String str2, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13553a.f40269a.getDescriptor());
        }
        this.cardNetworkDto = str;
        this.paymentMethodType = paymentMethodTypeDto;
        this.lastFourDigits = str2;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48109b(CheckoutPaymentMethodInfoDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40265d;
        output.mo69759s(serialDesc, 0, self.cardNetworkDto);
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.paymentMethodType);
        output.mo69759s(serialDesc, 2, self.lastFourDigits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutPaymentMethodInfoDto)) {
            return false;
        }
        CheckoutPaymentMethodInfoDto checkoutPaymentMethodInfoDto = (CheckoutPaymentMethodInfoDto) other;
        return Intrinsics.areEqual(this.cardNetworkDto, checkoutPaymentMethodInfoDto.cardNetworkDto) && this.paymentMethodType == checkoutPaymentMethodInfoDto.paymentMethodType && Intrinsics.areEqual(this.lastFourDigits, checkoutPaymentMethodInfoDto.lastFourDigits);
    }

    public int hashCode() {
        return (((this.cardNetworkDto.hashCode() * 31) + this.paymentMethodType.hashCode()) * 31) + this.lastFourDigits.hashCode();
    }

    public String toString() {
        return "CheckoutPaymentMethodInfoDto(cardNetworkDto=" + this.cardNetworkDto + ", paymentMethodType=" + this.paymentMethodType + ", lastFourDigits=" + this.lastFourDigits + ")";
    }
}
