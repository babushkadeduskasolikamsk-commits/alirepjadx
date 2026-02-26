package com.yandex.pay.data.network.pay.models.redirect;

import com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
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

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0081\b\u0018\u0000 12\u00020\u0001:\u0002 1BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0019R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010!\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u0019R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010!\u0012\u0004\b)\u0010$\u001a\u0004\b(\u0010\u0019R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010*\u0012\u0004\b-\u0010$\u001a\u0004\b+\u0010,R\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010*\u0012\u0004\b.\u0010$\u001a\u0004\b%\u0010,R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010!\u0012\u0004\b0\u0010$\u001a\u0004\b/\u0010\u0019¨\u00062"}, m57991d2 = {"Lcom/yandex/pay/data/network/pay/models/redirect/PaymentUrlMetaInfoResponseDto;", "", "", "seen0", "", "orderToken", "merchantId", "longUrl", "Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus;", "orderStatus", "lastTransactionStatus", "returnUrl", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus;Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "h", "(Lcom/yandex/pay/data/network/pay/models/redirect/PaymentUrlMetaInfoResponseDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "getOrderToken$annotations", "()V", "b", "d", "getMerchantId$annotations", "c", "getLongUrl$annotations", "Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus;", "e", "()Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus;", "getOrderStatus$annotations", "getLastTransactionStatus$annotations", "g", "getReturnUrl$annotations", "Companion", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class PaymentUrlMetaInfoResponseDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final InterfaceC20417b[] f40959g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String orderToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String merchantId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String longUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SimplifiedPaymentStatus orderStatus;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SimplifiedPaymentStatus lastTransactionStatus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String returnUrl;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/data/network/pay/models/redirect/PaymentUrlMetaInfoResponseDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/data/network/pay/models/redirect/PaymentUrlMetaInfoResponseDto;", "serializer", "()Lqa0/b;", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13730a.f40966a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto$a */
    public /* synthetic */ class C13730a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13730a f40966a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13730a c13730a = new C13730a();
            f40966a = c13730a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto", c13730a, 6);
            c22109g2.m70506o("order_token", false);
            c22109g2.m70506o("merchant_id", false);
            c22109g2.m70506o("full_payment_url", false);
            c22109g2.m70506o("simplified_status", false);
            c22109g2.m70506o("simplified_current_status", true);
            c22109g2.m70506o("return_url", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PaymentUrlMetaInfoResponseDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            SimplifiedPaymentStatus simplifiedPaymentStatus;
            SimplifiedPaymentStatus simplifiedPaymentStatus2;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = PaymentUrlMetaInfoResponseDto.f40959g;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                SimplifiedPaymentStatus simplifiedPaymentStatus3 = (SimplifiedPaymentStatus) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, interfaceC20417bArr[3], null);
                simplifiedPaymentStatus2 = (SimplifiedPaymentStatus) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, interfaceC20417bArr[4], null);
                str = strMo60357D2;
                str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, null);
                str3 = strMo60357D4;
                simplifiedPaymentStatus = simplifiedPaymentStatus3;
                str2 = strMo60357D3;
                i11 = 63;
            } else {
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                SimplifiedPaymentStatus simplifiedPaymentStatus4 = null;
                SimplifiedPaymentStatus simplifiedPaymentStatus5 = null;
                String str5 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                            continue;
                        case 0:
                            strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                            i12 |= 1;
                            continue;
                        case 1:
                            strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                            i12 |= 2;
                            break;
                        case 2:
                            strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                            i12 |= 4;
                            break;
                        case 3:
                            simplifiedPaymentStatus4 = (SimplifiedPaymentStatus) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, interfaceC20417bArr[3], simplifiedPaymentStatus4);
                            i12 |= 8;
                            break;
                        case 4:
                            simplifiedPaymentStatus5 = (SimplifiedPaymentStatus) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, interfaceC20417bArr[4], simplifiedPaymentStatus5);
                            i12 |= 16;
                            break;
                        case 5:
                            str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, str5);
                            i12 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = strMo60357D5;
                str3 = strMo60357D6;
                simplifiedPaymentStatus = simplifiedPaymentStatus4;
                simplifiedPaymentStatus2 = simplifiedPaymentStatus5;
                str4 = str5;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new PaymentUrlMetaInfoResponseDto(i11, str, str2, str3, simplifiedPaymentStatus, simplifiedPaymentStatus2, str4, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, PaymentUrlMetaInfoResponseDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            PaymentUrlMetaInfoResponseDto.m48825h(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = PaymentUrlMetaInfoResponseDto.f40959g;
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, interfaceC20417bArr[3], AbstractC20722a.m66310u(interfaceC20417bArr[4]), AbstractC20722a.m66310u(c22180v2)};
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

    static {
        SimplifiedPaymentStatus.Companion companion = SimplifiedPaymentStatus.INSTANCE;
        f40959g = new InterfaceC20417b[]{null, null, null, companion.serializer(), companion.serializer(), null};
    }

    public /* synthetic */ PaymentUrlMetaInfoResponseDto(int i11, String str, String str2, String str3, SimplifiedPaymentStatus simplifiedPaymentStatus, SimplifiedPaymentStatus simplifiedPaymentStatus2, String str4, AbstractC22159q2 abstractC22159q2) {
        if (15 != (i11 & 15)) {
            AbstractC22084b2.m70440a(i11, 15, C13730a.f40966a.getDescriptor());
        }
        this.orderToken = str;
        this.merchantId = str2;
        this.longUrl = str3;
        this.orderStatus = simplifiedPaymentStatus;
        if ((i11 & 16) == 0) {
            this.lastTransactionStatus = null;
        } else {
            this.lastTransactionStatus = simplifiedPaymentStatus2;
        }
        if ((i11 & 32) == 0) {
            this.returnUrl = null;
        } else {
            this.returnUrl = str4;
        }
    }

    /* renamed from: h */
    public static final /* synthetic */ void m48825h(PaymentUrlMetaInfoResponseDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40959g;
        output.mo69759s(serialDesc, 0, self.orderToken);
        output.mo69759s(serialDesc, 1, self.merchantId);
        output.mo69759s(serialDesc, 2, self.longUrl);
        output.mo69755k(serialDesc, 3, interfaceC20417bArr[3], self.orderStatus);
        if (output.mo60133u(serialDesc, 4) || self.lastTransactionStatus != null) {
            output.mo60156D(serialDesc, 4, interfaceC20417bArr[4], self.lastTransactionStatus);
        }
        if (!output.mo60133u(serialDesc, 5) && self.returnUrl == null) {
            return;
        }
        output.mo60156D(serialDesc, 5, C22180v2.f65818a, self.returnUrl);
    }

    /* renamed from: b, reason: from getter */
    public final SimplifiedPaymentStatus getLastTransactionStatus() {
        return this.lastTransactionStatus;
    }

    /* renamed from: c, reason: from getter */
    public final String getLongUrl() {
        return this.longUrl;
    }

    /* renamed from: d, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* renamed from: e, reason: from getter */
    public final SimplifiedPaymentStatus getOrderStatus() {
        return this.orderStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentUrlMetaInfoResponseDto)) {
            return false;
        }
        PaymentUrlMetaInfoResponseDto paymentUrlMetaInfoResponseDto = (PaymentUrlMetaInfoResponseDto) other;
        return Intrinsics.areEqual(this.orderToken, paymentUrlMetaInfoResponseDto.orderToken) && Intrinsics.areEqual(this.merchantId, paymentUrlMetaInfoResponseDto.merchantId) && Intrinsics.areEqual(this.longUrl, paymentUrlMetaInfoResponseDto.longUrl) && this.orderStatus == paymentUrlMetaInfoResponseDto.orderStatus && this.lastTransactionStatus == paymentUrlMetaInfoResponseDto.lastTransactionStatus && Intrinsics.areEqual(this.returnUrl, paymentUrlMetaInfoResponseDto.returnUrl);
    }

    /* renamed from: f, reason: from getter */
    public final String getOrderToken() {
        return this.orderToken;
    }

    /* renamed from: g, reason: from getter */
    public final String getReturnUrl() {
        return this.returnUrl;
    }

    public int hashCode() {
        int iHashCode = ((((((this.orderToken.hashCode() * 31) + this.merchantId.hashCode()) * 31) + this.longUrl.hashCode()) * 31) + this.orderStatus.hashCode()) * 31;
        SimplifiedPaymentStatus simplifiedPaymentStatus = this.lastTransactionStatus;
        int iHashCode2 = (iHashCode + (simplifiedPaymentStatus == null ? 0 : simplifiedPaymentStatus.hashCode())) * 31;
        String str = this.returnUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PaymentUrlMetaInfoResponseDto(orderToken=" + this.orderToken + ", merchantId=" + this.merchantId + ", longUrl=" + this.longUrl + ", orderStatus=" + this.orderStatus + ", lastTransactionStatus=" + this.lastTransactionStatus + ", returnUrl=" + this.returnUrl + ")";
    }
}
