package com.p130vk.sdk.api.aliexpress.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m57991d2 = {"Lcom/vk/sdk/api/aliexpress/dto/AliexpressBlockPanel;", "", ShareConstants.SHARE_TITLE, "", "subtitle", "photo62", "photo124", "photo186", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhoto124", "()Ljava/lang/String;", "getPhoto186", "getPhoto62", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AliexpressBlockPanel {

    @SerializedName("photo_124")
    @Nullable
    private final String photo124;

    @SerializedName("photo_186")
    @Nullable
    private final String photo186;

    @SerializedName("photo_62")
    @Nullable
    private final String photo62;

    @SerializedName("subtitle")
    @Nullable
    private final String subtitle;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    public AliexpressBlockPanel(@NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.subtitle = str;
        this.photo62 = str2;
        this.photo124 = str3;
        this.photo186 = str4;
    }

    public static /* synthetic */ AliexpressBlockPanel copy$default(AliexpressBlockPanel aliexpressBlockPanel, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aliexpressBlockPanel.title;
        }
        if ((i11 & 2) != 0) {
            str2 = aliexpressBlockPanel.subtitle;
        }
        if ((i11 & 4) != 0) {
            str3 = aliexpressBlockPanel.photo62;
        }
        if ((i11 & 8) != 0) {
            str4 = aliexpressBlockPanel.photo124;
        }
        if ((i11 & 16) != 0) {
            str5 = aliexpressBlockPanel.photo186;
        }
        String str6 = str5;
        String str7 = str3;
        return aliexpressBlockPanel.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPhoto62() {
        return this.photo62;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getPhoto124() {
        return this.photo124;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getPhoto186() {
        return this.photo186;
    }

    @NotNull
    public final AliexpressBlockPanel copy(@NotNull String title, @Nullable String subtitle, @Nullable String photo62, @Nullable String photo124, @Nullable String photo186) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new AliexpressBlockPanel(title, subtitle, photo62, photo124, photo186);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AliexpressBlockPanel)) {
            return false;
        }
        AliexpressBlockPanel aliexpressBlockPanel = (AliexpressBlockPanel) other;
        return Intrinsics.areEqual(this.title, aliexpressBlockPanel.title) && Intrinsics.areEqual(this.subtitle, aliexpressBlockPanel.subtitle) && Intrinsics.areEqual(this.photo62, aliexpressBlockPanel.photo62) && Intrinsics.areEqual(this.photo124, aliexpressBlockPanel.photo124) && Intrinsics.areEqual(this.photo186, aliexpressBlockPanel.photo186);
    }

    @Nullable
    public final String getPhoto124() {
        return this.photo124;
    }

    @Nullable
    public final String getPhoto186() {
        return this.photo186;
    }

    @Nullable
    public final String getPhoto62() {
        return this.photo62;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.photo62;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photo124;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.photo186;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AliexpressBlockPanel(title=" + this.title + ", subtitle=" + this.subtitle + ", photo62=" + this.photo62 + ", photo124=" + this.photo124 + ", photo186=" + this.photo186 + ")";
    }

    public /* synthetic */ AliexpressBlockPanel(String str, String str2, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5);
    }
}
