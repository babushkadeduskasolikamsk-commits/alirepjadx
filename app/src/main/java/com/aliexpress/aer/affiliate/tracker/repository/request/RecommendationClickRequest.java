package com.aliexpress.aer.affiliate.tracker.repository.request;

import ad.InterfaceC0180a;
import androidx.annotation.Keep;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

@Keep
@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001a\u0010\"\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/RecommendationClickRequest;", "Lad/a;", "Lcom/aliexpress/aer/affiliate/tracker/repository/request/RecommendationClickRequest$RequestBody;", "", "productId", ShareConstants.SHARE_SCENE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", Constants.KEY_BUSINESSID, "I", "getBusinessId", "()I", "Ljava/lang/Class;", "responseClass", "Ljava/lang/Class;", "getResponseClass", "()Ljava/lang/Class;", "Lcom/aliexpress/aer/aernetwork/core/Method;", "method", "Lcom/aliexpress/aer/aernetwork/core/Method;", "getMethod", "()Lcom/aliexpress/aer/aernetwork/core/Method;", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", ExperimentGroupDO.COLUMN_KEY, "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "url", "getUrl", AgooConstants.MESSAGE_BODY, "Lcom/aliexpress/aer/affiliate/tracker/repository/request/RecommendationClickRequest$RequestBody;", "getBody", "()Lcom/aliexpress/aer/affiliate/tracker/repository/request/RecommendationClickRequest$RequestBody;", "Led/a;", "callback", "Led/a;", "getCallback", "()Led/a;", "setCallback", "(Led/a;)V", "RequestBody", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RecommendationClickRequest implements InterfaceC0180a {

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
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/RecommendationClickRequest$RequestBody;", "", "itemId", "", ShareConstants.SHARE_SCENE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "getScene", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RequestBody {

        @SerializedName("item_id")
        @NotNull
        private final String itemId;

        @NotNull
        private final String scene;

        public RequestBody(@NotNull String itemId, @NotNull String scene) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.itemId = itemId;
            this.scene = scene;
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getScene() {
            return this.scene;
        }
    }

    public RecommendationClickRequest(@NotNull String productId, @NotNull String scene) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.responseClass = Object.class;
        this.method = Method.POST;
        this.headers = MapsKt.emptyMap();
        this.key = "/v1/recommendation";
        this.url = "affiliate/tracking" + getKey();
        this.body = new RequestBody(productId, scene);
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
}
