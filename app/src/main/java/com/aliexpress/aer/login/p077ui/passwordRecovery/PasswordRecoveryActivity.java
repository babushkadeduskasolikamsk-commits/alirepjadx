package com.aliexpress.aer.login.p077ui.passwordRecovery;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.aer.login.p077ui.passwordRecovery.PasswordRecoveryActivity;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p301ik.AbstractC15412g;
import p301ik.C15416k;
import p777yc.AbstractC23181c;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/passwordRecovery/PasswordRecoveryActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lik/k;", "F", "Lkotlin/Lazy;", "o2", "()Lik/k;", "navigator", "G", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PasswordRecoveryActivity extends LocaleActivity {

    /* renamed from: G, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.PasswordRecoveryActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m25211a(Context context, String email) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(email, "email");
            Intent intent = new Intent(context, (Class<?>) PasswordRecoveryActivity.class);
            intent.putExtra("password_recovery_key", email);
            return intent;
        }

        public Companion() {
        }
    }

    public PasswordRecoveryActivity() {
        super(0, 1, null);
        this.navigator = AbstractC15412g.m53516e(new Function0() { // from class: rk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryActivity.m25209p2(this.f61703a);
            }
        });
    }

    /* renamed from: p2 */
    public static final FragmentActivity m25209p2(PasswordRecoveryActivity passwordRecoveryActivity) {
        return passwordRecoveryActivity;
    }

    /* renamed from: o2 */
    public final C15416k m25210o2() {
        return (C15416k) this.navigator.getValue();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (m9661l1().m9817z0() > 1) {
            m9661l1().m9772i1();
        } else {
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        setContentView(AbstractC23181c.f68990D);
        if (savedInstanceState == null) {
            Bundle extras = getIntent().getExtras();
            if (extras == null || (string = extras.getString("password_recovery_key")) == null) {
                string = "";
            }
            m25210o2().m53523q(string);
        }
    }
}
