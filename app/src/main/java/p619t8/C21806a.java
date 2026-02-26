package p619t8;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpresshd.home.p059ui.navanim.ResizeContainerOnBottomNavigationChangeBehavior;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p604s8.C21477p;

/* renamed from: t8.a */
/* loaded from: classes4.dex */
public final class C21806a {

    /* renamed from: a */
    public final BottomNavigationView f64334a;

    /* renamed from: b */
    public final ConstraintLayout f64335b;

    /* renamed from: c */
    public final ResizeContainerOnBottomNavigationChangeBehavior f64336c;

    /* renamed from: d */
    public final HideBottomViewOnScrollBehavior f64337d;

    /* renamed from: e */
    public final List f64338e;

    public C21806a(Context context, BottomNavigationView navigation, ConstraintLayout container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f64334a = navigation;
        this.f64335b = container;
        this.f64336c = new ResizeContainerOnBottomNavigationChangeBehavior(context, null);
        this.f64337d = new HideBottomViewOnScrollBehavior(context, null);
        this.f64338e = CollectionsKt.listOf("mobile-layout/pdp-v3");
    }

    /* renamed from: a */
    public final void m69711a() {
        CoordinatorLayout.C1502e c1502eM69713c = m69713c();
        CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = c1502eM69713c != null ? c1502eM69713c.m6560f() : null;
        HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = abstractC1500cM6560f instanceof HideBottomViewOnScrollBehavior ? (HideBottomViewOnScrollBehavior) abstractC1500cM6560f : null;
        if (hideBottomViewOnScrollBehavior != null) {
            hideBottomViewOnScrollBehavior.m38030P(this.f64334a);
        }
        CoordinatorLayout.C1502e c1502eM69713c2 = m69713c();
        if (c1502eM69713c2 != null) {
            c1502eM69713c2.m6569o(null);
        }
        CoordinatorLayout.C1502e c1502eM69714d = m69714d();
        if (c1502eM69714d != null) {
            c1502eM69714d.m6569o(null);
        }
        this.f64335b.setLayoutParams(m69714d());
    }

    /* renamed from: b */
    public final void m69712b() {
        CoordinatorLayout.C1502e c1502eM69713c = m69713c();
        if (c1502eM69713c != null) {
            c1502eM69713c.m6569o(this.f64337d);
        }
        CoordinatorLayout.C1502e c1502eM69714d = m69714d();
        if (c1502eM69714d != null) {
            c1502eM69714d.m6569o(this.f64336c);
        }
        this.f64337d.m38030P(this.f64334a);
    }

    /* renamed from: c */
    public final CoordinatorLayout.C1502e m69713c() {
        ViewGroup.LayoutParams layoutParams = this.f64334a.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C1502e) {
            return (CoordinatorLayout.C1502e) layoutParams;
        }
        return null;
    }

    /* renamed from: d */
    public final CoordinatorLayout.C1502e m69714d() {
        ViewGroup.LayoutParams layoutParams = this.f64335b.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C1502e) {
            return (CoordinatorLayout.C1502e) layoutParams;
        }
        return null;
    }

    /* renamed from: e */
    public final void m69715e(C21477p currentTab) {
        MixerArgs mixerArgs;
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        List listM9705F0 = currentTab.m9591i2().m9705F0();
        if (listM9705F0.isEmpty()) {
            return;
        }
        Intrinsics.checkNotNull(listM9705F0);
        Bundle bundleM9588h2 = ((Fragment) CollectionsKt.last(listM9705F0)).m9588h2();
        if (CollectionsKt.contains(this.f64338e, (bundleM9588h2 == null || (mixerArgs = (MixerArgs) bundleM9588h2.getParcelable("args_key")) == null) ? null : mixerArgs.getPath())) {
            m69712b();
        } else {
            m69711a();
        }
    }
}
