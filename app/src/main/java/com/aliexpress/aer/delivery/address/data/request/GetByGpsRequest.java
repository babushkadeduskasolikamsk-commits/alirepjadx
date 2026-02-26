package com.aliexpress.aer.delivery.address.data.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse;
import gh.AbstractC14850c;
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
public final class GetByGpsRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Class f18477d;

    /* renamed from: e */
    public final Task.Post f18478e;

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/GetByGpsRequest$Body;", "", "countryCode", "", "latitude", "", "longitude", "<init>", "(Ljava/lang/String;DD)V", "getCountryCode", "()Ljava/lang/String;", "getLatitude", "()D", "getLongitude", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Body {

        @NotNull
        private final String countryCode;
        private final double latitude;
        private final double longitude;

        public Body(@NotNull String countryCode, double d11, double d12) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            this.countryCode = countryCode;
            this.latitude = d11;
            this.longitude = d12;
        }

        public static /* synthetic */ Body copy$default(Body body, String str, double d11, double d12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = body.countryCode;
            }
            if ((i11 & 2) != 0) {
                d11 = body.latitude;
            }
            if ((i11 & 4) != 0) {
                d12 = body.longitude;
            }
            return body.copy(str, d11, d12);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        /* renamed from: component2, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* renamed from: component3, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        @NotNull
        public final Body copy(@NotNull String countryCode, double latitude, double longitude) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            return new Body(countryCode, latitude, longitude);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.areEqual(this.countryCode, body.countryCode) && Double.compare(this.latitude, body.latitude) == 0 && Double.compare(this.longitude, body.longitude) == 0;
        }

        @NotNull
        public final String getCountryCode() {
            return this.countryCode;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            return (((this.countryCode.hashCode() * 31) + AbstractC23211a.m73543a(this.latitude)) * 31) + AbstractC23211a.m73543a(this.longitude);
        }

        @NotNull
        public String toString() {
            return "Body(countryCode=" + this.countryCode + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetByGpsRequest$a */
    public static final class C5364a implements Function1 {

        /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetByGpsRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-jsonapi/bl/maps/v1/address/app/geo-by-gps";
            }
        }

        /* renamed from: a */
        public final void m21762a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21762a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public GetByGpsRequest(Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18477d = GetByGpsResponse.class;
        this.f18478e = AbstractC20196j.m64681f(this, body);
        m52098a(new C5364a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f18478e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f18477d;
    }
}
