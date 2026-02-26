package com.aliexpress.aer.inappupdate;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.InterfaceC2069l0;
import androidx.view.AbstractC2180w;
import com.aliexpress.aer.inappupdate.data.AppVersionCheckData;
import com.aliexpress.aer.inappupdate.data.Update;
import com.aliexpress.aer.inappupdate.data.Version;
import com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment;
import com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment;
import com.aliexpress.aer.install.source.service.C5575a;
import com.aliexpress.aer.install.source.service.InstallSource;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.InterfaceC18514w;
import p300ij.InterfaceC15405b;
import p465ol.AbstractC19824d;
import p563rq.AbstractC20859d;
import p709wh.AbstractC22757b;
import p745xh.C22991a;

/* loaded from: classes.dex */
public final class AppUpdateOnBoardingStepOldNav extends AbstractC19824d {

    /* renamed from: g */
    public static final C5544a f18972g = new C5544a(null);

    /* renamed from: d */
    public final FragmentActivity f18973d;

    /* renamed from: e */
    public final InterfaceC15405b f18974e;

    /* renamed from: f */
    public final InterfaceC18514w f18975f;

    /* renamed from: com.aliexpress.aer.inappupdate.AppUpdateOnBoardingStepOldNav$a */
    public static final class C5544a {
        public /* synthetic */ C5544a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5544a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateOnBoardingStepOldNav(FragmentActivity hostActivity) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        this.f18973d = hostActivity;
        Context applicationContext = hostActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f18974e = new C5575a(applicationContext);
        this.f18975f = AbstractC18522y.m59429b(null, 1, null);
    }

    /* renamed from: r */
    public static final void m22339r(AppUpdateOnBoardingStepOldNav appUpdateOnBoardingStepOldNav, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        appUpdateOnBoardingStepOldNav.mo22134c(true);
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: c */
    public void mo22134c(boolean z11) {
        this.f18973d.m9661l1().m9813y("AppUpdateDialogFragmentResult");
        super.mo22134c(z11);
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        int iMo22416b = this.f18974e.mo22416b();
        Version versionM22340n = m22340n();
        if (versionM22340n == null || iMo22416b >= versionM22340n.getRequired()) {
            m64049f(AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f18973d), null, null, new AppUpdateOnBoardingStepOldNav$prepare$1(this, iMo22416b, null), 3, null));
        } else {
            this.f18975f.mo59406I(Update.FORCE);
        }
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f18973d), null, null, new AppUpdateOnBoardingStepOldNav$start$1(this, null), 3, null);
    }

    /* renamed from: n */
    public final Version m22340n() {
        return (Version) m22341o().get(this.f18974e.mo22415a());
    }

    /* renamed from: o */
    public final Map m22341o() {
        Map<InstallSource, Version> android2;
        try {
            AppVersionCheckData appVersionCheckData = (AppVersionCheckData) AbstractC22757b.m72411b(C22991a.f68269m, "app_version_check", AppVersionCheckData.INSTANCE.serializer());
            if (appVersionCheckData != null && (android2 = appVersionCheckData.getAndroid()) != null) {
                return android2;
            }
            return MapsKt.emptyMap();
        } catch (Exception unused) {
            return MapsKt.emptyMap();
        }
    }

    /* renamed from: p */
    public final void m22342p(FragmentManager fragmentManager) {
        fragmentManager.m9794r().m10018c(AbstractC20859d.f61748d, new AppForceUpdateFragment(), "AppForceUpdateFragment").mo9919h();
    }

    /* renamed from: q */
    public final void m22343q(FragmentManager fragmentManager) {
        this.f18973d.m9661l1().m9715I1("AppUpdateDialogFragmentResult", this.f18973d, new InterfaceC2069l0() { // from class: com.aliexpress.aer.inappupdate.a
            @Override // androidx.fragment.app.InterfaceC2069l0
            /* renamed from: a */
            public final void mo9842a(String str, Bundle bundle) {
                AppUpdateOnBoardingStepOldNav.m22339r(this.f18983a, str, bundle);
            }
        });
        new AppUpdateDialogFragment().mo75d5(fragmentManager, "AppUpdateDialogFragment");
    }
}
