package com.yandex.pay.core.network.models.cashback.p135v1;

import com.alibaba.wireless.security.SecExceptionCode;
import com.yandex.pay.core.network.models.cashback.CashbackLimitsDto;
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
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002\u00179Ba\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001aR \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010!\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u001aR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010$\u001a\u0004\b*\u0010+R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010!\u0012\u0004\b/\u0010$\u001a\u0004\b.\u0010\u001aR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u0010!\u0012\u0004\b2\u0010$\u001a\u0004\b1\u0010\u001aR \u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010!\u0012\u0004\b5\u0010$\u001a\u0004\b4\u0010\u001aR \u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u0010!\u0012\u0004\b8\u0010$\u001a\u0004\b7\u0010\u001a¨\u0006:"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v1/CashbackDto;", "", "", "seen0", "", "amount", "category", "Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "cashbackLimits", "yaBankAmount", "totalCashbackAmount", "sbpCategory", "sbpTotalAmount", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/cashback/v1/CashbackDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAmount", "getAmount$annotations", "()V", "b", "getCategory", "getCategory$annotations", "c", "Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "getCashbackLimits", "()Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "getCashbackLimits$annotations", "d", "getYaBankAmount", "getYaBankAmount$annotations", "e", "getTotalCashbackAmount", "getTotalCashbackAmount$annotations", "f", "getSbpCategory", "getSbpCategory$annotations", "g", "getSbpTotalAmount", "getSbpTotalAmount$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CashbackDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String amount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String category;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final CashbackLimitsDto cashbackLimits;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String yaBankAmount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String totalCashbackAmount;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String sbpCategory;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String sbpTotalAmount;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v1/CashbackDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/cashback/v1/CashbackDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13629a.f40583a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.cashback.v1.CashbackDto$a */
    public /* synthetic */ class C13629a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13629a f40583a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13629a c13629a = new C13629a();
            f40583a = c13629a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.cashback.v1.CashbackDto", c13629a, 7);
            c22109g2.m70506o("amount", false);
            c22109g2.m70506o("category", false);
            c22109g2.m70506o("cashback_limits", true);
            c22109g2.m70506o("yabank_amount", false);
            c22109g2.m70506o("total_cashback_amount", false);
            c22109g2.m70506o("sbp_category", false);
            c22109g2.m70506o("sbp_amount", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CashbackDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            CashbackLimitsDto cashbackLimitsDto;
            String str3;
            String str4;
            String str5;
            String strMo60357D;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            String strMo60357D2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                CashbackLimitsDto cashbackLimitsDto2 = (CashbackLimitsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, CashbackLimitsDto.C13624a.f40563a, null);
                String strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                String strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                String strMo60357D7 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                str = strMo60357D3;
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 6);
                str5 = strMo60357D7;
                str3 = strMo60357D5;
                str4 = strMo60357D6;
                cashbackLimitsDto = cashbackLimitsDto2;
                str2 = strMo60357D4;
                i11 = 127;
            } else {
                String strMo60357D8 = null;
                CashbackLimitsDto cashbackLimitsDto3 = null;
                String strMo60357D9 = null;
                String strMo60357D10 = null;
                String strMo60357D11 = null;
                String strMo60357D12 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                            continue;
                        case 0:
                            strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                            i12 |= 1;
                            continue;
                        case 1:
                            strMo60357D8 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                            i12 |= 2;
                            break;
                        case 2:
                            cashbackLimitsDto3 = (CashbackLimitsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, CashbackLimitsDto.C13624a.f40563a, cashbackLimitsDto3);
                            i12 |= 4;
                            break;
                        case 3:
                            strMo60357D9 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                            i12 |= 8;
                            break;
                        case 4:
                            strMo60357D10 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                            i12 |= 16;
                            break;
                        case 5:
                            strMo60357D11 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                            i12 |= 32;
                            break;
                        case 6:
                            strMo60357D12 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 6);
                            i12 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i12;
                str = strMo60357D2;
                str2 = strMo60357D8;
                cashbackLimitsDto = cashbackLimitsDto3;
                str3 = strMo60357D9;
                str4 = strMo60357D10;
                str5 = strMo60357D11;
                strMo60357D = strMo60357D12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CashbackDto(i11, str, str2, cashbackLimitsDto, str3, str4, str5, strMo60357D, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CashbackDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CashbackDto.m48406a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(CashbackLimitsDto.C13624a.f40563a);
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, interfaceC20417bM66310u, c22180v2, c22180v2, c22180v2, c22180v2};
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

    public /* synthetic */ CashbackDto(int i11, String str, String str2, CashbackLimitsDto cashbackLimitsDto, String str3, String str4, String str5, String str6, AbstractC22159q2 abstractC22159q2) {
        if (123 != (i11 & SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE)) {
            AbstractC22084b2.m70440a(i11, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, C13629a.f40583a.getDescriptor());
        }
        this.amount = str;
        this.category = str2;
        if ((i11 & 4) == 0) {
            this.cashbackLimits = null;
        } else {
            this.cashbackLimits = cashbackLimitsDto;
        }
        this.yaBankAmount = str3;
        this.totalCashbackAmount = str4;
        this.sbpCategory = str5;
        this.sbpTotalAmount = str6;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48406a(CashbackDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.amount);
        output.mo69759s(serialDesc, 1, self.category);
        if (output.mo60133u(serialDesc, 2) || self.cashbackLimits != null) {
            output.mo60156D(serialDesc, 2, CashbackLimitsDto.C13624a.f40563a, self.cashbackLimits);
        }
        output.mo69759s(serialDesc, 3, self.yaBankAmount);
        output.mo69759s(serialDesc, 4, self.totalCashbackAmount);
        output.mo69759s(serialDesc, 5, self.sbpCategory);
        output.mo69759s(serialDesc, 6, self.sbpTotalAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackDto)) {
            return false;
        }
        CashbackDto cashbackDto = (CashbackDto) other;
        return Intrinsics.areEqual(this.amount, cashbackDto.amount) && Intrinsics.areEqual(this.category, cashbackDto.category) && Intrinsics.areEqual(this.cashbackLimits, cashbackDto.cashbackLimits) && Intrinsics.areEqual(this.yaBankAmount, cashbackDto.yaBankAmount) && Intrinsics.areEqual(this.totalCashbackAmount, cashbackDto.totalCashbackAmount) && Intrinsics.areEqual(this.sbpCategory, cashbackDto.sbpCategory) && Intrinsics.areEqual(this.sbpTotalAmount, cashbackDto.sbpTotalAmount);
    }

    public int hashCode() {
        int iHashCode = ((this.amount.hashCode() * 31) + this.category.hashCode()) * 31;
        CashbackLimitsDto cashbackLimitsDto = this.cashbackLimits;
        return ((((((((iHashCode + (cashbackLimitsDto == null ? 0 : cashbackLimitsDto.hashCode())) * 31) + this.yaBankAmount.hashCode()) * 31) + this.totalCashbackAmount.hashCode()) * 31) + this.sbpCategory.hashCode()) * 31) + this.sbpTotalAmount.hashCode();
    }

    public String toString() {
        return "CashbackDto(amount=" + this.amount + ", category=" + this.category + ", cashbackLimits=" + this.cashbackLimits + ", yaBankAmount=" + this.yaBankAmount + ", totalCashbackAmount=" + this.totalCashbackAmount + ", sbpCategory=" + this.sbpCategory + ", sbpTotalAmount=" + this.sbpTotalAmount + ")";
    }
}
