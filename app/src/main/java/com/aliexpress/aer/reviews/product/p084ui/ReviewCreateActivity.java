package com.aliexpress.aer.reviews.product.p084ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.reviews.delivery.p082ui.DeliveryReviewCreateLoaderFragment;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/ReviewCreateActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "K2", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class ReviewCreateActivity extends AEBasicActivity {

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewCreateActivity$a */
    /* loaded from: classes4.dex */
    public static final class C7280a implements InterfaceC22816b {
        public C7280a() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            ReviewCreateActivity.this.finish();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            ReviewCreateActivity.this.m27673K2();
        }
    }

    /* renamed from: K2 */
    public final void m27673K2() {
        String string;
        Bundle extras = getIntent().getExtras();
        Fragment fragmentM27512a = null;
        String string2 = extras != null ? extras.getString("rating") : null;
        Bundle extras2 = getIntent().getExtras();
        Long longOrNull = (extras2 == null || (string = extras2.getString("order_line_id")) == null) ? null : StringsKt.toLongOrNull(string);
        Bundle extras3 = getIntent().getExtras();
        Boolean boolValueOf = extras3 != null ? Boolean.valueOf(extras3.getBoolean("additional")) : null;
        Bundle extras4 = getIntent().getExtras();
        boolean z11 = extras4 != null && extras4.getBoolean("fromPush");
        Bundle extras5 = getIntent().getExtras();
        String string3 = extras5 != null ? extras5.getString("from") : null;
        Bundle extras6 = getIntent().getExtras();
        String string4 = extras6 != null ? extras6.getString("order_id") : null;
        Bundle extras7 = getIntent().getExtras();
        String[] stringArray = extras7 != null ? extras7.getStringArray("mixerId") : null;
        if (Intrinsics.areEqual(String.valueOf(getIntent().getData()), "https://m.aliexpress.ru/reviews/product/create.html") && longOrNull != null) {
            fragmentM27512a = ReviewCreateFragment.INSTANCE.m27745a(longOrNull.longValue(), string2, boolValueOf, stringArray, z11, string3);
        } else if (Intrinsics.areEqual(String.valueOf(getIntent().getData()), "https://m.aliexpress.ru/reviews/shipping/create.html")) {
            fragmentM27512a = DeliveryReviewCreateLoaderFragment.INSTANCE.m27512a(string4, string2, stringArray);
        }
        if (fragmentM27512a != null) {
            m9661l1().m9794r().m10024p(AbstractC22266d.f66084y, fragmentM27512a).mo9920i();
        } else {
            Nav.m30740h(this).m30750D("https://m.aliexpress.com/home.htm");
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC22267e.f66086a);
        if (savedInstanceState == null) {
            if (C7039f.f22165a.mo26839a()) {
                m27673K2();
            } else {
                AbstractC22815a.m72456b(this, new C7280a());
            }
        }
    }
}
