package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Hg */
/* loaded from: classes6.dex */
public final class C15676Hg extends BaseRequestConfig.BaseRequestArguments {

    /* renamed from: a */
    @Nullable
    public final String f46209a;

    /* renamed from: b */
    @Nullable
    public final Location f46210b;

    /* renamed from: c */
    public final boolean f46211c;

    /* renamed from: d */
    public final boolean f46212d;

    /* renamed from: e */
    public final int f46213e;

    /* renamed from: f */
    public final int f46214f;

    /* renamed from: g */
    public final int f46215g;

    /* renamed from: h */
    public final boolean f46216h;

    /* renamed from: i */
    public final boolean f46217i;

    /* renamed from: j */
    @Nullable
    public final Map<String, String> f46218j;

    /* renamed from: k */
    public final int f46219k;

    public C15676Hg(@NonNull C15614F4 c15614f4) {
        this(c15614f4.f46084a, c15614f4.f46085b, c15614f4.f46086c, c15614f4.f46087d, c15614f4.f46088e, c15614f4.f46089f, c15614f4.f46090g, c15614f4.f46091h, c15614f4.f46092i, c15614f4.f46093j, c15614f4.f46094k);
    }

    /* renamed from: a */
    public static C15676Hg m53862a() {
        return new C15676Hg(null, null, null, null, null, null, null, null, null, null, null);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C15676Hg mergeFrom(@NonNull C15614F4 c15614f4) {
        return new C15676Hg((String) WrapUtils.getOrDefaultNullable(c15614f4.f46084a, this.f46209a), (Boolean) WrapUtils.getOrDefaultNullable(c15614f4.f46085b, Boolean.valueOf(this.f46211c)), (Location) WrapUtils.getOrDefaultNullable(c15614f4.f46086c, this.f46210b), (Boolean) WrapUtils.getOrDefaultNullable(c15614f4.f46087d, Boolean.valueOf(this.f46212d)), (Integer) WrapUtils.getOrDefaultNullable(c15614f4.f46088e, Integer.valueOf(this.f46213e)), (Integer) WrapUtils.getOrDefaultNullable(c15614f4.f46089f, Integer.valueOf(this.f46214f)), (Integer) WrapUtils.getOrDefaultNullable(c15614f4.f46090g, Integer.valueOf(this.f46215g)), (Boolean) WrapUtils.getOrDefaultNullable(c15614f4.f46091h, Boolean.valueOf(this.f46216h)), (Boolean) WrapUtils.getOrDefaultNullable(c15614f4.f46092i, Boolean.valueOf(this.f46217i)), (Map) WrapUtils.getOrDefaultNullable(c15614f4.f46093j, this.f46218j), (Integer) WrapUtils.getOrDefaultNullable(c15614f4.f46094k, Integer.valueOf(this.f46219k)));
    }

    public C15676Hg(String str, Boolean bool, Location location, Boolean bool2, Integer num, Integer num2, Integer num3, Boolean bool3, Boolean bool4, Map map, Integer num4) {
        this.f46209a = str;
        Boolean bool5 = Boolean.FALSE;
        this.f46211c = ((Boolean) WrapUtils.getOrDefault(bool, bool5)).booleanValue();
        this.f46210b = location;
        this.f46212d = ((Boolean) WrapUtils.getOrDefault(bool2, bool5)).booleanValue();
        this.f46213e = Math.max(10, ((Integer) WrapUtils.getOrDefault(num, 10)).intValue());
        this.f46214f = ((Integer) WrapUtils.getOrDefault(num2, 7)).intValue();
        this.f46215g = ((Integer) WrapUtils.getOrDefault(num3, 90)).intValue();
        this.f46216h = ((Boolean) WrapUtils.getOrDefault(bool3, bool5)).booleanValue();
        this.f46217i = ((Boolean) WrapUtils.getOrDefault(bool4, Boolean.TRUE)).booleanValue();
        this.f46218j = map;
        this.f46219k = ((Integer) WrapUtils.getOrDefault(num4, 1000)).intValue();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean compareWithOtherArguments(@NonNull C15614F4 c15614f4) {
        Location location;
        Map<String, String> map;
        String str;
        Boolean bool = c15614f4.f46085b;
        if (bool != null && this.f46211c != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = c15614f4.f46087d;
        if (bool2 != null && this.f46212d != bool2.booleanValue()) {
            return false;
        }
        Integer num = c15614f4.f46088e;
        if (num != null && this.f46213e != num.intValue()) {
            return false;
        }
        Integer num2 = c15614f4.f46089f;
        if (num2 != null && this.f46214f != num2.intValue()) {
            return false;
        }
        Integer num3 = c15614f4.f46090g;
        if (num3 != null && this.f46215g != num3.intValue()) {
            return false;
        }
        Boolean bool3 = c15614f4.f46091h;
        if (bool3 != null && this.f46216h != bool3.booleanValue()) {
            return false;
        }
        Boolean bool4 = c15614f4.f46092i;
        if (bool4 != null && this.f46217i != bool4.booleanValue()) {
            return false;
        }
        String str2 = c15614f4.f46084a;
        if (str2 != null && ((str = this.f46209a) == null || !str.equals(str2))) {
            return false;
        }
        Map<String, String> map2 = c15614f4.f46093j;
        if (map2 != null && ((map = this.f46218j) == null || !map.equals(map2))) {
            return false;
        }
        Integer num4 = c15614f4.f46094k;
        if (num4 != null && this.f46219k != num4.intValue()) {
            return false;
        }
        Location location2 = c15614f4.f46086c;
        if (location2 == null || (location = this.f46210b) == location2) {
            return true;
        }
        if (location != null && location.getTime() == location2.getTime() && ((!AndroidUtils.isApiAchieved(17) || location.getElapsedRealtimeNanos() == location2.getElapsedRealtimeNanos()) && Double.compare(location2.getLatitude(), location.getLatitude()) == 0 && Double.compare(location2.getLongitude(), location.getLongitude()) == 0 && Double.compare(location2.getAltitude(), location.getAltitude()) == 0 && Float.compare(location2.getSpeed(), location.getSpeed()) == 0 && Float.compare(location2.getBearing(), location.getBearing()) == 0 && Float.compare(location2.getAccuracy(), location.getAccuracy()) == 0 && ((!AndroidUtils.isApiAchieved(26) || (Float.compare(location2.getVerticalAccuracyMeters(), location.getVerticalAccuracyMeters()) == 0 && Float.compare(location2.getSpeedAccuracyMetersPerSecond(), location.getSpeedAccuracyMetersPerSecond()) == 0 && Float.compare(location2.getBearingAccuracyDegrees(), location.getBearingAccuracyDegrees()) == 0)) && (location.getProvider() == null ? location2.getProvider() == null : location.getProvider().equals(location2.getProvider()))))) {
            if (location.getExtras() != null) {
                if (location.getExtras().equals(location2.getExtras())) {
                    return true;
                }
            } else if (location2.getExtras() == null) {
                return true;
            }
        }
        return false;
    }
}
