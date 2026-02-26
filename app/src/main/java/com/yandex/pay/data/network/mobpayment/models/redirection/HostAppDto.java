package com.yandex.pay.data.network.mobpayment.models.redirection;

import com.taobao.accs.common.Constants;
import java.util.List;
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
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002\u001f/BO\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010#\u001a\u0004\b$\u0010&R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010 \u0012\u0004\b*\u0010#\u001a\u0004\b)\u0010\u0018R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b-\u0010#\u001a\u0004\b+\u0010\u001aR \u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010,\u0012\u0004\b.\u0010#\u001a\u0004\b(\u0010\u001a¨\u00060"}, m57991d2 = {"Lcom/yandex/pay/data/network/mobpayment/models/redirection/HostAppDto;", "", "", "seen0", "", Constants.KEY_PACKAGE_NAME, "", "fingerprints", "redirectionStrategy", "minPaySdkVersion", "minAmSdkVersion", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;IILua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "g", "(Lcom/yandex/pay/data/network/mobpayment/models/redirection/HostAppDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "getPackageName$annotations", "()V", "b", "Ljava/util/List;", "()Ljava/util/List;", "getFingerprints$annotations", "c", "f", "getRedirectionStrategy$annotations", "d", "I", "getMinPaySdkVersion$annotations", "getMinAmSdkVersion$annotations", "Companion", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class HostAppDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final InterfaceC20417b[] f40935f = {null, new C22101f(C22180v2.f65818a), null, null, null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List fingerprints;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String redirectionStrategy;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int minPaySdkVersion;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int minAmSdkVersion;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/data/network/mobpayment/models/redirection/HostAppDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/data/network/mobpayment/models/redirection/HostAppDto;", "serializer", "()Lqa0/b;", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13720a.f40941a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.data.network.mobpayment.models.redirection.HostAppDto$a */
    public /* synthetic */ class C13720a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13720a f40941a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13720a c13720a = new C13720a();
            f40941a = c13720a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.data.network.mobpayment.models.redirection.HostAppDto", c13720a, 5);
            c22109g2.m70506o("package_name", false);
            c22109g2.m70506o("fingerprints", false);
            c22109g2.m70506o("strategy", false);
            c22109g2.m70506o("min_pay_sdk_version", false);
            c22109g2.m70506o("min_am_sdk_version", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HostAppDto deserialize(InterfaceC21831e decoder) {
            int iMo60356C;
            int iMo60356C2;
            int i11;
            String str;
            List list;
            String str2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = HostAppDto.f40935f;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                List list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], null);
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                list = list2;
                str = strMo60357D;
                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 4);
                str2 = strMo60357D2;
                i11 = 31;
            } else {
                String strMo60357D3 = null;
                List list3 = null;
                String strMo60357D4 = null;
                int iMo60356C3 = 0;
                int iMo60356C4 = 0;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        list3 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, interfaceC20417bArr[1], list3);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        iMo60356C3 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        iMo60356C4 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 4);
                        i12 |= 16;
                    }
                }
                iMo60356C = iMo60356C3;
                iMo60356C2 = iMo60356C4;
                i11 = i12;
                str = strMo60357D3;
                list = list3;
                str2 = strMo60357D4;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new HostAppDto(i11, str, list, str2, iMo60356C, iMo60356C2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, HostAppDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            HostAppDto.m48790g(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417b = HostAppDto.f40935f[1];
            C22180v2 c22180v2 = C22180v2.f65818a;
            C22178v0 c22178v0 = C22178v0.f65814a;
            return new InterfaceC20417b[]{c22180v2, interfaceC20417b, c22180v2, c22178v0, c22178v0};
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

    public /* synthetic */ HostAppDto(int i11, String str, List list, String str2, int i12, int i13, AbstractC22159q2 abstractC22159q2) {
        if (31 != (i11 & 31)) {
            AbstractC22084b2.m70440a(i11, 31, C13720a.f40941a.getDescriptor());
        }
        this.packageName = str;
        this.fingerprints = list;
        this.redirectionStrategy = str2;
        this.minPaySdkVersion = i12;
        this.minAmSdkVersion = i13;
    }

    /* renamed from: g */
    public static final /* synthetic */ void m48790g(HostAppDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40935f;
        output.mo69759s(serialDesc, 0, self.packageName);
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.fingerprints);
        output.mo69759s(serialDesc, 2, self.redirectionStrategy);
        output.mo69757m(serialDesc, 3, self.minPaySdkVersion);
        output.mo69757m(serialDesc, 4, self.minAmSdkVersion);
    }

    /* renamed from: b, reason: from getter */
    public final List getFingerprints() {
        return this.fingerprints;
    }

    /* renamed from: c, reason: from getter */
    public final int getMinAmSdkVersion() {
        return this.minAmSdkVersion;
    }

    /* renamed from: d, reason: from getter */
    public final int getMinPaySdkVersion() {
        return this.minPaySdkVersion;
    }

    /* renamed from: e, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HostAppDto)) {
            return false;
        }
        HostAppDto hostAppDto = (HostAppDto) other;
        return Intrinsics.areEqual(this.packageName, hostAppDto.packageName) && Intrinsics.areEqual(this.fingerprints, hostAppDto.fingerprints) && Intrinsics.areEqual(this.redirectionStrategy, hostAppDto.redirectionStrategy) && this.minPaySdkVersion == hostAppDto.minPaySdkVersion && this.minAmSdkVersion == hostAppDto.minAmSdkVersion;
    }

    /* renamed from: f, reason: from getter */
    public final String getRedirectionStrategy() {
        return this.redirectionStrategy;
    }

    public int hashCode() {
        return (((((((this.packageName.hashCode() * 31) + this.fingerprints.hashCode()) * 31) + this.redirectionStrategy.hashCode()) * 31) + this.minPaySdkVersion) * 31) + this.minAmSdkVersion;
    }

    public String toString() {
        return "HostAppDto(packageName=" + this.packageName + ", fingerprints=" + this.fingerprints + ", redirectionStrategy=" + this.redirectionStrategy + ", minPaySdkVersion=" + this.minPaySdkVersion + ", minAmSdkVersion=" + this.minAmSdkVersion + ")";
    }
}
