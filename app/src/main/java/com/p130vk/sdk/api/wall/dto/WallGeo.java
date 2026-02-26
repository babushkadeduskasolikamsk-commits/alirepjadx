package com.p130vk.sdk.api.wall.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BasePlace;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallGeo;", "", "coordinates", "", "place", "Lcom/vk/sdk/api/base/dto/BasePlace;", "showmap", "", "type", "Lcom/vk/sdk/api/wall/dto/WallGeo$Type;", "(Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePlace;Ljava/lang/Integer;Lcom/vk/sdk/api/wall/dto/WallGeo$Type;)V", "getCoordinates", "()Ljava/lang/String;", "getPlace", "()Lcom/vk/sdk/api/base/dto/BasePlace;", "getShowmap", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "()Lcom/vk/sdk/api/wall/dto/WallGeo$Type;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePlace;Ljava/lang/Integer;Lcom/vk/sdk/api/wall/dto/WallGeo$Type;)Lcom/vk/sdk/api/wall/dto/WallGeo;", "equals", "", "other", "hashCode", "toString", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WallGeo {

    @SerializedName("coordinates")
    @Nullable
    private final String coordinates;

    @SerializedName("place")
    @Nullable
    private final BasePlace place;

    @SerializedName("showmap")
    @Nullable
    private final Integer showmap;

    @SerializedName("type")
    @Nullable
    private final Type type;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallGeo$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PLACE", "POINT", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum Type {
        PLACE("place"),
        POINT("point");


        @NotNull
        private final String value;

        Type(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public WallGeo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ WallGeo copy$default(WallGeo wallGeo, String str, BasePlace basePlace, Integer num, Type type, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = wallGeo.coordinates;
        }
        if ((i11 & 2) != 0) {
            basePlace = wallGeo.place;
        }
        if ((i11 & 4) != 0) {
            num = wallGeo.showmap;
        }
        if ((i11 & 8) != 0) {
            type = wallGeo.type;
        }
        return wallGeo.copy(str, basePlace, num, type);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCoordinates() {
        return this.coordinates;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final BasePlace getPlace() {
        return this.place;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getShowmap() {
        return this.showmap;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final WallGeo copy(@Nullable String coordinates, @Nullable BasePlace place, @Nullable Integer showmap, @Nullable Type type) {
        return new WallGeo(coordinates, place, showmap, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WallGeo)) {
            return false;
        }
        WallGeo wallGeo = (WallGeo) other;
        return Intrinsics.areEqual(this.coordinates, wallGeo.coordinates) && Intrinsics.areEqual(this.place, wallGeo.place) && Intrinsics.areEqual(this.showmap, wallGeo.showmap) && this.type == wallGeo.type;
    }

    @Nullable
    public final String getCoordinates() {
        return this.coordinates;
    }

    @Nullable
    public final BasePlace getPlace() {
        return this.place;
    }

    @Nullable
    public final Integer getShowmap() {
        return this.showmap;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.coordinates;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        BasePlace basePlace = this.place;
        int iHashCode2 = (iHashCode + (basePlace == null ? 0 : basePlace.hashCode())) * 31;
        Integer num = this.showmap;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Type type = this.type;
        return iHashCode3 + (type != null ? type.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WallGeo(coordinates=" + this.coordinates + ", place=" + this.place + ", showmap=" + this.showmap + ", type=" + this.type + ")";
    }

    public WallGeo(@Nullable String str, @Nullable BasePlace basePlace, @Nullable Integer num, @Nullable Type type) {
        this.coordinates = str;
        this.place = basePlace;
        this.showmap = num;
        this.type = type;
    }

    public /* synthetic */ WallGeo(String str, BasePlace basePlace, Integer num, Type type, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : basePlace, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : type);
    }
}
