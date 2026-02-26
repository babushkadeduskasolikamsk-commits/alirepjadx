package com.aliexpress.aer.geo.repository;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.geo.dto.AccountGeo;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

/* loaded from: classes.dex */
public final class GetAutoGeoInfoRepositoryImpl {

    /* renamed from: a */
    public final String f18871a = "GetAutoGeoInfo";

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/geo/repository/GetAutoGeoInfoRepositoryImpl$AutoGeoInfo;", "", "", "countryCode", "regionCode", "cityCode", "postalCode", "", "lastUpdate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCountryCode", "getRegionCode", "getCityCode", "getPostalCode", "Ljava/lang/Long;", "getLastUpdate", "()Ljava/lang/Long;", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class AutoGeoInfo {

        @SerializedName("cityCode")
        @Nullable
        private final String cityCode;

        @SerializedName("countryCode")
        @Nullable
        private final String countryCode;

        @SerializedName("lastUpdate")
        @Nullable
        private final Long lastUpdate;

        @SerializedName("postalCode")
        @Nullable
        private final String postalCode;

        @SerializedName("regionCode")
        @Nullable
        private final String regionCode;

        public AutoGeoInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l11) {
            this.countryCode = str;
            this.regionCode = str2;
            this.cityCode = str3;
            this.postalCode = str4;
            this.lastUpdate = l11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoGeoInfo)) {
                return false;
            }
            AutoGeoInfo autoGeoInfo = (AutoGeoInfo) other;
            return Intrinsics.areEqual(this.countryCode, autoGeoInfo.countryCode) && Intrinsics.areEqual(this.regionCode, autoGeoInfo.regionCode) && Intrinsics.areEqual(this.cityCode, autoGeoInfo.cityCode) && Intrinsics.areEqual(this.postalCode, autoGeoInfo.postalCode) && Intrinsics.areEqual(this.lastUpdate, autoGeoInfo.lastUpdate);
        }

        public int hashCode() {
            String str = this.countryCode;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.regionCode;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.cityCode;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.postalCode;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Long l11 = this.lastUpdate;
            return iHashCode4 + (l11 != null ? l11.hashCode() : 0);
        }

        public String toString() {
            return "AutoGeoInfo(countryCode=" + this.countryCode + ", regionCode=" + this.regionCode + ", cityCode=" + this.cityCode + ", postalCode=" + this.postalCode + ", lastUpdate=" + this.lastUpdate + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/geo/repository/GetAutoGeoInfoRepositoryImpl$RequestBody;", "", "Lcom/aliexpress/aer/geo/repository/GetAutoGeoInfoRepositoryImpl$AutoGeoInfo;", "autoGeoInfo", "<init>", "(Lcom/aliexpress/aer/geo/repository/GetAutoGeoInfoRepositoryImpl$AutoGeoInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/geo/repository/GetAutoGeoInfoRepositoryImpl$AutoGeoInfo;", "getAutoGeoInfo", "()Lcom/aliexpress/aer/geo/repository/GetAutoGeoInfoRepositoryImpl$AutoGeoInfo;", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {

        @SerializedName("autoGeoInfo")
        @Nullable
        private final AutoGeoInfo autoGeoInfo;

        public RequestBody() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestBody) && Intrinsics.areEqual(this.autoGeoInfo, ((RequestBody) other).autoGeoInfo);
        }

        public int hashCode() {
            AutoGeoInfo autoGeoInfo = this.autoGeoInfo;
            if (autoGeoInfo == null) {
                return 0;
            }
            return autoGeoInfo.hashCode();
        }

        public String toString() {
            return "RequestBody(autoGeoInfo=" + this.autoGeoInfo + ")";
        }

        public RequestBody(@Nullable AutoGeoInfo autoGeoInfo) {
            this.autoGeoInfo = autoGeoInfo;
        }

        public /* synthetic */ RequestBody(AutoGeoInfo autoGeoInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : autoGeoInfo);
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/geo/repository/GetAutoGeoInfoRepositoryImpl$ResponseBody;", "", "Lcom/aliexpress/aer/geo/dto/AccountGeo;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Lcom/aliexpress/aer/geo/dto/AccountGeo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/geo/dto/AccountGeo;", "a", "()Lcom/aliexpress/aer/geo/dto/AccountGeo;", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ResponseBody {

        @SerializedName(IWaStat.KEY_VERIFY_RESULT)
        @Nullable
        private final AccountGeo result;

        public ResponseBody() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final AccountGeo getResult() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResponseBody) && Intrinsics.areEqual(this.result, ((ResponseBody) other).result);
        }

        public int hashCode() {
            AccountGeo accountGeo = this.result;
            if (accountGeo == null) {
                return 0;
            }
            return accountGeo.hashCode();
        }

        public String toString() {
            return "ResponseBody(result=" + this.result + ")";
        }

        public ResponseBody(@Nullable AccountGeo accountGeo) {
            this.result = accountGeo;
        }

        public /* synthetic */ ResponseBody(AccountGeo accountGeo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : accountGeo);
        }
    }

    /* renamed from: com.aliexpress.aer.geo.repository.GetAutoGeoInfoRepositoryImpl$a */
    public static final class C5498a implements InterfaceC0180a {

        /* renamed from: a */
        public final RequestBody f18872a;

        /* renamed from: b */
        public final int f18873b;

        /* renamed from: c */
        public final Class f18874c;

        /* renamed from: d */
        public final Map f18875d;

        /* renamed from: e */
        public final String f18876e;

        /* renamed from: f */
        public final Method f18877f;

        /* renamed from: g */
        public final String f18878g;

        /* renamed from: h */
        public InterfaceC14221a f18879h;

        public C5498a(RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.f18872a = body;
            this.f18874c = ResponseBody.class;
            this.f18875d = MapsKt.emptyMap();
            this.f18876e = "get-auto-geo-info";
            this.f18877f = Method.POST;
            this.f18878g = "v2/bx/account/v1/app/geo/get-auto-geo-info";
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody getBody() {
            return this.f18872a;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f18873b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f18879h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f18875d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f18876e;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f18877f;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f18874c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f18878g;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f18879h = interfaceC14221a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m22182a(com.aliexpress.aer.geo.dto.GeoInfo r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.geo.repository.GetAutoGeoInfoRepositoryImpl.m22182a(com.aliexpress.aer.geo.dto.GeoInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
