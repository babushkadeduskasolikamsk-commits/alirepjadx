package com.p130vk.sdk.api.newsfeed.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedGetBannedResponse;", "", "groups", "", "", "members", "(Ljava/util/List;Ljava/util/List;)V", "getGroups", "()Ljava/util/List;", "getMembers", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NewsfeedGetBannedResponse {

    @SerializedName("groups")
    @Nullable
    private final List<Integer> groups;

    @SerializedName("members")
    @Nullable
    private final List<Integer> members;

    public NewsfeedGetBannedResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewsfeedGetBannedResponse copy$default(NewsfeedGetBannedResponse newsfeedGetBannedResponse, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = newsfeedGetBannedResponse.groups;
        }
        if ((i11 & 2) != 0) {
            list2 = newsfeedGetBannedResponse.members;
        }
        return newsfeedGetBannedResponse.copy(list, list2);
    }

    @Nullable
    public final List<Integer> component1() {
        return this.groups;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.members;
    }

    @NotNull
    public final NewsfeedGetBannedResponse copy(@Nullable List<Integer> groups, @Nullable List<Integer> members) {
        return new NewsfeedGetBannedResponse(groups, members);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedGetBannedResponse)) {
            return false;
        }
        NewsfeedGetBannedResponse newsfeedGetBannedResponse = (NewsfeedGetBannedResponse) other;
        return Intrinsics.areEqual(this.groups, newsfeedGetBannedResponse.groups) && Intrinsics.areEqual(this.members, newsfeedGetBannedResponse.members);
    }

    @Nullable
    public final List<Integer> getGroups() {
        return this.groups;
    }

    @Nullable
    public final List<Integer> getMembers() {
        return this.members;
    }

    public int hashCode() {
        List<Integer> list = this.groups;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.members;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NewsfeedGetBannedResponse(groups=" + this.groups + ", members=" + this.members + ")";
    }

    public NewsfeedGetBannedResponse(@Nullable List<Integer> list, @Nullable List<Integer> list2) {
        this.groups = list;
        this.members = list2;
    }

    public /* synthetic */ NewsfeedGetBannedResponse(List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : list2);
    }
}
