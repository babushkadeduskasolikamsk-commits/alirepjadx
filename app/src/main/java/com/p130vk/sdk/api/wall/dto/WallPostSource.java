package com.p130vk.sdk.api.wall.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseLink;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallPostSource;", "", "data", "", "platform", "type", "Lcom/vk/sdk/api/wall/dto/WallPostSourceType;", "url", "link", "Lcom/vk/sdk/api/base/dto/BaseLink;", "(Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/wall/dto/WallPostSourceType;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLink;)V", "getData", "()Ljava/lang/String;", "getLink", "()Lcom/vk/sdk/api/base/dto/BaseLink;", "getPlatform", "getType", "()Lcom/vk/sdk/api/wall/dto/WallPostSourceType;", "getUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WallPostSource {

    @SerializedName("data")
    @Nullable
    private final String data;

    @SerializedName("link")
    @Nullable
    private final BaseLink link;

    @SerializedName("platform")
    @Nullable
    private final String platform;

    @SerializedName("type")
    @Nullable
    private final WallPostSourceType type;

    @SerializedName("url")
    @Nullable
    private final String url;

    public WallPostSource() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ WallPostSource copy$default(WallPostSource wallPostSource, String str, String str2, WallPostSourceType wallPostSourceType, String str3, BaseLink baseLink, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = wallPostSource.data;
        }
        if ((i11 & 2) != 0) {
            str2 = wallPostSource.platform;
        }
        if ((i11 & 4) != 0) {
            wallPostSourceType = wallPostSource.type;
        }
        if ((i11 & 8) != 0) {
            str3 = wallPostSource.url;
        }
        if ((i11 & 16) != 0) {
            baseLink = wallPostSource.link;
        }
        BaseLink baseLink2 = baseLink;
        WallPostSourceType wallPostSourceType2 = wallPostSourceType;
        return wallPostSource.copy(str, str2, wallPostSourceType2, str3, baseLink2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getData() {
        return this.data;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final WallPostSourceType getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final BaseLink getLink() {
        return this.link;
    }

    @NotNull
    public final WallPostSource copy(@Nullable String data, @Nullable String platform, @Nullable WallPostSourceType type, @Nullable String url, @Nullable BaseLink link) {
        return new WallPostSource(data, platform, type, url, link);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WallPostSource)) {
            return false;
        }
        WallPostSource wallPostSource = (WallPostSource) other;
        return Intrinsics.areEqual(this.data, wallPostSource.data) && Intrinsics.areEqual(this.platform, wallPostSource.platform) && this.type == wallPostSource.type && Intrinsics.areEqual(this.url, wallPostSource.url) && Intrinsics.areEqual(this.link, wallPostSource.link);
    }

    @Nullable
    public final String getData() {
        return this.data;
    }

    @Nullable
    public final BaseLink getLink() {
        return this.link;
    }

    @Nullable
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final WallPostSourceType getType() {
        return this.type;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.data;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.platform;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        WallPostSourceType wallPostSourceType = this.type;
        int iHashCode3 = (iHashCode2 + (wallPostSourceType == null ? 0 : wallPostSourceType.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BaseLink baseLink = this.link;
        return iHashCode4 + (baseLink != null ? baseLink.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WallPostSource(data=" + this.data + ", platform=" + this.platform + ", type=" + this.type + ", url=" + this.url + ", link=" + this.link + ")";
    }

    public WallPostSource(@Nullable String str, @Nullable String str2, @Nullable WallPostSourceType wallPostSourceType, @Nullable String str3, @Nullable BaseLink baseLink) {
        this.data = str;
        this.platform = str2;
        this.type = wallPostSourceType;
        this.url = str3;
        this.link = baseLink;
    }

    public /* synthetic */ WallPostSource(String str, String str2, WallPostSourceType wallPostSourceType, String str3, BaseLink baseLink, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : wallPostSourceType, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : baseLink);
    }
}
