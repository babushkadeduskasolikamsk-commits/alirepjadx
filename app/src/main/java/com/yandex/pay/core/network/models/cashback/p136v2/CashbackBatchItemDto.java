package com.yandex.pay.core.network.models.cashback.p136v2;

import androidx.paging.AbstractC2394o;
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
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002\u0015.BA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0018R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010!\u001a\u0004\b\u0007\u0010$R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001e\u0012\u0004\b(\u0010!\u001a\u0004\b'\u0010\u0018R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010!\u001a\u0004\b+\u0010,¨\u0006/"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchItemDto;", "", "", "seen0", "", "id", "", "isYaBank", "amount", "Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "cashbackLimits", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;ZLjava/lang/String;Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchItemDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "b", "Z", "()Z", "isYaBank$annotations", "c", "getAmount", "getAmount$annotations", "d", "Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "getCashbackLimits", "()Lcom/yandex/pay/core/network/models/cashback/CashbackLimitsDto;", "getCashbackLimits$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CashbackBatchItemDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isYaBank;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String amount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CashbackLimitsDto cashbackLimits;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchItemDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/cashback/v2/CashbackBatchItemDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13632a.f40598a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.cashback.v2.CashbackBatchItemDto$a */
    public /* synthetic */ class C13632a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13632a f40598a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13632a c13632a = new C13632a();
            f40598a = c13632a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.cashback.v2.CashbackBatchItemDto", c13632a, 4);
            c22109g2.m70506o("id", false);
            c22109g2.m70506o("is_yabank", false);
            c22109g2.m70506o("amount", false);
            c22109g2.m70506o("cashback_limits", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CashbackBatchItemDto deserialize(InterfaceC21831e decoder) {
            boolean z11;
            int i11;
            String str;
            String str2;
            CashbackLimitsDto cashbackLimitsDto;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                boolean zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 1);
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                str = strMo60357D;
                cashbackLimitsDto = (CashbackLimitsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, CashbackLimitsDto.C13624a.f40563a, null);
                str2 = strMo60357D2;
                z11 = zMo60361f;
                i11 = 15;
            } else {
                String strMo60357D3 = null;
                String strMo60357D4 = null;
                CashbackLimitsDto cashbackLimitsDto2 = null;
                boolean zMo60361f2 = false;
                int i12 = 0;
                boolean z12 = true;
                while (z12) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z12 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        cashbackLimitsDto2 = (CashbackLimitsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, CashbackLimitsDto.C13624a.f40563a, cashbackLimitsDto2);
                        i12 |= 8;
                    }
                }
                z11 = zMo60361f2;
                i11 = i12;
                str = strMo60357D3;
                str2 = strMo60357D4;
                cashbackLimitsDto = cashbackLimitsDto2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CashbackBatchItemDto(i11, str, z11, str2, cashbackLimitsDto, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CashbackBatchItemDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CashbackBatchItemDto.m48415a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(CashbackLimitsDto.C13624a.f40563a);
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, C22116i.f65724a, c22180v2, interfaceC20417bM66310u};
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

    public /* synthetic */ CashbackBatchItemDto(int i11, String str, boolean z11, String str2, CashbackLimitsDto cashbackLimitsDto, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13632a.f40598a.getDescriptor());
        }
        this.id = str;
        this.isYaBank = z11;
        this.amount = str2;
        if ((i11 & 8) == 0) {
            this.cashbackLimits = null;
        } else {
            this.cashbackLimits = cashbackLimitsDto;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48415a(CashbackBatchItemDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.id);
        output.mo69749C(serialDesc, 1, self.isYaBank);
        output.mo69759s(serialDesc, 2, self.amount);
        if (!output.mo60133u(serialDesc, 3) && self.cashbackLimits == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, CashbackLimitsDto.C13624a.f40563a, self.cashbackLimits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackBatchItemDto)) {
            return false;
        }
        CashbackBatchItemDto cashbackBatchItemDto = (CashbackBatchItemDto) other;
        return Intrinsics.areEqual(this.id, cashbackBatchItemDto.id) && this.isYaBank == cashbackBatchItemDto.isYaBank && Intrinsics.areEqual(this.amount, cashbackBatchItemDto.amount) && Intrinsics.areEqual(this.cashbackLimits, cashbackBatchItemDto.cashbackLimits);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + AbstractC2394o.m11299a(this.isYaBank)) * 31) + this.amount.hashCode()) * 31;
        CashbackLimitsDto cashbackLimitsDto = this.cashbackLimits;
        return iHashCode + (cashbackLimitsDto == null ? 0 : cashbackLimitsDto.hashCode());
    }

    public String toString() {
        return "CashbackBatchItemDto(id=" + this.id + ", isYaBank=" + this.isYaBank + ", amount=" + this.amount + ", cashbackLimits=" + this.cashbackLimits + ")";
    }
}
