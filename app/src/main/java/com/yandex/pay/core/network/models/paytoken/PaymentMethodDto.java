package com.yandex.pay.core.network.models.paytoken;

import com.yandex.pay.core.network.models.api.GatewayDto;
import com.yandex.pay.core.network.models.api.GatewayMerchantIdDto;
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
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 82\u00020\u0001:\u0002$8BY\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001dR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010*\u0012\u0004\b/\u0010)\u001a\u0004\b.\u0010\u001dR&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010)\u001a\u0004\b2\u00103R&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00101\u0012\u0004\b7\u0010)\u001a\u0004\b6\u00103¨\u00069"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "methodType", "Lcom/yandex/pay/core/network/models/api/GatewayMerchantIdDto;", "gatewayMerchantId", "Lcom/yandex/pay/core/network/models/api/GatewayDto;", "gatewayDto", "", "Lcom/yandex/pay/core/network/models/paytoken/AuthMethodsDto;", "allowedAuthMethods", "Lcom/yandex/pay/core/network/models/paytoken/CardNetworkDto;", "allowedCardNetworks", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "getMethodType", "()Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "getMethodType$annotations", "()V", "Ljava/lang/String;", "getGatewayMerchantId-5Q1ZnRk", "getGatewayMerchantId-5Q1ZnRk$annotations", "c", "getGatewayDto-2brMs_E", "getGatewayDto-2brMs_E$annotations", "d", "Ljava/util/List;", "getAllowedAuthMethods", "()Ljava/util/List;", "getAllowedAuthMethods$annotations", "e", "getAllowedCardNetworks", "getAllowedCardNetworks$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class PaymentMethodDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final InterfaceC20417b[] f40648f = {PaymentMethodTypeDto.INSTANCE.serializer(), null, null, new C22101f(AuthMethodsDto.INSTANCE.serializer()), new C22101f(CardNetworkDto.INSTANCE.serializer())};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PaymentMethodTypeDto methodType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String gatewayMerchantId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String gatewayDto;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List allowedAuthMethods;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List allowedCardNetworks;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13649a.f40654a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.paytoken.PaymentMethodDto$a */
    public /* synthetic */ class C13649a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13649a f40654a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13649a c13649a = new C13649a();
            f40654a = c13649a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.paytoken.PaymentMethodDto", c13649a, 5);
            c22109g2.m70506o("type", false);
            c22109g2.m70506o("gateway_merchant_id", false);
            c22109g2.m70506o("gateway", false);
            c22109g2.m70506o("allowed_auth_methods", false);
            c22109g2.m70506o("allowed_card_networks", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PaymentMethodDto deserialize(InterfaceC21831e decoder) {
            List list;
            PaymentMethodTypeDto paymentMethodTypeDto;
            String str;
            List list2;
            int i11;
            String str2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = PaymentMethodDto.f40648f;
            if (interfaceC21829cMo60071b.mo60364n()) {
                PaymentMethodTypeDto paymentMethodTypeDto2 = (PaymentMethodTypeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                GatewayMerchantIdDto gatewayMerchantIdDto = (GatewayMerchantIdDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, GatewayMerchantIdDto.C13614a.f40530a, null);
                String value = gatewayMerchantIdDto != null ? gatewayMerchantIdDto.getValue() : null;
                GatewayDto gatewayDto = (GatewayDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, GatewayDto.C13612a.f40528a, null);
                String value2 = gatewayDto != null ? gatewayDto.getValue() : null;
                List list3 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, interfaceC20417bArr[3], null);
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, interfaceC20417bArr[4], null);
                paymentMethodTypeDto = paymentMethodTypeDto2;
                str = value2;
                list2 = list3;
                str2 = value;
                i11 = 31;
            } else {
                List list4 = null;
                PaymentMethodTypeDto paymentMethodTypeDto3 = null;
                String value3 = null;
                List list5 = null;
                String value4 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        paymentMethodTypeDto3 = (PaymentMethodTypeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], paymentMethodTypeDto3);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        GatewayMerchantIdDto gatewayMerchantIdDto2 = (GatewayMerchantIdDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, GatewayMerchantIdDto.C13614a.f40530a, value4 != null ? GatewayMerchantIdDto.m48321a(value4) : null);
                        value4 = gatewayMerchantIdDto2 != null ? gatewayMerchantIdDto2.getValue() : null;
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        GatewayDto gatewayDto2 = (GatewayDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, GatewayDto.C13612a.f40528a, value3 != null ? GatewayDto.m48308a(value3) : null);
                        value3 = gatewayDto2 != null ? gatewayDto2.getValue() : null;
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        list5 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, interfaceC20417bArr[3], list5);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list4 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, interfaceC20417bArr[4], list4);
                        i12 |= 16;
                    }
                }
                list = list4;
                paymentMethodTypeDto = paymentMethodTypeDto3;
                str = value3;
                list2 = list5;
                i11 = i12;
                str2 = value4;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new PaymentMethodDto(i11, paymentMethodTypeDto, str2, str, list2, list, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, PaymentMethodDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            PaymentMethodDto.m48507b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = PaymentMethodDto.f40648f;
            return new InterfaceC20417b[]{interfaceC20417bArr[0], GatewayMerchantIdDto.C13614a.f40530a, GatewayDto.C13612a.f40528a, interfaceC20417bArr[3], interfaceC20417bArr[4]};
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

    public /* synthetic */ PaymentMethodDto(int i11, PaymentMethodTypeDto paymentMethodTypeDto, String str, String str2, List list, List list2, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, paymentMethodTypeDto, str, str2, list, list2, abstractC22159q2);
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48507b(PaymentMethodDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40648f;
        output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.methodType);
        output.mo69755k(serialDesc, 1, GatewayMerchantIdDto.C13614a.f40530a, GatewayMerchantIdDto.m48321a(self.gatewayMerchantId));
        output.mo69755k(serialDesc, 2, GatewayDto.C13612a.f40528a, GatewayDto.m48308a(self.gatewayDto));
        output.mo69755k(serialDesc, 3, interfaceC20417bArr[3], self.allowedAuthMethods);
        output.mo69755k(serialDesc, 4, interfaceC20417bArr[4], self.allowedCardNetworks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodDto)) {
            return false;
        }
        PaymentMethodDto paymentMethodDto = (PaymentMethodDto) other;
        return this.methodType == paymentMethodDto.methodType && GatewayMerchantIdDto.m48325e(this.gatewayMerchantId, paymentMethodDto.gatewayMerchantId) && GatewayDto.m48312e(this.gatewayDto, paymentMethodDto.gatewayDto) && Intrinsics.areEqual(this.allowedAuthMethods, paymentMethodDto.allowedAuthMethods) && Intrinsics.areEqual(this.allowedCardNetworks, paymentMethodDto.allowedCardNetworks);
    }

    public int hashCode() {
        return (((((((this.methodType.hashCode() * 31) + GatewayMerchantIdDto.m48326f(this.gatewayMerchantId)) * 31) + GatewayDto.m48313f(this.gatewayDto)) * 31) + this.allowedAuthMethods.hashCode()) * 31) + this.allowedCardNetworks.hashCode();
    }

    public String toString() {
        return "PaymentMethodDto(methodType=" + this.methodType + ", gatewayMerchantId=" + GatewayMerchantIdDto.m48327g(this.gatewayMerchantId) + ", gatewayDto=" + GatewayDto.m48314g(this.gatewayDto) + ", allowedAuthMethods=" + this.allowedAuthMethods + ", allowedCardNetworks=" + this.allowedCardNetworks + ")";
    }

    public /* synthetic */ PaymentMethodDto(int i11, PaymentMethodTypeDto paymentMethodTypeDto, String str, String str2, List list, List list2, AbstractC22159q2 abstractC22159q2) {
        if (31 != (i11 & 31)) {
            AbstractC22084b2.m70440a(i11, 31, C13649a.f40654a.getDescriptor());
        }
        this.methodType = paymentMethodTypeDto;
        this.gatewayMerchantId = str;
        this.gatewayDto = str2;
        this.allowedAuthMethods = list;
        this.allowedCardNetworks = list2;
    }
}
