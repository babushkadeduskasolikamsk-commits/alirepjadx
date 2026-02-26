package ru.mail.auth.sdk;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import df0.C14027c;
import ff0.C14480a;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes6.dex */
public class MailRuSdkServiceActivity extends CoreActivity implements C14480a.d {

    /* renamed from: D */
    public C14027c f62362D = new C14027c();

    /* renamed from: E */
    public C21025c f62363E;

    /* renamed from: F */
    public boolean f62364F;

    /* renamed from: i2 */
    public static Intent m67344i2(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) MailRuSdkServiceActivity.class);
        intent.putExtra("ru.mail.auth.mailru-auth-android.EXTRA_LOGIN", str);
        intent.setAction("ru.mail.auth.mailru-auth-android.login");
        return intent;
    }

    /* renamed from: j2 */
    public static void m67345j2(Activity activity, RequestCodeOffset requestCodeOffset) {
        m67346k2(activity, requestCodeOffset, null);
    }

    /* renamed from: k2 */
    public static void m67346k2(Activity activity, RequestCodeOffset requestCodeOffset, String str) {
        activity.startActivityForResult(m67344i2(activity, str), requestCodeOffset.toRequestCode());
    }

    /* renamed from: l2 */
    public static Intent m67347l2(String str, String str2) {
        if (str == null) {
            return null;
        }
        Intent intent = new Intent();
        intent.putExtra("ru.mail.auth.mailru-auth-android.EXTRA_RESULT", str);
        intent.putExtra("ru.mail.auth.mailru-auth-android.EXTRA_RESULT_CODE_VERIFIER", str2);
        return intent;
    }

    @Override // ff0.C14480a.d
    /* renamed from: h */
    public void mo50979h(int i11, Intent intent) {
        onActivityResult(RequestCodeOffset.LOGIN.toRequestCode(), i11, intent);
    }

    /* renamed from: h2 */
    public final void m67348h2() {
        this.f62363E = C21025c.m67362c(MailRuAuthSdk.m67335b().m67339d());
    }

    /* renamed from: m2 */
    public final boolean m67349m2() {
        return !MailRuAuthSdk.m67335b().m67339d().getRedirectUrl().startsWith(OConstant.HTTP);
    }

    /* renamed from: n2 */
    public final void m67350n2() {
        new C14480a(this).m50976k();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        setResult(i12, intent);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f62364F = bundle.getBoolean("auth_started");
            return;
        }
        if (TextUtils.equals(getIntent().getAction(), "ru.mail.auth.mailru-auth-android.login")) {
            if (Utils.m67354d(getApplicationContext())) {
                startActivityForResult(Utils.m67353c(getIntent().getStringExtra("ru.mail.auth.mailru-auth-android.EXTRA_LOGIN")), RequestCodeOffset.LOGIN.toRequestCode());
            } else if (m67349m2()) {
                m67348h2();
            } else {
                m67350n2();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C21025c c21025c = this.f62363E;
        if (c21025c != null) {
            if (this.f62364F) {
                Intent intent = getIntent();
                if (intent != null) {
                    C21026d c21026dM67370a = C21026d.m67370a(this.f62363E, intent.getData());
                    mo50979h(c21026dM67370a.m67372c(), m67347l2(c21026dM67370a.m67371b(), this.f62363E.m67367g()));
                    return;
                }
                return;
            }
            this.f62364F = true;
            try {
                this.f62362D.m49624b(c21025c, this);
            } catch (ActivityNotFoundException unused) {
                this.f62364F = false;
                this.f62363E = null;
                m67350n2();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("auth_started", this.f62364F);
        super.onSaveInstanceState(bundle);
    }
}
