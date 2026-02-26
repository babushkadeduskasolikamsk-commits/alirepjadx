package com.yandex.pay.core.network.models.paytoken;

import com.yandex.pay.core.network.models.ContactDto;
import com.yandex.pay.core.network.models.cards.CardId;
import com.yandex.pay.core.network.models.paytoken.PaymentSheetDto;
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

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 52\u00020\u0001:\u0002\u00175BM\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001aR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010!\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u001aR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010$\u001a\u0004\b*\u0010+R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010$\u001a\u0004\b/\u00100R \u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010!\u0012\u0004\b4\u0010$\u001a\u0004\b3\u0010\u001a¨\u00066"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/CheckoutDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/cards/CardId;", "cardId", "", "merchantOrigin", "Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "sheet", "Lcom/yandex/pay/core/network/models/ContactDto;", "billingContact", "challengeReturnPath", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;Lcom/yandex/pay/core/network/models/ContactDto;Ljava/lang/String;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/paytoken/CheckoutDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardId-EhxD-PU", "getCardId-EhxD-PU$annotations", "()V", "b", "getMerchantOrigin", "getMerchantOrigin$annotations", "c", "Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "getSheet", "()Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "getSheet$annotations", "d", "Lcom/yandex/pay/core/network/models/ContactDto;", "getBillingContact", "()Lcom/yandex/pay/core/network/models/ContactDto;", "getBillingContact$annotations", "e", "getChallengeReturnPath", "getChallengeReturnPath$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CheckoutDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String cardId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String merchantOrigin;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PaymentSheetDto sheet;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ContactDto billingContact;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String challengeReturnPath;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/CheckoutDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/CheckoutDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13644a.f40630a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.paytoken.CheckoutDto$a */
    public /* synthetic */ class C13644a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13644a f40630a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13644a c13644a = new C13644a();
            f40630a = c13644a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.paytoken.CheckoutDto", c13644a, 5);
            c22109g2.m70506o("card_id", false);
            c22109g2.m70506o("merchant_origin", true);
            c22109g2.m70506o("sheet", false);
            c22109g2.m70506o("billing_contact", false);
            c22109g2.m70506o("challenge_return_path", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckoutDto deserialize(InterfaceC21831e decoder) {
            String value;
            ContactDto contactDto;
            String strMo60357D;
            PaymentSheetDto paymentSheetDto;
            String str;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                CardId cardId = (CardId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, CardId.C13619a.f40548a, null);
                value = cardId != null ? cardId.getValue() : null;
                String str2 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, null);
                PaymentSheetDto paymentSheetDto2 = (PaymentSheetDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, PaymentSheetDto.C13650a.f40662a, null);
                contactDto = (ContactDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, ContactDto.C13555a.f40279a, null);
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                paymentSheetDto = paymentSheetDto2;
                str = str2;
                i11 = 31;
            } else {
                value = null;
                ContactDto contactDto2 = null;
                String strMo60357D2 = null;
                PaymentSheetDto paymentSheetDto3 = null;
                String str3 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        CardId cardId2 = (CardId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, CardId.C13619a.f40548a, value != null ? CardId.m48350a(value) : null);
                        value = cardId2 != null ? cardId2.getValue() : null;
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str3);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        paymentSheetDto3 = (PaymentSheetDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, PaymentSheetDto.C13650a.f40662a, paymentSheetDto3);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        contactDto2 = (ContactDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, ContactDto.C13555a.f40279a, contactDto2);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                        i12 |= 16;
                    }
                }
                contactDto = contactDto2;
                strMo60357D = strMo60357D2;
                paymentSheetDto = paymentSheetDto3;
                str = str3;
                i11 = i12;
            }
            String str4 = value;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CheckoutDto(i11, str4, str, paymentSheetDto, contactDto, strMo60357D, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CheckoutDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CheckoutDto.m48489a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{CardId.C13619a.f40548a, AbstractC20722a.m66310u(c22180v2), PaymentSheetDto.C13650a.f40662a, AbstractC20722a.m66310u(ContactDto.C13555a.f40279a), c22180v2};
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

    public /* synthetic */ CheckoutDto(int i11, String str, String str2, PaymentSheetDto paymentSheetDto, ContactDto contactDto, String str3, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, str2, paymentSheetDto, contactDto, str3, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48489a(CheckoutDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, CardId.C13619a.f40548a, CardId.m48350a(self.cardId));
        if (output.mo60133u(serialDesc, 1) || self.merchantOrigin != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.merchantOrigin);
        }
        output.mo69755k(serialDesc, 2, PaymentSheetDto.C13650a.f40662a, self.sheet);
        output.mo60156D(serialDesc, 3, ContactDto.C13555a.f40279a, self.billingContact);
        output.mo69759s(serialDesc, 4, self.challengeReturnPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutDto)) {
            return false;
        }
        CheckoutDto checkoutDto = (CheckoutDto) other;
        return CardId.m48353d(this.cardId, checkoutDto.cardId) && Intrinsics.areEqual(this.merchantOrigin, checkoutDto.merchantOrigin) && Intrinsics.areEqual(this.sheet, checkoutDto.sheet) && Intrinsics.areEqual(this.billingContact, checkoutDto.billingContact) && Intrinsics.areEqual(this.challengeReturnPath, checkoutDto.challengeReturnPath);
    }

    public int hashCode() {
        int iM48354e = CardId.m48354e(this.cardId) * 31;
        String str = this.merchantOrigin;
        int iHashCode = (((iM48354e + (str == null ? 0 : str.hashCode())) * 31) + this.sheet.hashCode()) * 31;
        ContactDto contactDto = this.billingContact;
        return ((iHashCode + (contactDto != null ? contactDto.hashCode() : 0)) * 31) + this.challengeReturnPath.hashCode();
    }

    public String toString() {
        return "CheckoutDto(cardId=" + CardId.m48355f(this.cardId) + ", merchantOrigin=" + this.merchantOrigin + ", sheet=" + this.sheet + ", billingContact=" + this.billingContact + ", challengeReturnPath=" + this.challengeReturnPath + ")";
    }

    public /* synthetic */ CheckoutDto(int i11, String str, String str2, PaymentSheetDto paymentSheetDto, ContactDto contactDto, String str3, AbstractC22159q2 abstractC22159q2) {
        if (29 != (i11 & 29)) {
            AbstractC22084b2.m70440a(i11, 29, C13644a.f40630a.getDescriptor());
        }
        this.cardId = str;
        if ((i11 & 2) == 0) {
            this.merchantOrigin = null;
        } else {
            this.merchantOrigin = str2;
        }
        this.sheet = paymentSheetDto;
        this.billingContact = contactDto;
        this.challengeReturnPath = str3;
    }
}
