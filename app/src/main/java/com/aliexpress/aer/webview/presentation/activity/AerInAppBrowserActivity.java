package com.aliexpress.aer.webview.presentation.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.AbstractC1691m0;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentManager;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.analytics.AERAnalyticsActivity;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity;
import com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment;
import com.aliexpress.service.nav.Nav;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p271hi.AbstractC15142f;
import p470or.AbstractC19845a;
import p470or.AbstractC19846b;
import p715wn.AbstractC22788b;
import p715wn.AbstractC22789c;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/activity/AerInAppBrowserActivity;", "Lcom/aliexpress/aer/core/analytics/AERAnalyticsActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/appcompat/app/AppCompatDelegate;", "R1", "()Landroidx/appcompat/app/AppCompatDelegate;", "Lcom/aliexpress/aer/core/analytics/h;", "G", "Lcom/aliexpress/aer/core/analytics/h;", "p2", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "H", "Lkotlin/Lazy;", "v2", "activityDelegate", "I", "a", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerInAppBrowserActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerInAppBrowserActivity.kt\ncom/aliexpress/aer/webview/presentation/activity/AerInAppBrowserActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,81:1\n28#2,12:82\n*S KotlinDebug\n*F\n+ 1 AerInAppBrowserActivity.kt\ncom/aliexpress/aer/webview/presentation/activity/AerInAppBrowserActivity\n*L\n53#1:82,12\n*E\n"})
/* loaded from: classes.dex */
public final class AerInAppBrowserActivity extends AERAnalyticsActivity {

    /* renamed from: I, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: G, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: H, reason: from kotlin metadata */
    public final Lazy activityDelegate;

    /* renamed from: com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity$a, reason: from kotlin metadata */
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final String m28635c(String str) {
            String queryParameter = Uri.parse(str).getQueryParameter("presentationMode");
            return queryParameter == null ? Constants.PUSH : queryParameter;
        }

        /* renamed from: d */
        public final String m28636d(Intent intent) {
            String path;
            Uri data = intent.getData();
            if (data == null) {
                return "";
            }
            String path2 = data.getPath();
            if ((path2 == null || !StringsKt.startsWith$default(path2, "/store/", false, 2, (Object) null)) && ((path = data.getPath()) == null || !StringsKt.startsWith$default(path, "/shop/", false, 2, (Object) null))) {
                String string = data.toString();
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = data.buildUpon().authority("wapi.aliexpress.ru").build().toString();
            Intrinsics.checkNotNull(string2);
            return string2;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity$b */
    /* loaded from: classes4.dex */
    public static final class C7569b extends C4777h {

        /* renamed from: l */
        public boolean f23449l;

        public C7569b() {
            super("AerInAppBrowserActivity");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f23449l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f23449l;
        }
    }

    public AerInAppBrowserActivity() {
        super(0, 1, null);
        this.analytics = new C7569b();
        this.activityDelegate = LazyKt.lazy(new Function0() { // from class: jo.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserActivity.m28631u2(this.f50658a);
            }
        });
    }

    /* renamed from: u2 */
    public static final AppCompatDelegate m28631u2(AerInAppBrowserActivity aerInAppBrowserActivity) {
        boolean zM15243f = C5291c.m21535r().m15243f();
        if (zM15243f) {
            return aerInAppBrowserActivity.m20329l2();
        }
        if (zM15243f) {
            throw new NoWhenBranchMatchedException();
        }
        return aerInAppBrowserActivity.m20330m2();
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity
    /* renamed from: R1 */
    public AppCompatDelegate mo1333R1() {
        return m28632v2();
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Companion companion = INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String strM28636d = companion.m28636d(intent);
        if (Intrinsics.areEqual(companion.m28635c(strM28636d), Constants.PUSH) && C5291c.m21529l().m21498c() && AbstractC15142f.m52876d(null, 1, null)) {
            Nav navM30740h = Nav.m30740h(this);
            Intrinsics.checkNotNullExpressionValue(navM30740h, "from(...)");
            AbstractC19846b.m64086a(navM30740h, new AbstractC19845a.a(strM28636d, AbstractC4748a.m19841c(this)));
            finish();
            return;
        }
        setContentView(AbstractC22789c.f67674a);
        AbstractC1691m0.m7661b(getWindow(), false);
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
        abstractC2075o0M9794r.m10025q(AbstractC22788b.f67672l, AerInAppBrowserFragment.INSTANCE.m28770a(strM28636d), "AerInAppBrowserFragment");
        abstractC2075o0M9794r.mo9919h();
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity
    /* renamed from: p2, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    /* renamed from: v2 */
    public final AppCompatDelegate m28632v2() {
        return (AppCompatDelegate) this.activityDelegate.getValue();
    }
}
