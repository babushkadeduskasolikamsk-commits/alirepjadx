package com.p130vk.sdk.api.stats.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/stats/dto/StatsPeriod;", "", "activity", "Lcom/vk/sdk/api/stats/dto/StatsActivity;", "periodFrom", "", "periodTo", "reach", "Lcom/vk/sdk/api/stats/dto/StatsReach;", "visitors", "Lcom/vk/sdk/api/stats/dto/StatsViews;", "(Lcom/vk/sdk/api/stats/dto/StatsActivity;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/stats/dto/StatsReach;Lcom/vk/sdk/api/stats/dto/StatsViews;)V", "getActivity", "()Lcom/vk/sdk/api/stats/dto/StatsActivity;", "getPeriodFrom", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPeriodTo", "getReach", "()Lcom/vk/sdk/api/stats/dto/StatsReach;", "getVisitors", "()Lcom/vk/sdk/api/stats/dto/StatsViews;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/vk/sdk/api/stats/dto/StatsActivity;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/stats/dto/StatsReach;Lcom/vk/sdk/api/stats/dto/StatsViews;)Lcom/vk/sdk/api/stats/dto/StatsPeriod;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StatsPeriod {

    @SerializedName("activity")
    @Nullable
    private final StatsActivity activity;

    @SerializedName("period_from")
    @Nullable
    private final Integer periodFrom;

    @SerializedName("period_to")
    @Nullable
    private final Integer periodTo;

    @SerializedName("reach")
    @Nullable
    private final StatsReach reach;

    @SerializedName("visitors")
    @Nullable
    private final StatsViews visitors;

    public StatsPeriod() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ StatsPeriod copy$default(StatsPeriod statsPeriod, StatsActivity statsActivity, Integer num, Integer num2, StatsReach statsReach, StatsViews statsViews, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            statsActivity = statsPeriod.activity;
        }
        if ((i11 & 2) != 0) {
            num = statsPeriod.periodFrom;
        }
        if ((i11 & 4) != 0) {
            num2 = statsPeriod.periodTo;
        }
        if ((i11 & 8) != 0) {
            statsReach = statsPeriod.reach;
        }
        if ((i11 & 16) != 0) {
            statsViews = statsPeriod.visitors;
        }
        StatsViews statsViews2 = statsViews;
        Integer num3 = num2;
        return statsPeriod.copy(statsActivity, num, num3, statsReach, statsViews2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final StatsActivity getActivity() {
        return this.activity;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getPeriodFrom() {
        return this.periodFrom;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getPeriodTo() {
        return this.periodTo;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final StatsReach getReach() {
        return this.reach;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final StatsViews getVisitors() {
        return this.visitors;
    }

    @NotNull
    public final StatsPeriod copy(@Nullable StatsActivity activity, @Nullable Integer periodFrom, @Nullable Integer periodTo, @Nullable StatsReach reach, @Nullable StatsViews visitors) {
        return new StatsPeriod(activity, periodFrom, periodTo, reach, visitors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatsPeriod)) {
            return false;
        }
        StatsPeriod statsPeriod = (StatsPeriod) other;
        return Intrinsics.areEqual(this.activity, statsPeriod.activity) && Intrinsics.areEqual(this.periodFrom, statsPeriod.periodFrom) && Intrinsics.areEqual(this.periodTo, statsPeriod.periodTo) && Intrinsics.areEqual(this.reach, statsPeriod.reach) && Intrinsics.areEqual(this.visitors, statsPeriod.visitors);
    }

    @Nullable
    public final StatsActivity getActivity() {
        return this.activity;
    }

    @Nullable
    public final Integer getPeriodFrom() {
        return this.periodFrom;
    }

    @Nullable
    public final Integer getPeriodTo() {
        return this.periodTo;
    }

    @Nullable
    public final StatsReach getReach() {
        return this.reach;
    }

    @Nullable
    public final StatsViews getVisitors() {
        return this.visitors;
    }

    public int hashCode() {
        StatsActivity statsActivity = this.activity;
        int iHashCode = (statsActivity == null ? 0 : statsActivity.hashCode()) * 31;
        Integer num = this.periodFrom;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.periodTo;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        StatsReach statsReach = this.reach;
        int iHashCode4 = (iHashCode3 + (statsReach == null ? 0 : statsReach.hashCode())) * 31;
        StatsViews statsViews = this.visitors;
        return iHashCode4 + (statsViews != null ? statsViews.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StatsPeriod(activity=" + this.activity + ", periodFrom=" + this.periodFrom + ", periodTo=" + this.periodTo + ", reach=" + this.reach + ", visitors=" + this.visitors + ")";
    }

    public StatsPeriod(@Nullable StatsActivity statsActivity, @Nullable Integer num, @Nullable Integer num2, @Nullable StatsReach statsReach, @Nullable StatsViews statsViews) {
        this.activity = statsActivity;
        this.periodFrom = num;
        this.periodTo = num2;
        this.reach = statsReach;
        this.visitors = statsViews;
    }

    public /* synthetic */ StatsPeriod(StatsActivity statsActivity, Integer num, Integer num2, StatsReach statsReach, StatsViews statsViews, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : statsActivity, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : statsReach, (i11 & 16) != 0 ? null : statsViews);
    }
}
