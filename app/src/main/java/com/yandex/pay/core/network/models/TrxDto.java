package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.AfsChallengeParams;
import com.yandex.pay.core.network.models.CardChallengeParams;
import com.yandex.pay.core.network.models.NewSbpTokenParams;
import com.yandex.pay.core.network.models.TfaChallengeParams;
import com.yandex.pay.core.network.models.operation.OperationDto;
import com.yandex.pay.core.network.models.transaction.TransactionId;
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
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b4\b\u0087\b\u0018\u0000 \\2\u00020\u0001:\u0002,\\B\u0097\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b/\u00100\u001a\u0004\b.\u0010'R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u00101\u0012\u0004\b3\u00100\u001a\u0004\b2\u0010%R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00101\u0012\u0004\b6\u00100\u001a\u0004\b5\u0010%R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u00100\u001a\u0004\b9\u0010:R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u00101\u0012\u0004\b>\u00100\u001a\u0004\b=\u0010%R\"\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u00101\u0012\u0004\bA\u00100\u001a\u0004\b@\u0010%R\"\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u00101\u0012\u0004\bD\u00100\u001a\u0004\bC\u0010%R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010F\u0012\u0004\bI\u00100\u001a\u0004\bG\u0010HR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bJ\u0010K\u0012\u0004\bN\u00100\u001a\u0004\bL\u0010MR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010K\u0012\u0004\bQ\u00100\u001a\u0004\bP\u0010MR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bR\u0010S\u0012\u0004\bV\u00100\u001a\u0004\bT\u0010UR(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bW\u0010X\u0012\u0004\b[\u00100\u001a\u0004\bY\u0010Z¨\u0006]"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/TrxDto;", "", "", "seen0", "version", "", "status", "Lcom/yandex/pay/core/network/models/transaction/TransactionId;", "transactionId", "Lcom/yandex/pay/core/network/models/AfsChallengeParams;", "afsChallengeParams", "action", "actionUrl", "reasonCode", "Lcom/yandex/pay/core/network/models/NewSbpTokenParams;", "sbpParams", "Lcom/yandex/pay/core/network/models/TfaChallengeParams;", "passportTfaChallengeParams", "splitTfaChallengeParams", "Lcom/yandex/pay/core/network/models/CardChallengeParams;", "cardChallengeParams", "", "Lcom/yandex/pay/core/network/models/operation/OperationDto;", "operations", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(IILjava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/AfsChallengeParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/NewSbpTokenParams;Lcom/yandex/pay/core/network/models/TfaChallengeParams;Lcom/yandex/pay/core/network/models/TfaChallengeParams;Lcom/yandex/pay/core/network/models/CardChallengeParams;Ljava/util/List;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/TrxDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getVersion", "getVersion$annotations", "()V", "Ljava/lang/String;", "getStatus", "getStatus$annotations", "c", "getTransactionId-ZMPIQMY", "getTransactionId-ZMPIQMY$annotations", "d", "Lcom/yandex/pay/core/network/models/AfsChallengeParams;", "getAfsChallengeParams", "()Lcom/yandex/pay/core/network/models/AfsChallengeParams;", "getAfsChallengeParams$annotations", "e", "getAction", "getAction$annotations", "f", "getActionUrl", "getActionUrl$annotations", "g", "getReasonCode", "getReasonCode$annotations", "h", "Lcom/yandex/pay/core/network/models/NewSbpTokenParams;", "getSbpParams", "()Lcom/yandex/pay/core/network/models/NewSbpTokenParams;", "getSbpParams$annotations", "i", "Lcom/yandex/pay/core/network/models/TfaChallengeParams;", "getPassportTfaChallengeParams", "()Lcom/yandex/pay/core/network/models/TfaChallengeParams;", "getPassportTfaChallengeParams$annotations", "j", "getSplitTfaChallengeParams", "getSplitTfaChallengeParams$annotations", "k", "Lcom/yandex/pay/core/network/models/CardChallengeParams;", "getCardChallengeParams", "()Lcom/yandex/pay/core/network/models/CardChallengeParams;", "getCardChallengeParams$annotations", "l", "Ljava/util/List;", "getOperations", "()Ljava/util/List;", "getOperations$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class TrxDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: m */
    public static final InterfaceC20417b[] f40468m = {null, null, null, null, null, null, null, null, null, null, null, new C22101f(OperationDto.C13640a.f40620a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int version;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String status;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String transactionId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AfsChallengeParams afsChallengeParams;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String action;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String actionUrl;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String reasonCode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final NewSbpTokenParams sbpParams;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TfaChallengeParams passportTfaChallengeParams;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TfaChallengeParams splitTfaChallengeParams;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final CardChallengeParams cardChallengeParams;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List operations;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/TrxDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/TrxDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13600a.f40481a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.TrxDto$a */
    public /* synthetic */ class C13600a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13600a f40481a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13600a c13600a = new C13600a();
            f40481a = c13600a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.TrxDto", c13600a, 12);
            c22109g2.m70506o("version", false);
            c22109g2.m70506o("status", false);
            c22109g2.m70506o("transaction_id", false);
            c22109g2.m70506o("afs_challenge_params", true);
            c22109g2.m70506o("action", true);
            c22109g2.m70506o("action_url", true);
            c22109g2.m70506o("reason_code", true);
            c22109g2.m70506o("sbp_params", true);
            c22109g2.m70506o("passport_tfa_params", true);
            c22109g2.m70506o("split_tfa_params", true);
            c22109g2.m70506o("card_challenge_params", true);
            c22109g2.m70506o("operations", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TrxDto deserialize(InterfaceC21831e decoder) {
            String str;
            AfsChallengeParams afsChallengeParams;
            int i11;
            TfaChallengeParams tfaChallengeParams;
            String str2;
            String str3;
            NewSbpTokenParams newSbpTokenParams;
            List list;
            TfaChallengeParams tfaChallengeParams2;
            CardChallengeParams cardChallengeParams;
            int i12;
            String str4;
            String str5;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = TrxDto.f40468m;
            int i13 = 10;
            int i14 = 9;
            int i15 = 8;
            List list2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                int iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                TransactionId transactionId = (TransactionId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, TransactionId.C13675a.f40763a, null);
                String value = transactionId != null ? transactionId.getValue() : null;
                AfsChallengeParams afsChallengeParams2 = (AfsChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, AfsChallengeParams.C13537a.f40196a, null);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22180v2, null);
                String str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, c22180v2, null);
                String str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22180v2, null);
                NewSbpTokenParams newSbpTokenParams2 = (NewSbpTokenParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, NewSbpTokenParams.C13580a.f40376a, null);
                TfaChallengeParams.C13598a c13598a = TfaChallengeParams.C13598a.f40461a;
                TfaChallengeParams tfaChallengeParams3 = (TfaChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, c13598a, null);
                TfaChallengeParams tfaChallengeParams4 = (TfaChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, c13598a, null);
                CardChallengeParams cardChallengeParams2 = (CardChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, CardChallengeParams.C13544a.f40224a, null);
                list = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 11, interfaceC20417bArr[11], null);
                i12 = iMo60356C;
                cardChallengeParams = cardChallengeParams2;
                tfaChallengeParams2 = tfaChallengeParams4;
                newSbpTokenParams = newSbpTokenParams2;
                str2 = str8;
                str3 = str7;
                afsChallengeParams = afsChallengeParams2;
                tfaChallengeParams = tfaChallengeParams3;
                str = str6;
                str4 = value;
                str5 = strMo60357D;
                i11 = 4095;
            } else {
                int i16 = 11;
                TfaChallengeParams tfaChallengeParams5 = null;
                String str9 = null;
                String str10 = null;
                NewSbpTokenParams newSbpTokenParams3 = null;
                TfaChallengeParams tfaChallengeParams6 = null;
                CardChallengeParams cardChallengeParams3 = null;
                AfsChallengeParams afsChallengeParams3 = null;
                String str11 = null;
                String value2 = null;
                String strMo60357D2 = null;
                int i17 = 0;
                int iMo60356C2 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i16 = 11;
                            i13 = 10;
                            i15 = 8;
                            z11 = false;
                        case 0:
                            iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                            i17 |= 1;
                            i16 = 11;
                            i13 = 10;
                            i14 = 9;
                            i15 = 8;
                        case 1:
                            strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                            i17 |= 2;
                            i16 = 11;
                            i13 = 10;
                            i14 = 9;
                            i15 = 8;
                        case 2:
                            AfsChallengeParams afsChallengeParams4 = afsChallengeParams3;
                            String str12 = str11;
                            TransactionId transactionId2 = (TransactionId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, TransactionId.C13675a.f40763a, value2 != null ? TransactionId.m48623a(value2) : null);
                            value2 = transactionId2 != null ? transactionId2.getValue() : null;
                            i17 |= 4;
                            str11 = str12;
                            afsChallengeParams3 = afsChallengeParams4;
                            i16 = 11;
                            i13 = 10;
                            i14 = 9;
                            i15 = 8;
                        case 3:
                            afsChallengeParams3 = (AfsChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, AfsChallengeParams.C13537a.f40196a, afsChallengeParams3);
                            i17 |= 8;
                            i16 = 11;
                            i13 = 10;
                            i14 = 9;
                        case 4:
                            str11 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22180v2.f65818a, str11);
                            i17 |= 16;
                            i16 = 11;
                            i13 = 10;
                        case 5:
                            str10 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, str10);
                            i17 |= 32;
                            i16 = 11;
                        case 6:
                            str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, C22180v2.f65818a, str9);
                            i17 |= 64;
                            i16 = 11;
                        case 7:
                            newSbpTokenParams3 = (NewSbpTokenParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, NewSbpTokenParams.C13580a.f40376a, newSbpTokenParams3);
                            i17 |= 128;
                            i16 = 11;
                        case 8:
                            tfaChallengeParams5 = (TfaChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i15, TfaChallengeParams.C13598a.f40461a, tfaChallengeParams5);
                            i17 |= 256;
                        case 9:
                            tfaChallengeParams6 = (TfaChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i14, TfaChallengeParams.C13598a.f40461a, tfaChallengeParams6);
                            i17 |= 512;
                        case 10:
                            cardChallengeParams3 = (CardChallengeParams) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i13, CardChallengeParams.C13544a.f40224a, cardChallengeParams3);
                            i17 |= 1024;
                        case 11:
                            list2 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i16, interfaceC20417bArr[i16], list2);
                            i17 |= 2048;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                str = str11;
                afsChallengeParams = afsChallengeParams3;
                i11 = i17;
                tfaChallengeParams = tfaChallengeParams5;
                str2 = str9;
                str3 = str10;
                newSbpTokenParams = newSbpTokenParams3;
                list = list2;
                tfaChallengeParams2 = tfaChallengeParams6;
                cardChallengeParams = cardChallengeParams3;
                i12 = iMo60356C2;
                str4 = value2;
                str5 = strMo60357D2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new TrxDto(i11, i12, str5, str4, afsChallengeParams, str, str3, str2, newSbpTokenParams, tfaChallengeParams, tfaChallengeParams2, cardChallengeParams, list, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, TrxDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            TrxDto.m48272b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = TrxDto.f40468m;
            C22180v2 c22180v2 = C22180v2.f65818a;
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(AfsChallengeParams.C13537a.f40196a);
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417bM66310u3 = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417bM66310u4 = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417bM66310u5 = AbstractC20722a.m66310u(NewSbpTokenParams.C13580a.f40376a);
            TfaChallengeParams.C13598a c13598a = TfaChallengeParams.C13598a.f40461a;
            return new InterfaceC20417b[]{C22178v0.f65814a, c22180v2, TransactionId.C13675a.f40763a, interfaceC20417bM66310u, interfaceC20417bM66310u2, interfaceC20417bM66310u3, interfaceC20417bM66310u4, interfaceC20417bM66310u5, AbstractC20722a.m66310u(c13598a), AbstractC20722a.m66310u(c13598a), AbstractC20722a.m66310u(CardChallengeParams.C13544a.f40224a), AbstractC20722a.m66310u(interfaceC20417bArr[11])};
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

    public /* synthetic */ TrxDto(int i11, int i12, String str, String str2, AfsChallengeParams afsChallengeParams, String str3, String str4, String str5, NewSbpTokenParams newSbpTokenParams, TfaChallengeParams tfaChallengeParams, TfaChallengeParams tfaChallengeParams2, CardChallengeParams cardChallengeParams, List list, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, str, str2, afsChallengeParams, str3, str4, str5, newSbpTokenParams, tfaChallengeParams, tfaChallengeParams2, cardChallengeParams, list, abstractC22159q2);
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48272b(TrxDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40468m;
        output.mo69757m(serialDesc, 0, self.version);
        output.mo69759s(serialDesc, 1, self.status);
        output.mo69755k(serialDesc, 2, TransactionId.C13675a.f40763a, TransactionId.m48623a(self.transactionId));
        if (output.mo60133u(serialDesc, 3) || self.afsChallengeParams != null) {
            output.mo60156D(serialDesc, 3, AfsChallengeParams.C13537a.f40196a, self.afsChallengeParams);
        }
        if (output.mo60133u(serialDesc, 4) || self.action != null) {
            output.mo60156D(serialDesc, 4, C22180v2.f65818a, self.action);
        }
        if (output.mo60133u(serialDesc, 5) || self.actionUrl != null) {
            output.mo60156D(serialDesc, 5, C22180v2.f65818a, self.actionUrl);
        }
        if (output.mo60133u(serialDesc, 6) || self.reasonCode != null) {
            output.mo60156D(serialDesc, 6, C22180v2.f65818a, self.reasonCode);
        }
        if (output.mo60133u(serialDesc, 7) || self.sbpParams != null) {
            output.mo60156D(serialDesc, 7, NewSbpTokenParams.C13580a.f40376a, self.sbpParams);
        }
        if (output.mo60133u(serialDesc, 8) || self.passportTfaChallengeParams != null) {
            output.mo60156D(serialDesc, 8, TfaChallengeParams.C13598a.f40461a, self.passportTfaChallengeParams);
        }
        if (output.mo60133u(serialDesc, 9) || self.splitTfaChallengeParams != null) {
            output.mo60156D(serialDesc, 9, TfaChallengeParams.C13598a.f40461a, self.splitTfaChallengeParams);
        }
        if (output.mo60133u(serialDesc, 10) || self.cardChallengeParams != null) {
            output.mo60156D(serialDesc, 10, CardChallengeParams.C13544a.f40224a, self.cardChallengeParams);
        }
        if (!output.mo60133u(serialDesc, 11) && self.operations == null) {
            return;
        }
        output.mo60156D(serialDesc, 11, interfaceC20417bArr[11], self.operations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrxDto)) {
            return false;
        }
        TrxDto trxDto = (TrxDto) other;
        return this.version == trxDto.version && Intrinsics.areEqual(this.status, trxDto.status) && TransactionId.m48626d(this.transactionId, trxDto.transactionId) && Intrinsics.areEqual(this.afsChallengeParams, trxDto.afsChallengeParams) && Intrinsics.areEqual(this.action, trxDto.action) && Intrinsics.areEqual(this.actionUrl, trxDto.actionUrl) && Intrinsics.areEqual(this.reasonCode, trxDto.reasonCode) && Intrinsics.areEqual(this.sbpParams, trxDto.sbpParams) && Intrinsics.areEqual(this.passportTfaChallengeParams, trxDto.passportTfaChallengeParams) && Intrinsics.areEqual(this.splitTfaChallengeParams, trxDto.splitTfaChallengeParams) && Intrinsics.areEqual(this.cardChallengeParams, trxDto.cardChallengeParams) && Intrinsics.areEqual(this.operations, trxDto.operations);
    }

    public int hashCode() {
        int iHashCode = ((((this.version * 31) + this.status.hashCode()) * 31) + TransactionId.m48627e(this.transactionId)) * 31;
        AfsChallengeParams afsChallengeParams = this.afsChallengeParams;
        int iHashCode2 = (iHashCode + (afsChallengeParams == null ? 0 : afsChallengeParams.hashCode())) * 31;
        String str = this.action;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.actionUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reasonCode;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        NewSbpTokenParams newSbpTokenParams = this.sbpParams;
        int iHashCode6 = (iHashCode5 + (newSbpTokenParams == null ? 0 : newSbpTokenParams.hashCode())) * 31;
        TfaChallengeParams tfaChallengeParams = this.passportTfaChallengeParams;
        int iHashCode7 = (iHashCode6 + (tfaChallengeParams == null ? 0 : tfaChallengeParams.hashCode())) * 31;
        TfaChallengeParams tfaChallengeParams2 = this.splitTfaChallengeParams;
        int iHashCode8 = (iHashCode7 + (tfaChallengeParams2 == null ? 0 : tfaChallengeParams2.hashCode())) * 31;
        CardChallengeParams cardChallengeParams = this.cardChallengeParams;
        int iHashCode9 = (iHashCode8 + (cardChallengeParams == null ? 0 : cardChallengeParams.hashCode())) * 31;
        List list = this.operations;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TrxDto(version=" + this.version + ", status=" + this.status + ", transactionId=" + TransactionId.m48628f(this.transactionId) + ", afsChallengeParams=" + this.afsChallengeParams + ", action=" + this.action + ", actionUrl=" + this.actionUrl + ", reasonCode=" + this.reasonCode + ", sbpParams=" + this.sbpParams + ", passportTfaChallengeParams=" + this.passportTfaChallengeParams + ", splitTfaChallengeParams=" + this.splitTfaChallengeParams + ", cardChallengeParams=" + this.cardChallengeParams + ", operations=" + this.operations + ")";
    }

    public /* synthetic */ TrxDto(int i11, int i12, String str, String str2, AfsChallengeParams afsChallengeParams, String str3, String str4, String str5, NewSbpTokenParams newSbpTokenParams, TfaChallengeParams tfaChallengeParams, TfaChallengeParams tfaChallengeParams2, CardChallengeParams cardChallengeParams, List list, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13600a.f40481a.getDescriptor());
        }
        this.version = i12;
        this.status = str;
        this.transactionId = str2;
        if ((i11 & 8) == 0) {
            this.afsChallengeParams = null;
        } else {
            this.afsChallengeParams = afsChallengeParams;
        }
        if ((i11 & 16) == 0) {
            this.action = null;
        } else {
            this.action = str3;
        }
        if ((i11 & 32) == 0) {
            this.actionUrl = null;
        } else {
            this.actionUrl = str4;
        }
        if ((i11 & 64) == 0) {
            this.reasonCode = null;
        } else {
            this.reasonCode = str5;
        }
        if ((i11 & 128) == 0) {
            this.sbpParams = null;
        } else {
            this.sbpParams = newSbpTokenParams;
        }
        if ((i11 & 256) == 0) {
            this.passportTfaChallengeParams = null;
        } else {
            this.passportTfaChallengeParams = tfaChallengeParams;
        }
        if ((i11 & 512) == 0) {
            this.splitTfaChallengeParams = null;
        } else {
            this.splitTfaChallengeParams = tfaChallengeParams2;
        }
        if ((i11 & 1024) == 0) {
            this.cardChallengeParams = null;
        } else {
            this.cardChallengeParams = cardChallengeParams;
        }
        if ((i11 & 2048) == 0) {
            this.operations = null;
        } else {
            this.operations = list;
        }
    }
}
