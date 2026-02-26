package com.p130vk.sdk.api.video.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0014JV\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/video/dto/VideoSaveResult;", "", "accessKey", "", "description", "ownerId", "Lcom/vk/dto/common/id/UserId;", ShareConstants.SHARE_TITLE, "uploadUrl", "videoId", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getAccessKey", "()Ljava/lang/String;", "getDescription", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "getUploadUrl", "getVideoId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/vk/sdk/api/video/dto/VideoSaveResult;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VideoSaveResult {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @Nullable
    private final UserId ownerId;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("upload_url")
    @Nullable
    private final String uploadUrl;

    @SerializedName("video_id")
    @Nullable
    private final Integer videoId;

    public VideoSaveResult() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ VideoSaveResult copy$default(VideoSaveResult videoSaveResult, String str, String str2, UserId userId, String str3, String str4, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = videoSaveResult.accessKey;
        }
        if ((i11 & 2) != 0) {
            str2 = videoSaveResult.description;
        }
        if ((i11 & 4) != 0) {
            userId = videoSaveResult.ownerId;
        }
        if ((i11 & 8) != 0) {
            str3 = videoSaveResult.title;
        }
        if ((i11 & 16) != 0) {
            str4 = videoSaveResult.uploadUrl;
        }
        if ((i11 & 32) != 0) {
            num = videoSaveResult.videoId;
        }
        String str5 = str4;
        Integer num2 = num;
        return videoSaveResult.copy(str, str2, userId, str3, str5, num2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getVideoId() {
        return this.videoId;
    }

    @NotNull
    public final VideoSaveResult copy(@Nullable String accessKey, @Nullable String description, @Nullable UserId ownerId, @Nullable String title, @Nullable String uploadUrl, @Nullable Integer videoId) {
        return new VideoSaveResult(accessKey, description, ownerId, title, uploadUrl, videoId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoSaveResult)) {
            return false;
        }
        VideoSaveResult videoSaveResult = (VideoSaveResult) other;
        return Intrinsics.areEqual(this.accessKey, videoSaveResult.accessKey) && Intrinsics.areEqual(this.description, videoSaveResult.description) && Intrinsics.areEqual(this.ownerId, videoSaveResult.ownerId) && Intrinsics.areEqual(this.title, videoSaveResult.title) && Intrinsics.areEqual(this.uploadUrl, videoSaveResult.uploadUrl) && Intrinsics.areEqual(this.videoId, videoSaveResult.videoId);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @Nullable
    public final Integer getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        String str = this.accessKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UserId userId = this.ownerId;
        int iHashCode3 = (iHashCode2 + (userId == null ? 0 : userId.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uploadUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.videoId;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoSaveResult(accessKey=" + this.accessKey + ", description=" + this.description + ", ownerId=" + this.ownerId + ", title=" + this.title + ", uploadUrl=" + this.uploadUrl + ", videoId=" + this.videoId + ")";
    }

    public VideoSaveResult(@Nullable String str, @Nullable String str2, @Nullable UserId userId, @Nullable String str3, @Nullable String str4, @Nullable Integer num) {
        this.accessKey = str;
        this.description = str2;
        this.ownerId = userId;
        this.title = str3;
        this.uploadUrl = str4;
        this.videoId = num;
    }

    public /* synthetic */ VideoSaveResult(String str, String str2, UserId userId, String str3, String str4, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : userId, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : num);
    }
}
