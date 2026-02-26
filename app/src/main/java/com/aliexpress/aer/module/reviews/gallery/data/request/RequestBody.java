package com.aliexpress.aer.module.reviews.gallery.data.request;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/request/RequestBody;", "", "productId", "", "productSource", "pageNum", "", "pageSize", "<init>", "(JJII)V", "getProductId", "()J", "getProductSource", "getPageNum", "()I", "getPageSize", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RequestBody {
    private final int pageNum;
    private final int pageSize;
    private final long productId;
    private final long productSource;

    public RequestBody(long j11, long j12, int i11, int i12) {
        this.productId = j11;
        this.productSource = j12;
        this.pageNum = i11;
        this.pageSize = i12;
    }

    public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, long j11, long j12, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            j11 = requestBody.productId;
        }
        long j13 = j11;
        if ((i13 & 2) != 0) {
            j12 = requestBody.productSource;
        }
        long j14 = j12;
        if ((i13 & 4) != 0) {
            i11 = requestBody.pageNum;
        }
        int i14 = i11;
        if ((i13 & 8) != 0) {
            i12 = requestBody.pageSize;
        }
        return requestBody.copy(j13, j14, i14, i12);
    }

    /* renamed from: component1, reason: from getter */
    public final long getProductId() {
        return this.productId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getProductSource() {
        return this.productSource;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPageNum() {
        return this.pageNum;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final RequestBody copy(long productId, long productSource, int pageNum, int pageSize) {
        return new RequestBody(productId, productSource, pageNum, pageSize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestBody)) {
            return false;
        }
        RequestBody requestBody = (RequestBody) other;
        return this.productId == requestBody.productId && this.productSource == requestBody.productSource && this.pageNum == requestBody.pageNum && this.pageSize == requestBody.pageSize;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final long getProductSource() {
        return this.productSource;
    }

    public int hashCode() {
        return (((((AbstractC0051k.m126a(this.productId) * 31) + AbstractC0051k.m126a(this.productSource)) * 31) + this.pageNum) * 31) + this.pageSize;
    }

    @NotNull
    public String toString() {
        return "RequestBody(productId=" + this.productId + ", productSource=" + this.productSource + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ")";
    }
}
