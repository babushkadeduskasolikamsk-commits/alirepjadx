package com.aliexpress.aer.core.analytics;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.p125uc.webview.export.media.MessageID;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\rJ\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#R\u001b\u0010(\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/AERAnalyticsActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lcom/alibaba/aliexpress/masonry/track/d;", "", "contentLayoutId", "<init>", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "()V", MessageID.onPause, "onDestroy", "", "getPage", "()Ljava/lang/String;", "", "needTrack", "()Z", "Landroid/app/Activity;", "N1", "()Landroid/app/Activity;", "Lcom/alibaba/aliexpress/masonry/track/e;", "r1", "()Lcom/alibaba/aliexpress/masonry/track/e;", "", "H0", "()Ljava/util/Map;", "S0", "w1", "", "n1", "()Ljava/lang/Object;", "F", "Lkotlin/Lazy;", "q2", "()Lcom/alibaba/aliexpress/masonry/track/d;", "spmTrack", "Lcom/aliexpress/aer/core/analytics/h;", "p2", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class AERAnalyticsActivity extends LocaleActivity implements InterfaceC4085d {

    /* renamed from: F, reason: from kotlin metadata */
    public final Lazy spmTrack;

    public AERAnalyticsActivity() {
        this(0, 1, null);
    }

    /* renamed from: r2 */
    public static final AERAnalyticsActivity m19641r2(AERAnalyticsActivity aERAnalyticsActivity) {
        return aERAnalyticsActivity;
    }

    /* renamed from: s2 */
    public static final InterfaceC4085d m19642s2(AERAnalyticsActivity aERAnalyticsActivity) {
        return aERAnalyticsActivity.getAnalytics().m19952B();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: B0 */
    public /* synthetic */ String mo17154B0() {
        return AbstractC4084c.m17151a(this);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        Map mapMo17146H0 = m19643q2().mo17146H0();
        Intrinsics.checkNotNullExpressionValue(mapMo17146H0, "getKvMap(...)");
        return MapsKt.toMutableMap(mapMo17146H0);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: I0 */
    public /* synthetic */ boolean mo17155I0() {
        return AbstractC4084c.m17153c(this);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: N1 */
    public Activity mo17147N1() {
        Activity activityMo17147N1 = m19643q2().mo17147N1();
        Intrinsics.checkNotNullExpressionValue(activityMo17147N1, "getHostActivity(...)");
        return activityMo17147N1;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: S0 */
    public String mo17148S0() {
        String strMo17148S0 = m19643q2().mo17148S0();
        Intrinsics.checkNotNullExpressionValue(strMo17148S0, "getPageId(...)");
        return strMo17148S0;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        String page = m19643q2().getPage();
        Intrinsics.checkNotNullExpressionValue(page, "getPage(...)");
        return page;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public /* synthetic */ String getSPM_B() {
        return AbstractC4084c.m17152b(this);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: n1 */
    public Object mo17149n1() {
        return m19643q2().mo17149n1();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return m19643q2().needTrack();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getAnalytics().m19956F(new Function0() { // from class: com.aliexpress.aer.core.analytics.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AERAnalyticsActivity.m19641r2(this.f17153a);
            }
        });
        TrackUtil.updateCurPage(this);
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        getAnalytics().m19956F(null);
        super.onDestroy();
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getAnalytics().m19953C();
        if (needTrack()) {
            TrackUtil.updateSpm(this, this);
            TrackUtil.onPageLeave(this, false);
        }
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getAnalytics().m19954D();
        if (!needTrack()) {
            TrackUtil.trySkipPage(this);
            return;
        }
        TrackUtil.updateCurPage(this);
        Map mapMo17146H0 = mo17146H0();
        if (mapMo17146H0 == null) {
            mapMo17146H0 = MapsKt.emptyMap();
        }
        TrackUtil.onPageEnter(this, false, mapMo17146H0);
    }

    /* renamed from: p2 */
    public abstract C4777h getAnalytics();

    /* renamed from: q2 */
    public final InterfaceC4085d m19643q2() {
        return (InterfaceC4085d) this.spmTrack.getValue();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: r1 */
    public C4086e mo17156r1() {
        C4086e c4086eMo17156r1 = m19643q2().mo17156r1();
        Intrinsics.checkNotNullExpressionValue(c4086eMo17156r1, "getSpmTracker(...)");
        return c4086eMo17156r1;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: w1 */
    public void mo17150w1() {
        m19643q2().mo17150w1();
    }

    public /* synthetic */ AERAnalyticsActivity(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public AERAnalyticsActivity(int i11) {
        super(i11);
        this.spmTrack = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AERAnalyticsActivity.m19642s2(this.f16985a);
            }
        });
    }
}
