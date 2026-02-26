package com.p130vk.sdk.api.database.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, m57991d2 = {"Lcom/vk/sdk/api/database/dto/DatabaseCity;", "", "id", "", ShareConstants.SHARE_TITLE, "", "area", "region", "important", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;)V", "getArea", "()Ljava/lang/String;", "getId", "()I", "getImportant", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getRegion", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DatabaseCity {

    @SerializedName("area")
    @Nullable
    private final String area;

    @SerializedName("id")
    private final int id;

    @SerializedName("important")
    @Nullable
    private final BaseBoolInt important;

    @SerializedName("region")
    @Nullable
    private final String region;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    public DatabaseCity(int i11, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable BaseBoolInt baseBoolInt) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = i11;
        this.title = title;
        this.area = str;
        this.region = str2;
        this.important = baseBoolInt;
    }

    public static /* synthetic */ DatabaseCity copy$default(DatabaseCity databaseCity, int i11, String str, String str2, String str3, BaseBoolInt baseBoolInt, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = databaseCity.id;
        }
        if ((i12 & 2) != 0) {
            str = databaseCity.title;
        }
        if ((i12 & 4) != 0) {
            str2 = databaseCity.area;
        }
        if ((i12 & 8) != 0) {
            str3 = databaseCity.region;
        }
        if ((i12 & 16) != 0) {
            baseBoolInt = databaseCity.important;
        }
        BaseBoolInt baseBoolInt2 = baseBoolInt;
        String str4 = str2;
        return databaseCity.copy(i11, str, str4, str3, baseBoolInt2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final BaseBoolInt getImportant() {
        return this.important;
    }

    @NotNull
    public final DatabaseCity copy(int id2, @NotNull String title, @Nullable String area, @Nullable String region, @Nullable BaseBoolInt important) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new DatabaseCity(id2, title, area, region, important);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCity)) {
            return false;
        }
        DatabaseCity databaseCity = (DatabaseCity) other;
        return this.id == databaseCity.id && Intrinsics.areEqual(this.title, databaseCity.title) && Intrinsics.areEqual(this.area, databaseCity.area) && Intrinsics.areEqual(this.region, databaseCity.region) && this.important == databaseCity.important;
    }

    @Nullable
    public final String getArea() {
        return this.area;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final BaseBoolInt getImportant() {
        return this.important;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.id * 31) + this.title.hashCode()) * 31;
        String str = this.area;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.region;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.important;
        return iHashCode3 + (baseBoolInt != null ? baseBoolInt.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DatabaseCity(id=" + this.id + ", title=" + this.title + ", area=" + this.area + ", region=" + this.region + ", important=" + this.important + ")";
    }

    public /* synthetic */ DatabaseCity(int i11, String str, String str2, String str3, BaseBoolInt baseBoolInt, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? null : str3, (i12 & 16) != 0 ? null : baseBoolInt);
    }
}
