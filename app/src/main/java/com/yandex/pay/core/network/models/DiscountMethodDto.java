package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.DiscountCartDto;
import com.yandex.pay.core.network.models.DiscountSlugDto;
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

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002\u0014*B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0017R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u0012\u0004\b$\u0010!\u001a\u0004\b#\u0010\u0017R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010!\u001a\u0004\b'\u0010(¨\u0006+"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/DiscountMethodDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/DiscountSlugDto;", "discountSlug", "", "discountRate", "Lcom/yandex/pay/core/network/models/DiscountCartDto;", "discountCart", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/DiscountCartDto;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/DiscountMethodDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDiscountSlug-gOhc0-c", "getDiscountSlug-gOhc0-c$annotations", "()V", "b", "getDiscountRate", "getDiscountRate$annotations", "c", "Lcom/yandex/pay/core/network/models/DiscountCartDto;", "getDiscountCart", "()Lcom/yandex/pay/core/network/models/DiscountCartDto;", "getDiscountCart$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class DiscountMethodDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String discountSlug;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String discountRate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DiscountCartDto discountCart;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/DiscountMethodDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/DiscountMethodDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13562a.f40309a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.DiscountMethodDto$a */
    public /* synthetic */ class C13562a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13562a f40309a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13562a c13562a = new C13562a();
            f40309a = c13562a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.DiscountMethodDto", c13562a, 3);
            c22109g2.m70506o("discount_slug", false);
            c22109g2.m70506o("discount_rate", false);
            c22109g2.m70506o("discount_cart_item", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DiscountMethodDto deserialize(InterfaceC21831e decoder) {
            String value;
            DiscountCartDto discountCartDto;
            String str;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                DiscountSlugDto discountSlugDto = (DiscountSlugDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, DiscountSlugDto.C13564a.f40313a, null);
                value = discountSlugDto != null ? discountSlugDto.getValue() : null;
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                discountCartDto = (DiscountCartDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, DiscountCartDto.C13560a.f40300a, null);
                str = strMo60357D;
                i11 = 7;
            } else {
                value = null;
                DiscountCartDto discountCartDto2 = null;
                String strMo60357D2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        DiscountSlugDto discountSlugDto2 = (DiscountSlugDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, DiscountSlugDto.C13564a.f40313a, value != null ? DiscountSlugDto.m48146a(value) : null);
                        value = discountSlugDto2 != null ? discountSlugDto2.getValue() : null;
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        discountCartDto2 = (DiscountCartDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, DiscountCartDto.C13560a.f40300a, discountCartDto2);
                        i12 |= 4;
                    }
                }
                discountCartDto = discountCartDto2;
                str = strMo60357D2;
                i11 = i12;
            }
            String str2 = value;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new DiscountMethodDto(i11, str2, str, discountCartDto, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, DiscountMethodDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            DiscountMethodDto.m48140a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{DiscountSlugDto.C13564a.f40313a, C22180v2.f65818a, DiscountCartDto.C13560a.f40300a};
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

    public /* synthetic */ DiscountMethodDto(int i11, String str, String str2, DiscountCartDto discountCartDto, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, str2, discountCartDto, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48140a(DiscountMethodDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, DiscountSlugDto.C13564a.f40313a, DiscountSlugDto.m48146a(self.discountSlug));
        output.mo69759s(serialDesc, 1, self.discountRate);
        output.mo69755k(serialDesc, 2, DiscountCartDto.C13560a.f40300a, self.discountCart);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountMethodDto)) {
            return false;
        }
        DiscountMethodDto discountMethodDto = (DiscountMethodDto) other;
        return DiscountSlugDto.m48149d(this.discountSlug, discountMethodDto.discountSlug) && Intrinsics.areEqual(this.discountRate, discountMethodDto.discountRate) && Intrinsics.areEqual(this.discountCart, discountMethodDto.discountCart);
    }

    public int hashCode() {
        return (((DiscountSlugDto.m48150e(this.discountSlug) * 31) + this.discountRate.hashCode()) * 31) + this.discountCart.hashCode();
    }

    public String toString() {
        return "DiscountMethodDto(discountSlug=" + DiscountSlugDto.m48151f(this.discountSlug) + ", discountRate=" + this.discountRate + ", discountCart=" + this.discountCart + ")";
    }

    public /* synthetic */ DiscountMethodDto(int i11, String str, String str2, DiscountCartDto discountCartDto, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13562a.f40309a.getDescriptor());
        }
        this.discountSlug = str;
        this.discountRate = str2;
        this.discountCart = discountCartDto;
    }
}
