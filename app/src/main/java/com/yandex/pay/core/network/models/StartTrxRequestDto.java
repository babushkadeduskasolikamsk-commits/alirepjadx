package com.yandex.pay.core.network.models;

import androidx.paging.AbstractC2394o;
import com.taobao.accs.data.Message;
import com.yandex.pay.core.network.models.BrowserDataDto;
import com.yandex.pay.core.network.models.CashbackSigIntDto;
import com.yandex.pay.core.network.models.cards.CardId;
import com.yandex.pay.core.network.models.cards.SbpTokenId;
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
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b/\b\u0087\b\u0018\u0000 K2\u00020\u0001:\u0002\u001eKBy\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010!R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010'\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010!R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010*\u001a\u0004\b0\u00101R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010'\u0012\u0004\b5\u0010*\u001a\u0004\b4\u0010!R\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b:\u0010*\u001a\u0004\b8\u00109R\"\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010'\u0012\u0004\b=\u0010*\u001a\u0004\b<\u0010!R \u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bA\u0010*\u001a\u0004\b\u0010\u0010@R \u0010\u0011\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010?\u0012\u0004\bC\u0010*\u001a\u0004\b\u0011\u0010@R \u0010\u0012\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010?\u0012\u0004\bE\u0010*\u001a\u0004\b\u0012\u0010@R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bF\u0010G\u0012\u0004\bJ\u0010*\u001a\u0004\bH\u0010I¨\u0006L"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/StartTrxRequestDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/cards/CardId;", "cardId", "Lcom/yandex/pay/core/network/models/cards/SbpTokenId;", "sbpTokenId", "Lcom/yandex/pay/core/network/models/BrowserDataDto;", "browserDataDto", "", "challengeReturnPath", "Lcom/yandex/pay/core/network/models/CashbackSigIntDto;", "cashbackSigIntent", "splitConstructor", "", "isCredlim", "isPrepayment", "isIFrameless", "creditLengthInMonths", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/BrowserDataDto;Ljava/lang/String;Lcom/yandex/pay/core/network/models/CashbackSigIntDto;Ljava/lang/String;ZZZLjava/lang/Integer;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/StartTrxRequestDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardId-j2IKFTo", "getCardId-j2IKFTo$annotations", "()V", "b", "getSbpTokenId-CU5R1tk", "getSbpTokenId-CU5R1tk$annotations", "c", "Lcom/yandex/pay/core/network/models/BrowserDataDto;", "getBrowserDataDto", "()Lcom/yandex/pay/core/network/models/BrowserDataDto;", "getBrowserDataDto$annotations", "d", "getChallengeReturnPath", "getChallengeReturnPath$annotations", "e", "Lcom/yandex/pay/core/network/models/CashbackSigIntDto;", "getCashbackSigIntent", "()Lcom/yandex/pay/core/network/models/CashbackSigIntDto;", "getCashbackSigIntent$annotations", "f", "getSplitConstructor", "getSplitConstructor$annotations", "g", "Z", "()Z", "isCredlim$annotations", "h", "isPrepayment$annotations", "i", "isIFrameless$annotations", "j", "Ljava/lang/Integer;", "getCreditLengthInMonths", "()Ljava/lang/Integer;", "getCreditLengthInMonths$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class StartTrxRequestDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String cardId;

    /* renamed from: b, reason: from kotlin metadata */
    public final String sbpTokenId;

    /* renamed from: c, reason: from kotlin metadata */
    public final BrowserDataDto browserDataDto;

    /* renamed from: d, reason: from kotlin metadata */
    public final String challengeReturnPath;

    /* renamed from: e, reason: from kotlin metadata */
    public final CashbackSigIntDto cashbackSigIntent;

    /* renamed from: f, reason: from kotlin metadata */
    public final String splitConstructor;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean isCredlim;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean isPrepayment;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean isIFrameless;

    /* renamed from: j, reason: from kotlin metadata */
    public final Integer creditLengthInMonths;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/StartTrxRequestDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/StartTrxRequestDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13594a.f40445a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.StartTrxRequestDto$a */
    public /* synthetic */ class C13594a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13594a f40445a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13594a c13594a = new C13594a();
            f40445a = c13594a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.StartTrxRequestDto", c13594a, 10);
            c22109g2.m70506o("card_id", false);
            c22109g2.m70506o("sbp_token_id", false);
            c22109g2.m70506o("browser_data", false);
            c22109g2.m70506o("challenge_return_path", false);
            c22109g2.m70506o("cashback_signup_intents", true);
            c22109g2.m70506o("split_constructor", false);
            c22109g2.m70506o("is_credlim", false);
            c22109g2.m70506o("is_prepayment", false);
            c22109g2.m70506o("is_iframeless", false);
            c22109g2.m70506o("credit_length_in_months", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StartTrxRequestDto deserialize(InterfaceC21831e decoder) {
            String value;
            int i11;
            BrowserDataDto browserDataDto;
            CashbackSigIntDto cashbackSigIntDto;
            String str;
            Integer num;
            boolean z11;
            boolean z12;
            String str2;
            boolean z13;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            int i12 = 9;
            int i13 = 7;
            int i14 = 6;
            String str4 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                CardId cardId = (CardId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, CardId.C13619a.f40548a, null);
                value = cardId != null ? cardId.getValue() : null;
                SbpTokenId sbpTokenId = (SbpTokenId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, SbpTokenId.C13621a.f40552a, null);
                String value2 = sbpTokenId != null ? sbpTokenId.getValue() : null;
                BrowserDataDto browserDataDto2 = (BrowserDataDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, BrowserDataDto.C13543a.f40222a, null);
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                CashbackSigIntDto cashbackSigIntDto2 = (CashbackSigIntDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, CashbackSigIntDto.C13549a.f40255a, null);
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, null);
                boolean zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 6);
                boolean zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 7);
                boolean zMo60361f3 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 8);
                num = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, C22178v0.f65814a, null);
                z11 = zMo60361f2;
                z12 = zMo60361f;
                str = str5;
                str2 = strMo60357D;
                z13 = zMo60361f3;
                cashbackSigIntDto = cashbackSigIntDto2;
                browserDataDto = browserDataDto2;
                str3 = value2;
                i11 = Message.EXT_HEADER_VALUE_MAX_LEN;
            } else {
                value = null;
                BrowserDataDto browserDataDto3 = null;
                CashbackSigIntDto cashbackSigIntDto3 = null;
                Integer num2 = null;
                String strMo60357D2 = null;
                String value3 = null;
                int i15 = 0;
                boolean zMo60361f4 = false;
                boolean zMo60361f5 = false;
                boolean zMo60361f6 = false;
                boolean z14 = true;
                while (z14) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i13 = 7;
                            i14 = 6;
                            z14 = false;
                        case 0:
                            CardId cardId2 = (CardId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, CardId.C13619a.f40548a, value != null ? CardId.m48350a(value) : null);
                            value = cardId2 != null ? cardId2.getValue() : null;
                            i15 |= 1;
                            i12 = 9;
                            i13 = 7;
                            i14 = 6;
                        case 1:
                            SbpTokenId sbpTokenId2 = (SbpTokenId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, SbpTokenId.C13621a.f40552a, value3 != null ? SbpTokenId.m48368a(value3) : null);
                            value3 = sbpTokenId2 != null ? sbpTokenId2.getValue() : null;
                            i15 |= 2;
                            i12 = 9;
                            i13 = 7;
                            i14 = 6;
                        case 2:
                            browserDataDto3 = (BrowserDataDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, BrowserDataDto.C13543a.f40222a, browserDataDto3);
                            i15 |= 4;
                            i12 = 9;
                            i13 = 7;
                        case 3:
                            strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                            i15 |= 8;
                        case 4:
                            cashbackSigIntDto3 = (CashbackSigIntDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, CashbackSigIntDto.C13549a.f40255a, cashbackSigIntDto3);
                            i15 |= 16;
                        case 5:
                            str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, str4);
                            i15 |= 32;
                        case 6:
                            zMo60361f5 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, i14);
                            i15 |= 64;
                        case 7:
                            zMo60361f4 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, i13);
                            i15 |= 128;
                        case 8:
                            zMo60361f6 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 8);
                            i15 |= 256;
                        case 9:
                            num2 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i12, C22178v0.f65814a, num2);
                            i15 |= 512;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i15;
                browserDataDto = browserDataDto3;
                cashbackSigIntDto = cashbackSigIntDto3;
                str = str4;
                num = num2;
                z11 = zMo60361f4;
                z12 = zMo60361f5;
                str2 = strMo60357D2;
                z13 = zMo60361f6;
                str3 = value3;
            }
            String str6 = value;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new StartTrxRequestDto(i11, str6, str3, browserDataDto, str2, cashbackSigIntDto, str, z12, z11, z13, num, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, StartTrxRequestDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            StartTrxRequestDto.m48251a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(CardId.C13619a.f40548a);
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(SbpTokenId.C13621a.f40552a);
            C22180v2 c22180v2 = C22180v2.f65818a;
            InterfaceC20417b interfaceC20417bM66310u3 = AbstractC20722a.m66310u(CashbackSigIntDto.C13549a.f40255a);
            InterfaceC20417b interfaceC20417bM66310u4 = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417bM66310u5 = AbstractC20722a.m66310u(C22178v0.f65814a);
            C22116i c22116i = C22116i.f65724a;
            return new InterfaceC20417b[]{interfaceC20417bM66310u, interfaceC20417bM66310u2, BrowserDataDto.C13543a.f40222a, c22180v2, interfaceC20417bM66310u3, interfaceC20417bM66310u4, c22116i, c22116i, c22116i, interfaceC20417bM66310u5};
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

    public /* synthetic */ StartTrxRequestDto(int i11, String str, String str2, BrowserDataDto browserDataDto, String str3, CashbackSigIntDto cashbackSigIntDto, String str4, boolean z11, boolean z12, boolean z13, Integer num, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, str2, browserDataDto, str3, cashbackSigIntDto, str4, z11, z12, z13, num, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48251a(StartTrxRequestDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        CardId.C13619a c13619a = CardId.C13619a.f40548a;
        String str = self.cardId;
        output.mo60156D(serialDesc, 0, c13619a, str != null ? CardId.m48350a(str) : null);
        SbpTokenId.C13621a c13621a = SbpTokenId.C13621a.f40552a;
        String str2 = self.sbpTokenId;
        output.mo60156D(serialDesc, 1, c13621a, str2 != null ? SbpTokenId.m48368a(str2) : null);
        output.mo69755k(serialDesc, 2, BrowserDataDto.C13543a.f40222a, self.browserDataDto);
        output.mo69759s(serialDesc, 3, self.challengeReturnPath);
        if (output.mo60133u(serialDesc, 4) || self.cashbackSigIntent != null) {
            output.mo60156D(serialDesc, 4, CashbackSigIntDto.C13549a.f40255a, self.cashbackSigIntent);
        }
        output.mo60156D(serialDesc, 5, C22180v2.f65818a, self.splitConstructor);
        output.mo69749C(serialDesc, 6, self.isCredlim);
        output.mo69749C(serialDesc, 7, self.isPrepayment);
        output.mo69749C(serialDesc, 8, self.isIFrameless);
        if (!output.mo60133u(serialDesc, 9) && self.creditLengthInMonths == null) {
            return;
        }
        output.mo60156D(serialDesc, 9, C22178v0.f65814a, self.creditLengthInMonths);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.yandex.pay.core.network.models.StartTrxRequestDto
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.yandex.pay.core.network.models.StartTrxRequestDto r5 = (com.yandex.pay.core.network.models.StartTrxRequestDto) r5
            java.lang.String r1 = r4.cardId
            java.lang.String r3 = r5.cardId
            if (r1 != 0) goto L18
            if (r3 != 0) goto L16
            r1 = 1
            goto L1f
        L16:
            r1 = 0
            goto L1f
        L18:
            if (r3 != 0) goto L1b
            goto L16
        L1b:
            boolean r1 = com.yandex.pay.core.network.models.cards.CardId.m48353d(r1, r3)
        L1f:
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.sbpTokenId
            java.lang.String r3 = r5.sbpTokenId
            if (r1 != 0) goto L2e
            if (r3 != 0) goto L2c
            r1 = 1
            goto L35
        L2c:
            r1 = 0
            goto L35
        L2e:
            if (r3 != 0) goto L31
            goto L2c
        L31:
            boolean r1 = com.yandex.pay.core.network.models.cards.SbpTokenId.m48371d(r1, r3)
        L35:
            if (r1 != 0) goto L38
            return r2
        L38:
            com.yandex.pay.core.network.models.BrowserDataDto r1 = r4.browserDataDto
            com.yandex.pay.core.network.models.BrowserDataDto r3 = r5.browserDataDto
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.challengeReturnPath
            java.lang.String r3 = r5.challengeReturnPath
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            com.yandex.pay.core.network.models.CashbackSigIntDto r1 = r4.cashbackSigIntent
            com.yandex.pay.core.network.models.CashbackSigIntDto r3 = r5.cashbackSigIntent
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.splitConstructor
            java.lang.String r3 = r5.splitConstructor
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            boolean r1 = r4.isCredlim
            boolean r3 = r5.isCredlim
            if (r1 == r3) goto L6b
            return r2
        L6b:
            boolean r1 = r4.isPrepayment
            boolean r3 = r5.isPrepayment
            if (r1 == r3) goto L72
            return r2
        L72:
            boolean r1 = r4.isIFrameless
            boolean r3 = r5.isIFrameless
            if (r1 == r3) goto L79
            return r2
        L79:
            java.lang.Integer r1 = r4.creditLengthInMonths
            java.lang.Integer r5 = r5.creditLengthInMonths
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L84
            return r2
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.models.StartTrxRequestDto.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        String str = this.cardId;
        int iM48354e = (str == null ? 0 : CardId.m48354e(str)) * 31;
        String str2 = this.sbpTokenId;
        int iM48372e = (((((iM48354e + (str2 == null ? 0 : SbpTokenId.m48372e(str2))) * 31) + this.browserDataDto.hashCode()) * 31) + this.challengeReturnPath.hashCode()) * 31;
        CashbackSigIntDto cashbackSigIntDto = this.cashbackSigIntent;
        int iHashCode = (iM48372e + (cashbackSigIntDto == null ? 0 : cashbackSigIntDto.hashCode())) * 31;
        String str3 = this.splitConstructor;
        int iHashCode2 = (((((((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31) + AbstractC2394o.m11299a(this.isCredlim)) * 31) + AbstractC2394o.m11299a(this.isPrepayment)) * 31) + AbstractC2394o.m11299a(this.isIFrameless)) * 31;
        Integer num = this.creditLengthInMonths;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.cardId;
        String strM48355f = str == null ? "null" : CardId.m48355f(str);
        String str2 = this.sbpTokenId;
        return "StartTrxRequestDto(cardId=" + strM48355f + ", sbpTokenId=" + (str2 != null ? SbpTokenId.m48373f(str2) : "null") + ", browserDataDto=" + this.browserDataDto + ", challengeReturnPath=" + this.challengeReturnPath + ", cashbackSigIntent=" + this.cashbackSigIntent + ", splitConstructor=" + this.splitConstructor + ", isCredlim=" + this.isCredlim + ", isPrepayment=" + this.isPrepayment + ", isIFrameless=" + this.isIFrameless + ", creditLengthInMonths=" + this.creditLengthInMonths + ")";
    }

    public /* synthetic */ StartTrxRequestDto(int i11, String str, String str2, BrowserDataDto browserDataDto, String str3, CashbackSigIntDto cashbackSigIntDto, String str4, boolean z11, boolean z12, boolean z13, Integer num, AbstractC22159q2 abstractC22159q2) {
        if (495 != (i11 & 495)) {
            AbstractC22084b2.m70440a(i11, 495, C13594a.f40445a.getDescriptor());
        }
        this.cardId = str;
        this.sbpTokenId = str2;
        this.browserDataDto = browserDataDto;
        this.challengeReturnPath = str3;
        if ((i11 & 16) == 0) {
            this.cashbackSigIntent = null;
        } else {
            this.cashbackSigIntent = cashbackSigIntDto;
        }
        this.splitConstructor = str4;
        this.isCredlim = z11;
        this.isPrepayment = z12;
        this.isIFrameless = z13;
        if ((i11 & 512) == 0) {
            this.creditLengthInMonths = null;
        } else {
            this.creditLengthInMonths = num;
        }
    }
}
