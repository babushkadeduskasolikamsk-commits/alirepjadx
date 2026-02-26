package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequestSaveAudienceLevel;", "", "level", "", "audienceCount", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAudienceCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLevel", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/ads/dto/AdsLookalikeRequestSaveAudienceLevel;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsLookalikeRequestSaveAudienceLevel {

    @SerializedName("audience_count")
    @Nullable
    private final Integer audienceCount;

    @SerializedName("level")
    @Nullable
    private final Integer level;

    public AdsLookalikeRequestSaveAudienceLevel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AdsLookalikeRequestSaveAudienceLevel copy$default(AdsLookalikeRequestSaveAudienceLevel adsLookalikeRequestSaveAudienceLevel, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = adsLookalikeRequestSaveAudienceLevel.level;
        }
        if ((i11 & 2) != 0) {
            num2 = adsLookalikeRequestSaveAudienceLevel.audienceCount;
        }
        return adsLookalikeRequestSaveAudienceLevel.copy(num, num2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getLevel() {
        return this.level;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getAudienceCount() {
        return this.audienceCount;
    }

    @NotNull
    public final AdsLookalikeRequestSaveAudienceLevel copy(@Nullable Integer level, @Nullable Integer audienceCount) {
        return new AdsLookalikeRequestSaveAudienceLevel(level, audienceCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsLookalikeRequestSaveAudienceLevel)) {
            return false;
        }
        AdsLookalikeRequestSaveAudienceLevel adsLookalikeRequestSaveAudienceLevel = (AdsLookalikeRequestSaveAudienceLevel) other;
        return Intrinsics.areEqual(this.level, adsLookalikeRequestSaveAudienceLevel.level) && Intrinsics.areEqual(this.audienceCount, adsLookalikeRequestSaveAudienceLevel.audienceCount);
    }

    @Nullable
    public final Integer getAudienceCount() {
        return this.audienceCount;
    }

    @Nullable
    public final Integer getLevel() {
        return this.level;
    }

    public int hashCode() {
        Integer num = this.level;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.audienceCount;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsLookalikeRequestSaveAudienceLevel(level=" + this.level + ", audienceCount=" + this.audienceCount + ")";
    }

    public AdsLookalikeRequestSaveAudienceLevel(@Nullable Integer num, @Nullable Integer num2) {
        this.level = num;
        this.audienceCount = num2;
    }

    public /* synthetic */ AdsLookalikeRequestSaveAudienceLevel(Integer num, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2);
    }
}
