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

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0002\u00152BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0018R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001f\u0012\u0004\b%\u0010\"\u001a\u0004\b$\u0010\u0018R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001f\u0012\u0004\b(\u0010\"\u001a\u0004\b'\u0010\u0018R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010\u001f\u0012\u0004\b+\u0010\"\u001a\u0004\b*\u0010\u0018R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010\u001f\u0012\u0004\b.\u0010\"\u001a\u0004\b-\u0010\u0018R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010\u001f\u0012\u0004\b1\u0010\"\u001a\u0004\b0\u0010\u0018¨\u00063"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/SbpTokenDto;", "", "", "seen0", "", "id", "name", "memberId", "memberName", "memberNameRus", "issuerBank", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/SbpTokenDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "b", "getName", "getName$annotations", "c", "getMemberId", "getMemberId$annotations", "d", "getMemberName", "getMemberName$annotations", "e", "getMemberNameRus", "getMemberNameRus$annotations", "f", "getIssuerBank", "getIssuerBank$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class SbpTokenDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String memberId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String memberName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String memberNameRus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String issuerBank;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/SbpTokenDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/SbpTokenDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13592a.f40430a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.SbpTokenDto$a */
    public /* synthetic */ class C13592a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13592a f40430a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13592a c13592a = new C13592a();
            f40430a = c13592a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.SbpTokenDto", c13592a, 6);
            c22109g2.m70506o("id", false);
            c22109g2.m70506o("name", false);
            c22109g2.m70506o("member_id", false);
            c22109g2.m70506o("member_name", false);
            c22109g2.m70506o("member_name_rus", false);
            c22109g2.m70506o("issuer_bank", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SbpTokenDto deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            String strMo60357D2;
            String str;
            String str2;
            String str3;
            String str4;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                String strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                String strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                str = strMo60357D5;
                str2 = strMo60357D6;
                str3 = strMo60357D4;
                str4 = strMo60357D3;
                i11 = 63;
            } else {
                strMo60357D = null;
                String strMo60357D7 = null;
                String strMo60357D8 = null;
                String strMo60357D9 = null;
                String strMo60357D10 = null;
                String strMo60357D11 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                            continue;
                        case 0:
                            strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                            i12 |= 1;
                            continue;
                        case 1:
                            strMo60357D11 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                            i12 |= 2;
                            break;
                        case 2:
                            strMo60357D10 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                            i12 |= 4;
                            break;
                        case 3:
                            strMo60357D8 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                            i12 |= 8;
                            break;
                        case 4:
                            strMo60357D9 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                            i12 |= 16;
                            break;
                        case 5:
                            strMo60357D7 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                            i12 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                strMo60357D2 = strMo60357D7;
                str = strMo60357D8;
                str2 = strMo60357D9;
                str3 = strMo60357D10;
                str4 = strMo60357D11;
                i11 = i12;
            }
            String str5 = strMo60357D;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new SbpTokenDto(i11, str5, str4, str3, str, str2, strMo60357D2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, SbpTokenDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            SbpTokenDto.m48244a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, c22180v2, c22180v2, c22180v2};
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

    public /* synthetic */ SbpTokenDto(int i11, String str, String str2, String str3, String str4, String str5, String str6, AbstractC22159q2 abstractC22159q2) {
        if (63 != (i11 & 63)) {
            AbstractC22084b2.m70440a(i11, 63, C13592a.f40430a.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.memberId = str3;
        this.memberName = str4;
        this.memberNameRus = str5;
        this.issuerBank = str6;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48244a(SbpTokenDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.id);
        output.mo69759s(serialDesc, 1, self.name);
        output.mo69759s(serialDesc, 2, self.memberId);
        output.mo69759s(serialDesc, 3, self.memberName);
        output.mo69759s(serialDesc, 4, self.memberNameRus);
        output.mo69759s(serialDesc, 5, self.issuerBank);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SbpTokenDto)) {
            return false;
        }
        SbpTokenDto sbpTokenDto = (SbpTokenDto) other;
        return Intrinsics.areEqual(this.id, sbpTokenDto.id) && Intrinsics.areEqual(this.name, sbpTokenDto.name) && Intrinsics.areEqual(this.memberId, sbpTokenDto.memberId) && Intrinsics.areEqual(this.memberName, sbpTokenDto.memberName) && Intrinsics.areEqual(this.memberNameRus, sbpTokenDto.memberNameRus) && Intrinsics.areEqual(this.issuerBank, sbpTokenDto.issuerBank);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.memberId.hashCode()) * 31) + this.memberName.hashCode()) * 31) + this.memberNameRus.hashCode()) * 31) + this.issuerBank.hashCode();
    }

    public String toString() {
        return "SbpTokenDto(id=" + this.id + ", name=" + this.name + ", memberId=" + this.memberId + ", memberName=" + this.memberName + ", memberNameRus=" + this.memberNameRus + ", issuerBank=" + this.issuerBank + ")";
    }
}
