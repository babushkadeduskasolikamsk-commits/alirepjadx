package com.yandex.pay.core.network.models;

import androidx.paging.AbstractC2394o;
import com.p125uc.webview.export.extension.UCCore;
import com.yandex.pay.core.network.models.CartDto;
import com.yandex.pay.core.network.models.DiscountsDto;
import com.yandex.pay.core.network.models.FeaturesDto;
import com.yandex.pay.core.network.models.PaymentMethod;
import com.yandex.pay.core.network.models.PaymentMethodRulesDto;
import com.yandex.pay.core.network.models.RequiredFieldsDto;
import com.yandex.pay.core.network.models.api.CurrencyCodeDto;
import com.yandex.pay.core.network.models.metadata.Metadata;
import com.yandex.pay.core.network.models.order.CheckoutOrderId;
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
import ua0.AbstractC22117i0;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b<\b\u0087\b\u0018\u0000 ^2\u00020\u0001:\u0002-^B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00162\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u00102\u001a\u0004\b/\u00100R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u00103\u0012\u0004\b5\u00102\u001a\u0004\b4\u0010'R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b:\u00102\u001a\u0004\b8\u00109R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u00103\u0012\u0004\b=\u00102\u001a\u0004\b<\u0010'R \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bB\u00102\u001a\u0004\b@\u0010AR \u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010D\u0012\u0004\bG\u00102\u001a\u0004\bE\u0010FR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u00103\u0012\u0004\bJ\u00102\u001a\u0004\bI\u0010'R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010L\u0012\u0004\bO\u00102\u001a\u0004\bM\u0010NR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010Q\u0012\u0004\bT\u00102\u001a\u0004\bR\u0010SR \u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bU\u0010V\u0012\u0004\bX\u00102\u001a\u0004\b\u0017\u0010WR\"\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u0010Z\u0012\u0004\b]\u00102\u001a\u0004\b[\u0010\\¨\u0006_"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/GetOrderByUrlDetailsDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/PaymentMethodRulesDto;", "paymentMethodRules", "", "orderId", "Lcom/yandex/pay/core/network/models/PaymentMethod;", "paymentMethod", "Lcom/yandex/pay/core/network/models/order/CheckoutOrderId;", "checkoutOrderId", "Lcom/yandex/pay/core/network/models/CartDto;", "cart", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "currencyCode", "Lcom/yandex/pay/core/network/models/metadata/Metadata;", "metadata", "Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "requiredFields", "Lcom/yandex/pay/core/network/models/DiscountsDto;", "discounts", "", "isPrepayment", "Lcom/yandex/pay/core/network/models/FeaturesDto;", "features", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/PaymentMethodRulesDto;Ljava/lang/String;Lcom/yandex/pay/core/network/models/PaymentMethod;Ljava/lang/String;Lcom/yandex/pay/core/network/models/CartDto;Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;Ljava/lang/String;Lcom/yandex/pay/core/network/models/RequiredFieldsDto;Lcom/yandex/pay/core/network/models/DiscountsDto;ZLcom/yandex/pay/core/network/models/FeaturesDto;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/GetOrderByUrlDetailsDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/core/network/models/PaymentMethodRulesDto;", "getPaymentMethodRules", "()Lcom/yandex/pay/core/network/models/PaymentMethodRulesDto;", "getPaymentMethodRules$annotations", "()V", "Ljava/lang/String;", "getOrderId", "getOrderId$annotations", "c", "Lcom/yandex/pay/core/network/models/PaymentMethod;", "getPaymentMethod", "()Lcom/yandex/pay/core/network/models/PaymentMethod;", "getPaymentMethod$annotations", "d", "getCheckoutOrderId-RMouvJM", "getCheckoutOrderId-RMouvJM$annotations", "e", "Lcom/yandex/pay/core/network/models/CartDto;", "getCart", "()Lcom/yandex/pay/core/network/models/CartDto;", "getCart$annotations", "f", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode", "()Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode$annotations", "g", "getMetadata-ni_L87I", "getMetadata-ni_L87I$annotations", "h", "Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "getRequiredFields", "()Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "getRequiredFields$annotations", "i", "Lcom/yandex/pay/core/network/models/DiscountsDto;", "getDiscounts", "()Lcom/yandex/pay/core/network/models/DiscountsDto;", "getDiscounts$annotations", "j", "Z", "()Z", "isPrepayment$annotations", "k", "Lcom/yandex/pay/core/network/models/FeaturesDto;", "getFeatures", "()Lcom/yandex/pay/core/network/models/FeaturesDto;", "getFeatures$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class GetOrderByUrlDetailsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: l */
    public static final InterfaceC20417b[] f40328l = {null, null, null, null, null, AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.api.CurrencyCodeDto", CurrencyCodeDto.values()), null, null, null, null, null};

    /* renamed from: a, reason: from kotlin metadata */
    public final PaymentMethodRulesDto paymentMethodRules;

    /* renamed from: b, reason: from kotlin metadata */
    public final String orderId;

    /* renamed from: c, reason: from kotlin metadata */
    public final PaymentMethod paymentMethod;

    /* renamed from: d, reason: from kotlin metadata */
    public final String checkoutOrderId;

    /* renamed from: e, reason: from kotlin metadata */
    public final CartDto cart;

    /* renamed from: f, reason: from kotlin metadata */
    public final CurrencyCodeDto currencyCode;

    /* renamed from: g, reason: from kotlin metadata */
    public final String metadata;

    /* renamed from: h, reason: from kotlin metadata */
    public final RequiredFieldsDto requiredFields;

    /* renamed from: i, reason: from kotlin metadata */
    public final DiscountsDto discounts;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean isPrepayment;

    /* renamed from: k, reason: from kotlin metadata */
    public final FeaturesDto features;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/GetOrderByUrlDetailsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/GetOrderByUrlDetailsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13570a.f40340a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.GetOrderByUrlDetailsDto$a */
    public /* synthetic */ class C13570a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13570a f40340a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13570a c13570a = new C13570a();
            f40340a = c13570a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.GetOrderByUrlDetailsDto", c13570a, 11);
            c22109g2.m70506o("payment_method_rules", false);
            c22109g2.m70506o("order_id", false);
            c22109g2.m70506o("payment_method", true);
            c22109g2.m70506o("checkout_order_id", false);
            c22109g2.m70506o("cart", false);
            c22109g2.m70506o("currency_code", false);
            c22109g2.m70506o("metadata", true);
            c22109g2.m70506o("required_fields", true);
            c22109g2.m70506o("discounts", true);
            c22109g2.m70506o("is_prepayment", true);
            c22109g2.m70506o("features", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GetOrderByUrlDetailsDto deserialize(InterfaceC21831e decoder) {
            CurrencyCodeDto currencyCodeDto;
            PaymentMethod paymentMethod;
            CartDto cartDto;
            int i11;
            DiscountsDto discountsDto;
            RequiredFieldsDto requiredFieldsDto;
            FeaturesDto featuresDto;
            PaymentMethodRulesDto paymentMethodRulesDto;
            boolean z11;
            String str;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = GetOrderByUrlDetailsDto.f40328l;
            int i12 = 10;
            int i13 = 9;
            int i14 = 7;
            PaymentMethodRulesDto paymentMethodRulesDto2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                PaymentMethodRulesDto paymentMethodRulesDto3 = (PaymentMethodRulesDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, PaymentMethodRulesDto.C13584a.f40394a, null);
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                PaymentMethod paymentMethod2 = (PaymentMethod) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, PaymentMethod.C13583a.f40391a, null);
                CheckoutOrderId checkoutOrderId = (CheckoutOrderId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, CheckoutOrderId.C13643a.f40624a, null);
                String value = checkoutOrderId != null ? checkoutOrderId.getValue() : null;
                CartDto cartDto2 = (CartDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, CartDto.C13546a.f40237a, null);
                CurrencyCodeDto currencyCodeDto2 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 5, interfaceC20417bArr[5], null);
                com.yandex.pay.core.network.models.metadata.Metadata metadata = (com.yandex.pay.core.network.models.metadata.Metadata) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, Metadata.C13639a.f40617a, null);
                String value2 = metadata != null ? metadata.getValue() : null;
                RequiredFieldsDto requiredFieldsDto2 = (RequiredFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, RequiredFieldsDto.C13590a.f40419a, null);
                DiscountsDto discountsDto2 = (DiscountsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, DiscountsDto.C13565a.f40316a, null);
                boolean zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 9);
                currencyCodeDto = currencyCodeDto2;
                paymentMethodRulesDto = paymentMethodRulesDto3;
                featuresDto = (FeaturesDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, FeaturesDto.C13567a.f40321a, null);
                z11 = zMo60361f;
                requiredFieldsDto = requiredFieldsDto2;
                str = value2;
                str2 = value;
                discountsDto = discountsDto2;
                cartDto = cartDto2;
                paymentMethod = paymentMethod2;
                str3 = strMo60357D;
                i11 = UCCore.SPEEDUP_DEXOPT_POLICY_ALL;
            } else {
                CurrencyCodeDto currencyCodeDto3 = null;
                CartDto cartDto3 = null;
                DiscountsDto discountsDto3 = null;
                RequiredFieldsDto requiredFieldsDto3 = null;
                FeaturesDto featuresDto2 = null;
                String value3 = null;
                String value4 = null;
                PaymentMethod paymentMethod3 = null;
                String strMo60357D2 = null;
                int i15 = 0;
                boolean zMo60361f2 = false;
                boolean z12 = true;
                while (z12) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i13 = 9;
                            i14 = 7;
                            z12 = false;
                        case 0:
                            paymentMethodRulesDto2 = (PaymentMethodRulesDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, PaymentMethodRulesDto.C13584a.f40394a, paymentMethodRulesDto2);
                            i15 |= 1;
                            i12 = 10;
                            i13 = 9;
                            i14 = 7;
                        case 1:
                            strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                            i15 |= 2;
                            i12 = 10;
                            i13 = 9;
                            i14 = 7;
                        case 2:
                            paymentMethod3 = (PaymentMethod) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, PaymentMethod.C13583a.f40391a, paymentMethod3);
                            i15 |= 4;
                            i12 = 10;
                            i13 = 9;
                            i14 = 7;
                        case 3:
                            CheckoutOrderId checkoutOrderId2 = (CheckoutOrderId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, CheckoutOrderId.C13643a.f40624a, value4 != null ? CheckoutOrderId.m48476a(value4) : null);
                            value4 = checkoutOrderId2 != null ? checkoutOrderId2.getValue() : null;
                            i15 |= 8;
                            i12 = 10;
                            i13 = 9;
                            i14 = 7;
                        case 4:
                            cartDto3 = (CartDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, CartDto.C13546a.f40237a, cartDto3);
                            i15 |= 16;
                            i12 = 10;
                            i13 = 9;
                        case 5:
                            currencyCodeDto3 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 5, interfaceC20417bArr[5], currencyCodeDto3);
                            i15 |= 32;
                            i12 = 10;
                        case 6:
                            com.yandex.pay.core.network.models.metadata.Metadata metadata2 = (com.yandex.pay.core.network.models.metadata.Metadata) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, Metadata.C13639a.f40617a, value3 != null ? com.yandex.pay.core.network.models.metadata.Metadata.m48455a(value3) : null);
                            value3 = metadata2 != null ? metadata2.getValue() : null;
                            i15 |= 64;
                            i12 = 10;
                        case 7:
                            requiredFieldsDto3 = (RequiredFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i14, RequiredFieldsDto.C13590a.f40419a, requiredFieldsDto3);
                            i15 |= 128;
                        case 8:
                            discountsDto3 = (DiscountsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, DiscountsDto.C13565a.f40316a, discountsDto3);
                            i15 |= 256;
                        case 9:
                            zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, i13);
                            i15 |= 512;
                        case 10:
                            featuresDto2 = (FeaturesDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i12, FeaturesDto.C13567a.f40321a, featuresDto2);
                            i15 |= 1024;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                currencyCodeDto = currencyCodeDto3;
                paymentMethod = paymentMethod3;
                cartDto = cartDto3;
                i11 = i15;
                discountsDto = discountsDto3;
                requiredFieldsDto = requiredFieldsDto3;
                featuresDto = featuresDto2;
                paymentMethodRulesDto = paymentMethodRulesDto2;
                z11 = zMo60361f2;
                str = value3;
                str2 = value4;
                str3 = strMo60357D2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new GetOrderByUrlDetailsDto(i11, paymentMethodRulesDto, str3, paymentMethod, str2, cartDto, currencyCodeDto, str, requiredFieldsDto, discountsDto, z11, featuresDto, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, GetOrderByUrlDetailsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            GetOrderByUrlDetailsDto.m48171b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{PaymentMethodRulesDto.C13584a.f40394a, C22180v2.f65818a, AbstractC20722a.m66310u(PaymentMethod.C13583a.f40391a), CheckoutOrderId.C13643a.f40624a, CartDto.C13546a.f40237a, GetOrderByUrlDetailsDto.f40328l[5], AbstractC20722a.m66310u(Metadata.C13639a.f40617a), AbstractC20722a.m66310u(RequiredFieldsDto.C13590a.f40419a), AbstractC20722a.m66310u(DiscountsDto.C13565a.f40316a), C22116i.f65724a, AbstractC20722a.m66310u(FeaturesDto.C13567a.f40321a)};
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

    public /* synthetic */ GetOrderByUrlDetailsDto(int i11, PaymentMethodRulesDto paymentMethodRulesDto, String str, PaymentMethod paymentMethod, String str2, CartDto cartDto, CurrencyCodeDto currencyCodeDto, String str3, RequiredFieldsDto requiredFieldsDto, DiscountsDto discountsDto, boolean z11, FeaturesDto featuresDto, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, paymentMethodRulesDto, str, paymentMethod, str2, cartDto, currencyCodeDto, str3, requiredFieldsDto, discountsDto, z11, featuresDto, abstractC22159q2);
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48171b(GetOrderByUrlDetailsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40328l;
        output.mo69755k(serialDesc, 0, PaymentMethodRulesDto.C13584a.f40394a, self.paymentMethodRules);
        output.mo69759s(serialDesc, 1, self.orderId);
        if (output.mo60133u(serialDesc, 2) || self.paymentMethod != null) {
            output.mo60156D(serialDesc, 2, PaymentMethod.C13583a.f40391a, self.paymentMethod);
        }
        output.mo69755k(serialDesc, 3, CheckoutOrderId.C13643a.f40624a, CheckoutOrderId.m48476a(self.checkoutOrderId));
        output.mo69755k(serialDesc, 4, CartDto.C13546a.f40237a, self.cart);
        output.mo69755k(serialDesc, 5, interfaceC20417bArr[5], self.currencyCode);
        if (output.mo60133u(serialDesc, 6) || self.metadata != null) {
            Metadata.C13639a c13639a = Metadata.C13639a.f40617a;
            String str = self.metadata;
            output.mo60156D(serialDesc, 6, c13639a, str != null ? com.yandex.pay.core.network.models.metadata.Metadata.m48455a(str) : null);
        }
        if (output.mo60133u(serialDesc, 7) || self.requiredFields != null) {
            output.mo60156D(serialDesc, 7, RequiredFieldsDto.C13590a.f40419a, self.requiredFields);
        }
        if (output.mo60133u(serialDesc, 8) || self.discounts != null) {
            output.mo60156D(serialDesc, 8, DiscountsDto.C13565a.f40316a, self.discounts);
        }
        if (output.mo60133u(serialDesc, 9) || self.isPrepayment) {
            output.mo69749C(serialDesc, 9, self.isPrepayment);
        }
        if (!output.mo60133u(serialDesc, 10) && self.features == null) {
            return;
        }
        output.mo60156D(serialDesc, 10, FeaturesDto.C13567a.f40321a, self.features);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.yandex.pay.core.network.models.GetOrderByUrlDetailsDto
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.yandex.pay.core.network.models.GetOrderByUrlDetailsDto r5 = (com.yandex.pay.core.network.models.GetOrderByUrlDetailsDto) r5
            com.yandex.pay.core.network.models.PaymentMethodRulesDto r1 = r4.paymentMethodRules
            com.yandex.pay.core.network.models.PaymentMethodRulesDto r3 = r5.paymentMethodRules
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.orderId
            java.lang.String r3 = r5.orderId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            com.yandex.pay.core.network.models.PaymentMethod r1 = r4.paymentMethod
            com.yandex.pay.core.network.models.PaymentMethod r3 = r5.paymentMethod
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.checkoutOrderId
            java.lang.String r3 = r5.checkoutOrderId
            boolean r1 = com.yandex.pay.core.network.models.order.CheckoutOrderId.m48479d(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.yandex.pay.core.network.models.CartDto r1 = r4.cart
            com.yandex.pay.core.network.models.CartDto r3 = r5.cart
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            com.yandex.pay.core.network.models.api.CurrencyCodeDto r1 = r4.currencyCode
            com.yandex.pay.core.network.models.api.CurrencyCodeDto r3 = r5.currencyCode
            if (r1 == r3) goto L4a
            return r2
        L4a:
            java.lang.String r1 = r4.metadata
            java.lang.String r3 = r5.metadata
            if (r1 != 0) goto L56
            if (r3 != 0) goto L54
            r1 = 1
            goto L5d
        L54:
            r1 = 0
            goto L5d
        L56:
            if (r3 != 0) goto L59
            goto L54
        L59:
            boolean r1 = com.yandex.pay.core.network.models.metadata.Metadata.m48458d(r1, r3)
        L5d:
            if (r1 != 0) goto L60
            return r2
        L60:
            com.yandex.pay.core.network.models.RequiredFieldsDto r1 = r4.requiredFields
            com.yandex.pay.core.network.models.RequiredFieldsDto r3 = r5.requiredFields
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L6b
            return r2
        L6b:
            com.yandex.pay.core.network.models.DiscountsDto r1 = r4.discounts
            com.yandex.pay.core.network.models.DiscountsDto r3 = r5.discounts
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L76
            return r2
        L76:
            boolean r1 = r4.isPrepayment
            boolean r3 = r5.isPrepayment
            if (r1 == r3) goto L7d
            return r2
        L7d:
            com.yandex.pay.core.network.models.FeaturesDto r1 = r4.features
            com.yandex.pay.core.network.models.FeaturesDto r5 = r5.features
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L88
            return r2
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.models.GetOrderByUrlDetailsDto.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iHashCode = ((this.paymentMethodRules.hashCode() * 31) + this.orderId.hashCode()) * 31;
        PaymentMethod paymentMethod = this.paymentMethod;
        int iHashCode2 = (((((((iHashCode + (paymentMethod == null ? 0 : paymentMethod.hashCode())) * 31) + CheckoutOrderId.m48480e(this.checkoutOrderId)) * 31) + this.cart.hashCode()) * 31) + this.currencyCode.hashCode()) * 31;
        String str = this.metadata;
        int iM48459e = (iHashCode2 + (str == null ? 0 : com.yandex.pay.core.network.models.metadata.Metadata.m48459e(str))) * 31;
        RequiredFieldsDto requiredFieldsDto = this.requiredFields;
        int iHashCode3 = (iM48459e + (requiredFieldsDto == null ? 0 : requiredFieldsDto.hashCode())) * 31;
        DiscountsDto discountsDto = this.discounts;
        int iHashCode4 = (((iHashCode3 + (discountsDto == null ? 0 : discountsDto.hashCode())) * 31) + AbstractC2394o.m11299a(this.isPrepayment)) * 31;
        FeaturesDto featuresDto = this.features;
        return iHashCode4 + (featuresDto != null ? featuresDto.hashCode() : 0);
    }

    public String toString() {
        PaymentMethodRulesDto paymentMethodRulesDto = this.paymentMethodRules;
        String str = this.orderId;
        PaymentMethod paymentMethod = this.paymentMethod;
        String strM48481f = CheckoutOrderId.m48481f(this.checkoutOrderId);
        CartDto cartDto = this.cart;
        CurrencyCodeDto currencyCodeDto = this.currencyCode;
        String str2 = this.metadata;
        return "GetOrderByUrlDetailsDto(paymentMethodRules=" + paymentMethodRulesDto + ", orderId=" + str + ", paymentMethod=" + paymentMethod + ", checkoutOrderId=" + strM48481f + ", cart=" + cartDto + ", currencyCode=" + currencyCodeDto + ", metadata=" + (str2 == null ? "null" : com.yandex.pay.core.network.models.metadata.Metadata.m48460f(str2)) + ", requiredFields=" + this.requiredFields + ", discounts=" + this.discounts + ", isPrepayment=" + this.isPrepayment + ", features=" + this.features + ")";
    }

    public /* synthetic */ GetOrderByUrlDetailsDto(int i11, PaymentMethodRulesDto paymentMethodRulesDto, String str, PaymentMethod paymentMethod, String str2, CartDto cartDto, CurrencyCodeDto currencyCodeDto, String str3, RequiredFieldsDto requiredFieldsDto, DiscountsDto discountsDto, boolean z11, FeaturesDto featuresDto, AbstractC22159q2 abstractC22159q2) {
        if (59 != (i11 & 59)) {
            AbstractC22084b2.m70440a(i11, 59, C13570a.f40340a.getDescriptor());
        }
        this.paymentMethodRules = paymentMethodRulesDto;
        this.orderId = str;
        if ((i11 & 4) == 0) {
            this.paymentMethod = null;
        } else {
            this.paymentMethod = paymentMethod;
        }
        this.checkoutOrderId = str2;
        this.cart = cartDto;
        this.currencyCode = currencyCodeDto;
        if ((i11 & 64) == 0) {
            this.metadata = null;
        } else {
            this.metadata = str3;
        }
        if ((i11 & 128) == 0) {
            this.requiredFields = null;
        } else {
            this.requiredFields = requiredFieldsDto;
        }
        if ((i11 & 256) == 0) {
            this.discounts = null;
        } else {
            this.discounts = discountsDto;
        }
        if ((i11 & 512) == 0) {
            this.isPrepayment = false;
        } else {
            this.isPrepayment = z11;
        }
        if ((i11 & 1024) == 0) {
            this.features = null;
        } else {
            this.features = featuresDto;
        }
    }
}
