package com.yandex.pay.core.network.models.split;

import com.yandex.pay.core.finances.FinancialAmount;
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

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002\u001d(B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001e\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010 R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001e\u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010 ¨\u0006)"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto;", "", "", "seen0", "Lcom/yandex/pay/core/finances/FinancialAmount;", "fee", "loan", "payment", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/finances/FinancialAmount;Lcom/yandex/pay/core/finances/FinancialAmount;Lcom/yandex/pay/core/finances/FinancialAmount;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/core/finances/FinancialAmount;", "getFee", "()Lcom/yandex/pay/core/finances/FinancialAmount;", "getFee$annotations", "()V", "getLoan", "getLoan$annotations", "c", "getPayment", "getPayment$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class SplitPlanAnnotationDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final InterfaceC20417b[] f40714d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FinancialAmount fee;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FinancialAmount loan;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FinancialAmount payment;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13663a.f40718a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.split.SplitPlanAnnotationDto$a */
    public /* synthetic */ class C13663a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13663a f40718a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13663a c13663a = new C13663a();
            f40718a = c13663a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.split.SplitPlanAnnotationDto", c13663a, 3);
            c22109g2.m70506o("fee", false);
            c22109g2.m70506o("loan", false);
            c22109g2.m70506o("payment", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplitPlanAnnotationDto deserialize(InterfaceC21831e decoder) {
            int i11;
            FinancialAmount financialAmount;
            FinancialAmount financialAmount2;
            FinancialAmount financialAmount3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = SplitPlanAnnotationDto.f40714d;
            FinancialAmount financialAmount4 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                FinancialAmount financialAmount5 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                FinancialAmount financialAmount6 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], null);
                financialAmount3 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, interfaceC20417bArr[2], null);
                financialAmount = financialAmount5;
                financialAmount2 = financialAmount6;
                i11 = 7;
            } else {
                FinancialAmount financialAmount7 = null;
                FinancialAmount financialAmount8 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        financialAmount4 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], financialAmount4);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        financialAmount7 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], financialAmount7);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        financialAmount8 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, interfaceC20417bArr[2], financialAmount8);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                financialAmount = financialAmount4;
                financialAmount2 = financialAmount7;
                financialAmount3 = financialAmount8;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new SplitPlanAnnotationDto(i11, financialAmount, financialAmount2, financialAmount3, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, SplitPlanAnnotationDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            SplitPlanAnnotationDto.m48581b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = SplitPlanAnnotationDto.f40714d;
            return new InterfaceC20417b[]{interfaceC20417bArr[0], interfaceC20417bArr[1], interfaceC20417bArr[2]};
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

    static {
        FinancialAmount.Companion companion = FinancialAmount.INSTANCE;
        f40714d = new InterfaceC20417b[]{companion.serializer(), companion.serializer(), companion.serializer()};
    }

    public /* synthetic */ SplitPlanAnnotationDto(int i11, FinancialAmount financialAmount, FinancialAmount financialAmount2, FinancialAmount financialAmount3, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13663a.f40718a.getDescriptor());
        }
        this.fee = financialAmount;
        this.loan = financialAmount2;
        this.payment = financialAmount3;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48581b(SplitPlanAnnotationDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40714d;
        output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.fee);
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.loan);
        output.mo69755k(serialDesc, 2, interfaceC20417bArr[2], self.payment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitPlanAnnotationDto)) {
            return false;
        }
        SplitPlanAnnotationDto splitPlanAnnotationDto = (SplitPlanAnnotationDto) other;
        return Intrinsics.areEqual(this.fee, splitPlanAnnotationDto.fee) && Intrinsics.areEqual(this.loan, splitPlanAnnotationDto.loan) && Intrinsics.areEqual(this.payment, splitPlanAnnotationDto.payment);
    }

    public int hashCode() {
        return (((this.fee.hashCode() * 31) + this.loan.hashCode()) * 31) + this.payment.hashCode();
    }

    public String toString() {
        return "SplitPlanAnnotationDto(fee=" + this.fee + ", loan=" + this.loan + ", payment=" + this.payment + ")";
    }
}
