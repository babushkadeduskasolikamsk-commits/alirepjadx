package com.p130vk.sdk.api.stories.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m57991d2 = {"Lcom/vk/sdk/api/stories/dto/StoriesGetPhotoUploadServerResponse;", "", "uploadUrl", "", "userIds", "", "", "(Ljava/lang/String;Ljava/util/List;)V", "getUploadUrl", "()Ljava/lang/String;", "getUserIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StoriesGetPhotoUploadServerResponse {

    @SerializedName("upload_url")
    @NotNull
    private final String uploadUrl;

    @SerializedName("user_ids")
    @NotNull
    private final List<Integer> userIds;

    public StoriesGetPhotoUploadServerResponse(@NotNull String uploadUrl, @NotNull List<Integer> userIds) {
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        Intrinsics.checkNotNullParameter(userIds, "userIds");
        this.uploadUrl = uploadUrl;
        this.userIds = userIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoriesGetPhotoUploadServerResponse copy$default(StoriesGetPhotoUploadServerResponse storiesGetPhotoUploadServerResponse, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = storiesGetPhotoUploadServerResponse.uploadUrl;
        }
        if ((i11 & 2) != 0) {
            list = storiesGetPhotoUploadServerResponse.userIds;
        }
        return storiesGetPhotoUploadServerResponse.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.userIds;
    }

    @NotNull
    public final StoriesGetPhotoUploadServerResponse copy(@NotNull String uploadUrl, @NotNull List<Integer> userIds) {
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        Intrinsics.checkNotNullParameter(userIds, "userIds");
        return new StoriesGetPhotoUploadServerResponse(uploadUrl, userIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesGetPhotoUploadServerResponse)) {
            return false;
        }
        StoriesGetPhotoUploadServerResponse storiesGetPhotoUploadServerResponse = (StoriesGetPhotoUploadServerResponse) other;
        return Intrinsics.areEqual(this.uploadUrl, storiesGetPhotoUploadServerResponse.uploadUrl) && Intrinsics.areEqual(this.userIds, storiesGetPhotoUploadServerResponse.userIds);
    }

    @NotNull
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @NotNull
    public final List<Integer> getUserIds() {
        return this.userIds;
    }

    public int hashCode() {
        return (this.uploadUrl.hashCode() * 31) + this.userIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "StoriesGetPhotoUploadServerResponse(uploadUrl=" + this.uploadUrl + ", userIds=" + this.userIds + ")";
    }
}
