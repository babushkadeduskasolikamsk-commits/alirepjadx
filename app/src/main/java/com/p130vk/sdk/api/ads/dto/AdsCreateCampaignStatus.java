package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsCreateCampaignStatus;", "", "id", "", "errorCode", "errorDesc", "", "(ILjava/lang/Integer;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorDesc", "()Ljava/lang/String;", "getId", "()I", "component1", "component2", "component3", "copy", "(ILjava/lang/Integer;Ljava/lang/String;)Lcom/vk/sdk/api/ads/dto/AdsCreateCampaignStatus;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsCreateCampaignStatus {

    @SerializedName("error_code")
    @Nullable
    private final Integer errorCode;

    @SerializedName("error_desc")
    @Nullable
    private final String errorDesc;

    @SerializedName("id")
    private final int id;

    public AdsCreateCampaignStatus(int i11, @Nullable Integer num, @Nullable String str) {
        this.id = i11;
        this.errorCode = num;
        this.errorDesc = str;
    }

    public static /* synthetic */ AdsCreateCampaignStatus copy$default(AdsCreateCampaignStatus adsCreateCampaignStatus, int i11, Integer num, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = adsCreateCampaignStatus.id;
        }
        if ((i12 & 2) != 0) {
            num = adsCreateCampaignStatus.errorCode;
        }
        if ((i12 & 4) != 0) {
            str = adsCreateCampaignStatus.errorDesc;
        }
        return adsCreateCampaignStatus.copy(i11, num, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getErrorDesc() {
        return this.errorDesc;
    }

    @NotNull
    public final AdsCreateCampaignStatus copy(int id2, @Nullable Integer errorCode, @Nullable String errorDesc) {
        return new AdsCreateCampaignStatus(id2, errorCode, errorDesc);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsCreateCampaignStatus)) {
            return false;
        }
        AdsCreateCampaignStatus adsCreateCampaignStatus = (AdsCreateCampaignStatus) other;
        return this.id == adsCreateCampaignStatus.id && Intrinsics.areEqual(this.errorCode, adsCreateCampaignStatus.errorCode) && Intrinsics.areEqual(this.errorDesc, adsCreateCampaignStatus.errorDesc);
    }

    @Nullable
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorDesc() {
        return this.errorDesc;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        int i11 = this.id * 31;
        Integer num = this.errorCode;
        int iHashCode = (i11 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.errorDesc;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsCreateCampaignStatus(id=" + this.id + ", errorCode=" + this.errorCode + ", errorDesc=" + this.errorDesc + ")";
    }

    public /* synthetic */ AdsCreateCampaignStatus(int i11, Integer num, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : num, (i12 & 4) != 0 ? null : str);
    }
}
