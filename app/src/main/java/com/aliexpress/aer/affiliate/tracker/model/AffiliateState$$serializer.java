package com.aliexpress.aer.affiliate.tracker.model;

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

@Metadata(m57990d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"com/aliexpress/aer/affiliate/tracker/model/AffiliateState.$serializer", "Lua0/m0;", "Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState;", "<init>", "()V", "Lta0/f;", "encoder", "value", "", "serialize", "(Lta0/f;Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState;)V", "Lta0/e;", "decoder", "deserialize", "(Lta0/e;)Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState;", "", "Lqa0/b;", "childSerializers", "()[Lqa0/b;", "Lsa0/f;", "descriptor", "Lsa0/f;", "getDescriptor", "()Lsa0/f;", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes4.dex */
public /* synthetic */ class AffiliateState$$serializer implements InterfaceC22137m0 {

    @NotNull
    public static final AffiliateState$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC21492f descriptor;

    static {
        AffiliateState$$serializer affiliateState$$serializer = new AffiliateState$$serializer();
        INSTANCE = affiliateState$$serializer;
        C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.affiliate.tracker.model.AffiliateState", affiliateState$$serializer, 4);
        c22109g2.m70506o("legacyAffiliateParameter", false);
        c22109g2.m70506o("trackPageView", true);
        c22109g2.m70506o("trackRecommendation", true);
        c22109g2.m70506o("passThroughParams", true);
        descriptor = c22109g2;
    }

    private AffiliateState$$serializer() {
    }

    @Override // ua0.InterfaceC22137m0
    @NotNull
    public final InterfaceC20417b[] childSerializers() {
        C22180v2 c22180v2 = C22180v2.f65818a;
        InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(c22180v2);
        C22116i c22116i = C22116i.f65724a;
        return new InterfaceC20417b[]{c22180v2, c22116i, c22116i, interfaceC20417bM66310u};
    }

    @Override // qa0.InterfaceC20416a
    @NotNull
    public final AffiliateState deserialize(@NotNull InterfaceC21831e decoder) {
        boolean z11;
        boolean z12;
        int i11;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f interfaceC21492f = descriptor;
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
        if (interfaceC21829cMo60071b.mo60364n()) {
            String strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
            boolean zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 1);
            boolean zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 2);
            str = strMo60357D;
            str2 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, null);
            z11 = zMo60361f2;
            z12 = zMo60361f;
            i11 = 15;
        } else {
            String strMo60357D2 = null;
            String str3 = null;
            boolean zMo60361f3 = false;
            boolean zMo60361f4 = false;
            int i12 = 0;
            boolean z13 = true;
            while (z13) {
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                if (iMo60093w == -1) {
                    z13 = false;
                } else if (iMo60093w == 0) {
                    strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                    i12 |= 1;
                } else if (iMo60093w == 1) {
                    zMo60361f4 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 1);
                    i12 |= 2;
                } else if (iMo60093w == 2) {
                    zMo60361f3 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 2);
                    i12 |= 4;
                } else {
                    if (iMo60093w != 3) {
                        throw new UnknownFieldException(iMo60093w);
                    }
                    str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str3);
                    i12 |= 8;
                }
            }
            z11 = zMo60361f3;
            z12 = zMo60361f4;
            i11 = i12;
            str = strMo60357D2;
            str2 = str3;
        }
        interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
        return new AffiliateState(i11, str, z12, z11, str2, (AbstractC22159q2) null);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    @NotNull
    public final InterfaceC21492f getDescriptor() {
        return descriptor;
    }

    @Override // qa0.InterfaceC20427l
    public final void serialize(@NotNull InterfaceC21832f encoder, @NotNull AffiliateState value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC21492f interfaceC21492f = descriptor;
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
        AffiliateState.write$Self$module_affiliate_tracker_release(value, interfaceC21830dMo60114b, interfaceC21492f);
        interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
    }

    @Override // ua0.InterfaceC22137m0
    @NotNull
    public InterfaceC20417b[] typeParametersSerializers() {
        return InterfaceC22137m0.a.m70582a(this);
    }
}
