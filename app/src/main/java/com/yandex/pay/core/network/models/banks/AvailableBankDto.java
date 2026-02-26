package com.yandex.pay.core.network.models.banks;

import androidx.paging.AbstractC2394o;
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

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b)\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002\u0019@Bs\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001cR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b)\u0010%\u001a\u0004\b\u0007\u0010(R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010\"\u0012\u0004\b,\u0010%\u001a\u0004\b+\u0010\u001cR \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010\"\u0012\u0004\b/\u0010%\u001a\u0004\b.\u0010\u001cR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u0010\"\u0012\u0004\b2\u0010%\u001a\u0004\b1\u0010\u001cR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010\"\u0012\u0004\b5\u0010%\u001a\u0004\b4\u0010\u001cR\"\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u0010\"\u0012\u0004\b8\u0010%\u001a\u0004\b7\u0010\u001cR\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010\"\u0012\u0004\b;\u0010%\u001a\u0004\b:\u0010\u001cR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b?\u0010%\u001a\u0004\b\u000e\u0010>¨\u0006A"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/banks/AvailableBankDto;", "", "", "seen0", "", "memberId", "", "isTokenSubscribeSupported", "memberName", "memberNameRus", "issuerBank", "bankScheme", "bankPackageName", "webClientUrl", "isWebClientActive", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/banks/AvailableBankDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMemberId", "getMemberId$annotations", "()V", "b", "Z", "()Z", "isTokenSubscribeSupported$annotations", "c", "getMemberName", "getMemberName$annotations", "d", "getMemberNameRus", "getMemberNameRus$annotations", "e", "getIssuerBank", "getIssuerBank$annotations", "f", "getBankScheme", "getBankScheme$annotations", "g", "getBankPackageName", "getBankPackageName$annotations", "h", "getWebClientUrl", "getWebClientUrl$annotations", "i", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isWebClientActive$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class AvailableBankDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String memberId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isTokenSubscribeSupported;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String memberName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String memberNameRus;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String issuerBank;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String bankScheme;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String bankPackageName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String webClientUrl;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean isWebClientActive;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/banks/AvailableBankDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/banks/AvailableBankDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13616a.f40540a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.banks.AvailableBankDto$a */
    public /* synthetic */ class C13616a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13616a f40540a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13616a c13616a = new C13616a();
            f40540a = c13616a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.banks.AvailableBankDto", c13616a, 9);
            c22109g2.m70506o("member_id", false);
            c22109g2.m70506o("is_sbscr_supported", false);
            c22109g2.m70506o("member_name", false);
            c22109g2.m70506o("member_name_rus", false);
            c22109g2.m70506o("issuer_bank", false);
            c22109g2.m70506o("schema", true);
            c22109g2.m70506o("package_name", true);
            c22109g2.m70506o("web_client_url", true);
            c22109g2.m70506o("is_web_client_active", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AvailableBankDto deserialize(InterfaceC21831e decoder) {
            boolean z11;
            Boolean bool;
            String str;
            String str2;
            String str3;
            int i11;
            String str4;
            String str5;
            String str6;
            String str7;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                boolean zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 1);
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, c22180v2, null);
                String str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22180v2, null);
                str4 = strMo60357D;
                str = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, c22180v2, null);
                str2 = str9;
                str3 = str8;
                str6 = strMo60357D3;
                bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, C22116i.f65724a, null);
                str7 = strMo60357D4;
                str5 = strMo60357D2;
                z11 = zMo60361f;
                i11 = 511;
            } else {
                Boolean bool2 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                String strMo60357D7 = null;
                String strMo60357D8 = null;
                boolean zMo60361f2 = false;
                int i12 = 0;
                boolean z12 = true;
                while (z12) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z12 = false;
                            break;
                        case 0:
                            i12 |= 1;
                            strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                            continue;
                        case 1:
                            i12 |= 2;
                            zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 1);
                            continue;
                        case 2:
                            i12 |= 4;
                            strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                            continue;
                        case 3:
                            i12 |= 8;
                            strMo60357D7 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                            continue;
                        case 4:
                            strMo60357D8 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                            i12 |= 16;
                            continue;
                        case 5:
                            str12 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, str12);
                            i12 |= 32;
                            break;
                        case 6:
                            str11 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, C22180v2.f65818a, str11);
                            i12 |= 64;
                            break;
                        case 7:
                            str10 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, C22180v2.f65818a, str10);
                            i12 |= 128;
                            break;
                        case 8:
                            bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, C22116i.f65724a, bool2);
                            i12 |= 256;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                z11 = zMo60361f2;
                bool = bool2;
                str = str10;
                str2 = str11;
                str3 = str12;
                i11 = i12;
                str4 = strMo60357D5;
                str5 = strMo60357D6;
                str6 = strMo60357D7;
                str7 = strMo60357D8;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new AvailableBankDto(i11, str4, z11, str5, str6, str7, str3, str2, str, bool, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, AvailableBankDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            AvailableBankDto.m48334a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            C22116i c22116i = C22116i.f65724a;
            return new InterfaceC20417b[]{c22180v2, c22116i, c22180v2, c22180v2, c22180v2, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22116i)};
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

    public /* synthetic */ AvailableBankDto(int i11, String str, boolean z11, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, AbstractC22159q2 abstractC22159q2) {
        if (31 != (i11 & 31)) {
            AbstractC22084b2.m70440a(i11, 31, C13616a.f40540a.getDescriptor());
        }
        this.memberId = str;
        this.isTokenSubscribeSupported = z11;
        this.memberName = str2;
        this.memberNameRus = str3;
        this.issuerBank = str4;
        if ((i11 & 32) == 0) {
            this.bankScheme = null;
        } else {
            this.bankScheme = str5;
        }
        if ((i11 & 64) == 0) {
            this.bankPackageName = null;
        } else {
            this.bankPackageName = str6;
        }
        if ((i11 & 128) == 0) {
            this.webClientUrl = null;
        } else {
            this.webClientUrl = str7;
        }
        if ((i11 & 256) == 0) {
            this.isWebClientActive = Boolean.FALSE;
        } else {
            this.isWebClientActive = bool;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48334a(AvailableBankDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.memberId);
        output.mo69749C(serialDesc, 1, self.isTokenSubscribeSupported);
        output.mo69759s(serialDesc, 2, self.memberName);
        output.mo69759s(serialDesc, 3, self.memberNameRus);
        output.mo69759s(serialDesc, 4, self.issuerBank);
        if (output.mo60133u(serialDesc, 5) || self.bankScheme != null) {
            output.mo60156D(serialDesc, 5, C22180v2.f65818a, self.bankScheme);
        }
        if (output.mo60133u(serialDesc, 6) || self.bankPackageName != null) {
            output.mo60156D(serialDesc, 6, C22180v2.f65818a, self.bankPackageName);
        }
        if (output.mo60133u(serialDesc, 7) || self.webClientUrl != null) {
            output.mo60156D(serialDesc, 7, C22180v2.f65818a, self.webClientUrl);
        }
        if (!output.mo60133u(serialDesc, 8) && Intrinsics.areEqual(self.isWebClientActive, Boolean.FALSE)) {
            return;
        }
        output.mo60156D(serialDesc, 8, C22116i.f65724a, self.isWebClientActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableBankDto)) {
            return false;
        }
        AvailableBankDto availableBankDto = (AvailableBankDto) other;
        return Intrinsics.areEqual(this.memberId, availableBankDto.memberId) && this.isTokenSubscribeSupported == availableBankDto.isTokenSubscribeSupported && Intrinsics.areEqual(this.memberName, availableBankDto.memberName) && Intrinsics.areEqual(this.memberNameRus, availableBankDto.memberNameRus) && Intrinsics.areEqual(this.issuerBank, availableBankDto.issuerBank) && Intrinsics.areEqual(this.bankScheme, availableBankDto.bankScheme) && Intrinsics.areEqual(this.bankPackageName, availableBankDto.bankPackageName) && Intrinsics.areEqual(this.webClientUrl, availableBankDto.webClientUrl) && Intrinsics.areEqual(this.isWebClientActive, availableBankDto.isWebClientActive);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.memberId.hashCode() * 31) + AbstractC2394o.m11299a(this.isTokenSubscribeSupported)) * 31) + this.memberName.hashCode()) * 31) + this.memberNameRus.hashCode()) * 31) + this.issuerBank.hashCode()) * 31;
        String str = this.bankScheme;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bankPackageName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.webClientUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isWebClientActive;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "AvailableBankDto(memberId=" + this.memberId + ", isTokenSubscribeSupported=" + this.isTokenSubscribeSupported + ", memberName=" + this.memberName + ", memberNameRus=" + this.memberNameRus + ", issuerBank=" + this.issuerBank + ", bankScheme=" + this.bankScheme + ", bankPackageName=" + this.bankPackageName + ", webClientUrl=" + this.webClientUrl + ", isWebClientActive=" + this.isWebClientActive + ")";
    }
}
