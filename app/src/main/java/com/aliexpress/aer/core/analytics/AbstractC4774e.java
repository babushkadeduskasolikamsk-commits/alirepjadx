package com.aliexpress.aer.core.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.masonry.track.visibility.C4089a;
import com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.analytics.aer.page.C4749b;
import com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker;
import com.p129ut.mini.UTAnalytics;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p156df.C14024b;
import p268hf.C15113a;
import p268hf.InterfaceC15115c;
import p364kf.C17759a;
import p487p7.InterfaceC20091a;
import se.AbstractC21520b;

@Metadata(m57990d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\u0015J\u000f\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010\u0015J\u000f\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010\u0015J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010\u0015J\u000f\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010\u0015J\u000f\u0010+\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010\u0015J\u0017\u0010.\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0013¢\u0006\u0004\b3\u0010\u0015J\u000f\u00104\u001a\u00020\u0013H\u0004¢\u0006\u0004\b4\u0010\u0015J\u0019\u00105\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b5\u00102J\r\u00106\u001a\u00020\u0013¢\u0006\u0004\b6\u0010\u0015J!\u00109\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u00032\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u001d\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010@0?H\u0014¢\u0006\u0004\bA\u0010BJ)\u0010E\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010C\u001a\u00020,2\b\b\u0002\u0010D\u001a\u00020,¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\f¢\u0006\u0004\bG\u0010\u000eJ\r\u0010H\u001a\u00020,¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u0004\u0018\u00010@¢\u0006\u0004\bM\u0010NJ\r\u0010P\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\u0019\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0R¢\u0006\u0004\bS\u0010BJ\r\u0010T\u001a\u00020\f¢\u0006\u0004\bT\u0010\u000eJ\u000f\u0010U\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bU\u0010\u000eJ\r\u0010V\u001a\u00020\f¢\u0006\u0004\bV\u0010\u000eJ\r\u0010W\u001a\u00020\u0013¢\u0006\u0004\bW\u0010\u0015J\r\u0010Y\u001a\u00020X¢\u0006\u0004\bY\u0010ZR\u001c\u0010^\u001a\u0004\u0018\u00010\f8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010\u000eR\u001b\u0010c\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010f\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010i\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u001a\u0010l\u001a\u00020,8\u0014X\u0094D¢\u0006\f\n\u0004\bj\u0010h\u001a\u0004\bk\u0010IR\u001a\u0010o\u001a\u00020,8\u0014X\u0094D¢\u0006\f\n\u0004\bm\u0010h\u001a\u0004\bn\u0010IR\u0016\u0010r\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR \u0010t\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010BR\u0014\u0010x\u001a\u00020u8&X¦\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0014\u0010z\u001a\u00020,8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\by\u0010I¨\u0006{"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/e;", "Landroidx/fragment/app/Fragment;", "Lcom/alibaba/aliexpress/masonry/track/d;", "Lp7/a;", "Lcom/alibaba/aliexpress/masonry/track/visibility/b;", "", "contentLayoutId", "<init>", "(I)V", "Lcom/aliexpress/aer/core/analytics/aer/page/b;", "P4", "()Lcom/aliexpress/aer/core/analytics/aer/page/b;", "", "V4", "()Ljava/lang/String;", "parameters", "Q4", "(Lcom/aliexpress/aer/core/analytics/aer/page/b;)Ljava/lang/String;", "S4", "", "O4", "()V", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "K3", "I3", "E3", "L3", "v3", "t3", "w3", "", "hidden", "y3", "(Z)V", "lifecycleOwner", "W0", "(Lp7/a;)V", "c5", "d5", "L0", "e5", "Lcom/alibaba/aliexpress/masonry/track/visibility/VisibilityLifecycle$VisibleState;", "visibleState", "G0", "(Lp7/a;Lcom/alibaba/aliexpress/masonry/track/visibility/VisibilityLifecycle$VisibleState;)V", "Landroid/content/Intent;", "intent", "H4", "(Landroid/content/Intent;)V", "", "", "T4", "()Ljava/util/Map;", "reportPageView", "updatePageLoadId", "f5", "(Lcom/aliexpress/aer/core/analytics/aer/page/b;ZZ)V", "getPage", "needTrack", "()Z", "Landroid/app/Activity;", "N1", "()Landroid/app/Activity;", "n1", "()Ljava/lang/Object;", "Lcom/alibaba/aliexpress/masonry/track/e;", "r1", "()Lcom/alibaba/aliexpress/masonry/track/e;", "", "H0", "S0", "getSPM_B", "B0", "w1", "Lcom/alibaba/aliexpress/masonry/track/visibility/VisibilityLifecycle;", "Y0", "()Lcom/alibaba/aliexpress/masonry/track/visibility/VisibilityLifecycle;", "t0", "Ljava/lang/String;", "U4", "localTrackerPageName", "u0", "Lkotlin/Lazy;", "X4", "()Lcom/alibaba/aliexpress/masonry/track/d;", "spmTrack", "v0", "Lcom/alibaba/aliexpress/masonry/track/visibility/VisibilityLifecycle;", "visibilityLifecycle", "w0", "Z", "reportPageViewOnEnter", "x0", "a5", "isNative", "y0", "Z4", "isModal", "z0", "Lcom/aliexpress/aer/core/analytics/aer/page/b;", "pageParameters", "Y4", "urlParams", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "W4", "reportLocalAnalyticsPageEvents", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAERAnalyticsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AERAnalyticsFragment.kt\ncom/aliexpress/aer/core/analytics/AERAnalyticsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n1#2:327\n*E\n"})
/* renamed from: com.aliexpress.aer.core.analytics.e */
/* loaded from: classes.dex */
public abstract class AbstractC4774e extends Fragment implements InterfaceC4085d, InterfaceC20091a, InterfaceC4090b {

    /* renamed from: t0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: u0, reason: from kotlin metadata */
    public final Lazy spmTrack;

    /* renamed from: v0, reason: from kotlin metadata */
    public final VisibilityLifecycle visibilityLifecycle;

    /* renamed from: w0, reason: from kotlin metadata */
    public boolean reportPageViewOnEnter;

    /* renamed from: x0, reason: from kotlin metadata */
    public final boolean isNative;

    /* renamed from: y0, reason: from kotlin metadata */
    public final boolean isModal;

    /* renamed from: z0, reason: from kotlin metadata */
    public C4749b pageParameters;

    public AbstractC4774e() {
        this(0, 1, null);
    }

    /* renamed from: X4 */
    private final InterfaceC4085d m19929X4() {
        return (InterfaceC4085d) this.spmTrack.getValue();
    }

    /* renamed from: b5 */
    public static final FragmentActivity m19930b5(AbstractC4774e abstractC4774e) {
        return abstractC4774e.m9576d2();
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m19931g5(AbstractC4774e abstractC4774e, C4749b c4749b, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPageParametersUpdated");
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        abstractC4774e.m19947f5(c4749b, z11, z12);
    }

    /* renamed from: h5 */
    public static final InterfaceC4085d m19932h5(AbstractC4774e abstractC4774e) {
        return abstractC4774e.mo19544R4().m19952B();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: B0 */
    public final String mo17154B0() {
        String strMo17154B0 = m19929X4().mo17154B0();
        return strMo17154B0 == null ? "a2g2l" : strMo17154B0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        this.visibilityLifecycle.mo17180d();
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.i.f44756a);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: G0 */
    public void mo17184G0(InterfaceC20091a lifecycleOwner, VisibilityLifecycle.VisibleState visibleState) {
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public final Map mo17146H0() {
        Map mapMo17146H0 = m19929X4().mo17146H0();
        Intrinsics.checkNotNullExpressionValue(mapMo17146H0, "getKvMap(...)");
        return MapsKt.toMutableMap(MapsKt.plus(mapMo17146H0, m19941Y4()));
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: H4 */
    public void mo9525H4(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.mo9525H4(intent);
        if (intent.getBooleanExtra("ignoreSpm", false)) {
            return;
        }
        TrackUtil.injectSpmUrl2Intent(intent, this);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: I0 */
    public /* synthetic */ boolean mo17155I0() {
        return AbstractC4084c.m17153c(this);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        if (!m9568a3()) {
            this.visibilityLifecycle.mo17177a();
        }
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.j.f44758a);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.k.f44760a);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: L0 */
    public void mo17185L0(InterfaceC20091a lifecycleOwner) {
        mo19544R4().m19953C();
        m19946e5();
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.h.f44754a);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.l.f44762a);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: N1 */
    public final Activity mo17147N1() {
        return m19929X4().mo17147N1();
    }

    /* renamed from: O4 */
    public final void m19933O4() {
        Map<String, String> pageProperties = UTAnalytics.getInstance().getDefaultTracker().getPageProperties(mo17149n1());
        String strM19845c = this.pageParameters.m19845c();
        if (strM19845c == null || strM19845c.length() == 0) {
            return;
        }
        String str = pageProperties != null ? pageProperties.get("AerABTest") : null;
        if (str == null || str.length() == 0) {
            C14024b.f41548a.m49619e("Missing 'AerABTest' on page " + getPage() + "; ut keys: " + pageProperties.keySet());
        }
    }

    /* renamed from: P4 */
    public final C4749b m19934P4() {
        C4749b c4749b = this.pageParameters;
        String strM19853k = c4749b.m19853k();
        if (strM19853k == null) {
            strM19853k = getLocalTrackerPageName();
        }
        String strM19967x = mo19544R4().m19967x();
        String strMo17148S0 = mo17148S0();
        if (!needTrack()) {
            strMo17148S0 = null;
        }
        return C4749b.m19843b(c4749b, strM19853k, strM19967x, C17759a.m57867v() ? AbstractC4748a.m19840b(this) : AbstractC21520b.m69057b(this), null, null, null, m19938V4(), null, null, null, null, strMo17148S0, mo19939W4(), getIsNative(), getIsModal(), null, null, null, null, mo19937T4(), 493496, null);
    }

    /* renamed from: Q4 */
    public final String m19935Q4(C4749b parameters) {
        return parameters.m19859q();
    }

    /* renamed from: R4 */
    public abstract C4777h mo19544R4();

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: S0 */
    public final String mo17148S0() {
        String strMo17148S0 = m19929X4().mo17148S0();
        Intrinsics.checkNotNullExpressionValue(strMo17148S0, "getPageId(...)");
        return strMo17148S0;
    }

    /* renamed from: S4 */
    public final String m19936S4(C4749b parameters) {
        return parameters.m19849g();
    }

    /* renamed from: T4 */
    public Map mo19937T4() {
        return MapsKt.emptyMap();
    }

    /* renamed from: U4, reason: from getter */
    public String getLocalTrackerPageName() {
        return this.localTrackerPageName;
    }

    /* renamed from: V4 */
    public final String m19938V4() {
        boolean zM19820j = AbstractC4750c.m19865a().m19820j(this.pageParameters);
        if (zM19820j) {
            return this.pageParameters.m19854l();
        }
        if (zM19820j) {
            throw new NoWhenBranchMatchedException();
        }
        return UUID.randomUUID().toString();
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: W0 */
    public void mo17186W0(InterfaceC20091a lifecycleOwner) {
        mo19544R4().m19954D();
        m19944c5();
        m19945d5();
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.m.f44764a);
    }

    /* renamed from: W4 */
    public boolean mo19939W4() {
        return needTrack();
    }

    @Override // p487p7.InterfaceC20091a
    /* renamed from: Y0, reason: from getter */
    public final VisibilityLifecycle getVisibilityLifecycle() {
        return this.visibilityLifecycle;
    }

    /* renamed from: Y4 */
    public final Map m19941Y4() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        C4825p c4825p = C4825p.f17293a;
        String strM20162p = c4825p.m20162p();
        String strM20154h = c4825p.m20154h();
        if (strM20162p != null && !Intrinsics.areEqual(strM20162p, strM20154h)) {
            mapCreateMapBuilder.put("shortExternalUrl", strM20162p);
        }
        if (strM20154h != null) {
            mapCreateMapBuilder.put("externalUrl", strM20154h);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* renamed from: Z4, reason: from getter */
    public boolean getIsModal() {
        return this.isModal;
    }

    /* renamed from: a5, reason: from getter */
    public boolean getIsNative() {
        return this.isNative;
    }

    /* renamed from: c5 */
    public final void m19944c5() {
        if (mo1133U1().mo10258b() == Lifecycle.State.STARTED || mo1133U1().mo10258b() == Lifecycle.State.RESUMED) {
            if (!needTrack()) {
                TrackUtil.trySkipPage(this);
            } else {
                TrackUtil.updateCurPage(this);
                TrackUtil.onPageEnter(this, false, MapsKt.plus(mo17146H0(), mo19544R4().m19964t()));
            }
        }
    }

    /* renamed from: d5 */
    public final void m19945d5() {
        this.pageParameters = m19934P4();
        if (AbstractC4750c.m19865a().m19826q(this.pageParameters, this.reportPageViewOnEnter)) {
            this.reportPageViewOnEnter = false;
        }
    }

    /* renamed from: e5 */
    public final void m19946e5() {
        if (needTrack() && TrackUtil.needTrackPageLeave) {
            TrackUtil.updateSpm(m9576d2(), this);
            m19933O4();
            TrackUtil.onPageLeave(this, false);
        }
        TrackUtil.needTrackPageLeave = true;
    }

    /* renamed from: f5 */
    public final void m19947f5(C4749b parameters, boolean reportPageView, boolean updatePageLoadId) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        String string = (updatePageLoadId || this.pageParameters.m19856n() == null) ? UUID.randomUUID().toString() : this.pageParameters.m19856n();
        C4749b c4749b = this.pageParameters;
        String strM19853k = parameters.m19853k();
        String strM19847e = parameters.m19847e();
        if (strM19847e == null) {
            strM19847e = mo19544R4().m19967x();
        }
        Integer numM19851i = parameters.m19851i();
        String strM19852j = parameters.m19852j();
        String strM19856n = parameters.m19856n();
        String str = strM19856n == null ? string : strM19856n;
        this.pageParameters = C4749b.m19843b(c4749b, strM19853k, strM19847e, null, numM19851i, strM19852j, str, null, parameters.m19845c(), parameters.m19846d(), m19935Q4(parameters), m19936S4(parameters), null, mo19939W4(), getIsNative(), getIsModal(), null, parameters.m19858p(), null, parameters.m19857o(), null, 690244, null);
        LocalPageTracker.C4746c c4746cM19827r = AbstractC4750c.m19865a().m19827r(this.pageParameters, reportPageView);
        if (c4746cM19827r.m19838b()) {
            this.reportPageViewOnEnter = false;
        }
        Map mapM19837a = c4746cM19827r.m19837a();
        if (mapM19837a != null) {
            mo19544R4().m19957H(mapM19837a);
        }
        if (C17759a.m57797A()) {
            mo19544R4().m19961L(MapsKt.mapOf(TuplesKt.m57998to("aerTraceId", parameters.m19859q())));
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public final String getPage() {
        String page = m19929X4().getPage();
        Intrinsics.checkNotNullExpressionValue(page, "getPage(...)");
        return page;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public final String getSPM_B() {
        String spm_b = m19929X4().getSPM_B();
        if (spm_b != null) {
            return spm_b;
        }
        String page = m19929X4().getPage();
        if (page == null) {
            return null;
        }
        String lowerCase = page.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.b.f44742a);
        mo19544R4().m19956F(new Function0() { // from class: com.aliexpress.aer.core.analytics.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC4774e.m19930b5(this.f17155a);
            }
        });
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: n1 */
    public final Object mo17149n1() {
        return m19929X4().mo17149n1();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public final boolean needTrack() {
        return m19929X4().needTrack();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        this.visibilityLifecycle.mo17178b(this);
        TrackUtil.updateCurPage(this);
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.c.f44744a);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: r1 */
    public final C4086e mo17156r1() {
        C4086e c4086eMo17156r1 = m19929X4().mo17156r1();
        Intrinsics.checkNotNullExpressionValue(c4086eMo17156r1, "getSpmTracker(...)");
        return c4086eMo17156r1;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.d.f44746a);
        return super.mo9621s3(inflater, container, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.e.f44748a);
        super.mo9624t3();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        TrackUtil.onPageDestroy(this, false);
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.f.f44750a);
        super.mo792v3();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: w1 */
    public final void mo17150w1() {
        m19929X4().mo17150w1();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: w3 */
    public void mo9632w3() {
        mo19544R4().m19956F(null);
        String strM19855m = this.pageParameters.m19855m();
        if (strM19855m == null) {
            strM19855m = "";
        }
        C15113a.m52823c(this, strM19855m, InterfaceC15115c.g.f44752a);
        super.mo9632w3();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: y3 */
    public void mo9638y3(boolean hidden) {
        super.mo9638y3(hidden);
        if (m9549S2() == null) {
            return;
        }
        if (hidden) {
            this.visibilityLifecycle.mo17180d();
        } else {
            this.visibilityLifecycle.mo17177a();
        }
    }

    public /* synthetic */ AbstractC4774e(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public AbstractC4774e(int i11) {
        super(i11);
        this.spmTrack = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC4774e.m19932h5(this.f17156a);
            }
        });
        this.visibilityLifecycle = new C4089a(this);
        this.reportPageViewOnEnter = true;
        this.isNative = true;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.pageParameters = new C4749b(null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, string, null, null, null, null, 1015807, null);
    }
}
