package com.aliexpress.aer.affiliate.tracker.repository.request;

import ad.InterfaceC0180a;
import androidx.annotation.Keep;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.google.gson.annotations.SerializedName;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

@Keep
@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010\"\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/TrafficRedirectRequest;", "Lad/a;", "Lcom/aliexpress/aer/affiliate/tracker/repository/request/TrafficRedirectRequest$RequestBody;", "", "url", MtopJSBridge.MtopJSParam.REFERER, "srcApp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", Constants.KEY_BUSINESSID, "I", "getBusinessId", "()I", "Ljava/lang/Class;", "responseClass", "Ljava/lang/Class;", "getResponseClass", "()Ljava/lang/Class;", "Lcom/aliexpress/aer/aernetwork/core/Method;", "method", "Lcom/aliexpress/aer/aernetwork/core/Method;", "getMethod", "()Lcom/aliexpress/aer/aernetwork/core/Method;", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", ExperimentGroupDO.COLUMN_KEY, "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "getUrl", AgooConstants.MESSAGE_BODY, "Lcom/aliexpress/aer/affiliate/tracker/repository/request/TrafficRedirectRequest$RequestBody;", "getBody", "()Lcom/aliexpress/aer/affiliate/tracker/repository/request/TrafficRedirectRequest$RequestBody;", "Led/a;", "callback", "Led/a;", "getCallback", "()Led/a;", "setCallback", "(Led/a;)V", "RequestBody", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class TrafficRedirectRequest implements InterfaceC0180a {

    @NotNull
    private final RequestBody body;
    private final int businessId;

    @Nullable
    private InterfaceC14221a callback;

    @NotNull
    private final Map<String, String> headers;

    @NotNull
    private final String key;

    @NotNull
    private final Method method;

    @NotNull
    private final Class<?> responseClass;

    @NotNull
    private final String url;

    @Keep
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/TrafficRedirectRequest$RequestBody;", "", "url", "", MtopJSBridge.MtopJSParam.REFERER, "srcApp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getReferer", "getSrcApp", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RequestBody {

        @Nullable
        private final String referer;

        @SerializedName("src_app")
        @Nullable
        private final String srcApp;

        @NotNull
        private final String url;

        public RequestBody(@NotNull String url, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.referer = str;
            this.srcApp = str2;
        }

        @Nullable
        public final String getReferer() {
            return this.referer;
        }

        @Nullable
        public final String getSrcApp() {
            return this.srcApp;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }
    }

    public TrafficRedirectRequest(@NotNull String url, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.responseClass = TrafficRedirectResponse.class;
        this.method = Method.POST;
        this.headers = MapsKt.emptyMap();
        this.key = "/v1/redirect";
        this.url = "affiliate/tracking" + getKey();
        this.body = new RequestBody(url, str, str2);
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.businessId;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    @Nullable
    public InterfaceC14221a getCallback() {
        return this.callback;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public Map<String, String> getHeaders() {
        return this.headers;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public String getKey() {
        return this.key;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public Method getMethod() {
        return this.method;
    }

    @Override // ad.InterfaceC0180a
    @NotNull
    public Class<?> getResponseClass() {
        return this.responseClass;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public String getUrl() {
        return this.url;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(@Nullable InterfaceC14221a interfaceC14221a) {
        this.callback = interfaceC14221a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public RequestBody getBody() {
        return this.body;
    }

    public /* synthetic */ TrafficRedirectRequest(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3);
    }
}
