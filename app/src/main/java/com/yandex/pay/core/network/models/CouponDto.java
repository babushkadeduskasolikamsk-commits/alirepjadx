package com.yandex.pay.core.network.models;

import com.yandex.pay.core.finances.FinancialAmount;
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

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002\u001d)B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010#\u0012\u0004\b%\u0010\"\u001a\u0004\b$\u0010\u0016R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010#\u0012\u0004\b(\u0010\"\u001a\u0004\b'\u0010\u0016¨\u0006*"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CouponDto;", "", "", "seen0", "Lcom/yandex/pay/core/finances/FinancialAmount;", "value", "", "status", "description", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/finances/FinancialAmount;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/CouponDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/core/finances/FinancialAmount;", "getValue", "()Lcom/yandex/pay/core/finances/FinancialAmount;", "getValue$annotations", "()V", "Ljava/lang/String;", "getStatus", "getStatus$annotations", "c", "getDescription", "getDescription$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CouponDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final InterfaceC20417b[] f40285d = {FinancialAmount.INSTANCE.serializer(), null, null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FinancialAmount value;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String status;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String description;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CouponDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/CouponDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13558a.f40289a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.CouponDto$a */
    public /* synthetic */ class C13558a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13558a f40289a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13558a c13558a = new C13558a();
            f40289a = c13558a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.CouponDto", c13558a, 3);
            c22109g2.m70506o("value", false);
            c22109g2.m70506o("status", true);
            c22109g2.m70506o("description", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CouponDto deserialize(InterfaceC21831e decoder) {
            int i11;
            FinancialAmount financialAmount;
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = CouponDto.f40285d;
            FinancialAmount financialAmount2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                FinancialAmount financialAmount3 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                financialAmount = financialAmount3;
                str2 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                str = str3;
                i11 = 7;
            } else {
                String str4 = null;
                String str5 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        financialAmount2 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], financialAmount2);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str4);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str5);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                financialAmount = financialAmount2;
                str = str4;
                str2 = str5;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CouponDto(i11, financialAmount, str, str2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CouponDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CouponDto.m48126b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417b = CouponDto.f40285d[0];
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{interfaceC20417b, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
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

    public /* synthetic */ CouponDto(int i11, FinancialAmount financialAmount, String str, String str2, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C13558a.f40289a.getDescriptor());
        }
        this.value = financialAmount;
        if ((i11 & 2) == 0) {
            this.status = null;
        } else {
            this.status = str;
        }
        if ((i11 & 4) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48126b(CouponDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, f40285d[0], self.value);
        if (output.mo60133u(serialDesc, 1) || self.status != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.status);
        }
        if (!output.mo60133u(serialDesc, 2) && self.description == null) {
            return;
        }
        output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponDto)) {
            return false;
        }
        CouponDto couponDto = (CouponDto) other;
        return Intrinsics.areEqual(this.value, couponDto.value) && Intrinsics.areEqual(this.status, couponDto.status) && Intrinsics.areEqual(this.description, couponDto.description);
    }

    public int hashCode() {
        int iHashCode = this.value.hashCode() * 31;
        String str = this.status;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CouponDto(value=" + this.value + ", status=" + this.status + ", description=" + this.description + ")";
    }
}
