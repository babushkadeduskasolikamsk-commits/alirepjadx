package com.p130vk.sdk.api.users.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJP\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersMilitary;", "", "countryId", "", "unit", "", "unitId", "from", "id", "until", "(ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCountryId", "()I", "getFrom", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "getUnit", "()Ljava/lang/String;", "getUnitId", "getUntil", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/users/dto/UsersMilitary;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersMilitary {

    @SerializedName("country_id")
    private final int countryId;

    @SerializedName("from")
    @Nullable
    private final Integer from;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("unit")
    @NotNull
    private final String unit;

    @SerializedName("unit_id")
    private final int unitId;

    @SerializedName("until")
    @Nullable
    private final Integer until;

    public UsersMilitary(int i11, @NotNull String unit, int i12, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.countryId = i11;
        this.unit = unit;
        this.unitId = i12;
        this.from = num;
        this.id = num2;
        this.until = num3;
    }

    public static /* synthetic */ UsersMilitary copy$default(UsersMilitary usersMilitary, int i11, String str, int i12, Integer num, Integer num2, Integer num3, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = usersMilitary.countryId;
        }
        if ((i13 & 2) != 0) {
            str = usersMilitary.unit;
        }
        if ((i13 & 4) != 0) {
            i12 = usersMilitary.unitId;
        }
        if ((i13 & 8) != 0) {
            num = usersMilitary.from;
        }
        if ((i13 & 16) != 0) {
            num2 = usersMilitary.id;
        }
        if ((i13 & 32) != 0) {
            num3 = usersMilitary.until;
        }
        Integer num4 = num2;
        Integer num5 = num3;
        return usersMilitary.copy(i11, str, i12, num, num4, num5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCountryId() {
        return this.countryId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    /* renamed from: component3, reason: from getter */
    public final int getUnitId() {
        return this.unitId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getFrom() {
        return this.from;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getUntil() {
        return this.until;
    }

    @NotNull
    public final UsersMilitary copy(int countryId, @NotNull String unit, int unitId, @Nullable Integer from, @Nullable Integer id2, @Nullable Integer until) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new UsersMilitary(countryId, unit, unitId, from, id2, until);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsersMilitary)) {
            return false;
        }
        UsersMilitary usersMilitary = (UsersMilitary) other;
        return this.countryId == usersMilitary.countryId && Intrinsics.areEqual(this.unit, usersMilitary.unit) && this.unitId == usersMilitary.unitId && Intrinsics.areEqual(this.from, usersMilitary.from) && Intrinsics.areEqual(this.id, usersMilitary.id) && Intrinsics.areEqual(this.until, usersMilitary.until);
    }

    public final int getCountryId() {
        return this.countryId;
    }

    @Nullable
    public final Integer getFrom() {
        return this.from;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @NotNull
    public final String getUnit() {
        return this.unit;
    }

    public final int getUnitId() {
        return this.unitId;
    }

    @Nullable
    public final Integer getUntil() {
        return this.until;
    }

    public int hashCode() {
        int iHashCode = ((((this.countryId * 31) + this.unit.hashCode()) * 31) + this.unitId) * 31;
        Integer num = this.from;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.id;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.until;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UsersMilitary(countryId=" + this.countryId + ", unit=" + this.unit + ", unitId=" + this.unitId + ", from=" + this.from + ", id=" + this.id + ", until=" + this.until + ")";
    }

    public /* synthetic */ UsersMilitary(int i11, String str, int i12, Integer num, Integer num2, Integer num3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, i12, (i13 & 8) != 0 ? null : num, (i13 & 16) != 0 ? null : num2, (i13 & 32) != 0 ? null : num3);
    }
}
