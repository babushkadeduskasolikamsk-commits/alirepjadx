package com.yandex.pay.core.network.models;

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
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0017\u0018\u0000 #2\u00020\u0001:\u0002\u0013#BC\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001b\u0010\u0017R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u0012\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001e\u0010\u0017R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u0015\u0012\u0004\b\"\u0010\u0019\u001a\u0004\b!\u0010\u0017¨\u0006$"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/NewCardDto;", "", "", "seen0", "", "cardNumber", "expirationMonth", "expirationYear", "cvn", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/NewCardDto;Lta0/d;Lsa0/f;)V", "Ljava/lang/String;", "getCardNumber", "()Ljava/lang/String;", "getCardNumber$annotations", "()V", "b", "getExpirationMonth", "getExpirationMonth$annotations", "c", "getExpirationYear", "getExpirationYear$annotations", "d", "getCvn", "getCvn$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public class NewCardDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String cardNumber;

    /* renamed from: b, reason: from kotlin metadata */
    public final String expirationMonth;

    /* renamed from: c, reason: from kotlin metadata */
    public final String expirationYear;

    /* renamed from: d, reason: from kotlin metadata */
    public final String cvn;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/NewCardDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/NewCardDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13579a.f40371a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.NewCardDto$a */
    public /* synthetic */ class C13579a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13579a f40371a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13579a c13579a = new C13579a();
            f40371a = c13579a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.NewCardDto", c13579a, 4);
            c22109g2.m70506o("card_number", false);
            c22109g2.m70506o("expiration_month", false);
            c22109g2.m70506o("expiration_year", false);
            c22109g2.m70506o("cvn", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NewCardDto deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            String strMo60357D2;
            String str;
            String str2;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                str = strMo60357D4;
                str2 = strMo60357D3;
                i11 = 15;
            } else {
                strMo60357D = null;
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                String strMo60357D7 = null;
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
                        strMo60357D7 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                        i12 |= 8;
                    }
                }
                strMo60357D2 = strMo60357D5;
                str = strMo60357D6;
                str2 = strMo60357D7;
                i11 = i12;
            }
            String str3 = strMo60357D;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new NewCardDto(i11, str3, str2, str, strMo60357D2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, NewCardDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            NewCardDto.m48201a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, c22180v2};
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

    public /* synthetic */ NewCardDto(int i11, String str, String str2, String str3, String str4, AbstractC22159q2 abstractC22159q2) {
        if (15 != (i11 & 15)) {
            AbstractC22084b2.m70440a(i11, 15, C13579a.f40371a.getDescriptor());
        }
        this.cardNumber = str;
        this.expirationMonth = str2;
        this.expirationYear = str3;
        this.cvn = str4;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48201a(NewCardDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.cardNumber);
        output.mo69759s(serialDesc, 1, self.expirationMonth);
        output.mo69759s(serialDesc, 2, self.expirationYear);
        output.mo69759s(serialDesc, 3, self.cvn);
    }
}
