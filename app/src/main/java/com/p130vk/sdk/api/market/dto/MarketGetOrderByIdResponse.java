package com.p130vk.sdk.api.market.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m57991d2 = {"Lcom/vk/sdk/api/market/dto/MarketGetOrderByIdResponse;", "", "order", "Lcom/vk/sdk/api/market/dto/MarketOrder;", "(Lcom/vk/sdk/api/market/dto/MarketOrder;)V", "getOrder", "()Lcom/vk/sdk/api/market/dto/MarketOrder;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MarketGetOrderByIdResponse {

    @SerializedName("order")
    @Nullable
    private final MarketOrder order;

    public MarketGetOrderByIdResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MarketGetOrderByIdResponse copy$default(MarketGetOrderByIdResponse marketGetOrderByIdResponse, MarketOrder marketOrder, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            marketOrder = marketGetOrderByIdResponse.order;
        }
        return marketGetOrderByIdResponse.copy(marketOrder);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final MarketOrder getOrder() {
        return this.order;
    }

    @NotNull
    public final MarketGetOrderByIdResponse copy(@Nullable MarketOrder order) {
        return new MarketGetOrderByIdResponse(order);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MarketGetOrderByIdResponse) && Intrinsics.areEqual(this.order, ((MarketGetOrderByIdResponse) other).order);
    }

    @Nullable
    public final MarketOrder getOrder() {
        return this.order;
    }

    public int hashCode() {
        MarketOrder marketOrder = this.order;
        if (marketOrder == null) {
            return 0;
        }
        return marketOrder.hashCode();
    }

    @NotNull
    public String toString() {
        return "MarketGetOrderByIdResponse(order=" + this.order + ")";
    }

    public MarketGetOrderByIdResponse(@Nullable MarketOrder marketOrder) {
        this.order = marketOrder;
    }

    public /* synthetic */ MarketGetOrderByIdResponse(MarketOrder marketOrder, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : marketOrder);
    }
}
