package com.yandex.pay.core.network.models.cashback;

import com.yandex.pay.core.network.models.api.CurrencyCodeDto;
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
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 12\u00020\u0001:\u0002\u001f1BM\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010 \u0012\u0004\b%\u0010#\u001a\u0004\b$\u0010\u0018R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010 \u0012\u0004\b(\u0010#\u001a\u0004\b'\u0010\u0018R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010 \u0012\u0004\b+\u0010#\u001a\u0004\b*\u0010\u0018R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010#\u001a\u0004\b.\u0010/¨\u00062"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "", "", "seen0", "", "periodStart", "periodEnd", "spendingLimit", "spent", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "currency", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPeriodStart", "getPeriodStart$annotations", "()V", "getPeriodEnd", "getPeriodEnd$annotations", "c", "getSpendingLimit", "getSpendingLimit$annotations", "d", "getSpent", "getSpent$annotations", "e", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrency", "()Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrency$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CashbackLimitsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final InterfaceC20417b[] f40557f = {null, null, null, null, AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.api.CurrencyCodeDto", CurrencyCodeDto.values())};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String periodStart;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String periodEnd;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String spendingLimit;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String spent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CurrencyCodeDto currency;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13624a.f40563a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.cashback.CashbackLimitsDto$a */
    public /* synthetic */ class C13624a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13624a f40563a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13624a c13624a = new C13624a();
            f40563a = c13624a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.cashback.CashbackLimitsDto", c13624a, 5);
            c22109g2.m70506o("period_start", false);
            c22109g2.m70506o("period_end", false);
            c22109g2.m70506o("spending_limit", false);
            c22109g2.m70506o("spent", false);
            c22109g2.m70506o("currency", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CashbackLimitsDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            String str4;
            CurrencyCodeDto currencyCodeDto;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = CashbackLimitsDto.f40557f;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                String strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                currencyCodeDto = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, interfaceC20417bArr[4], null);
                str = strMo60357D2;
                str4 = strMo60357D5;
                str3 = strMo60357D4;
                str2 = strMo60357D3;
                i11 = 31;
            } else {
                String strMo60357D6 = null;
                String strMo60357D7 = null;
                String strMo60357D8 = null;
                CurrencyCodeDto currencyCodeDto2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D7 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        strMo60357D8 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        currencyCodeDto2 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, interfaceC20417bArr[4], currencyCodeDto2);
                        i12 |= 16;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = strMo60357D6;
                str3 = strMo60357D7;
                str4 = strMo60357D8;
                currencyCodeDto = currencyCodeDto2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CashbackLimitsDto(i11, str, str2, str3, str4, currencyCodeDto, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CashbackLimitsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CashbackLimitsDto.m48390b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417b = CashbackLimitsDto.f40557f[4];
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, c22180v2, interfaceC20417b};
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

    public /* synthetic */ CashbackLimitsDto(int i11, String str, String str2, String str3, String str4, CurrencyCodeDto currencyCodeDto, AbstractC22159q2 abstractC22159q2) {
        if (31 != (i11 & 31)) {
            AbstractC22084b2.m70440a(i11, 31, C13624a.f40563a.getDescriptor());
        }
        this.periodStart = str;
        this.periodEnd = str2;
        this.spendingLimit = str3;
        this.spent = str4;
        this.currency = currencyCodeDto;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48390b(CashbackLimitsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40557f;
        output.mo69759s(serialDesc, 0, self.periodStart);
        output.mo69759s(serialDesc, 1, self.periodEnd);
        output.mo69759s(serialDesc, 2, self.spendingLimit);
        output.mo69759s(serialDesc, 3, self.spent);
        output.mo69755k(serialDesc, 4, interfaceC20417bArr[4], self.currency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackLimitsDto)) {
            return false;
        }
        CashbackLimitsDto cashbackLimitsDto = (CashbackLimitsDto) other;
        return Intrinsics.areEqual(this.periodStart, cashbackLimitsDto.periodStart) && Intrinsics.areEqual(this.periodEnd, cashbackLimitsDto.periodEnd) && Intrinsics.areEqual(this.spendingLimit, cashbackLimitsDto.spendingLimit) && Intrinsics.areEqual(this.spent, cashbackLimitsDto.spent) && this.currency == cashbackLimitsDto.currency;
    }

    public int hashCode() {
        return (((((((this.periodStart.hashCode() * 31) + this.periodEnd.hashCode()) * 31) + this.spendingLimit.hashCode()) * 31) + this.spent.hashCode()) * 31) + this.currency.hashCode();
    }

    public String toString() {
        return "CashbackLimitsDto(periodStart=" + this.periodStart + ", periodEnd=" + this.periodEnd + ", spendingLimit=" + this.spendingLimit + ", spent=" + this.spent + ", currency=" + this.currency + ")";
    }
}
