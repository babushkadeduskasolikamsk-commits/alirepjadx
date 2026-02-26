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
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002\u0013'BA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u0012\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u0012\u0004\b!\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u0012\u0004\b#\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b$\u0010%\u0012\u0004\b&\u0010\u001f¨\u0006("}, m57991d2 = {"Lcom/yandex/pay/core/network/models/NewCardBindingRequestDto;", "", "", "seen0", "", "cardDataEncrypted", "hashAlgorithm", "serviceToken", "regionId", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/NewCardBindingRequestDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardDataEncrypted$annotations", "()V", "b", "getHashAlgorithm$annotations", "c", "getServiceToken$annotations", "d", "I", "getRegionId$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class NewCardBindingRequestDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String cardDataEncrypted;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String hashAlgorithm;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String serviceToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int regionId;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/NewCardBindingRequestDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/NewCardBindingRequestDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13577a.f40364a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.NewCardBindingRequestDto$a */
    public /* synthetic */ class C13577a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13577a f40364a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13577a c13577a = new C13577a();
            f40364a = c13577a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.NewCardBindingRequestDto", c13577a, 4);
            c22109g2.m70506o("card_data_encrypted", false);
            c22109g2.m70506o("hash_algo", false);
            c22109g2.m70506o("service_token", false);
            c22109g2.m70506o("region_id", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NewCardBindingRequestDto deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            int iMo60356C;
            String str;
            String str2;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                str = strMo60357D3;
                str2 = strMo60357D2;
                i11 = 15;
            } else {
                strMo60357D = null;
                String strMo60357D4 = null;
                String strMo60357D5 = null;
                int iMo60356C2 = 0;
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
                        strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                        i12 |= 8;
                    }
                }
                iMo60356C = iMo60356C2;
                str = strMo60357D4;
                str2 = strMo60357D5;
                i11 = i12;
            }
            String str3 = strMo60357D;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new NewCardBindingRequestDto(i11, str3, str2, str, iMo60356C, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, NewCardBindingRequestDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            NewCardBindingRequestDto.m48195a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, C22178v0.f65814a};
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

    public /* synthetic */ NewCardBindingRequestDto(int i11, String str, String str2, String str3, int i12, AbstractC22159q2 abstractC22159q2) {
        if (15 != (i11 & 15)) {
            AbstractC22084b2.m70440a(i11, 15, C13577a.f40364a.getDescriptor());
        }
        this.cardDataEncrypted = str;
        this.hashAlgorithm = str2;
        this.serviceToken = str3;
        this.regionId = i12;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48195a(NewCardBindingRequestDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.cardDataEncrypted);
        output.mo69759s(serialDesc, 1, self.hashAlgorithm);
        output.mo69759s(serialDesc, 2, self.serviceToken);
        output.mo69757m(serialDesc, 3, self.regionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewCardBindingRequestDto)) {
            return false;
        }
        NewCardBindingRequestDto newCardBindingRequestDto = (NewCardBindingRequestDto) other;
        return Intrinsics.areEqual(this.cardDataEncrypted, newCardBindingRequestDto.cardDataEncrypted) && Intrinsics.areEqual(this.hashAlgorithm, newCardBindingRequestDto.hashAlgorithm) && Intrinsics.areEqual(this.serviceToken, newCardBindingRequestDto.serviceToken) && this.regionId == newCardBindingRequestDto.regionId;
    }

    public int hashCode() {
        return (((((this.cardDataEncrypted.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.serviceToken.hashCode()) * 31) + this.regionId;
    }

    public String toString() {
        return "NewCardBindingRequestDto(cardDataEncrypted=" + this.cardDataEncrypted + ", hashAlgorithm=" + this.hashAlgorithm + ", serviceToken=" + this.serviceToken + ", regionId=" + this.regionId + ")";
    }
}
