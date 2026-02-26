package com.aliexpress.aer.login.data.models;

import androidx.paging.AbstractC2394o;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003Ji\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SuggestedAccount;", "Ljava/io/Serializable;", "id", "", "gender", "", "firstName", "lastName", "email", "suggestedLoginType", "isEmailVerified", "", "snsProfiles", "", "Lcom/aliexpress/aer/login/data/models/SnsProfile;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getId", "()J", "getGender", "()Ljava/lang/String;", "getFirstName", "getLastName", "getEmail", "getSuggestedLoginType", "()Z", "getSnsProfiles", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SuggestedAccount implements Serializable {

    @SerializedName("email")
    @Nullable
    private final String email;

    @SerializedName("firstName")
    @Nullable
    private final String firstName;

    @SerializedName("gender")
    @Nullable
    private final String gender;

    @SerializedName("id")
    private final long id;

    @SerializedName("isEmailVerified")
    private final boolean isEmailVerified;

    @SerializedName("lastName")
    @Nullable
    private final String lastName;

    @SerializedName("snsProfiles")
    @Nullable
    private final List<SnsProfile> snsProfiles;

    @SerializedName("suggestedLoginType")
    @NotNull
    private final String suggestedLoginType;

    public SuggestedAccount(long j11, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String suggestedLoginType, boolean z11, @Nullable List<SnsProfile> list) {
        Intrinsics.checkNotNullParameter(suggestedLoginType, "suggestedLoginType");
        this.id = j11;
        this.gender = str;
        this.firstName = str2;
        this.lastName = str3;
        this.email = str4;
        this.suggestedLoginType = suggestedLoginType;
        this.isEmailVerified = z11;
        this.snsProfiles = list;
    }

    public static /* synthetic */ SuggestedAccount copy$default(SuggestedAccount suggestedAccount, long j11, String str, String str2, String str3, String str4, String str5, boolean z11, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = suggestedAccount.id;
        }
        long j12 = j11;
        if ((i11 & 2) != 0) {
            str = suggestedAccount.gender;
        }
        String str6 = str;
        if ((i11 & 4) != 0) {
            str2 = suggestedAccount.firstName;
        }
        String str7 = str2;
        if ((i11 & 8) != 0) {
            str3 = suggestedAccount.lastName;
        }
        return suggestedAccount.copy(j12, str6, str7, str3, (i11 & 16) != 0 ? suggestedAccount.email : str4, (i11 & 32) != 0 ? suggestedAccount.suggestedLoginType : str5, (i11 & 64) != 0 ? suggestedAccount.isEmailVerified : z11, (i11 & 128) != 0 ? suggestedAccount.snsProfiles : list);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getSuggestedLoginType() {
        return this.suggestedLoginType;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsEmailVerified() {
        return this.isEmailVerified;
    }

    @Nullable
    public final List<SnsProfile> component8() {
        return this.snsProfiles;
    }

    @NotNull
    public final SuggestedAccount copy(long id2, @Nullable String gender, @Nullable String firstName, @Nullable String lastName, @Nullable String email, @NotNull String suggestedLoginType, boolean isEmailVerified, @Nullable List<SnsProfile> snsProfiles) {
        Intrinsics.checkNotNullParameter(suggestedLoginType, "suggestedLoginType");
        return new SuggestedAccount(id2, gender, firstName, lastName, email, suggestedLoginType, isEmailVerified, snsProfiles);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestedAccount)) {
            return false;
        }
        SuggestedAccount suggestedAccount = (SuggestedAccount) other;
        return this.id == suggestedAccount.id && Intrinsics.areEqual(this.gender, suggestedAccount.gender) && Intrinsics.areEqual(this.firstName, suggestedAccount.firstName) && Intrinsics.areEqual(this.lastName, suggestedAccount.lastName) && Intrinsics.areEqual(this.email, suggestedAccount.email) && Intrinsics.areEqual(this.suggestedLoginType, suggestedAccount.suggestedLoginType) && this.isEmailVerified == suggestedAccount.isEmailVerified && Intrinsics.areEqual(this.snsProfiles, suggestedAccount.snsProfiles);
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final List<SnsProfile> getSnsProfiles() {
        return this.snsProfiles;
    }

    @NotNull
    public final String getSuggestedLoginType() {
        return this.suggestedLoginType;
    }

    public int hashCode() {
        int iM126a = AbstractC0051k.m126a(this.id) * 31;
        String str = this.gender;
        int iHashCode = (iM126a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.suggestedLoginType.hashCode()) * 31) + AbstractC2394o.m11299a(this.isEmailVerified)) * 31;
        List<SnsProfile> list = this.snsProfiles;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isEmailVerified() {
        return this.isEmailVerified;
    }

    @NotNull
    public String toString() {
        return "SuggestedAccount(id=" + this.id + ", gender=" + this.gender + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", email=" + this.email + ", suggestedLoginType=" + this.suggestedLoginType + ", isEmailVerified=" + this.isEmailVerified + ", snsProfiles=" + this.snsProfiles + ")";
    }
}
