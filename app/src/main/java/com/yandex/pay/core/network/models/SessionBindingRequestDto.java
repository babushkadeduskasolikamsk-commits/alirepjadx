package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.DiscountSlugDto;
import com.yandex.pay.core.network.models.paymentsheet.PaymentMethodType;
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
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002\u001e(B5\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010$\u0012\u0004\b'\u0010#\u001a\u0004\b%\u0010&¨\u0006)"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/SessionBindingRequestDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/paymentsheet/PaymentMethodType;", "paymentMethod", "", "Lcom/yandex/pay/core/network/models/DiscountSlugDto;", "discountSlugList", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/paymentsheet/PaymentMethodType;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/SessionBindingRequestDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/core/network/models/paymentsheet/PaymentMethodType;", "getPaymentMethod", "()Lcom/yandex/pay/core/network/models/paymentsheet/PaymentMethodType;", "getPaymentMethod$annotations", "()V", "Ljava/util/List;", "getDiscountSlugList", "()Ljava/util/List;", "getDiscountSlugList$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class SessionBindingRequestDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final InterfaceC20417b[] f40431c = {AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.paymentsheet.PaymentMethodType", PaymentMethodType.values()), new C22101f(DiscountSlugDto.C13564a.f40313a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PaymentMethodType paymentMethod;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List discountSlugList;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/SessionBindingRequestDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/SessionBindingRequestDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13593a.f40434a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.SessionBindingRequestDto$a */
    public /* synthetic */ class C13593a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13593a f40434a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13593a c13593a = new C13593a();
            f40434a = c13593a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.SessionBindingRequestDto", c13593a, 2);
            c22109g2.m70506o("payment_method_type", false);
            c22109g2.m70506o("displayed_discounts", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SessionBindingRequestDto deserialize(InterfaceC21831e decoder) {
            List list;
            PaymentMethodType paymentMethodType;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = SessionBindingRequestDto.f40431c;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                paymentMethodType = (PaymentMethodType) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], null);
                i11 = 3;
            } else {
                List list2 = null;
                PaymentMethodType paymentMethodType2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        paymentMethodType2 = (PaymentMethodType) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], paymentMethodType2);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], list2);
                        i12 |= 2;
                    }
                }
                list = list2;
                paymentMethodType = paymentMethodType2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new SessionBindingRequestDto(i11, paymentMethodType, list, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, SessionBindingRequestDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            SessionBindingRequestDto.m48248b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = SessionBindingRequestDto.f40431c;
            return new InterfaceC20417b[]{interfaceC20417bArr[0], interfaceC20417bArr[1]};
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

    public /* synthetic */ SessionBindingRequestDto(int i11, PaymentMethodType paymentMethodType, List list, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13593a.f40434a.getDescriptor());
        }
        this.paymentMethod = paymentMethodType;
        this.discountSlugList = list;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48248b(SessionBindingRequestDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40431c;
        output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.paymentMethod);
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.discountSlugList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionBindingRequestDto)) {
            return false;
        }
        SessionBindingRequestDto sessionBindingRequestDto = (SessionBindingRequestDto) other;
        return this.paymentMethod == sessionBindingRequestDto.paymentMethod && Intrinsics.areEqual(this.discountSlugList, sessionBindingRequestDto.discountSlugList);
    }

    public int hashCode() {
        return (this.paymentMethod.hashCode() * 31) + this.discountSlugList.hashCode();
    }

    public String toString() {
        return "SessionBindingRequestDto(paymentMethod=" + this.paymentMethod + ", discountSlugList=" + this.discountSlugList + ")";
    }
}
