package com.aliexpress.module.profileSettings;

import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/module/profileSettings/ProfileSettingsRedirectActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "D", "ProfileSettingsRedirectException", "a", "module-account_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class ProfileSettingsRedirectActivity extends CoreActivity {

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/module/profileSettings/ProfileSettingsRedirectActivity$ProfileSettingsRedirectException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "url", "", "<init>", "(Ljava/lang/String;)V", "module-account_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ProfileSettingsRedirectException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public ProfileSettingsRedirectException(@Nullable String str) {
            String str2;
            if (str == null || StringsKt.isBlank(str)) {
                str2 = "";
            } else {
                str2 = " (" + str + ")";
            }
            super("Redirect to fusion profile settings from old url" + str2);
        }
    }

    public ProfileSettingsRedirectActivity() {
        super(0, 1, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21415i c21415iM68740b = C21415i.m68740b();
        Uri data = getIntent().getData();
        c21415iM68740b.m68743e(new ProfileSettingsRedirectException(data != null ? data.toString() : null));
        Nav.m30740h(this).m30750D("aliexpress://mixer/open/flow/fullscreen?path=mobile-layout%2FpersonalDataSettings&interceptors=%5B%22mtop%22%2C%22mixer%22%5D&_login=true&params=%7B%22analyticsPageName%22%3A%22PersonalData%22%7D");
        finish();
    }
}
