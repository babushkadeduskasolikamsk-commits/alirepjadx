package com.p130vk.sdk.api.store.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J@\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m57991d2 = {"Lcom/vk/sdk/api/store/dto/StoreGetStickersKeywordsResponse;", "", "count", "", "dictionary", "", "Lcom/vk/sdk/api/store/dto/StoreStickersKeyword;", "chunksCount", "chunksHash", "", "(ILjava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getChunksCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChunksHash", "()Ljava/lang/String;", "getCount", "()I", "getDictionary", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(ILjava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lcom/vk/sdk/api/store/dto/StoreGetStickersKeywordsResponse;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StoreGetStickersKeywordsResponse {

    @SerializedName("chunks_count")
    @Nullable
    private final Integer chunksCount;

    @SerializedName("chunks_hash")
    @Nullable
    private final String chunksHash;

    @SerializedName("count")
    private final int count;

    @SerializedName("dictionary")
    @NotNull
    private final List<StoreStickersKeyword> dictionary;

    public StoreGetStickersKeywordsResponse(int i11, @NotNull List<StoreStickersKeyword> dictionary, @Nullable Integer num, @Nullable String str) {
        Intrinsics.checkNotNullParameter(dictionary, "dictionary");
        this.count = i11;
        this.dictionary = dictionary;
        this.chunksCount = num;
        this.chunksHash = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreGetStickersKeywordsResponse copy$default(StoreGetStickersKeywordsResponse storeGetStickersKeywordsResponse, int i11, List list, Integer num, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = storeGetStickersKeywordsResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = storeGetStickersKeywordsResponse.dictionary;
        }
        if ((i12 & 4) != 0) {
            num = storeGetStickersKeywordsResponse.chunksCount;
        }
        if ((i12 & 8) != 0) {
            str = storeGetStickersKeywordsResponse.chunksHash;
        }
        return storeGetStickersKeywordsResponse.copy(i11, list, num, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<StoreStickersKeyword> component2() {
        return this.dictionary;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getChunksCount() {
        return this.chunksCount;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getChunksHash() {
        return this.chunksHash;
    }

    @NotNull
    public final StoreGetStickersKeywordsResponse copy(int count, @NotNull List<StoreStickersKeyword> dictionary, @Nullable Integer chunksCount, @Nullable String chunksHash) {
        Intrinsics.checkNotNullParameter(dictionary, "dictionary");
        return new StoreGetStickersKeywordsResponse(count, dictionary, chunksCount, chunksHash);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreGetStickersKeywordsResponse)) {
            return false;
        }
        StoreGetStickersKeywordsResponse storeGetStickersKeywordsResponse = (StoreGetStickersKeywordsResponse) other;
        return this.count == storeGetStickersKeywordsResponse.count && Intrinsics.areEqual(this.dictionary, storeGetStickersKeywordsResponse.dictionary) && Intrinsics.areEqual(this.chunksCount, storeGetStickersKeywordsResponse.chunksCount) && Intrinsics.areEqual(this.chunksHash, storeGetStickersKeywordsResponse.chunksHash);
    }

    @Nullable
    public final Integer getChunksCount() {
        return this.chunksCount;
    }

    @Nullable
    public final String getChunksHash() {
        return this.chunksHash;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<StoreStickersKeyword> getDictionary() {
        return this.dictionary;
    }

    public int hashCode() {
        int iHashCode = ((this.count * 31) + this.dictionary.hashCode()) * 31;
        Integer num = this.chunksCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.chunksHash;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StoreGetStickersKeywordsResponse(count=" + this.count + ", dictionary=" + this.dictionary + ", chunksCount=" + this.chunksCount + ", chunksHash=" + this.chunksHash + ")";
    }

    public /* synthetic */ StoreGetStickersKeywordsResponse(int i11, List list, Integer num, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, (i12 & 4) != 0 ? null : num, (i12 & 8) != 0 ? null : str);
    }
}
