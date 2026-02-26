package io.appmetrica.analytics.coreapi.internal.identifiers;

import androidx.annotation.NonNull;

/* loaded from: classes5.dex */
public class AdvertisingIdsHolder {

    /* renamed from: a */
    private final AdTrackingInfoResult f45684a;

    /* renamed from: b */
    private final AdTrackingInfoResult f45685b;

    /* renamed from: c */
    private final AdTrackingInfoResult f45686c;

    public AdvertisingIdsHolder() {
        this(new AdTrackingInfoResult(), new AdTrackingInfoResult(), new AdTrackingInfoResult());
    }

    @NonNull
    public AdTrackingInfoResult getGoogle() {
        return this.f45684a;
    }

    @NonNull
    public AdTrackingInfoResult getHuawei() {
        return this.f45685b;
    }

    @NonNull
    public AdTrackingInfoResult getYandex() {
        return this.f45686c;
    }

    public String toString() {
        return "AdvertisingIdsHolder{mGoogle=" + this.f45684a + ", mHuawei=" + this.f45685b + ", yandex=" + this.f45686c + '}';
    }

    public AdvertisingIdsHolder(@NonNull AdTrackingInfoResult adTrackingInfoResult, @NonNull AdTrackingInfoResult adTrackingInfoResult2, @NonNull AdTrackingInfoResult adTrackingInfoResult3) {
        this.f45684a = adTrackingInfoResult;
        this.f45685b = adTrackingInfoResult2;
        this.f45686c = adTrackingInfoResult3;
    }
}
