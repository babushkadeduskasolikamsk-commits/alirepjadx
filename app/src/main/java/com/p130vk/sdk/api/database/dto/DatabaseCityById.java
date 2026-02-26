package com.p130vk.sdk.api.database.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m57991d2 = {"Lcom/vk/sdk/api/database/dto/DatabaseCityById;", "", "id", "", ShareConstants.SHARE_TITLE, "", "(ILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DatabaseCityById {

    @SerializedName("id")
    private final int id;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    public DatabaseCityById(int i11, @NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = i11;
        this.title = title;
    }

    public static /* synthetic */ DatabaseCityById copy$default(DatabaseCityById databaseCityById, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = databaseCityById.id;
        }
        if ((i12 & 2) != 0) {
            str = databaseCityById.title;
        }
        return databaseCityById.copy(i11, str);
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

    @NotNull
    public final DatabaseCityById copy(int id2, @NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new DatabaseCityById(id2, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCityById)) {
            return false;
        }
        DatabaseCityById databaseCityById = (DatabaseCityById) other;
        return this.id == databaseCityById.id && Intrinsics.areEqual(this.title, databaseCityById.title);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.id * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseCityById(id=" + this.id + ", title=" + this.title + ")";
    }
}
