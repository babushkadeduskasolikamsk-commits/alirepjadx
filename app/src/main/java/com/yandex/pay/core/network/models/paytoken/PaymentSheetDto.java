package com.yandex.pay.core.network.models.paytoken;

import com.yandex.pay.core.network.models.MerchantDataDto;
import com.yandex.pay.core.network.models.api.CountryCodeDto;
import com.yandex.pay.core.network.models.api.CurrencyCodeDto;
import com.yandex.pay.core.network.models.paytoken.OrderDto;
import com.yandex.pay.core.network.models.paytoken.PaymentMethodDto;
import java.util.List;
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
import ua0.AbstractC22117i0;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002%BB[\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010(R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010+\u0012\u0004\b.\u0010*\u001a\u0004\b,\u0010-R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00100\u0012\u0004\b3\u0010*\u001a\u0004\b1\u00102R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u0010*\u001a\u0004\b6\u00107R&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b=\u0010*\u001a\u0004\b;\u0010<R \u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bA\u0010*\u001a\u0004\b@\u0010 ¨\u0006C"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/api/CountryCodeDto;", "countryCode", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "currencyCode", "Lcom/yandex/pay/core/network/models/MerchantDataDto;", "merchant", "Lcom/yandex/pay/core/network/models/paytoken/OrderDto;", "order", "", "Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodDto;", "paymentMethods", "version", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/api/CountryCodeDto;Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;Lcom/yandex/pay/core/network/models/MerchantDataDto;Lcom/yandex/pay/core/network/models/paytoken/OrderDto;Ljava/util/List;ILua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/core/network/models/api/CountryCodeDto;", "getCountryCode", "()Lcom/yandex/pay/core/network/models/api/CountryCodeDto;", "getCountryCode$annotations", "()V", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode", "()Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode$annotations", "c", "Lcom/yandex/pay/core/network/models/MerchantDataDto;", "getMerchant", "()Lcom/yandex/pay/core/network/models/MerchantDataDto;", "getMerchant$annotations", "d", "Lcom/yandex/pay/core/network/models/paytoken/OrderDto;", "getOrder", "()Lcom/yandex/pay/core/network/models/paytoken/OrderDto;", "getOrder$annotations", "e", "Ljava/util/List;", "getPaymentMethods", "()Ljava/util/List;", "getPaymentMethods$annotations", "f", "I", "getVersion", "getVersion$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class PaymentSheetDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final InterfaceC20417b[] f40655g = {AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.api.CountryCodeDto", CountryCodeDto.values()), AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.api.CurrencyCodeDto", CurrencyCodeDto.values()), null, null, new C22101f(PaymentMethodDto.C13649a.f40654a), null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final CountryCodeDto countryCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CurrencyCodeDto currencyCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final MerchantDataDto merchant;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final OrderDto order;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List paymentMethods;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int version;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13650a.f40662a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.paytoken.PaymentSheetDto$a */
    public /* synthetic */ class C13650a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13650a f40662a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13650a c13650a = new C13650a();
            f40662a = c13650a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.paytoken.PaymentSheetDto", c13650a, 6);
            c22109g2.m70506o("country_code", false);
            c22109g2.m70506o("currency_code", false);
            c22109g2.m70506o("merchant", false);
            c22109g2.m70506o("order", false);
            c22109g2.m70506o("payment_methods", false);
            c22109g2.m70506o("version", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PaymentSheetDto deserialize(InterfaceC21831e decoder) {
            int iMo60356C;
            int i11;
            CountryCodeDto countryCodeDto;
            CurrencyCodeDto currencyCodeDto;
            MerchantDataDto merchantDataDto;
            OrderDto orderDto;
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = PaymentSheetDto.f40655g;
            int i12 = 5;
            if (interfaceC21829cMo60071b.mo60364n()) {
                CountryCodeDto countryCodeDto2 = (CountryCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                CurrencyCodeDto currencyCodeDto2 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], null);
                MerchantDataDto merchantDataDto2 = (MerchantDataDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, MerchantDataDto.C13575a.f40357a, null);
                OrderDto orderDto2 = (OrderDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, OrderDto.C13645a.f40635a, null);
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, interfaceC20417bArr[4], null);
                countryCodeDto = countryCodeDto2;
                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 5);
                orderDto = orderDto2;
                merchantDataDto = merchantDataDto2;
                currencyCodeDto = currencyCodeDto2;
                i11 = 63;
            } else {
                CountryCodeDto countryCodeDto3 = null;
                CurrencyCodeDto currencyCodeDto3 = null;
                MerchantDataDto merchantDataDto3 = null;
                OrderDto orderDto3 = null;
                List list2 = null;
                int iMo60356C2 = 0;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i12 = 5;
                            z11 = false;
                            continue;
                        case 0:
                            countryCodeDto3 = (CountryCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], countryCodeDto3);
                            i13 |= 1;
                            i12 = 5;
                            break;
                        case 1:
                            currencyCodeDto3 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], currencyCodeDto3);
                            i13 |= 2;
                            break;
                        case 2:
                            merchantDataDto3 = (MerchantDataDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, MerchantDataDto.C13575a.f40357a, merchantDataDto3);
                            i13 |= 4;
                            break;
                        case 3:
                            orderDto3 = (OrderDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, OrderDto.C13645a.f40635a, orderDto3);
                            i13 |= 8;
                            break;
                        case 4:
                            list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, interfaceC20417bArr[4], list2);
                            i13 |= 16;
                            break;
                        case 5:
                            iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, i12);
                            i13 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                iMo60356C = iMo60356C2;
                i11 = i13;
                countryCodeDto = countryCodeDto3;
                currencyCodeDto = currencyCodeDto3;
                merchantDataDto = merchantDataDto3;
                orderDto = orderDto3;
                list = list2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new PaymentSheetDto(i11, countryCodeDto, currencyCodeDto, merchantDataDto, orderDto, list, iMo60356C, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, PaymentSheetDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            PaymentSheetDto.m48513b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = PaymentSheetDto.f40655g;
            return new InterfaceC20417b[]{interfaceC20417bArr[0], interfaceC20417bArr[1], MerchantDataDto.C13575a.f40357a, OrderDto.C13645a.f40635a, interfaceC20417bArr[4], C22178v0.f65814a};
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

    public /* synthetic */ PaymentSheetDto(int i11, CountryCodeDto countryCodeDto, CurrencyCodeDto currencyCodeDto, MerchantDataDto merchantDataDto, OrderDto orderDto, List list, int i12, AbstractC22159q2 abstractC22159q2) {
        if (63 != (i11 & 63)) {
            AbstractC22084b2.m70440a(i11, 63, C13650a.f40662a.getDescriptor());
        }
        this.countryCode = countryCodeDto;
        this.currencyCode = currencyCodeDto;
        this.merchant = merchantDataDto;
        this.order = orderDto;
        this.paymentMethods = list;
        this.version = i12;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48513b(PaymentSheetDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40655g;
        output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.countryCode);
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.currencyCode);
        output.mo69755k(serialDesc, 2, MerchantDataDto.C13575a.f40357a, self.merchant);
        output.mo69755k(serialDesc, 3, OrderDto.C13645a.f40635a, self.order);
        output.mo69755k(serialDesc, 4, interfaceC20417bArr[4], self.paymentMethods);
        output.mo69757m(serialDesc, 5, self.version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSheetDto)) {
            return false;
        }
        PaymentSheetDto paymentSheetDto = (PaymentSheetDto) other;
        return this.countryCode == paymentSheetDto.countryCode && this.currencyCode == paymentSheetDto.currencyCode && Intrinsics.areEqual(this.merchant, paymentSheetDto.merchant) && Intrinsics.areEqual(this.order, paymentSheetDto.order) && Intrinsics.areEqual(this.paymentMethods, paymentSheetDto.paymentMethods) && this.version == paymentSheetDto.version;
    }

    public int hashCode() {
        return (((((((((this.countryCode.hashCode() * 31) + this.currencyCode.hashCode()) * 31) + this.merchant.hashCode()) * 31) + this.order.hashCode()) * 31) + this.paymentMethods.hashCode()) * 31) + this.version;
    }

    public String toString() {
        return "PaymentSheetDto(countryCode=" + this.countryCode + ", currencyCode=" + this.currencyCode + ", merchant=" + this.merchant + ", order=" + this.order + ", paymentMethods=" + this.paymentMethods + ", version=" + this.version + ")";
    }
}
