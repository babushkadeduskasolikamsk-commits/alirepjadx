package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsGetCategoriesResponse;", "", "v1", "", "Lcom/vk/sdk/api/ads/dto/AdsCategory;", "v2", "(Ljava/util/List;Ljava/util/List;)V", "getV1", "()Ljava/util/List;", "getV2", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsGetCategoriesResponse {

    @SerializedName("v1")
    @Nullable
    private final List<AdsCategory> v1;

    @SerializedName("v2")
    @Nullable
    private final List<AdsCategory> v2;

    public AdsGetCategoriesResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdsGetCategoriesResponse copy$default(AdsGetCategoriesResponse adsGetCategoriesResponse, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = adsGetCategoriesResponse.v1;
        }
        if ((i11 & 2) != 0) {
            list2 = adsGetCategoriesResponse.v2;
        }
        return adsGetCategoriesResponse.copy(list, list2);
    }

    @Nullable
    public final List<AdsCategory> component1() {
        return this.v1;
    }

    @Nullable
    public final List<AdsCategory> component2() {
        return this.v2;
    }

    @NotNull
    public final AdsGetCategoriesResponse copy(@Nullable List<AdsCategory> v12, @Nullable List<AdsCategory> v22) {
        return new AdsGetCategoriesResponse(v12, v22);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsGetCategoriesResponse)) {
            return false;
        }
        AdsGetCategoriesResponse adsGetCategoriesResponse = (AdsGetCategoriesResponse) other;
        return Intrinsics.areEqual(this.v1, adsGetCategoriesResponse.v1) && Intrinsics.areEqual(this.v2, adsGetCategoriesResponse.v2);
    }

    @Nullable
    public final List<AdsCategory> getV1() {
        return this.v1;
    }

    @Nullable
    public final List<AdsCategory> getV2() {
        return this.v2;
    }

    public int hashCode() {
        List<AdsCategory> list = this.v1;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AdsCategory> list2 = this.v2;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsGetCategoriesResponse(v1=" + this.v1 + ", v2=" + this.v2 + ")";
    }

    public AdsGetCategoriesResponse(@Nullable List<AdsCategory> list, @Nullable List<AdsCategory> list2) {
        this.v1 = list;
        this.v2 = list2;
    }

    public /* synthetic */ AdsGetCategoriesResponse(List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : list2);
    }
}
