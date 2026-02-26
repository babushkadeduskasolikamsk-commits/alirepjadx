package com.aliexpress.aer.reviews.product.p084ui;

import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/RedirectReviewCreateActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "orderId", "i2", "(Ljava/lang/String;)V", "j2", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class RedirectReviewCreateActivity extends CoreActivity {

    /* renamed from: com.aliexpress.aer.reviews.product.ui.RedirectReviewCreateActivity$a */
    /* loaded from: classes4.dex */
    public static final class C7279a implements InterfaceC22816b {

        /* renamed from: b */
        public final /* synthetic */ String f22787b;

        public C7279a(String str) {
            this.f22787b = str;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            RedirectReviewCreateActivity.this.finish();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            RedirectReviewCreateActivity.this.m27671j2(this.f22787b);
        }
    }

    public RedirectReviewCreateActivity() {
        super(0, 1, null);
    }

    /* renamed from: i2 */
    public final void m27670i2(String orderId) {
        if (C7039f.f22165a.mo26839a()) {
            m27671j2(orderId);
        } else {
            AbstractC22815a.m72456b(this, new C7279a(orderId));
        }
    }

    /* renamed from: j2 */
    public final void m27671j2(String orderId) {
        Nav.m30740h(this).m30750D("aliexpress://mixer/open/flow/fullscreen?path=mobile-layout%2Forder-review&interceptors=%5B%22mtop%22%2C%22mixer%22%5D&params=%7B%22analyticsPageName%22%3A%22My_Reviews%22%7D&query=%7B%22order_id%22%3A" + orderId + "%7D");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Uri data = getIntent().getData();
        String queryParameter = data != null ? data.getQueryParameter("orderId") : null;
        if (queryParameter == null) {
            queryParameter = "";
        }
        super.onCreate(savedInstanceState);
        if (queryParameter.length() > 0) {
            m27670i2(queryParameter);
        }
        finish();
    }
}
