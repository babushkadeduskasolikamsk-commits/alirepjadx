package com.yandex.pay.core.network.models.split;

import com.yandex.pay.core.finances.FinancialAmount;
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

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002\u001e,B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0017R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010#\u0012\u0004\b&\u0010\"\u001a\u0004\b$\u0010%R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010\"\u001a\u0004\b)\u0010*¨\u0006-"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlansRequestDto;", "", "", "seen0", "", "merchantId", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "currencyCode", "Lcom/yandex/pay/core/finances/FinancialAmount;", "orderAmount", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;Lcom/yandex/pay/core/finances/FinancialAmount;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/split/SplitPlansRequestDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMerchantId", "getMerchantId$annotations", "()V", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode", "()Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode$annotations", "c", "Lcom/yandex/pay/core/finances/FinancialAmount;", "getOrderAmount", "()Lcom/yandex/pay/core/finances/FinancialAmount;", "getOrderAmount$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class SplitPlansRequestDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final InterfaceC20417b[] f40747d = {null, AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.api.CurrencyCodeDto", CurrencyCodeDto.values()), FinancialAmount.INSTANCE.serializer()};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String merchantId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CurrencyCodeDto currencyCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FinancialAmount orderAmount;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlansRequestDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/split/SplitPlansRequestDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13669a.f40751a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.split.SplitPlansRequestDto$a */
    public /* synthetic */ class C13669a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13669a f40751a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13669a c13669a = new C13669a();
            f40751a = c13669a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.split.SplitPlansRequestDto", c13669a, 3);
            c22109g2.m70506o("merchant_id", false);
            c22109g2.m70506o("currency_code", false);
            c22109g2.m70506o("order_amount", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplitPlansRequestDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            CurrencyCodeDto currencyCodeDto;
            FinancialAmount financialAmount;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = SplitPlansRequestDto.f40747d;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                CurrencyCodeDto currencyCodeDto2 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], null);
                financialAmount = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, interfaceC20417bArr[2], null);
                str = strMo60357D2;
                currencyCodeDto = currencyCodeDto2;
                i11 = 7;
            } else {
                CurrencyCodeDto currencyCodeDto3 = null;
                FinancialAmount financialAmount2 = null;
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
                        currencyCodeDto3 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], currencyCodeDto3);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        financialAmount2 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, interfaceC20417bArr[2], financialAmount2);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                currencyCodeDto = currencyCodeDto3;
                financialAmount = financialAmount2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new SplitPlansRequestDto(i11, str, currencyCodeDto, financialAmount, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, SplitPlansRequestDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            SplitPlansRequestDto.m48607b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = SplitPlansRequestDto.f40747d;
            return new InterfaceC20417b[]{C22180v2.f65818a, interfaceC20417bArr[1], interfaceC20417bArr[2]};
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

    public /* synthetic */ SplitPlansRequestDto(int i11, String str, CurrencyCodeDto currencyCodeDto, FinancialAmount financialAmount, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13669a.f40751a.getDescriptor());
        }
        this.merchantId = str;
        this.currencyCode = currencyCodeDto;
        this.orderAmount = financialAmount;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48607b(SplitPlansRequestDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40747d;
        output.mo69759s(serialDesc, 0, self.merchantId);
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.currencyCode);
        output.mo69755k(serialDesc, 2, interfaceC20417bArr[2], self.orderAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitPlansRequestDto)) {
            return false;
        }
        SplitPlansRequestDto splitPlansRequestDto = (SplitPlansRequestDto) other;
        return Intrinsics.areEqual(this.merchantId, splitPlansRequestDto.merchantId) && this.currencyCode == splitPlansRequestDto.currencyCode && Intrinsics.areEqual(this.orderAmount, splitPlansRequestDto.orderAmount);
    }

    public int hashCode() {
        return (((this.merchantId.hashCode() * 31) + this.currencyCode.hashCode()) * 31) + this.orderAmount.hashCode();
    }

    public String toString() {
        return "SplitPlansRequestDto(merchantId=" + this.merchantId + ", currencyCode=" + this.currencyCode + ", orderAmount=" + this.orderAmount + ")";
    }
}
