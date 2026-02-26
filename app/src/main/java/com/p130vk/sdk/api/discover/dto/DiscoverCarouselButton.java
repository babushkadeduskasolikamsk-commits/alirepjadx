package com.p130vk.sdk.api.discover.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m57991d2 = {"Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButton;", "", "action", "Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButtonAction;", ShareConstants.SHARE_TITLE, "", "style", "Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButtonType;", "(Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButtonAction;Ljava/lang/String;Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButtonType;)V", "getAction", "()Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButtonAction;", "getStyle", "()Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButtonType;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DiscoverCarouselButton {

    @SerializedName("action")
    @NotNull
    private final DiscoverCarouselButtonAction action;

    @SerializedName("style")
    @Nullable
    private final DiscoverCarouselButtonType style;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    public DiscoverCarouselButton(@NotNull DiscoverCarouselButtonAction action, @NotNull String title, @Nullable DiscoverCarouselButtonType discoverCarouselButtonType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(title, "title");
        this.action = action;
        this.title = title;
        this.style = discoverCarouselButtonType;
    }

    public static /* synthetic */ DiscoverCarouselButton copy$default(DiscoverCarouselButton discoverCarouselButton, DiscoverCarouselButtonAction discoverCarouselButtonAction, String str, DiscoverCarouselButtonType discoverCarouselButtonType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            discoverCarouselButtonAction = discoverCarouselButton.action;
        }
        if ((i11 & 2) != 0) {
            str = discoverCarouselButton.title;
        }
        if ((i11 & 4) != 0) {
            discoverCarouselButtonType = discoverCarouselButton.style;
        }
        return discoverCarouselButton.copy(discoverCarouselButtonAction, str, discoverCarouselButtonType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DiscoverCarouselButtonAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final DiscoverCarouselButtonType getStyle() {
        return this.style;
    }

    @NotNull
    public final DiscoverCarouselButton copy(@NotNull DiscoverCarouselButtonAction action, @NotNull String title, @Nullable DiscoverCarouselButtonType style) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(title, "title");
        return new DiscoverCarouselButton(action, title, style);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoverCarouselButton)) {
            return false;
        }
        DiscoverCarouselButton discoverCarouselButton = (DiscoverCarouselButton) other;
        return Intrinsics.areEqual(this.action, discoverCarouselButton.action) && Intrinsics.areEqual(this.title, discoverCarouselButton.title) && this.style == discoverCarouselButton.style;
    }

    @NotNull
    public final DiscoverCarouselButtonAction getAction() {
        return this.action;
    }

    @Nullable
    public final DiscoverCarouselButtonType getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.action.hashCode() * 31) + this.title.hashCode()) * 31;
        DiscoverCarouselButtonType discoverCarouselButtonType = this.style;
        return iHashCode + (discoverCarouselButtonType == null ? 0 : discoverCarouselButtonType.hashCode());
    }

    @NotNull
    public String toString() {
        return "DiscoverCarouselButton(action=" + this.action + ", title=" + this.title + ", style=" + this.style + ")";
    }

    public /* synthetic */ DiscoverCarouselButton(DiscoverCarouselButtonAction discoverCarouselButtonAction, String str, DiscoverCarouselButtonType discoverCarouselButtonType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(discoverCarouselButtonAction, str, (i11 & 4) != 0 ? null : discoverCarouselButtonType);
    }
}
