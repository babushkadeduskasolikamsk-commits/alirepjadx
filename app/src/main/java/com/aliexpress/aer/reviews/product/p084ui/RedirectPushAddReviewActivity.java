package com.aliexpress.aer.reviews.product.p084ui;

import android.os.Bundle;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\f¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/RedirectPushAddReviewActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "orderLineId", "i2", "(Ljava/lang/String;)V", "j2", "D", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRedirectPushAddReviewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectPushAddReviewActivity.kt\ncom/aliexpress/aer/reviews/product/ui/RedirectPushAddReviewActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* loaded from: classes.dex */
public final class RedirectPushAddReviewActivity extends CoreActivity {

    /* renamed from: com.aliexpress.aer.reviews.product.ui.RedirectPushAddReviewActivity$b */
    /* loaded from: classes4.dex */
    public static final class C7278b implements InterfaceC22816b {

        /* renamed from: b */
        public final /* synthetic */ String f22785b;

        public C7278b(String str) {
            this.f22785b = str;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            RedirectPushAddReviewActivity.this.finish();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            RedirectPushAddReviewActivity.this.m27668j2(this.f22785b);
        }
    }

    public RedirectPushAddReviewActivity() {
        super(0, 1, null);
    }

    /* renamed from: i2 */
    public final void m27667i2(String orderLineId) {
        if (C7039f.f22165a.mo26839a()) {
            m27668j2(orderLineId);
        } else {
            AbstractC22815a.m72456b(this, new C7278b(orderLineId));
        }
    }

    /* renamed from: j2 */
    public final void m27668j2(String orderLineId) {
        Nav.m30740h(this).m30750D(C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(new C5296h("aliexpress://mixer/open/flow/fullscreen"), "path", "/mobile-layout/review-my-product", false, 4, null), "params", "{\"analyticsPageName\":\"My_Reviews\",\"fromPush\":\"true\"}", false, 4, null), "query", "{\"order_line_id\":\"" + orderLineId + "\"}", false, 4, null), "interceptors", "[\"mtop\",\"mixer\"]", false, 4, null).m21565c());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra = getIntent().getStringExtra("order_line_id");
        super.onCreate(savedInstanceState);
        if (stringExtra != null) {
            m27667i2(stringExtra);
        }
        finish();
    }
}
