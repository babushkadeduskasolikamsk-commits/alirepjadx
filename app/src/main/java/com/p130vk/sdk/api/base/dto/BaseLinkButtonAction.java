package com.p130vk.sdk.api.base.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, m57991d2 = {"Lcom/vk/sdk/api/base/dto/BaseLinkButtonAction;", "", "type", "Lcom/vk/sdk/api/base/dto/BaseLinkButtonActionType;", "url", "", "consumeReason", "(Lcom/vk/sdk/api/base/dto/BaseLinkButtonActionType;Ljava/lang/String;Ljava/lang/String;)V", "getConsumeReason", "()Ljava/lang/String;", "getType", "()Lcom/vk/sdk/api/base/dto/BaseLinkButtonActionType;", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BaseLinkButtonAction {

    @SerializedName("consume_reason")
    @Nullable
    private final String consumeReason;

    @SerializedName("type")
    @NotNull
    private final BaseLinkButtonActionType type;

    @SerializedName("url")
    @Nullable
    private final String url;

    public BaseLinkButtonAction(@NotNull BaseLinkButtonActionType type, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.url = str;
        this.consumeReason = str2;
    }

    public static /* synthetic */ BaseLinkButtonAction copy$default(BaseLinkButtonAction baseLinkButtonAction, BaseLinkButtonActionType baseLinkButtonActionType, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            baseLinkButtonActionType = baseLinkButtonAction.type;
        }
        if ((i11 & 2) != 0) {
            str = baseLinkButtonAction.url;
        }
        if ((i11 & 4) != 0) {
            str2 = baseLinkButtonAction.consumeReason;
        }
        return baseLinkButtonAction.copy(baseLinkButtonActionType, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final BaseLinkButtonActionType getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getConsumeReason() {
        return this.consumeReason;
    }

    @NotNull
    public final BaseLinkButtonAction copy(@NotNull BaseLinkButtonActionType type, @Nullable String url, @Nullable String consumeReason) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new BaseLinkButtonAction(type, url, consumeReason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseLinkButtonAction)) {
            return false;
        }
        BaseLinkButtonAction baseLinkButtonAction = (BaseLinkButtonAction) other;
        return this.type == baseLinkButtonAction.type && Intrinsics.areEqual(this.url, baseLinkButtonAction.url) && Intrinsics.areEqual(this.consumeReason, baseLinkButtonAction.consumeReason);
    }

    @Nullable
    public final String getConsumeReason() {
        return this.consumeReason;
    }

    @NotNull
    public final BaseLinkButtonActionType getType() {
        return this.type;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.consumeReason;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaseLinkButtonAction(type=" + this.type + ", url=" + this.url + ", consumeReason=" + this.consumeReason + ")";
    }

    public /* synthetic */ BaseLinkButtonAction(BaseLinkButtonActionType baseLinkButtonActionType, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseLinkButtonActionType, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
    }
}
