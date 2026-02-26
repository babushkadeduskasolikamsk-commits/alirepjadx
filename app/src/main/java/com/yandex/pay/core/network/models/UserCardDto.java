package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.ExpirationDateDto;
import com.yandex.pay.core.network.models.YaBankDto;
import com.yandex.pay.core.network.models.cards.CardId;
import com.yandex.pay.core.network.models.cards.TrustCardId;
import com.yandex.pay.core.network.models.common.Uid;
import java.util.List;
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
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002(LB{\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010!R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010-\u0012\u0004\b0\u0010,\u001a\u0004\b.\u0010/R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010)\u0012\u0004\b3\u0010,\u001a\u0004\b2\u0010!R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010)\u0012\u0004\b6\u0010,\u001a\u0004\b5\u0010!R \u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010)\u0012\u0004\b9\u0010,\u001a\u0004\b8\u0010!R \u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010)\u0012\u0004\b<\u0010,\u001a\u0004\b;\u0010!R&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\bA\u0010,\u001a\u0004\b?\u0010@R \u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010C\u0012\u0004\bF\u0010,\u001a\u0004\bD\u0010ER\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bK\u0010,\u001a\u0004\bI\u0010J¨\u0006M"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/UserCardDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/cards/CardId;", "id", "Lcom/yandex/pay/core/network/models/common/Uid;", "uid", "Lcom/yandex/pay/core/network/models/cards/TrustCardId;", "trustCardId", "", "issuerBank", "last4Digits", "cardNetwork", "", "allowedAuthMethods", "Lcom/yandex/pay/core/network/models/ExpirationDateDto;", "expirationDate", "Lcom/yandex/pay/core/network/models/YaBankDto;", "yaBank", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/models/common/Uid;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/yandex/pay/core/network/models/ExpirationDateDto;Lcom/yandex/pay/core/network/models/YaBankDto;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/UserCardDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId-EhxD-PU", "getId-EhxD-PU$annotations", "()V", "J", "getUid-MrTkgpc", "()J", "getUid-MrTkgpc$annotations", "c", "getTrustCardId-IvfKH30", "getTrustCardId-IvfKH30$annotations", "d", "getIssuerBank", "getIssuerBank$annotations", "e", "getLast4Digits", "getLast4Digits$annotations", "f", "getCardNetwork", "getCardNetwork$annotations", "g", "Ljava/util/List;", "getAllowedAuthMethods", "()Ljava/util/List;", "getAllowedAuthMethods$annotations", "h", "Lcom/yandex/pay/core/network/models/ExpirationDateDto;", "getExpirationDate", "()Lcom/yandex/pay/core/network/models/ExpirationDateDto;", "getExpirationDate$annotations", "i", "Lcom/yandex/pay/core/network/models/YaBankDto;", "getYaBank", "()Lcom/yandex/pay/core/network/models/YaBankDto;", "getYaBank$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class UserCardDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final InterfaceC20417b[] f40486j = {null, null, null, null, null, null, new C22101f(C22180v2.f65818a), null, null};

    /* renamed from: a, reason: from kotlin metadata */
    public final String id;

    /* renamed from: b, reason: from kotlin metadata */
    public final long uid;

    /* renamed from: c, reason: from kotlin metadata */
    public final String trustCardId;

    /* renamed from: d, reason: from kotlin metadata */
    public final String issuerBank;

    /* renamed from: e, reason: from kotlin metadata */
    public final String last4Digits;

    /* renamed from: f, reason: from kotlin metadata */
    public final String cardNetwork;

    /* renamed from: g, reason: from kotlin metadata */
    public final List allowedAuthMethods;

    /* renamed from: h, reason: from kotlin metadata */
    public final ExpirationDateDto expirationDate;

    /* renamed from: i, reason: from kotlin metadata */
    public final YaBankDto yaBank;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/UserCardDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/UserCardDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13603a.f40496a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.UserCardDto$a */
    public /* synthetic */ class C13603a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13603a f40496a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13603a c13603a = new C13603a();
            f40496a = c13603a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.UserCardDto", c13603a, 9);
            c22109g2.m70506o("id", false);
            c22109g2.m70506o("uid", false);
            c22109g2.m70506o("trust_card_id", true);
            c22109g2.m70506o("issuer_bank", false);
            c22109g2.m70506o("last4", false);
            c22109g2.m70506o("card_network", false);
            c22109g2.m70506o("allowed_auth_methods", false);
            c22109g2.m70506o("expiration_date", false);
            c22109g2.m70506o("yabank", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserCardDto deserialize(InterfaceC21831e decoder) {
            Uid uid;
            List list;
            int i11;
            YaBankDto yaBankDto;
            String str;
            ExpirationDateDto expirationDateDto;
            String str2;
            String str3;
            String str4;
            String str5;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = UserCardDto.f40486j;
            int i12 = 7;
            int i13 = 5;
            int i14 = 0;
            YaBankDto yaBankDto2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                CardId cardId = (CardId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, CardId.C13619a.f40548a, null);
                String value = cardId != null ? cardId.getValue() : null;
                uid = (Uid) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, Uid.C13635a.f40608a, null);
                TrustCardId trustCardId = (TrustCardId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, TrustCardId.C13622a.f40554a, null);
                String value2 = trustCardId != null ? trustCardId.getValue() : null;
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 6, interfaceC20417bArr[6], null);
                str = value;
                expirationDateDto = (ExpirationDateDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 7, ExpirationDateDto.C13566a.f40319a, null);
                str2 = strMo60357D3;
                str3 = strMo60357D;
                yaBankDto = (YaBankDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, YaBankDto.C13610a.f40523a, null);
                str4 = strMo60357D2;
                str5 = value2;
                i11 = 511;
            } else {
                List list2 = null;
                String value3 = null;
                ExpirationDateDto expirationDateDto2 = null;
                String strMo60357D4 = null;
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                String value4 = null;
                Uid uid2 = null;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i13 = 5;
                            z11 = false;
                            continue;
                        case 0:
                            Uid uid3 = uid2;
                            CardId cardId2 = (CardId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, CardId.C13619a.f40548a, value3 != null ? CardId.m48350a(value3) : null);
                            value3 = cardId2 != null ? cardId2.getValue() : null;
                            i14 |= 1;
                            uid2 = uid3;
                            break;
                        case 1:
                            i14 |= 2;
                            uid2 = (Uid) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, Uid.C13635a.f40608a, uid2);
                            break;
                        case 2:
                            TrustCardId trustCardId2 = (TrustCardId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, TrustCardId.C13622a.f40554a, value4 != null ? TrustCardId.m48377a(value4) : null);
                            value4 = trustCardId2 != null ? trustCardId2.getValue() : null;
                            i14 |= 4;
                            i12 = 7;
                        case 3:
                            strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                            i14 |= 8;
                        case 4:
                            strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                            i14 |= 16;
                        case 5:
                            strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, i13);
                            i14 |= 32;
                        case 6:
                            list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 6, interfaceC20417bArr[6], list2);
                            i14 |= 64;
                        case 7:
                            expirationDateDto2 = (ExpirationDateDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, i12, ExpirationDateDto.C13566a.f40319a, expirationDateDto2);
                            i14 |= 128;
                        case 8:
                            yaBankDto2 = (YaBankDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, YaBankDto.C13610a.f40523a, yaBankDto2);
                            i14 |= 256;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                    i12 = 7;
                    i13 = 5;
                }
                uid = uid2;
                list = list2;
                i11 = i14;
                yaBankDto = yaBankDto2;
                str = value3;
                expirationDateDto = expirationDateDto2;
                str2 = strMo60357D4;
                str3 = strMo60357D5;
                str4 = strMo60357D6;
                str5 = value4;
            }
            Uid uid4 = uid;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new UserCardDto(i11, str, uid4, str5, str3, str4, str2, list, expirationDateDto, yaBankDto, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, UserCardDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            UserCardDto.m48283b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = UserCardDto.f40486j;
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(TrustCardId.C13622a.f40554a);
            InterfaceC20417b interfaceC20417b = interfaceC20417bArr[6];
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(YaBankDto.C13610a.f40523a);
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{CardId.C13619a.f40548a, Uid.C13635a.f40608a, interfaceC20417bM66310u, c22180v2, c22180v2, c22180v2, interfaceC20417b, ExpirationDateDto.C13566a.f40319a, interfaceC20417bM66310u2};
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

    public /* synthetic */ UserCardDto(int i11, String str, Uid uid, String str2, String str3, String str4, String str5, List list, ExpirationDateDto expirationDateDto, YaBankDto yaBankDto, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, uid, str2, str3, str4, str5, list, expirationDateDto, yaBankDto, abstractC22159q2);
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48283b(UserCardDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40486j;
        output.mo69755k(serialDesc, 0, CardId.C13619a.f40548a, CardId.m48350a(self.id));
        output.mo69755k(serialDesc, 1, Uid.C13635a.f40608a, Uid.m48425a(self.uid));
        if (output.mo60133u(serialDesc, 2) || self.trustCardId != null) {
            TrustCardId.C13622a c13622a = TrustCardId.C13622a.f40554a;
            String str = self.trustCardId;
            output.mo60156D(serialDesc, 2, c13622a, str != null ? TrustCardId.m48377a(str) : null);
        }
        output.mo69759s(serialDesc, 3, self.issuerBank);
        output.mo69759s(serialDesc, 4, self.last4Digits);
        output.mo69759s(serialDesc, 5, self.cardNetwork);
        output.mo69755k(serialDesc, 6, interfaceC20417bArr[6], self.allowedAuthMethods);
        output.mo69755k(serialDesc, 7, ExpirationDateDto.C13566a.f40319a, self.expirationDate);
        if (!output.mo60133u(serialDesc, 8) && self.yaBank == null) {
            return;
        }
        output.mo60156D(serialDesc, 8, YaBankDto.C13610a.f40523a, self.yaBank);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.yandex.pay.core.network.models.UserCardDto
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.yandex.pay.core.network.models.UserCardDto r8 = (com.yandex.pay.core.network.models.UserCardDto) r8
            java.lang.String r1 = r7.id
            java.lang.String r3 = r8.id
            boolean r1 = com.yandex.pay.core.network.models.cards.CardId.m48353d(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.uid
            long r5 = r8.uid
            boolean r1 = com.yandex.pay.core.network.models.common.Uid.m48428d(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r7.trustCardId
            java.lang.String r3 = r8.trustCardId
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
            boolean r1 = com.yandex.pay.core.network.models.cards.TrustCardId.m48380d(r1, r3)
        L35:
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r7.issuerBank
            java.lang.String r3 = r8.issuerBank
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r7.last4Digits
            java.lang.String r3 = r8.last4Digits
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r7.cardNetwork
            java.lang.String r3 = r8.cardNetwork
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.util.List r1 = r7.allowedAuthMethods
            java.util.List r3 = r8.allowedAuthMethods
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            com.yandex.pay.core.network.models.ExpirationDateDto r1 = r7.expirationDate
            com.yandex.pay.core.network.models.ExpirationDateDto r3 = r8.expirationDate
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            com.yandex.pay.core.network.models.YaBankDto r1 = r7.yaBank
            com.yandex.pay.core.network.models.YaBankDto r8 = r8.yaBank
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L7a
            return r2
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.models.UserCardDto.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iM48354e = ((CardId.m48354e(this.id) * 31) + Uid.m48429e(this.uid)) * 31;
        String str = this.trustCardId;
        int iM48381e = (((((((((((iM48354e + (str == null ? 0 : TrustCardId.m48381e(str))) * 31) + this.issuerBank.hashCode()) * 31) + this.last4Digits.hashCode()) * 31) + this.cardNetwork.hashCode()) * 31) + this.allowedAuthMethods.hashCode()) * 31) + this.expirationDate.hashCode()) * 31;
        YaBankDto yaBankDto = this.yaBank;
        return iM48381e + (yaBankDto != null ? yaBankDto.hashCode() : 0);
    }

    public String toString() {
        String strM48355f = CardId.m48355f(this.id);
        String strM48430f = Uid.m48430f(this.uid);
        String str = this.trustCardId;
        return "UserCardDto(id=" + strM48355f + ", uid=" + strM48430f + ", trustCardId=" + (str == null ? "null" : TrustCardId.m48382f(str)) + ", issuerBank=" + this.issuerBank + ", last4Digits=" + this.last4Digits + ", cardNetwork=" + this.cardNetwork + ", allowedAuthMethods=" + this.allowedAuthMethods + ", expirationDate=" + this.expirationDate + ", yaBank=" + this.yaBank + ")";
    }

    public /* synthetic */ UserCardDto(int i11, String str, Uid uid, String str2, String str3, String str4, String str5, List list, ExpirationDateDto expirationDateDto, YaBankDto yaBankDto, AbstractC22159q2 abstractC22159q2) {
        if (251 != (i11 & 251)) {
            AbstractC22084b2.m70440a(i11, 251, C13603a.f40496a.getDescriptor());
        }
        this.id = str;
        this.uid = uid.getValue();
        if ((i11 & 4) == 0) {
            this.trustCardId = null;
        } else {
            this.trustCardId = str2;
        }
        this.issuerBank = str3;
        this.last4Digits = str4;
        this.cardNetwork = str5;
        this.allowedAuthMethods = list;
        this.expirationDate = expirationDateDto;
        if ((i11 & 256) == 0) {
            this.yaBank = null;
        } else {
            this.yaBank = yaBankDto;
        }
    }
}
