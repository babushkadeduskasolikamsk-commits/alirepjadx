package com.aliexpress.aer.delivery.address.data.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse;
import gh.AbstractC14850c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class GetByPostalCodeRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Class f18479d;

    /* renamed from: e */
    public final Task.Post f18480e;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/GetByPostalCodeRequest$Body;", "", "countryCode", "", "postalCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getPostalCode", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Body {

        @NotNull
        private final String countryCode;

        @NotNull
        private final String postalCode;

        public Body(@NotNull String countryCode, @NotNull String postalCode) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(postalCode, "postalCode");
            this.countryCode = countryCode;
            this.postalCode = postalCode;
        }

        public static /* synthetic */ Body copy$default(Body body, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = body.countryCode;
            }
            if ((i11 & 2) != 0) {
                str2 = body.postalCode;
            }
            return body.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @NotNull
        public final Body copy(@NotNull String countryCode, @NotNull String postalCode) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(postalCode, "postalCode");
            return new Body(countryCode, postalCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.areEqual(this.countryCode, body.countryCode) && Intrinsics.areEqual(this.postalCode, body.postalCode);
        }

        @NotNull
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        public final String getPostalCode() {
            return this.postalCode;
        }

        public int hashCode() {
            return (this.countryCode.hashCode() * 31) + this.postalCode.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(countryCode=" + this.countryCode + ", postalCode=" + this.postalCode + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetByPostalCodeRequest$a */
    public static final class C5365a implements Function1 {

        /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetByPostalCodeRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-jsonapi/bl/maps/v1/address/app/geo-by-postal-code";
            }
        }

        /* renamed from: a */
        public final void m21765a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21765a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public GetByPostalCodeRequest(Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18479d = GetByPostalCodeResponse.class;
        this.f18480e = AbstractC20196j.m64681f(this, body);
        m52098a(new C5365a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f18480e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f18479d;
    }
}
