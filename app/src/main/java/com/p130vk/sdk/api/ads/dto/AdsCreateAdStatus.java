package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J<\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0010\u0010\n¨\u0006\u001c"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsCreateAdStatus;", "", "id", "", "postId", "errorCode", "errorDesc", "", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorDesc", "()Ljava/lang/String;", "getId", "()I", "getPostId", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/vk/sdk/api/ads/dto/AdsCreateAdStatus;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsCreateAdStatus {

    @SerializedName("error_code")
    @Nullable
    private final Integer errorCode;

    @SerializedName("error_desc")
    @Nullable
    private final String errorDesc;

    @SerializedName("id")
    private final int id;

    @SerializedName("post_id")
    @Nullable
    private final Integer postId;

    public AdsCreateAdStatus(int i11, @Nullable Integer num, @Nullable Integer num2, @Nullable String str) {
        this.id = i11;
        this.postId = num;
        this.errorCode = num2;
        this.errorDesc = str;
    }

    public static /* synthetic */ AdsCreateAdStatus copy$default(AdsCreateAdStatus adsCreateAdStatus, int i11, Integer num, Integer num2, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = adsCreateAdStatus.id;
        }
        if ((i12 & 2) != 0) {
            num = adsCreateAdStatus.postId;
        }
        if ((i12 & 4) != 0) {
            num2 = adsCreateAdStatus.errorCode;
        }
        if ((i12 & 8) != 0) {
            str = adsCreateAdStatus.errorDesc;
        }
        return adsCreateAdStatus.copy(i11, num, num2, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getErrorDesc() {
        return this.errorDesc;
    }

    @NotNull
    public final AdsCreateAdStatus copy(int id2, @Nullable Integer postId, @Nullable Integer errorCode, @Nullable String errorDesc) {
        return new AdsCreateAdStatus(id2, postId, errorCode, errorDesc);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsCreateAdStatus)) {
            return false;
        }
        AdsCreateAdStatus adsCreateAdStatus = (AdsCreateAdStatus) other;
        return this.id == adsCreateAdStatus.id && Intrinsics.areEqual(this.postId, adsCreateAdStatus.postId) && Intrinsics.areEqual(this.errorCode, adsCreateAdStatus.errorCode) && Intrinsics.areEqual(this.errorDesc, adsCreateAdStatus.errorDesc);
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

    @Nullable
    public final Integer getPostId() {
        return this.postId;
    }

    public int hashCode() {
        int i11 = this.id * 31;
        Integer num = this.postId;
        int iHashCode = (i11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.errorCode;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.errorDesc;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsCreateAdStatus(id=" + this.id + ", postId=" + this.postId + ", errorCode=" + this.errorCode + ", errorDesc=" + this.errorDesc + ")";
    }

    public /* synthetic */ AdsCreateAdStatus(int i11, Integer num, Integer num2, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : num, (i12 & 4) != 0 ? null : num2, (i12 & 8) != 0 ? null : str);
    }
}
