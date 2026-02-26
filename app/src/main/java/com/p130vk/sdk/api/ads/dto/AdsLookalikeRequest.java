package com.p130vk.sdk.api.ads.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u000256Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0082\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u00020\rHÖ\u0001R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001b\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001e\u0010\u0014R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00067"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest;", "", "id", "", "createTime", "updateTime", "status", "Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$Status;", "sourceType", "Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$SourceType;", "scheduledDeleteTime", "sourceRetargetingGroupId", "sourceName", "", "audienceCount", "saveAudienceLevels", "", "Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequestSaveAudienceLevel;", "(IIILcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$Status;Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$SourceType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getAudienceCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCreateTime", "()I", "getId", "getSaveAudienceLevels", "()Ljava/util/List;", "getScheduledDeleteTime", "getSourceName", "()Ljava/lang/String;", "getSourceRetargetingGroupId", "getSourceType", "()Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$SourceType;", "getStatus", "()Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$Status;", "getUpdateTime", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIILcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$Status;Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$SourceType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest;", "equals", "", "other", "hashCode", "toString", "SourceType", "Status", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsLookalikeRequest {

    @SerializedName("audience_count")
    @Nullable
    private final Integer audienceCount;

    @SerializedName(ABDataObject.COLUMN_CREATE_TIME)
    private final int createTime;

    @SerializedName("id")
    private final int id;

    @SerializedName("save_audience_levels")
    @Nullable
    private final List<AdsLookalikeRequestSaveAudienceLevel> saveAudienceLevels;

    @SerializedName("scheduled_delete_time")
    @Nullable
    private final Integer scheduledDeleteTime;

    @SerializedName("source_name")
    @Nullable
    private final String sourceName;

    @SerializedName("source_retargeting_group_id")
    @Nullable
    private final Integer sourceRetargetingGroupId;

    @SerializedName("source_type")
    @NotNull
    private final SourceType sourceType;

    @SerializedName("status")
    @NotNull
    private final Status status;

    @SerializedName("update_time")
    private final int updateTime;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$SourceType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UNKNOWN", "RETARGETING_GROUP", "PROMOTED_POST", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum SourceType {
        UNKNOWN("unknown"),
        RETARGETING_GROUP("retargeting_group"),
        PROMOTED_POST("promoted_post");


        @NotNull
        private final String value;

        SourceType(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequest$Status;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UNKNOWN", "NEW", "SEARCH_QUEUED", "SEARCH_IN_PROGRESS", "SEARCH_FAILED", "SEARCH_DONE", "SAVE_IN_PROGRESS", "SAVE_FAILED", "SAVE_DONE", "CANCELED", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum Status {
        UNKNOWN("unknown"),
        NEW("new"),
        SEARCH_QUEUED("search_queued"),
        SEARCH_IN_PROGRESS("search_in_progress"),
        SEARCH_FAILED("search_failed"),
        SEARCH_DONE("search_done"),
        SAVE_IN_PROGRESS("save_in_progress"),
        SAVE_FAILED("save_failed"),
        SAVE_DONE("save_done"),
        CANCELED("canceled");


        @NotNull
        private final String value;

        Status(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public AdsLookalikeRequest(int i11, int i12, int i13, @NotNull Status status, @NotNull SourceType sourceType, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3, @Nullable List<AdsLookalikeRequestSaveAudienceLevel> list) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.id = i11;
        this.createTime = i12;
        this.updateTime = i13;
        this.status = status;
        this.sourceType = sourceType;
        this.scheduledDeleteTime = num;
        this.sourceRetargetingGroupId = num2;
        this.sourceName = str;
        this.audienceCount = num3;
        this.saveAudienceLevels = list;
    }

    public static /* synthetic */ AdsLookalikeRequest copy$default(AdsLookalikeRequest adsLookalikeRequest, int i11, int i12, int i13, Status status, SourceType sourceType, Integer num, Integer num2, String str, Integer num3, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = adsLookalikeRequest.id;
        }
        if ((i14 & 2) != 0) {
            i12 = adsLookalikeRequest.createTime;
        }
        if ((i14 & 4) != 0) {
            i13 = adsLookalikeRequest.updateTime;
        }
        if ((i14 & 8) != 0) {
            status = adsLookalikeRequest.status;
        }
        if ((i14 & 16) != 0) {
            sourceType = adsLookalikeRequest.sourceType;
        }
        if ((i14 & 32) != 0) {
            num = adsLookalikeRequest.scheduledDeleteTime;
        }
        if ((i14 & 64) != 0) {
            num2 = adsLookalikeRequest.sourceRetargetingGroupId;
        }
        if ((i14 & 128) != 0) {
            str = adsLookalikeRequest.sourceName;
        }
        if ((i14 & 256) != 0) {
            num3 = adsLookalikeRequest.audienceCount;
        }
        if ((i14 & 512) != 0) {
            list = adsLookalikeRequest.saveAudienceLevels;
        }
        Integer num4 = num3;
        List list2 = list;
        Integer num5 = num2;
        String str2 = str;
        SourceType sourceType2 = sourceType;
        Integer num6 = num;
        return adsLookalikeRequest.copy(i11, i12, i13, status, sourceType2, num6, num5, str2, num4, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    public final List<AdsLookalikeRequestSaveAudienceLevel> component10() {
        return this.saveAudienceLevels;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCreateTime() {
        return this.createTime;
    }

    /* renamed from: component3, reason: from getter */
    public final int getUpdateTime() {
        return this.updateTime;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final SourceType getSourceType() {
        return this.sourceType;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getScheduledDeleteTime() {
        return this.scheduledDeleteTime;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getSourceRetargetingGroupId() {
        return this.sourceRetargetingGroupId;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getSourceName() {
        return this.sourceName;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getAudienceCount() {
        return this.audienceCount;
    }

    @NotNull
    public final AdsLookalikeRequest copy(int id2, int createTime, int updateTime, @NotNull Status status, @NotNull SourceType sourceType, @Nullable Integer scheduledDeleteTime, @Nullable Integer sourceRetargetingGroupId, @Nullable String sourceName, @Nullable Integer audienceCount, @Nullable List<AdsLookalikeRequestSaveAudienceLevel> saveAudienceLevels) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        return new AdsLookalikeRequest(id2, createTime, updateTime, status, sourceType, scheduledDeleteTime, sourceRetargetingGroupId, sourceName, audienceCount, saveAudienceLevels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsLookalikeRequest)) {
            return false;
        }
        AdsLookalikeRequest adsLookalikeRequest = (AdsLookalikeRequest) other;
        return this.id == adsLookalikeRequest.id && this.createTime == adsLookalikeRequest.createTime && this.updateTime == adsLookalikeRequest.updateTime && this.status == adsLookalikeRequest.status && this.sourceType == adsLookalikeRequest.sourceType && Intrinsics.areEqual(this.scheduledDeleteTime, adsLookalikeRequest.scheduledDeleteTime) && Intrinsics.areEqual(this.sourceRetargetingGroupId, adsLookalikeRequest.sourceRetargetingGroupId) && Intrinsics.areEqual(this.sourceName, adsLookalikeRequest.sourceName) && Intrinsics.areEqual(this.audienceCount, adsLookalikeRequest.audienceCount) && Intrinsics.areEqual(this.saveAudienceLevels, adsLookalikeRequest.saveAudienceLevels);
    }

    @Nullable
    public final Integer getAudienceCount() {
        return this.audienceCount;
    }

    public final int getCreateTime() {
        return this.createTime;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final List<AdsLookalikeRequestSaveAudienceLevel> getSaveAudienceLevels() {
        return this.saveAudienceLevels;
    }

    @Nullable
    public final Integer getScheduledDeleteTime() {
        return this.scheduledDeleteTime;
    }

    @Nullable
    public final String getSourceName() {
        return this.sourceName;
    }

    @Nullable
    public final Integer getSourceRetargetingGroupId() {
        return this.sourceRetargetingGroupId;
    }

    @NotNull
    public final SourceType getSourceType() {
        return this.sourceType;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public final int getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id * 31) + this.createTime) * 31) + this.updateTime) * 31) + this.status.hashCode()) * 31) + this.sourceType.hashCode()) * 31;
        Integer num = this.scheduledDeleteTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sourceRetargetingGroupId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.sourceName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.audienceCount;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<AdsLookalikeRequestSaveAudienceLevel> list = this.saveAudienceLevels;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsLookalikeRequest(id=" + this.id + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ", status=" + this.status + ", sourceType=" + this.sourceType + ", scheduledDeleteTime=" + this.scheduledDeleteTime + ", sourceRetargetingGroupId=" + this.sourceRetargetingGroupId + ", sourceName=" + this.sourceName + ", audienceCount=" + this.audienceCount + ", saveAudienceLevels=" + this.saveAudienceLevels + ")";
    }

    public /* synthetic */ AdsLookalikeRequest(int i11, int i12, int i13, Status status, SourceType sourceType, Integer num, Integer num2, String str, Integer num3, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, status, sourceType, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? null : num2, (i14 & 128) != 0 ? null : str, (i14 & 256) != 0 ? null : num3, (i14 & 512) != 0 ? null : list);
    }
}
