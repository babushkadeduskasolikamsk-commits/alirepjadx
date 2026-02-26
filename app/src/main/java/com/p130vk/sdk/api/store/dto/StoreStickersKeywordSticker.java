package com.p130vk.sdk.api.store.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/vk/sdk/api/store/dto/StoreStickersKeywordSticker;", "", "packId", "", "stickerId", "(II)V", "getPackId", "()I", "getStickerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StoreStickersKeywordSticker {

    @SerializedName("pack_id")
    private final int packId;

    @SerializedName("sticker_id")
    private final int stickerId;

    public StoreStickersKeywordSticker(int i11, int i12) {
        this.packId = i11;
        this.stickerId = i12;
    }

    public static /* synthetic */ StoreStickersKeywordSticker copy$default(StoreStickersKeywordSticker storeStickersKeywordSticker, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = storeStickersKeywordSticker.packId;
        }
        if ((i13 & 2) != 0) {
            i12 = storeStickersKeywordSticker.stickerId;
        }
        return storeStickersKeywordSticker.copy(i11, i12);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPackId() {
        return this.packId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStickerId() {
        return this.stickerId;
    }

    @NotNull
    public final StoreStickersKeywordSticker copy(int packId, int stickerId) {
        return new StoreStickersKeywordSticker(packId, stickerId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreStickersKeywordSticker)) {
            return false;
        }
        StoreStickersKeywordSticker storeStickersKeywordSticker = (StoreStickersKeywordSticker) other;
        return this.packId == storeStickersKeywordSticker.packId && this.stickerId == storeStickersKeywordSticker.stickerId;
    }

    public final int getPackId() {
        return this.packId;
    }

    public final int getStickerId() {
        return this.stickerId;
    }

    public int hashCode() {
        return (this.packId * 31) + this.stickerId;
    }

    @NotNull
    public String toString() {
        return "StoreStickersKeywordSticker(packId=" + this.packId + ", stickerId=" + this.stickerId + ")";
    }
}
