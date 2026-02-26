package com.p130vk.sdk.api.discover.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m57991d2 = {"Lcom/vk/sdk/api/discover/dto/DiscoverCarouselItem;", "", "button", "Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButton;", "description", "Lcom/vk/sdk/api/discover/dto/DiscoverCarouselItemDescription;", ShareConstants.SHARE_TITLE, "", "images", "", "Lcom/vk/sdk/api/base/dto/BaseImage;", "(Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButton;Lcom/vk/sdk/api/discover/dto/DiscoverCarouselItemDescription;Ljava/lang/String;Ljava/util/List;)V", "getButton", "()Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButton;", "getDescription", "()Lcom/vk/sdk/api/discover/dto/DiscoverCarouselItemDescription;", "getImages", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DiscoverCarouselItem {

    @SerializedName("button")
    @NotNull
    private final DiscoverCarouselButton button;

    @SerializedName("description")
    @NotNull
    private final DiscoverCarouselItemDescription description;

    @SerializedName("images")
    @Nullable
    private final List<BaseImage> images;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    public DiscoverCarouselItem(@NotNull DiscoverCarouselButton button, @NotNull DiscoverCarouselItemDescription description, @NotNull String title, @Nullable List<BaseImage> list) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        this.button = button;
        this.description = description;
        this.title = title;
        this.images = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoverCarouselItem copy$default(DiscoverCarouselItem discoverCarouselItem, DiscoverCarouselButton discoverCarouselButton, DiscoverCarouselItemDescription discoverCarouselItemDescription, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            discoverCarouselButton = discoverCarouselItem.button;
        }
        if ((i11 & 2) != 0) {
            discoverCarouselItemDescription = discoverCarouselItem.description;
        }
        if ((i11 & 4) != 0) {
            str = discoverCarouselItem.title;
        }
        if ((i11 & 8) != 0) {
            list = discoverCarouselItem.images;
        }
        return discoverCarouselItem.copy(discoverCarouselButton, discoverCarouselItemDescription, str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DiscoverCarouselButton getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DiscoverCarouselItemDescription getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<BaseImage> component4() {
        return this.images;
    }

    @NotNull
    public final DiscoverCarouselItem copy(@NotNull DiscoverCarouselButton button, @NotNull DiscoverCarouselItemDescription description, @NotNull String title, @Nullable List<BaseImage> images) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        return new DiscoverCarouselItem(button, description, title, images);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoverCarouselItem)) {
            return false;
        }
        DiscoverCarouselItem discoverCarouselItem = (DiscoverCarouselItem) other;
        return Intrinsics.areEqual(this.button, discoverCarouselItem.button) && Intrinsics.areEqual(this.description, discoverCarouselItem.description) && Intrinsics.areEqual(this.title, discoverCarouselItem.title) && Intrinsics.areEqual(this.images, discoverCarouselItem.images);
    }

    @NotNull
    public final DiscoverCarouselButton getButton() {
        return this.button;
    }

    @NotNull
    public final DiscoverCarouselItemDescription getDescription() {
        return this.description;
    }

    @Nullable
    public final List<BaseImage> getImages() {
        return this.images;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.button.hashCode() * 31) + this.description.hashCode()) * 31) + this.title.hashCode()) * 31;
        List<BaseImage> list = this.images;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "DiscoverCarouselItem(button=" + this.button + ", description=" + this.description + ", title=" + this.title + ", images=" + this.images + ")";
    }

    public /* synthetic */ DiscoverCarouselItem(DiscoverCarouselButton discoverCarouselButton, DiscoverCarouselItemDescription discoverCarouselItemDescription, String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(discoverCarouselButton, discoverCarouselItemDescription, str, (i11 & 8) != 0 ? null : list);
    }
}
