package ru.aliexpress.aer.module.aer.pdp.redesign.pojo;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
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
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"ru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams.$serializer", "Lua0/m0;", "Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;", "<init>", "()V", "Lta0/f;", "encoder", "value", "", "serialize", "(Lta0/f;Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;)V", "Lta0/e;", "decoder", "deserialize", "(Lta0/e;)Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;", "", "Lqa0/b;", "childSerializers", "()[Lqa0/b;", "Lsa0/f;", "descriptor", "Lsa0/f;", "getDescriptor", "()Lsa0/f;", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes6.dex */
public /* synthetic */ class PdpMixerViewModelRequestParams$$serializer implements InterfaceC22137m0 {

    @NotNull
    public static final PdpMixerViewModelRequestParams$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC21492f descriptor;

    static {
        PdpMixerViewModelRequestParams$$serializer pdpMixerViewModelRequestParams$$serializer = new PdpMixerViewModelRequestParams$$serializer();
        INSTANCE = pdpMixerViewModelRequestParams$$serializer;
        C22109g2 c22109g2 = new C22109g2("ru.aliexpress.aer.module.aer.pdp.redesign.pojo.PdpMixerViewModelRequestParams", pdpMixerViewModelRequestParams$$serializer, 16);
        c22109g2.m70506o("productId", false);
        c22109g2.m70506o("categoryJson", true);
        c22109g2.m70506o("originalUrl", true);
        c22109g2.m70506o("promotionId", true);
        c22109g2.m70506o("channel", true);
        c22109g2.m70506o("socialShareParamJson", true);
        c22109g2.m70506o("compareFields", true);
        c22109g2.m70506o("isTrafficSessionValid", true);
        c22109g2.m70506o("preselectLogisticsCompany", true);
        c22109g2.m70506o("preselectLogisticsGroup", true);
        c22109g2.m70506o("sourceType", true);
        c22109g2.m70506o("sourceId", true);
        c22109g2.m70506o("skuId", true);
        c22109g2.m70506o("allSkuIds", true);
        c22109g2.m70506o("isLocal", true);
        c22109g2.m70506o("contentType", true);
        descriptor = c22109g2;
    }

    private PdpMixerViewModelRequestParams$$serializer() {
    }

    @Override // ua0.InterfaceC22137m0
    @NotNull
    public final InterfaceC20417b[] childSerializers() {
        C22180v2 c22180v2 = C22180v2.f65818a;
        return new InterfaceC20417b[]{c22180v2, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(C22116i.f65724a), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    @NotNull
    public final InterfaceC21492f getDescriptor() {
        return descriptor;
    }

    @Override // ua0.InterfaceC22137m0
    @NotNull
    public InterfaceC20417b[] typeParametersSerializers() {
        return InterfaceC22137m0.a.m70582a(this);
    }

    @Override // qa0.InterfaceC20416a
    @NotNull
    public final PdpMixerViewModelRequestParams deserialize(@NotNull InterfaceC21831e decoder) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Boolean bool;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        int i11;
        String str15;
        String str16;
        String str17;
        String str18;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f interfaceC21492f = descriptor;
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
        String str19 = null;
        if (interfaceC21829cMo60071b.mo60364n()) {
            String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
            C22180v2 c22180v2 = C22180v2.f65818a;
            String str20 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
            String str21 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
            String str22 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22180v2, null);
            String str23 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22180v2, null);
            String str24 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, c22180v2, null);
            String str25 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22180v2, null);
            Boolean bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, C22116i.f65724a, null);
            String str26 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, c22180v2, null);
            String str27 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, c22180v2, null);
            String str28 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, c22180v2, null);
            String str29 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 11, c22180v2, null);
            String str30 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 12, c22180v2, null);
            String str31 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 13, c22180v2, null);
            String str32 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 14, c22180v2, null);
            str2 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 15, c22180v2, null);
            str12 = str21;
            str = str20;
            bool = bool2;
            str10 = str28;
            str7 = str27;
            str8 = str26;
            str11 = str25;
            str9 = str24;
            str13 = str22;
            str6 = str29;
            str14 = str23;
            str4 = str32;
            str3 = str31;
            str5 = str30;
            str15 = strMo60357D;
            i11 = 65535;
        } else {
            String str33 = null;
            String str34 = null;
            String str35 = null;
            String str36 = null;
            String str37 = null;
            String str38 = null;
            String str39 = null;
            String str40 = null;
            Boolean bool3 = null;
            String str41 = null;
            String str42 = null;
            String str43 = null;
            String strMo60357D2 = null;
            String str44 = null;
            String str45 = null;
            int i12 = 0;
            boolean z11 = true;
            while (z11) {
                String str46 = str34;
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                switch (iMo60093w) {
                    case -1:
                        str34 = str46;
                        str33 = str33;
                        i12 = i12;
                        z11 = false;
                    case 0:
                        str17 = str33;
                        str18 = str46;
                        strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                        str34 = str18;
                        str33 = str17;
                    case 1:
                        str17 = str33;
                        str18 = str46;
                        str44 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str44);
                        i12 |= 2;
                        str45 = str45;
                        str34 = str18;
                        str33 = str17;
                    case 2:
                        str17 = str33;
                        str18 = str46;
                        str45 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str45);
                        i12 |= 4;
                        str34 = str18;
                        str33 = str17;
                    case 3:
                        str17 = str33;
                        str34 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str46);
                        i12 |= 8;
                        str33 = str17;
                    case 4:
                        str33 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22180v2.f65818a, str33);
                        i12 |= 16;
                        str34 = str46;
                    case 5:
                        str16 = str33;
                        str41 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, str41);
                        i12 |= 32;
                        str34 = str46;
                        str33 = str16;
                    case 6:
                        str16 = str33;
                        str43 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, C22180v2.f65818a, str43);
                        i12 |= 64;
                        str34 = str46;
                        str33 = str16;
                    case 7:
                        str16 = str33;
                        bool3 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, C22116i.f65724a, bool3);
                        i12 |= 128;
                        str34 = str46;
                        str33 = str16;
                    case 8:
                        str16 = str33;
                        str40 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, C22180v2.f65818a, str40);
                        i12 |= 256;
                        str34 = str46;
                        str33 = str16;
                    case 9:
                        str16 = str33;
                        str39 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, C22180v2.f65818a, str39);
                        i12 |= 512;
                        str34 = str46;
                        str33 = str16;
                    case 10:
                        str16 = str33;
                        str42 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, C22180v2.f65818a, str42);
                        i12 |= 1024;
                        str34 = str46;
                        str33 = str16;
                    case 11:
                        str16 = str33;
                        str38 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 11, C22180v2.f65818a, str38);
                        i12 |= 2048;
                        str34 = str46;
                        str33 = str16;
                    case 12:
                        str16 = str33;
                        str37 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 12, C22180v2.f65818a, str37);
                        i12 |= 4096;
                        str34 = str46;
                        str33 = str16;
                    case 13:
                        str16 = str33;
                        str19 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 13, C22180v2.f65818a, str19);
                        i12 |= 8192;
                        str34 = str46;
                        str33 = str16;
                    case 14:
                        str16 = str33;
                        str36 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 14, C22180v2.f65818a, str36);
                        i12 |= 16384;
                        str34 = str46;
                        str33 = str16;
                    case 15:
                        str16 = str33;
                        str35 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 15, C22180v2.f65818a, str35);
                        i12 |= 32768;
                        str34 = str46;
                        str33 = str16;
                    default:
                        throw new UnknownFieldException(iMo60093w);
                }
            }
            str = str44;
            str2 = str35;
            str3 = str19;
            str4 = str36;
            str5 = str37;
            str6 = str38;
            str7 = str39;
            str8 = str40;
            bool = bool3;
            str9 = str41;
            str10 = str42;
            str11 = str43;
            str12 = str45;
            str13 = str34;
            str14 = str33;
            i11 = i12;
            str15 = strMo60357D2;
        }
        interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
        return new PdpMixerViewModelRequestParams(i11, str15, str, str12, str13, str14, str9, str11, bool, str8, str7, str10, str6, str5, str3, str4, str2, (AbstractC22159q2) null);
    }

    @Override // qa0.InterfaceC20427l
    public final void serialize(@NotNull InterfaceC21832f encoder, @NotNull PdpMixerViewModelRequestParams value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC21492f interfaceC21492f = descriptor;
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
        PdpMixerViewModelRequestParams.write$Self$module_aer_pdp_redesign_release(value, interfaceC21830dMo60114b, interfaceC21492f);
        interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
    }
}
