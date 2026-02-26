package com.alibaba.aliexpresshd.firebase.request;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p185ed.InterfaceC14221a;
import p364kf.C17759a;

/* loaded from: classes4.dex */
public final class SaveLastOpenRequest implements InterfaceC0180a {

    /* renamed from: a */
    public final RequestBody f14232a;

    /* renamed from: b */
    public final int f14233b;

    /* renamed from: c */
    public InterfaceC14221a f14234c;

    /* renamed from: d */
    public final Class f14235d;

    /* renamed from: e */
    public final Map f14236e;

    /* renamed from: f */
    public final String f14237f;

    /* renamed from: g */
    public final Method f14238g;

    /* renamed from: h */
    public final String f14239h;

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/request/SaveLastOpenRequest$RequestBody;", "", "", "deviceId", "", "time", "country", DictionaryKeys.V2_UMID, "firebaseId", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeviceId", "J", "getTime", "()J", "getCountry", "getUmidToken", "getFirebaseId", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {

        @SerializedName("country")
        @NotNull
        private final String country;

        @SerializedName("deviceId")
        @NotNull
        private final String deviceId;

        @SerializedName("firebaseId")
        @NotNull
        private final String firebaseId;

        @SerializedName("time")
        private final long time;

        @SerializedName(DictionaryKeys.V2_UMID)
        @Nullable
        private final String umidToken;

        public RequestBody(@NotNull String deviceId, long j11, @NotNull String country, @Nullable String str, @NotNull String firebaseId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(firebaseId, "firebaseId");
            this.deviceId = deviceId;
            this.time = j11;
            this.country = country;
            this.umidToken = str;
            this.firebaseId = firebaseId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return Intrinsics.areEqual(this.deviceId, requestBody.deviceId) && this.time == requestBody.time && Intrinsics.areEqual(this.country, requestBody.country) && Intrinsics.areEqual(this.umidToken, requestBody.umidToken) && Intrinsics.areEqual(this.firebaseId, requestBody.firebaseId);
        }

        public int hashCode() {
            int iHashCode = ((((this.deviceId.hashCode() * 31) + AbstractC0051k.m126a(this.time)) * 31) + this.country.hashCode()) * 31;
            String str = this.umidToken;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.firebaseId.hashCode();
        }

        public String toString() {
            return "RequestBody(deviceId=" + this.deviceId + ", time=" + this.time + ", country=" + this.country + ", umidToken=" + this.umidToken + ", firebaseId=" + this.firebaseId + ")";
        }
    }

    public SaveLastOpenRequest(RequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f14232a = body;
        this.f14235d = Object.class;
        this.f14236e = MapsKt.emptyMap();
        this.f14237f = "device/save-last-open";
        this.f14238g = Method.POST;
        this.f14239h = C17759a.m57818N() ? "/aer-api/proxy/mobile-state/last-open" : "/ug/ug-service-mobilestate/state/v2/device/save-last-open";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody getBody() {
        return this.f14232a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f14233b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f14234c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f14236e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f14237f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f14238g;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f14235d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f14239h;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f14234c = interfaceC14221a;
    }
}
