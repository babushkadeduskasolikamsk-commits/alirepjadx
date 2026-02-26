package com.aliexpress.app;

import android.content.Intent;
import android.os.Bundle;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.aer.core.analytics.aer.OpenAppReason;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.app.main.NewMainActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p000.C0000a;
import p364kf.C17759a;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/app/LauncherActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "h2", "NavigationNewMainException", "NavigationOldMainException", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLauncherActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LauncherActivity.kt\ncom/aliexpress/app/LauncherActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* loaded from: classes.dex */
public final class LauncherActivity extends CoreActivity {

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/app/LauncherActivity$NavigationNewMainException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class NavigationNewMainException extends Exception {
    }

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/app/LauncherActivity$NavigationOldMainException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class NavigationOldMainException extends Exception {
    }

    public LauncherActivity() {
        super(0, 1, null);
    }

    /* renamed from: h2 */
    public final void m29115h2() {
        Intent intent = getIntent();
        if (intent != null) {
            C0000a.f0a.m0a(intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(C17759a.m57808F0() ? AbstractC7792n.f23906b : AbstractC7792n.f23905a);
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intent intent2 = intent != null ? new Intent(intent) : null;
        m29115h2();
        if (intent2 != null) {
            if (C17759a.m57808F0()) {
                C21415i c21415iM68740b = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b, new NavigationNewMainException(), null, 2, null);
                intent2.setClass(this, NewMainActivity.class);
            } else {
                C21415i c21415iM68740b2 = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b2, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b2, new NavigationOldMainException(), null, 2, null);
                intent2.setClass(this, RealMainActivity.class);
            }
            intent2.addFlags(268435456);
            startActivity(intent2);
        }
        LocalPageTracker.m19808o(AbstractC4750c.m19865a(), OpenAppReason.FromIcon, null, 2, null);
        finish();
    }
}
