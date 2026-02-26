package com.p130vk.sdk.api.users.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b¨\u0006\u0017"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersExports;", "", "facebook", "", "livejournal", "twitter", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getFacebook", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLivejournal", "getTwitter", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/users/dto/UsersExports;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersExports {

    @SerializedName("facebook")
    @Nullable
    private final Integer facebook;

    @SerializedName("livejournal")
    @Nullable
    private final Integer livejournal;

    @SerializedName("twitter")
    @Nullable
    private final Integer twitter;

    public UsersExports() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ UsersExports copy$default(UsersExports usersExports, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = usersExports.facebook;
        }
        if ((i11 & 2) != 0) {
            num2 = usersExports.livejournal;
        }
        if ((i11 & 4) != 0) {
            num3 = usersExports.twitter;
        }
        return usersExports.copy(num, num2, num3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getFacebook() {
        return this.facebook;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getLivejournal() {
        return this.livejournal;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getTwitter() {
        return this.twitter;
    }

    @NotNull
    public final UsersExports copy(@Nullable Integer facebook, @Nullable Integer livejournal, @Nullable Integer twitter) {
        return new UsersExports(facebook, livejournal, twitter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsersExports)) {
            return false;
        }
        UsersExports usersExports = (UsersExports) other;
        return Intrinsics.areEqual(this.facebook, usersExports.facebook) && Intrinsics.areEqual(this.livejournal, usersExports.livejournal) && Intrinsics.areEqual(this.twitter, usersExports.twitter);
    }

    @Nullable
    public final Integer getFacebook() {
        return this.facebook;
    }

    @Nullable
    public final Integer getLivejournal() {
        return this.livejournal;
    }

    @Nullable
    public final Integer getTwitter() {
        return this.twitter;
    }

    public int hashCode() {
        Integer num = this.facebook;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.livejournal;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.twitter;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UsersExports(facebook=" + this.facebook + ", livejournal=" + this.livejournal + ", twitter=" + this.twitter + ")";
    }

    public UsersExports(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this.facebook = num;
        this.livejournal = num2;
        this.twitter = num3;
    }

    public /* synthetic */ UsersExports(Integer num, Integer num2, Integer num3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : num3);
    }
}
