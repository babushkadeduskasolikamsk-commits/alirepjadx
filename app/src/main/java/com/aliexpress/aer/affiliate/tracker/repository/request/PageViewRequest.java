package com.aliexpress.aer.affiliate.tracker.repository.request;

import ad.InterfaceC0180a;
import androidx.annotation.Keep;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

/* loaded from: classes4.dex */
public final class PageViewRequest implements InterfaceC0180a {

    /* renamed from: a */
    public final int f16819a;

    /* renamed from: b */
    public final Class f16820b = Object.class;

    /* renamed from: c */
    public final Method f16821c = Method.POST;

    /* renamed from: d */
    public final Map f16822d = MapsKt.emptyMap();

    /* renamed from: e */
    public final String f16823e = "/v1/page-view";

    /* renamed from: f */
    public final String f16824f = "affiliate/tracking" + getKey();

    /* renamed from: g */
    public final RequestBody f16825g;

    /* renamed from: h */
    public InterfaceC14221a f16826h;

    @Keep
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/PageViewRequest$RequestBody;", "", "itemId", "", "sourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "getSourceId", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RequestBody {

        @SerializedName("item_id")
        @Nullable
        private final String itemId;

        @SerializedName("source_id")
        @Nullable
        private final String sourceId;

        public RequestBody(@Nullable String str, @Nullable String str2) {
            this.itemId = str;
            this.sourceId = str2;
        }

        @Nullable
        public final String getItemId() {
            return this.itemId;
        }

        @Nullable
        public final String getSourceId() {
            return this.sourceId;
        }
    }

    public PageViewRequest(String str, String str2) {
        this.f16825g = new RequestBody(str, str2);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody getBody() {
        return this.f16825g;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f16819a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f16826h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f16822d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f16823e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f16821c;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f16820b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f16824f;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f16826h = interfaceC14221a;
    }
}
