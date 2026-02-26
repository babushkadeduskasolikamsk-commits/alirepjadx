package com.yandex.pay.core.network.models;

import androidx.paging.AbstractC2394o;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.KotlinVersion;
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
import ua0.C22116i;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 42\u00020\u0001:\u0002\u00184B]\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0018\u0010!\u0012\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b$\u0010!\u0012\u0004\b%\u0010#R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b&\u0010!\u0012\u0004\b'\u0010#R\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b(\u0010!\u0012\u0004\b)\u0010#R\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b*\u0010!\u0012\u0004\b+\u0010#R\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b,\u0010!\u0012\u0004\b-\u0010#R\u001a\u0010\u000b\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b.\u0010/\u0012\u0004\b0\u0010#R\u001a\u0010\r\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b1\u00102\u0012\u0004\b3\u0010#¨\u00065"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/BrowserDataDto;", "", "", "seen0", "screenWidth", "screenHeight", "windowWidth", "windowHeight", "timezone", "screenColorDepth", "", "language", "", "javaEnabled", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(IIIIIIILjava/lang/String;ZLua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/BrowserDataDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getScreenWidth$annotations", "()V", "b", "getScreenHeight$annotations", "c", "getWindowWidth$annotations", "d", "getWindowHeight$annotations", "e", "getTimezone$annotations", "f", "getScreenColorDepth$annotations", "g", "Ljava/lang/String;", "getLanguage$annotations", "h", "Z", "getJavaEnabled$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class BrowserDataDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int screenWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int screenHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int windowWidth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int windowHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int timezone;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int screenColorDepth;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String language;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean javaEnabled;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/BrowserDataDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/BrowserDataDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13543a.f40222a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.BrowserDataDto$a */
    public /* synthetic */ class C13543a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13543a f40222a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13543a c13543a = new C13543a();
            f40222a = c13543a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.BrowserDataDto", c13543a, 8);
            c22109g2.m70506o(CommonUrlParts.SCREEN_WIDTH, false);
            c22109g2.m70506o(CommonUrlParts.SCREEN_HEIGHT, false);
            c22109g2.m70506o("window_width", false);
            c22109g2.m70506o("window_height", false);
            c22109g2.m70506o("timezone", false);
            c22109g2.m70506o("screen_color_depth", false);
            c22109g2.m70506o("language", false);
            c22109g2.m70506o("java_enabled", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BrowserDataDto deserialize(InterfaceC21831e decoder) {
            int iMo60356C;
            int i11;
            boolean zMo60361f;
            String str;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            int i17 = 0;
            if (interfaceC21829cMo60071b.mo60364n()) {
                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                int iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                int iMo60356C3 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                int iMo60356C4 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                int iMo60356C5 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 4);
                int iMo60356C6 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 5);
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 6);
                zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 7);
                str = strMo60357D;
                i12 = iMo60356C6;
                i13 = iMo60356C4;
                i14 = iMo60356C5;
                i15 = iMo60356C3;
                i16 = iMo60356C2;
                i11 = KotlinVersion.MAX_COMPONENT_VALUE;
            } else {
                String strMo60357D2 = null;
                iMo60356C = 0;
                boolean zMo60361f2 = false;
                int iMo60356C7 = 0;
                int iMo60356C8 = 0;
                int iMo60356C9 = 0;
                int iMo60356C10 = 0;
                int iMo60356C11 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                            break;
                        case 0:
                            i17 |= 1;
                            iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                            continue;
                        case 1:
                            iMo60356C11 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                            i17 |= 2;
                            continue;
                        case 2:
                            iMo60356C10 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                            i17 |= 4;
                            break;
                        case 3:
                            iMo60356C8 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                            i17 |= 8;
                            break;
                        case 4:
                            iMo60356C9 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 4);
                            i17 |= 16;
                            break;
                        case 5:
                            iMo60356C7 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 5);
                            i17 |= 32;
                            break;
                        case 6:
                            strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 6);
                            i17 |= 64;
                            break;
                        case 7:
                            zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 7);
                            i17 |= 128;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i17;
                zMo60361f = zMo60361f2;
                str = strMo60357D2;
                i12 = iMo60356C7;
                i13 = iMo60356C8;
                i14 = iMo60356C9;
                i15 = iMo60356C10;
                i16 = iMo60356C11;
            }
            int i18 = iMo60356C;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new BrowserDataDto(i11, i18, i16, i15, i13, i14, i12, str, zMo60361f, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, BrowserDataDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            BrowserDataDto.m48075a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22178v0 c22178v0 = C22178v0.f65814a;
            return new InterfaceC20417b[]{c22178v0, c22178v0, c22178v0, c22178v0, c22178v0, c22178v0, C22180v2.f65818a, C22116i.f65724a};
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

    public /* synthetic */ BrowserDataDto(int i11, int i12, int i13, int i14, int i15, int i16, int i17, String str, boolean z11, AbstractC22159q2 abstractC22159q2) {
        if (255 != (i11 & KotlinVersion.MAX_COMPONENT_VALUE)) {
            AbstractC22084b2.m70440a(i11, KotlinVersion.MAX_COMPONENT_VALUE, C13543a.f40222a.getDescriptor());
        }
        this.screenWidth = i12;
        this.screenHeight = i13;
        this.windowWidth = i14;
        this.windowHeight = i15;
        this.timezone = i16;
        this.screenColorDepth = i17;
        this.language = str;
        this.javaEnabled = z11;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48075a(BrowserDataDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69757m(serialDesc, 0, self.screenWidth);
        output.mo69757m(serialDesc, 1, self.screenHeight);
        output.mo69757m(serialDesc, 2, self.windowWidth);
        output.mo69757m(serialDesc, 3, self.windowHeight);
        output.mo69757m(serialDesc, 4, self.timezone);
        output.mo69757m(serialDesc, 5, self.screenColorDepth);
        output.mo69759s(serialDesc, 6, self.language);
        output.mo69749C(serialDesc, 7, self.javaEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserDataDto)) {
            return false;
        }
        BrowserDataDto browserDataDto = (BrowserDataDto) other;
        return this.screenWidth == browserDataDto.screenWidth && this.screenHeight == browserDataDto.screenHeight && this.windowWidth == browserDataDto.windowWidth && this.windowHeight == browserDataDto.windowHeight && this.timezone == browserDataDto.timezone && this.screenColorDepth == browserDataDto.screenColorDepth && Intrinsics.areEqual(this.language, browserDataDto.language) && this.javaEnabled == browserDataDto.javaEnabled;
    }

    public int hashCode() {
        return (((((((((((((this.screenWidth * 31) + this.screenHeight) * 31) + this.windowWidth) * 31) + this.windowHeight) * 31) + this.timezone) * 31) + this.screenColorDepth) * 31) + this.language.hashCode()) * 31) + AbstractC2394o.m11299a(this.javaEnabled);
    }

    public String toString() {
        return "BrowserDataDto(screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", windowWidth=" + this.windowWidth + ", windowHeight=" + this.windowHeight + ", timezone=" + this.timezone + ", screenColorDepth=" + this.screenColorDepth + ", language=" + this.language + ", javaEnabled=" + this.javaEnabled + ")";
    }
}
