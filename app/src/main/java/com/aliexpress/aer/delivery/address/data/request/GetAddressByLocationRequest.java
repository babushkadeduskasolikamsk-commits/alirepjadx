package com.aliexpress.aer.delivery.address.data.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.delivery.address.data.model.GeocodingResult;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import gh.AbstractC14850c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p780yg.AbstractC23211a;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class GetAddressByLocationRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Class f18475d;

    /* renamed from: e */
    public final Task.Post f18476e;

    @Keep
    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/GetAddressByLocationRequest$Body;", "", AddressConverterKt.EXTRA_LATITUDE, "", "lng", CommonUrlParts.LOCALE, "", "<init>", "(DDLjava/lang/String;)V", "getLat", "()D", "getLng", "getLocale", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Body {
        private final double lat;
        private final double lng;

        @NotNull
        private final String locale;

        public Body(double d11, double d12, @NotNull String locale) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            this.lat = d11;
            this.lng = d12;
            this.locale = locale;
        }

        public static /* synthetic */ Body copy$default(Body body, double d11, double d12, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                d11 = body.lat;
            }
            double d13 = d11;
            if ((i11 & 2) != 0) {
                d12 = body.lng;
            }
            double d14 = d12;
            if ((i11 & 4) != 0) {
                str = body.locale;
            }
            return body.copy(d13, d14, str);
        }

        /* renamed from: component1, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* renamed from: component2, reason: from getter */
        public final double getLng() {
            return this.lng;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        @NotNull
        public final Body copy(double lat, double lng, @NotNull String locale) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            return new Body(lat, lng, locale);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Double.compare(this.lat, body.lat) == 0 && Double.compare(this.lng, body.lng) == 0 && Intrinsics.areEqual(this.locale, body.locale);
        }

        public final double getLat() {
            return this.lat;
        }

        public final double getLng() {
            return this.lng;
        }

        @NotNull
        public final String getLocale() {
            return this.locale;
        }

        public int hashCode() {
            return (((AbstractC23211a.m73543a(this.lat) * 31) + AbstractC23211a.m73543a(this.lng)) * 31) + this.locale.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(lat=" + this.lat + ", lng=" + this.lng + ", locale=" + this.locale + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetAddressByLocationRequest$a */
    public static final class C5363a implements Function1 {

        /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetAddressByLocationRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-jsonapi/bl/maps/v1/address/app/address-by-point";
            }
        }

        /* renamed from: a */
        public final void m21759a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21759a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public GetAddressByLocationRequest(Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18475d = GeocodingResult.class;
        this.f18476e = AbstractC20196j.m64681f(this, body);
        m52098a(new C5363a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f18476e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f18475d;
    }
}
