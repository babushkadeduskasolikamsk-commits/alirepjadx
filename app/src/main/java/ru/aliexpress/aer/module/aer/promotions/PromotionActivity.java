package ru.aliexpress.aer.module.aer.promotions;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.service.nav.Nav;
import com.taobao.orange.OConstant;
import fd0.C14469a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p271hi.AbstractC15142f;
import p364kf.C17759a;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0015"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/promotions/PromotionActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "i2", "(Landroid/net/Uri;)Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "h2", "D", "a", "module-aer-promotions_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPromotionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PromotionActivity.kt\nru/aliexpress/aer/module/aer/promotions/PromotionActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,59:1\n29#2:60\n*S KotlinDebug\n*F\n+ 1 PromotionActivity.kt\nru/aliexpress/aer/module/aer/promotions/PromotionActivity\n*L\n32#1:60\n*E\n"})
/* loaded from: classes3.dex */
public final class PromotionActivity extends CoreActivity {
    public PromotionActivity() {
        super(0, 1, null);
    }

    /* renamed from: i2 */
    private final boolean m66809i2(Uri uri) {
        return (Intrinsics.areEqual(uri.getScheme(), "https") || Intrinsics.areEqual(uri.getScheme(), OConstant.HTTP)) && Intrinsics.areEqual(uri.getHost(), "aliexpress.ru") && Intrinsics.areEqual(uri.getPath(), "/promotions/sl/benefit_days");
    }

    /* renamed from: h2 */
    public final void m66810h2(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            data = Uri.EMPTY;
        }
        boolean zM57813I = C17759a.m57813I();
        Intrinsics.checkNotNull(data);
        if (!m66809i2(data) || !zM57813I) {
            if (AbstractC15142f.m52875c(this)) {
                C14469a.f42815a.m50938c(intent, this);
                return;
            } else {
                C14469a.f42815a.m50937b(intent, this, data);
                return;
            }
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://aliexpress.ru/promotions_sl_benefit_days").buildUpon();
        for (String str : data.getQueryParameterNames()) {
            builderBuildUpon.appendQueryParameter(str, data.getQueryParameter(str));
        }
        Nav.m30740h(this).m30750D(builderBuildUpon.build().toString());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66810h2(getIntent());
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m66810h2(intent);
        finish();
    }
}
