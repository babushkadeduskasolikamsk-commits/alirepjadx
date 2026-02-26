package com.aliexpress.aer.core.analytics.network.p070ut.debug;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p707we.AbstractC22737a;
import p707we.AbstractC22738b;
import rd0.AbstractC20765e;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\r*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u0004\u0018\u00010\r*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "c2", "()Z", "Landroid/content/Intent;", "", "i2", "(Landroid/content/Intent;)Ljava/lang/String;", "logHost", "h2", "debugId", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nUtConsoleSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UtConsoleSettingsActivity.kt\ncom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,46:1\n28#2,12:47\n*S KotlinDebug\n*F\n+ 1 UtConsoleSettingsActivity.kt\ncom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsActivity\n*L\n28#1:47,12\n*E\n"})
/* loaded from: classes4.dex */
public final class UtConsoleSettingsActivity extends CoreActivity {
    public UtConsoleSettingsActivity() {
        super(AbstractC22738b.f67579b);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    /* renamed from: c2 */
    public boolean mo1342c2() {
        mo1132N0().m1175l();
        return true;
    }

    /* renamed from: h2 */
    public final String m20061h2(Intent intent) {
        Uri data = intent.getData();
        if (data != null) {
            return data.getQueryParameter("aplus_track_debug_id");
        }
        return null;
    }

    /* renamed from: i2 */
    public final String m20062i2(Intent intent) {
        Uri data = intent.getData();
        if (data != null) {
            return data.getQueryParameter("logHost");
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Toolbar toolbar = (Toolbar) findViewById(AbstractC22737a.f67577r);
        mo1344e2(toolbar);
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1294t(true);
        }
        if (savedInstanceState == null) {
            Intent intent = getIntent();
            String strM20062i2 = intent != null ? m20062i2(intent) : null;
            Intent intent2 = getIntent();
            UtConsoleSettingsFragment utConsoleSettingsFragmentM20095a = UtConsoleSettingsFragment.INSTANCE.m20095a(strM20062i2, intent2 != null ? m20061h2(intent2) : null);
            FragmentManager fragmentManagerM9661l1 = m9661l1();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
            AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
            abstractC2075o0M9794r.m10025q(AbstractC22737a.f67569j, utConsoleSettingsFragmentM20095a, "fragment");
            abstractC2075o0M9794r.mo9919h();
        }
        View viewFindViewById = findViewById(AbstractC22737a.f67575p);
        Intrinsics.checkNotNull(viewFindViewById);
        AbstractC20765e.m66493b(viewFindViewById, toolbar, viewFindViewById);
    }
}
