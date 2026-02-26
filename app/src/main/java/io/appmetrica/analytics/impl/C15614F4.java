package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: io.appmetrica.analytics.impl.F4 */
/* loaded from: classes6.dex */
public final class C15614F4 implements ArgumentsMerger {

    /* renamed from: a */
    @Nullable
    public final String f46084a;

    /* renamed from: b */
    @Nullable
    public final Boolean f46085b;

    /* renamed from: c */
    @Nullable
    public final Location f46086c;

    /* renamed from: d */
    @Nullable
    public final Boolean f46087d;

    /* renamed from: e */
    @Nullable
    public final Integer f46088e;

    /* renamed from: f */
    @Nullable
    public final Integer f46089f;

    /* renamed from: g */
    @Nullable
    public final Integer f46090g;

    /* renamed from: h */
    @Nullable
    public final Boolean f46091h;

    /* renamed from: i */
    @Nullable
    public final Boolean f46092i;

    /* renamed from: j */
    @Nullable
    public final Map<String, String> f46093j;

    /* renamed from: k */
    @Nullable
    public final Integer f46094k;

    /* renamed from: l */
    @Nullable
    public final Boolean f46095l;

    /* renamed from: m */
    @Nullable
    public final Boolean f46096m;

    public C15614F4(String str, Boolean bool, Location location, Boolean bool2, Integer num, Integer num2, Integer num3, Boolean bool3, Boolean bool4, Map map, Integer num4, Boolean bool5, Boolean bool6) {
        this.f46084a = str;
        this.f46085b = bool;
        this.f46086c = location;
        this.f46087d = bool2;
        this.f46088e = num;
        this.f46089f = num2;
        this.f46090g = num3;
        this.f46091h = bool3;
        this.f46092i = bool4;
        this.f46093j = map;
        this.f46094k = num4;
        this.f46095l = bool5;
        this.f46096m = bool6;
    }

    /* renamed from: a */
    public final boolean m53795a(@NonNull C15614F4 c15614f4) {
        return equals(c15614f4);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C15614F4 mergeFrom(@NonNull C15614F4 c15614f4) {
        return new C15614F4((String) WrapUtils.getOrDefaultNullable(this.f46084a, c15614f4.f46084a), (Boolean) WrapUtils.getOrDefaultNullable(this.f46085b, c15614f4.f46085b), (Location) WrapUtils.getOrDefaultNullable(this.f46086c, c15614f4.f46086c), (Boolean) WrapUtils.getOrDefaultNullable(this.f46087d, c15614f4.f46087d), (Integer) WrapUtils.getOrDefaultNullable(this.f46088e, c15614f4.f46088e), (Integer) WrapUtils.getOrDefaultNullable(this.f46089f, c15614f4.f46089f), (Integer) WrapUtils.getOrDefaultNullable(this.f46090g, c15614f4.f46090g), (Boolean) WrapUtils.getOrDefaultNullable(this.f46091h, c15614f4.f46091h), (Boolean) WrapUtils.getOrDefaultNullable(this.f46092i, c15614f4.f46092i), (Map) WrapUtils.getOrDefaultNullable(this.f46093j, c15614f4.f46093j), (Integer) WrapUtils.getOrDefaultNullable(this.f46094k, c15614f4.f46094k), (Boolean) WrapUtils.getOrDefaultNullable(this.f46095l, c15614f4.f46095l), (Boolean) WrapUtils.getOrDefaultNullable(this.f46096m, c15614f4.f46096m));
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    public final boolean compareWithOtherArguments(@NonNull Object obj) {
        return equals((C15614F4) obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C15614F4.class != obj.getClass()) {
            return false;
        }
        C15614F4 c15614f4 = (C15614F4) obj;
        if (Objects.equals(this.f46084a, c15614f4.f46084a) && Objects.equals(this.f46085b, c15614f4.f46085b) && Objects.equals(this.f46086c, c15614f4.f46086c) && Objects.equals(this.f46087d, c15614f4.f46087d) && Objects.equals(this.f46088e, c15614f4.f46088e) && Objects.equals(this.f46089f, c15614f4.f46089f) && Objects.equals(this.f46090g, c15614f4.f46090g) && Objects.equals(this.f46091h, c15614f4.f46091h) && Objects.equals(this.f46092i, c15614f4.f46092i) && Objects.equals(this.f46093j, c15614f4.f46093j) && Objects.equals(this.f46094k, c15614f4.f46094k) && Objects.equals(this.f46095l, c15614f4.f46095l)) {
            return Objects.equals(this.f46096m, c15614f4.f46096m);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f46084a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Boolean bool = this.f46085b;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Location location = this.f46086c;
        int iHashCode3 = (iHashCode2 + (location != null ? location.hashCode() : 0)) * 31;
        Boolean bool2 = this.f46087d;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Integer num = this.f46088e;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f46089f;
        int iHashCode6 = (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.f46090g;
        int iHashCode7 = (iHashCode6 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Boolean bool3 = this.f46091h;
        int iHashCode8 = (iHashCode7 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.f46092i;
        int iHashCode9 = (iHashCode8 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Map<String, String> map = this.f46093j;
        int iHashCode10 = (iHashCode9 + (map != null ? map.hashCode() : 0)) * 31;
        Integer num4 = this.f46094k;
        int iHashCode11 = (iHashCode10 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Boolean bool5 = this.f46095l;
        int iHashCode12 = (iHashCode11 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
        Boolean bool6 = this.f46096m;
        return iHashCode12 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public C15614F4(@NonNull CounterConfiguration counterConfiguration, @Nullable Map<String, String> map) {
        this(counterConfiguration.getApiKey(), counterConfiguration.isLocationTrackingEnabled(), counterConfiguration.getManualLocation(), counterConfiguration.isFirstActivationAsUpdate(), counterConfiguration.getSessionTimeout(), counterConfiguration.getMaxReportsCount(), counterConfiguration.getDispatchPeriod(), counterConfiguration.isLogEnabled(), counterConfiguration.getDataSendingEnabled(), map, counterConfiguration.getMaxReportsInDbCount(), counterConfiguration.getReportNativeCrashesEnabled(), counterConfiguration.isRevenueAutoTrackingEnabled());
    }

    public C15614F4() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
