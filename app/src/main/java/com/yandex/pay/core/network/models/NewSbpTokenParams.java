package com.yandex.pay.core.network.models;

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
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002\u0013*BC\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\u0016R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u001d\u0012\u0004\b#\u0010 \u001a\u0004\b\"\u0010\u0016R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001d\u0012\u0004\b&\u0010 \u001a\u0004\b%\u0010\u0016R\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010\u001d\u0012\u0004\b)\u0010 \u001a\u0004\b(\u0010\u0016¨\u0006+"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/NewSbpTokenParams;", "", "", "seen0", "", "trustPurchaseToken", "challengeUrl", "challengeType", "qrUrl", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/NewSbpTokenParams;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTrustPurchaseToken", "getTrustPurchaseToken$annotations", "()V", "b", "getChallengeUrl", "getChallengeUrl$annotations", "c", "getChallengeType", "getChallengeType$annotations", "d", "getQrUrl", "getQrUrl$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class NewSbpTokenParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String trustPurchaseToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String challengeUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String challengeType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String qrUrl;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/NewSbpTokenParams$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/NewSbpTokenParams;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13580a.f40376a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.NewSbpTokenParams$a */
    public /* synthetic */ class C13580a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13580a f40376a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13580a c13580a = new C13580a();
            f40376a = c13580a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.NewSbpTokenParams", c13580a, 4);
            c22109g2.m70506o("trust_purchase_token", true);
            c22109g2.m70506o("challenge_url", true);
            c22109g2.m70506o("challenge_type", true);
            c22109g2.m70506o("qr_url", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NewSbpTokenParams deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            String str5 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, c22180v2, null);
                String str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                String str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22180v2, null);
                str3 = str8;
                str2 = str7;
                str = str6;
                i11 = 15;
            } else {
                String str9 = null;
                String str10 = null;
                String str11 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22180v2.f65818a, str5);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str9);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        str10 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str10);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        str11 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str11);
                        i12 |= 8;
                    }
                }
                i11 = i12;
                str = str5;
                str2 = str9;
                str3 = str10;
                str4 = str11;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new NewSbpTokenParams(i11, str, str2, str3, str4, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, NewSbpTokenParams value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            NewSbpTokenParams.m48204a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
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

    public /* synthetic */ NewSbpTokenParams(int i11, String str, String str2, String str3, String str4, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.trustPurchaseToken = null;
        } else {
            this.trustPurchaseToken = str;
        }
        if ((i11 & 2) == 0) {
            this.challengeUrl = null;
        } else {
            this.challengeUrl = str2;
        }
        if ((i11 & 4) == 0) {
            this.challengeType = null;
        } else {
            this.challengeType = str3;
        }
        if ((i11 & 8) == 0) {
            this.qrUrl = null;
        } else {
            this.qrUrl = str4;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48204a(NewSbpTokenParams self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.trustPurchaseToken != null) {
            output.mo60156D(serialDesc, 0, C22180v2.f65818a, self.trustPurchaseToken);
        }
        if (output.mo60133u(serialDesc, 1) || self.challengeUrl != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.challengeUrl);
        }
        if (output.mo60133u(serialDesc, 2) || self.challengeType != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.challengeType);
        }
        if (!output.mo60133u(serialDesc, 3) && self.qrUrl == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.qrUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewSbpTokenParams)) {
            return false;
        }
        NewSbpTokenParams newSbpTokenParams = (NewSbpTokenParams) other;
        return Intrinsics.areEqual(this.trustPurchaseToken, newSbpTokenParams.trustPurchaseToken) && Intrinsics.areEqual(this.challengeUrl, newSbpTokenParams.challengeUrl) && Intrinsics.areEqual(this.challengeType, newSbpTokenParams.challengeType) && Intrinsics.areEqual(this.qrUrl, newSbpTokenParams.qrUrl);
    }

    public int hashCode() {
        String str = this.trustPurchaseToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.challengeUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.challengeType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.qrUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "NewSbpTokenParams(trustPurchaseToken=" + this.trustPurchaseToken + ", challengeUrl=" + this.challengeUrl + ", challengeType=" + this.challengeType + ", qrUrl=" + this.qrUrl + ")";
    }
}
