package com.aliexpress.aer.login.data.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006'"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SnsProfile;", "Ljava/io/Serializable;", "id", "", "gmtCreate", "", "gmtModified", "partnerName", "partnerUserId", "partnerUserName", "partnerUserNickName", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getGmtCreate", "()Ljava/lang/String;", "getGmtModified", "getPartnerName", "getPartnerUserId", "getPartnerUserName", "getPartnerUserNickName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/aer/login/data/models/SnsProfile;", "equals", "", "other", "", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SnsProfile implements Serializable {

    @SerializedName("gmtCreate")
    @Nullable
    private final String gmtCreate;

    @SerializedName("gmtModified")
    @Nullable
    private final String gmtModified;

    @SerializedName("id")
    @Nullable
    private final Long id;

    @SerializedName("partnerName")
    @Nullable
    private final String partnerName;

    @SerializedName("partnerUserId")
    @Nullable
    private final String partnerUserId;

    @SerializedName("partnerUserName")
    @Nullable
    private final String partnerUserName;

    @SerializedName("partnerUserNickName")
    @Nullable
    private final String partnerUserNickName;

    public SnsProfile(@Nullable Long l11, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.id = l11;
        this.gmtCreate = str;
        this.gmtModified = str2;
        this.partnerName = str3;
        this.partnerUserId = str4;
        this.partnerUserName = str5;
        this.partnerUserNickName = str6;
    }

    public static /* synthetic */ SnsProfile copy$default(SnsProfile snsProfile, Long l11, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            l11 = snsProfile.id;
        }
        if ((i11 & 2) != 0) {
            str = snsProfile.gmtCreate;
        }
        if ((i11 & 4) != 0) {
            str2 = snsProfile.gmtModified;
        }
        if ((i11 & 8) != 0) {
            str3 = snsProfile.partnerName;
        }
        if ((i11 & 16) != 0) {
            str4 = snsProfile.partnerUserId;
        }
        if ((i11 & 32) != 0) {
            str5 = snsProfile.partnerUserName;
        }
        if ((i11 & 64) != 0) {
            str6 = snsProfile.partnerUserNickName;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return snsProfile.copy(l11, str, str10, str3, str9, str7, str8);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getGmtModified() {
        return this.gmtModified;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getPartnerName() {
        return this.partnerName;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getPartnerUserName() {
        return this.partnerUserName;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getPartnerUserNickName() {
        return this.partnerUserNickName;
    }

    @NotNull
    public final SnsProfile copy(@Nullable Long id2, @Nullable String gmtCreate, @Nullable String gmtModified, @Nullable String partnerName, @Nullable String partnerUserId, @Nullable String partnerUserName, @Nullable String partnerUserNickName) {
        return new SnsProfile(id2, gmtCreate, gmtModified, partnerName, partnerUserId, partnerUserName, partnerUserNickName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnsProfile)) {
            return false;
        }
        SnsProfile snsProfile = (SnsProfile) other;
        return Intrinsics.areEqual(this.id, snsProfile.id) && Intrinsics.areEqual(this.gmtCreate, snsProfile.gmtCreate) && Intrinsics.areEqual(this.gmtModified, snsProfile.gmtModified) && Intrinsics.areEqual(this.partnerName, snsProfile.partnerName) && Intrinsics.areEqual(this.partnerUserId, snsProfile.partnerUserId) && Intrinsics.areEqual(this.partnerUserName, snsProfile.partnerUserName) && Intrinsics.areEqual(this.partnerUserNickName, snsProfile.partnerUserNickName);
    }

    @Nullable
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    @Nullable
    public final String getGmtModified() {
        return this.gmtModified;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final String getPartnerName() {
        return this.partnerName;
    }

    @Nullable
    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    @Nullable
    public final String getPartnerUserName() {
        return this.partnerUserName;
    }

    @Nullable
    public final String getPartnerUserNickName() {
        return this.partnerUserNickName;
    }

    public int hashCode() {
        Long l11 = this.id;
        int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
        String str = this.gmtCreate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gmtModified;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.partnerName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.partnerUserId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.partnerUserName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.partnerUserNickName;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SnsProfile(id=" + this.id + ", gmtCreate=" + this.gmtCreate + ", gmtModified=" + this.gmtModified + ", partnerName=" + this.partnerName + ", partnerUserId=" + this.partnerUserId + ", partnerUserName=" + this.partnerUserName + ", partnerUserNickName=" + this.partnerUserNickName + ")";
    }
}
