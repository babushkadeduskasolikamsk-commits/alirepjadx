package com.p130vk.sdk.api.classifieds.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006 "}, m57991d2 = {"Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaCarouselBlockGroup;", "", "id", "Lcom/vk/dto/common/id/UserId;", "name", "", "photo50", "photo100", "photo200", "url", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Lcom/vk/dto/common/id/UserId;", "getName", "()Ljava/lang/String;", "getPhoto100", "getPhoto200", "getPhoto50", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ClassifiedsYoulaCarouselBlockGroup {

    @SerializedName("id")
    @NotNull
    private final UserId id;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("photo_100")
    @NotNull
    private final String photo100;

    @SerializedName("photo_200")
    @NotNull
    private final String photo200;

    @SerializedName("photo_50")
    @NotNull
    private final String photo50;

    @SerializedName("url")
    @NotNull
    private final String url;

    public ClassifiedsYoulaCarouselBlockGroup(@NotNull UserId id2, @NotNull String name, @NotNull String photo50, @NotNull String photo100, @NotNull String photo200, @NotNull String url) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(photo50, "photo50");
        Intrinsics.checkNotNullParameter(photo100, "photo100");
        Intrinsics.checkNotNullParameter(photo200, "photo200");
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = id2;
        this.name = name;
        this.photo50 = photo50;
        this.photo100 = photo100;
        this.photo200 = photo200;
        this.url = url;
    }

    public static /* synthetic */ ClassifiedsYoulaCarouselBlockGroup copy$default(ClassifiedsYoulaCarouselBlockGroup classifiedsYoulaCarouselBlockGroup, UserId userId, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = classifiedsYoulaCarouselBlockGroup.id;
        }
        if ((i11 & 2) != 0) {
            str = classifiedsYoulaCarouselBlockGroup.name;
        }
        if ((i11 & 4) != 0) {
            str2 = classifiedsYoulaCarouselBlockGroup.photo50;
        }
        if ((i11 & 8) != 0) {
            str3 = classifiedsYoulaCarouselBlockGroup.photo100;
        }
        if ((i11 & 16) != 0) {
            str4 = classifiedsYoulaCarouselBlockGroup.photo200;
        }
        if ((i11 & 32) != 0) {
            str5 = classifiedsYoulaCarouselBlockGroup.url;
        }
        String str6 = str4;
        String str7 = str5;
        return classifiedsYoulaCarouselBlockGroup.copy(userId, str, str2, str3, str6, str7);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPhoto50() {
        return this.photo50;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPhoto100() {
        return this.photo100;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPhoto200() {
        return this.photo200;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final ClassifiedsYoulaCarouselBlockGroup copy(@NotNull UserId id2, @NotNull String name, @NotNull String photo50, @NotNull String photo100, @NotNull String photo200, @NotNull String url) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(photo50, "photo50");
        Intrinsics.checkNotNullParameter(photo100, "photo100");
        Intrinsics.checkNotNullParameter(photo200, "photo200");
        Intrinsics.checkNotNullParameter(url, "url");
        return new ClassifiedsYoulaCarouselBlockGroup(id2, name, photo50, photo100, photo200, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassifiedsYoulaCarouselBlockGroup)) {
            return false;
        }
        ClassifiedsYoulaCarouselBlockGroup classifiedsYoulaCarouselBlockGroup = (ClassifiedsYoulaCarouselBlockGroup) other;
        return Intrinsics.areEqual(this.id, classifiedsYoulaCarouselBlockGroup.id) && Intrinsics.areEqual(this.name, classifiedsYoulaCarouselBlockGroup.name) && Intrinsics.areEqual(this.photo50, classifiedsYoulaCarouselBlockGroup.photo50) && Intrinsics.areEqual(this.photo100, classifiedsYoulaCarouselBlockGroup.photo100) && Intrinsics.areEqual(this.photo200, classifiedsYoulaCarouselBlockGroup.photo200) && Intrinsics.areEqual(this.url, classifiedsYoulaCarouselBlockGroup.url);
    }

    @NotNull
    public final UserId getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPhoto100() {
        return this.photo100;
    }

    @NotNull
    public final String getPhoto200() {
        return this.photo200;
    }

    @NotNull
    public final String getPhoto50() {
        return this.photo50;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.photo50.hashCode()) * 31) + this.photo100.hashCode()) * 31) + this.photo200.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClassifiedsYoulaCarouselBlockGroup(id=" + this.id + ", name=" + this.name + ", photo50=" + this.photo50 + ", photo100=" + this.photo100 + ", photo200=" + this.photo200 + ", url=" + this.url + ")";
    }
}
