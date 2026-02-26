package com.aliexpress.aer.notifications.permission.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.analytics.AERAnalyticsActivity;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.notifications.onboarding.AbstractC7125a;
import com.aliexpress.aer.notifications.permission.presentation.view.NotificationsPermissionActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p192em.C14272c;
import p350k0.AbstractC17618a;
import p679vl.C22544l;
import p679vl.InterfaceC22535c;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/permission/presentation/view/NotificationsPermissionActivity;", "Lcom/aliexpress/aer/core/analytics/AERAnalyticsActivity;", "Lvl/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "Landroidx/fragment/app/Fragment;", "fragment", "w2", "(Landroidx/fragment/app/Fragment;)V", "Lvl/l;", "G", "Lkotlin/Lazy;", "v2", "()Lvl/l;", "dependencies", "Lcom/aliexpress/aer/core/analytics/h;", "H", "Lcom/aliexpress/aer/core/analytics/h;", "p2", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "I", "b", "a", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NotificationsPermissionActivity extends AERAnalyticsActivity implements InterfaceC22535c {

    /* renamed from: I, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: G, reason: from kotlin metadata */
    public final Lazy dependencies;

    /* renamed from: H, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: com.aliexpress.aer.notifications.permission.presentation.view.NotificationsPermissionActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m27286a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) NotificationsPermissionActivity.class);
            intent.addFlags(65536);
            return intent;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.notifications.permission.presentation.view.NotificationsPermissionActivity$b */
    /* loaded from: classes.dex */
    public static final class C7152b extends AbstractC17618a {
        @Override // p350k0.AbstractC17618a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo1228a(Context context, Unit input) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            return NotificationsPermissionActivity.INSTANCE.m27286a(context);
        }

        @Override // p350k0.AbstractC17618a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean mo1229c(int i11, Intent intent) {
            return Boolean.valueOf(intent != null ? intent.getBooleanExtra("isPermissionsShowed", false) : false);
        }
    }

    public NotificationsPermissionActivity() {
        super(0, 1, null);
        this.dependencies = LazyKt.lazy(new Function0() { // from class: lm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NotificationsPermissionActivity.m27283u2(this.f55287a);
            }
        });
        this.analytics = new C4777h("SubNotification");
    }

    /* renamed from: u2 */
    public static final C22544l m27283u2(NotificationsPermissionActivity notificationsPermissionActivity) {
        return new C22544l(notificationsPermissionActivity);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C14272c c14272cM50367c = C14272c.m50367c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(c14272cM50367c, "inflate(...)");
        setContentView(c14272cM50367c.getRoot());
        if (savedInstanceState == null) {
            if (mo27235J0().m71888h().mo27198d() != null) {
                m27285w2(NotificationsPermissionFragment.INSTANCE.m27306a());
            } else {
                setResult(-1, new Intent().putExtra("isPermissionsShowed", false));
                finish();
            }
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        mo27235J0().m71887g().clear();
        super.onDestroy();
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity
    /* renamed from: p2, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // p679vl.InterfaceC22535c
    /* renamed from: v2, reason: merged with bridge method [inline-methods] */
    public C22544l mo27235J0() {
        return (C22544l) this.dependencies.getValue();
    }

    /* renamed from: w2 */
    public final void m27285w2(Fragment fragment) {
        m9661l1().m9794r().m10017b(AbstractC7125a.f22448h, fragment).mo9919h();
    }
}
