package com.yandex.pay.core.network.models.cashback.p135v1;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.yandex.pay.core.network.models.cashback.OffersDto;
import com.yandex.pay.core.network.models.cashback.UserDto;
import com.yandex.pay.core.network.models.cashback.p135v1.CashbackDto;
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
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002\u0014.B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010#\u001a\u0004\b&\u0010'R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010#\u001a\u0004\b+\u0010,¨\u0006/"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v1/CashbackResponseDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/cashback/v1/CashbackDto;", "cashback", "Lcom/yandex/pay/core/network/models/cashback/UserDto;", DictionaryKeys.V2_USER, "Lcom/yandex/pay/core/network/models/cashback/OffersDto;", "offers", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/cashback/v1/CashbackDto;Lcom/yandex/pay/core/network/models/cashback/UserDto;Lcom/yandex/pay/core/network/models/cashback/OffersDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/cashback/v1/CashbackResponseDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/yandex/pay/core/network/models/cashback/v1/CashbackDto;", "getCashback", "()Lcom/yandex/pay/core/network/models/cashback/v1/CashbackDto;", "getCashback$annotations", "()V", "b", "Lcom/yandex/pay/core/network/models/cashback/UserDto;", "getUser", "()Lcom/yandex/pay/core/network/models/cashback/UserDto;", "getUser$annotations", "c", "Lcom/yandex/pay/core/network/models/cashback/OffersDto;", "getOffers", "()Lcom/yandex/pay/core/network/models/cashback/OffersDto;", "getOffers$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CashbackResponseDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final CashbackDto cashback;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final UserDto user;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final OffersDto offers;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v1/CashbackResponseDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/cashback/v1/CashbackResponseDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13631a.f40593a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.cashback.v1.CashbackResponseDto$a */
    public /* synthetic */ class C13631a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13631a f40593a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13631a c13631a = new C13631a();
            f40593a = c13631a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.cashback.v1.CashbackResponseDto", c13631a, 3);
            c22109g2.m70506o("cashback", false);
            c22109g2.m70506o(DictionaryKeys.V2_USER, false);
            c22109g2.m70506o("offers", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CashbackResponseDto deserialize(InterfaceC21831e decoder) {
            int i11;
            CashbackDto cashbackDto;
            UserDto userDto;
            OffersDto offersDto;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            CashbackDto cashbackDto2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                CashbackDto cashbackDto3 = (CashbackDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, CashbackDto.C13629a.f40583a, null);
                UserDto userDto2 = (UserDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, UserDto.C13628a.f40575a, null);
                cashbackDto = cashbackDto3;
                offersDto = (OffersDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, OffersDto.C13626a.f40570a, null);
                userDto = userDto2;
                i11 = 7;
            } else {
                UserDto userDto3 = null;
                OffersDto offersDto2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        cashbackDto2 = (CashbackDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, CashbackDto.C13629a.f40583a, cashbackDto2);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        userDto3 = (UserDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, UserDto.C13628a.f40575a, userDto3);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        offersDto2 = (OffersDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, OffersDto.C13626a.f40570a, offersDto2);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                cashbackDto = cashbackDto2;
                userDto = userDto3;
                offersDto = offersDto2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CashbackResponseDto(i11, cashbackDto, userDto, offersDto, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CashbackResponseDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CashbackResponseDto.m48412a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{CashbackDto.C13629a.f40583a, UserDto.C13628a.f40575a, OffersDto.C13626a.f40570a};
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

    public /* synthetic */ CashbackResponseDto(int i11, CashbackDto cashbackDto, UserDto userDto, OffersDto offersDto, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13631a.f40593a.getDescriptor());
        }
        this.cashback = cashbackDto;
        this.user = userDto;
        this.offers = offersDto;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48412a(CashbackResponseDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, CashbackDto.C13629a.f40583a, self.cashback);
        output.mo69755k(serialDesc, 1, UserDto.C13628a.f40575a, self.user);
        output.mo69755k(serialDesc, 2, OffersDto.C13626a.f40570a, self.offers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackResponseDto)) {
            return false;
        }
        CashbackResponseDto cashbackResponseDto = (CashbackResponseDto) other;
        return Intrinsics.areEqual(this.cashback, cashbackResponseDto.cashback) && Intrinsics.areEqual(this.user, cashbackResponseDto.user) && Intrinsics.areEqual(this.offers, cashbackResponseDto.offers);
    }

    public int hashCode() {
        return (((this.cashback.hashCode() * 31) + this.user.hashCode()) * 31) + this.offers.hashCode();
    }

    public String toString() {
        return "CashbackResponseDto(cashback=" + this.cashback + ", user=" + this.user + ", offers=" + this.offers + ")";
    }
}
