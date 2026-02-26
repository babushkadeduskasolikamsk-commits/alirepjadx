package com.aliexpress.aer.inappupdate;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC2180w;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.inappupdate.data.AppVersionCheckData;
import com.aliexpress.aer.inappupdate.data.Update;
import com.aliexpress.aer.inappupdate.data.Version;
import com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment;
import com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment;
import com.aliexpress.aer.install.source.service.C5575a;
import com.aliexpress.aer.install.source.service.InstallSource;
import com.google.android.material.bottomsheet.C10826b;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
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

/* loaded from: classes4.dex */
public final class AppUpdateOnboardingStep extends AbstractC19824d {

    /* renamed from: h */
    public static final C5546a f18977h = new C5546a(null);

    /* renamed from: d */
    public final InterfaceC5141d f18978d;

    /* renamed from: e */
    public final FragmentActivity f18979e;

    /* renamed from: f */
    public final InterfaceC15405b f18980f;

    /* renamed from: g */
    public final InterfaceC18514w f18981g;

    /* renamed from: com.aliexpress.aer.inappupdate.AppUpdateOnboardingStep$a */
    public static final class C5546a {
        public /* synthetic */ C5546a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5546a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateOnboardingStep(InterfaceC5141d presenter) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.f18978d = presenter;
        FragmentActivity fragmentActivityM20984j = PresenterExtensionsKt.m20984j(presenter);
        this.f18979e = fragmentActivityM20984j;
        Context applicationContext = fragmentActivityM20984j.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f18980f = new C5575a(applicationContext);
        this.f18981g = AbstractC18522y.m59429b(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public final Version m22351o() {
        return (Version) m22352p().get(this.f18980f.mo22415a());
    }

    /* renamed from: p */
    private final Map m22352p() {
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

    /* renamed from: s */
    public static final void m22353s(AppUpdateOnboardingStep appUpdateOnboardingStep, String str) {
        appUpdateOnboardingStep.mo22134c(true);
    }

    /* renamed from: t */
    public static final C10826b m22354t(Bundle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new AppUpdateDialogFragment();
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        int iMo22416b = this.f18980f.mo22416b();
        Version versionM22351o = m22351o();
        if (versionM22351o == null || iMo22416b >= versionM22351o.getRequired()) {
            m64049f(AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f18979e), null, null, new AppUpdateOnboardingStep$prepare$1(this, iMo22416b, null), 3, null));
        } else {
            this.f18981g.mo59406I(Update.FORCE);
        }
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f18979e), null, null, new AppUpdateOnboardingStep$start$1(this, null), 3, null);
    }

    /* renamed from: q */
    public final void m22355q() {
        this.f18979e.m9661l1().m9794r().m10018c(AbstractC20859d.f61748d, new AppForceUpdateFragment(), "AppForceUpdateFragment").mo9919h();
    }

    /* renamed from: r */
    public final void m22356r() {
        InterfaceC5141d.b.m21008b(this.f18978d, null, "AppUpdateDialogFragment", new InterfaceC5178m() { // from class: com.aliexpress.aer.inappupdate.b
            @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m
            /* renamed from: a */
            public final void mo21105a(String str) {
                AppUpdateOnboardingStep.m22353s(this.f18984a, str);
            }
        }, null, new Function1() { // from class: com.aliexpress.aer.inappupdate.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppUpdateOnboardingStep.m22354t((Bundle) obj);
            }
        }, 8, null);
    }
}
