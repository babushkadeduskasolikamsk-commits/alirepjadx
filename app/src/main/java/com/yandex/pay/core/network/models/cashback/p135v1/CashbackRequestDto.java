package com.yandex.pay.core.network.models.cashback.p135v1;

import androidx.paging.AbstractC2394o;
import com.yandex.pay.core.network.models.cashback.CheckoutSheet;
import com.yandex.pay.core.network.models.paytoken.PaymentSheetDto;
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
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\b\u0087\b\u0018\u0000 62\u00020\u0001:\u0002\u00176BI\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010$\u001a\u0004\b'\u0010(R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b-\u0010$\u001a\u0004\b,\u0010\u001aR \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010$\u001a\u0004\b0\u00101R \u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010/\u0012\u0004\b5\u0010$\u001a\u0004\b4\u00101¨\u00067"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v1/CashbackRequestDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/cashback/CheckoutSheet;", "checkoutSheet", "Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "sheet", "", "cardId", "", "showYaBank", "usage", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/cashback/CheckoutSheet;Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;Ljava/lang/String;ZZLua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/cashback/v1/CashbackRequestDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/yandex/pay/core/network/models/cashback/CheckoutSheet;", "getCheckoutSheet", "()Lcom/yandex/pay/core/network/models/cashback/CheckoutSheet;", "getCheckoutSheet$annotations", "()V", "b", "Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "getSheet", "()Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "getSheet$annotations", "c", "Ljava/lang/String;", "getCardId", "getCardId$annotations", "d", "Z", "getShowYaBank", "()Z", "getShowYaBank$annotations", "e", "getUsage", "getUsage$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CashbackRequestDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final CheckoutSheet checkoutSheet;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PaymentSheetDto sheet;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String cardId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showYaBank;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean usage;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v1/CashbackRequestDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/cashback/v1/CashbackRequestDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13630a.f40589a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.cashback.v1.CashbackRequestDto$a */
    public /* synthetic */ class C13630a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13630a f40589a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13630a c13630a = new C13630a();
            f40589a = c13630a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.cashback.v1.CashbackRequestDto", c13630a, 5);
            c22109g2.m70506o("checkout_sheet", true);
            c22109g2.m70506o("sheet", true);
            c22109g2.m70506o("card_id", true);
            c22109g2.m70506o("show_yabank", false);
            c22109g2.m70506o("usage", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CashbackRequestDto deserialize(InterfaceC21831e decoder) {
            boolean zMo60361f;
            boolean zMo60361f2;
            int i11;
            CheckoutSheet checkoutSheet;
            PaymentSheetDto paymentSheetDto;
            String str;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                CheckoutSheet checkoutSheet2 = (CheckoutSheet) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, CheckoutSheet.C13625a.f40568a, null);
                PaymentSheetDto paymentSheetDto2 = (PaymentSheetDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, PaymentSheetDto.C13650a.f40662a, null);
                String str2 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, null);
                checkoutSheet = checkoutSheet2;
                zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 3);
                zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 4);
                str = str2;
                paymentSheetDto = paymentSheetDto2;
                i11 = 31;
            } else {
                CheckoutSheet checkoutSheet3 = null;
                PaymentSheetDto paymentSheetDto3 = null;
                String str3 = null;
                boolean zMo60361f3 = false;
                boolean zMo60361f4 = false;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        checkoutSheet3 = (CheckoutSheet) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, CheckoutSheet.C13625a.f40568a, checkoutSheet3);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        paymentSheetDto3 = (PaymentSheetDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, PaymentSheetDto.C13650a.f40662a, paymentSheetDto3);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str3);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        zMo60361f3 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 3);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        zMo60361f4 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 4);
                        i12 |= 16;
                    }
                }
                zMo60361f = zMo60361f3;
                zMo60361f2 = zMo60361f4;
                i11 = i12;
                checkoutSheet = checkoutSheet3;
                paymentSheetDto = paymentSheetDto3;
                str = str3;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CashbackRequestDto(i11, checkoutSheet, paymentSheetDto, str, zMo60361f, zMo60361f2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CashbackRequestDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CashbackRequestDto.m48409a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(CheckoutSheet.C13625a.f40568a);
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(PaymentSheetDto.C13650a.f40662a);
            InterfaceC20417b interfaceC20417bM66310u3 = AbstractC20722a.m66310u(C22180v2.f65818a);
            C22116i c22116i = C22116i.f65724a;
            return new InterfaceC20417b[]{interfaceC20417bM66310u, interfaceC20417bM66310u2, interfaceC20417bM66310u3, c22116i, c22116i};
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

    public /* synthetic */ CashbackRequestDto(int i11, CheckoutSheet checkoutSheet, PaymentSheetDto paymentSheetDto, String str, boolean z11, boolean z12, AbstractC22159q2 abstractC22159q2) {
        if (24 != (i11 & 24)) {
            AbstractC22084b2.m70440a(i11, 24, C13630a.f40589a.getDescriptor());
        }
        if ((i11 & 1) == 0) {
            this.checkoutSheet = null;
        } else {
            this.checkoutSheet = checkoutSheet;
        }
        if ((i11 & 2) == 0) {
            this.sheet = null;
        } else {
            this.sheet = paymentSheetDto;
        }
        if ((i11 & 4) == 0) {
            this.cardId = null;
        } else {
            this.cardId = str;
        }
        this.showYaBank = z11;
        this.usage = z12;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48409a(CashbackRequestDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.checkoutSheet != null) {
            output.mo60156D(serialDesc, 0, CheckoutSheet.C13625a.f40568a, self.checkoutSheet);
        }
        if (output.mo60133u(serialDesc, 1) || self.sheet != null) {
            output.mo60156D(serialDesc, 1, PaymentSheetDto.C13650a.f40662a, self.sheet);
        }
        if (output.mo60133u(serialDesc, 2) || self.cardId != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.cardId);
        }
        output.mo69749C(serialDesc, 3, self.showYaBank);
        output.mo69749C(serialDesc, 4, self.usage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackRequestDto)) {
            return false;
        }
        CashbackRequestDto cashbackRequestDto = (CashbackRequestDto) other;
        return Intrinsics.areEqual(this.checkoutSheet, cashbackRequestDto.checkoutSheet) && Intrinsics.areEqual(this.sheet, cashbackRequestDto.sheet) && Intrinsics.areEqual(this.cardId, cashbackRequestDto.cardId) && this.showYaBank == cashbackRequestDto.showYaBank && this.usage == cashbackRequestDto.usage;
    }

    public int hashCode() {
        CheckoutSheet checkoutSheet = this.checkoutSheet;
        int iHashCode = (checkoutSheet == null ? 0 : checkoutSheet.hashCode()) * 31;
        PaymentSheetDto paymentSheetDto = this.sheet;
        int iHashCode2 = (iHashCode + (paymentSheetDto == null ? 0 : paymentSheetDto.hashCode())) * 31;
        String str = this.cardId;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + AbstractC2394o.m11299a(this.showYaBank)) * 31) + AbstractC2394o.m11299a(this.usage);
    }

    public String toString() {
        return "CashbackRequestDto(checkoutSheet=" + this.checkoutSheet + ", sheet=" + this.sheet + ", cardId=" + this.cardId + ", showYaBank=" + this.showYaBank + ", usage=" + this.usage + ")";
    }
}
