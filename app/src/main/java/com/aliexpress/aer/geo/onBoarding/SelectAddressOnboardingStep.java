package com.aliexpress.aer.geo.onBoarding;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.aer.geo.repository.InterfaceC5500b;
import com.aliexpress.framework.manager.shipTo.Coordinates;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import hr.InterfaceC15195a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18514w;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340jr.C17534b;
import p465ol.AbstractC19824d;
import p780yg.AbstractC23211a;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22082b0;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;
import va0.AbstractC22443a;

/* loaded from: classes4.dex */
public final class SelectAddressOnboardingStep extends AbstractC19824d implements InterfaceC8163a {

    /* renamed from: j */
    public static final C5495a f18844j = new C5495a(null);

    /* renamed from: d */
    public final InterfaceC5141d f18845d;

    /* renamed from: e */
    public final InterfaceC5500b f18846e;

    /* renamed from: f */
    public final C17534b f18847f;

    /* renamed from: g */
    public final Lazy f18848g;

    /* renamed from: h */
    public final InterfaceC18514w f18849h;

    /* renamed from: i */
    public final ShipTo f18850i;

    @Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0083\b\u0018\u0000 .2\u00020\u0001:\u0003/\u0015.B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010#\u001a\u0004\b&\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010%\u0012\u0004\b*\u0010#\u001a\u0004\b)\u0010\u0018R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010%\u0012\u0004\b-\u0010#\u001a\u0004\b,\u0010\u0018¨\u00060"}, m57991d2 = {"Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams;", "", "Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;", "coordinates", "", "address", AddressConverterKt.EXTRA_APARTMENT, "postalCode", "<init>", "(Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;", "getCoordinates", "()Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;", "getCoordinates$annotations", "()V", "b", "Ljava/lang/String;", "getAddress", "getAddress$annotations", "c", "getApartment", "getApartment$annotations", "d", "getPostalCode", "getPostalCode$annotations", "Companion", "Coordinates", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class GeoMapParams {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Coordinates coordinates;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String address;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String apartment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String postalCode;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams;", "serializer", "()Lqa0/b;", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C5494a.f18858a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002\u0012%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u0012\u0004\b$\u0010!\u001a\u0004\b#\u0010\u001f¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;", "", "", "latitude", "longitude", "<init>", "(DD)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(IDDLua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getLatitude", "()D", "getLatitude$annotations", "()V", "b", "getLongitude", "getLongitude$annotations", "Companion", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        @Serializable
        public static final /* data */ class Coordinates {

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final double latitude;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final double longitude;

            @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/geo/onBoarding/SelectAddressOnboardingStep$GeoMapParams$Coordinates;", "serializer", "()Lqa0/b;", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
            public static final class Companion {
                public Companion() {
                }

                @NotNull
                public final InterfaceC20417b serializer() {
                    return C5493a.f18857a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* renamed from: com.aliexpress.aer.geo.onBoarding.SelectAddressOnboardingStep$GeoMapParams$Coordinates$a */
            public /* synthetic */ class C5493a implements InterfaceC22137m0 {

                /* renamed from: a */
                public static final C5493a f18857a;

                @NotNull
                private static final InterfaceC21492f descriptor;

                static {
                    C5493a c5493a = new C5493a();
                    f18857a = c5493a;
                    C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.geo.onBoarding.SelectAddressOnboardingStep.GeoMapParams.Coordinates", c5493a, 2);
                    c22109g2.m70506o("latitude", false);
                    c22109g2.m70506o("longitude", false);
                    descriptor = c22109g2;
                }

                @Override // qa0.InterfaceC20416a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Coordinates deserialize(InterfaceC21831e decoder) {
                    int i11;
                    double dMo60358G;
                    double d11;
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    InterfaceC21492f interfaceC21492f = descriptor;
                    InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                    if (interfaceC21829cMo60071b.mo60364n()) {
                        double dMo60358G2 = interfaceC21829cMo60071b.mo60358G(interfaceC21492f, 0);
                        dMo60358G = interfaceC21829cMo60071b.mo60358G(interfaceC21492f, 1);
                        d11 = dMo60358G2;
                        i11 = 3;
                    } else {
                        double dMo60358G3 = 0.0d;
                        double dMo60358G4 = 0.0d;
                        int i12 = 0;
                        boolean z11 = true;
                        while (z11) {
                            int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                            if (iMo60093w == -1) {
                                z11 = false;
                            } else if (iMo60093w == 0) {
                                dMo60358G4 = interfaceC21829cMo60071b.mo60358G(interfaceC21492f, 0);
                                i12 |= 1;
                            } else {
                                if (iMo60093w != 1) {
                                    throw new UnknownFieldException(iMo60093w);
                                }
                                dMo60358G3 = interfaceC21829cMo60071b.mo60358G(interfaceC21492f, 1);
                                i12 |= 2;
                            }
                        }
                        i11 = i12;
                        dMo60358G = dMo60358G3;
                        d11 = dMo60358G4;
                    }
                    interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                    return new Coordinates(i11, d11, dMo60358G, null);
                }

                @Override // qa0.InterfaceC20427l
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final void serialize(InterfaceC21832f encoder, Coordinates value) {
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    InterfaceC21492f interfaceC21492f = descriptor;
                    InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                    Coordinates.m22172a(value, interfaceC21830dMo60114b, interfaceC21492f);
                    interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
                }

                @Override // ua0.InterfaceC22137m0
                public final InterfaceC20417b[] childSerializers() {
                    C22082b0 c22082b0 = C22082b0.f65661a;
                    return new InterfaceC20417b[]{c22082b0, c22082b0};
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

            public /* synthetic */ Coordinates(int i11, double d11, double d12, AbstractC22159q2 abstractC22159q2) {
                if (3 != (i11 & 3)) {
                    AbstractC22084b2.m70440a(i11, 3, C5493a.f18857a.getDescriptor());
                }
                this.latitude = d11;
                this.longitude = d12;
            }

            /* renamed from: a */
            public static final /* synthetic */ void m22172a(Coordinates self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
                output.mo69752e(serialDesc, 0, self.latitude);
                output.mo69752e(serialDesc, 1, self.longitude);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Coordinates)) {
                    return false;
                }
                Coordinates coordinates = (Coordinates) other;
                return Double.compare(this.latitude, coordinates.latitude) == 0 && Double.compare(this.longitude, coordinates.longitude) == 0;
            }

            public int hashCode() {
                return (AbstractC23211a.m73543a(this.latitude) * 31) + AbstractC23211a.m73543a(this.longitude);
            }

            public String toString() {
                return "Coordinates(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
            }

            public Coordinates(double d11, double d12) {
                this.latitude = d11;
                this.longitude = d12;
            }
        }

        /* renamed from: com.aliexpress.aer.geo.onBoarding.SelectAddressOnboardingStep$GeoMapParams$a */
        public /* synthetic */ class C5494a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C5494a f18858a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C5494a c5494a = new C5494a();
                f18858a = c5494a;
                C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.geo.onBoarding.SelectAddressOnboardingStep.GeoMapParams", c5494a, 4);
                c22109g2.m70506o("coordinates", false);
                c22109g2.m70506o("address", false);
                c22109g2.m70506o(AddressConverterKt.EXTRA_APARTMENT, false);
                c22109g2.m70506o("postalCode", false);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final GeoMapParams deserialize(InterfaceC21831e decoder) {
                int i11;
                Coordinates coordinates;
                String str;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                Coordinates coordinates2 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    Coordinates coordinates3 = (Coordinates) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, Coordinates.C5493a.f18857a, null);
                    C22180v2 c22180v2 = C22180v2.f65818a;
                    String str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                    String str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                    coordinates = coordinates3;
                    str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22180v2, null);
                    str2 = str5;
                    str = str4;
                    i11 = 15;
                } else {
                    String str6 = null;
                    String str7 = null;
                    String str8 = null;
                    int i12 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            coordinates2 = (Coordinates) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, Coordinates.C5493a.f18857a, coordinates2);
                            i12 |= 1;
                        } else if (iMo60093w == 1) {
                            str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str6);
                            i12 |= 2;
                        } else if (iMo60093w == 2) {
                            str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str7);
                            i12 |= 4;
                        } else {
                            if (iMo60093w != 3) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str8);
                            i12 |= 8;
                        }
                    }
                    i11 = i12;
                    coordinates = coordinates2;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                }
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new GeoMapParams(i11, coordinates, str, str2, str3, null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, GeoMapParams value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                GeoMapParams.m22171a(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(Coordinates.C5493a.f18857a);
                C22180v2 c22180v2 = C22180v2.f65818a;
                return new InterfaceC20417b[]{interfaceC20417bM66310u, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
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

        public /* synthetic */ GeoMapParams(int i11, Coordinates coordinates, String str, String str2, String str3, AbstractC22159q2 abstractC22159q2) {
            if (15 != (i11 & 15)) {
                AbstractC22084b2.m70440a(i11, 15, C5494a.f18858a.getDescriptor());
            }
            this.coordinates = coordinates;
            this.address = str;
            this.apartment = str2;
            this.postalCode = str3;
        }

        /* renamed from: a */
        public static final /* synthetic */ void m22171a(GeoMapParams self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            output.mo60156D(serialDesc, 0, Coordinates.C5493a.f18857a, self.coordinates);
            C22180v2 c22180v2 = C22180v2.f65818a;
            output.mo60156D(serialDesc, 1, c22180v2, self.address);
            output.mo60156D(serialDesc, 2, c22180v2, self.apartment);
            output.mo60156D(serialDesc, 3, c22180v2, self.postalCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeoMapParams)) {
                return false;
            }
            GeoMapParams geoMapParams = (GeoMapParams) other;
            return Intrinsics.areEqual(this.coordinates, geoMapParams.coordinates) && Intrinsics.areEqual(this.address, geoMapParams.address) && Intrinsics.areEqual(this.apartment, geoMapParams.apartment) && Intrinsics.areEqual(this.postalCode, geoMapParams.postalCode);
        }

        public int hashCode() {
            Coordinates coordinates = this.coordinates;
            int iHashCode = (coordinates == null ? 0 : coordinates.hashCode()) * 31;
            String str = this.address;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.apartment;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.postalCode;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "GeoMapParams(coordinates=" + this.coordinates + ", address=" + this.address + ", apartment=" + this.apartment + ", postalCode=" + this.postalCode + ")";
        }

        public GeoMapParams(Coordinates coordinates, String str, String str2, String str3) {
            this.coordinates = coordinates;
            this.address = str;
            this.apartment = str2;
            this.postalCode = str3;
        }
    }

    /* renamed from: com.aliexpress.aer.geo.onBoarding.SelectAddressOnboardingStep$a */
    public static final class C5495a {
        public /* synthetic */ C5495a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5495a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectAddressOnboardingStep(InterfaceC5141d presenter, InterfaceC15195a shipToManager, InterfaceC5500b geoGetRepository, C17534b updateShipToUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(shipToManager, "shipToManager");
        Intrinsics.checkNotNullParameter(geoGetRepository, "geoGetRepository");
        Intrinsics.checkNotNullParameter(updateShipToUseCase, "updateShipToUseCase");
        this.f18845d = presenter;
        this.f18846e = geoGetRepository;
        this.f18847f = updateShipToUseCase;
        this.f18848g = AbstractC21542i.m69149b(new PropertyReference0Impl(this) { // from class: com.aliexpress.aer.geo.onBoarding.SelectAddressOnboardingStep$navigator$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((SelectAddressOnboardingStep) this.receiver).f18845d;
            }
        });
        this.f18849h = AbstractC18522y.m59429b(null, 1, null);
        this.f18850i = shipToManager.mo29931b();
    }

    /* renamed from: m */
    private final InterfaceC21538e m22169m() {
        return (InterfaceC21538e) this.f18848g.getValue();
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: c */
    public void mo22134c(boolean z11) {
        EventCenter.m30729a().m30737i(this);
        super.mo22134c(z11);
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        EventCenter.m30729a().m30735g(this, EventType.build("GeoOnboardingStepScreenClosed", 0));
        m64049f(AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new SelectAddressOnboardingStep$prepare$1(this, null), 3, null));
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(C18457p1.f53675a, C18527z0.m59438c(), null, new SelectAddressOnboardingStep$start$1(this, null), 2, null);
    }

    /* renamed from: n */
    public final void m22170n() {
        GeoMapParams.Coordinates coordinates;
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        if (this.f18850i.getCoordinates() != null) {
            Coordinates coordinates2 = this.f18850i.getCoordinates();
            Intrinsics.checkNotNull(coordinates2);
            double latitude = coordinates2.getLatitude();
            Coordinates coordinates3 = this.f18850i.getCoordinates();
            Intrinsics.checkNotNull(coordinates3);
            coordinates = new GeoMapParams.Coordinates(latitude, coordinates3.getLongitude());
        } else {
            coordinates = null;
        }
        GeoMapParams geoMapParams = new GeoMapParams(coordinates, this.f18850i.getStreet(), this.f18850i.getApartment(), this.f18850i.getPostalCode());
        aVar.mo65355a();
        Uri uriBuild = Uri.parse("aliexpress://mixer/open/flow/fullscreen").buildUpon().appendQueryParameter("path", "mobile-layout/geo/addressListModal").appendQueryParameter("interceptors", "[\"mtop\",\"mixer\"]").appendQueryParameter("params", aVar.m71658e(GeoMapParams.INSTANCE.serializer(), geoMapParams).toString()).build();
        InterfaceC21538e interfaceC21538eM22169m = m22169m();
        Intrinsics.checkNotNull(uriBuild);
        InterfaceC21538e.b.m69138b(interfaceC21538eM22169m, uriBuild, null, null, 6, null);
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        Object obj = eventBean != null ? eventBean.object : null;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("isFlowFinished") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        mo22134c(true);
    }
}
