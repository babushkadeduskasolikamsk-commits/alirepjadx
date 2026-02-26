package com.yandex.pay.core.network.models.cashback.p136v2;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.yandex.pay.core.network.models.cashback.OffersDto;
import com.yandex.pay.core.network.models.cashback.UserDto;
import com.yandex.pay.core.network.models.cashback.p136v2.CashbackBatchItemDto;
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

@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002 /B?\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010&\u0012\u0004\b)\u0010%\u001a\u0004\b'\u0010(R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010%\u001a\u0004\b,\u0010-¨\u00060"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchResponseDto;", "", "", "seen0", "", "Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchItemDto;", "cashback", "Lcom/yandex/pay/core/network/models/cashback/UserDto;", DictionaryKeys.V2_USER, "Lcom/yandex/pay/core/network/models/cashback/OffersDto;", "offers", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Lcom/yandex/pay/core/network/models/cashback/UserDto;Lcom/yandex/pay/core/network/models/cashback/OffersDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchResponseDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getCashback", "()Ljava/util/List;", "getCashback$annotations", "()V", "Lcom/yandex/pay/core/network/models/cashback/UserDto;", "getUser", "()Lcom/yandex/pay/core/network/models/cashback/UserDto;", "getUser$annotations", "c", "Lcom/yandex/pay/core/network/models/cashback/OffersDto;", "getOffers", "()Lcom/yandex/pay/core/network/models/cashback/OffersDto;", "getOffers$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CashbackBatchResponseDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final InterfaceC20417b[] f40602d = {new C22101f(CashbackBatchItemDto.C13632a.f40598a), null, null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List cashback;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final UserDto user;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final OffersDto offers;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchResponseDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchResponseDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13634a.f40606a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.cashback.v2.CashbackBatchResponseDto$a */
    public /* synthetic */ class C13634a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13634a f40606a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13634a c13634a = new C13634a();
            f40606a = c13634a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.cashback.v2.CashbackBatchResponseDto", c13634a, 3);
            c22109g2.m70506o("cashback", false);
            c22109g2.m70506o(DictionaryKeys.V2_USER, false);
            c22109g2.m70506o("offers", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CashbackBatchResponseDto deserialize(InterfaceC21831e decoder) {
            int i11;
            List list;
            UserDto userDto;
            OffersDto offersDto;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = CashbackBatchResponseDto.f40602d;
            List list2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                userDto = (UserDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, UserDto.C13628a.f40575a, null);
                offersDto = (OffersDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, OffersDto.C13626a.f40570a, null);
                i11 = 7;
            } else {
                UserDto userDto2 = null;
                OffersDto offersDto2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], list2);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        userDto2 = (UserDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, UserDto.C13628a.f40575a, userDto2);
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
                list = list2;
                userDto = userDto2;
                offersDto = offersDto2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CashbackBatchResponseDto(i11, list, userDto, offersDto, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CashbackBatchResponseDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CashbackBatchResponseDto.m48422b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{CashbackBatchResponseDto.f40602d[0], UserDto.C13628a.f40575a, OffersDto.C13626a.f40570a};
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

    public /* synthetic */ CashbackBatchResponseDto(int i11, List list, UserDto userDto, OffersDto offersDto, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13634a.f40606a.getDescriptor());
        }
        this.cashback = list;
        this.user = userDto;
        this.offers = offersDto;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48422b(CashbackBatchResponseDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, f40602d[0], self.cashback);
        output.mo69755k(serialDesc, 1, UserDto.C13628a.f40575a, self.user);
        output.mo69755k(serialDesc, 2, OffersDto.C13626a.f40570a, self.offers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackBatchResponseDto)) {
            return false;
        }
        CashbackBatchResponseDto cashbackBatchResponseDto = (CashbackBatchResponseDto) other;
        return Intrinsics.areEqual(this.cashback, cashbackBatchResponseDto.cashback) && Intrinsics.areEqual(this.user, cashbackBatchResponseDto.user) && Intrinsics.areEqual(this.offers, cashbackBatchResponseDto.offers);
    }

    public int hashCode() {
        return (((this.cashback.hashCode() * 31) + this.user.hashCode()) * 31) + this.offers.hashCode();
    }

    public String toString() {
        return "CashbackBatchResponseDto(cashback=" + this.cashback + ", user=" + this.user + ", offers=" + this.offers + ")";
    }
}
