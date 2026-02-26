package com.yandex.pay.core.network.models.paytoken;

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
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002\u0012%B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u0015R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#¨\u0006&"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/ValidatePaymentSheetDto;", "", "", "seen0", "", "merchantOrigin", "Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "sheet", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/paytoken/ValidatePaymentSheetDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMerchantOrigin", "getMerchantOrigin$annotations", "()V", "b", "Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "getSheet", "()Lcom/yandex/pay/core/network/models/paytoken/PaymentSheetDto;", "getSheet$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class ValidatePaymentSheetDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String merchantOrigin;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PaymentSheetDto sheet;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/ValidatePaymentSheetDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/ValidatePaymentSheetDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13651a.f40665a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.paytoken.ValidatePaymentSheetDto$a */
    public /* synthetic */ class C13651a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13651a f40665a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13651a c13651a = new C13651a();
            f40665a = c13651a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.paytoken.ValidatePaymentSheetDto", c13651a, 2);
            c22109g2.m70506o("merchant_origin", true);
            c22109g2.m70506o("sheet", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ValidatePaymentSheetDto deserialize(InterfaceC21831e decoder) {
            String str;
            PaymentSheetDto paymentSheetDto;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                str = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22180v2.f65818a, null);
                paymentSheetDto = (PaymentSheetDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, PaymentSheetDto.C13650a.f40662a, null);
                i11 = 3;
            } else {
                str = null;
                PaymentSheetDto paymentSheetDto2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        str = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22180v2.f65818a, str);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        paymentSheetDto2 = (PaymentSheetDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, PaymentSheetDto.C13650a.f40662a, paymentSheetDto2);
                        i12 |= 2;
                    }
                }
                paymentSheetDto = paymentSheetDto2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new ValidatePaymentSheetDto(i11, str, paymentSheetDto, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, ValidatePaymentSheetDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            ValidatePaymentSheetDto.m48516a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(C22180v2.f65818a), PaymentSheetDto.C13650a.f40662a};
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

    public /* synthetic */ ValidatePaymentSheetDto(int i11, String str, PaymentSheetDto paymentSheetDto, AbstractC22159q2 abstractC22159q2) {
        if (2 != (i11 & 2)) {
            AbstractC22084b2.m70440a(i11, 2, C13651a.f40665a.getDescriptor());
        }
        if ((i11 & 1) == 0) {
            this.merchantOrigin = null;
        } else {
            this.merchantOrigin = str;
        }
        this.sheet = paymentSheetDto;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48516a(ValidatePaymentSheetDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.merchantOrigin != null) {
            output.mo60156D(serialDesc, 0, C22180v2.f65818a, self.merchantOrigin);
        }
        output.mo69755k(serialDesc, 1, PaymentSheetDto.C13650a.f40662a, self.sheet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidatePaymentSheetDto)) {
            return false;
        }
        ValidatePaymentSheetDto validatePaymentSheetDto = (ValidatePaymentSheetDto) other;
        return Intrinsics.areEqual(this.merchantOrigin, validatePaymentSheetDto.merchantOrigin) && Intrinsics.areEqual(this.sheet, validatePaymentSheetDto.sheet);
    }

    public int hashCode() {
        String str = this.merchantOrigin;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.sheet.hashCode();
    }

    public String toString() {
        return "ValidatePaymentSheetDto(merchantOrigin=" + this.merchantOrigin + ", sheet=" + this.sheet + ")";
    }
}
