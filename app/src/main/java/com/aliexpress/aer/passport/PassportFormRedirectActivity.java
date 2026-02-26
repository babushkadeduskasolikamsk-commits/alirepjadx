package com.aliexpress.aer.passport;

import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/passport/PassportFormRedirectActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "i2", "module-passport_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPassportFormRedirectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassportFormRedirectActivity.kt\ncom/aliexpress/aer/passport/PassportFormRedirectActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
/* loaded from: classes4.dex */
public final class PassportFormRedirectActivity extends CoreActivity {

    /* renamed from: com.aliexpress.aer.passport.PassportFormRedirectActivity$a */
    public static final class C7182a implements InterfaceC22816b {
        public C7182a() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            PassportFormRedirectActivity.this.m27390i2();
        }
    }

    public PassportFormRedirectActivity() {
        super(0, 1, null);
    }

    /* renamed from: i2 */
    public final void m27390i2() {
        String queryParameter;
        Uri data = getIntent().getData();
        String str = null;
        if (data != null && (queryParameter = data.getQueryParameter("passportId")) != null && !StringsKt.isBlank(queryParameter)) {
            str = queryParameter;
        }
        Nav.m30740h(this).m30750D(AbstractC7186c.m27395a(str));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            if (C7039f.f22165a.mo26839a()) {
                m27390i2();
            } else {
                AbstractC22815a.m72456b(this, new C7182a());
            }
        }
        finish();
    }
}
