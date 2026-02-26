package com.aliexpress.module.share.mixer;

import ad.InterfaceC0180a;
import androidx.annotation.Keep;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

/* loaded from: classes4.dex */
public final class GetShareChannelsRequest implements InterfaceC0180a {

    /* renamed from: a */
    public InterfaceC14221a f24828a;

    /* renamed from: b */
    public final int f24829b;

    /* renamed from: c */
    public final Class f24830c;

    /* renamed from: d */
    public final Method f24831d;

    /* renamed from: e */
    public final Map f24832e;

    /* renamed from: f */
    public final String f24833f;

    /* renamed from: g */
    public final String f24834g;

    /* renamed from: h */
    public final ShareChannelRequestBody f24835h;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/module/share/mixer/GetShareChannelsRequest$ShareChannelRequestBody;", "", "country", "", "<init>", "(Ljava/lang/String;)V", "getCountry", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module-share_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ShareChannelRequestBody {

        @NotNull
        private final String country;

        public ShareChannelRequestBody(@NotNull String country) {
            Intrinsics.checkNotNullParameter(country, "country");
            this.country = country;
        }

        public static /* synthetic */ ShareChannelRequestBody copy$default(ShareChannelRequestBody shareChannelRequestBody, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = shareChannelRequestBody.country;
            }
            return shareChannelRequestBody.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        public final ShareChannelRequestBody copy(@NotNull String country) {
            Intrinsics.checkNotNullParameter(country, "country");
            return new ShareChannelRequestBody(country);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShareChannelRequestBody) && Intrinsics.areEqual(this.country, ((ShareChannelRequestBody) other).country);
        }

        @NotNull
        public final String getCountry() {
            return this.country;
        }

        public int hashCode() {
            return this.country.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareChannelRequestBody(country=" + this.country + ")";
        }
    }

    public GetShareChannelsRequest(String countryCode, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.f24828a = interfaceC14221a;
        this.f24830c = GetShareChannelsResponse.class;
        this.f24831d = Method.POST;
        this.f24832e = MapsKt.emptyMap();
        this.f24833f = "v1/local-sns-channels";
        this.f24834g = "v2/social/sharing/" + getKey();
        this.f24835h = new ShareChannelRequestBody(countryCode);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShareChannelRequestBody getBody() {
        return this.f24835h;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f24829b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f24828a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f24832e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f24833f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f24831d;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f24830c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f24834g;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f24828a = interfaceC14221a;
    }

    public /* synthetic */ GetShareChannelsRequest(String str, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
