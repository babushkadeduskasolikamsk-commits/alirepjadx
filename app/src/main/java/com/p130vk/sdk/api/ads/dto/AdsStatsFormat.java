package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013Jª\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0003HÖ\u0001J\t\u00105\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0019\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001c\u0010\u0013R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001f\u0010\u0013R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b \u0010\u0013R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b!\u0010\u0013¨\u00066"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsStatsFormat;", "", "clicks", "", "linkExternalClicks", "day", "", "impressions", "joinRate", "month", "overall", "reach", "spent", "videoClicksSite", "videoViews", "videoViewsFull", "videoViewsHalf", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getClicks", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDay", "()Ljava/lang/String;", "getImpressions", "getJoinRate", "getLinkExternalClicks", "getMonth", "getOverall", "getReach", "getSpent", "getVideoClicksSite", "getVideoViews", "getVideoViewsFull", "getVideoViewsHalf", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/ads/dto/AdsStatsFormat;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsStatsFormat {

    @SerializedName("clicks")
    @Nullable
    private final Integer clicks;

    @SerializedName("day")
    @Nullable
    private final String day;

    @SerializedName("impressions")
    @Nullable
    private final Integer impressions;

    @SerializedName("join_rate")
    @Nullable
    private final Integer joinRate;

    @SerializedName("link_external_clicks")
    @Nullable
    private final Integer linkExternalClicks;

    @SerializedName("month")
    @Nullable
    private final String month;

    @SerializedName("overall")
    @Nullable
    private final Integer overall;

    @SerializedName("reach")
    @Nullable
    private final Integer reach;

    @SerializedName("spent")
    @Nullable
    private final Integer spent;

    @SerializedName("video_clicks_site")
    @Nullable
    private final Integer videoClicksSite;

    @SerializedName("video_views")
    @Nullable
    private final Integer videoViews;

    @SerializedName("video_views_full")
    @Nullable
    private final Integer videoViewsFull;

    @SerializedName("video_views_half")
    @Nullable
    private final Integer videoViewsHalf;

    public AdsStatsFormat() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ AdsStatsFormat copy$default(AdsStatsFormat adsStatsFormat, Integer num, Integer num2, String str, Integer num3, Integer num4, String str2, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = adsStatsFormat.clicks;
        }
        return adsStatsFormat.copy(num, (i11 & 2) != 0 ? adsStatsFormat.linkExternalClicks : num2, (i11 & 4) != 0 ? adsStatsFormat.day : str, (i11 & 8) != 0 ? adsStatsFormat.impressions : num3, (i11 & 16) != 0 ? adsStatsFormat.joinRate : num4, (i11 & 32) != 0 ? adsStatsFormat.month : str2, (i11 & 64) != 0 ? adsStatsFormat.overall : num5, (i11 & 128) != 0 ? adsStatsFormat.reach : num6, (i11 & 256) != 0 ? adsStatsFormat.spent : num7, (i11 & 512) != 0 ? adsStatsFormat.videoClicksSite : num8, (i11 & 1024) != 0 ? adsStatsFormat.videoViews : num9, (i11 & 2048) != 0 ? adsStatsFormat.videoViewsFull : num10, (i11 & 4096) != 0 ? adsStatsFormat.videoViewsHalf : num11);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getClicks() {
        return this.clicks;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getVideoClicksSite() {
        return this.videoClicksSite;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getVideoViews() {
        return this.videoViews;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Integer getVideoViewsFull() {
        return this.videoViewsFull;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getVideoViewsHalf() {
        return this.videoViewsHalf;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getLinkExternalClicks() {
        return this.linkExternalClicks;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getDay() {
        return this.day;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getImpressions() {
        return this.impressions;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getJoinRate() {
        return this.joinRate;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getMonth() {
        return this.month;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getOverall() {
        return this.overall;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getReach() {
        return this.reach;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getSpent() {
        return this.spent;
    }

    @NotNull
    public final AdsStatsFormat copy(@Nullable Integer clicks, @Nullable Integer linkExternalClicks, @Nullable String day, @Nullable Integer impressions, @Nullable Integer joinRate, @Nullable String month, @Nullable Integer overall, @Nullable Integer reach, @Nullable Integer spent, @Nullable Integer videoClicksSite, @Nullable Integer videoViews, @Nullable Integer videoViewsFull, @Nullable Integer videoViewsHalf) {
        return new AdsStatsFormat(clicks, linkExternalClicks, day, impressions, joinRate, month, overall, reach, spent, videoClicksSite, videoViews, videoViewsFull, videoViewsHalf);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsStatsFormat)) {
            return false;
        }
        AdsStatsFormat adsStatsFormat = (AdsStatsFormat) other;
        return Intrinsics.areEqual(this.clicks, adsStatsFormat.clicks) && Intrinsics.areEqual(this.linkExternalClicks, adsStatsFormat.linkExternalClicks) && Intrinsics.areEqual(this.day, adsStatsFormat.day) && Intrinsics.areEqual(this.impressions, adsStatsFormat.impressions) && Intrinsics.areEqual(this.joinRate, adsStatsFormat.joinRate) && Intrinsics.areEqual(this.month, adsStatsFormat.month) && Intrinsics.areEqual(this.overall, adsStatsFormat.overall) && Intrinsics.areEqual(this.reach, adsStatsFormat.reach) && Intrinsics.areEqual(this.spent, adsStatsFormat.spent) && Intrinsics.areEqual(this.videoClicksSite, adsStatsFormat.videoClicksSite) && Intrinsics.areEqual(this.videoViews, adsStatsFormat.videoViews) && Intrinsics.areEqual(this.videoViewsFull, adsStatsFormat.videoViewsFull) && Intrinsics.areEqual(this.videoViewsHalf, adsStatsFormat.videoViewsHalf);
    }

    @Nullable
    public final Integer getClicks() {
        return this.clicks;
    }

    @Nullable
    public final String getDay() {
        return this.day;
    }

    @Nullable
    public final Integer getImpressions() {
        return this.impressions;
    }

    @Nullable
    public final Integer getJoinRate() {
        return this.joinRate;
    }

    @Nullable
    public final Integer getLinkExternalClicks() {
        return this.linkExternalClicks;
    }

    @Nullable
    public final String getMonth() {
        return this.month;
    }

    @Nullable
    public final Integer getOverall() {
        return this.overall;
    }

    @Nullable
    public final Integer getReach() {
        return this.reach;
    }

    @Nullable
    public final Integer getSpent() {
        return this.spent;
    }

    @Nullable
    public final Integer getVideoClicksSite() {
        return this.videoClicksSite;
    }

    @Nullable
    public final Integer getVideoViews() {
        return this.videoViews;
    }

    @Nullable
    public final Integer getVideoViewsFull() {
        return this.videoViewsFull;
    }

    @Nullable
    public final Integer getVideoViewsHalf() {
        return this.videoViewsHalf;
    }

    public int hashCode() {
        Integer num = this.clicks;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.linkExternalClicks;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.day;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.impressions;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.joinRate;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.month;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num5 = this.overall;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.reach;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.spent;
        int iHashCode9 = (iHashCode8 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.videoClicksSite;
        int iHashCode10 = (iHashCode9 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.videoViews;
        int iHashCode11 = (iHashCode10 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.videoViewsFull;
        int iHashCode12 = (iHashCode11 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.videoViewsHalf;
        return iHashCode12 + (num11 != null ? num11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsStatsFormat(clicks=" + this.clicks + ", linkExternalClicks=" + this.linkExternalClicks + ", day=" + this.day + ", impressions=" + this.impressions + ", joinRate=" + this.joinRate + ", month=" + this.month + ", overall=" + this.overall + ", reach=" + this.reach + ", spent=" + this.spent + ", videoClicksSite=" + this.videoClicksSite + ", videoViews=" + this.videoViews + ", videoViewsFull=" + this.videoViewsFull + ", videoViewsHalf=" + this.videoViewsHalf + ")";
    }

    public AdsStatsFormat(@Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str2, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Integer num8, @Nullable Integer num9, @Nullable Integer num10, @Nullable Integer num11) {
        this.clicks = num;
        this.linkExternalClicks = num2;
        this.day = str;
        this.impressions = num3;
        this.joinRate = num4;
        this.month = str2;
        this.overall = num5;
        this.reach = num6;
        this.spent = num7;
        this.videoClicksSite = num8;
        this.videoViews = num9;
        this.videoViewsFull = num10;
        this.videoViewsHalf = num11;
    }

    public /* synthetic */ AdsStatsFormat(Integer num, Integer num2, String str, Integer num3, Integer num4, String str2, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : num3, (i11 & 16) != 0 ? null : num4, (i11 & 32) != 0 ? null : str2, (i11 & 64) != 0 ? null : num5, (i11 & 128) != 0 ? null : num6, (i11 & 256) != 0 ? null : num7, (i11 & 512) != 0 ? null : num8, (i11 & 1024) != 0 ? null : num9, (i11 & 2048) != 0 ? null : num10, (i11 & 4096) != 0 ? null : num11);
    }
}
