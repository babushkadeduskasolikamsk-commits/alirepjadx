package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import p763xz.C23067o;
import p763xz.C23076x;

@KeepName
/* loaded from: classes5.dex */
public class SignInHubActivity extends FragmentActivity {

    /* renamed from: F */
    public static boolean f28092F = false;

    /* renamed from: A */
    public boolean f28093A = false;

    /* renamed from: B */
    public SignInConfiguration f28094B;

    /* renamed from: C */
    public boolean f28095C;

    /* renamed from: D */
    public int f28096D;

    /* renamed from: E */
    public Intent f28097E;

    /* renamed from: V1 */
    public final void m33972V1() {
        m9657F1().mo65147d(0, null, new C23076x(this, null));
        f28092F = false;
    }

    /* renamed from: W1 */
    public final void m33973W1(int i11) {
        Status status = new Status(i11);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f28092F = false;
    }

    /* renamed from: X1 */
    public final void m33974X1(String str) {
        Intent intent = new Intent(str);
        if (str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent.setPackage("com.google.android.gms");
        } else {
            intent.setPackage(getPackageName());
        }
        intent.putExtra("config", this.f28094B);
        try {
            startActivityForResult(intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f28093A = true;
            m33973W1(17);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        if (this.f28093A) {
            return;
        }
        setResult(0);
        if (i11 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && signInAccount.m33966i() != null) {
                GoogleSignInAccount googleSignInAccountM33966i = signInAccount.m33966i();
                C23067o c23067oM73045a = C23067o.m73045a(this);
                GoogleSignInOptions googleSignInOptionsM33969i = this.f28094B.m33969i();
                googleSignInAccountM33966i.getClass();
                c23067oM73045a.m73048c(googleSignInOptionsM33969i, googleSignInAccountM33966i);
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccountM33966i);
                this.f28095C = true;
                this.f28096D = i12;
                this.f28097E = intent;
                m33972V1();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                m33973W1(intExtra);
                return;
            }
        }
        m33973W1(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            m33973W1(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        bundleExtra.getClass();
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f28094B = signInConfiguration;
        if (bundle == null) {
            if (f28092F) {
                setResult(0);
                m33973W1(12502);
                return;
            } else {
                f28092F = true;
                m33974X1(action);
                return;
            }
        }
        boolean z11 = bundle.getBoolean("signingInGoogleApiClients");
        this.f28095C = z11;
        if (z11) {
            this.f28096D = bundle.getInt("signInResultCode");
            Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
            intent2.getClass();
            this.f28097E = intent2;
            m33972V1();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f28092F = false;
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f28095C);
        if (this.f28095C) {
            bundle.putInt("signInResultCode", this.f28096D);
            bundle.putParcelable("signInResultData", this.f28097E);
        }
    }
}
