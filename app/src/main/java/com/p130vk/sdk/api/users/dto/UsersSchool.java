package com.p130vk.sdk.api.users.dto;

import com.aliexpress.framework.pojo.MailingAddress;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0092\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001d\u0010\u0011¨\u00060"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersSchool;", "", MailingAddress.NEED_UPDATE_CITY, "", "class", "", "country", "id", "name", "type", "typeStr", "yearFrom", "yearGraduated", "yearTo", "speciality", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getCity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getClass", "()Ljava/lang/String;", "getCountry", "getId", "getName", "getSpeciality", "getType", "getTypeStr", "getYearFrom", "getYearGraduated", "getYearTo", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/vk/sdk/api/users/dto/UsersSchool;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersSchool {

    @SerializedName(MailingAddress.NEED_UPDATE_CITY)
    @Nullable
    private final Integer city;

    @SerializedName("class")
    @Nullable
    private final String class;

    @SerializedName("country")
    @Nullable
    private final Integer country;

    @SerializedName("id")
    @Nullable
    private final String id;

    @SerializedName("name")
    @Nullable
    private final String name;

    @SerializedName("speciality")
    @Nullable
    private final String speciality;

    @SerializedName("type")
    @Nullable
    private final Integer type;

    @SerializedName("type_str")
    @Nullable
    private final String typeStr;

    @SerializedName("year_from")
    @Nullable
    private final Integer yearFrom;

    @SerializedName("year_graduated")
    @Nullable
    private final Integer yearGraduated;

    @SerializedName("year_to")
    @Nullable
    private final Integer yearTo;

    public UsersSchool() {
        this(null, null, null, null, null, null, null, null, null, null, null, UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null);
    }

    public static /* synthetic */ UsersSchool copy$default(UsersSchool usersSchool, Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, Integer num4, Integer num5, Integer num6, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = usersSchool.city;
        }
        if ((i11 & 2) != 0) {
            str = usersSchool.class;
        }
        if ((i11 & 4) != 0) {
            num2 = usersSchool.country;
        }
        if ((i11 & 8) != 0) {
            str2 = usersSchool.id;
        }
        if ((i11 & 16) != 0) {
            str3 = usersSchool.name;
        }
        if ((i11 & 32) != 0) {
            num3 = usersSchool.type;
        }
        if ((i11 & 64) != 0) {
            str4 = usersSchool.typeStr;
        }
        if ((i11 & 128) != 0) {
            num4 = usersSchool.yearFrom;
        }
        if ((i11 & 256) != 0) {
            num5 = usersSchool.yearGraduated;
        }
        if ((i11 & 512) != 0) {
            num6 = usersSchool.yearTo;
        }
        if ((i11 & 1024) != 0) {
            str5 = usersSchool.speciality;
        }
        Integer num7 = num6;
        String str6 = str5;
        Integer num8 = num4;
        Integer num9 = num5;
        Integer num10 = num3;
        String str7 = str4;
        String str8 = str3;
        Integer num11 = num2;
        return usersSchool.copy(num, str, num11, str2, str8, num10, str7, num8, num9, num7, str6);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getCity() {
        return this.city;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getYearTo() {
        return this.yearTo;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getSpeciality() {
        return this.speciality;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getClass() {
        return this.class;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getCountry() {
        return this.country;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getTypeStr() {
        return this.typeStr;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getYearFrom() {
        return this.yearFrom;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getYearGraduated() {
        return this.yearGraduated;
    }

    @NotNull
    public final UsersSchool copy(@Nullable Integer city, @Nullable String str, @Nullable Integer country, @Nullable String id2, @Nullable String name, @Nullable Integer type, @Nullable String typeStr, @Nullable Integer yearFrom, @Nullable Integer yearGraduated, @Nullable Integer yearTo, @Nullable String speciality) {
        return new UsersSchool(city, str, country, id2, name, type, typeStr, yearFrom, yearGraduated, yearTo, speciality);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsersSchool)) {
            return false;
        }
        UsersSchool usersSchool = (UsersSchool) other;
        return Intrinsics.areEqual(this.city, usersSchool.city) && Intrinsics.areEqual(this.class, usersSchool.class) && Intrinsics.areEqual(this.country, usersSchool.country) && Intrinsics.areEqual(this.id, usersSchool.id) && Intrinsics.areEqual(this.name, usersSchool.name) && Intrinsics.areEqual(this.type, usersSchool.type) && Intrinsics.areEqual(this.typeStr, usersSchool.typeStr) && Intrinsics.areEqual(this.yearFrom, usersSchool.yearFrom) && Intrinsics.areEqual(this.yearGraduated, usersSchool.yearGraduated) && Intrinsics.areEqual(this.yearTo, usersSchool.yearTo) && Intrinsics.areEqual(this.speciality, usersSchool.speciality);
    }

    @Nullable
    public final Integer getCity() {
        return this.city;
    }

    @Nullable
    public final String getClass() {
        return this.class;
    }

    @Nullable
    public final Integer getCountry() {
        return this.country;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSpeciality() {
        return this.speciality;
    }

    @Nullable
    public final Integer getType() {
        return this.type;
    }

    @Nullable
    public final String getTypeStr() {
        return this.typeStr;
    }

    @Nullable
    public final Integer getYearFrom() {
        return this.yearFrom;
    }

    @Nullable
    public final Integer getYearGraduated() {
        return this.yearGraduated;
    }

    @Nullable
    public final Integer getYearTo() {
        return this.yearTo;
    }

    public int hashCode() {
        Integer num = this.city;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.class;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.country;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.type;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.typeStr;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.yearFrom;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.yearGraduated;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.yearTo;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str5 = this.speciality;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UsersSchool(city=" + this.city + ", class=" + this.class + ", country=" + this.country + ", id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", typeStr=" + this.typeStr + ", yearFrom=" + this.yearFrom + ", yearGraduated=" + this.yearGraduated + ", yearTo=" + this.yearTo + ", speciality=" + this.speciality + ")";
    }

    public UsersSchool(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable String str2, @Nullable String str3, @Nullable Integer num3, @Nullable String str4, @Nullable Integer num4, @Nullable Integer num5, @Nullable Integer num6, @Nullable String str5) {
        this.city = num;
        this.class = str;
        this.country = num2;
        this.id = str2;
        this.name = str3;
        this.type = num3;
        this.typeStr = str4;
        this.yearFrom = num4;
        this.yearGraduated = num5;
        this.yearTo = num6;
        this.speciality = str5;
    }

    public /* synthetic */ UsersSchool(Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, Integer num4, Integer num5, Integer num6, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : num3, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : num4, (i11 & 256) != 0 ? null : num5, (i11 & 512) != 0 ? null : num6, (i11 & 1024) != 0 ? null : str5);
    }
}
