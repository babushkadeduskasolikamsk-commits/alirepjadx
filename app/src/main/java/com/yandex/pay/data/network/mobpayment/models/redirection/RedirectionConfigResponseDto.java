package com.yandex.pay.data.network.mobpayment.models.redirection;

import com.yandex.pay.data.network.mobpayment.models.redirection.FeatureFlagDto;
import com.yandex.pay.data.network.mobpayment.models.redirection.HostAppDto;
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
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002 /BO\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010!\u0012\u0004\b(\u0010%\u001a\u0004\b'\u0010#R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010)\u0012\u0004\b+\u0010%\u001a\u0004\b*\u0010\u001aR\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010,\u0012\u0004\b.\u0010%\u001a\u0004\b&\u0010-¨\u00060"}, m57991d2 = {"Lcom/yandex/pay/data/network/mobpayment/models/redirection/RedirectionConfigResponseDto;", "", "", "seen0", "", "Lcom/yandex/pay/data/network/mobpayment/models/redirection/FeatureFlagDto;", "features", "Lcom/yandex/pay/data/network/mobpayment/models/redirection/HostAppDto;", "hostApps", "", "merchantId", "", "chromeTabEnabled", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lcom/yandex/pay/data/network/mobpayment/models/redirection/RedirectionConfigResponseDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "getFeatures$annotations", "()V", "b", "d", "getHostApps$annotations", "Ljava/lang/String;", "getMerchantId", "getMerchantId$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getChromeTabEnabled$annotations", "Companion", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class RedirectionConfigResponseDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final InterfaceC20417b[] f40942e = {new C22101f(FeatureFlagDto.C13719a.f40934a), new C22101f(HostAppDto.C13720a.f40941a), null, null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List features;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List hostApps;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String merchantId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean chromeTabEnabled;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/data/network/mobpayment/models/redirection/RedirectionConfigResponseDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/data/network/mobpayment/models/redirection/RedirectionConfigResponseDto;", "serializer", "()Lqa0/b;", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13721a.f40947a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.data.network.mobpayment.models.redirection.RedirectionConfigResponseDto$a */
    public /* synthetic */ class C13721a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13721a f40947a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13721a c13721a = new C13721a();
            f40947a = c13721a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.data.network.mobpayment.models.redirection.RedirectionConfigResponseDto", c13721a, 4);
            c22109g2.m70506o("features", false);
            c22109g2.m70506o("host_apps", false);
            c22109g2.m70506o("merchant_id", false);
            c22109g2.m70506o("browser_enabled", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RedirectionConfigResponseDto deserialize(InterfaceC21831e decoder) {
            int i11;
            List list;
            List list2;
            String str;
            Boolean bool;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = RedirectionConfigResponseDto.f40942e;
            List list3 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                List list4 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                List list5 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], null);
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                list2 = list5;
                list = list4;
                bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22116i.f65724a, null);
                str = strMo60357D;
                i11 = 15;
            } else {
                List list6 = null;
                String strMo60357D2 = null;
                Boolean bool2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        list3 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], list3);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        list6 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], list6);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22116i.f65724a, bool2);
                        i12 |= 8;
                    }
                }
                i11 = i12;
                list = list3;
                list2 = list6;
                str = strMo60357D2;
                bool = bool2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new RedirectionConfigResponseDto(i11, list, list2, str, bool, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, RedirectionConfigResponseDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            RedirectionConfigResponseDto.m48799e(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = RedirectionConfigResponseDto.f40942e;
            return new InterfaceC20417b[]{interfaceC20417bArr[0], interfaceC20417bArr[1], C22180v2.f65818a, AbstractC20722a.m66310u(C22116i.f65724a)};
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

    public /* synthetic */ RedirectionConfigResponseDto(int i11, List list, List list2, String str, Boolean bool, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13721a.f40947a.getDescriptor());
        }
        this.features = list;
        this.hostApps = list2;
        this.merchantId = str;
        if ((i11 & 8) == 0) {
            this.chromeTabEnabled = null;
        } else {
            this.chromeTabEnabled = bool;
        }
    }

    /* renamed from: e */
    public static final /* synthetic */ void m48799e(RedirectionConfigResponseDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40942e;
        output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.features);
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.hostApps);
        output.mo69759s(serialDesc, 2, self.merchantId);
        if (!output.mo60133u(serialDesc, 3) && self.chromeTabEnabled == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, C22116i.f65724a, self.chromeTabEnabled);
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getChromeTabEnabled() {
        return this.chromeTabEnabled;
    }

    /* renamed from: c, reason: from getter */
    public final List getFeatures() {
        return this.features;
    }

    /* renamed from: d, reason: from getter */
    public final List getHostApps() {
        return this.hostApps;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedirectionConfigResponseDto)) {
            return false;
        }
        RedirectionConfigResponseDto redirectionConfigResponseDto = (RedirectionConfigResponseDto) other;
        return Intrinsics.areEqual(this.features, redirectionConfigResponseDto.features) && Intrinsics.areEqual(this.hostApps, redirectionConfigResponseDto.hostApps) && Intrinsics.areEqual(this.merchantId, redirectionConfigResponseDto.merchantId) && Intrinsics.areEqual(this.chromeTabEnabled, redirectionConfigResponseDto.chromeTabEnabled);
    }

    public int hashCode() {
        int iHashCode = ((((this.features.hashCode() * 31) + this.hostApps.hashCode()) * 31) + this.merchantId.hashCode()) * 31;
        Boolean bool = this.chromeTabEnabled;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "RedirectionConfigResponseDto(features=" + this.features + ", hostApps=" + this.hostApps + ", merchantId=" + this.merchantId + ", chromeTabEnabled=" + this.chromeTabEnabled + ")";
    }
}
