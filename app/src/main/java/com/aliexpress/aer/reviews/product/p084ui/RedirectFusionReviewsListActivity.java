package com.aliexpress.aer.reviews.product.p084ui;

import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/RedirectFusionReviewsListActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/net/Uri;", Constants.DEEPLINK, "h2", "(Landroid/net/Uri;)V", "", "compositeId", "i2", "(Ljava/lang/String;)V", "D", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRedirectFusionReviewsListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectFusionReviewsListActivity.kt\ncom/aliexpress/aer/reviews/product/ui/RedirectFusionReviewsListActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,41:1\n1#2:42\n648#3,5:43\n*S KotlinDebug\n*F\n+ 1 RedirectFusionReviewsListActivity.kt\ncom/aliexpress/aer/reviews/product/ui/RedirectFusionReviewsListActivity\n*L\n18#1:43,5\n*E\n"})
/* loaded from: classes.dex */
public final class RedirectFusionReviewsListActivity extends CoreActivity {
    public RedirectFusionReviewsListActivity() {
        super(0, 1, null);
    }

    /* renamed from: h2 */
    public final void m27664h2(Uri deeplink) {
        String lastPathSegment = deeplink.getLastPathSegment();
        if (lastPathSegment != null) {
            int length = lastPathSegment.length();
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    if (lastPathSegment.charAt(i11) == '.') {
                        lastPathSegment = lastPathSegment.substring(0, i11);
                        Intrinsics.checkNotNullExpressionValue(lastPathSegment, "substring(...)");
                        break;
                    }
                    i11++;
                } else {
                    break;
                }
            }
            if (lastPathSegment != null) {
                m27665i2(lastPathSegment);
            }
        }
    }

    /* renamed from: i2 */
    public final void m27665i2(String compositeId) {
        Nav.m30740h(this).m30750D(C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(new C5296h("aliexpress://mixer/open/flow/fullscreen"), "path", "/mobile-layout/product-reviews-list", false, 4, null), "params", "{\"analyticsPageName\":\"Reviews\"}", false, 4, null), "query", "{\"compositeID\":\"" + compositeId + "\"}", false, 4, null), "interceptors", "[\"mtop\",\"mixer\"]", false, 4, null).m21565c());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Uri data = getIntent().getData();
        if (data != null) {
            m27664h2(data);
        }
        finish();
    }
}
