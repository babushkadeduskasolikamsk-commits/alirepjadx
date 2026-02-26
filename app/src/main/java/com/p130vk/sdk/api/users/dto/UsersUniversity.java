package com.p130vk.sdk.api.users.dto;

import com.aliexpress.framework.pojo.MailingAddress;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u009e\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001a\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001c\u0010\u0012R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001d\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001f\u0010\u0012¨\u00063"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersUniversity;", "", "chair", "", "chairName", "", MailingAddress.NEED_UPDATE_CITY, "country", "educationForm", "educationStatus", "faculty", "facultyName", "graduation", "id", "name", "universityGroupId", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getChair", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChairName", "()Ljava/lang/String;", "getCity", "getCountry", "getEducationForm", "getEducationStatus", "getFaculty", "getFacultyName", "getGraduation", "getId", "getName", "getUniversityGroupId", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/vk/sdk/api/users/dto/UsersUniversity;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersUniversity {

    @SerializedName("chair")
    @Nullable
    private final Integer chair;

    @SerializedName("chair_name")
    @Nullable
    private final String chairName;

    @SerializedName(MailingAddress.NEED_UPDATE_CITY)
    @Nullable
    private final Integer city;

    @SerializedName("country")
    @Nullable
    private final Integer country;

    @SerializedName("education_form")
    @Nullable
    private final String educationForm;

    @SerializedName("education_status")
    @Nullable
    private final String educationStatus;

    @SerializedName("faculty")
    @Nullable
    private final Integer faculty;

    @SerializedName("faculty_name")
    @Nullable
    private final String facultyName;

    @SerializedName("graduation")
    @Nullable
    private final Integer graduation;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("name")
    @Nullable
    private final String name;

    @SerializedName("university_group_id")
    @Nullable
    private final Integer universityGroupId;

    public UsersUniversity() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ UsersUniversity copy$default(UsersUniversity usersUniversity, Integer num, String str, Integer num2, Integer num3, String str2, String str3, Integer num4, String str4, Integer num5, Integer num6, String str5, Integer num7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = usersUniversity.chair;
        }
        if ((i11 & 2) != 0) {
            str = usersUniversity.chairName;
        }
        if ((i11 & 4) != 0) {
            num2 = usersUniversity.city;
        }
        if ((i11 & 8) != 0) {
            num3 = usersUniversity.country;
        }
        if ((i11 & 16) != 0) {
            str2 = usersUniversity.educationForm;
        }
        if ((i11 & 32) != 0) {
            str3 = usersUniversity.educationStatus;
        }
        if ((i11 & 64) != 0) {
            num4 = usersUniversity.faculty;
        }
        if ((i11 & 128) != 0) {
            str4 = usersUniversity.facultyName;
        }
        if ((i11 & 256) != 0) {
            num5 = usersUniversity.graduation;
        }
        if ((i11 & 512) != 0) {
            num6 = usersUniversity.id;
        }
        if ((i11 & 1024) != 0) {
            str5 = usersUniversity.name;
        }
        if ((i11 & 2048) != 0) {
            num7 = usersUniversity.universityGroupId;
        }
        String str6 = str5;
        Integer num8 = num7;
        Integer num9 = num5;
        Integer num10 = num6;
        Integer num11 = num4;
        String str7 = str4;
        String str8 = str2;
        String str9 = str3;
        return usersUniversity.copy(num, str, num2, num3, str8, str9, num11, str7, num9, num10, str6, num8);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getChair() {
        return this.chair;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Integer getUniversityGroupId() {
        return this.universityGroupId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getChairName() {
        return this.chairName;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getCity() {
        return this.city;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getCountry() {
        return this.country;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getEducationForm() {
        return this.educationForm;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getEducationStatus() {
        return this.educationStatus;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getFaculty() {
        return this.faculty;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getFacultyName() {
        return this.facultyName;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getGraduation() {
        return this.graduation;
    }

    @NotNull
    public final UsersUniversity copy(@Nullable Integer chair, @Nullable String chairName, @Nullable Integer city, @Nullable Integer country, @Nullable String educationForm, @Nullable String educationStatus, @Nullable Integer faculty, @Nullable String facultyName, @Nullable Integer graduation, @Nullable Integer id2, @Nullable String name, @Nullable Integer universityGroupId) {
        return new UsersUniversity(chair, chairName, city, country, educationForm, educationStatus, faculty, facultyName, graduation, id2, name, universityGroupId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsersUniversity)) {
            return false;
        }
        UsersUniversity usersUniversity = (UsersUniversity) other;
        return Intrinsics.areEqual(this.chair, usersUniversity.chair) && Intrinsics.areEqual(this.chairName, usersUniversity.chairName) && Intrinsics.areEqual(this.city, usersUniversity.city) && Intrinsics.areEqual(this.country, usersUniversity.country) && Intrinsics.areEqual(this.educationForm, usersUniversity.educationForm) && Intrinsics.areEqual(this.educationStatus, usersUniversity.educationStatus) && Intrinsics.areEqual(this.faculty, usersUniversity.faculty) && Intrinsics.areEqual(this.facultyName, usersUniversity.facultyName) && Intrinsics.areEqual(this.graduation, usersUniversity.graduation) && Intrinsics.areEqual(this.id, usersUniversity.id) && Intrinsics.areEqual(this.name, usersUniversity.name) && Intrinsics.areEqual(this.universityGroupId, usersUniversity.universityGroupId);
    }

    @Nullable
    public final Integer getChair() {
        return this.chair;
    }

    @Nullable
    public final String getChairName() {
        return this.chairName;
    }

    @Nullable
    public final Integer getCity() {
        return this.city;
    }

    @Nullable
    public final Integer getCountry() {
        return this.country;
    }

    @Nullable
    public final String getEducationForm() {
        return this.educationForm;
    }

    @Nullable
    public final String getEducationStatus() {
        return this.educationStatus;
    }

    @Nullable
    public final Integer getFaculty() {
        return this.faculty;
    }

    @Nullable
    public final String getFacultyName() {
        return this.facultyName;
    }

    @Nullable
    public final Integer getGraduation() {
        return this.graduation;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Integer getUniversityGroupId() {
        return this.universityGroupId;
    }

    public int hashCode() {
        Integer num = this.chair;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.chairName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.city;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.country;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.educationForm;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.educationStatus;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.faculty;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.facultyName;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.graduation;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.id;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num7 = this.universityGroupId;
        return iHashCode11 + (num7 != null ? num7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UsersUniversity(chair=" + this.chair + ", chairName=" + this.chairName + ", city=" + this.city + ", country=" + this.country + ", educationForm=" + this.educationForm + ", educationStatus=" + this.educationStatus + ", faculty=" + this.faculty + ", facultyName=" + this.facultyName + ", graduation=" + this.graduation + ", id=" + this.id + ", name=" + this.name + ", universityGroupId=" + this.universityGroupId + ")";
    }

    public UsersUniversity(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str2, @Nullable String str3, @Nullable Integer num4, @Nullable String str4, @Nullable Integer num5, @Nullable Integer num6, @Nullable String str5, @Nullable Integer num7) {
        this.chair = num;
        this.chairName = str;
        this.city = num2;
        this.country = num3;
        this.educationForm = str2;
        this.educationStatus = str3;
        this.faculty = num4;
        this.facultyName = str4;
        this.graduation = num5;
        this.id = num6;
        this.name = str5;
        this.universityGroupId = num7;
    }

    public /* synthetic */ UsersUniversity(Integer num, String str, Integer num2, Integer num3, String str2, String str3, Integer num4, String str4, Integer num5, Integer num6, String str5, Integer num7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : num3, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : num4, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : num5, (i11 & 512) != 0 ? null : num6, (i11 & 1024) != 0 ? null : str5, (i11 & 2048) != 0 ? null : num7);
    }
}
