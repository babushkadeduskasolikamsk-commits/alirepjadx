package com.p130vk.sdk.api.stories.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, m57991d2 = {"Lcom/vk/sdk/api/stories/dto/StoriesGetViewersExtendedV5115Response;", "", "count", "", "items", "", "Lcom/vk/sdk/api/stories/dto/StoriesViewersItem;", "hiddenReason", "", "nextFrom", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getCount", "()I", "getHiddenReason", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getNextFrom", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StoriesGetViewersExtendedV5115Response {

    @SerializedName("count")
    private final int count;

    @SerializedName("hidden_reason")
    @Nullable
    private final String hiddenReason;

    @SerializedName("items")
    @NotNull
    private final List<StoriesViewersItem> items;

    @SerializedName("next_from")
    @Nullable
    private final String nextFrom;

    public StoriesGetViewersExtendedV5115Response(int i11, @NotNull List<StoriesViewersItem> items, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.count = i11;
        this.items = items;
        this.hiddenReason = str;
        this.nextFrom = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoriesGetViewersExtendedV5115Response copy$default(StoriesGetViewersExtendedV5115Response storiesGetViewersExtendedV5115Response, int i11, List list, String str, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = storiesGetViewersExtendedV5115Response.count;
        }
        if ((i12 & 2) != 0) {
            list = storiesGetViewersExtendedV5115Response.items;
        }
        if ((i12 & 4) != 0) {
            str = storiesGetViewersExtendedV5115Response.hiddenReason;
        }
        if ((i12 & 8) != 0) {
            str2 = storiesGetViewersExtendedV5115Response.nextFrom;
        }
        return storiesGetViewersExtendedV5115Response.copy(i11, list, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<StoriesViewersItem> component2() {
        return this.items;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getHiddenReason() {
        return this.hiddenReason;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getNextFrom() {
        return this.nextFrom;
    }

    @NotNull
    public final StoriesGetViewersExtendedV5115Response copy(int count, @NotNull List<StoriesViewersItem> items, @Nullable String hiddenReason, @Nullable String nextFrom) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new StoriesGetViewersExtendedV5115Response(count, items, hiddenReason, nextFrom);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesGetViewersExtendedV5115Response)) {
            return false;
        }
        StoriesGetViewersExtendedV5115Response storiesGetViewersExtendedV5115Response = (StoriesGetViewersExtendedV5115Response) other;
        return this.count == storiesGetViewersExtendedV5115Response.count && Intrinsics.areEqual(this.items, storiesGetViewersExtendedV5115Response.items) && Intrinsics.areEqual(this.hiddenReason, storiesGetViewersExtendedV5115Response.hiddenReason) && Intrinsics.areEqual(this.nextFrom, storiesGetViewersExtendedV5115Response.nextFrom);
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final String getHiddenReason() {
        return this.hiddenReason;
    }

    @NotNull
    public final List<StoriesViewersItem> getItems() {
        return this.items;
    }

    @Nullable
    public final String getNextFrom() {
        return this.nextFrom;
    }

    public int hashCode() {
        int iHashCode = ((this.count * 31) + this.items.hashCode()) * 31;
        String str = this.hiddenReason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nextFrom;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StoriesGetViewersExtendedV5115Response(count=" + this.count + ", items=" + this.items + ", hiddenReason=" + this.hiddenReason + ", nextFrom=" + this.nextFrom + ")";
    }

    public /* synthetic */ StoriesGetViewersExtendedV5115Response(int i11, List list, String str, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2);
    }
}
