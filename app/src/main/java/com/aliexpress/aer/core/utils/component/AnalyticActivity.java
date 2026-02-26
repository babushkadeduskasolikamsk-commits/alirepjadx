package com.aliexpress.aer.core.utils.component;

import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.media.MessageID;
import gi.C14874a;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p548r9.AbstractC20694c;
import p607sp.AbstractC21585b;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Deprecated(message = "Use com.aliexpress.aer.core.analytics.AERAnalyticsActivity instead")
@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0003R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u0004\u0018\u00010\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001cR$\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/core/utils/component/AnalyticActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Lcom/alibaba/aliexpress/masonry/track/d;", "l2", "()Lcom/alibaba/aliexpress/masonry/track/d;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", MessageID.onPause, "n2", "o2", "", "D", "Ljava/lang/String;", "tag", "", "E", "Z", "m2", "()Z", "isNeedTrack", "F", "h2", "()Ljava/lang/String;", "analyticPageId", "k2", "spmB", "i2", "analyticPageName", "", "j2", "()Ljava/util/Map;", "analyticsKvMap", "core-utils_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class AnalyticActivity extends CoreActivity {

    /* renamed from: D, reason: from kotlin metadata */
    public final String tag;

    /* renamed from: E, reason: from kotlin metadata */
    public final boolean isNeedTrack;

    /* renamed from: F, reason: from kotlin metadata */
    public final String analyticPageId;

    public AnalyticActivity() {
        super(0, 1, null);
        this.tag = "AnalyticActivity";
        this.isNeedTrack = true;
    }

    /* renamed from: h2, reason: from getter */
    public String getAnalyticPageId() {
        return this.analyticPageId;
    }

    /* renamed from: i2 */
    public abstract String m21539i2();

    /* renamed from: j2 */
    public abstract Map m21540j2();

    /* renamed from: k2 */
    public abstract String m21541k2();

    /* renamed from: l2 */
    public final InterfaceC4085d m21542l2() {
        try {
            return new C14874a(this, getIsNeedTrack(), m21541k2(), m21539i2(), getAnalyticPageId(), m21540j2());
        } catch (Throwable th2) {
            AbstractC8190i.m30864b(this.tag, getClass().getSimpleName() + ": Cannot create SpmPageTrack", th2, new Object[0]);
            return new C14874a(this, false, null, null, null, null, 62, null);
        }
    }

    /* renamed from: m2, reason: from getter */
    public boolean getIsNeedTrack() {
        return this.isNeedTrack;
    }

    /* renamed from: n2 */
    public final void m21544n2() {
        String activityReferrer;
        if (!Intrinsics.areEqual(getIntent().getAction(), "android.intent.action.VIEW") || getIntent().getData() == null) {
            return;
        }
        String strValueOf = String.valueOf(getIntent().getData());
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService == null || (activityReferrer = trafficService.getActivityReferrer(this)) == null) {
            activityReferrer = "";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TrackUtil.onCommitEvent("Traffic_Entrance_Outside", MapsKt.mapOf(TuplesKt.m57998to("url", strValueOf), TuplesKt.m57998to("srcApp", activityReferrer)));
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            if (getIntent().getCategories().contains("android.intent.category.DEFAULT") && getIntent().getCategories().contains("android.intent.category.BROWSABLE")) {
                TrackUtil.onCommitEvent("GlobalSiteToApp", MapsKt.mapOf(TuplesKt.m57998to("url", strValueOf), TuplesKt.m57998to("sourceApplication", activityReferrer), TuplesKt.m57998to("ScreenType", AbstractC21585b.c.m69239c())));
            }
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* renamed from: o2 */
    public final void m21545o2() {
        TrafficService trafficService;
        if (!TextUtils.isEmpty(getIntent().getStringExtra("navPreMark")) || (trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class)) == null) {
            return;
        }
        trafficService.trackEvent("open");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            Result.Companion companion = Result.INSTANCE;
            InterfaceC4085d interfaceC4085dM21542l2 = m21542l2();
            TrackUtil.updateCurPage(interfaceC4085dM21542l2);
            TrackUtil.onActivityCreate(interfaceC4085dM21542l2);
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        m21544n2();
        m21545o2();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            Result.Companion companion = Result.INSTANCE;
            InterfaceC4085d interfaceC4085dM21542l2 = m21542l2();
            if (interfaceC4085dM21542l2.needTrack()) {
                TrackUtil.updateSpm(this, interfaceC4085dM21542l2);
                TrackUtil.onPageLeave(interfaceC4085dM21542l2, false);
            }
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Map mapM21540j2;
        super.onResume();
        try {
            Result.Companion companion = Result.INSTANCE;
            InterfaceC4085d interfaceC4085dM21542l2 = m21542l2();
            if (interfaceC4085dM21542l2.needTrack()) {
                TrackUtil.updateCurPage(interfaceC4085dM21542l2);
                try {
                    mapM21540j2 = m21540j2();
                } catch (Exception e11) {
                    AbstractC8190i.m30865c(this.tag, "getKvMap has exception" + e11, new Object[0]);
                    mapM21540j2 = null;
                }
                TrackUtil.onPageEnter(interfaceC4085dM21542l2, false, mapM21540j2);
            } else {
                TrackUtil.trySkipPage(interfaceC4085dM21542l2);
            }
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
