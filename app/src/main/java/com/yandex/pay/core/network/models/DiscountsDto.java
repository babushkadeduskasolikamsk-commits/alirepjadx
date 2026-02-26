package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.DiscountMethodsDto;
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

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002\u0012%B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u0015R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#¨\u0006&"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/DiscountsDto;", "", "", "seen0", "", "maxDiscountRate", "Lcom/yandex/pay/core/network/models/DiscountMethodsDto;", "discountsMethods", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/models/DiscountMethodsDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/DiscountsDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMaxDiscountRate", "getMaxDiscountRate$annotations", "()V", "b", "Lcom/yandex/pay/core/network/models/DiscountMethodsDto;", "getDiscountsMethods", "()Lcom/yandex/pay/core/network/models/DiscountMethodsDto;", "getDiscountsMethods$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class DiscountsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String maxDiscountRate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DiscountMethodsDto discountsMethods;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/DiscountsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/DiscountsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13565a.f40316a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.DiscountsDto$a */
    public /* synthetic */ class C13565a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13565a f40316a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13565a c13565a = new C13565a();
            f40316a = c13565a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.DiscountsDto", c13565a, 2);
            c22109g2.m70506o("max_discount_rate", false);
            c22109g2.m70506o("by_payment_method_type", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DiscountsDto deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            DiscountMethodsDto discountMethodsDto;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                discountMethodsDto = (DiscountMethodsDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, DiscountMethodsDto.C13563a.f40311a, null);
                i11 = 3;
            } else {
                strMo60357D = null;
                DiscountMethodsDto discountMethodsDto2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        discountMethodsDto2 = (DiscountMethodsDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, DiscountMethodsDto.C13563a.f40311a, discountMethodsDto2);
                        i12 |= 2;
                    }
                }
                discountMethodsDto = discountMethodsDto2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new DiscountsDto(i11, strMo60357D, discountMethodsDto, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, DiscountsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            DiscountsDto.m48155a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{C22180v2.f65818a, DiscountMethodsDto.C13563a.f40311a};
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

    public /* synthetic */ DiscountsDto(int i11, String str, DiscountMethodsDto discountMethodsDto, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13565a.f40316a.getDescriptor());
        }
        this.maxDiscountRate = str;
        this.discountsMethods = discountMethodsDto;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48155a(DiscountsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.maxDiscountRate);
        output.mo69755k(serialDesc, 1, DiscountMethodsDto.C13563a.f40311a, self.discountsMethods);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountsDto)) {
            return false;
        }
        DiscountsDto discountsDto = (DiscountsDto) other;
        return Intrinsics.areEqual(this.maxDiscountRate, discountsDto.maxDiscountRate) && Intrinsics.areEqual(this.discountsMethods, discountsDto.discountsMethods);
    }

    public int hashCode() {
        return (this.maxDiscountRate.hashCode() * 31) + this.discountsMethods.hashCode();
    }

    public String toString() {
        return "DiscountsDto(maxDiscountRate=" + this.maxDiscountRate + ", discountsMethods=" + this.discountsMethods + ")";
    }
}
