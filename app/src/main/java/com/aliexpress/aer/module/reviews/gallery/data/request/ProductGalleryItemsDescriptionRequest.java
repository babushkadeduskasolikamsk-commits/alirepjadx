package com.aliexpress.aer.module.reviews.gallery.data.request;

import ad.InterfaceC0180a;
import androidx.annotation.Keep;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.module.reviews.gallery.data.pojo.ItemsDescriptionResult;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p185ed.InterfaceC14221a;

/* loaded from: classes4.dex */
public final class ProductGalleryItemsDescriptionRequest implements InterfaceC0180a {

    /* renamed from: a */
    public final RequestBody f22222a;

    /* renamed from: b */
    public InterfaceC14221a f22223b;

    /* renamed from: c */
    public final String f22224c;

    /* renamed from: d */
    public final int f22225d;

    /* renamed from: e */
    public final Class f22226e;

    /* renamed from: f */
    public final Method f22227f;

    /* renamed from: g */
    public final Map f22228g;

    /* renamed from: h */
    public final String f22229h;

    @Keep
    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/request/ProductGalleryItemsDescriptionRequest$RequestBody;", "", "productId", "", "reviewIds", "", "", "<init>", "(JLjava/util/List;)V", "getProductId", "()J", "getReviewIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {
        private final long productId;

        @NotNull
        private final List<String> reviewIds;

        public RequestBody(long j11, @NotNull List<String> reviewIds) {
            Intrinsics.checkNotNullParameter(reviewIds, "reviewIds");
            this.productId = j11;
            this.reviewIds = reviewIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, long j11, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = requestBody.productId;
            }
            if ((i11 & 2) != 0) {
                list = requestBody.reviewIds;
            }
            return requestBody.copy(j11, list);
        }

        /* renamed from: component1, reason: from getter */
        public final long getProductId() {
            return this.productId;
        }

        @NotNull
        public final List<String> component2() {
            return this.reviewIds;
        }

        @NotNull
        public final RequestBody copy(long productId, @NotNull List<String> reviewIds) {
            Intrinsics.checkNotNullParameter(reviewIds, "reviewIds");
            return new RequestBody(productId, reviewIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return this.productId == requestBody.productId && Intrinsics.areEqual(this.reviewIds, requestBody.reviewIds);
        }

        public final long getProductId() {
            return this.productId;
        }

        @NotNull
        public final List<String> getReviewIds() {
            return this.reviewIds;
        }

        public int hashCode() {
            return (AbstractC0051k.m126a(this.productId) * 31) + this.reviewIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestBody(productId=" + this.productId + ", reviewIds=" + this.reviewIds + ")";
        }
    }

    public ProductGalleryItemsDescriptionRequest(RequestBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f22222a = body;
        this.f22223b = interfaceC14221a;
        this.f22224c = "review/v1x3/mobile/product/gallery/item/description";
        this.f22226e = ItemsDescriptionResult.class;
        this.f22227f = Method.POST;
        this.f22228g = MapsKt.emptyMap();
        this.f22229h = "v1x3/mobile/product/gallery/item/description";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody getBody() {
        return this.f22222a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f22225d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f22223b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f22228g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f22229h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f22227f;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f22226e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f22224c;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f22223b = interfaceC14221a;
    }

    public /* synthetic */ ProductGalleryItemsDescriptionRequest(RequestBody requestBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(requestBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
